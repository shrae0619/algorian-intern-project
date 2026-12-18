import java.util.Optional;

class TrainNotFoundException extends Exception{
    TrainNotFoundException(String message){
        super(message);
    }
}

class TrainReservation{
    private String trainName;
    private int totalSeats;
    private int availableSeats;
    TrainReservation(String trainName, int totalSeats, int availableSeats){
        if(!validateTrainName(trainName)){
            throw new IllegalArgumentException("Invalid Train Name!");
        }
        if (!validateSeats(totalSeats,availableSeats)) {
            throw new IllegalArgumentException("Invalid No.of Total & Available Seats!");
        }
        this.trainName = trainName;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
    }
    //validating inputs
    private boolean validateTrainName(String trainName){
        return trainName != null && !trainName.isBlank();
    }
    private boolean validateSeats(int totalSeats,int availableSeats){
        return totalSeats > 0 && availableSeats >= 0 && totalSeats >= availableSeats;
    }

    //getter methods
    private String getTrainName(){
        return trainName;
    }
    private int getTotalSeats(){
        return totalSeats;
    }
    private int getAvailableSeats(){
        return availableSeats;
    }

    //synchronized method
    synchronized void bookSeats(int seats){
        if(seats>0 && seats<=availableSeats){
            System.out.println("Seats available...Booking Confirmed!");
            availableSeats -= seats;
        }
        else{
            System.out.println("Seats not available...Booking Cancelled!");
        }
    }

    //non-synchronized display method
    void display(){
        System.out.println("----- Train Details -----");
        System.out.println("Train Name      : " + getTrainName());
        System.out.println("Total Seats     : " + getTotalSeats());
        System.out.println("Available Seats : " + getAvailableSeats());
    }

    //optional method
    Optional<TrainReservation> findTrainByName(String trainName) {
        if (getTrainName().equals(trainName)) {
            return Optional.of(this);
        }
        else {
            return Optional.empty();
        }
    }

    TrainReservation getTrainByName(String trainName) throws TrainNotFoundException {
        Optional<TrainReservation> optionalTrainReservation = findTrainByName(trainName);
        return optionalTrainReservation.orElseThrow(() -> new TrainNotFoundException("Train not found!"));
    }
}
class Task7{
    public static void main(String[] args){
        TrainReservation trainReservation = new TrainReservation("Shatabdi Express",10,5);

        Thread passenger1 = new Thread(() -> trainReservation.bookSeats(3), "Passenger-1");

        Thread passenger2 = new Thread(() -> trainReservation.bookSeats(4),"Passenger-2");

        passenger1.start();
        passenger2.start();

        try {
            passenger1.join();
            passenger2.join();
        }
        catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("Train Reservation process interrupted.");
        }
        trainReservation.display();

        try {
            TrainReservation foundTrain = trainReservation.getTrainByName("Shatabdi Express");
            System.out.println("----- Found Train -----");
            foundTrain.display();
        }
        catch (TrainNotFoundException exception) {
            System.out.println(exception.getMessage());
        }

    }
}
