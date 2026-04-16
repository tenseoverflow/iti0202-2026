package ee.taltech.iti0202.di.service;

import ee.taltech.iti0202.di.repository.Car;
import ee.taltech.iti0202.di.repository.CarRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.regex.Pattern;

/**
 * The Car service.
 */
public class CarService {
    CarRepository carRepository;

    /**
     * Instantiates a new Car service.
     *
     * @param carRepository the car repository
     */
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    /**
     * Get all cars.
     *
     * @return all cars as a string
     */
    public String getAllCars() {
        List<Car> allCars = carRepository.getAllCars();

        return allCars.toString();
    }

    /**
     * Find cars in price range.
     *
     * @param start the start
     * @param end   the end
     * @return suitable cars as a string, "Lower price must be less than upper price" if end is lesser than start,
     * or "Invalid arguments" if any of the given arguments cannot be parsed as BigDecimal.
     */
    public String findCarsInPriceRange(String start, String end) {
        Pattern pattern = Pattern.compile("-?\\d+(\\.\\d+)?");
        if (pattern.matcher(start).matches() || pattern.matcher(end).matches()) {
            return "Invalid arguments";
        }

        BigDecimal startBigDecimal = BigDecimal.valueOf(Long.parseLong(start));
        BigDecimal endBigDecimal = BigDecimal.valueOf(Long.parseLong(end));

        if (endBigDecimal.compareTo(startBigDecimal) < 0) {
            return "Lower price must be less than upper price";
        }

        List<Car> carsBetween = carRepository.findCarsInPriceRange(startBigDecimal, endBigDecimal);

        return carsBetween.toString();
    }

    /**
     * Find cars by color.
     *
     * @param color the color
     * @return suitable cars as a string
     */
    public String findCarsByColor(String color) {
        return carRepository.findCarsByColor(color).toString();
    }

    /**
     * Find cars newer than given value.
     *
     * @param year the year
     * @return suitable cars as a string, or "Invalid argument" if given argument is not an integer
     */
    public String findCarsNewerThan(String year) {
        int yearInteger;

        try {
            yearInteger = Integer.parseInt(year);
        } catch (NumberFormatException e) {
            return "Invalid argument";
        }

        List<Car> newerCars = carRepository.findCarsNewerThan(yearInteger);

        return newerCars.toString();
    }

    /**
     * Find cars older than given value.
     *
     * @param year the year
     * @return suitable cars as a string, or "Invalid argument" if given argument is not an integer
     */
    public String findCarsOlderThan(String year) {
        int yearInteger;

        try {
            yearInteger = Integer.parseInt(year);
        } catch (NumberFormatException e) {
            return "Invalid argument";
        }

        List<Car> olderCars = carRepository.findCarsOlderThan(yearInteger);

        return olderCars.toString();
    }

    /**
     * Get car by make and model.
     *
     * @param make  the make
     * @param model the model
     * @return the car as a string, or "Car not found" if the car doesn't exist
     */
    public String getCarByMakeAndModel(String make, String model) {
        if (!carRepository.existsByMakeAndModel(make, model)) {
            return "Car not found";
        }

        return carRepository.getCarByMakeAndModel(make, model).toString();
    }

    /**
     * Delete car by make and model.
     *
     * @param make  the make
     * @param model the model
     * @return "Car was successfully deleted" if successful, "Error while deleting car" if deletion fails, or
     * "Car not found" if car doesn't exist
     */
    public String deleteCarByMakeAndModel(String make, String model) {
        if (!carRepository.existsByMakeAndModel(make, model)) {
            return "Car not found";
        }

        boolean isCarDeleted = carRepository.deleteCarByMakeAndModel(make, model);

        if (isCarDeleted) {
            return "Car was successfully deleted";
        } else {
            return "Error while deleting car";
        }
    }

}
