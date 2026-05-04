import java.util.ArrayList;

public class Customer{
    private int customerID;
    private String name;
    private String phoneNumber;
    private String email;
    private ArrayList<Animal> animals;

    public Customer(int customerID, String name, String phoneNumber, String email){
        this.customerID = customerID;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.animals = new ArrayList<>();
    }

    public void addAnimal(Animal animal){
        animals.add(animal);
    }

    public String getName(){
        return name;
    }

    public int getCustomerID(){
        return customerID;
    }

    public ArrayList<Animal> getAnimals(){
        return animals;
    }

    public String getCustomerInfo(){
        return "Customer ID: " + customerID + "\nName: " + name + "\nPhone: " + phoneNumber + "\nEmail: " + email;
    }


}