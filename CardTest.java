package edu.zuj.oop.week8.lecture1;

import java.util.Scanner;

public class CardTest {

    public static void main(String[] args) {
     Card cards[] = new Card[52];
     int counter = 0;

        for (int i = 0; i < 13; i++) {
            cards[counter++] = new Card(i + 1, "K");}
        
        for (int i = 0; i < 13; i++) {
            cards[counter++] = new Card(i + 1, "S");}
        
        for (int i = 0; i < 13; i++) {
            cards[counter++] = new Card(i + 1, "B");}

        
        for (int i = 0; i < 13; i++) {
            cards[counter++] = new Card(i + 1, "D");}
        

        for (int i = 0; i < cards.length; i++) {
            System.out.println(cards[i]);}
        

        Scanner s = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = s.nextInt();
        System.out.print("Enter type: ");
        String type = s.next().toUpperCase();

        boolean found = false;
        for (int i = 0; i < cards.length; i++) {
         if (cards[i].getNumber() == number && cards[i].getType().equals(type)) {
          System.out.println("Card found at index " + i + ": " + cards[i]);
          System.out.println("Value = " + cards[i].getValue());
          found = true;
          break;}}
      
        if (!found) {
            System.out.println("Card not found");}
        
    }}
