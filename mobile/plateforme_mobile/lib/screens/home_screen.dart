import 'dart:typed_data';
import 'package:flutter/material.dart';
import 'package:file_picker/file_picker.dart';
import '../services/api_service.dart';
import 'books_screen.dart';

class HomeScreen extends StatefulWidget {
  const HomeScreen({super.key});

  @override
  State<HomeScreen> createState() => _HomeScreenState();
}

class _HomeScreenState extends State<HomeScreen> {
  final ApiService _apiService = ApiService();
  Uint8List? _fileBytes;
  String? _fileName;
  String _selectedVoice = 'fr-FR-DeniseNeural';
  String _targetLanguage = 'fr';
  bool _isUploading = false;
  String _message = '';

  Future<void> _pickFile() async {
    final result = await FilePicker.platform.pickFiles(
      type: FileType.custom,
      allowedExtensions: ['pdf'],
      withData: true, // <-- INDISPENSABLE pour le Web
    );
    if (result != null) {
      setState(() {
        _fileBytes = result.files.single.bytes;
        _fileName = result.files.single.name;
      });
    }
  }

  Future<void> _uploadFile() async {
    if (_fileBytes == null || _fileName == null) return;

    setState(() {
      _isUploading = true;
      _message = '';
    });

    try {
      final response = await _apiService.uploadPdfBytes(_fileBytes!, _fileName!, _selectedVoice, _targetLanguage);
      setState(() {
        _message = response;
        _isUploading = false;
      });
    } catch (e) {
      setState(() {
        _message = 'Erreur: $e';
        _isUploading = false;
      });
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Plateforme Audio'),
        actions: [
          IconButton(
            icon: const Icon(Icons.library_books),
            onPressed: () {
              Navigator.push(
                context,
                MaterialPageRoute(builder: (_) => const BooksScreen()),
              );
            },
          ),
        ],
      ),
      body: Padding(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.stretch,
          children: [
            const Text(
              '📖 Convertir un PDF en Livre Audio',
              style: TextStyle(fontSize: 24, fontWeight: FontWeight.bold),
              textAlign: TextAlign.center,
            ),
            const SizedBox(height: 20),
            ElevatedButton.icon(
              onPressed: _pickFile,
              icon: const Icon(Icons.file_upload),
              label: Text(_fileName ?? 'Choisir un PDF'),
            ),
            const SizedBox(height: 20),
            DropdownButtonFormField<String>(
              value: _selectedVoice,
              decoration: const InputDecoration(labelText: 'Voix'),
              items: const [
                DropdownMenuItem(value: 'fr-FR-DeniseNeural', child: Text('Français (Denise)')),
                DropdownMenuItem(value: 'fr-FR-HenriNeural', child: Text('Français (Henri)')),
                DropdownMenuItem(value: 'en-US-JennyNeural', child: Text('Anglais (Jenny)')),
                DropdownMenuItem(value: 'en-US-GuyNeural', child: Text('Anglais (Guy)')),
                DropdownMenuItem(value: 'es-ES-ElviraNeural', child: Text('Espagnol (Elvira)')),
                DropdownMenuItem(value: 'de-DE-KatjaNeural', child: Text('Allemand (Katja)')),
                DropdownMenuItem(value: 'it-IT-ElsaNeural', child: Text('Italien (Elsa)')),
              ],
              onChanged: (value) => setState(() => _selectedVoice = value!),
            ),
            const SizedBox(height: 20),
            DropdownButtonFormField<String>(
              value: _targetLanguage,
              decoration: const InputDecoration(labelText: 'Langue de traduction'),
              items: const [
                DropdownMenuItem(value: 'fr', child: Text('Français (original)')),
                DropdownMenuItem(value: 'en', child: Text('Anglais')),
                DropdownMenuItem(value: 'es', child: Text('Espagnol')),
                DropdownMenuItem(value: 'de', child: Text('Allemand')),
                DropdownMenuItem(value: 'it', child: Text('Italien')),
              ],
              onChanged: (value) => setState(() => _targetLanguage = value!),
            ),
            const SizedBox(height: 20),
            ElevatedButton(
              onPressed: _fileBytes == null || _isUploading ? null : _uploadFile,
              child: _isUploading
                  ? const CircularProgressIndicator(color: Colors.white)
                  : const Text('Convertir en Audio'),
            ),
            const SizedBox(height: 20),
            if (_message.isNotEmpty)
              Container(
                padding: const EdgeInsets.all(12),
                decoration: BoxDecoration(
                  color: Colors.blue.shade50,
                  borderRadius: BorderRadius.circular(8),
                ),
                child: Text(_message),
              ),
          ],
        ),
      ),
    );
  }
}