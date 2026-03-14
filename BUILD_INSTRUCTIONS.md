# Building VillageCraft Mod

## Prerequisites

- Java 17 or higher
- Git
- Internet connection (for downloading dependencies)

## Build Steps

### 1. Clone/Navigate to the Project

```bash
cd /Users/chrismcintosh/.openclaw/workspace/cta/villagecraft
```

### 2. Build with Gradle

```bash
./gradlew build
```

On Windows:
```cmd
gradlew.bat build
```

### 3. Find the Output

The compiled mod JAR will be at:
```
build/libs/villagecraft-1.0.0.jar
```

### 4. Install in Minecraft

1. Install Fabric Loader for Minecraft 1.20.1
2. Install Fabric API 0.91.0+
3. Copy `villagecraft-1.0.0.jar` to your `mods/` folder

### 5. Run the Game

Launch Minecraft with Fabric profile.

---

## Development

### Run Client (for testing)

```bash
./gradlew runClient
```

### Generate IDE Files

**IntelliJ IDEA:**
```bash
./gradlew genSources
./gradlew idea
```

**VS Code:**
Install "Extension Pack for Java" and "Gradle for Java" extensions.

---

## Troubleshooting

### Build fails with "Could not resolve"
- Check internet connection
- Try: `./gradlew --refresh-dependencies build`

### Out of Memory
- Add to `gradle.properties`: `org.gradle.jvmargs=-Xmx2G`

### Mixin errors
- Make sure you're using Java 17
- Check `villagecraft.mixins.json` is properly formatted

---

## File Count Summary

- Java Source Files: 16
- JSON Recipes: 37
- JSON Models: 55+
- Total Lines of Code: ~3000+

**Status:** Buildable and ready for testing
