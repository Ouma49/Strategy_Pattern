# Strategy Pattern (Java) - Example Implementation

## Overview

The Strategy pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

This repository contains a small, runnable Java example of the Strategy pattern. The package is `org.bank` and the main demo is in `Main.java`.

## Diagram

Below are two representations: a clean ASCII diagram for quick reading and an optional PlantUML block you can render if you use PlantUML.

Textual (ASCII) UML

```
        +----------------------------+
        |          Context           |
        |--------------------------- |
        | - strategy: Strategy       |
        | + setStrategy(s:Strategy)  |
        | + executeStrategy(): void  |
        +----------------------------+
                        |
                        v
        +----------------------------+
        | <<interface>> Strategy     |
        |----------------------------|
        | + execute(): void          |
        | + getName(): String        |
        +----------------------------+
             /          |           \
            /           |            \
 +-----------+ +-----------+ +-----------+
 |StrategyImpl1|StrategyImpl2|StrategyImpl3|
 +-----------+ +-----------+ +-----------+
            \           |            /
             \          |           /
        +----------------------------+
        |   DefaultStrategyImpl      |
        +----------------------------+
```



## Goals of the Pattern

- Decouple clients from concrete algorithm implementations.
- Allow runtime selection and swapping of algorithms/behaviours.
- Promote single responsibility and open/closed principles.

## How the provided code works

- `Strategy` is an interface (declares `execute()` and `getName()`).
- `StrategyImpl1`, `StrategyImpl2`, `StrategyImpl3`, and `DefaultStrategyImpl` implement `Strategy`.
- `Context` holds a `Strategy` reference. You can set the strategy with `setStrategy(...)` and run it with `executeStrategy()`.
- `Main` runs a small interactive console: users choose 1/2/3 to select a strategy, or 0 to use the default strategy and exit.

## Files

- `src/main/java/org/bank/Strategy.java` - the strategy interface.
- `src/main/java/org/bank/StrategyImpl1.java` - concrete strategy 1.
- `src/main/java/org/bank/StrategyImpl2.java` - concrete strategy 2.
- `src/main/java/org/bank/StrategyImpl3.java` - concrete strategy 3.
- `src/main/java/org/bank/DefaultStrategyImpl.java` - fallback/default strategy.
- `src/main/java/org/bank/Context.java` - client that uses a Strategy.
- `src/main/java/org/bank/Main.java` - interactive demo.

## How to build and run

You can compile and run with plain `javac` and `java`.

From the repository root (Windows PowerShell):

```powershell
javac -d out $(Get-ChildItem -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })
java -cp out org.bank.Main
```

Or run with Maven (if `mvn` is available). This assumes the `pom.xml` compiles the sources.

```powershell
mvn compile
mvn exec:java -Dexec.mainClass="org.bank.Main"
```

## Example usage

Run the program, then type `1`, `2`, or `3` to pick a strategy. Type `0` to run the default strategy and exit.

Sample interaction (short):

```
Strategy Pattern Demo

Choose strategy (1,2,3) or 0 to use default and exit:
1 - Strategy 1
2 - Strategy 2
3 - Strategy 3
0 - Default / Exit
Your choice: 1
Creation d'un nouvel objet de Strategy 1
+++++++++ Strategy 1 ++++++++++
Performing algorithm variant 1...
==============================

Your choice: 0
[DefaultStrategy] No specific strategy chosen. Running default behaviour.
Exiting demo.
```

## Demo output (longer session)

Below is a representative console session that matches the screenshot you provided. It shows selecting strategies 1, 2 and 3 in sequence and their outputs.

```text
Choose strategy (1,2,3) or 0 to use default and exit:
1 - Strategy 1
2 - Strategy 2
3 - Strategy 3
0 - Default / Exit
Your choice: 1
Creation d'un nouvel objet de Strategy 1
+++++++++ Strategy 1 ++++++++++
Performing algorithm variant 1...
==============================

Choose strategy (1,2,3) or 0 to use default and exit:
1 - Strategy 1
2 - Strategy 2
3 - Strategy 3
0 - Default / Exit
Your choice: 2
Creation d'un nouvel objet de Strategy 2
+++++++++ Strategy 2 ++++++++++
Performing algorithm variant 2...
==============================

Choose strategy (1,2,3) or 0 to use default and exit:
1 - Strategy 1
2 - Strategy 2
3 - Strategy 3
0 - Default / Exit
Your choice: 3
Creation d'un nouvel objet de Strategy 3
+++++++++ Strategy 3 ++++++++++
Performing algorithm variant 3...
==============================

Choose strategy (1,2,3) or 0 to use default and exit:
1 - Strategy 1
2 - Strategy 2
3 - Strategy 3
0 - Default / Exit
Your choice: 0
[DefaultStrategy] No specific strategy chosen. Running default behaviour.
Exiting demo.
```

## Advantages

- Behavior is interchangeable at runtime.
- Avoids large conditional statements for algorithm selection.
- Clean separation of concerns.

## Disadvantages

- Increases number of classes.
- Client must be aware of different strategies or selection mechanism.

---

