# MoveTo

A lightweight, fast terminal directory-alias manager written in Java. Save frequently visited directory paths under short aliases and jump to them instantly from anywhere in your terminal.

---

## Requirements

* **Java** (JDK 11 or higher recommended to compile and run)

---

## Installation

1. **Clone the repository and navigate into the project directory:**
   ```bash
   git clone https://github.com/izdadulaziz/MoveTo.git
   cd mvto
   ```

2. **Make the compile script executable and build the project:**
   ```bash
   chmod +x compile
   ./compile
   ```

3. **Configure your shell:**
   Choose the configuration that matches your shell below. Make sure to replace `/path/to/folder` with the actual path to your `mvto` directory.

   #### Bash (`~/.bashrc` or `~/.bash_profile`)
   ```bash
   export MVTO_BIN=/path/to/directory/build/mvto

   mvto() {
       local result
       result="$(java -cp "$MVTO_BIN" Main "$@")"
       if [[ "$result" =~ ^/ ]]; then
           cd "$result"
       else
           echo "$result"
       fi
   }
   ```

   #### Zsh (`~/.zshrc`)
   ```zsh
   export MVTO_BIN=/path/to/directory/build/mvto

   mvto() {
       local result
       result="$(java -cp "$MVTO_BIN" Main "$@")"
       if [[ "$result" =~ ^/ ]]; then
           cd "$result"
       else
           echo "$result"
       fi
   }
   ```

   #### Fish (`~/.config/fish/config.fish`)
   ```fish
   set -gx MVTO_BIN /path/to/directory/build/mvto

   function mvto
       set -l result (java -cp "$MVTO_BIN" Main $argv)
       if string match -qr '^/' -- "$result"
           cd "$result"
       else
           printf "%s\n" $result
       end
   end
   ```

   #### Dash / POSIX Shell (`~/.profile` or `~/.shrc`)
   ```sh
   export MVTO_BIN=/path/to/directory/build/mvto

   mvto() {
       result="$(java -cp "$MVTO_BIN" Main "$@")"
       case "$result" in
           /*) cd "$result" ;;
           *) printf '%s\n' "$result" ;;
       esac
   }
   ```

4. **Apply the changes to your current terminal session:**
   * **Bash:** `source ~/.bashrc`
   * **Zsh:** `source ~/.zshrc`
   * **Fish:** `source ~/.config/fish/config.fish`
   * **Dash / POSIX:** `. ~/.profile`

---

## Usage


* **Add a directory alias:**
  ```bash
  mvto add project /home/user/project
  or
  mvto add project . 
  ```
* **Jump to a saved alias:**
  ```bash
  mvto project
  ```
* **List all saved aliases:**
  ```bash
  mvto list
  ```
* **Remove an alias:**
  ```bash
  mvto remove project
  ```

---
