public class ProgramaAssociacao {
    public static void main(String[] args) {

        Autor autor = new Autor();
        autor.setNome("Machado de Assis");

        Capitulo capitulo = new Capitulo();
        capitulo.setTitulo("Capítulo 1 - O Começo");

        Livro livro = new Livro();
        livro.setTitulo("Dom Casmurro");
        livro.setAutor(autor);
        livro.setCapitulo(capitulo);

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNome("Biblioteca Central");
        biblioteca.setLivro(livro);

        System.out.println("===== DADOS DA BIBLIOTECA =====");
        System.out.println("Biblioteca: " + biblioteca.getNome());
        System.out.println("Livro: " + biblioteca.getLivro().getTitulo());
        System.out.println("Autor: " + biblioteca.getLivro().getAutor().getNome());
        System.out.println("Capítulo: " + biblioteca.getLivro().getCapitulo().getTitulo());
    }
}