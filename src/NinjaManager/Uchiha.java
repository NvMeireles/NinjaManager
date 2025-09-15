package NinjaManager;

import java.util.Scanner;

public class Uchiha extends Ninja{
    String habilidadeEspecial;

    @Override
    public void CadastroNinja() {
        super.CadastroNinja();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual habilidade especial do ninja");
        this.habilidadeEspecial = scanner.nextLine();
    }

    public void mostrarHabilidadeEspecial(){
        System.out.println("O ninja tem a habilidade: " + this.habilidadeEspecial);
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        mostrarHabilidadeEspecial();
    }

}
