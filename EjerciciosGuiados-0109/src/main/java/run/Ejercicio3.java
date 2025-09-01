package run;

public class Ejercicio3 {
    public static void main(String[] args) {
        Libro libro = new Libro("La Divina Comedia", "Dante Alighieri", 400,  "\nLa Divina Comedia es un poema épico escrito por Dante Alighieri en el siglo XIV que narra su viaje simbólico por el Infierno, el Purgatorio y el Paraíso. \nLa obra explora temas de justicia divina, redención y el destino del alma humana.");
        System.out.println(libro.Descripcion());
    }
}
