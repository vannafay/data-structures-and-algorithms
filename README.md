# Data Structures and Algorithms

A curated collection of Java programming projects completed while studying data structures and algorithms at Appalachian State University.

These projects demonstrate the implementation and application of stacks, hash tables, binary search trees, heaps, recursion, backtracking, depth-first search, breadth-first search, and other foundational computer science concepts.

## Technologies and Concepts

- Java
- Object-Oriented Programming
- Data Structures and Algorithms
- Recursion and Backtracking
- Hash Tables and Hash Maps
- Stacks
- Binary Search Trees
- Binary Heaps
- Graph and Grid Traversal
- Breadth-First Search
- Depth-First Search
- File Input and Output
- Algorithmic Problem Solving

## Projects

### Stack-Based Molecular Mass Calculator

**Location:** `stack-molecular-mass`

Uses a custom integer stack to process molecular formulas and calculate their molecular mass.

**Key concepts:**

- Stack implementation
- Expression processing
- Input parsing
- Object-oriented programming

**Source files:**

- `IntStack.java`
- `MolecularMass.java`

### Spatial Hashing: Closest Pair

**Location:** `spatial-hashing-closest-pair`

Processes a collection of points to solve a closest-pair problem using spatial organization techniques.

**Key concepts:**

- Spatial hashing
- Coordinate processing
- File input
- Algorithm design

**Source and data files:**

- `Closest.java`
- `points.txt`
- `closest.txt`

### Hash Table Spell Checker

**Location:** `hash-table-spell-checker`

Implements a string set and uses it to identify spelling errors with a dictionary-based spell checker.

**Key concepts:**

- Hash tables
- String processing
- Set operations
- File input
- Dictionary lookup

**Source and data files:**

- `StringSet.java`
- `SpellChecker.java`
- `dictionary.txt`

### Binary Search Tree Runway Reservation System

**Location:** `binary-search-tree-runway`

Uses a binary search tree to manage flight requests and determine whether requested runway reservation times can be accepted.

**Key concepts:**

- Binary search trees
- Nodes and tree traversal
- Searching and insertion
- Object-oriented design
- File-based test cases

**Source files:**

- `BST.java`
- `Node.java`
- `Flight.java`
- `RunwayReservation.java`

### Binary Heap Online Median

**Location:** `binary-heap-online-median`

Contains test cases associated with an online median problem based on binary-heap operations.

> The original Java source code is not currently included in this repository. The available input and expected-output files are preserved for reference.

**Key concepts:**

- Binary heaps
- Priority queues
- Online algorithms
- Median calculation

### Collatz Sequence

**Location:** `recursion/collatz`

Uses recursion and memoization to calculate Collatz sequence lengths and find the number with the greatest Collatz length within a specified range.

**Key concepts:**

- Recursion
- Memoization
- Hash maps
- Range processing

**Source file:**

- `Collatz.java`

### N-Queens

**Location:** `recursion/n-queens`

Uses recursive backtracking to count valid arrangements of queens on an N-by-N chessboard.

**Key concepts:**

- Recursion
- Backtracking
- Constraint checking
- Combinatorial search

**Source file:**

- `NQueens.java`

### Island Counter

**Location:** `graph-traversal-islands`

Counts connected islands in a two-dimensional map using recursive depth-first search. Connections are checked horizontally, vertically, and diagonally.

**Key concepts:**

- Depth-first search
- Grid traversal
- Recursion
- Visited-state tracking
- File input

**Source and data files:**

- `Islands.java`
- `map-sample.txt`

### Building Permit Cost

**Location:** `binary-search-tree-permit-cost`

Uses a binary search tree and predecessor searches to calculate permit costs from existing and requested building heights.

**Key concepts:**

- Binary search trees
- Recursive insertion
- Predecessor search
- Sequential data processing

**Source file:**

- `Heights.java`

### Water Jugs

**Location:** `graph-search/water-jugs`

Searches through possible water-jug states to determine whether a target amount can be measured.

**Key concepts:**

- Depth-first search
- State-space exploration
- Recursion
- Visited-state tracking

**Source file:**

- `Jugs.java`

### Word Ladder

**Location:** `graph-search/word-ladder`

Uses breadth-first search to find a sequence connecting two four-letter words. Each step changes one character and must produce another valid dictionary word.

**Key concepts:**

- Breadth-first search
- Queues
- Hash maps
- Predecessor tracking
- Path reconstruction

**Source and data files:**

- `WordLadder.java`
- `dictionary4.txt`

## Repository Structure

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
