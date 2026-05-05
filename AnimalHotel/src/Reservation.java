/**
 * Reservation class is a big one
 */
public class Reservation {
    private Customer customer;
    private Animal animal;
    private Room room;
    private String startDate;
    private String endDate;
    private String status;

    /**
     * Creats the Reservation object
     * @param customer Who is making the reservation
     * @param animal The animal that is staying in the hotel
     * @param room The assigned room to said animal
     * @param startDate
     * @param endDate
     */
    public Reservation(Customer customer, Animal animal, Room room, String startDate, String endDate){
        this.customer = customer;
        this.animal = animal;
        this.room = room;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "working on it...";
    }

    /**
     * this is to check if the room is available
     */
    public void confirmReservation(){
        if(room.isAvailable()){
            room.assignRoom();
            status = "Confirmed";
        } else{
            status = "Room unavailable ";
        }
}

    /**
     * This is to cancel a made reservation, I don't think it works though.
     */
    public void cancelReservation(){
        room.releaseRoom();
        status = "Cancelled Reservation. ";
}

    /**
     * Getter of the reservation status
     * @return
     */
    public String getStatus(){
        return status;
}

    /**
     * Gives you the details of the reservation like animal and room number
     * @return
     */
    public String getReservationDetails(){
        return "Customer: " + customer.getName() + "\nAnimal: " + animal.getName() + "\nRoom Number: " + room.getRoomNumber() +
                "\nStart Date: " + startDate + "\nEnd Date: " + endDate + "\nStatus: " + status;
}



}
