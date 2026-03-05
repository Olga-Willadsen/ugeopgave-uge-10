package opgave2;

import java.util.ArrayList;

public class Contest {

    IO io = new IO();
    Animal animal1;
    Animal animal2;
    int counter;
    //ArrayList<Animal> animals = new ArrayList();

    Contest (int counter){
        this.counter=counter;
    }

    public void playRound(Animal a, Animal b){
        a.Attack(b);
        this.counter++;
    }




//    Lion lion = new Lion("Biggie", 80);
//    Crocodile croc = new Crocodile("Skiderrik", 80);
//    Llama llama = new Llama ("Bo", 100);







    public int getCounter() {
        return counter;
    }



//    public void combat (Animal a, Animal b){
//
//        int attackforce=a.attackForce();
//
//        b.energy-=attackforce;
//
//        io.sendMessage(a.getName()+" Attacked "+b.getName()+" with: "+attackforce);
//        io.sendMessage(b.getName()+" now has: "+b.getEnergy());
//
//
//        this.counter++;
//
//    }



}
