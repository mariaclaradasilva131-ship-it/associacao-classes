public class Livro {
    private String titulo;
    private Autor autor;
    private Capitulo capitulo;

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    public Autor getAutor() {
        return autor;
    }
    public void setCapitulo(Capitulo capitulo) {
        this.capitulo = capitulo;
    }
    public Capitulo getCapitulo() {
        return capitulo;
    }
}