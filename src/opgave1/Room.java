package opgave1;

import java.util.ArrayList;

public class Room {

    //INSTANCEVARIABLE
    private String name;
    private ArrayList<Lamp> lamps = new ArrayList();
    private ArrayList<Window> windows = new ArrayList();
    private IO io= new IO();


    //KONSTRUKTØR

    public Room(String name){
        this.name=name;
    }

    //METODER

    public void addLamp(Lamp lamp){
        lamps.add(lamp);
    }

    public void addWindow (Window window){
        windows.add(window);
    }
    public int getLampCount(){
        int lampcount=0;
        for (Lamp l:lamps){
            lampcount++;
        }
        return lampcount;
    }

    public int getTotalWatt(){
        int totalWatt=0;
        for (Lamp l:lamps){
            totalWatt+= l.getWatt();
        }
        return totalWatt;
    }

    public int getTotalWindowArea(){
        int  totalWindowArea=0;
        for (Window w:windows){
            totalWindowArea += w.getAreaCm2();}
        return totalWindowArea;
    }

    void printLampsarray(){
        for (Lamp l:lamps){
            io.sendMessage(l.toString());
        }
    }
    void printWindowsArray(){
        for (Window w:windows){
            io.sendMessage(w.toString());
        }
    }

    public void printRoom(){
        io.sendMessage("name: "+ this.name);
                        this.printLampsarray();
                        this.printWindowsArray();
    }

    @Override
    public String toString() {
        return "Room{" +
                "name='" + name + '\'' +
                ", lamps=" + lamps +
                ", windows=" + windows +
                '}'; //gennemløb arraylister og kald tostring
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
