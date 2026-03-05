package opgave2;

public class Llama extends Animal {


    Llama(String name, int energy) {
        // Is Energy less than 80?
        // set energy to 80
        super(name, energy);
       // setEnergy(energy);
        Energy();

    }



    public void Energy() {
        if (this.energy <120){
            this.energy = 120;
        }
    }

    @Override
    public int attackForce() {
        int attack=30;
        return attack;
    }


    @Override
    public String toString() {
        return "Llama {" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                '}';
    }

}
