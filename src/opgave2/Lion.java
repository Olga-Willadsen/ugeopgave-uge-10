package opgave2;

public class Lion extends Animal {


    Lion(String name, int energy) {
        super(name, energy);
    }


    @Override
    public int attackForce() {
        int attack = 80;
        return attack;
    }



    @Override
    public String toString() {
        return "Lion {" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                '}';
    }




}
