package opgave2;


public class Crocodile extends Animal{



    Crocodile (String name, int energy) {
        super(name, energy);
    }


    @Override
    public int attackForce() {
        int attack=0;
        double d = Math.random();
        attack+= (int) (d*100);
        return attack;
    }


    @Override
    public String toString() {
        return "Crocodile {" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                '}';
    }

}
