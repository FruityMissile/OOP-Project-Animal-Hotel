/**
 * The Room class is where the animal will be staying. Wanted to keep it simple so It's just the two
 */
public class Room {
    private int roomNumber;
    private boolean available;

    /**
     * Creates the Room object
     * @param roomNumber
     */
    public Room(int roomNumber){
    this.roomNumber = roomNumber;
    this.available = true;
}

    /**
     * Checks to see if the room is available
     * @return
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * assigns the animal to a room, and then marks it so it's unavailable
     */
    public void assignRoom(){
    available = false;
}

    /**
     * Marks a room avaialble when an animal checks out of the hotel
     */
    public void releaseRoom(){
    available = true;
}

    /**
     * getter for the room number
     * @return
     */
    public int getRoomNumber() {
        return roomNumber;
    }

    /**
     * Gives you info on the room
     * @return
     */
    public String getRoomInfo(){
    return "Room Number: " + roomNumber + "\nAvailable: " + available;
    }


}
