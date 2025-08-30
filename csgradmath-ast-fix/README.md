# CSGradMath AST Fixer

This module demonstrates using JavaParser to repair the buggy `CSGradMath` class.

## Build

Run Maven in this directory to compile the code and create the application JAR:

```bash
mvn package
```

## Run

Invoke the fixer with the path to the Java file you want to fix.  Ensure the
application JAR and the JavaParser dependency are on the classpath:

```bash
java -cp target/csgradmath-ast-fix-1.0-SNAPSHOT.jar:$HOME/.m2/repository/com/github/javaparser/javaparser-core/3.25.10/javaparser-core-3.25.10.jar astfix.ASTFixer <path-to-CSGradMath.java>
```

The tool prints the rewritten source and also writes `CSGradMath.fixed.java`
next to the input file.

## Example

Input `CSGradMath.java`:

```java
public class CSGradMath {
    public int Add(int a, int b){
        int sum = 0;
        return sum;
    }
    public int Subtract(int a, int b){
        int ans = 0;
        ans = a - b;
        ans = ans - 1;
        return ans;
    }
}
```

Running the fixer produces `CSGradMath.fixed.java`:

```java
public class CSGradMath {
    public int Add(int a, int b){
        int sum = 0;
        sum = a + b;
        return sum;
    }
    public int Subtract(int a, int b){
        int ans = 0;
        ans = a - b;
        return ans;
    }
}
```
