import json
from pathlib import Path

root = Path(__file__).parent
metadata = json.loads((root / "src/main/resources/fabric.mod.json").read_text(encoding="utf-8"))
config = json.loads((root / "src/main/resources/assets/hitboxplus/lang/es_es.json").read_text(encoding="utf-8"))

assert metadata["id"] == "hitboxplus"
assert metadata["name"] == "Proyect zzdarkking21"
assert metadata["depends"]["minecraft"] == "1.21.1"
assert metadata["entrypoints"]["client"] == ["com.hitboxplus.HitboxPlusClient"]
assert "key.hitboxplus.open_menu" in config

print("OK: JSON válido y metadatos básicos del proyecto verificados.")
print("NOTA: esta comprobación no compila Java ni verifica el renderizado dentro del juego.")
