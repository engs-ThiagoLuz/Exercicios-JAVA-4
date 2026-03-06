package Petshop;

public class Main {

    public static void main(String[] args) {

        Animal animal1 = new Animal();

        animal1.setEspecie("Cachorro");
        animal1.mudarNome("Dogão");
        animal1.consultarDados();

        System.out.println();

        animal1.mudarNome("");
        animal1.consultarDados();
    }
}
