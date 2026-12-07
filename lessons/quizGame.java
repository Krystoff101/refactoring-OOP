package lessons;

import java.util.Scanner;

public class quizGame {
    public static void main(String[] args){

        //JAVA QUIZ GAME

        // QUESTION array[]
        String[] question = { "Topic: History of Jesus and Followers - Origins\n" +
                                      "In which province of the Roman Empire was Jesus of Nazareth born and raised?",
                              "Topic: History of Jesus and Followers - Ministryn\n" +
                                      "What was the primary format of storytelling that Jesus used during his public ministry to teach spiritual and moral lessons?",
                              "Topic: History of Jesus and Followers - The Crucifixion\n" +
                                      "Who was the Roman procurator (governor) of Judea who presided over the trial of Jesus and ordered his crucifixion?",
                              "Topic: History of Jesus and Followers - Early Church\n" +
                                      "According to early Christian history, which event marked the descent of the Holy Spirit upon the disciples, prompting them to begin preaching in public?",
                              "Topic: History of Jesus and Followers - Apostles\n" +
                                      "Which prominent follower of Jesus is traditionally regarded as the leader of the early church in Jerusalem and the \"rock\" upon which the church was built?",
                              "Topic: History of Jesus and Followers - Missionary Work\n" +
                                      "Which early Christian figure, originally known as Saul of Tarsus, became a major missionary to the Gentiles and authored many of the letters in the New Testament?",
                              "Topic: History of Jesus and Followers - Persecution\n" +
                                      "Under which Roman Emperor did the first major, state-sponsored persecution of Christians take place in Rome following a great fire in 64 AD?",
                              "Topic: History of Jesus and Followers - Formalization\n" +
                                      "Which major council, convened by Emperor Constantine in 325 AD, was the first ecumenical council aimed at establishing a uniform Christian doctrine?" };

        // OPTIONS array[]
        String[][] options = {{"A.) Judea", "B.) Britannia", "C.) Achaia","D.) Gaul"},
                              {"A.) Epic Poetry", "B.) Parables", "C.) Theatrical plays","D.) Socratic dialogue"},
                              {"A.) Pontius Pilate", "B.) Herod Antipas", "C.) Julius Caesar","D.) Felix"},
                              {"A.) The Council of Jerusalem", "B.) The Day of Pentecost", "C.) The Road to Damascus","D.) The Transfiguration"},
                              {"A.) Judas Iscariot", "B.) Simon Peter", "C.) Thomas Didymus","D.) Luke the Evangelist"},
                              {"A.) Paul", "B.) Barnabas", "C.) Timothy","D.) Stephen"},
                              {"A.) Augustus", "B.) Nero", "C.) Trajan","D.) Marcus Aurelius"},
                              {"A.) The Council of Trent", "B.) The Council of Nicaea", "C.) The Council of Chalcedon","D.) The Council of Ephesus"}};
        // DECLARE VARIABLE
        char[] answers = {'A', 'B', 'A', 'B', 'B', 'A', 'B', 'B'};
        int score = 0;
        char userAnswer;
        Scanner scanner = new Scanner(System.in);
        // WELCOME MESSAGE
        System.out.println("========================================");
        System.out.println("Topic: HISTORY OF JESUS AND HIS DISCIPLE");
        System.out.println("========================================");
        // QUESTION (loop)
        for(int i = 0; i < question.length; i++) {
            System.out.println(question[i]);
            //    OPTION
            for(int col = 0; col < options[i].length; col++){
                System.out.println(options[i][col]);
            }
            //    GET GUESS FROM USER
            System.out.print("Enter your answer: ");
            userAnswer = Character.toUpperCase(scanner.next().charAt(0));
            //    CHECK OUR GUESS
            if(userAnswer == answers[i]){
                System.out.println("=======");
                System.out.println("CORRECT");
                System.out.println("=======");
                score++;
            }else{
                System.out.println("WRONG");
            }

        }

        System.out.println("Your final  score: " + score + " "+ "out of" + " " + question.length);



        //    DISPLAY FINAL SCORE
        scanner.close();

    }
}

