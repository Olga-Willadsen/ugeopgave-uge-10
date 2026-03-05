package opgave1;

import java.util.ArrayList;

public class Building {

    //INSTANCEVARIABLE

    private String name;
    private ArrayList<Room> rooms = new ArrayList();

    //KONSTRUKTØR

    public Building (String name){
       this.name=name;
    }

    //METODER

    public void addRoom (Room room){
        rooms.add(room);
    }

    public int getTotalLampCount(){
        int total=0;
        for (Room r:rooms){
            total+=r.getLampCount();
        }return total;
    }

    public int getTotalWatt(){
        int total=0;
        for (Room r:rooms){
            total+= r.getTotalWatt();
            }return total;
        }


    public void printBuilding(){
        for(Room r:rooms){
            r.printRoom();
        }
    }





    //Felter: name (String), rooms (ArrayList<Room>)
    //Konstruktør: tager name
    //Metoder:
    //void addRoom(Room room)
    //int getTotalLampCount() — total antal lamper i hele bygningen
    //int getTotalWatt() — samlet wattal for hele bygningen
    //void printBuilding() — printer alle rum med deres lamper og vinduer


}
