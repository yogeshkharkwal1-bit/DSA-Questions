# DSA Questions

A collection of beginner-friendly Java implementations and practice solutions for common Data Structures and Algorithms topics. The repository currently focuses on array operations, number and function-based logic, and Java pattern problems.

## Topics

### Arrays

[`Array/ArrayOperations.java`](Array/ArrayOperations.java) includes:

- Linear search
- Finding the largest element
- Binary search on a sorted array
- In-place array reversal
- Printing pairs
- Printing all subarrays

The default `main` method prints every subarray of a sample array.

### Functions and Logic

[`Function/Logic.java`](Function/Logic.java) includes:

- Factorial calculation
- Sum of the first `n` natural numbers
- Binary-to-decimal conversion
- Decimal-to-binary conversion

The default `main` method demonstrates each utility with sample inputs.

### Pattern Problems

[`Function/pattern.java`](Function/pattern.java) contains implementations for:

- Half and inverted pyramids
- Alphabet and number triangles
- Hollow rectangles
- 0–1 triangles
- Butterfly patterns
- Solid and hollow rhombus patterns
- Diamond patterns

The default `main` method prints a diamond pattern with five rows on each side.

## Project Structure

```text
DSA-Questions/
├── Array/
│   └── ArrayOperations.java
├── Function/
│   ├── Logic.java
│   └── pattern.java
└── README.md
```

## Requirements

- Java Development Kit (JDK) 8 or later

## Run the Programs

Clone the repository:

```bash
git clone https://github.com/yogeshkharkwal1-bit/DSA-Questions.git
cd DSA-Questions
```

Run array operations:

```bash
javac Array/ArrayOperations.java
java Array.ArrayOperations
```

Run function and logic examples:

```bash
javac Function/Logic.java
java Logic
```

Run pattern examples:

```bash
javac Function/pattern.java
java pattern
```

## Using the Methods

The classes expose several `public static` methods that can be reused independently. For example:

```java
import Array.ArrayOperations;

int[] values = {10, 20, 30, 40};

int index = ArrayOperations.linearSearch(values, 30);
int largest = ArrayOperations.largestNum(values);
```

```java
long answer = Logic.factorial(5);
String binary = Logic.decimalToBinary(13);
```

## Contributing

Contributions are welcome. You can:

1. Add implementations for new DSA topics.
2. Improve existing methods or input validation.
3. Add clear comments and meaningful example output.
4. Organize solutions into topic-specific folders.

Please keep code formatted consistently and describe the problem and approach in comments or documentation.

## License

No license has been specified for this repository. All rights remain with the repository owner unless a license is added.
