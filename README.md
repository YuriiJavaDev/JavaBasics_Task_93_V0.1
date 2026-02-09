# Palindrome Checker (JavaBasics_Task_93_V0.1)

## 📖 Description
This project implements a palindrome check for character arrays. A palindrome is a sequence that reads the same forwards and backwards. This specific task demonstrates the **Array Reversal and Comparison** strategy.

## 📋 Requirements Compliance
**Check if a char array is a palindrome by comparing it with a second reversed array.**

**Requirements:**
- Initialize a `char` array with values `{'a', 'b', 'c', 'b', 'a'}`.
- Create a second `char` array of the same size.
- Fill the second array with elements of the first array in reverse order.
- Compare the two arrays using `Arrays.equals()`.
- Output the decision (true/false) to the console.

## 🚀 Architectural Stack
- **Data Duplication**: Creating a mirrored version of a data structure.
- **Comparison Logic**: Utilizing the `java.util.Arrays` utility class for deep equality checks.

## 🏗️ Implementation Details
- **Reverse Indexing Logic**: To map index `i` to its mirrored position, we use the formula `n - 1 - i`, where `n` is the length of the array.
- **Deep Equality**: Standard `==` comparison between arrays only checks if they are the same object in memory. To compare their *contents*, we must use `Arrays.equals()`.



## 📋 Expected result
```text
Original array: [a, b, c, b, a]
Reversed array: [a, b, c, b, a]
Is it a palindrome? true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── PalindromeChecker.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

import java.util.Arrays;

public class PalindromeChecker {
    public static void main(String[] args) {

        char[] original = {'a', 'b', 'c', 'b', 'a'};
        int n = original.length;
        char[] reversed = new char[n];

        for (int i = 0; i < n; i++) {
            reversed[i] = original[n - 1 - i];
        }

        boolean isPalindrome = Arrays.equals(original, reversed);

        System.out.println("Original array: " + Arrays.toString(original));
        System.out.println("Reversed array: " + Arrays.toString(reversed));
        System.out.println("Is it a palindrome? " + isPalindrome);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
