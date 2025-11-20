
import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class Main {

    static GiftBarrel myDepartmentBarrel;
    static GiftBarrel recycleDepartmentBarrel;
    static ArrayList<Participant> deptParticipants;

    static GiftCard giftVar;
    static Participant currentParticipant;

    static int intNumOfParticipants;
    static int intNumGiftsPerParticipant;

    static String strDescription1, strDescription2;
    static String strName1, strName2;

    // ......................................................
    public static void main(String[] args) throws Exception {

        initialize();

        showParticipantsGifts(-1);
        start();

        showParticipantsGifts(-1);

        System.out.println("Thank you everyone!! Its been fun... Goodbye!");
    }
    //........................................................
    public static void initialize() throws IOException {

        Scanner input = new Scanner(System.in);

        System.out.println("WELCOME!! Please enter number of participants: ");
        intNumOfParticipants = input.nextInt();

        System.out.println("Please enter number of gifts each participant should recieve: ");
        intNumGiftsPerParticipant = input.nextInt();

        myDepartmentBarrel = new GiftBarrel();
        deptParticipants = new ArrayList<Participant>();

        recycleDepartmentBarrel = new GiftBarrel();

        myDepartmentBarrel.fillBarrelWithGiftCards();
        myDepartmentBarrel.shuffleBarrelOfGiftCards();

        addParticipants();
        addGiftToParticipants();

        giftVar = myDepartmentBarrel.getAndRemoveAGiftCardFromBarrel();
        recycleDepartmentBarrel.setAGiftCardToBarrel(giftVar);

        input.close();
    }

    //........................................................
    public static void start() throws IOException{

        int count = 0;
        boolean boolComplete = false;

        do{

            for (int i = 0; i < intNumOfParticipants; i++) {
                boolComplete = compareGifts(i);
            }
            count++;
        } while (count < intNumGiftsPerParticipant && boolComplete == false);

    }

    

    public static boolean compareGifts(int intParticipantIndex){

        currentParticipant = deptParticipants.get(intParticipantIndex);
        ArrayList<GiftCard> currentGifts = currentParticipant.getAllReceivedGifts();

        strName1 = recycleDepartmentBarrel.getAndRemoveAGiftCardFromBarrel().getCardCompany();
        strDescription1 = recycleDepartmentBarrel.getAndRemoveAGiftCardFromBarrel().getCardCategory();

        compareGiftsOutput(intParticipantIndex, 0);

        for (int i = 0; i < currentGifts.size(); i++){
            strName2 = currentGifts.get(i).getCardCompany();
            strDescription2 = currentGifts.get(i).getCardCategory();

            if (strName1.equals(strName2) && strDescription1.equals(strDescription2)){

                giftVar = currentGifts.remove(i);
                recycleDepartmentBarrel.setAGiftCardToBarrel(giftVar);

                giftVar = myDepartmentBarrel.getAndRemoveAGiftCardFromBarrel();
                currentParticipant.addGiftToParticipant(giftVar);

                compareGiftsOutput(intParticipantIndex, 1);

                return false;
            }
        }

        //.................................................................................
        for (int i = 0; i < intNumGiftsPerParticipant; i++) {
            strName2 = currentGifts.get(i).getCardCompany();
            strDescription2 = currentGifts.get(i).getCardCategory();

            if ((!strName1.equals(strName2) && !strDescription1.equals(strDescription2))) {

                giftVar = recycleDepartmentBarrel.getAndRemoveAGiftCardFromBarrel();
                currentParticipant.addGiftToParticipant(giftVar);

                giftVar = currentGifts.remove(i);
                recycleDepartmentBarrel.setAGiftCardToBarrel(giftVar);

                compareGiftsOutput(intParticipantIndex, 2);
                return false;
            }
        }

        compareGiftsOutput(intParticipantIndex, 3);
        return false;
    }
    public static void compareGiftsOutput(int intParticipantIndex, int intOutputIndex){

        if (intOutputIndex == 0){

            System.out.println("\nPARTICIPANT " + (intParticipantIndex + 1) + "'S TURN!\nLIST OF GIFTS: ");

            showParticipantsGifts(intParticipantIndex);

            System.out.print("\nGIFT AT THE TOP OF RECYCLE BARREL: ");
            System.out.println("Giver's name: " + strName1 + " | Gift Description: " + strDescription1);
        } else if (intOutputIndex == 1){

            System.out.println("..................");
            System.out.println(" Participant adds gift to top of recycle barrel AND takes one form gift barrel:\n" );
        }
        else if (intOutputIndex == 2) {
            System.out.println("...................");
            System.out.println(" Participant switched a gift with one at the top of recycle barrel: \n");
        }
        else if (intOutputIndex == 3) {
            System.out.println("...................");
            System.out.println(" No gift was switched or replaced \n");
        }

        if (intOutputIndex != 0) {
            System.out.print(" TOP GIFT IN RECYCLE BARREL IS NOW: ");
            System.out.println("Giver's name: " + strName2 + " | Gift Description: " + strDescription2);
            System.out.println("....................");

            System.out.println("PARTICIPANT " + (intParticipantIndex + 1) + " LIST OF GIFTS IS NOW: ");
            System.out.println("Giver's name: " + strName2 + " | Gift Description: " + strDescription2);
        }

    }

    public static void addParticipants() {

        for (int i = 0; i < intNumOfParticipants; i++){
            deptParticipants.add(new Participant());
        }
    }

    public static void addGiftToParticipants() {
        for (int x = 0; x < intNumGiftsPerParticipant; x++){

            for (int i = 0; i < intNumOfParticipants; i++){

                currentParticipant = deptParticipants.get(i);
                giftVar = myDepartmentBarrel.getAndRemoveAGiftCardFromBarrel();
                currentParticipant.addGiftToParticipant(giftVar);
            }
        }
    }

    public static void showParticipantsGifts(int giftcardIndex){

        if (giftcardIndex == -1){
            System.out.println("\n*************ALL PARTICIPANTS GIFTS*******************");

            for (int i = 0; i < intNumOfParticipants; i++){

                System.out.println("...................");
                deptParticipants.get(i).showAllGifts();
            }
        }
        else {
            System.out.println(".....................");
            deptParticipants.get(giftcardIndex).showAllGifts();
        }
    }
}
