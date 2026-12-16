# DKZYT MOD EXTERNAL PRO
Package: `com.dkzyt.external`

Projeto Android Studio com Java, C++17, JNI, NDK e CMake.

## Recursos
- Menu flutuante com permissão SYSTEM_ALERT_WINDOW.
- Abrir/fechar painel e encerrar serviço.
- Configuração de cor HEX persistida localmente.
- Biblioteca C++ carregada por JNI.
- Demonstração gráfica com alvo fictício em Canvas.
- GitHub Actions compila APK debug e publica em Artifacts.

## GitHub Actions
Envie todo o conteúdo deste ZIP para a raiz do repositório, mantendo `.github/workflows/android.yml`. Faça commit na branch `main`, abra Actions e baixe o APK em Artifacts após sucesso.

## Ambiente local
JDK 17, Android SDK Platform 35, NDK 27.2.12479018, CMake 3.22.1 e Gradle 8.9. Abra a pasta raiz no Android Studio.

## Limite
Este projeto demonstra UI, renderização e JNI dentro do próprio app. Não injeta código em jogos ou processos de terceiros nem implementa cheats ou leitura de memória de jogos.
