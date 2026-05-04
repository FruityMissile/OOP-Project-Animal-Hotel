public class Reservation {
    private Customer customer;
    private Animal animal;
    private Room room;
    private String startDate;
    private String endDate;
    private String status;

    public Reservation(Customer customer, Animal animal, Room room, String startDate, String endDate){
        this.customer = customer;
        this.animal = animal;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "working on it...";
    }

public void confirmReservation(){
        if(room.isAvailable()){
            room.assignRoom();
            status = "Confirmed";
        } else{
            status = "Room unavailable ";
        }
}

public void cancelReservation(){
        room.releaseRoom();
        status = "Cancelled Reservation. ";
}

public String getStatus(){
        return status;
}

public String getReservationDetails(){
        return "Customer: " + customer.getName() + "\nAnimal: " + animal.getName() + "\nRoom Number: " + room.getRoomNumber() +
                "\nStart Date: " + startDate + "\nEnd Date: " + endDate + "\nStatus: " + status;
}



}
