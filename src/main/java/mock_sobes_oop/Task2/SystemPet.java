package mock_sobes_oop.Task2;

import java.util.ArrayList;
import java.util.List;

public class SystemPet {
    List<Pet> tamagochi;

    public SystemPet(){
        this.tamagochi = new ArrayList<>();
    }

    public void addPet(Pet pet){
        tamagochi.add(pet);
    }

    public void allEat(){
        tamagochi.forEach(pet -> pet.eat());
    }
    public void allSleep(){
        tamagochi.forEach(pet -> pet.sleep());
    }
}
