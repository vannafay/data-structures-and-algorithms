# 🌟 Data Structures and Algorithms

A curated collection of Java projects completed while studying **data structures and algorithms** at Appalachian State University.

This repository demonstrates foundational computer science concepts through practical implementations, including stacks, hash tables, binary search trees, recursion, backtracking, depth-first search, and breadth-first search.

## 🛠️ Technologies and Concepts

### Languages and Tools

- Java
- Git and GitHub
- Command-line development
- File input and output

### Computer Science Concepts

- Object-Oriented Programming
- Data Structures and Algorithms
- Stacks and Queues
- Hash Tables and Hash Maps
- Binary Search Trees
- Binary Heaps and Priority Queues
- Recursion and Backtracking
- Breadth-First Search
- Depth-First Search
- Grid and Graph Traversal
- Algorithmic Problem-Solving

## 📚 Projects

### 🧪 Stack-Based Molecular Mass Calculator

📁 **Location:** `stack-molecular-mass`

Uses a custom integer stack to process molecular formulas and calculate their molecular mass.

#### Key Concepts

- Stack implementation
- Expression processing
- Input parsing
- Object-oriented programming

#### Files

- `IntStack.java`
- `MolecularMass.java`

### 📍 Spatial Hashing: Closest Pair

📁 **Location:** `spatial-hashing-closest-pair`

Processes a collection of points to solve a closest-pair problem using spatial organization techniques.

#### Key Concepts

- Spatial hashing
- Coordinate processing
- File input
- Algorithm design

#### Files

- `Closest.java`
- `points.txt`
- `closest.txt`

### 🔤 Hash Table Spell Checker

📁 **Location:** `hash-table-spell-checker`

Implements a string set and uses it to identify spelling errors with a dictionary-based spell checker.

#### Key Concepts

- Hash tables
- String processing
- Set operations
- File input
- Dictionary lookup

#### Files

- `StringSet.java`
- `SpellChecker.java`
- `dictionary.txt`

### ✈️ Binary Search Tree Runway Reservation System

📁 **Location:** `binary-search-tree-runway`

Uses a binary search tree to manage flight requests and determine whether requested runway reservation times can be accepted.

#### Key Concepts

- Binary search trees
- Nodes and tree traversal
- Searching and insertion
- Object-oriented design
- File-based test cases

#### Files

- `BST.java`
- `Node.java`
- `Flight.java`
- `RunwayReservation.java`
- Input and expected-output test files

### 📊 Binary Heap Online Median

📁 **Location:** `binary-heap-online-median`

Contains test cases associated with an online median problem based on binary-heap operations.

> **Note:** The original Java source code is not currently included. The available input and expected-output files are preserved for reference.

#### Key Concepts

- Binary heaps
- Priority queues
- Online algorithms
- Median calculation

### 🔢 Collatz Sequence

📁 **Location:** `recursion/collatz`

Uses recursion and memoization to calculate Collatz sequence lengths and find the number with the greatest Collatz length within a specified range.

#### Key Concepts

- Recursion
- Memoization
- Hash maps
- Range processing

#### File

- `Collatz.java`

### ♛ N-Queens

📁 **Location:** `recursion/n-queens`

Uses recursive backtracking to count valid arrangements of queens on an N-by-N chessboard.

#### Key Concepts

- Recursion
- Backtracking
- Constraint checking
- Combinatorial search

#### File

- `NQueens.java`

### 🏝️ Island Counter

📁 **Location:** `graph-traversal-islands`

Counts connected islands in a two-dimensional map using recursive depth-first search. Connections are checked horizontally, vertically, and diagonally.

#### Key Concepts

- Depth-first search
- Grid traversal
- Recursion
- Visited-state tracking
- File input

#### Files

- `Islands.java`
- `map-sample.txt`

### 🏗️ Building Permit Cost

📁 **Location:** `binary-search-tree-permit-cost`

Uses a binary search tree and predecessor searches to calculate permit costs from existing and requested building heights.

#### Key Concepts

- Binary search trees
- Recursive insertion
- Predecessor search
- Sequential data processing

#### File

- `Heights.java`

### 🪣 Water Jugs

📁 **Location:** `graph-search/water-jugs`

Searches through possible water-jug states to determine whether a target amount can be measured.

#### Key Concepts

- Depth-first search
- State-space exploration
- Recursion
- Visited-state tracking

#### File

- `Jugs.java`

### 🪜 Word Ladder

📁 **Location:** `graph-search/word-ladder`

Uses breadth-first search to find a sequence connecting two four-letter words. Each step changes one character and must produce another valid dictionary word.

#### Key Concepts

- Breadth-first search
- Queues
- Hash maps
- Predecessor tracking
- Path reconstruction

#### Files

- `WordLadder.java`
- `dictionary4.txt`

## 🗂️ Repository Structure

```text
data-structures-and-algorithms/
├── stack-molecular-mass/
├── spatial-hashing-closest-pair/
├── hash-table-spell-checker/
├── binary-search-tree-runway/
├── binary-heap-online-median/
├── binary-search-tree-permit-cost/
├── recursion/
│   ├── collatz/
│   └── n-queens/
├── graph-traversal-islands/
└── graph-search/
    ├── water-jugs/
    └── word-ladder/
```

Java source files retain their original `student` package declaration and are generally stored in each project's `src/student` directory.

Supporting inputs, expected outputs, dictionaries, and sample maps are stored in `data` or `tests` directories.

## ▶️ Running a Project

Each project is independent. Navigate to the individual project directory before compiling it.

For example, to compile and run the Collatz project:

```bash
javac -d out src/student/Collatz.java
java -cp out student.Collatz
```

Some projects require input files or command-line arguments.

For example, `WordLadder` expects the dictionary path as its first argument:

```bash
javac -d out src/student/WordLadder.java
java -cp out student.WordLadder data/dictionary4.txt
```

Exact execution requirements may vary by project.

## 🎓 Academic Attribution

These projects were completed by **Savannah Heafner** as part of data structures and algorithms coursework at Appalachian State University.

This repository is intended to document personal learning, programming experience, and completed implementations. Assignment instructions and course-provided PDFs are intentionally excluded.

Supporting files may include course-provided input data, dictionaries, or test cases where required to demonstrate the programs.

Where a project involved collaboration or starter code, the original attribution should be retained in that project's documentation and source files.

## 👩‍💻 Author

**Savannah Heafner**  
B.S. Computer Science  
Appalachian State University  

🔗 [GitHub Profile](https://github.com/vannafay)
