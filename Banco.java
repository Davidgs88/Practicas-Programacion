public class Banco {

    private String nombreCliente;
    private int numeroCliente;
    private int claveAsociada;
    private double saldo;

    public Banco(String nombreCliente,int numeroCliente,int claveAsociada, double saldo ){
        this.nombreCliente=nombreCliente;
        this.numeroCliente=numeroCliente;
        this.claveAsociada=claveAsociada;
        this.saldo=saldo;

    }


    public static String IdentificarCliente(int clave){
        if (clave!=1234){
            return "Julio";
        }else{
            return "Marta";
        }

    }



    public String getNombreCliente(){
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public int getNumeroCliente(){
        return numeroCliente;
    }

    public void setNumeroCliente(int numeroCliente) {
        this.numeroCliente = numeroCliente;
    }

    public int getClaveAsociada(){
        return claveAsociada;
    }

    public void setClaveAsociada(int claveAsociada) {
        this.claveAsociada = claveAsociada;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
"CAMBIO PARA ENTORNOS DE DESARROLLO"
"sEGUNDA MODIFICACION PARA VER COMO SE ACTUALIZA CON LO DE .GITIGNORE"