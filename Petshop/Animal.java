package Petshop;

public class Animal {

    private String nome;
    private String especie;
    
    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void mudarNome(String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("É necessário um nome.");
        } else {
            this.nome = novoNome;
            System.out.println("Nome alterado.");
        }
    }

    public void consultarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Espécie: " + especie);
    }
}