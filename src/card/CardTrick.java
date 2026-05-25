/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package card;
import java.util.Scanner;
import java.util.Random;

/**
 * A class that fills a magic hand of 7 cards with random Card Objects
 * and then asks the user to pick a card and searches the array of cards
 * for the match to the user's card. To be used as starting code in ICE 1
 * @author srinivsi
 * Emmanuel Mendoza
 */
public class CardTrick {
    
    public static void main(String[] args)
    {
        Card[] magicHand = new Card[7];
        Random rand = new Random();
        Scanner k = new Scanner(System.in);
        
        for (int i=0; i<magicHand.length; i++)
        {
            Card c = new Card();
            c.setValue(rand.nextInt(13)+1);
            c.setSuit(Card.SUITS[rand.nextInt(4)]);
            magicHand[i] = c;
            System.out.println(c.getSuit() + " " + c.getValue());
        }
        
        //insert code to ask the user for Card value and suit, create their card
        System.out.println("Enter the value of the card (1-13): ");
        int value = k.nextInt();
        System.out.println("Enter the suit type (0=Hearts, 1=Diamonds, 2=Clubs, 3=Clubs): ");
        int suit = k.nextInt();
        Card userCard = new Card();
        userCard.setValue(value);
        userCard.setSuit(Card.SUITS[suit]);
        
        // and search magicHand here
        int match = 0;
        for (int i = 0; i < magicHand.length; i++){
            if (magicHand[i].getValue() ==  userCard.getValue() && magicHand[i].getSuit().equals(userCard.getSuit())) {
                match++;
            }
        }
        
        //Then report the result here
        if (match > 0){
            System.out.println("Your card is in the magic hand");
        }
        else {
            System.out.println("Sorry, your card is not in the magic hand");
        }
        // add one luckcard hard code 2,clubs
        magicHand[0].setValue(2);
        magicHand[0].setSuit("Clubs");
    }
    
}
