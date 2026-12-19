# Test Task

## Tasks

1. **Completed:** Valid parentheses counter
   - The program reads a non-negative integer `N`.
   - It calculates the number of valid bracket expressions containing `N` opening and `N` closing parentheses.
   - The result is the Catalan number `C(N)`.
   - `BigInteger` is used so that results remain accurate for large values.
   - For `N = 1`, `N = 2`, and `N = 5`, the results are `1`, `2`, and `42`.
   - Run:
     ```bash
     javac Main.java
     java Main
     ```
2. **Completed:** Minimum transportation cost
   - The program reads city names, direct connections, and route queries.
   - City names are mapped to numeric indexes.
   - Dijkstra's algorithm calculates minimum transportation costs.
   - Distances are cached for repeated queries from the same source city.
   - Run:
     ```bash
     javac Task2.java
     java Task2
     ```
3. **Completed:** Sum of digits in 100!
   - The program calculates `100!` with `BigInteger`.
   - It converts the factorial to a string and sums all digits.
   - The expected result is `648`.
   - Run:
     ```bash
     javac Task3.java
     java Task3
     ```