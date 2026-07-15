
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.*;
import java.util.stream.Collectors;


public class SubmissionUtils {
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

    //Pergunta 1
    public static Submission parseSubmission(String line) {
        String[] tokens = line.split("\t");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm");
        LocalDateTime time = LocalDateTime.parse(tokens[1], formatter);
        Submission sub;
        sub = new Submission(Integer.parseInt(tokens[0]), time, Integer.parseInt(tokens[2]),
                tokens[3], tokens[4], tokens[5], tokens[6], tokens[7], Result.parseSubmissionResult(tokens[8]), State.parseSubmissionState(tokens[9]));
        return sub;
    }

    //________Pergunta 2

    public static List<Submission> readSubmissionsFromFile(String fileName) {
        List<Submission> submissions = new ArrayList<>();
        File file = new File(fileName);

        try {

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            br.readLine(); //ignora uma linha do ficheiro
            String line;
            while ((line = br.readLine()) != null) {

                Submission submission = parseSubmission(line);
                submissions.add(submission);

            }
            fr.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return submissions;
    }


    //Pergunta 3
    public static void writeSubmissionsToFile(String fileName, List<Submission> submissions) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            bw.write("#\tTime\tPoints\tGroup\tId\tTeam\tProblem\tLanguage\tResult\tState\n");
            for (Submission submission : submissions) {
                if (submission != null) {
                    String content = submission.toTabString();
                    bw.write(content);
                    bw.newLine();

                }
            }
            bw.flush();
            bw.close();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    //PROBLEMA 4
    public static void sortSubmissions(List<Submission> submissions) {
        submissions.sort(Submission::compareTo);
    }

    //PROBLEMA 5
    public static void printSubmissions(List<Submission> submissions, int n) {
        for (int i = 0; i < n; i++) {
            if (i < submissions.size()) {
                System.out.println(submissions.get(i).toString());
            }
        }
    }

    //PROBLEMA 6
    public static List<Submission> filterByProblem(List<Submission> submissions, String problem) {
        List<Submission> problemSubmissions = new ArrayList<>();
        for (Submission submission : submissions) {
            if (submission.getProblema().equals(problem)) {
                problemSubmissions.add(submission);

            }
        }

        return problemSubmissions;
    }

    //PROBLEMA 7
    public static Submission getSubmissionWithNumber(List<Submission> submissions, int submissionNumber) {
        Submission numberSubmission = null;
        for (Submission submission : submissions) {
            if (submission.getNumero() == submissionNumber) {
                numberSubmission = submission;
            }
        }
        return numberSubmission;
    }

    //PROBLEMA 8
    public static void printProblemStats(List<Submission> submissions, String problem) {
        int totalSubmissions = 0;
        int acceptedSubmissions = 0;
        int compileTimeErrors = 0;
        int runtimeErrors = 0;
        int wrongAnswers = 0;
        int memoryLimitExceeded = 0;
        int presentationError = 0;
        int timeLimitExceeded = 0;
        int otherErrors = 0;

        for (Submission submission : submissions) {
            if (submission.getProblema().equals(problem)) {
                totalSubmissions++;

                Result result = submission.getResultado();
                if (result == Result.ACCEPTED) {
                    acceptedSubmissions++;
                } else if (result == Result.COMPILE_TIME_ERROR) {
                    compileTimeErrors++;
                } else if (result == Result.RUNTIME_ERROR) {
                    runtimeErrors++;
                } else if (result == Result.WRONG_ANSWER) {
                    wrongAnswers++;
                } else if (result == Result.MEMORY_LIMIT_EXCEEDED) {
                    memoryLimitExceeded++;
                } else if (result == Result.PRESENTATION_ERROR) {
                    presentationError++;
                } else if (result == Result.TIME_LIMIT_EXCEEDED) {
                    timeLimitExceeded++;
                } else {
                    otherErrors++;
                }
            }
        }

        System.out.println("Problem: " + problem);
        System.out.println("Total Submissions: " + totalSubmissions);
        System.out.println("Accepted: " + acceptedSubmissions);
        System.out.println("Presentation Error: " + presentationError);
        System.out.println("Wrong Answer: " + wrongAnswers);
        System.out.println("Memory Limit Exceeded: " + memoryLimitExceeded);
        System.out.println("Time Limit Exceeded: " + timeLimitExceeded);
        System.out.println("Run Time Error: " + runtimeErrors);
        System.out.println("Compile Time Error: " + compileTimeErrors);
        System.out.println("Other Errors: " + otherErrors);

    }

    //PROBLEMA 9
    public static List<Submission> getBestSubmissions(List<Submission> submissions, String teamName) {
        List<Submission> bestSubmissions = new ArrayList<>();
        List<Submission> bestSubProb = new ArrayList<>();
        // Filtra as submissões da equipe especificada
        for (Submission submission : submissions) {
            if (submission.getNomeEquipa().equals(teamName)) {
                bestSubmissions.add(submission);

            }
        }
        List<String> uniqueProblems = bestSubmissions.stream()
                .map(Submission::getProblema)
                .distinct()
                .collect(Collectors.toList());
        for (String problem : uniqueProblems) {
            List<Submission> submissionsForProblem = bestSubmissions.stream()
                    .filter(submission -> submission.getProblema().equals(problem))
                    .sorted(Comparator.comparingInt(Submission::getPontos).reversed())
                    .collect(Collectors.toList());

            if (!submissionsForProblem.isEmpty()) {
                bestSubProb.add(submissionsForProblem.get(0));
            }
        }

        // Ordena a lista final pelo nome do problema
        bestSubProb.sort(Comparator.comparing(Submission::getProblema));

        return bestSubProb;

    }


    //PROBLEMA 10
    public static List<String> getTeams(List<Submission> submissions) {
        List<String> uniqueTeams = new ArrayList<>();

        for (Submission submission : submissions) {
            String teamName = submission.getNomeEquipa();

            if (!uniqueTeams.contains(teamName)) {
                uniqueTeams.add(teamName);
            }
        }

        // Ordena a lista temporária
        Collections.sort(uniqueTeams);

        return uniqueTeams;
    }


    //PROBLEMA 11
    public static void testUpdate() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String fileName;
        List<Submission> submissions = new ArrayList<>();
        try {
            fileName = reader.readLine();
            submissions = readSubmissionsFromFile(fileName);

            // Modo interativo
            String input;
            while (( input= reader.readLine())!=null) {
                String[] tokens = input.split(" ");

                int numberSub = Integer.parseInt(tokens[1]);
                int points = Integer.parseInt(tokens[2]);
                boolean found = false;

                if (tokens[0].equals("UPDATE")) {
                    for (Submission submission : submissions) {
                        if (submission.getNumero() == numberSub) {
                            submission.update(points);
                            System.out.println(submission.toString());
                            found = true;
                        }
                    }
                }

                if (!found) {
                    System.out.println("Invalid Submission!");
                }
                writeSubmissionsToFile(fileName, submissions);}

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}

