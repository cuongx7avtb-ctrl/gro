import pathlib
import re

root = pathlib.Path(".")
text = (root / "workspace/extracted/network-bytecode.txt").read_text(encoding="utf-8-sig")
regions = [
    ("Controller.a(Message)", text.split("public final void a(gro.Message);", 1)[1]),
    ("Session.a(Reader,boolean)", text.split("private void a(gro.Reader, boolean)", 1)[1]),
]
pattern = r"(?:table|lookup)switch\s*\{[^\n]*\n(.*?)\n\s*\}"
rows = ["direction\tmethod\tid\tbytecode_offset\tschema_status"]
for method, region in regions:
    block = re.search(pattern, region, re.S).group(1)
    entries = re.findall(r"^\s*(-?\d+|default):\s*(\d+)", block, re.M)
    default = dict(entries)["default"]
    for ident, offset in entries:
        if ident != "default" and offset != default:
            rows.append(f"S->C\t{method}\t{ident}\t{offset}\tSee protocol report; otherwise UNKNOWN")
(root / "reports/dispatcher_index.tsv").write_text("\n".join(rows) + "\n")
print(f"{len(rows) - 1} inbound non-default dispatch branches")
