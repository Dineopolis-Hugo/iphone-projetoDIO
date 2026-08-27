import apps.App_navegador;
import apps.App_telefone;
import apps.Player_musical;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Iphone  {
  static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args)  {

        App_navegador appNavegador = new App_navegador();
        App_telefone appTelefone = new App_telefone();
        Player_musical playerMusical = new Player_musical();
        //criando objetos da classe para acessar métodos

        //var das escolhas de menu
        int escolhaSwitch= 0;
        int escolhaMenu;

        //TODO:Revisar todo o código pra depois lançar

      do {
          try {
              //Loop englobando toda a aplicação
              //para ser possível voltar dos métodos dos "APPS" para o menu de "APPS"
              do {

                  //menu inicial
                  System.out.println("SELECIONE O APP PARA ENTRAR");
                  System.out.println("0- Desligar Iphone");
                  System.out.println("1- Navegador");
                  System.out.println("2- Telefone");
                  System.out.println("3- Music Player");
                  escolhaMenu = scanner.nextInt();

                  if (escolhaMenu < 0 || escolhaMenu > 3) System.err.println("ESCOLHA UMA OPÇÃO VÁLIDA");
                  //se o número da escolha não estiver entre ZERO e TRÊS ele printa a mensagem acima:
              }
              while (escolhaMenu < 0 || escolhaMenu > 3);
              //repete em loop o menu até que eu escolha uma opção de ZERO a TRÊS

              do {
                  //repete em loop as funcionalidades dos "APPS" até que eu escolha uma opção de ZERO a TRÊS
                  switch (escolhaMenu) {
                      case 0: {
                          //Case ZERO: encerra programa
                          System.exit(0);
                      }

                      case 1: {
                          //case 1: acessa funcionalidades do app NAVEGADOR
                          System.out.println("Escolha uma das opções:");
                          System.out.println("0- voltar ao menu de APPS");
                          System.out.println("1- exibir nova página");
                          System.out.println("2- atualizar a página");
                          System.out.println("3- adicionar nova aba");
                          escolhaSwitch = scanner.nextInt();

                          if (escolhaSwitch < 0 || escolhaSwitch > 3) System.err.println("ESCOLHA UMA OPÇÃO VÁLIDA");
                          //se o número da escolha não estiver entre ZERO e TRÊS ele printa a mensagem acima:

                          if (escolhaSwitch == 0) break;
                              //se escolher essa opção volta ao menu APP
                          else if (escolhaSwitch == 1) {

                              System.out.println("Qual página você quer acessar?");
                              appNavegador.setNovaPagina(scanner.next());
                              appNavegador.exibirNovaPagina();

                          } else if (escolhaSwitch == 2) {
                              try {
                                  appNavegador.atualizarPagina();
                              } catch (InterruptedException e) {
                                  //tratando a exceção que o método lança (por causa do sleep)
                                  //para ele rodar
                              }
                          } else if (escolhaSwitch == 3) {
                              appNavegador.adicionarNovaAba();
                          }

                          break;
                      }

                      case 2: {
                          //case 2: acessa funcionalidades do app TELEFONE
                          System.out.println("Escolha uma das opções:");
                          System.out.println("0- voltar ao menu de APPS");
                          System.out.println("1- ligar");
                          System.out.println("2- atender");
                          System.out.println("3- iniciar correio de voz");
                          escolhaSwitch = scanner.nextInt();

                          if (escolhaSwitch < 0 || escolhaSwitch > 3) System.err.println("ESCOLHA UMA OPÇÃO VÁLIDA");
                          //se o número da escolha não estiver entre ZERO e TRÊS ele printa a mensagem acima:

                          if (escolhaSwitch == 0)
                              break;
                              //se escolher essa opção volta ao menu APP

                          else if (escolhaSwitch == 1) {
                              System.out.println("Insira o DDD");
                              appTelefone.setDdd(scanner.nextByte());

                              System.out.println("Digite o número para ligar");
                              appTelefone.setNumeroParaLigar(scanner.next());
                              appTelefone.ligar();
                          } else if (escolhaSwitch == 2) {
                              System.out.println("Você está recebendo uma chamada, deseja atender?");
                              appTelefone.setRespostaAtenderTelefone(scanner.next());
                              appTelefone.atende();
                          } else if (escolhaSwitch == 3) {
                              appTelefone.iniciarCorreiodeVoz();

                          }
                          break;
                      }
                      case 3: {
                          //case 3: acessa funcionalidades do app PLAYER MUSICAL
                          System.out.println("Escolha uma das opções:");
                          System.out.println("0- voltar ao menu de APPS");
                          System.out.println("1- tocar música");
                          System.out.println("2- pausar música");
                          System.out.println("3- escolherMusica");
                          escolhaSwitch = scanner.nextInt();

                          if (escolhaSwitch < 0 || escolhaSwitch > 3) System.err.println("ESCOLHA UMA OPÇÃO VÁLIDA");
                          //se o número da escolha não estiver entre ZERO e TRÊS ele printa a mensagem acima:

                          if (escolhaSwitch == 0) {
                              break;
                          }
                          //se escolher essa opção volta ao menu APP

                          else if (escolhaSwitch == 1) {
                              playerMusical.tocarMusica();
                          } else if (escolhaSwitch == 2) {
                              playerMusical.pausarMusica();
                          } else if (escolhaSwitch == 3) {
                              System.out.println("Digite o nome da sua música escolhida");
                              playerMusical.setMusicaEscolhida(scanner.next());
                              playerMusical.escolherMusica();
                          }
                          break;
                      }
                  }
              }
              while (escolhaSwitch < 0 || escolhaSwitch > 3);
          }catch (InputMismatchException e){
              System.err.println("DIGITE APENAS NÚMEROS");
              scanner.nextLine();
          }

      }
      while (true);
    }
}
