package app;

public class BloqueMemoria {
    private int id;
    private int tamanio; // MB
    private boolean ocupado;
    private String proceso; // nombre del proceso si esta ocupado

    public BloqueMemoria(int id, int tamanio) {
        this.id = id;
        this.tamanio = tamanio;
        this.ocupado = false;
        this.proceso = "";
    }

    public int getId() {
        return id;
    }

    public int getTamanio() {
        return tamanio;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public String getProceso() {
        return proceso;
    }

    public void setProceso(String proceso) {
        this.proceso = proceso;
    }

  
    public String toString() {
        String estado = ocupado ? "Busy (" + proceso + ")" : "Free";
        return "Bloque " + id + " - " + estado + " - " + tamanio + " MB";
    }
}


