package com.kishan.kotlin_programming.control_flow

/*
### **Exercise 1: Grade Calculator with Bonus System (Beginner)**

Create a comprehensive grade calculation system.

**Requirements:**

- Write a function `calculateGrade(score: Int, attendance: Int, bonusActivities: Int): String`
- Base grade on score using ranges:
    - 90-100: A
    - 80-89: B
    - 70-79: C
    - 60-69: D
    - Below 60: F
- Use `if` expressions to apply bonuses:
    - If attendance >= 90%, bump grade up one letter (B becomes A, etc.)
    - If bonusActivities >= 3, add "+" to grade (B becomes B+)
    - Cannot bump F higher than D-
- Use `when` without argument to handle special cases:
    - Score > 100: return "Invalid score"
    - Score < 0: return "Invalid score"
    - Attendance < 0 or > 100: return "Invalid attendance"
- Return the final grade with a message: "Grade: A+ (Excellent work!)"
- Use ranges to categorize effort messages:
    - 95-100: "Excellent work!"
    - 85-94: "Great job!"
    - 70-84: "Good effort!"
    - 60-69: "Needs improvement"
    - Below 60: "Please see instructor"
- Test with at least 8 different scenarios covering all edge cases

**Think about:** How do `if` expressions make the bonus logic cleaner than statements?
* */