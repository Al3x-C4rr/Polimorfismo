public class PID {
    private int ID;
    private String Nombre;
    private int Capacidad;
    //Constructores
    public PID(){
        this.ID=0;
        this.Nombre="";
        this.Capacidad=0;
    }
    public PID(int ID, String Nombre, int Capacidad){
        this.ID=ID;
        this.Nombre=Nombre;
        this.Capacidad=Capacidad;
    }

    //Stters y getters
    public void setID(int ID) {
        this.ID = ID;
    }

    public int getID() {
        return ID;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setCapacidad(int Capacidad) {
        this.Capacidad = Capacidad;
    }

    public int getCapacidad() {
        return Capacidad;
    }

    //ToString para dar una línea de texto como resultado
    public String toString() {
        return  ID + ": " + Nombre + ","  + Capacidad +"MB, ";
    }
}
