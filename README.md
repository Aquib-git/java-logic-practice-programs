# LogicalPractisQuestion - Java Logic Practice Programs

A collection of small, self-contained Java programs for practicing basic programming logic
(common interview warm-up questions). Plain Java, no build tool or dependencies.

## Programs

| Program | What it does | Example |
|---------|--------------|---------|
| `ReverseNumber` | Reads an integer and reverses its digits using `% 10` and `/ 10` | `12345` -> `54321` |
| `SwapTwoNumber` | Swaps two integers; shows 5 techniques (temp variable, `+`/`-`, `*`/`/`, XOR, one-line `b = a + b - (a = b)`) | `a=10, b=20` -> `a=20, b=10` |

Each source file contains a short explanation of the algorithm in its Javadoc.

## Tech Stack

- Java 17 (Eclipse project, `module-info.java` declares module `LogicalPractisQuestion`)

## Project Structure

```
src/
├── module-info.java
└── com/LogicalQuestions/
    ├── ReverseNumber.java
    └── SwapTwoNumber.java
```

## Run

From the project root:

```bash
javac -d out src/module-info.java src/com/LogicalQuestions/*.java
java -p out -m LogicalPractisQuestion/com.LogicalQuestions.ReverseNumber
java -p out -m LogicalPractisQuestion/com.LogicalQuestions.SwapTwoNumber
```

Or import the folder into Eclipse / IntelliJ and run any class with a `main` method.
