import java.util.ArrayList;

public class Proceso {
    //ArrayList de la clase PID
    private ArrayList<PID> listaProcesos = new ArrayList<>();
    //Constructor
    public Proceso(){
        this.listaProcesos = new ArrayList<PID>();
    }
    //Setters y Getters
    public void setListaProcesos(ArrayList<PID> listaProcesos) {
        this.listaProcesos = listaProcesos;
    }

    public ArrayList<PID> getListaProcesos() {
        return listaProcesos;
    }

    //Crea un nuevo objeto para la lista según los datos 
    // aquellos datos inecesarios para crear la clase se llenan con ""
    public void AgregarProceso(int ID, String Nombre, int Capacidad, int Proceso, 
    String TipoProceso, String Interaccion, String Servicio) {
        PID nuevoProceso = null;

        // CPU hereda de PID y crea un objeto de la clase CPU
        if (Proceso == 1) {
            nuevoProceso = new CPU(ID, Nombre, Capacidad, TipoProceso);  

        // ProcesoIO hereda de PID y crea un objeto de la clase ProcesoIO
        } else if (Proceso == 2) {
            nuevoProceso = new ProcesoIO(ID, Nombre, Capacidad, Interaccion); 

        // Daemons hereda de PID y crea un objeto de la clase Daemons
        } else if (Proceso == 3) {
            nuevoProceso = new Daemons(ID, Nombre, Capacidad, Servicio);
        }
        //Crea un nuevo espacio y agraga los datos de la variable dada
        if (nuevoProceso != null) {
            listaProcesos.add(nuevoProceso);
        }
    }

    //ToString para dar los resultados de los datos ingresados
    public String EjecutarProceso() {
        String proceso = "";
        for (PID Pro : listaProcesos) {
            proceso += Pro.toString() + "\n";
        }
        return proceso;
    }
}
