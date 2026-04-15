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
            String lower = getQueryValue(request, "price_lower");
            String upper = getQueryValue(request, "price_upper");
            if (lower != null && upper != null) {
                return service.findCarsInPriceRange(lower, upper);
            }
        } else if (request.startsWith("/get_cars?color=")) {
            String color = getQueryValue(request, "color");
            if (color != null) {
                return service.findCarsByColor(color);
            }
        } else if (request.startsWith("/get_cars?newer_than=")) {
            String year = getQueryValue(request, "newer_than");
            if (year != null) {
                return service.findCarsNewerThan(year);
            }
        } else if (request.startsWith("/get_cars?older_than=")) {
            String year = getQueryValue(request, "older_than");
            if (year != null) {
                return service.findCarsOlderThan(year);
            }
        } else if (request.startsWith("/get_car?make=") || request.startsWith("/get_car?model=")) {
            String make = getQueryValue(request, "make");
            String model = getQueryValue(request, "model");
            if (make != null && model != null) {
                return service.getCarByMakeAndModel(make, model);
            }
        } else if (request.startsWith("/delete_car?make=") || request.startsWith("/delete_car?model=")) {
            String make = getQueryValue(request, "make");
            String model = getQueryValue(request, "model");
            if (make != null && model != null) {
                return service.deleteCarByMakeAndModel(make, model);
            }
        }
        return "Not found";
    }

    private String getQueryValue(String request, String key) {
        String query = getQueryPart(request);
        if (query == null || query.isEmpty()) {
            return null;
        }

        String[] params = query.split("&");
        for (String param : params) {
            String[] keyValue = param.split("=", 2);
            if (keyValue.length == 2 && keyValue[0].equals(key)) {
                return keyValue[1];
            }
        }

        return null;
    }

    private String getQueryPart(String request) {
        int queryStart = request.indexOf('?');
        if (queryStart == -1 || queryStart == request.length() - 1) {
            return null;
        }
        return request.substring(queryStart + 1);
    }
}
