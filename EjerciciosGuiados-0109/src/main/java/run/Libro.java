package run;

public class Libro {
    String titulo;
    String autor;
    int numPaginas;
    String descripcion;

    public Libro(String titulo, String autor, int numPaginas, String descripcion) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.descripcion = descripcion;
    }

    public String Descripcion() {
        return titulo + " " + autor + " " + numPaginas + " " + descripcion;
    }
}

