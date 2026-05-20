import java.util.ArrayList;
import java.util.List;
public class Funcionario {

/*Aqui eu estou privando dados que não vão poder ser alterados, nem por pessoas da
empresa que vão fazer o cadastramento nem mesmo por programadores que não tiver
acesso a class Mae
*/

    private String nome;
    private String id;
    private TipoFuncionario tipo;


/* criamos um array, pois precisamos armazenar esses dados, de forma, o nosso array se HistoricoPontos e só aceita o que vem de RegistroPonto, ele precisa entrar no construtor e precisa ser mostrado então também recebe o GET*/

    private List<RegistroPonto> historicoPontos;




/* aqui criamos um construtor para sempre conferir que todos os campos foram preenchidos
e todos os requisitos foram conferidos, o construtor e como se fosse o fiscal.
*/

    public Funcionario(String nome, String id, TipoFuncionario tipo) {
        this.nome = nome;
        this.id = id;
        this.tipo = tipo;
        this.historicoPontos = new ArrayList<>();

    }

/* o método GET está sendo utilizado porque eu estou usando a palavra private nos dados
todas as vezes que eu uso private, ninguém vai poder alterar ou mexer, nem quem //manipula o sistema, nem quem manipula programando, e para eu permitir que essas
pessoas pelo menos vejam eu uso o -GET- ele faz com que as pessoas possam ver
pesquisar por ela mas não interagir diretamente no sentido de alterar.
*/

    public String getNome() {
        return this.nome;
    }
    public String getId() {
        return this.id;
    }
    public TipoFuncionario getTipo() {
        return this.tipo;
    }

   public List< RegistroPonto> getHistoricoPontos() {
        return this.historicoPontos;
    }


    }
