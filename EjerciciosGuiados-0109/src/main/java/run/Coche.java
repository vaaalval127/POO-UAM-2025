package run;

public class Coche {
    String marca;
    String modelo;
    int anio;

    public Coche(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String mostrarInfo(){
        return marca + " " + modelo + " " + anio;
    }
}
