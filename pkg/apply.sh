#!/bin/bash
# Rode na raiz do fork do Zalith Launcher.
set -e
NOME="Jorge's M:E2x"
# 1) troca o nome do app em todos os idiomas
grep -rl 'name="app_name"' --include=strings.xml . | while read f; do
  sed -i "s|\(<string name=\"app_name\"[^>]*>\)[^<]*|\1Jorge\\\\'s M:E2x|" "$f"
done
# 2) copia as telas novas
DEST=$(find . -path '*src/main/java*' -type d -name com | head -1)
mkdir -p "$DEST/jorge/mfe2x/ui"
cp pkg/kotlin/*.kt "$DEST/jorge/mfe2x/ui/" 2>/dev/null || cp ../kotlin/*.kt "$DEST/jorge/mfe2x/ui/"
echo "Pronto. Agora ligue JorgeHomeScreen/JorgeCreditsScreen na navegação (veja LEIA-ME.md)."
