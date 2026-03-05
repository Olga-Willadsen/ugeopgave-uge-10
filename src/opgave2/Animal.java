package opgave2;

public abstract class Animal {

    protected String name;
    protected int energy;
    IO io=new IO();

    public Animal (String name, int energy){
        this.name=name;
        this.energy=energy;
        setEnergy(energy);
    }

    public boolean isActive(){
        if (energy>0){
        return true;
        } else return false;
    }

    public void Attack (Animal b){

        int attackforce=this.attackForce();

        b.energy-=attackforce;

        io.sendMessage(this.getName()+" Attacked "+b.getName()+" with: "+attackforce);
        io.sendMessage(b.getName()+" now has: "+b.getEnergy());

        if (!b.isActive()){
            io.sendMessage(b.getName()+" has died!");
            Animal winner = this;
            io.sendMessage(this.toString()+" is the winner");
        }



    }


    public abstract int attackForce();



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        if (energy>0 && energy<100){
        this.energy = energy;
     }
    }


    @Override
    public String toString() {
        return "Animal{" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                '}';
    }
}
