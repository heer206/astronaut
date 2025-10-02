#!/bin/sh
mkdir -p out
javac -d out src/com/astronaut/schedule/*.java
echo "Built. Run: java -cp out com.astronaut.schedule.Main"
