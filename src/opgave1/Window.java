package opgave1;

public class Window {

    //INSTANCEVARIABLE

    private int widthCm;
    private int heightCm;


    //KONSTRUKTØR
    public Window(int widthCm, int heightCm){
        this.widthCm=widthCm;
        this.heightCm=heightCm;
    }

    //METODER

    public int getAreaCm2(){
        int area=(this.widthCm*this.heightCm);
        return area;
    }

    public int getWidthCm() {
        return widthCm;
    }

    public void setWidthCm(int widthCm) {
        this.widthCm = widthCm;
    }

    public int getHeightCm() {
        return heightCm;
    }

    public void setHeightCm(int heightCm) {
        this.heightCm = heightCm;
    }

    @Override
    public String toString() {
        return "Window{" +
                "widthCm=" + widthCm +
                ", heightCm=" + heightCm +
                '}';
    }

    //Felter: widthCm (int), heightCm (int)
    //Konstruktør: tager bredde og højde
    //Metoder: int getAreaCm2(), toString()




}
