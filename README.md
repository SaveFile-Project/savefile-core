# SaveFile 💾

A simple, extensible, and secure file format designed for structured data with built-in support for plain text, compression, and encryption.

Built in Java with a cross-platform CLI and API for easy integration.

---

## ✨ Features

- **Human-readable Format**: Simple `[section]` and `key=value` structure.
- **Compression**: Native GZIP support (`.csave`) to minimize storage.
- **Security**: Robust AES-GCM encryption (`.esave`) with password protection.
- **Cross-platform**: CLI tool and installers for Windows, Linux, and macOS.
- **Developer-friendly**: Comprehensive Java API for reading and writing data.

---

## 📦 Installation

Download the latest release from [GitHub Releases](https://github.com/SaveFile-Project/savefile-core/releases).

### Windows
- `.msi` installer (recommended)
- `.exe` portable

### Linux
- `.deb` (Debian/Ubuntu)
- `.rpm` (Fedora/RHEL)
- `.tar.gz` (portable)

### macOS
- `.dmg`
- `.pkg`

---

## 🚀 CLI Usage

The `savefile` command allows you to inspect and convert files between formats.

### Inspect a File
View the content of any supported format (plain, compressed, or encrypted).
```bash
savefile inspect test.save
savefile inspect test.csave
savefile inspect test.esave
```

### Convert Between Formats
Convert files between `.save`, `.csave`, and `.esave`. The output format is determined by the file extension.
```bash
# Convert plain to compressed
savefile convert test.save test.csave

# Convert plain to encrypted (will prompt for password)
savefile convert test.save test.esave

# Convert encrypted to plain
savefile convert test.esave test.save
```

---

## 💻 API Usage (Java)

Include `savefile-core` in your project to interact with files programmatically.

### Creating and Saving
```java
SaveFile save = new SaveFile();
save.set("player", "name", "TestUser");
save.set("player", "level", "42");

// Save as plain text
save.save(new File("save.save"));
```

### Loading and Reading
```java
// Auto-detect format and load
SaveFile save = SaveFile.loadAuto(new File("save.esave"), "password".toCharArray());

String name = save.get("player", "name");
System.out.println("Player Name: " + name);
```

---

## 📄 File Format

### Plain Text (`.save`)
```ini
SAVEFILE v1

[section1]
key1=value1
key2=value2

[section2]
key3=value3
```

### Compressed (`.csave`)
Binary GZIP-compressed version of the plain text format.

### Encrypted (`.esave`)
Encrypted using **AES-256 GCM** with a custom binary header `ESAVE`.

---

## 📚 Documentation

For detailed API documentation, check out the [JavaDocs](docs/index.html).

- [SaveFile API](docs/dev/joshuatic/savefile/SaveFile.html)
- [CLI Reference](docs/dev/joshuatic/savefile/SaveFileCLI.html)
- [Encryption Handler](docs/dev/joshuatic/savefile/encryption/EncryptionHandler.html)

---

## 📄 License
This project is licensed under the [BSD-3 Clause License](LICENSE). For more information, click on the blue link.
