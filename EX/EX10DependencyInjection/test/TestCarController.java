import ee.taltech.iti0202.di.controller.CarController;
import ee.taltech.iti0202.di.repository.Car;
import ee.taltech.iti0202.di.repository.CarRepository;
import ee.taltech.iti0202.di.service.CarService;
import org.junit.jupiter.api.Nested;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class TestCarController {
    @Test
    void testCarControllerCorrectlyReturnsGetCarByMakeAndModel() {
        CarRepository repository =
                mock(CarRepository.class);  // CarRepository implementatsiooni ei ole, seega tekitame testis "mock"
        // implementatsiooni
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        // Mock päringud, millele meie "andmebaas" siin testis peab oskama vastata:
        Car expectedCar = new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN);   // mingisugune sobiv auto
        when(repository.existsByMakeAndModel("Ford",
                "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
                .thenReturn(true);                                                  // siis tagasta selline asi
        when(repository.getCarByMakeAndModel("Ford",
                "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
                .thenReturn(expectedCar);                                           // siis tagasta selline asi

        assertEquals(expectedCar.toString(), controller.handleRequest(
                "/get_car?make=Ford&model=Focus"));  // meetod, mille toimimist me reaalselt tahtsime testida

        verify(repository, atLeastOnce()).existsByMakeAndModel("Ford",
                "Focus");  // kontrollime, et repository meetodit existsByMakeAndModel() kutsuti nende parameetritega
        // välja vähemalt 1 korra
        verify(repository, times(1)).getCarByMakeAndModel("Ford",
                "Focus");       // kontrollime, et repository meetodit getCarByMakeAndModel() kutsuti nende
        // parameetritega välja täpselt 1 kord
    }

    @Nested
    class TestGetAllCars {
        @Test
        void testCarControllerCorrectlyReturnsGetAllCars() {
            CarRepository repository = mock(CarRepository.class);
            CarService service = new CarService(repository);
            CarController controller = new CarController(service);

            List<Car> expectedCarList = new ArrayList<Car>(
                    List.of(new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN),
                            new Car("Toyota", "Corolla", "red", 2019, BigDecimal.TWO),
                            new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

            when(repository.getAllCars()).thenReturn(expectedCarList);

            assertEquals(expectedCarList.toString(), controller.handleRequest("/get_cars"));

            verify(repository, atLeastOnce()).getAllCars();

            verify(repository, times(1)).getAllCars();
        }

        @Test
        void testCarControllerGetAllCarsReturnsEmptyList() {
            CarRepository repository = mock(CarRepository.class);
            CarService service = new CarService(repository);
            CarController controller = new CarController(service);

            List<Car> expectedCarList = new ArrayList<>();

            when(repository.getAllCars()).thenReturn(expectedCarList);

            assertEquals(expectedCarList.toString(), controller.handleRequest("/get_cars"));

            verify(repository, atLeastOnce()).getAllCars();

            verify(repository, times(1)).getAllCars();
        }

    }

    @Test
    void testCarControllerCorrectlyReturnsGetCarByColor() {
        CarRepository repository =
                mock(CarRepository.class);  // CarRepository implementatsiooni ei ole, seega tekitame testis "mock"
        // implementatsiooni
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        // Mock päringud, millele meie "andmebaas" siin testis peab oskama vastata:
        List<Car> expectedCar = new ArrayList<>(
                List.of(new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN)));   // mingisugune sobiv auto

        when(repository.findCarsByColor("blue"))                      // juhul kui mockitud klassi tuleb selline päring,
                .thenReturn(expectedCar);                                           // siis tagasta selline asi

        assertEquals(expectedCar.toString(), controller.handleRequest(
                "/get_cars?color=blue"));  // meetod, mille toimimist me reaalselt tahtsime testida

        verify(repository, atLeastOnce()).findCarsByColor(
                "blue");  // kontrollime, et repository meetodit existsByMakeAndModel() kutsuti nende parameetritega
        // välja vähemalt 1 korra
        verify(repository, times(1)).findCarsByColor(
                "blue");       // kontrollime, et repository meetodit getCarByMakeAndModel() kutsuti nende
        // parameetritega välja täpselt 1 kord
    }

    @Test
    void testCarControllerCorrectlyReturnsNewerThan() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

        when(repository.findCarsNewerThan(2015)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), controller.handleRequest("/get_cars?newer_than=2015"));

        verify(repository, atLeastOnce()).findCarsNewerThan(2015);

        verify(repository, times(1)).findCarsNewerThan(2015);
    }

    @Test
    void testCarControllerCorrectlyReturnsOlderThan() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

        when(repository.findCarsOlderThan(2017)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), controller.handleRequest("/get_cars?older_than=2017"));

        verify(repository, atLeastOnce()).findCarsOlderThan(2017);

        verify(repository, times(1)).findCarsOlderThan(2017);
    }

    @Test
    void testCarControllerCorrectlyReturnsDeleteCar() {
        CarRepository repository =
                mock(CarRepository.class);  // CarRepository implementatsiooni ei ole, seega tekitame testis "mock"
        // implementatsiooni
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        // Mock päringud, millele meie "andmebaas" siin testis peab oskama vastata:
        Car expectedCar = new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN);   // mingisugune sobiv auto

        when(repository.existsByMakeAndModel("Ford",
                "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
                .thenReturn(true);                                                  // siis tagasta selline asi

        when(repository.deleteCarByMakeAndModel("Ford",
                "Focus"))                      // juhul kui mockitud klassi tuleb selline päring,
                .thenReturn(true);                                                  // siis tagasta selline asi

        assertEquals("Car was successfully deleted", controller.handleRequest(
                "/delete_car?make=Ford&model=Focus"));  // meetod, mille toimimist me reaalselt tahtsime testida

        verify(repository, atLeastOnce()).deleteCarByMakeAndModel("Ford",
                "Focus");  // kontrollime, et repository meetodit existsByMakeAndModel() kutsuti nende parameetritega
        // välja vähemalt 1 korra
        verify(repository, times(1)).deleteCarByMakeAndModel("Ford",
                "Focus");       // kontrollime, et repository meetodit getCarByMakeAndModel() kutsuti nende
        // parameetritega välja täpselt 1 kord
    }

    @Test
    void testCarControllerCorrectlyReturnsPriceRange() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);
        CarController controller = new CarController(service);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TWO)));

        when(repository.findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), controller.handleRequest("/get_cars?price_lower=1&price_upper=10"));
        assertEquals(expectedCar.toString(), controller.handleRequest("/get_cars?price_upper=10&price_lower=1"));

        verify(repository, atLeastOnce()).findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN);

        verify(repository, times(2)).findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN);
    }
}
