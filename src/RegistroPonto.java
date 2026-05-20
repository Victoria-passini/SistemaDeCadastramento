import java.time.LocalDate;
import java.time.LocalTime;

public class RegistroPonto {


    /* o sistema java já possui os métodos de guardar a hora e a data atualizados, o nome
    desses métodos se chama -	LOCALDATE - LOCALTIME- como eu estou criando um sistema onde
    eu não quero que seja alterado os dados de data e hora, eu preciso privar também, assim esse
    método fica seguro, e sem a interferência de terceiros, porém vamos ter que usar os nosso GETS,
    pois queremos que esses dados apareçam. */



    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;


    /* aqui também precisamos do construtor para certificarmos que os parâmetros recebidos estão corretos */

    public RegistroPonto(LocalTime horaEntrada,LocalTime horaSaida, LocalDate data) {
        this.data =  data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
    }

    public LocalTime getHoraEntrada() {
        return horaEntrada;
    }

    public LocalTime getHoraSaida() {
        return horaSaida;
    }

    public LocalDate getData() {
        return data;
    }
}
