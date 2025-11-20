import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.io.*;

public class GiftBarrel {
    // Properties / Attributes
    private ArrayList<GiftCard> allGifts = new ArrayList<GiftCard>();

    // Getters and Setters
    public ArrayList<GiftCard> getAllGifts() {
        return this.allGifts;
    }

    public void setAllGifts(ArrayList<GiftCard> allGifts) {
        this.allGifts = allGifts;
    }

    // ...... Contructor........
    GiftBarrel() throws IOException {
        fillBarrelWithGiftCards();
        shuffleBarrelOfGiftCards();
    }

    // Methods / Actions
    public void fillBarrelWithGiftCards() throws IOException {
        String strCardInfo = "";
        String[] tempStringArray;

        File file = new File("GiftCardData.txt");
        Scanner extractFromFile = new Scanner(file);
        GiftCard createGiftCard;
        

        while (extractFromFile.hasNextLine()) {

            strCardInfo = extractFromFile.nextLine();
            tempStringArray = strCardInfo.split(",");
            createGiftCard = new GiftCard(tempStringArray[0], tempStringArray[1],
                    Double.parseDouble(tempStringArray[2]), Double.parseDouble(tempStringArray[3]));

            allGifts.add(createGiftCard);
        }
        extractFromFile.close();
    }

    public GiftCard getAndRemoveAGiftCardFromBarrel() {
        return allGifts.remove(0);
    }

    public void setAGiftCardToBarrel(GiftCard singleGiftCard) {
        allGifts.add(singleGiftCard);
    }

    public void shuffleBarrelOfGiftCards() {
        Collections.shuffle(allGifts);
    }

   /*  public GiftCard getAGiftFromBarrel() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAGiftFromBarrel'");
    }*/
    // Fix Method for getAGiftFromBarrel-----------------
    // getAGiftFromABarrel is already implemented as getAndRemoveAGiftCardFromBarrel. quick fix. 

}
