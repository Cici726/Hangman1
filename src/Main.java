import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filePath = "src/hangman.txt";
        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine()) != null){
                words.add(line.trim());
            }
        }

        catch (FileNotFoundException e){
            System.out.println("Couldn't not find file");
        }
        catch(IOException e){
            System.out.println("Something went wrong");
        }
        Random random = new Random();

        String word = words.get(random.nextInt(words.size()));
        //because arrayList use size while array use length

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for(int i = 0; i< word.length(); i++){
            //use String not array so it need parenthesis
            wordState.add('_');
            //current state, and not reveal pizza directly
        }
        System.out.println("-------------------------");
        System.out.println("Welcome to Java Hangman!");
        System.out.println("-------------------------");

        while(wrongGuesses < 6){
            System.out.println(getHangmanArt(wrongGuesses));

            System.out.print("Word : ");

            for(char character : wordState){
                System.out.print(character + " ");

            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if(word.indexOf(guess) >= 0){
                //mean the letter you guess actually exist
                System.out.println("Correct guess!\n");

                for(int i = 0; i < word.length(); i++){
                    if(word.charAt(i) == guess){
                        wordState.set(i,guess);
                    }
                }
                if(!wordState.contains('_')){
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("You win!");
                    System.out.println("The word was: " + word);
                    break;
                }
            }
            else{
                wrongGuesses++;
                System.out.println("Wrong guess\n");
            }
        }

        if(wrongGuesses>= 6){
            System.out.print(getHangmanArt(wrongGuesses));
            System.out.println("Game Over!");
            System.out.println("The word was: " + word);
        }
        scanner.close();
    }
    static String getHangmanArt(int wrongGuesses){
        return switch(wrongGuesses){
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                      0
                    
                    
                    """;
            case 2 -> """
                      0
                      |
                    
                    """;
            case 3 -> """
                      0
                     /|
                    
                    """;
            case 4 -> """
                      0
                     /|\\
                    
                    """;
            case 5 -> """
                      0
                     /|\\
                     /
                    """;
            case 6 -> """
                      0
                     /|\\
                     / \\
                    """;
            default -> "";

        };

    }

}