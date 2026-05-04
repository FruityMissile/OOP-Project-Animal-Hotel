public class Employee {
    private String name;
    private int employeeID;
    private String position;


    public Employee(int employeeID, String name,String position){
        this.name = name;
        this.employeeID = employeeID;
        this.position = position;
    }
    public Reservation createReservation(Customer customer, Animal animal, Room room, String startDate, String endDate){
        Reservation reservation = new Reservation(customer, animal, room, startDate, endDate);
        reservation.confirmReservation();
        return reservation;
    }

    public void processPayment(Payment payment){
        payment.processPayment();
    }

    public String getName(){
        return name;
    }

    public String getEmployeeInfo(){
        return "EmployeeID: " + employeeID + "\nName: " + name + "\nPosition: " + position;
    }



}
