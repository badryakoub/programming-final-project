# Badr Ait Yakoub #2646490

## Student Gradebook

I built this Java program for my Introduction to Programming final project. A student can register for a course or drop it. The gradebook keeps each student's scores together when the class list changes.

The example in `Main` registers three students in Programming 1. It generates new scores on each run and prints a table. The last column shows each student's final grade. The bottom row shows the class average for each assignment and exam.

## Run the program

1. Open the folder that contains `pom.xml` in IntelliJ IDEA.
2. Set the project SDK to JDK 26 and let Maven load the dependencies.
3. Open [Main.java](src/main/java/org/example/Main.java) and run `Main.main()`.

The example runs automatically. Run it again to see a different set of scores.

## How final grades work

| Assignment 01 | Assignment 02 | Assignment 03 | Exam 01 | Exam 02 |
| ---: | ---: | ---: | ---: | ---: |
| 10% | 15% | 15% | 25% | 35% |

The program checks that the weights add up to 100%. It multiplies each score by its weight, adds the results and rounds once at the end.

For example, a student who scores 80 on all three assignments, 72 on Exam 01 and 90 on Exam 02 earns **82**.

`80 × 0.10 + 80 × 0.15 + 80 × 0.15 + 72 × 0.25 + 90 × 0.35 = 81.5`

## Run the tests

In IntelliJ, open **Maven → Lifecycle** and double-click **test**. If Maven is installed on your computer, you can also run `mvn test` from the project folder.

The JUnit tests check postal codes, department names, title case, IDs, course registration, dropped courses and grade calculations. The grade tests use fixed scores so the expected results stay the same on every run.

## UML class diagram

[Open the full-size diagram](ClassDiagram.png)

![The Student Gradebook classes, their fields and methods, and the relationships between them](ClassDiagram.png)
