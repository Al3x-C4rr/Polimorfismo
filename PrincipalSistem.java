import java.util.Scanner;
public class PrincipalSistem {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Proceso Proceso = new Proceso();
        int TID = 1;
        String NProcesos = "";
        int Espacio = 0;
        int TipoProcesamiento = 0;
        String Procesamiento = "";
        int Tipo=0;
        String TProceso = "";
        String respta = "S";
        String proc = "";

        // Mientras la respuesta sea S sigue ejecutandose
            while (respta.equals("S")) {
            //Pide el nombre
            System.out.println("Ingrese el nombre del proceso:");
            NProcesos = teclado.nextLine();

            //Pregunta la capacidad
            System.out.println("Ingrese la capacidad del proceso (en MB):");
            Espacio = teclado.nextInt();
            teclado.nextLine();

            //Pregunta que tipo de proceso pero al final no sabe cual tipo de proceso hace
            //Esta variable solo sirve para agregar nuevo objeto a la lista nunca se toma en cuenta en el resultado final
            System.out.println("Tipo de proceso \n1. CPU \n2. Entrada/Salida \n3. Daemon:");
            TipoProcesamiento = teclado.nextInt();
            teclado.nextLine();

            //No se le asigna nada en caso de que la variable no borre el dato y lo confunda
            TProceso = "";

            //Aqui puede ser tanto if como case
            //Aqui ve que "tipo" es
            if (TipoProcesamiento == 1) {
                //Agrega y pide el último dato para crear un objeto de la clase CPU
                System.out.print("Ingrese el tipo de usuario del proceso (1.Usuario, 2.Sistema): ");
                Tipo  = teclado.nextInt();
                teclado.nextLine();
                if(Tipo==1){
                    TProceso="Usuario";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, TProceso, "", "");
                } else{
                    TProceso="Sistema";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, TProceso, "", "");
                }
            } else if (TipoProcesamiento == 2) {
                //Agrega y pide el último dato para crear un objeto de la clase ProcesioIO
                System.out.print("Ingrese la interacción del proceso (1.Teclado, 2.Disco 3.Mouse): ");
                Tipo  = teclado.nextInt();
                teclado.nextLine();
                if(Tipo==1){
                    TProceso="Teclado";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, "", TProceso, "");
                } else if(Tipo==2){
                    TProceso="Disco";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, "", TProceso, "");
                } else{
                    TProceso="Mouse";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, "", TProceso, "");
                }
            } else if (TipoProcesamiento == 3) {
                //Agrega y pide el último dato para crear un objeto de la clase Daemons
                System.out.print("Ingrese el servicio que proporciona (1.Servicio, 2.Evento): ");
                Tipo  = teclado.nextInt();
                teclado.nextLine();
                if(Tipo==1){
                    TProceso="Servicio";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, "","", TProceso);
                } else{
                    TProceso="Evento";
                    Proceso.AgregarProceso(TID, NProcesos, Espacio, TipoProcesamiento, "","", TProceso);
                }

                
            
        }
        //El valor de TID aumenta para hacer una enumeración automatica
        TID+=1;
        //Pregunta si quiere agregar otro objeto
        System.out.print("¿Desea agregar otro proceso? (S/N): ");
        respta = teclado.nextLine(); 
    }
    // Ejecutar el proceso
    System.out.println("\n Proceso:");
    proc=Proceso.EjecutarProceso();
    System.out.println(proc);
}
}
