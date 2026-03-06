package Escola;

public class Main {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno();

        aluno1.setNome("Carlitos");

        aluno1.adicionarNota(7);
        aluno1.adicionarNota(5); 

        aluno1.retirarNota(2);
        aluno1.retirarNota(10);

        System.out.println("Aluno: " + aluno1.getNome());
        System.out.println("Nota final: " + aluno1.consultarNota());
    }
}

