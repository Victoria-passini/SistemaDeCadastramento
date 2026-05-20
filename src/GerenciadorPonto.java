import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class GerenciadorPonto {

   /*
   Os parâmetros dentro dos parênteses indicam as matérias-primas que o método
   precisa receber para trabalhar.
   A palavra 'void' significa que este método vai executar a ação de validar e salvar,
   mas não vai devolver nenhum resultado (como um número ou texto) para quem o chamou.
   */

    public void registroHoras(Funcionario funcionario, String dataTexto, String entradaTexto, String saidaTexto) {


    // aqui eu estou convertendo as horas em texto, ou seja so para olhamos
    //as horas e estar certinha e não cheia de codigos

        LocalTime horaEntrada = LocalTime.parse(entradaTexto);
        LocalTime horaSaida = LocalTime.parse(saidaTexto);


    //agora precisamos criar o limite das horas, o horario que é permitido os funcionarios
    // entrar e se registrarem, tem um ponto importante, quando quisermos
    // fazer a separação das horas e necessario usar a virgula em vez de dois pontos
    // ficando assim

        LocalTime LimiteEntrada = LocalTime.of(6, 0);
        LocalTime LimiteSaida = LocalTime.of(22, 0);


    //agora precisamos criar a ficalização ver se ninguem vai bater este ponto
    //antes dos horarios permitidos, importante anotação para o aprendizado
    //.isBefore(...): Significa "é antes de"..isAfter(...): Significa "é depois de"


    //METODO DA ENTRADA
        if (horaEntrada.isBefore(LimiteEntrada)) {
            System.out.println("[ERRO] O HORARIO DE ENTRADA NÃO PODE SER ANTES DAS 06:00 HORAS ");
            return;
        }


    // METODO DE SAIDA
        if (horaSaida.isAfter(LimiteSaida)) {
            System.out.println("[ERRO] O HORARIO DE SAIDA NÃO PODE SER ANTES DAS 22:00 HORAS ");
            return;
        }


    //METODO DE HORARIO CONFUSO OU INVETIDO
        if (horaSaida.isBefore(horaEntrada) || horaSaida.equals(horaEntrada)) {
            System.out.println("[ERRO] O HORARIO DE SAIDA DEVE SER DEPOIS DO HORARIO DE ENTRADA ");
            return;
        }

    // agora precisamos colocar o metodo para calcular nossas horas o java.S
    // possui ja um metodo que ajuda a calcular, nos importamos no começo
    //da pagina e agora vamos registrar aqui o metodo : ChronoUnit.HOURS.between este e o que calcula horas


    //vamos descobrir o tempo total entra a entrada e  saida

        long horasTotais = ChronoUnit.HOURS.between(horaEntrada, horaSaida);


    // aqui estamos fazendo o calculo das horas totais menos 1 hora de almoço

        long horasTrabalhadas = horasTotais - 1;


    //calculo das horas extras tambem entram aqui e vamos usar o padrão
    // brasileitro de 8 horas diarias comum

        long horasExtras = 0;


    // agora precisamos fazer as comparaçoes das horas que vai seguir como
    // se fosse um fiscal das horas trablhadas saindas e ntradas e extras

        if (horasTrabalhadas> 8){ //se as horas trabalhadas forem maiores que 8 você tira
            //8 horas estras e ela vai vai contar como horas extras e o contador começa a partir de 0
            horasExtras = horasTrabalhadas -8;
        }

    // agora como temos algumas resalvas de alguns funcionarios, vamos fazer pelos comuns
    // o que vão ser registrados

        // estou dizendo que esse tipo de funcionario do tipo analista e assitem so podem fazer 3
        //horas estras por dia
        if (funcionario.getTipo() == TipoFuncionario.ANALISTA|| funcionario.getTipo()== TipoFuncionario.ASSISTENTE) {
            if (horasExtras > 3) {
                System.out.println("[ERRO] Analistas e Assistentes podem fazer no máximo 3 horas extras por dia!");
                return;
            }
        }

    //aqui eu to falando do tipo coordenador ele so pode fazer 5 horas extras por dias

            if (funcionario.getTipo() == TipoFuncionario.COORDENADOR){
                if (horasExtras > 5) {
                    System.out.println("[ERRO] Coordenadores podem fazer no máximo 5 horas extras por dia!");
                    return;

                }
            }

    // agora precisamos fazer o salvamento das informaçoes depois de percorrer
    // todos os if.

    // aqui vamos primeiro convertei a data que vai ser inserida em texto String por a hora
    //aceita pelo java.S e o codigo fica assim, fizemos o mesmo com a hora. so que aqui
    // estamos invertendo pois vamos receber de fora

        java.time.LocalDate dataReal = java.time.LocalDate.parse(dataTexto);


    //vamos criar o salvamento do registro de ponto com data e o horario

        RegistroPonto novoPonto = new RegistroPonto(horaEntrada, horaSaida , dataReal);

        funcionario.getHistoricoPontos().add(novoPonto);

        System.out.println(" Ponto regstrado com sucesso para " + funcionario.getNome()+ "!");


        }

    }

