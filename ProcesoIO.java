//La clase ProcesoIO es hija de la clase PID
public class ProcesoIO extends PID{
    private String Interaccion;
    //Constructores
    public ProcesoIO(){
        super();
        this.Interaccion="";
    }
    public ProcesoIO(int ID, String Nombre, int Capacidad,String Interaccion) {
        super(ID,Nombre,Capacidad);
        this.Interaccion=Interaccion;

    }
    //Setters y Getters
    public String getInteraccion() {
        return Interaccion;
    }

    public void setInteraccion(String Interaccion) {
        this.Interaccion = Interaccion;
    }

    //ToString para dar una línea de texto como resultado
    public String toString() {
        return "["+super.toString()+" " + Interaccion + "]";
    }
}