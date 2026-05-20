import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    CadastroFuncionarios cadastro = new CadastroFuncionarios();
    GerenciadorPonto gerenciadorPonto = new GerenciadorPonto();



    int opcao = 0;

    // enquato o usuario n digitar 5 para sair continue rodando

    while(opcao != 5){

        System.out.println("\n--- PORTAL DE RECURSOS HUMANOS ---");
        System.out.println("1. Cadastrar Funcionário");
        System.out.println("2. Registrar Ponto");
        System.out.println("3. Listar Pontos de um Funcionário");
        System.out.println("4. Remover Funcionário");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");

        opcao = teclado.nextInt();
        teclado.nextLine();

        switch (opcao) {
            case 1:
                System.out.println("\n[Menu] Iniciando cadastro...");

                System.out.println("Digite o ID do Funcionario:  ");
                String id = teclado.nextLine();

                System.out.print("Digite o Nome do funcionário: ");
                String nome = teclado.nextLine();

                System.out.print("Digite o Cargo (GERENTE, COORDENADOR, ANALISTA, ASSISTENTE, ESTAGIARIO): ");
                String cargoTexto = teclado.nextLine().toUpperCase();   // O .toUpperCase() serve para converter o texto para maiúsculas caso o usuário digite "analista"

                // Transformamos o texto digitado no Enum correspondente
                TipoFuncionario tipo = TipoFuncionario.valueOf(cargoTexto);

                // Criamos o objeto Funcionário (chamando o nosso "fiscal" Construtor)
                Funcionario novoFuncionario = new Funcionario(nome, id, tipo);

                // Guardamos o funcionário no nosso banco de dados usando o método do Bloco 3
                cadastro.cadastrar(novoFuncionario);


                break;


            case 2:
                System.out.println("\n[Menu] Iniciando registro de ponto...");

                System.out.println("\n--- REGISTRAR PONTO ELETRÔNICO ---");
                System.out.print("Digite o ID do funcionário: ");
                String idBuscaPonto = teclado.nextLine();

                //para encontrar o funcionario usando id

                Funcionario funcPonto = cadastro.buscarPorId(idBuscaPonto);

                if (funcPonto == null) {
                    System.out.println("Funcionario não encontrado");
                    } else {
                    System.out.println(" Digiste a data no formato : AAAA - MM - DD, ex: 2026-05-19: ");
                    String data = teclado.nextLine();


                    System.out.print("Digite a hora de entrada (Formato: HH:MM, ex: 08:00): ");
                    String entrada = teclado.nextLine();

                    System.out.print("Digite a hora de saída (Formato: HH:MM, ex: 17:00): ");
                    String saida = teclado.nextLine();

                    // Envia o funcionário encontrado e as strings para o cérebro de validação do Bloco 2
                    gerenciadorPonto.registroHoras(funcPonto, data, entrada, saida);
                }

                break;

            case 3:
                System.out.println("\n[Menu] Iniciando listagem de pontos...");

                System.out.println("\n--- HISTÓRICO DE PONTOS DO FUNCIONÁRIO ---");
                System.out.print("Digite o ID do funcionário: ");
                String idListar = teclado.nextLine();

                Funcionario FunListar = cadastro.buscarPorId(idListar);
                if (FunListar == null) {
                    System.out.println("Funcionario não encontrado.");

                }
                else
                    if (FunListar.getHistoricoPontos().isEmpty()) {
                        System.out.println("Este funcionario não possui nenhum registro");

                    }else {
                        System.out.println("Pontos registrados para: " + FunListar.getNome());

                        for (RegistroPonto ponto : FunListar.getHistoricoPontos()) {
                            System.out.println("Data: "+ponto.getData() + "\n Entrada: " + ponto.getHoraEntrada() + "\n Saida: " + ponto.getHoraSaida());
                        }
                    }
                break;
            case 4:
                System.out.println("\n[Menu] Iniciando remoção...");
                System.out.println("\n--- DEMITIR / REMOVER FUNCIONÁRIO ---");
                System.out.print("Digite o ID do funcionário que deseja remover: ");
                String idRemover = teclado.nextLine();

                cadastro.removerPorId(idRemover);
                break;
            case 5:
                System.out.println("Saindo...");
                break;
            default:
                System.out.println("[ALERTA] Opção inválida! Tente novamente.");
                break;
        }


    }
        System.out.println("Sistema encerrado. Até logo!");





        }
    }


