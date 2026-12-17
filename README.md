# Project Hephaestus 1.0.0

Project Hephaestus is a fork of [Project Poseidon 1.1.10](https://github.com/retromcorg/Project-Poseidon) for Minecraft Beta 1.7.3 (CraftBukkit CB1060).

It uses offline UUIDs and does not contact Mojang, external UUID services or Project Poseidon services.

## Building

Requires Maven. Run the following command in the project folder:

```bash
mvn clean package -DskipTests
```

The built JAR will be available in the `target/` folder.

## Configuration

Hephaestus settings are stored in `hephaestus.yml`.

The server always runs in offline mode. The `online-mode` setting in `server.properties` was removed.

## Licensing

All code and changes made for Project Hephaestus are licensed under the **BSD 3-Clause (Revised) Licence**. See `LICENSE.txt`.

The original licence text is preserved in `LICENSE-ORIGINAL.txt`.
