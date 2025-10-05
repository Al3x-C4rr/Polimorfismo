//La clase CPU es hija de la clase PID
public class CPU extends PID{
    private String TipoDeProceso;
    //Constructores
    public CPU(){
        super();
        this.TipoDeProceso="";
    }
    public CPU(int ID, String Nombre, int Capacidad,String TipoDeProceso) {
        super(ID,Nombre,Capacidad);
        this.TipoDeProceso=TipoDeProceso;
    
    //Setters y Getters
    }
    public void setTipoDeProceso(String TipoDeProceso) {
        this.TipoDeProceso = TipoDeProceso;
    }

    public String getTipoDeProceso() {
        return TipoDeProceso;
    }

    //ToString para dar una línea de texto como resultado
    public String toString() {
        return "[" +super.toString()+ " "+ TipoDeProceso + "]";
    }
}
