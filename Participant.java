import java.util.ArrayList;

public class Participant {
            //Properties and Attributes
    private ArrayList<GiftCard> recievedGifts = new ArrayList<GiftCard>();
    private String nameOfParticipant;

    // Getters and Setters
    public ArrayList<GiftCard> getAllReceivedGifts(){
        return this.recievedGifts;
    }

    public void setAllReceivedGifts(ArrayList<GiftCard> receivedGifts){
        this.recievedGifts = receivedGifts;
    }

    public String getNameOfParticipant(){
        return this.nameOfParticipant;
    }

    public void setNameOfParticipant(String nameOfParticipant){
         this.nameOfParticipant = nameOfParticipant;
    }
//////////////// Methods and Actions /////////////////////////
    
    public GiftCard getAndRemoveAGiftFromParticipant(int giftcardIndex){
        return recievedGifts.remove(giftcardIndex);
    }

    public void addGiftToParticipant(GiftCard singleCard){
        recievedGifts.add(singleCard);
    }

    public void showAllGifts(){

        for (int i = 0; i < recievedGifts.size(); i++){
            
            System.out.print(" Giver's Name: " + recievedGifts.get(i).getCardCompany());
            System.out.print(" | Giftcard Description: " + recievedGifts.get(i).getCardCategory());
            System.out.print(" | Value of Giftcard: " + recievedGifts.get(i).getCardValue());
            System.out.print(" | Points of Giftcard: " + recievedGifts.get(i).getCardPoints());
            System.out.println();
        }
    }
}
