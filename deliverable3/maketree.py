import sys
from antlr4 import *
from deliverable3Lexer import deliverable3Lexer
from deliverable3Parser import deliverable3Parser

def main():

    filename = "deliverable3\project_deliverable_3.py"
    input_stream = FileStream(filename, encoding='utf-8')

    lexer = deliverable3Lexer(input_stream)
    stream = CommonTokenStream(lexer)

    parser = deliverable3Parser(stream)

    tree = parser.program()

    print(tree.toStringTree(recog=parser))

if __name__ == '__main__':
    main()
