package ee.taltech.iti0202.di.controller;

import ee.taltech.iti0202.di.service.CarService;

/**
 * The Car controller.
 */
public class CarController {
    CarService service;

    /**
     * Instantiates a new Car controller.
     *
     * @param service the car service
     */
    public CarController(CarService service) {
        this.service = service;
    }

    /**
     * Handle request.
     *
     * @param request the request
     * @return the response
     */
    public String handleRequest(String request) {
        if (request.equals("/get_cars")) {
            return service.getAllCars();
        } else if (request.startsWith("/get_cars?price_lower=") || request.startsWith("/get_cars?price_upper=")) {
            Integer lower = Integer.valueOf();
        } else if (request.startsWith("/get_cars?color=")) {

        } else if (request.startsWith("/get_cars?newer_than=")) {

        } else if (request.startsWith("/get_cars?older_than=")) {

        } else if (request.startsWith("/get_car?make=") || request.startsWith("/get_car?model=")) {

        } else if (request.startsWith("/delete_car?make=") || request.startsWith("/delete_car?model=")) {

        }
        return "Not found";
    }
}
