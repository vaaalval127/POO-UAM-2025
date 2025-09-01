package run;

public class Person {
    String nombre;
    int edad;

    // después de crear los atributos, sí o sí se debe crear el constructor

    public Person(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String mostrarDatos() {
        return nombre + ", " + edad;
    }
}
