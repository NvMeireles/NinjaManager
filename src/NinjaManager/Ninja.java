package NinjaManager;

import java.util.Scanner;


public class Ninja {


    String nome;
    int idade;
    String missao;
    String nivelDificuldade;
    String statusMissao;


    public void mostrarInformacoes() {
        System.out.println("----------------");
        System.out.println("NOME: " + nome);
        System.out.println("IDADE: " + idade);
        System.out.println("MISSAO: " + missao);
        System.out.println("NIVEL DE DIFICULDADE: "+ nivelDificuldade);
        System.out.println("STATUS: " + statusMissao);
    }


    public void CadastroNinja(){
        Scanner menu = new Scanner(System.in);
        System.out.println("Digite o nome do ninja: ");
        String ninjaNome = menu.nextLine();
        System.out.println("Digite a idade do ninja: ");
        int ninjaIdade = menu.nextInt();
        menu.nextLine();
        System.out.println("Digite a missao do ninja: ");
        String ninjaMissao = menu.nextLine();
        System.out.println("Digite a dificuldade da missão: ");
        String ninjaNivelDificuldade = menu.nextLine();
        System.out.println("Digite o Status da missão");
        String ninjaStatusMissao = menu.nextLine();


        this.nome = ninjaNome;
        this.idade = ninjaIdade;
        this.missao = ninjaMissao;
        this.nivelDificuldade = ninjaNivelDificuldade;
        this.statusMissao = ninjaStatusMissao;


    }
}
