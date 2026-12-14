# Card Game - Java OOP

A simple Java program that creates a deck of 52 cards and searches for a card.

This is a lab exercise for the Object Oriented Programming course (Week 8) at Al-Zaytoonah University of Jordan.

## What the program does

1. Creates 52 cards: 13 cards for each type (K, S, B, D), numbered from 1 to 13.
2. Prints all the cards.
3. Asks the user to enter a card number and a card type.
4. Searches for the card in the array.
5. If the card is found, it prints the card, its index and its value. If not, it prints "Card not found".

## Files

- `Card.java` - The Card class. It has a number, a type, getters, setters, `getValue()` and `toString()`.
- `CardTest.java` - The main class. It creates the cards, reads the input and searches for the card.

## How to run

1. Open the project in NetBeans or any Java IDE.
2. Run `CardTest.java`.
3. Enter a number (1 - 13) and a type (K, S, B or D).

