# Contributing to Online Project Management Tool

Thank you for your interest in contributing! 🎉

## How to Contribute

1. **Fork the repository**
2. **Clone your fork**
   ```bash
   git clone https://github.com/YOUR_USERNAME/OnlineProjectManagementTool.git
   ```
3. **Create a new branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```
4. **Make your changes**
5. **Test your changes**
   ```bash
   javac -d bin -cp lib/sqlite-jdbc-3.43.0.0.jar src/**/*.java src/*.java
   java -cp lib/sqlite-jdbc-3.43.0.0.jar:bin Main
   ```
6. **Commit your changes**
   ```bash
   git commit -m "Add: your feature description"
   ```
7. **Push to your fork**
   ```bash
   git push origin feature/your-feature-name
   ```
8. **Create a Pull Request**

## Code Style Guidelines

- Use meaningful variable names
- Add comments for complex logic
- Follow Java naming conventions
- Keep methods focused and concise
- Write descriptive commit messages

## Reporting Issues

If you find a bug or have a feature request:
1. Check if the issue already exists
2. Create a new issue with a clear title and description
3. Include steps to reproduce (for bugs)
4. Add screenshots if applicable

## Pull Request Guidelines

- Keep PRs focused on a single feature/fix
- Update documentation if needed
- Test thoroughly before submitting
- Reference any related issues

## Development Setup

See [INSTALLATION.md](INSTALLATION.md) for detailed setup instructions.

Thank you for contributing! 🚀
