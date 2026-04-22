#!/bin/bash
mkdir -p bin
javac -d bin src/usecase/BookLinkedList.java src/Main.java
java -cp bin Main
