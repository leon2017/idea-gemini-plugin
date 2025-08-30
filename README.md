# Gemini CLI Plugin for IntelliJ IDEA & Android Studio

[![Version](https://img.shields.io/badge/version-1.0.6-blue.svg)](https://github.com/leon2017/gemini-cli-plugin)
[![License](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)
[![IntelliJ Platform](https://img.shields.io/badge/IntelliJ%20Platform-2022.1%2B-orange.svg)](https://plugins.jetbrains.com/docs/intellij/build-number-ranges.html)

A powerful IntelliJ IDEA and Android Studio plugin that seamlessly integrates Google's Gemini AI directly into your IDE. Click one button to open the terminal and start an AI-powered coding session with full project context.

## ✨ Features

- 🚀 **One-click Gemini CLI integration** - Launch Gemini AI directly from your IDE toolbar
- 🎯 **Project-aware AI assistance** - Gemini understands your current project context
- ⚡ **Fast terminal integration** - Uses IDE's built-in terminal for seamless experience
- ⌨️ **Keyboard shortcuts** - Quick access with `Ctrl+Shift+G` (or `Cmd+Shift+G` on macOS)
- 🔧 **Configurable API settings** - Manage your Gemini API key through IDE settings
- 🎨 **Beautiful UI** - Features a custom Gemini constellation icon
- 🤖 **Cross-platform support** - Works on Windows, macOS, and Linux
- 📱 **Android Studio compatible** - Full support for both IntelliJ IDEA and Android Studio

## 📸 Screenshots

![Gemini CLI Plugin Demo](screenshot/screenshot_1.jpg)

![Toolbar Icon](screenshot/screenshot_2.png)

![Settings Configuration](screenshot/screenshot_3.png)

## 🚀 Quick Start

### Prerequisites

- IntelliJ IDEA 2022.1+ or Android Studio
- [Gemini CLI tool](https://github.com/google/generative-ai-cli) installed and configured
- Valid Gemini API key

### Installation

1. **Download the latest release**
   - Get `idea-gemini-plugin-1.0.6.zip` from the [releases page](../../releases)

2. **Install in your IDE**
   - Open IntelliJ IDEA or Android Studio
   - Go to `File → Settings → Plugins`
   - Click the gear icon ⚙️ and select `Install Plugin from Disk...`
   - Select the downloaded `.zip` file
   - Restart your IDE

3. **Configure API Key**
   - Go to `File → Settings → Tools → Gemini CLI Settings`
   - Enter your Gemini API key
   - Click `Apply` and `OK`

## 🎯 Usage

### Method 1: Toolbar Button
Click the Gemini constellation icon (⭐) in the main toolbar, typically located near the Run/Debug buttons.

### Method 2: Keyboard Shortcut
- **Windows/Linux**: `Ctrl+Shift+G`
- **macOS**: `Cmd+Shift+G`

### Method 3: Menu Access
- `Tools → Gemini Cli [Beta]`
- `Run → Gemini Cli [Beta]`

### Method 4: Action Search
1. Press `Ctrl+Shift+A` (or `Cmd+Shift+A` on macOS)
2. Type "Gemini" and select "Gemini Cli [Beta]"

## 🔧 Android Studio Setup

If the toolbar icon doesn't appear automatically in Android Studio:

1. Right-click on the main toolbar
2. Select "Customize Toolbar..."
3. Find "Gemini Cli [Beta]" in the left panel (under Tools category)
4. Drag it to the right panel next to Run/Debug buttons
5. Click "OK" to save

## 🛠️ Development

### Building from Source

```bash
git clone https://github.com/leon2017/gemini-cli-plugin.git
cd gemini-cli-plugin
./gradlew buildPlugin
```

The built plugin will be available in `build/distributions/`.

### Testing during Development

```bash
./gradlew runIde
```

This launches a sandbox IDE instance with the plugin loaded for testing.

### Project Structure

```
src/
├── main/
│   ├── java/com/leonwang/geminiplugin/
│   │   ├── GeminiConsoleAction.java      # Main plugin action
│   │   ├── GeminiConfigurable.java       # Settings UI
│   │   └── GeminiSettings.java           # Settings persistence
│   └── resources/
│       ├── META-INF/plugin.xml           # Plugin configuration
│       └── icons/gemini-icon.svg         # Plugin icon
```

## ⚙️ Configuration

### API Key Setup
Configure your Gemini API key in IDE settings:
`File → Settings → Tools → Gemini CLI Settings`

### Environment Variables (Alternative)
```bash
export GEMINI_API_KEY=your_api_key_here
```

## 🐛 Troubleshooting

### Plugin Not Visible
- Verify plugin is enabled in `Settings → Plugins`
- Restart IDE after installation
- Try using keyboard shortcut `Ctrl+Shift+G`

### Gemini CLI Not Found
- Ensure `gemini-cli` is installed and in your PATH
- Test by running `gemini-cli --version` in terminal

### API Key Issues
- Verify API key is correctly set in plugin settings
- Check that your Gemini API key has proper permissions

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Leon Wang**
- GitHub: [@leon2017](https://github.com/leon2017)
- Email: lijiawangjun@gmail.com

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## ⭐ Support

If you find this plugin helpful, please give it a star ⭐ on GitHub!

---

**Note**: This plugin requires the [Gemini CLI tool](https://github.com/google/generative-ai-cli) to be installed separately. The plugin acts as a convenient bridge between your IDE and the Gemini CLI.
