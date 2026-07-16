#!/bin/sh
javac -sourcepath src/main/java -d out src/main/java/edu/mipt/Main.java
jar -c -f app.jar -e edu.mipt.Main -C out .
java -jar app.jar
