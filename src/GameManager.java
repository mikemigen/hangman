import java.util.*;

public class GameManager {
    int answer = 0;
    int liveScore = 0;
    String word;

    public GameManager() {
        word = Words.getRandomWordAsString();
        startGame(createWord(word), createAnswerList(word));
    }

    private List<Character> createWord(String word) {
    List<Character> words = new ArrayList<>();
        for (int i = 0; i < word.length(); i++) {
        words.add(word.charAt(i));
    }
        return words;
    }

    private List<Character> createAnswerList(String word){
        List<Character> whoWords = new ArrayList<>();
        for (int i = 0; i < word.length(); i++) {
            whoWords.add('_');
        }
        return whoWords;
    }

    public void startGame(List<Character> words, List<Character> whoWords){
        Set<Character> charSet = new HashSet<>();
        Scanner scr = new Scanner(System.in);
        boolean flag = true;

        while (flag){
        System.out.println("Введите букву: ");
        Character ch = scr.next().charAt(0);
        ch = Character.toUpperCase(ch);
        int count = 0;
        for (int i = 0; i < words.size(); i++) {
            if (ch.equals(words.get(i))) {
                count++;
                whoWords.set(i,words.get(i));
                answer++;
            }
        }

        for (Character c : whoWords) {
            System.out.print(c);
        }

        System.out.println();

        if (count == 0){
            if (charSet.contains(ch)){
                System.out.println("Вы уже вводили такую букву");
                continue;
            }
            HangmanDraw.drawHangman(liveScore);
            liveScore++;
            System.out.println("Такой буквы нет:(");
        }
            charSet.add(ch);

        flag = lose(liveScore, words);

    }
}

    private boolean lose(int liveScore, List<Character> words){
        if (liveScore == 7){
            System.out.println("Вы проиграли!");
            System.out.println("Итоговое слово было: " + word);
            return false;
        }
        if (answer == words.size()){
            System.out.println("Поздравляем с победой!");
            return false;
        }
        return true;
    }
}
