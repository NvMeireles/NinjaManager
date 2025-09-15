package NinjaManager;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner menu = new Scanner(System.in);
        int loop = 0;
        Ninja ListaDeNinjas[] = new Ninja[100];
        Uchiha ListaDeUchihas[] = new Uchiha[100];
        int posicaoNinjas = 0;
        int posicaoUchihas = 0;
        while (loop != 4) {
            System.out.println("===== Menu Ninja =====");
            System.out.println("1. Adicionar Ninja Novo");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Atualizar Habilidade Especial");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");


            int opcao = menu.nextInt();
            switch (opcao){
                case 1:
                    System.out.println("O ninja é um Uchiha?");
                    System.out.println("[1] Sim");
                    System.out.println("[2] Não");
                    int opcaouchiha = menu.nextInt();
                    switch (opcaouchiha) {
                        case 1:
                            Uchiha uchihaCriado = new Uchiha();
                            uchihaCriado.CadastroNinja();
                            ListaDeUchihas[posicaoUchihas] = uchihaCriado;
                            posicaoUchihas++;
                            break;
                        case 2:
                            Ninja ninjaCriado = new Ninja();
                            ninjaCriado.CadastroNinja();
                            ListaDeNinjas[posicaoNinjas] = ninjaCriado;
                            posicaoNinjas++;
                            break;
                        default:
                            System.out.println("Digite uma resposta válida!");
                            break;
                    }
                    break;
                case 2:
                    if (posicaoNinjas == 0 && posicaoUchihas == 0){
                        System.out.println("Nenhum Ninja Criado!!");
                    } else {
                        System.out.println("Listar Ninjas padrão ou Uchihas?");
                        System.out.println("[1] Ninjas Padrão");
                        System.out.println("[2] Ninjas Uchihas");
                        int opcaolista = menu.nextInt();
                        switch (opcaolista){
                            case 1:
                                if (posicaoNinjas == 0){
                                    System.out.println("Nenhum Ninja padrão Cadastrado!!");
                                }
                                else {
                                    for (int i = 0; i < posicaoNinjas; i++) {
                                        ListaDeNinjas[i].mostrarInformacoes();
                                    }
                                }
                                break;
                            case 2:
                                if (posicaoUchihas == 0)
                                    System.out.println("Nenhum ninja Uchiha Cadrastado!!");
                                else {
                                    for (int i = 0; i < posicaoUchihas; i++) {
                                        ListaDeUchihas[i].mostrarInformacoes();
                                    }
                                }
                                break;
                        }


                    }
                    break;
                case 3:
                    System.out.println("Selecione o ninja desejado: ");
                    if (posicaoUchihas == 0){
                        System.out.println("Nenhum Ninja Criado!!");
                    } else {
                        for (int i = 0; i < posicaoUchihas; i++) {
                            System.out.println((i + 1) + " - " + ListaDeUchihas[i].nome);
                        }
                        int uchihaSelecionado = menu.nextInt();
                        menu.nextLine();
                        System.out.println("Qual será a nova habilidade especial?");
                        String novaHabilidadeEspecial = menu.nextLine();


                        ListaDeUchihas[uchihaSelecionado - 1].habilidadeEspecial = novaHabilidadeEspecial;
                    }
                    break;
                case 4:
                    System.out.println("Fim do cadastro!!!");
                    loop = 4;
                    break;
                default:
                    System.out.println("Digite um numero valido!");
                    break;
            }


        }
    }
}




