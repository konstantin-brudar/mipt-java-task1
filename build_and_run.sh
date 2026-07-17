#!/bin/sh
javac -sourcepath src/main/java -d out src/main/java/edu/mipt/Main.java
jar -c -f app.jar -e edu.mipt.Main -C out .
#javadoc -d doc -sourcepath src/main/java -subpackages edu.mipt
java -jar app.jar
