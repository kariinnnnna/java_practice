import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1. Работа с лямбда-выражениями");

        System.out.println("1.1. Лямбда выражение для интерфейса Printable");
        Printable printable = () -> System.out.println("Тест");
        printable.print();

        System.out.println("\n1.2. Проверка пустой строки");
        Predicate<String> notNull = s -> s != null;
        Predicate<String> notEmpty = s -> s != null && !s.isEmpty();
        Predicate<String> notNullAndNotEmpty = notNull.and(notEmpty);

        String test1 = null;
        String test2 = "";
        String test3 = "test";

        System.out.println("test1 (null): " + notNullAndNotEmpty.test(test1));
        System.out.println("test2 (\"\"): " + notNullAndNotEmpty.test(test2));
        System.out.println("test3 (\"test\"): " + notNullAndNotEmpty.test(test3));

        System.out.println("\n1.3. Проверка строки");
        Predicate<String> startsJorNEndsA =
                s -> s != null && !s.isEmpty() &&
                        (s.toUpperCase().startsWith("J") || s.toUpperCase().startsWith("N")) &&
                        s.toUpperCase().endsWith("A");

        System.out.println("Java -> " + startsJorNEndsA.test("Java"));
        System.out.println("Nanana -> " + startsJorNEndsA.test("Nanana"));
        System.out.println("Sigma -> " + startsJorNEndsA.test("Sigma"));
        System.out.println("Joke -> " + startsJorNEndsA.test("Joke"));
        System.out.println("Norilsk -> " + startsJorNEndsA.test("Norilsk"));
        System.out.println("Norilska -> " + startsJorNEndsA.test("Norilska"));

        System.out.println("\n1.4. Лямбда выражение для HeavyBox");
        HeavyBox box = new HeavyBox(52);
        Consumer<HeavyBox> ship = hb -> System.out.println("Отгрузили ящик с весом " + hb.getWeight());
        Consumer<HeavyBox> send = hb -> System.out.println("Отправляем ящик с весом " + hb.getWeight());
        ship.andThen(send).accept(box);

        System.out.println("\n1.5. Лямбда для Function");
        Function<Integer, String> signText = n ->
                n == 0 ? "Ноль" : (n > 0 ? "Положительное число" : "Отрицательное число");
        System.out.println("-7 -> " + signText.apply(-7));
        System.out.println("0  -> " + signText.apply(0));
        System.out.println("15 -> " + signText.apply(15));

        System.out.println("\n1.6. Лямбда для Supplier");
        Random rnd = new Random();
        Supplier<Integer> random0to10 = () -> rnd.nextInt(11);
        System.out.println("rand -> " + random0to10.get());

        System.out.println("\nЗадание 2. Работа с аннотациями и рефлексией");

        System.out.println("2.1. Кастомная аннотация @DeprecatedEx");
        DeprecatedExScanner.scan(OldService.class);

        System.out.println("\n2.2. Кастомная сериализация в JSON с аннотацией @JsonField");
        UserProfile u = new UserProfile(2, "Karina", 21, true, UserProfile.Role.ADMIN);
        UserProfile u1 = new UserProfile(2, null, 1, false, UserProfile.Role.USER);
        System.out.println("u to json: " + JsonSerializer.toJson(u));
        System.out.println("u1 to json: " + JsonSerializer.toJson(u1));
    }
}
