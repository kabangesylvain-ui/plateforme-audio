import 'dart:convert';
import 'dart:typed_data';
import 'package:http/http.dart' as http;
import 'auth_service.dart';

class ApiService {
  static const String baseUrl = 'http://localhost:8082';
  final AuthService _authService = AuthService();

  Future<List<dynamic>> getBooks() async {
    final token = await _authService.getToken();
    final response = await http.get(
      Uri.parse('$baseUrl/api/books'),
      headers: {'Authorization': 'Bearer $token'},
    );

    if (response.statusCode == 200) {
      return jsonDecode(response.body);
    } else {
      throw Exception('Erreur: ${response.statusCode}');
    }
  }

  Future<String> uploadPdfBytes(Uint8List bytes, String fileName, String voice, String targetLanguage) async {
    final token = await _authService.getToken();
    final request = http.MultipartRequest('POST', Uri.parse('$baseUrl/api/books/upload'));

    request.headers['Authorization'] = 'Bearer $token';
    request.files.add(http.MultipartFile.fromBytes(
      'file',
      bytes,
      filename: fileName,
    ));
    request.fields['voice'] = voice;
    request.fields['targetLanguage'] = targetLanguage;

    final response = await request.send();
    final responseData = await response.stream.bytesToString();

    if (response.statusCode == 200) {
      return responseData;
    } else {
      throw Exception('Erreur: ${response.statusCode} - $responseData');
    }
  }

  Future<void> deleteBook(String bookId) async {
    final token = await _authService.getToken();
    final response = await http.delete(
      Uri.parse('$baseUrl/api/books/$bookId'),
      headers: {'Authorization': 'Bearer $token'},
    );

    if (response.statusCode != 200) {
      throw Exception('Erreur: ${response.statusCode}');
    }
  }
}