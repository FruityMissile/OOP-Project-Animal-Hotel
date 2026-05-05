import java.util.ArrayList;

/** The customer class is of course the customer. A customer is able to register animals and
 *  is also associated with a reservation
 */
public class Customer{
    private int customerID;
    private String name;
    private String phoneNumber;
    private String email;
    private ArrayList<Animal> animals;

    /**
     *  Creates the customer object
     * @param customerID The customer ID that is assigned, pretty much counts up from 1
     * @param name The customers name
     * @param phoneNumber Their number, was too lazy to add an option for mobile and home.
     * @param email Their email, just to make the application as useable as possible
     */
    public Customer(int customerID, String name, String phoneNumber, String email){
        this.customerID = customerID;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.animals = new ArrayList<>();
    }

    /**
     * just an adder that adds an animal to the customer
     * @param animal adds animal
     */
    public void addAnimal(Animal animal){
        animals.add(animal);
    }

    /**
     * Gets their name
     * @return
     */
    public String getName(){
        return name;
    }

    /**
     * Gets ID
     * @return
     */
    public int getCustomerID(){
        return customerID;
    }

    /**
     * This is so that one customer can have multiple animnals if needed
     * @return
     */
    public ArrayList<Animal> getAnimals(){
        return animals;
    }

    /**
     * This gives you the customer info useful for the GUI
     * @return
     */
    public String getCustomerInfo(){
        return "Customer ID: " + customerID + "\nName: " + name + "\nPhone: " + phoneNumber + "\nEmail: " + email;
    }


}