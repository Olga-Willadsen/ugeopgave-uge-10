package opgave1;

public class Lamp {

    //INSTANCEVARIABLE

    private int watt;
    private boolean isOn;
    private IO io= new IO();

    //KONSTRUKTØR

    public Lamp (int watt, boolean isOn){
        this.watt=watt;
        this.isOn=false;
    }

    // METODER

    public void turnOn(){
        isOn=true;
    }
    public void turnOff(){
        isOn=false;
    }

    public int getWatt() {
        return watt;
    }

    public void setWatt(int watt) {
        this.watt = watt;
    }

    public void printLamp(){
        io.sendMessage("Lamp{" + "watt=" + watt +'}');
    }

    @Override
    public String toString() {
        return "Lamp{" +
                "watt=" + watt +
               // ", isOn=" + isOn +
                '}';
    }


    //Felter: watt (int), isOn (boolean)
    //Konstruktør: tager watt som parameter, isOn starter som false
    //Metoder: void turnOn(), void turnOff(), toString()



}
