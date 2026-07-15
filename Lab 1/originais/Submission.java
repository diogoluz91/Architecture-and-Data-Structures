import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Submission {

    //membros da classe
    

    //métodos da classe
 
    public Submission(int numero, LocalDateTime tempo, int pontos, String grupo, String idEquipa, String nomeEquipa, String problema, String linguagem, Result resultado, State estado) {
        //TODO: implement
    }

    
    public int getNumero()
    {
        //TODO: implement
		return 0;
    }

    public LocalDateTime getTempo()
    {
        //TODO: implement
		return null;
    }

    public int getPontos() 
	{ 
		//TODO: implement
		return 0;
	}

    public String getGrupo()
	{
		//TODO: implement
		return null;
	}

    public String getIdEquipa()
    {
        //TODO: implement
		return null;
    }

    public String getNomeEquipa() 
	{ 
		//TODO: implement
		return null;
	}

    public String getProblema() 
	{
		//TODO: implement
		return null;
	}

    public String getLinguagem() 
	{
		//TODO: implement
		return null;
	}

    public Result getResultado() 
	{ 
		//TODO: implement
		return null;
	};

    public State getEstado() 
	{
		//TODO: implement
		return null;
	};



    //atualiza o número de pontos obtido numa determinada submissão.
    //O membro resultado deverá ser alterado para Accepted, e o membro estado para Final.
    public void update(int pontos)
    {
        //TODO: implement
    }

    public boolean equals(Submission that)
    {
        //TODO: implement
		return false;
    }

    public int compareTo(Submission that)
    {
		//TODO: implement
		return 0;
    }

    @Override
    //Escreve alguma da informação de uma submissão numa única string, e retorna essa string
    //O formato a usar deve ser:
    //<número submissão>,<tempo>,<pontos>,<id da equipa>,<problema>,<resultado>,<estado>
    public String toString()
    {
        //dica: usar este formatador para imprimir o tempo para o ecrâ, ver método format da classe LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");

        //TODO: implement
		return "";
    }

    //Escreve a informação completa de uma submissão numa única string, e retorna essa string
    //os campos da submissão estão separados por tab ('\t')
    //<número submissão><tempo><pontos><grupo><id da equipa><nome da equipa><problema><linguagem><resultado><estado>
    public String toTabString()
    {
        //dica: usar este formatador para imprimir o tempo para o ecrâ, ver método format da classe LocalDateTime
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");

        //TODO: implement
		return "";
    }
}

