#!/bin/bash
# Check if mysql-connector-j is in lib folder
if ! ls lib/mysql-connector-j*.jar 1> /dev/null 2>&1; then
    echo "Warning: mysql-connector-j jar not found in lib/."
    echo "Please download it from maven central and place it in the lib folder to connect to MySQL."
    # We will attempt to run anyway, but it will fail at runtime if DB access is invoked
fi

mkdir -p out
javac -sourcepath src -d out $(find src -name "*.java")
java -cp "out:lib/*" Main
