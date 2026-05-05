/**
 * This class is the bread and butter, where the animals that are staying are held
 */
public class Animal {
    private String name;
    private String species;
    private String breed;
    private int age;

    /**
     * Creating the animal object
     * @param name The animals name
     * @param species So I had to put species because if it was just breed, it wouldn't make sense
     * @param breed If the animal is a dog, but it works, cause species is lizard, but breed would be like bearded dragon
     * @param age of course the age
     */
    public Animal(String name, String species, String breed, int age){
    this.name = name;
    this.species = species;
    this.breed = breed;
    this.age = age;
}

    /**
     * This is the getter for the animals name
     * @return
     */
    public String getName(){
    return name;
}

    /**
     * getter for the species
     * @return
     */
    public String getSpecies() {
        return species;
    }

    /**
     * getter for the breed
     * @return
     */
    public String getBreed(){
    return breed;
}

    /**
     * age getter
     * @return
     */
    public int getAge(){
    return age;
}

    /**
     * This is to return the animals details that were just inputted
     * @return
     */
    public String getAnimalInfo(){
    return "Name: " + name + "\nSpecies: " + species + "\nBreed: " + breed + "\nAge: " + age;
}

}
