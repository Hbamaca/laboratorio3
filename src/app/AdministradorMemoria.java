package app;
import java.util.ArrayList;
import java.util.Random;

public class AdministradorMemoria {

    private ArrayList<BloqueMemoria> bloques;
    private int contadorProcesos;

    public AdministradorMemoria() {
        bloques = new ArrayList<>();
        contadorProcesos = 1;
    }

    // Genera N bloques aleatorios
    public void generarBloques(int cantidad) {
        Random r = new Random();
        bloques.clear();

        for (int i = 1; i <= cantidad; i++) {
            int size = r.nextInt(120) + 10; // entre 10 y 129 MB
            bloques.add(new BloqueMemoria(i, size));
        }

        contadorProcesos = 1;
    }

    public ArrayList<BloqueMemoria> getBloques() {
        return bloques;
    }

    public int memoriaTotalLibre() {
        int total = 0;
        for (BloqueMemoria b : bloques) {
            if (!b.isOcupado()) {
                total += b.getTamanio();
            }
        }
        return total;
    }

    public int memoriaTotalUsada() {
        int total = 0;
        for (BloqueMemoria b : bloques) {
            if (b.isOcupado()) {
                total += b.getTamanio();
            }
        }
        return total;
    }

    public int totalProcesos() {
        int total = 0;
        for (BloqueMemoria b : bloques) {
            if (b.isOcupado()) {
                total++;
            }
        }
        return total;
    }

    // FIRST FIT
    public boolean agregarProceso(int tamanioSolicitado) {

        for (BloqueMemoria b : bloques) {
            if (!b.isOcupado() && b.getTamanio() >= tamanioSolicitado) {
                b.setOcupado(true);
                b.setProceso("P" + contadorProcesos);
                contadorProcesos++;
                return true;
            }
        }

        return false;
    }
}