import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Submission sub1 = new Submission(68000, LocalDateTime.of(2023, 02, 01, 00, 00, 01), 3, "nomeGrupo1", "team1", "nomeEquipa1", "A", "Java", Result.ACCEPTED, State.FINAL);
        Submission sub2 = new Submission(45563, LocalDateTime.now(), 1, "grupo2", "equipa2", "equipa2", "B", "C", Result.COMPILE_TIME_ERROR, State.PENDING);

        int numero1 = sub1.getNumero();
        LocalDateTime tempo1 = sub1.getTempo();
        int points1 = sub1.getPontos();
        String grupo1 = sub1.getGrupo();
        String idteam1 = sub1.getIdEquipa();
        System.out.println("numero=" + numero1);
        System.out.println("tempo" + tempo1);
        System.out.println("pontos" + points1);
        System.out.println("id team" + idteam1);
        System.out.println("grupo" + grupo1);
        System.out.println("tempo=" + tempo1);
        System.out.println();

        System.out.println(sub2.getEstado());
        System.out.println(sub2.getGrupo());
        System.out.println(sub2.getLinguagem());
        System.out.println(sub2.getNumero());
        System.out.println(sub2.getTempo());
        System.out.println();

        System.out.println((sub2.toString()));
        System.out.println("toTab =" + sub1.toTabString());
        System.out.println();

        //TESTE B
        //1º
        /*Submission sub3 = SubmissionUtils.parseSubmission("10000\t2023/10/02 17:44\t5\tgrupo\tid da equipa\tnome da equipa\tproblema\tlinguagem\tOutput Limit Exceeded\tpending");
        System.out.println("Numero=" + sub3.getNumero());
        System.out.println("Tempo = " + sub3.getTempo());
        System.out.println("Pontos = " + sub3.getPontos());
        System.out.println("Grupo = " + sub3.getGrupo());
        System.out.println("id team = " + sub3.getIdEquipa());
        System.out.println("Nome equipa = " + sub3.getNomeEquipa());
        System.out.println("Problema ->" + sub3.getProblema());
        System.out.println("Linguagem ->" + sub3.getLinguagem());
        System.out.println("Resultado ->" + sub3.getResultado());
        System.out.println("Estado ->" + sub3.getEstado());
        System.out.println();
*/
        //TESTE 2-fileName
        // List<Submission> listSub = new ArrayList<>();
        //listSub = SubmissionUtils.readSubmissionsFromFile("exemplo_submissoes_original.tsv");
        //SubmissionUtils.printSubmissions(listSub,listSub.size());

        //teste 3-
       // SubmissionUtils.writeSubmissionsToFile("exemplo_submissoes_original.tsv", SubmissionUtils.readSubmissionsFromFile("exemplo_submissoes_original.tsv"));

        //problema 4
        //SubmissionUtils.sortSubmissions(SubmissionUtils.readSubmissionsFromFile("exemplo_submissoes_original.tsv"));
        //problema 5
        //SubmissionUtils.printSubmissions(SubmissionUtils.readSubmissionsFromFile("exemplo_submissoes_original.tsv"), 2);
        //PROBLEMA 6
       // System.out.println(SubmissionUtils.filterByProblem((SubmissionUtils.readSubmissionsFromFile("exemplo_submissoes_original.tsv")),"that does not exist"));

        //P11
        SubmissionUtils.testUpdate();
    }

}