//Custom Exception
class InvalidParcelException extends Exception{
    InvalidParcelException(String message){
        super(message);
    }
}

class Parcel{
    private String trackingNumber;
    private String senderName;
    private String receiverName;
    private double parcelWeight;

    //validating inputs
    private boolean validateTrackingNumber(String trackingNumber) {
        return trackingNumber != null && !trackingNumber.isBlank();
    }
    private boolean validateSenderName(String senderName) {
        return senderName != null && !senderName.isBlank();
    }
    private boolean validateReceiverName(String receiverName) {
        return receiverName != null && !receiverName.isBlank();
    }
    private boolean validateParcelWeight(double parcelWeight) {
        return parcelWeight > 0 && Double.isFinite(parcelWeight);
    }

    //constructor
    Parcel(String trackingNumber, String senderName, String receiverName, double parcelWeight){
        if (!validateTrackingNumber(trackingNumber)){
            throw new IllegalArgumentException ("Invalid tracking number");
        }
        if (!validateSenderName(senderName)){
            throw new IllegalArgumentException ("Invalid sender name");
        }
        if (!validateReceiverName(receiverName)){
            throw new IllegalArgumentException ("Invalid receiver name");
        }
        if (!validateParcelWeight(parcelWeight)){
            throw new IllegalArgumentException ("Invalid parcel weight");
        }
        this.trackingNumber = trackingNumber;
        this.senderName = senderName;
        this.receiverName = receiverName;
        this.parcelWeight = parcelWeight;
    }

    //getter methods
    public String getTrackingNumber(){
        return trackingNumber;
    }
    public String getSenderName(){
        return senderName;
    }
    public String getReceiverName(){
        return receiverName;
    }
    public double getParcelWeight(){
        return parcelWeight;
    }

    //display method
    public void display(){
        System.out.println("Parcel Tracking Number : " + getTrackingNumber());
        System.out.println("Parcel Sender Name     : " + getSenderName());
        System.out.println("Parcel Receiver Name   : " + getReceiverName());
        System.out.println("Parcel Weight          : " + getParcelWeight());
    }
}

class ExpressParcel extends Parcel{
    ExpressParcel(String trackingNumber, String senderName, String receiverName, double parcelWeight){
        super(trackingNumber, senderName, receiverName, parcelWeight);
    }
}

class DocumentParcel extends Parcel{
    DocumentParcel(String trackingNumber, String senderName, String receiverName, double parcelWeight){
        super(trackingNumber, senderName, receiverName, parcelWeight);
    }
}

class ParcelVerificationSystem{
    void verifyParcel(Object parcelObject) throws InvalidParcelException{
        if(parcelObject instanceof Parcel){
            Parcel parcel = (Parcel) parcelObject; //explicit type casting
            parcel.display();
        }
        else{
            throw new InvalidParcelException("Parcel object is invalid!");
        }
    }

    public static void main(String[] args){
        ParcelVerificationSystem verification = new ParcelVerificationSystem();
        //express parcel
        try {
            ExpressParcel expressParcel = new ExpressParcel("RS061921", "Shrae", "Rithvii", 5.5);
            System.out.println("-----Express Parcel-----");
            verification.verifyParcel(expressParcel);
        }
        catch (InvalidParcelException exception) {
            System.out.println(exception.getMessage());
        }
        catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        //document parcel
        try {
            DocumentParcel documentParcel = new DocumentParcel("SR142607", "Shank", "Rittesh", 1.0);
            System.out.println("-----Document Parcel-----");
            verification.verifyParcel(documentParcel);
        }
        catch (InvalidParcelException exception) {
            System.out.println(exception.getMessage());
        }
        catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }

        //invalid string parcel
        try {
            String invalidParcel = "This is not a parcel";
            verification.verifyParcel(invalidParcel);
        }
        catch (InvalidParcelException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
