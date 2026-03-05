package opgave1;

public class Main {

    Building building1 = new Building ("ekfirskovvej");

    public void main() {




        //BUILDING
        Building1();
        building1.printBuilding();

















    }

    public void Building1 () {

        //ROOM 2 LAMPS & WINDOWS
        Lamp lamp2 = new Lamp(30, true);
        Lamp lamp3 = new Lamp(25, true);

        Window window2 = new Window(200, 200);
        Window window3 = new Window(100, 200);
        Window window4 = new Window(100, 200);
        Window window5 = new Window(200, 200);

        //ROOM 3 LAMPS & WINDOWS

        Lamp lamp4 = new Lamp(45, false);
        Lamp lamp5 = new Lamp(45, false);

        Window window6 = new Window(200, 200);



        //ROOM 1
        Room room1 = new Room("Kitchen");
        building1.addRoom(room1);
        room1.addLamp(new Lamp(50, true));
        room1.addLamp(new Lamp(50, false));
        room1.addWindow(new Window(200, 200));

        //ROOM 2
        Room room2 = new Room("livingroom");
        building1.addRoom(room2);
        room2.addLamp(lamp2);
        room2.addLamp(lamp3);

        room2.addWindow(window2);
        room2.addWindow(window3);
        room2.addWindow(window4);
        room2.addWindow(window5);

        //ROOM 3
        Room room3 = new Room ("bedroom");
        building1.addRoom(room3);

        room3.addLamp(lamp4);
        room3.addLamp(lamp5);

        room3.addWindow(window6);

    }





}
