# SushiStream

## How to Run SushiStream

From the project root (`/.../group63):

```bash


#run whole pipeline
mkdir -p target/classes
javac -cp "lib/gson-2.10.1.jar" -d target/classes $(find src/main/java -name "*.java")
java -cp "lib/gson-2.10.1.jar:target/classes:src/main/resources" com.sushistream.Main

