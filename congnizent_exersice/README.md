# Core_Java_Exercises — Quick Run Guide

This repository contains small Java exercises, each in its own folder. Each exercise is a single, package-less Java class with a `main` method.

Prerequisites
- JDK 11+ installed and `javac`/`java` available on your PATH.

Compile & run one exercise (recommended)
1. Change into the exercise folder, compile, then run. Example for `ArraySum`:

```bash
cd ArraySum
javac ArraySum.java
java ArraySum
```

Compile all exercises (bulk)
```bash
# Compiles every .java file found (class files are placed alongside sources)
find . -name "*.java" -maxdepth 3 -print | while read -r f; do javac "$f"; done

# To run an exercise after bulk compilation, cd into its folder and run the class by name:
cd ArrayList
java ArrayListDemo
```

Notes
- Classes are in the default package and placed in separate folders; run them by changing to that folder first. 
- If you want a single build/run step later, I can add a simple `build.sh` script or a Maven/Gradle configuration.

Examples to try first
- `ArrayList/ArrayListDemo.java` — demonstrates `ArrayList` usage.
- `ArraySum/ArraySum.java` — sums an int array.
- `StringReversal/StringReversal.java` — manual & StringBuilder reversal examples.

If you want, I can: add a `build.sh`, convert exercises to packages for easier bulk runs, or run one example now and show the output. Which would you like next?
