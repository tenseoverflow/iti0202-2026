package ee.taltech.iti0202.di.service;

import ee.taltech.iti0202.di.repository.CarRepository;

/**
 * The Car service.
 */
public class CarService {

    /**
     * Instantiates a new Car service.
     *
     * @param carRepository the car repository
     */
    public CarService(CarRepository carRepository) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Get all cars.
     *
     * @return all cars as a string
     */
    public String getAllCars() {
        throw new UnsupportedOperationException("Not implemented yet");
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
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Find cars by color.
     *
     * @param color the color
     * @return suitable cars as a string
     */
    public String findCarsByColor(String color) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Find cars newer than given value.
     *
     * @param year the year
     * @return suitable cars as a string, or "Invalid argument" if given argument is not an integer
     */
    public String findCarsNewerThan(String year) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Find cars older than given value.
     *
     * @param year the year
     * @return suitable cars as a string, or "Invalid argument" if given argument is not an integer
     */
    public String findCarsOlderThan(String year) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Get car by make and model.
     *
     * @param make  the make
     * @param model the model
     * @return the car as a string, or "Car not found" if the car doesn't exist
     */
    public String getCarByMakeAndModel(String make, String model) {
        throw new UnsupportedOperationException("Not implemented yet");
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
        throw new UnsupportedOperationException("Not implemented yet");
    }

}
