import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private Set<Car> cars;
    public CarDealership() {
        this.cars = new HashSet<>();
    }
    public boolean addCar(Car car) {
        if (cars.contains(car)) {
            System.out.println("Машина с VIN '" + car.getVIN() + "' уже существует!");
            return false;
        }
        cars.add(car);
        return true;
    }
    public List<Car> findCarsByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(car -> car.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }
    public double getAveragePriceByType(CarType type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }
    public List<Car> getCarsSortedByYear() {
        return cars.stream()
                .sorted(Comparator.comparingInt(Car::getYear).reversed())
                .collect(Collectors.toList());
    }
    public Map<CarType, Long> getCarCountByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));
    }
    public Map<String, Car> getOldestAndNewestCars() {
        Map<String, Car> result = new HashMap<>();

        Optional<Car> oldest = cars.stream()
                .min(Comparator.comparingInt(Car::getYear));
        Optional<Car> newest = cars.stream()
                .max(Comparator.comparingInt(Car::getYear));

        oldest.ifPresent(car -> result.put("oldest", car));
        newest.ifPresent(car -> result.put("newest", car));

        return result;
    }
    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }
    public int getTotalCars() {
        return cars.size();
    }
}