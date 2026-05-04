public class Animal {
    private String name;
    private String species;
    private String breed;
    private int age;


public Animal(String name, String species, String breed, int age){
    this.name = name;
    this.species = species;
    this.breed = breed;
    this.age = age;
}

public String getName(){
    return name;
}

public String getSpecies() {
        return species;
    }

public String getBreed(){
    return breed;
}

public int getAge(){
    return age;
}

public String getAnimalInfo(){
    return "Name: " + name + "\nSpecies: " + species + "\nBreed: " + breed + "\nAge: " + age;
}

}
