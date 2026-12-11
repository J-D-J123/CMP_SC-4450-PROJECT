import sys
from antlr4 import *
# Replace 'deliverable3' with the actual prefix of your generated files
from deliverable3Lexer import deliverable3Lexer
from deliverable3Parser import deliverable3Parser

def main():

    filename = "deliverable3\project_deliverable_3.py"
    # 1. Provide your input text
    input_stream = FileStream(filename, encoding='utf-8')

    # 2. Instantiate the Lexer and Token Stream
    lexer = deliverable3Lexer(input_stream)
    stream = CommonTokenStream(lexer)

    # 3. Instantiate the Parser
    parser = deliverable3Parser(stream)

    # 4. Invoke your grammar's entry-point rule
    # (Replace 'startRule' with the actual name of your first grammar rule)
    tree = parser.program()

    # 5. Print the parse tree as a LISP-style text string
    print(tree.toStringTree(recog=parser))

if __name__ == '__main__':
    main()
