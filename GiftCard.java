public class GiftCard {
    // Properties / Attributes
    
    private String cardCategory;
    private String cardCompany;
    private double cardValue;
    private double cardPoints;

    // Getters and Setters
    public String getCardCategory() {
        return this.cardCategory;
    }

    public void setCardCategory(String cardCategory) {
        this.cardCategory = cardCategory;
    }

    // .................
    public String getCardCompany() {
        return this.cardCompany;
    }

    public void setCardCompany(String cardCompany) {
        this.cardCompany = cardCompany;
    }

    // .................
    public double getCardValue() {
        return this.cardValue;
    }

    public void setCardValue(double cardValue) {
        this.cardValue = cardValue;
    }
    //....................
    public double getCardPoints(){
        return this.cardPoints;
    }
    public void setCardPoints(double cardPoints){
        this.cardPoints = cardPoints;
    }

    // ....Constructors.....
    GiftCard(String cardCategory, String cardCompany, double cardValue, double cardPoints) {
        this.cardCategory = cardCategory;
        this.cardCompany = cardCompany;
        this.cardValue = cardValue;
        this.cardPoints = cardPoints;
    }

}
