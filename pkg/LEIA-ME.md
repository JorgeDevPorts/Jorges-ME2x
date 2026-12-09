# Jorge's M:E2x — pacote de customização (base: Zalith Launcher, GPLv3)

1. No GitHub, faça **Fork** de github.com/ZalithLauncher/ZalithLauncher (confira o link exato).
2. Copie esta pasta pra dentro do fork e rode `./apply.sh` (ou no Termux/Codespaces).
3. Na navegação do app, troque a tela inicial por `JorgeHomeScreen(...)` e adicione a rota `JorgeCreditsScreen`.
4. Troque o ícone em `res/mipmap-*`.
5. Copie `.github/workflows/build.yml`, vá em Actions > Run workflow e baixe o APK.
6. Perfil otimizado: use `config/modo-jorge.json` como referência (JVM args, renderer, mods) e `config/options.txt` como options.txt padrão.
7. Mantenha o arquivo LICENSE (GPLv3) e deixe seu fork público.

Não testei compilação (sem internet aqui): se o build reclamar de caminho/flavor, ajuste o workflow.
