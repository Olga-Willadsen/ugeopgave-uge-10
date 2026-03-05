package opgave_1;

public class Lamp {

    //INSTANCEVARIABLE

    private int watt;
    private boolean isOn;

    //KONSTRUKTØR

    Lamp(int watt, boolean isOn){
        this.watt=watt;
        this.isOn=false;
    }

    // METODER

    public void turnOn(){
    }
    public void turnOff(){
    }

    public int getWatt() {
        return watt;
    }

    public void setWatt(int watt) {
        this.watt = watt;
    }

    @Override
    public String toString() {
        return "Lamp{" +
                "watt=" + watt +
                ", isOn=" + isOn +
                '}';
    }


    //Felter: watt (int), isOn (boolean)
    //Konstruktør: tager watt som parameter, isOn starter som false
    //Metoder: void turnOn(), void turnOff(), toString()



}
