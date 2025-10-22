import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class GameStart {
    static boolean flag = true;

    public static void main(String[] args) {


        while(true) {
            System.out.println("Добро пожаловать в Виселицу!");
            System.out.println("Выберите действие:");
            System.out.println("1 - Начать новую игру");
            System.out.println("2 - Выйти из игры");
            Scanner scanner = new Scanner(System.in);
            int choice = scanner.nextInt();

            switch(choice) {
                case 1: GameManager gm = new GameManager(); break;
                case 2: flag = false; break;
            }

        }
    }
}




