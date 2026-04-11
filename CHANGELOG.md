# Changelog

All notable changes to this project will be documented in this file.

---

## [0.1.0] - Milestone 1

### Added
- Initial SaveFile format (`.save`)
- Section-based structure with key-value pairs
- Comment support (`#` and `//`)
- SaveFile parser and writer
- CLI tool (`savefile`)
    - `inspect` command
    - `convert` command
- GZIP compression support (`.csave`)
- AES-GCM encryption support (`.esave`)
- Password-based key derivation (PBKDF2)
- Encryption metadata system (salt + IV)
- Automatic format detection (`loadAuto`)
- Cross-platform packaging with `jpackage`
    - Windows: `.exe`, `.msi`
    - Linux: `.deb`
    - macOS: `.dmg`
- GitHub Actions CI/CD pipeline
    - Windows, Linux, macOS builds
    - Artifact uploads
    - Release automation
- File association support (Windows installer)
- Javadoc documentation

---

### Changed
- Refactored parser to support comments and sections cleanly
- Improved CLI error handling
- Unified file loading logic (`loadAuto`)
- Standardized project structure
- Switched to Kotlin DSL (`build.gradle.kts`)

---

### Fixed
- Encryption crash caused by incorrect password handling
- AEAD tag mismatch error handling
- CLI input validation issues
- File parsing edge cases
- Build and packaging inconsistencies

---

### Known Limitations
- No CLI flags (password must be entered interactively)
- No file icons (planned for Milestone 2)
- No streaming support for large files
- Limited validation for malformed files

---

## Upcoming (Milestone 2)

### Planned
- File icons and installer branding
- CLI flags (`--password`, `--output`, etc.)
- Improved error messages and diagnostics
- Format specification documentation
- Performance improvements
- Additional packaging formats
- Potential plugin/extension system