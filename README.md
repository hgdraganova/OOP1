# Spreadsheet (OOP1)

A console-based electronic spreadsheet application written in **Java**, developed as an object-oriented programming university project.

The application loads table data from a text file, lets you inspect, edit, and extend it interactively through a command-line interface, evaluates formulas in cells, and saves the result back to a file.

## Features

- **Open / save tables** — read table data from a text file and save it back (`save`, `save as`, `close`).
- **Typed cells** — cells are parsed and stored as integers, doubles, strings, or formulas.
- **Formula evaluation** — formula cells are computed on demand with support for addition, subtraction, multiplication, division, and exponentiation.
- **Editing** — modify any cell directly from the command line (`edit <row> <col> <value>`).
- **Formatted printing** — the whole table is rendered as an aligned console table (`print`).
- **Input validation** — malformed rows, invalid values, and file problems are reported with clear exceptions and messages.

## Commands

| Command | Usage | Description |
| --- | --- | --- |
| `open` | `open <file>` | Opens a table file |
| `save` | `save` | Saves the currently opened file |
| `save as` | `save as <file>` | Saves the open table under a new file |
| `close` | `close` | Closes the currently opened file |
| `edit` | `edit <row> <col> <value>` | Edits a cell in the table |
| `print` | `print` | Prints the table to the console |
| `help` | `help` | Prints information about all commands |
| `exit` | `exit` | Exits the program |

A sample data file is included as `table.txt`.

## Technologies

- **Java** (standard library only, no external dependencies)
- Object-oriented design patterns: **Command** pattern for all user operations, composition between `Table`, `CellParser`, `TablePrinter`, `FormulaEvaluator`, and `FileService`

## Build and run

**Requirements:** JDK 17 or later (developed and tested with JDK 25).

With plain `javac`:

```bash
javac -d out src/spreadsheet/*.java
java -cp out spreadsheet.Application
```

Or open the project in **IntelliJ IDEA** (the `OOP1.iml` module file is included) and run `spreadsheet.Application`.

## Project structure

```
OOP1
├── table.txt                  # Sample table data file
├── OOP1.iml                   # IntelliJ module definition
└── src
    └── spreadsheet            # All application classes
        ├── Application.java   # Entry point; wires components and starts the CLI
        ├── CommandLineController.java
        ├── *Command.java      # Command-pattern operations (open, save, edit, …)
        ├── Table.java, Cell.java, *Cell.java
        ├── CellParser.java, Validator.java
        ├── FormulaEvaluator.java, Operation.java, Arithmetic operations
        ├── FileService.java, FileStorage.java
        └── TablePrinter.java, TableLoadException.java
```