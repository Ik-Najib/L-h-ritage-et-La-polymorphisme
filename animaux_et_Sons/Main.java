package animaux_et_Sons;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Animal> animals = new ArrayList<>();
        animals.add(new Chat());
        animals.add(new Chien());
        animals.add( new Vache());


        for (Animal a : animals){
            a.faireson();
        }
    }
}
