import java.util.ArrayList;
import java.util.List;


public class CadastroFuncionarios {

    // agora vamos criar o metodo que vai guaradr os dados de tosos
    //os funcionarios cadastrados para acessar
    // vamos guardar ela em um array list
    // vamos deixar ela privada pois depois de cadastrada ninguem pode alterar

    private List<Funcionario>listaFuncionarios;

    //aqui criei o contrutor e eu to dizendo que a pasta se inicializa vazia e esta pronta para ser preeenchida
    public CadastroFuncionarios() {
        this.listaFuncionarios = new ArrayList<>();

    }
    // metodo para colocar um funcionario dentro do sistemas, pois a cimas ja arrumamos um espaço
    // e um fiscal para conferir


    //este e o metodo que cadastra e salva
    public void cadastrar(Funcionario f) {
        this.listaFuncionarios.add(f);
        System.out.println("Funcionario " + f.getNome() + " cadastrado com sucesso!");
    }
    // agora precisamos do metodo para buscar este funcionario pelo id dele


    //metod de pesquisa do funcionario fica assim :

    public  Funcionario buscarPorId(String IdBuscando){

        // vamos utilizar pelo for para que ele percora a lista de funcionario chamando cada funciona
        //e perguntando se é ele ate achar
        for (Funcionario f : listaFuncionarios) {

            //se o id for igual o digitado returna o nome do funcionario representado por f
            if (f.getId().equals(IdBuscando)) {
                return f;
            }
        }

        return null; // se olhar todos e não achar nada
    }

    // agora precisamos criar o metodo para remover este funcionario
    // e fica assim :

    public void removerPorId(String idRemover){

        // aqui simplificamos o metodo dizendo pegue a busca que ja criamos
        //utilize aqui tambem para buscar
        Funcionario f = buscarPorId(idRemover);


        //se o resultado for diferente de null significa que a pessoa existe
        if (f != null) {
            this.listaFuncionarios.remove(f); // remove da nossa pasta
            System.out.println("Funcionario " + f.getNome() + " removido com sucesso!");


        } else {
            System.out.println("não foi encontrado nenhum funcionario com esse id!");
        }
    }

}
