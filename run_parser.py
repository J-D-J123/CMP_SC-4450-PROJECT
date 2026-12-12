import sys, importlib
from antlr4 import FileStream, CommonTokenStream

def main(n):
    folder = f"deliverable{n}"
    sys.path.insert(0, folder)  # so the generated files can be imported

    lexer_mod = importlib.import_module(f"deliverable{n}Lexer")
    parser_mod = importlib.import_module(f"deliverable{n}Parser")
    Lexer = getattr(lexer_mod, f"deliverable{n}Lexer")
    Parser = getattr(parser_mod, f"deliverable{n}Parser")

    path = f"{folder}/project_deliverable_{n}.py"
    tokens = CommonTokenStream(Lexer(FileStream(path, encoding="utf-8")))
    parser = Parser(tokens)
    tree = parser.program()  # start rule

    if parser.getNumberOfSyntaxErrors() == 0:
        print(tree.toStringTree(recog=parser))
    else:
        print("Parsing failed: syntax errors found.")

if __name__ == "__main__":
    main(sys.argv[1])
