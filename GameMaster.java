import java.util.ArrayList;
import java.util.Scanner;

public class GameMaster {

    static ArrayList<Participant> allParticipants = new ArrayList<Participant>();

    public static void main(String[] args) throws Exception {
        
        //TestGift();
        //TestGiftBarrel();
        //TestParticipant();

        Scanner scnr = new Scanner(System.in);
        GiftBarrel myBarrel = new GiftBarrel();

        System.out.println("Enter number of participants: ");
        int numP = Integer.parseInt(scnr.nextLine());
        System.out.println();

        for(int i = 0; i < numP; i++ ) {
            allParticipants.add(new Participant());

            System.out.println("Enter name of participant: ");
            String name = scnr.nextLine();
            allParticipants.get(i).setNameOfParticipant(name);
            System.out.println();
        }

        for (int i = 0; i < numP; i++) {
            for (int x = 0; x < 3; x++){
                allParticipants.get(i).addGiftToParticipant(myBarrel.getAndRemoveAGiftCardFromBarrel());
            }
        }

        for (int i = 0; i < numP; i++) {
            System.out.println("Receivers name: " + allParticipants.get(i).getNameOfParticipant());
            allParticipants.get(i).showAllGifts();
            System.out.println();
        }
        
         scnr.close();

    }

public static void TestGift() throws Exception{
          GiftCard myGiftCard = new GiftCard(null,
          null, 0, 0);
          
          myGiftCard.setCardCategory("my giftcard category");
          myGiftCard.setCardCompany("my giftcard company name");
          myGiftCard.setCardValue(35.50);
          myGiftCard.setCardPoints(2);
          
          System.out.print(myGiftCard.getCardCompany() + ", ");
          System.out.print(myGiftCard.getCardCategory() + ", ");
          System.out.print(myGiftCard.getCardValue() + ", ");
          System.out.println(myGiftCard.getCardPoints());
          
          GiftCard myGiftCard2 = new GiftCard("My other giftcard category",
          "my other giftcard company", 150.00, 2);
          
          System.out.println();
          System.out.print(myGiftCard2.getCardCategory() + ", ");
          System.out.print(myGiftCard2.getCardCompany() + ", ");
          System.out.print(myGiftCard2.getCardValue() + ", ");
          System.out.println(myGiftCard2.getCardValue());
          }

public static void TestGiftBarrel() throws Exception{
         GiftBarrel myGiftBarrel = new GiftBarrel();

        for(int i = 0; i < 5; i++){
            System.out.print(myGiftBarrel.getAndRemoveAGiftCardFromBarrel().getCardCompany() + ", ");
            System.out.print(myGiftBarrel.getAndRemoveAGiftCardFromBarrel().getCardCategory() + ", ");
            System.out.print(myGiftBarrel.getAndRemoveAGiftCardFromBarrel().getCardValue() + ", ");
            System.out.println(myGiftBarrel.getAndRemoveAGiftCardFromBarrel().getCardPoints());
        }
     }

public static void TestParticipant() throws Exception {
    
        GiftBarrel myGiftBarrel = new GiftBarrel(); 
        Participant myParticipant = new Participant();
        
        Scanner scnr = new Scanner(System.in);

        System.out.print("Enter number of giftcards per participant: ");

        int num = scnr.nextInt();

        for (int i = 0; i < num; i++){
            GiftCard tempCard = myGiftBarrel.getAndRemoveAGiftCardFromBarrel();
            myParticipant.addGiftToParticipant(tempCard);
        }
        scnr.close();

        myParticipant.showAllGifts();
        
    }


}
