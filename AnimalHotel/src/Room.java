public class Room {
    private int roomNumber;
    private boolean available;

public Room(int roomNumber){
    this.roomNumber = roomNumber;
    this.available = true;
}

public boolean isAvailable() {
        return available;
    }
public void assignRoom(){
    available = false;
}

public void releaseRoom(){
    available = true;
}

public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomInfo(){
    return "Room Number: " + roomNumber + "\nAvailable: " + available;
    }


}
