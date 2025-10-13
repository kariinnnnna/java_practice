import java.util.*;
import java.util.stream.Collectors;
public class Main {
    private static CarDealership dealership = new CarDealership();
    private static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Основные задания:\n");
        task2_1();
        task2_2();
        task2_3();
        task2_4();
        System.out.println("\nДополнительное задание:");
        carDealershipSystem();
        scanner.close();
    }
    private static void task2_1() {
        System.out.println("\n2.1");
        int[] carYears = new int[50];
        Random random = new Random();
        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = random.nextInt(26) + 2000;
        }
        System.out.println("Все года выпуска машин:");
        for (int i = 0; i < carYears.length; i++) {
            System.out.print(carYears[i] + " ");
            if ((i + 1) % 10 == 0) System.out.println();
        }
        System.out.println("\nМашины после 2015 года:");
        int countAfter2015 = 0;
        for (int i = 0; i < carYears.length; i++) {
            if (carYears[i] > 2015) {
                System.out.print(carYears[i] + " ");
                countAfter2015++;
                if (countAfter2015 % 10 == 0) System.out.println();
            }
        }
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        double totalAge = 0;
        for (int i = 0; i < carYears.length; i++) {
            totalAge += (currentYear - carYears[i]);
        }
        double averageAge = totalAge / carYears.length;
        System.out.printf("\n\nСредний возраст авто: %.2f лет\n", averageAge);
    }
    private static void task2_2() {
        System.out.println("\n2.2");
        List<String> carModels = new ArrayList<>();
        carModels.add("Volkswagen Polo");
        carModels.add("BMW X5");
        carModels.add("Volkswagen Polo");
        carModels.add("Tesla Model 3");
        carModels.add("Honda Accord");
        carModels.add("BMW X5");
        carModels.add("Tesla Model 2");
        carModels.add("Huindai Accept");
        carModels.add("Honda Accord");
        carModels.add("Tesla Model Y");

        System.out.println("Исходный список с дубликатами:");
        System.out.println(carModels);

        Set<String> uniqueModels = new LinkedHashSet<>(carModels);
        List<String> noDuplicates = new ArrayList<>(uniqueModels);

        System.out.println("\nСписок без дубликатов:");
        System.out.println(noDuplicates);

        noDuplicates.sort(Collections.reverseOrder());
        System.out.println("\nОтсортировано в обратном алфавитном порядке:");
        System.out.println(noDuplicates);

        for (int i = 0; i < noDuplicates.size(); i++) {
            if (noDuplicates.get(i).contains("Tesla")) {
                noDuplicates.set(i, "ELECTRO_CAR");
            }
        }

        System.out.println("\nПосле замены Tesla на ELECTRO_CAR:");
        System.out.println(noDuplicates);

        Set<String> finalSet = new TreeSet<>(noDuplicates);
        System.out.println("\nРезультат сохранен в Set:");
        System.out.println(finalSet);
    }
    private static void task2_3() {
        System.out.println("\n2.3");
        Car car1 = new Car("VIN001", "Polo", "Volkswagen", 2020, 150000, 23000.0, CarType.SEDAN);
        Car car2 = new Car("VIN002", "X5", "BMW", 2022, 30000, 6000.0, CarType.SUV);
        Car car3 = new Car("VIN003", "Accord", "Honda", 2019, 71000, 29000.0, CarType.SEDAN);
        Car car4 = new Car("VIN001", "Juke", "Volkswagen", 2021, 40000, 22000.0, CarType.SEDAN);
        Car car5 = new Car("VIN004", "Model 3", "Tesla", 2023, 15000, 80000.0, CarType.ELECTRIC);
        Car car6 = new Car("VIN002", "X3", "BMW", 2020, 45000, 45000.0, CarType.SUV);
        Set<Car> carSet = new HashSet<>();
        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4);
        carSet.add(car5);
        carSet.add(car6);
        System.out.println("Машины в HashSet (дубликаты по VIN не добавляются):");
        for (Car car : carSet) {
            System.out.println(car);
        }
        System.out.println("Размер HashSet: " + carSet.size());
        System.out.println("\nПроверка equals:");
        System.out.println("car1.equals(car4): " + car1.equals(car4) + " (одинаковые VIN)");
        System.out.println("car2.equals(car6): " + car2.equals(car6) + " (одинаковые VIN)");
        System.out.println("car1.equals(car2): " + car1.equals(car2) + " (разные VIN)");
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);
        System.out.println("\nСортировка по году выпуска (от новых к старым):");
        for (Car car : carList) {
            System.out.println(car);
        }
    }
    private static void task2_4() {
        System.out.println("\n2.4");
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Polo", "Volkswagen", 2020, 450000, 28000.0, CarType.SEDAN),
                new Car("VIN002", "X5", "BMW", 2022, 35000, 60000.0, CarType.SUV),
                new Car("VIN003", "Accord", "Honda", 2019, 55000, 20000.0, CarType.SEDAN),
                new Car("VIN004", "Model 3", "Tesla", 2023, 1500, 80000.0, CarType.ELECTRIC),
                new Car("VIN005", "Juke", "Volkswagen", 2021, 35000, 22000.0, CarType.SEDAN),
                new Car("VIN006", "X3", "BMW", 2020, 60000, 45000.0, CarType.SUV),
                new Car("VIN007", "Accord", "Honda", 2022, 78000, 280000.0, CarType.SEDAN),
                new Car("VIN008", "Model 2", "Tesla", 2023, 12000, 52000.0, CarType.ELECTRIC),
                new Car("VIN009", "Golf", "Volkswagen", 2021, 30000, 32000.0, CarType.SUV),
                new Car("VIN010", "iX", "BMW", 2024, 50000, 98000.0, CarType.ELECTRIC)
        );
        System.out.println("1. Машины с пробегом < 50.000 км:");
        List<Car> lowMileageCars = cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .collect(Collectors.toList());
        lowMileageCars.forEach(System.out::println);
        System.out.println("\n2. Все машины отсортированные по цене (по убыванию):");
        List<Car> sortedByPriceDesc = cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .collect(Collectors.toList());
        sortedByPriceDesc.forEach(car ->
                System.out.printf("%s - $%.2f%n", car.getModel(), car.getPrice()));
        System.out.println("\n3. Топ-3 самые дорогие машины:");
        List<Car> top3Expensive = cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .collect(Collectors.toList());
        top3Expensive.forEach(car ->
                System.out.printf("%s %s - $%.2f%n",
                        car.getManufacturer(), car.getModel(), car.getPrice()));
        System.out.println("\n4. Статистика пробега:");
        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
        System.out.printf("Средний пробег: %.2f км%n", averageMileage);
        System.out.println("\n5. Машины сгруппированные по производителю:");
        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        carsByManufacturer.forEach((manufacturer, carList) -> {
            System.out.println("\n" + manufacturer + ":");
            carList.forEach(car -> System.out.println("  - " + car.getModel() +
                    " (" + car.getYear() + "), пробег: " + car.getMileage() + " км"));
        });
    }
    private static void carDealershipSystem() {
        addSampleData();
        boolean running = true;
        while (running) {
            printDealershipMenu();
            int choice = getIntInput("Выберите опцию: ");
            switch (choice) {
                case 1:
                    addCarMenu();
                    break;
                case 2:
                    findCarsByManufacturerMenu();
                    break;
                case 3:
                    getAveragePriceByTypeMenu();
                    break;
                case 4:
                    showCarsSortedByYear();
                    break;
                case 5:
                    showStatistics();
                    break;
                case 6:
                    showAllCars();
                    break;
                case 0:
                    running = false;
                    System.out.println("Все!");
                    break;
                default:
                    System.out.println("Неверный выбор!");
            }
            System.out.println();
        }
    }
    private static void printDealershipMenu() {
        System.out.println("\nМеню автоцентра:");
        System.out.println("1. Добавить машину");
        System.out.println("2. Найти машины по производителю");
        System.out.println("3. Средняя цена по типу машины");
        System.out.println("4. Список машин (от новых к старым)");
        System.out.println("5. Статистика");
        System.out.println("6. Показать все машины");
        System.out.println("0. Выход");
    }
    private static void addSampleData() {
        dealership.addCar(new Car("VIN001", "Polo", "Volkswagen", 2020, 45000, 25000.0, CarType.SEDAN));
        dealership.addCar(new Car("VIN002", "Golf", "Volkswagen", 2022, 30000, 35000.0, CarType.SUV));
        dealership.addCar(new Car("VIN003", "Model 3", "Tesla", 2023, 15000, 80000.0, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN004", "X5", "BMW", 2021, 35000, 60000.0, CarType.SUV));
        dealership.addCar(new Car("VIN005", "Accord", "Honda", 2019, 55000, 20000.0, CarType.SEDAN));
        dealership.addCar(new Car("VIN006", "Model 2", "Tesla", 2023, 12000, 50000.0, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN007", "Accord", "Honda", 2022, 18000, 28000.0, CarType.SEDAN));
    }
    private static void addCarMenu() {
        System.out.println("\nДобавление новой машины");
        String vin = getStringInput("VIN: ");
        String model = getStringInput("Модель: ");
        String manufacturer = getStringInput("Производитель: ");
        int year = getIntInput("Год выпуска: ");
        int mileage = getIntInput("Пробег: ");
        double price = getDoubleInput("Цена: ");
        System.out.println("Выберите тип машины:");
        CarType[] types = CarType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int typeChoice = getIntInput("Тип: ") - 1;
        if (typeChoice >= 0 && typeChoice < types.length) {
            Car car = new Car(vin, model, manufacturer, year, mileage, price, types[typeChoice]);
            dealership.addCar(car);
        } else {
            System.out.println("Неверный выбор типа!");
        }
    }
    private static void findCarsByManufacturerMenu() {
        System.out.println("\nПоиск машин по производителю");
        String manufacturer = getStringInput("Введите производителя: ");
        List<Car> foundCars = dealership.findCarsByManufacturer(manufacturer);
        if (foundCars.isEmpty()) {
            System.out.println("Машин производителя '" + manufacturer + "' не найдено!");
        } else {
            System.out.println("Найдено " + foundCars.size() + " машин:");
            foundCars.forEach(System.out::println);
        }
    }
    private static void getAveragePriceByTypeMenu() {
        System.out.println("\nСредняя цена по типу машины");
        CarType[] types = CarType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int choice = getIntInput("Выберите тип: ") - 1;
        if (choice >= 0 && choice < types.length) {
            double avgPrice = dealership.getAveragePriceByType(types[choice]);
            System.out.printf("Средняя цена машин типа %s: $%.2f%n", types[choice], avgPrice);
        } else {
            System.out.println("Неверный выбор типа!");
        }
    }
    private static void showCarsSortedByYear() {
        System.out.println("\nСортировка машин по году");
        List<Car> sortedCars = dealership.getCarsSortedByYear();
        if (sortedCars.isEmpty()) {
            System.out.println("В автоцентре нет машин!");
        } else {
            sortedCars.forEach(car ->
                    System.out.printf("%s %s (%d) - $%.2f%n",
                            car.getManufacturer(), car.getModel(), car.getYear(), car.getPrice()));
        }
    }
    private static void showStatistics() {
        System.out.println("\nСтатистика автоцентра");
        System.out.println("Общее количество машин: " + dealership.getTotalCars());
        Map<CarType, Long> countByType = dealership.getCarCountByType();
        System.out.println("\nКоличество машин по типам:");
        countByType.forEach((type, count) ->
                System.out.printf("  %s: %d машин%n", type, count));
        Map<String, Car> oldestNewest = dealership.getOldestAndNewestCars();
        System.out.println("\nСамая старая машина:");
        if (oldestNewest.containsKey("oldest")) {
            Car oldest = oldestNewest.get("oldest");
            System.out.printf("  %s %s (%d)%n", oldest.getManufacturer(), oldest.getModel(), oldest.getYear());
        }
        System.out.println("Самая новая машина:");
        if (oldestNewest.containsKey("newest")) {
            Car newest = oldestNewest.get("newest");
            System.out.printf("  %s %s (%d)%n", newest.getManufacturer(), newest.getModel(), newest.getYear());
        }
    }
    private static void showAllCars() {
        System.out.println("\nВсе машины в автоцентре");
        List<Car> allCars = dealership.getAllCars();
        if (allCars.isEmpty()) {
            System.out.println("В автоцентре нет машин :(");
        } else {
            allCars.forEach(System.out::println);
        }
    }
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите число.");
            }
        }
    }
    private static void waitForEnter() {
        System.out.print("\nНажмите Enter для продолжения");
        scanner.nextLine();
    }
}
