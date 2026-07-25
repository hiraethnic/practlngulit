import java.util.Scanner;

public class flashcard {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int score = 0;

        String[] questions = {" In which year did LeBron James make his NBA debut?",
                               "Which NBA team did LeBron James win his first championship with?",
                                "What is LeBron James's nickname, often associated with his hometown?"};

        String[] answers = {"2003", "Miami Heat", "King James"};



        for(int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);

            System.out.println("Your answer?:");
            String userAnswer = scanner.nextLine();

            if(userAnswer.equalsIgnoreCase(answers[i])){
                score++;
                System.out.println("Correct!!");
            }
            else{
                System.out.println("Incorrect");
            }
        }
        scanner.close();
    }
}
