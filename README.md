# SushiStream

## How to Run SushiStream

From the project root (`/.../group63):

```bash
# 1. Compile the Java files (requires the gson library)
mkdir -p target/classes
javac -cp "lib/gson-2.10.1.jar" -d target/classes $(find src/main/java -name "*.java")

# 2. Run the Main class (includes the compiled classes, gson library, and resources)
java -cp "lib/gson-2.10.1.jar:target/classes:src/main/resources" com.sushistream.Main
```
