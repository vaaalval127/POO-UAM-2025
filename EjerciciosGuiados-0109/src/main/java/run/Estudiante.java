package run;

public class Estudiante {
    String nombre;
    String matricula;
    float promedio;

    public Estudiante(String nombre, String matricula, float promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.promedio = promedio;
    }

    public String promedio(){
        if (promedio >= 70){
            return "Aprobado: " + promedio;
        }
        else if (promedio < 70){
            return "Reprobado: " + promedio;
        }
        return "";
    }
}
