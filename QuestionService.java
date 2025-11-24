import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];

   public QuestionService(){
        questions[0] = new Question(1,"Q1","O1","O2","O3","O4","O1");
        questions[1] = new Question(2,"Q2","O1","O2","O3","O4","O2");
        questions[2] = new Question(3,"Q3","O1","O2","O3","O4","O3");
        questions[3] = new Question(4,"Q4","O1","O2","O3","O4","O4");
        questions[4] = new Question(5,"Q5","O1","O2","O3","O4","O5");
        
   }

   String answerList[] = new String[5];

    public void displayQuestion(){
        int i = 0;
        for(Question q: questions){
            System.out.println("Question No: " + q.getId());
            System.out.println("Question: " + q.getQuestion());
            System.out.println("Option 1: " + q.getOpt1());
            System.out.println("Option 2: " + q.getOpt2());
            System.out.println("Option 3: " + q.getOpt3());
            System.out.println("Option 4: " + q.getOpt4());

            Scanner input = new Scanner(System.in);
            answerList[i] = input.nextLine();
            i++;
        }
    }

    public void printRes(){
        int score = 0;
        for(int i=0 ;i < questions.length; i++){
            if(questions[i].getAnswer() == answerList[i]){
                score++;
            }
        }
    
        System.out.println("Your total Score is: " + score);
    }
}
