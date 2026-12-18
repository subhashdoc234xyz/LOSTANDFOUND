# Lost and Found

A Java project with a console version and a web version backed by MySQL.

## Requirements

- Java JDK 17 or newer (check with `javac -version`)
- MySQL running on your computer (web version only)
- MySQL driver jar in the `lib` folder (web version only). Download **mysql-connector-j** (Platform Independent, ZIP) from <https://dev.mysql.com/downloads/connector/j/> and copy the `.jar` file into `lib/`. See `lib/PUT_MYSQL_JAR_HERE.txt`.

## Configuration

Secrets are stored in a `.env` file in the project folder. Copy `.env.example` to `.env` if it is missing, then edit it. No recompile is needed after changing it; just restart the program.

| Setting in `.env` | Value |
|---|---|
| `ADMIN_PASSWORD` | your own admin password |
| `DB_USER` | MySQL user (for example `root`) |
| `DB_PASSWORD` | your own MySQL password |
| `DB_NAME` | database name (default `LostFound`, created automatically) |

`.env` is listed in `.gitignore`, so it is never committed. Do not share it.

Only the admin can view all found items. Owners can search for their own lost item without the password.

## 1. Compile

Run this from the `LostAndFound` folder, once and again after any code change.

**Windows**

```powershell
mkdir out
javac --release 17 -d out src\*.java
```

**Mac / Linux**

```bash
mkdir -p out
javac --release 17 -d out src/*.java
```

If `out` already exists, you can ignore the `mkdir` message. `--release 17` avoids `UnsupportedClassVersionError` when two Java versions are installed.

## 2A. Run the console version

No MySQL needed.

```bash
java -cp out Main
```

| Option | Action |
|---|---|
| 1 | I found an item |
| 2 | I lost an item |
| 3 | View all found items (asks for the admin password) |
| 4 | Exit |

Data is saved in `data/found_items.txt` and `data/lost_items.txt`.

## 2B. Run the web version

1. Test the MySQL connection (optional):

   ```bash
   java -cp "out;lib/*" DbConnectionTest   # Windows
   java -cp "out:lib/*" DbConnectionTest   # Mac / Linux
   ```

   You should see `SUCCESS: connected to database 'LostFound'.`

2. Start the server:

   ```bash
   java -cp "out;lib/*" WebMain   # Windows
   java -cp "out:lib/*" WebMain   # Mac / Linux
   ```

3. Open <http://localhost:8080>. Press `Ctrl+C` in the terminal to stop the server.

## The web page

- **I found an item:** saves a found item in MySQL.
- **I lost an item:** searches by name and colour (FOUND / POSSIBLE / NOT FOUND).
- **All found items (Admin):** asks for the admin password, then shows the table. It locks again when you leave the tab.

The green or red badge at the top shows whether MySQL is connected.

## Notes

- Always run commands from the `LostAndFound` folder, not from inside `src`.
- The password is checked by the Java server, not stored in the web page code.
- If the MySQL password is wrong, change `DB_PASSWORD` in `.env` and restart the program.
