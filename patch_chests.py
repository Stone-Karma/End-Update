import nbtlib

path = "src/main/resources/data/end-update/structure/floating_end_ship.nbt"
nbt_file = nbtlib.load(path)

chest_indices = {
    idx for idx, entry in enumerate(nbt_file["palette"])
    if str(entry.get("Name", "")) == "minecraft:chest"
}

updated = 0
for block in nbt_file["blocks"]:
    if int(block["state"]) in chest_indices:
        block_nbt = block.setdefault("nbt", nbtlib.Compound())
        block_nbt["LootTable"] = nbtlib.String("end-update:chests/floating_end_ship")
        updated += 1
        print("Patched chest at pos:", list(block["pos"]))

nbt_file.save()
print(f"Total chests patched: {updated}")
