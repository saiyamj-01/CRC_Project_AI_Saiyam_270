import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int plays = 0;
        int score = 0;
        while(true){
            System.out.print("Do you want to play the game(Y/N): ");
            char var = sc.next().charAt(0);
            if(var == 'N' || var == 'n'){
                System.out.println("Number Of Times Played:- " + plays);
                System.out.println("Your Total Score Is:- " + score);
                System.out.println("GoodByee!!");
                break;
            }
            plays++;
            System.out.println("For Easy (0 - 50) Press 1\nFor Medium (0 - 200) Press 2\nFor Hard (0 - 500) Press 3");
            System.out.print("Choose Your Difficulty Level: ");
            int level = sc.nextInt();
            int num = 0;
            int attempt = 0;  
            switch(level){
                case 1:
                    num = rand.nextInt(51);
                    attempt = 5;
                    break;
                case 2:
                    num = rand.nextInt(201);
                    attempt = 10;
                    break;
                case 3:
                    num = rand.nextInt(501);
                    attempt = 20;
                    break;
                default:
                    System.out.println("Error");
                    continue;
            }
            int guess;
            int flag = 0;
            int count = 0;
            while(count < attempt){
                System.out.print("Guess Your Number:- ");
                guess = sc.nextInt();
                count++;
                if(guess == num){
                    System.out.println("Correct!!");
                    System.out.println("Number of attempts taken: " + count);
                    if(level == 1){
                        if(count <= 2){
                            System.out.println("Your Score Is 100");
                            score += 100;
                        }
                        else if(count == 3){
                            System.out.println("Your Score Is 60");
                            score += 60;
                        }
                        else{
                            System.out.println("Your Score Is 30");        
                            score += 30;
                        }
                    }
                    else if(level == 2){
                        if(count <= 3){
                            System.out.println("Your Score Is 100");
                            score += 100;
                        }
                        else if(count > 3 && count <= 7){
                            System.out.println("Your Score Is 60");
                            score += 60;
                        }
                        else{
                            System.out.println("Your Score Is 30");        
                            score += 30;
                        }
                    }
                    else{
                        if(count <= 7){
                            System.out.println("Your Score Is 100");
                            score += 100;
                        }
                        else if(count > 7 && count <= 15){
                            System.out.println("Your Score Is 60");
                            score += 60;
                        }
                        else{
                            System.out.println("Your Score Is 30");        
                            score += 30;
                        }
                    }
                    flag = 1;
                    break;
                }
                else if(guess < num){
                    System.out.println("Number is greater than your guess");
                }
                else{
                    System.out.println("Number is smaller than your guess");
                }
            }
            if(flag == 0){
                System.out.println("Answer Is:- " + num);
                System.out.println("No Attempts Left!!");
                System.out.println("You Lost!");
                System.out.println("Your Score Is 0");
            }
            // System.out.print("Do you want to play again(Y/N): ");
            // var = sc.next().charAt(0);
        }
        sc.close();
    }
}
