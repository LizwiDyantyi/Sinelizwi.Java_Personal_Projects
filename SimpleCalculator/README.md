# Simple Calculator
A console program that lets the user add, subtract, multiply, or divide two numbers using a menu. It uses a switch statement to pick the operation and keeps running until the user chooses to exit.

**What it covers:** switch cases, methods, loops, input validation, and exception handling.

**Edge cases tested:**
- Invalid menu choices (letters, or numbers outside 1-5) ask the user to try again.
- Invalid number input asks the user to try again instead of crashing.
- Dividing by zero shows an error message.
- Numbers too large for a `double` (e.g. `1e308 * 10`) give `Infinity` instead of crashing.
