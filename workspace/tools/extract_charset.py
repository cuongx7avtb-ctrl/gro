import struct
import zipfile

data = zipfile.ZipFile("lib/core-1.0.jar").read("gro/vdtt_dd.class")

def find_constant_string(data: bytes, needle: bytes) -> bytes:
    """Find the bytes of a constant-pool UTF8 entry containing `needle`."""
    idx = data.find(needle)
    if idx < 0:
        raise SystemExit(f"marker {needle!r} not found")
    # The entry layout is: tag(0x01) + u16 length + bytes; scan back from idx.
    for back in range(idx - 4, idx - 260, -1):
        if data[back] == 1:
            (length,) = struct.unpack(">H", data[back + 1:back + 3])
            if back + 3 + length >= idx and data[back + 3:back + 3 + length].find(needle) >= 0:
                return data[back + 3:back + 3 + length]
    raise SystemExit("could not isolate constant string bytes")

table = find_constant_string(data, b"0123456789+-*=")
print("table bytes:", len(table))
print("head:", table[:64])
print("tail:", table[-32:])
with open("workspace/charset.bin", "wb") as fh:
    fh.write(table)
assert len(table) >= 250, "unexpected character table size"

