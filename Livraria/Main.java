package Livraria;

public class Main {

    public static void main(String[] args) {

        Livro livro1 = new Livro();

        livro1.setTitulo("O menino do dedo verde");
        livro1.setAutor("Maurice Druon");
        livro1.setAno(1957);

        System.out.println("Título: " + livro1.getTitulo());
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Ano: " + livro1.getAno());

    }
}
