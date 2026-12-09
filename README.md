# QMPST Typing Checker
A Java-based tool for parsing and type-checking quantum multiparty session types (QMPST).

## Building the project
The project can be compiled using the Java compiler (Java Development Kit (JDK) 17 or later) using the command line:
```bash
mkdir -p bin
javac -cp "lib/antlr-4.13.2-complete.jar" -d bin $(find src -name "*.java")
```
Or, for Windows OS,
```bash
mkdir -p bin
javac -cp "lib/antlr-4.13.2-complete.jar" -d bin (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
```
This creates the ".class" object files from the source files found in "./src". Then to run the application, for Linux/Mac:
```bash
java -cp "bin:lib/antlr-4.13.2-complete.jar" QMPST_TypingChecker
```
else, for Windows OS:
```bash
java -cp "bin;lib/antlr-4.13.2-complete.jar" QMPST_TypingChecker
```

### Modifying the grammars
If you want to modify the ANTLR grammars, you have to recompile the auto-generated ANTLR source code after every modification.
To do this, you must have installed the ANTLR4 Tool, and run the command, from the root directory of the project:
```bash
antlr4 ./src/GRAMMAR-NAME.g4 -visitor
```
Replacing "GRAMMARNAME" with the name of the modified grammar.

## Tests
Some premade tests are found in the directory "./tests". One can use these to check the correct Typing of some Systems.
"test1.txt" and "ProgramTest1", for example, correspond to the quantum teleportation protocol found in literature.

## Precompiled Version
A precompiled JAR file is also provided in the repository.

To run it, make sure Java 19 or later is installed and execute:
```bash
java -jar QMPST_TypingChecker.jar
```
No additional compilation steps are required when using the precompiled version.

[![DOI](https://zenodo.org/badge/1184540116.svg)](https://doi.org/10.5281/zenodo.24469817)