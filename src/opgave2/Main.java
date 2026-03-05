package opgave2;

import java.util.ArrayList;

public class Main {

    IO io = new IO();

    Animal animal;

    Contest contest = new Contest(0);

    ArrayList <Animal> animals = new ArrayList<>();

    int counter=0;

    public void main(){


        Lion lion = new Lion("Biggie", 80);
        animals.add(lion);
        Lion lion2 = new Lion("smalls", 90);
        animals.add(lion2);
        Crocodile croc = new Crocodile("Skiderrik", 80);
        animals.add(croc);
        Crocodile croc2 = new Crocodile("mrs. bucket", 90);
        animals.add(croc2);
        Llama llama = new Llama ("Bo", 120);
        animals.add(llama);
        Llama llama2 = new Llama ("Astrid", 120);
        animals.add(llama2);


        animals.get(0).Attack(animals.get(1));
        animals.get(2).Attack(animals.get(3));
        animals.get(4).Attack(animals.get(5));



        contest.playRound(animals.get(2), animals.get(5));
        System.out.println(contest.getCounter());


//        contest.combat(croc, llama);
//        contest.combat(lion, llama);
//        contest.combat(lion, croc);
//        contest.combat(llama, croc);
//        io.sendMessage("combat counter: "+contest.getCounter());
//

//        lion.Attack(llama);
//        lion.Attack(llama);




    }



}
