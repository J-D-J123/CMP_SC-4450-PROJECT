# Python 3.x Subset Parser (ANTLR4)

A parser for a **specified** subset of Python 3.x, built with [ANTLR4](https://www.antlr.org/). Given a Python source file, the parser tokenizes it, checks it against the grammar, and outputs a **parse tree**.

This parser only supports the features required by the course project ([Features](#features)).

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Team Members](#team-members)
3. [Features](#features)
4. [Requirements](#requirements)
5. [Setup](#setup)
6. [How to Use / Run the Parser](#how-to-use--run-the-parser)
7. [Demo Video](#demo-video)

---

## Project Overview

The project is built in three incremental deliverables. Each one is a separate ANTLR grammar that extends the previous one:

| Deliverable | Grammar file | Features |
|---|---|---|
| **#1** | `deliverable1.g4` | Arithmetic operators, assignment operators, variables, literals, lists |
| **#2** | `deliverable2.g4` | Everything in #1 plus `if` / `elif` / `else` blocks and conditional (comparison and logical) expressions |
| **#3** | `deliverable3.g4` | Everything in #2 plus `while` and `for` loops, nested structures, and comments |

The start rule of every grammar is `program`. The output of the parser is the parse tree for the input Python file.

---

## Team Members

- **Joey Johnson**
- **Mason Curtiss**
- **Tiyah Jackman**
- **Connor Bailey**
- **Tim Comish**

---

## Features

### Deliverable #1: Operators and Assignments
- **Arithmetic operators:** `+`, `-`, `*`, `/`, `%`
- **Assignment operators:** `=`, `+=`, `-=`, `*=`, `/=`, `%=`
- **Unary** `+` and `-`
- **Literals:** integers, floats, strings (single or double quoted), booleans (`True`, `False`)
- **Lists:** `[1, 2, 3]`, `['a', 'b']`, `[1.6, 2.7]` (empty lists and trailing commas allowed)
- **Parenthesized expressions** and variable identifiers

### Deliverable #2: Conditionals
- `if` / `elif` / `else` blocks with indented bodies
- **Comparison operators:** `<`, `<=`, `>`, `>=`, `==`, `!=`
- **Logical operators:** `and`, `or`, `not`

### Deliverable #3: Loops, Nesting, and Comments
- `while` loops
- `for` loops
- **Nested structures:** `if`, `while`, and `for` blocks nested inside one another 
- Calls to simple functions inside expressions, such as `range(10)` (only calls; function *definitions* are not supported)
- **Comments:**
  - Single-line comments starting with `#`
  - Multi-line comments written with triple single quotes (`'''...'''`)

---

## Requirements

| Requirement | Version | Notes |
|---|---|---|
| **Java (JRE/JDK)** | 11 or newer | Needed to run the ANTLR tool |
| **ANTLR4 tool** | 4.13.2 | Generates the lexer and parser from the `.g4` files |
| **Python** | 3.8 or newer | Needed for Python target |
| **`antlr4-python3-runtime`** | **Must** match the ANTLR tool version (e.g., `4.13.2`) | Needed for Python target |



---

## Setup

### 1. Install Java

At least version 1.7 is needed for ANTLR4

### 2. Install ANTLR4

On Windows, download the jar from [antlr.org/download](https://www.antlr.org/download).

Copy the downloaded tool where you usually put third-party java libraries (ex.
/usr/local/lib or C:\Program Files\Java\libs)

Add the tool to your `CLASSPATH`. Add it to your startup script (ex. .bash_profile)

```bash
# Linux / macOS 
# 1.
sudo cp antlr-4.9.2-complete.jar /usr/local/lib/
# 2. and 3.
# add this to your .bash_profile
export CLASSPATH=".:/usr/local/lib/antlr-4.13.2-complete.jar:$CLASSPATH"
# simplify the use of the tool to generate lexer and parser
alias antlr4='java -Xmx500M -cp "/usr/local/lib/antlr-4.13.2-complete.jar:$CLASSPATH" org.antlr.v4.Tool'
# simplify the use of the tool to test the generated code
alias grun='java -Xmx500M -cp "/usr/local/lib/antlr-4.13.2-complete.jar:$CLASSPATH" org.antlr.v4.gui.TestRig'
```

```bat
:: Windows 
:: 1. Copy antlr jar 
:: 2. Append location of ANTLR to CLASSPATH variable on system
:: 3. add aliases
::    create antlr4.bat
java org.antlr.v4.Tool %*
::    create grun.bat
java org.antlr.v4.gui.TestRig %*

```


### 4. Get the project

```bash
git clone <repository-url>
cd <repository-folder>
```

---

## How to Use / Run the Parser

Each deliverable is run the same way. The examples below use **Deliverable #3**; replace `deliverable3` with `deliverable1` or `deliverable2` as needed.

### Method 1: ANTLR TestRig (Java target)

**Step 1: Generate the lexer and parser**

```bash
antlr4 deliverable3.g4
```

**Step 2: Compile the generated Java files**

```bash
javac deliverable3*.java
```

**Step 3: Run the parser on a Python file**

Print the parse tree as text:

```bash
grun deliverable3 program -tree project_input.py
```

Open the parse tree in a graphical window:

```bash
grun deliverable3 program -gui project_input.py
```

Print the token stream (useful for debugging the lexer):

```bash
grun deliverable3 program -tokens project_input.py
```

### Method 2: Python target

**Step 1: Generate the Python parser**

```bash
antlr4 -Dlanguage=Python3 deliverable3.g4
```

**Step 2: Create a small driver script** (`run_parser.py`)

```python
import sys
from antlr4 import FileStream, CommonTokenStream
from deliverable3Lexer import deliverable3Lexer
from deliverable3Parser import deliverable3Parser

def main(path):
    input_stream = FileStream(path, encoding="utf-8")
    lexer = deliverable3Lexer(input_stream)
    tokens = CommonTokenStream(lexer)
    parser = deliverable3Parser(tokens)
    tree = parser.program()          # start rule

    if parser.getNumberOfSyntaxErrors() == 0:
        print(tree.toStringTree(recog=parser))
    else:
        print("Parsing failed: syntax errors found.")

if __name__ == "__main__":
    main(sys.argv[1])
```

**Step 3: Run it**

```bash
python run_parser.py project_input.py
```

### Expected result

- **Valid input:** the parse tree is printed (or displayed with `-gui`) and no errors are reported.
- **Invalid input:** ANTLR prints syntax errors such as `line 3:5 mismatched input ...` or `token recognition error`.

---

## Demo Video

> ADD VIDEO LINK.

**Project demo:** [Watch on YouTube](https://youtu.be/rWYVMZHHxxk)

