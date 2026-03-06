package Escola;
public class Aluno {

    private String nome;
    private double nota;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarNota(double valor) {
        if (valor > 0 && (nota + valor) <= 10) {
            nota += valor;
            System.out.println("Nota adicionada.");
        } else {
            System.out.println("Nota não pode ultrapassar o valor de 10.");
        }
    }

    public void retirarNota(double valor) {
        if (valor > 0 && nota >= valor) {
            nota -= valor;
            System.out.println("Nota retirada.");
        } else {
            System.out.println("Não é possível retirar essa quantia de nota.");
        }
    }

    public double consultarNota() {
        return nota;
    }
}