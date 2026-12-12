# Java Text RPG

A turn-based RPG that runs in the terminal. The Kingdom of Kumalala is under siege: you create a hero, fight through the siege camp and take on the Warlord.

This started as my CIS 240 (Application Design and Development) project at Colorado State University in Fall 2025. That version was the character creation part (name, lineage, role) with input validation. After the class it was extended into a full game with turn-based combat, leveling and an inventory.

## How to run it

You need Java 8 or newer.

```
javac *.java
java RPG
```

To replay the exact same run (same dice rolls), give it a number:

```
java RPG 42
```

## How it plays

- Pick a name, a lineage (Elf, Orc or Human) and a role (Fighter, Mage or Rogue). Each choice changes your starting stats or your special move.
- Between fights you decide what to do: march on, check your stats and bag, buy a potion or quit.
- In a fight, each turn you attack, use your special move, drink a potion or try to run. Then the enemy hits back.
- Winning gives XP and gold. Enough XP levels you up, which raises HP, attack and defense and heals you.
- Win 3 fights to reach the Warlord. You can't run from that one.

## How the code is organized

| File | What it does |
|---|---|
| `GameCharacter.java` | Abstract base class for anything that fights. Private HP, attack and defense, with getters, `takeDamage`, `heal` and `isAlive`. |
| `Hero.java` | Extends `GameCharacter`. Lineage, role, level, XP, gold, special moves and the inventory. |
| `Enemy.java` | Extends `GameCharacter`. XP and gold rewards, plus methods that build the siege enemies and the Warlord. |
| `Item.java`, `Inventory.java` | Healing potions and the hero's bag (an `ArrayList` of items). |
| `Battle.java` | The turn-based combat loop. |
| `Input.java` | Reads a menu choice and keeps asking until it's a valid number (the do-while and try-catch check from the original version). |
| `RPG.java` | `main()`: story intro, character creation and the game loop. |

## Concepts used

- Classes and objects
- Inheritance with an abstract class (`Hero` and `Enemy` both extend `GameCharacter`)
- Method overriding (`rollAttack` works differently for heroes and enemies)
- Encapsulation: private fields, getters, and protected setters that reject bad values
- `ArrayList` for the inventory
- Input validation with do-while loops and try-catch (`NumberFormatException`)
- `java.util.Random` for dice rolls, with an optional seed

The kingdom of Kumalala lives on.
