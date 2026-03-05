package opgave_1;

import java.util.ArrayList;

public class Rooms {

    //INSTANCEVARIABLE
    private String name;
    private ArrayList<Lamp> lamps = new ArrayList();
    private ArrayList<Window> windows = new ArrayList();


    //KONSTRUKTØR

    Rooms(String name){
        this.name=name;
    }

    //METODER

    public void addLamp(Lamp lamp){
        lamps.add(lamp);
    }

    public void addWindow (Window window){
        windows.add(window);
    }




    //Room
    //
    //Felter: name (String), lamps (ArrayList<Lamp>), windows (ArrayList<Window>)
    //Konstruktør: tager name
    //Metoder:
    //void addLamp(Lamp lamp)
    //void addWindow(Window window)
    //int getLampCount()
    //int getTotalWatt() — sum af alle lampernes watt
    //int getTotalWindowArea() — sum af alle vinduers areal
    //void printRoom()



}
