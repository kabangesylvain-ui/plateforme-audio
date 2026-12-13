from fastapi import FastAPI, UploadFile, File, HTTPException, Form
from fastapi.responses import FileResponse
import pymupdf as fitz
import edge_tts
from deep_translator import GoogleTranslator
from deep_translator.exceptions import TranslationNotFound, ServerException
import os
import uuid
import zipfile
import shutil

app = FastAPI(title="AI Service - PDF to Audio")

TEMP_DIR = "temp_files"
os.makedirs(TEMP_DIR, exist_ok=True)

@app.get("/")
def read_root():
    return {"message": "Le service IA est en ligne !"}

@app.post("/convert")
async def convert_pdf_to_audio(
    file: UploadFile = File(...),
    voice: str = Form("fr-FR-DeniseNeural"),
    target_language: str = Form("fr")
):
    if not file.filename.endswith(".pdf"):
        raise HTTPException(status_code=400, detail="Le fichier doit être un PDF.")

    session_id = str(uuid.uuid4())
    session_dir = os.path.join(TEMP_DIR, session_id)
    os.makedirs(session_dir, exist_ok=True)
    
    pdf_path = os.path.join(session_dir, "input.pdf")
    with open(pdf_path, "wb") as buffer:
        buffer.write(await file.read())

    try:
        # 1. Extraire le texte
        doc = fitz.open(pdf_path)
        full_text = ""
        for page in doc:
            full_text += page.get_text()
        doc.close()

        if not full_text.strip():
            raise HTTPException(status_code=400, detail="Le PDF ne contient pas de texte extractible.")

        # 2. Traduire le texte si nécessaire (avec gestion d'erreur)
        if target_language != "fr":
            try:
                translator = GoogleTranslator(source='auto', target=target_language)
                chunks_for_translation = [full_text[i:i+4000] for i in range(0, len(full_text), 4000)]
                translated_text = ""
                for chunk in chunks_for_translation:
                    translated_text += translator.translate(chunk)
                full_text = translated_text
            except (TranslationNotFound, ServerException) as e:
                # En cas d'erreur de traduction, on log l'erreur mais on continue avec le texte original
                print(f"⚠️ Erreur de traduction : {e}. Utilisation du texte original.")
            except Exception as e:
                print(f"⚠️ Erreur inattendue lors de la traduction : {e}. Utilisation du texte original.")

        # 3. Découper en chapitres (1000 caractères)
        CHUNK_SIZE = 1000
        chunks = [full_text[i:i+CHUNK_SIZE] for i in range(0, len(full_text), CHUNK_SIZE)]

        # 4. Générer un audio par chunk avec un nom unique
        audio_files = []
        for idx, chunk in enumerate(chunks):
            if not chunk.strip(): continue
            
            # Nom unique : {session_id}_chapitre_{idx+1}.mp3
            audio_filename = f"{session_id}_chapitre_{idx+1}.mp3"
            audio_path = os.path.join(session_dir, audio_filename)
            
            communicate = edge_tts.Communicate(chunk, voice)
            await communicate.save(audio_path)
            audio_files.append(audio_filename)

        # 5. Créer le ZIP
        zip_path = os.path.join(TEMP_DIR, f"{session_id}.zip")
        with zipfile.ZipFile(zip_path, 'w') as zipf:
            for audio_file in audio_files:
                zipf.write(os.path.join(session_dir, audio_file), audio_file)

        return FileResponse(zip_path, media_type="application/zip", filename="audios.zip")

    except HTTPException:
        raise
    except Exception as e:
        # Capture les autres erreurs pour renvoyer un message clair
        print(f"❌ Erreur lors de la conversion : {e}")
        raise HTTPException(status_code=500, detail=str(e))
    finally:
        if os.path.exists(session_dir):
            shutil.rmtree(session_dir)