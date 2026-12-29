<h1 align="center">Create: Copycat Casing</h1>

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/create-copycat-casing"><img src="https://cf.way2muchnoise.eu/1767801.svg" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/create-copycat-casing/files"><img src="https://cf.way2muchnoise.eu/versions/1767801.svg" alt="Supported versions"></a>
  <a href="https://modrinth.com/mod/create-copycat-casing"><img src="https://img.shields.io/modrinth/dt/create-copycat-casing?logo=modrinth&label=&suffix=%20&style=flat&color=242629&labelColor=5ca424&logoColor=1c1c1c" alt="Modrinth downloads"></a>
</p>

<p align="center">
  <b>Unleash your functional building potential.</b><br>
</p>

The mod adds a new casing block, made by applying zinc to stripped logs. Encase shafts, cogwheels, large cogwheels and fluid pipes with the Copycat Casing. Right-click an encased block with a full block to give the casing its look.

## Requirements (1.20.1)

This branch (`mc1.20.1`) is a backport of the mod to Minecraft 1.20.1:

- Minecraft 1.20.1 with Forge 47.3+
- [Create 6.0.8 for Minecraft 1.20.1](https://maven.createmod.net/com/simibubi/create/create-1.20.1/) (which bundles Ponder and Flywheel)
- Java 17

Build the mod with `./gradlew build`; the reobfuscated mod jar is written to `build/libs/`.

## Optional integration: Greate

When [Greate](https://modrinth.com/mod/greate) (and its GregTech CEu dependency) is installed, the mod additionally registers copycat versions of Greate's tiered kinetic blocks, which behave exactly like the regular ones:

- Copycat Encased Shafts / Cogwheels / Large Cogwheels for every Greate kinetic material tier (Andesite Alloy, Steel, Aluminium, Stainless Steel, Titanium, Tungstensteel, Rhodium Plated Palladium, Naquadah Alloy, Darmstadtium, Neutronium)
- Encasing a Greate shaft or cogwheel with a Copycat Casing produces the matching copycat block, keeping the tier's stress capacity
- Breaking them returns the corresponding Greate block

These blocks are only registered when Greate is present; the data files they need are marked as optional, so the backport loads cleanly on setups without Greate. Greate is a compile-only dependency: `./gradlew build` does not need it, but `./gradlew runData` uses it (disable with `-PgreateRuntime=false`) so the compat assets can be regenerated.

<p align="center">
  <img src="https://cdn.modrinth.com/data/3sbnHYvu/images/9eebe3a55732dcab99acb2728cba930e3819ad98.png" alt="Copycat-encased shafts, cogwheels and pipes blending into a build" width="700">
</p>

## Bug reports

Found a bug? Please [open an issue](https://github.com/KruF-Im/createcopycatcasing/issues) and include your versions and a log (uploaded to [mclo.gs](https://mclo.gs)).

## License and credits

This mod is licensed under the [MIT License](https://github.com/KruF-Im/createcopycatcasing/blob/main/LICENSE.txt).

Made as an addon for [Create](https://github.com/Creators-of-Create/Create) by the Creators of Create (MIT). Some textures are derived from Create's assets.
