#!/usr/bin/env python3
# Rode na raiz do fork: python3 aplicar-nome-icone.py
import re, glob, os, sys
from PIL import Image

BASE = "ZalithLauncher/src/main"
NOME = "Jorge's M:E2x"
man_path = f"{BASE}/AndroidManifest.xml"
man = open(man_path, encoding="utf8").read()
app = re.search(r"<application[^>]*>", man, re.S).group(0)
def attr(n):
    m = re.search(rf'android:{n}="([^"]+)"', app)
    return m.group(1) if m else None
label, icon, rnd = attr("label"), attr("icon"), attr("roundIcon")
print("label:", label, "| icon:", icon, "| roundIcon:", rnd)

# 1) NOME
if label and label.startswith("@string/"):
    key = label.split("/")[1]
    n = 0
    for f in glob.glob(f"{BASE}/res/values*/*.xml"):
        t = open(f, encoding="utf8").read()
        t2 = re.sub(rf'(<string\s+name="{key}"[^>]*>)[^<]*(</string>)',
                    lambda m: m.group(1) + NOME.replace("'", "\\'") + m.group(2), t)
        if t2 != t:
            open(f, "w", encoding="utf8").write(t2); n += 1
    print(f"nome trocado em {n} arquivos (chave {key})")
elif label:
    open(man_path, "w", encoding="utf8").write(man.replace(f'android:label="{label}"', f'android:label="{NOME}"'))
    print("nome trocado direto no manifest")

# 2) ICONE
src = Image.open("icone.png").convert("RGBA")
refs = {}
for r in (icon, rnd):
    m = re.match(r"@(mipmap|drawable)/(.+)", r or "")
    if m: refs[m.group(2)] = m.group(1)
sizes = {"mdpi": 48, "hdpi": 72, "xhdpi": 96, "xxhdpi": 144, "xxxhdpi": 192}
for name, kind in refs.items():
    found = False
    for f in glob.glob(f"{BASE}/res/*/{name}.*"):
        ext = f.rsplit(".", 1)[1].lower()
        if ext in ("png", "webp"):
            w, h = Image.open(f).size
            src.resize((w, h), Image.LANCZOS).save(f, "PNG" if ext == "png" else "WEBP")
            found = True
        elif ext == "xml":
            os.remove(f)  # remove o icone adaptativo antigo
    if not found:
        for d, s in sizes.items():
            p = f"{BASE}/res/{kind}-{d}"
            os.makedirs(p, exist_ok=True)
            src.resize((s, s), Image.LANCZOS).save(f"{p}/{name}.png")
    print("icone aplicado:", name)
print("PRONTO")
