
# 🚀 HashMap in Java

<p align="center">
  <b>A collection of Java programs demonstrating HashMap concepts, operations, implementation, and problem-solving using HashMaps.</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java" />
  <img src="https://img.shields.io/badge/Topic-HashMap-blue?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Status-Learning-success?style=for-the-badge" />
</p>

---

## 📌 About This Repository

This repository contains Java programs focused on understanding and implementing **HashMap**, one of the most important data structures in Java.

It covers basic HashMap operations using Java's built-in `HashMap` class, a custom HashMap implementation from scratch, and problem-solving using HashMaps.

The main goal is to understand how HashMaps work internally and how they can be used to solve programming problems efficiently.

---

## 📂 Repository Contents

| File Name | Description |
|---|---|
| `HashMapCode.java` | Custom HashMap implementation using Generics, LinkedList, Hashing, and Rehashing. |
| `Hashmap.java` | Demonstrates built-in Java HashMap operations. |
| `MajorityElement.java` | Finds elements appearing more than `n/3` times using HashMap. |

---

## 🧠 Concepts Covered

### 1. Custom HashMap Implementation

Implemented a generic HashMap from scratch using Java.

**Features:**
- Generic key-value pairs (`HashMap<K, V>`)
- Hash Function
- Collision Handling using Separate Chaining
- LinkedList-based Buckets
- Rehashing when the load factor exceeds 2.0
- Key insertion and updating
- Value retrieval
- Key searching
- Key removal
- Retrieving all keys
- Checking whether the HashMap is empty

**Methods Implemented:**

| Method | Description |
|---|---|
| `put(key, value)` | Inserts a new key-value pair or updates an existing value. |
| `get(key)` | Returns the value associated with a key. |
| `containsKey(key)` | Checks whether a key exists. |
| `remove(key)` | Removes a key-value pair. |
| `keySet()` | Returns all keys. |
| `isEmpty()` | Checks whether the HashMap is empty. |
| `rehash()` | Increases bucket capacity and redistributes entries. |

### 2. Java Built-in HashMap

Demonstrates the use of Java's predefined `HashMap` class.

**Operations Covered:**
- Insertion using `put()`
- Updating existing values
- Searching using `containsKey()`
- Deletion using `remove()`
- Iteration using `entrySet()`
- Retrieving keys using `keySet()`

### 3. Majority Element Problem

Uses HashMap to find all elements that appear more than `n/3` times in an array.

**Approach:**
1. Traverse the array.
2. Store each element and its frequency in a HashMap.
3. Traverse the HashMap.
4. Print elements whose frequency is greater than `n/3`.

**Example:**

```java
int nums[] = {1, 2};
```

**Output:**
```text
1
2
```

---

## ⚙️ HashMap Working Principle

A HashMap stores data in key-value pairs.

The custom implementation in this repository uses:

- **Hash Function:** Converts a key into a bucket index.
- **Buckets:** Stores entries in an array of LinkedLists.
- **Collision Handling:** Uses Separate Chaining.
- **Rehashing:** Doubles the bucket capacity when the load factor exceeds the specified threshold.

### HashMap Structure

```text
             HashMap
                |
          Array of Buckets
                |
       ---------------------
       |    |    |    |
      B0   B1   B2   B3
       |    |    |    |
      LL   LL   LL   LL
       |    |    |    |
     Nodes Nodes Nodes Nodes
```

---

## ⏱️ Time Complexity

For the custom HashMap implementation:

| Operation | Average Case | Worst Case |
|---|---|---|
| `put()` | O(1)* | O(n) |
| `get()` | O(1)* | O(n) |
| `containsKey()` | O(1)* | O(n) |
| `remove()` | O(1)* | O(n) |
| `keySet()` | O(n) | O(n) |

\* Average-case performance assumes a reasonably distributed hash function and a controlled load factor.

**Note:** Rehashing takes additional time because existing entries need to be redistributed into the new buckets.

---

## ▶️ How to Run

### Prerequisites
- Java Development Kit (JDK)
- Any Java IDE (VS Code, IntelliJ IDEA, Eclipse) or terminal

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/HashMap.git
```

### Step 2: Navigate to the Project

```bash
cd HashMap
```

### Step 3: Compile and Run

**Custom HashMap:**

```bash
javac HashMapCode.java
java HashMapCode
```

**Built-in HashMap:**

```bash
javac Hashmap.java
java Hashmap
```

**Majority Element:**

```bash
javac MajorityElement.java
java MajorityElement
```

---

## 🎯 Learning Objectives

Through this repository, I aim to:

- Understand the internal working of HashMaps.
- Learn hashing and collision resolution.
- Implement data structures from scratch.
- Understand generics in Java.
- Improve problem-solving skills using HashMaps.
- Analyze time and space complexity.

---

## 🚀 Future Improvements

- Implement additional HashMap operations.
- Explore different collision resolution techniques.
- Solve more Data Structures and Algorithms problems using HashMaps.
- Improve the custom implementation with additional edge-case handling.

---

## 🤝 Contributions

Suggestions and improvements are always welcome!

Feel free to fork this repository, explore the code, and contribute.

---

## ⭐ Support

If you find this repository helpful for learning Java and Data Structures, consider giving it a ⭐!

---

<p align="center">
  <b>Happy Coding! 💻</b>
  <br>
  Made with ❤️ using Java
</p>
