//package P1;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Submission {
    //membros da classe
    private int numero;
    private LocalDateTime tempo;
    private int pontos;
    private String grupo;
    private String id_equipa;
    private String nome_equipa;
    private String problema;
    private String linguagem;
    private Result resultado;
    private State estado;

    /*public enum State {
        Pending, Final
    }

    public enum Result {
        Accepted, Presentation_Error,
        Wrong_Answer, Output_Limit_Exceeded,
        Memory_Limit_Exceeded, Time_Limit_Exceeded,
        Invalid_Function, Runtime_Error, Compile_Time_Error,
        Invalid_Submission, Program_Size_Exceeded, Requires_Reevaluation,
        Evaluating
    }*/
    //métodos da classe

    public Submission(int numero, LocalDateTime tempo, int pontos, String grupo, String idEquipa, String nomeEquipa, String problema, String linguagem, Result resultado, State estado) {
        //TODO: implement
        this.numero = numero;
        this.tempo = tempo;
        this.pontos = pontos;
        this.grupo = grupo;
        this.id_equipa = idEquipa;
        this.nome_equipa = nomeEquipa;
        this.problema = problema;
        this.linguagem = linguagem;
        this.resultado = resultado;
        this.estado = estado;
    }


    public int getNumero() {
        //TODO: implement
        return this.numero;
    }

    public LocalDateTime getTempo() {
        //TODO: implement
        return this.tempo;
    }

    public int getPontos() {
        //TODO: implement
        return this.pontos;
    }

    public String getGrupo() {
        //TODO: implement
        return this.grupo;
    }

    public String getIdEquipa() {
        //TODO: implement
        return this.id_equipa;
    }

    public String getNomeEquipa() {
        //TODO: implement
        return this.nome_equipa;
    }

    public String getProblema() {
        //TODO: implement
        return this.problema;
    }

    public String getLinguagem() {
        //TODO: implement
        return this.linguagem;
    }

    public Result getResultado() {


        return this.resultado;
    }

    public State getEstado() {
        //TODO: implement

        return this.estado;
    }


    //atualiza o número de pontos obtido numa determinada submissão.
    //O membro resultado deverá ser alterado para Accepted, e o membro estado para Final.
    public void update(int pontos) {
        this.pontos = pontos;
        this.resultado = Result.ACCEPTED;
        this.estado = State.FINAL;
    }

    public boolean equals(Submission that) {
        if (that == null) {
            return false;
        }
        return this.numero == (that.numero);
    }

    public int compareTo(Submission that) {
        if (this.numero == that.numero) {
            return 0;
        } else if (this.numero < that.numero) {
            return 1;
        } else {
            return -1;
        }
    }

    @Override
    //Escreve alguma da informação de uma submissão numa única string, e retorna essa string
    //O formato a usar deve ser:
    //<número submissão>,<tempo>,<pontos>,<id da equipa>,<problema>,<resultado>,<estado>
    public String toString() {
        //dica: usar este formatador para imprimir o tempo para o ecrâ, ver método format da classe LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        return String.format("%d,%s,%d,%s,%s,%s,%s",
                this.numero, this.tempo.format(formatter), this.pontos, this.id_equipa, this.problema, this.resultado, this.estado);
    }

    //Escreve a informação completa de uma submissão numa única string, e retorna essa string
    //os campos da submissão estão separados por tab ('\t')
    //<número submissão><tempo><pontos><grupo><id da equipa><nome da equipa><problema><linguagem><resultado><estado>
    public String toTabString() {
        //dica: usar este formatador para imprimir o tempo para o ecrâ, ver método format da classe LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        return String.format("%d\t%s\t%d\t%s\t%s\t%s\t%s\t%s\t%s\t%s",
                this.numero, this.tempo.format(formatter), this.pontos,this.grupo,this.id_equipa, this.nome_equipa, this.problema, this.linguagem,this.resultado, this.estado);

    }

}
