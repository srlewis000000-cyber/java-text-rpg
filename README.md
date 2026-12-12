# Java Text RPG

This is a text-based RPG I made for my CIS 240 (Application Design and Development) class at Colorado State University, Fall 2025.

## What it does

It's a character creation system for a fantasy RPG. You enter your hero's name, pick a race (Elf, Orc, or Human), and pick a class (Fighter, Mage, or Rogue). Each choice gives you a little flavor text about what that race/class is like.

## How to run it

You need Java installed. Then just compile and run:

```
javac RPG.java
java RPG
```

It runs in the terminal  -  just follow the prompts.

## Stuff I used / learned

- **Scanner** for reading user input from the console
- **do-while loops** to keep asking until you pick a valid option (1, 2, or 3)
- **try-catch blocks** to handle when someone types letters instead of numbers (NumberFormatException)
- **if/else chains** for the different race and class choices
- Basic input validation  -  it won't let you move on until you give a legit answer

Not the most complex thing ever but it was my first real project using exception handling and input validation together. The kingdom of Kumalala lives on.
