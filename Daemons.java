//La clase Daemons es hija de la clase PID
public class Daemons extends PID {
    private String Servicio;

    // Constructores
    public Daemons() {
        super();
        this.Servicio="";
    }
    public Daemons(int ID, String Nombre, int Capacidad,String Servicio) {
        super(ID,Nombre,Capacidad);
        this.Servicio = Servicio;
    }
    //Setters y Getters
    public void setServicio(String Servicio) {
        this.Servicio = Servicio;
    }

    public String getServicio() {
        return Servicio;
    }

    //ToString para dar una línea de texto como resultado
    public String toString() {
        return "["+super.toString() +" " + Servicio + "]";
    }
}
