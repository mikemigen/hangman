import java.util.Random;

public enum Words {
    КНИГА,
    СОЛНЦЕ,
    АПЕЛЬСИН,
    ТЕЛЕФОН,
    ОКНО,
    КОШКА,
    САМОЛЕТ,
    МОЛОКО,
    ДЕРЕВО,
    ФУТБОЛ,
    ГИТАРА,
    ХОЛОДИЛЬНИК,
    ВОКЗАЛ,
    ЯБЛОКО,
    КЛЮЧ,
    ЗВЕЗДА,
    УЛИЦА,
    РУЧКА,
    ОБЛАКО,
    ЛЯГУШКА,
    МОРКОВЬ,
    ПОДУШКА,
    КОРАБЛЬ,
    СНЕГ,
    ДИРИЖАБЛЬ,
    ВЕРТОЛЕТ,
    ЭКСКАВАТОР,
    ЙОГУРТ,
    ЦВЕТОК,
    ЖУРНАЛ,
    БИБЛИОТЕКА,
    КЕНГУРУ,
    ВЕЛОСИПЕД,
    ОДЕЯЛО,
    ПИРАМИДА,
    ВИНОГРАД,
    ЛАМПОЧКА,
    ПАРАШЮТ,
    СКРИПКА,
    АКВАРИУМ,
    КОЛОДЕЦ,
    ШОКОЛАД,
    ТРАМВАЙ,
    КАРАНДАШ,
    ЖИРАФ,
    ОГУРЧИК,
    МИКРОФОН,
    ЧЕМОДАН,
    ЕЖЕВИКА,
    ЩИПЦЫ;

    private static final Words[] WORDS = values();
    private static final Random RANDOM = new Random();

    public static Words getRandomWord() {
        return WORDS[RANDOM.nextInt(WORDS.length)];
    }

    public static String getRandomWordAsString() {
        return getRandomWord().name();
    }
}
