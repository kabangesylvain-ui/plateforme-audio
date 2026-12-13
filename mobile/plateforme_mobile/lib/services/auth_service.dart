import 'package:flutter_appauth/flutter_appauth.dart';
import 'package:flutter_secure_storage/flutter_secure_storage.dart';

class AuthService {
  static const String keycloakUrl = 'http://localhost:8081';
  static const String realm = 'plateforme';
  static const String clientId = 'frontend-web';
  
  // ⚠️ IMPORTANT : Cette URL doit correspondre au port actuel de ton app Flutter
  // Regarde dans la barre d'adresse de Chrome (ex: http://localhost:58200)
  static const String redirectUrl = 'http://localhost:58200';

  final FlutterAppAuth _appAuth = const FlutterAppAuth();
  final FlutterSecureStorage _storage = const FlutterSecureStorage();
  String? _accessToken;

  Future<String?> login() async {
    try {
      final AuthorizationTokenResponse? result = await _appAuth.authorizeAndExchangeCode(
        AuthorizationTokenRequest(
          clientId,
          redirectUrl,
          discoveryUrl: '$keycloakUrl/realms/$realm/.well-known/openid-configuration',
          scopes: ['openid', 'profile', 'email'],
        ),
      );

      if (result != null && result.accessToken != null) {
        _accessToken = result.accessToken;
        await _storage.write(key: 'access_token', value: _accessToken);
        return _accessToken;
      }
      return null;
    } catch (e) {
      print('Erreur de login: $e');
      return null;
    }
  }

  Future<String?> getToken() async {
    if (_accessToken != null) return _accessToken;
    _accessToken = await _storage.read(key: 'access_token');
    return _accessToken;
  }

  Future<void> logout() async {
    _accessToken = null;
    await _storage.delete(key: 'access_token');
  }
}