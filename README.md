# MoveTo

A lightweight, blazing-fast terminal directory-alias manager written in Java and compiled to a **GraalVM Native Image**. Save frequently visited directory paths under short aliases and jump to them instantly from anywhere in your terminal with zero JVM startup overhead.

---

## Requirements

- **GraalVM** (JDK 17 or higher with `native-image` installed) to compile the native binary
- *(Optional)* **Java** (JDK 11+) if you prefer running via standard JVM bytecode

---

## Installation

1. **Clone the repository and navigate into the project directory:**
   ```bash
   git clone https://github.com/izdadulaziz/MoveTo.git
   cd MoveTo
   ```

2. **Make the compile script executable and build the native binary:**
   ```bash
   chmod +x compile
   ./compile
   ```


3. **Configure your shell:**
   Choose the configuration that matches your shell below. Replace `/path/to/mvto-binary` with the actual path to your compiled native executable (for example, `/home/user/MoveTo/bin/MoveTo`).

   #### Bash (`~/.bashrc` or `~/.bash_profile`)
   ```bash
   export MOVETO_BIN=/path/to/MoveTo-binary

   mvto() {
       local result
       result="$("$MOVETO_BIN" "$@")"
       if [[ "$result" =~ ^/ ]]; then
           cd "$result"
       else
           echo "$result"
       fi
   }
   ```

   #### Zsh (`~/.zshrc`)
   ```zsh
   export MOVETO_BIN=/path/to/MoveTo-binary

   mvto() {
       local result
       result="$("$MOVETO_BIN" "$@")"
       if [[ "$result" =~ ^/ ]]; then
           cd "$result"
       else
           echo "$result"
       fi
   }
   ```

   #### Fish (`~/.config/fish/config.fish`)
   ```fish
   set -gx MOVETO_BIN /path/to/MoveTo-binary

   function mvto
       set -l result ($MOVETO_BIN $argv)
       if string match -qr '^/' -- "$result"
           cd "$result"
       else
           printf "%s\n" $result
       end
   end
   ```

   #### Dash / POSIX Shell (`~/.profile` or `~/.shrc`)
   ```sh
   export MOVETO_BIN=/path/to/MoveTo-binary

   mvto() {
       result="$("$MOVETO_BIN" "$@")"
       case "$result" in
           /*) cd "$result" ;;
           *) printf '%s\n' "$result" ;;
       esac
   }
   ```

4. **Apply the changes to your current terminal session:**
   - **Bash:** `source ~/.bashrc`
   - **Zsh:** `source ~/.zshrc`
   - **Fish:** `source ~/.config/fish/config.fish`
   - **Dash / POSIX:** `. ~/.profile`

---

## Usage

- **Add a directory alias:**
  ```bash
  mvto add project /home/user/project
  # or using the current directory
  mvto add project .
  ```
- **Jump to a saved alias:**
  ```bash
  mvto project
  ```
- **List all saved aliases:**
  ```bash
  mvto list
  ```
- **Remove an alias:**
  ```bash
  mvto remove project
  ```