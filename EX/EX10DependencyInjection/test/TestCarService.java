import ee.taltech.iti0202.di.repository.Car;
import ee.taltech.iti0202.di.repository.CarRepository;
import ee.taltech.iti0202.di.service.CarService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class TestCarService {
    @Test
    void testCarServiceCorrectlyReturnsGetCarByMakeAndModel() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        Car expectedCar = new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN);
        when(repository.existsByMakeAndModel("Ford", "Focus")).thenReturn(true);
        when(repository.getCarByMakeAndModel("Ford", "Focus")).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), service.getCarByMakeAndModel("Ford", "Focus"));

        verify(repository, atLeastOnce()).existsByMakeAndModel("Ford", "Focus");
        verify(repository, times(1)).getCarByMakeAndModel("Ford", "Focus");
    }

    @Test
    void testCarServiceCorrectlyReturnsGetAllCars() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCarList = new ArrayList<>(List.of(new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN),
                new Car("Toyota", "Corolla", "red", 2019, BigDecimal.TWO),
                new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

        when(repository.getAllCars()).thenReturn(expectedCarList);

        assertEquals(expectedCarList.toString(), service.getAllCars());

        verify(repository, atLeastOnce()).getAllCars();
        verify(repository, times(1)).getAllCars();
    }

    @Test
    void testCarServiceCorrectlyReturnsEmptyList() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCarList = new ArrayList<>();

        when(repository.getAllCars()).thenReturn(expectedCarList);

        assertEquals(expectedCarList.toString(), service.getAllCars());

        verify(repository, atLeastOnce()).getAllCars();
        verify(repository, times(1)).getAllCars();
    }

    @Test
    void testCarServiceCorrectlyReturnsGetCarByColor() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCar = new ArrayList<>(List.of(new Car("Ford", "Focus", "blue", 2007, BigDecimal.TEN)));

        when(repository.findCarsByColor("blue")).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), service.findCarsByColor("blue"));

        verify(repository, atLeastOnce()).findCarsByColor("blue");
        verify(repository, times(1)).findCarsByColor("blue");
    }

    @Test
    void testCarServiceCorrectlyReturnsNewerThan() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

        when(repository.findCarsNewerThan(2015)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), service.findCarsNewerThan("2015"));

        verify(repository, atLeastOnce()).findCarsNewerThan(2015);
        verify(repository, times(1)).findCarsNewerThan(2015);
    }

    @Test
    void testCarServiceCorrectlyReturnsOlderThan() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TEN)));

        when(repository.findCarsOlderThan(2017)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), service.findCarsOlderThan("2017"));

        verify(repository, atLeastOnce()).findCarsOlderThan(2017);
        verify(repository, times(1)).findCarsOlderThan(2017);
    }

    @Test
    void testCarServiceCorrectlyReturnsDeleteCar() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        when(repository.existsByMakeAndModel("Ford", "Focus")).thenReturn(true);
        when(repository.deleteCarByMakeAndModel("Ford", "Focus")).thenReturn(true);

        assertEquals("Car was successfully deleted", service.deleteCarByMakeAndModel("Ford", "Focus"));

        verify(repository, atLeastOnce()).deleteCarByMakeAndModel("Ford", "Focus");
        verify(repository, times(1)).deleteCarByMakeAndModel("Ford", "Focus");
    }

    @Test
    void testCarServiceCorrectlyReturnsPriceRange() {
        CarRepository repository = mock(CarRepository.class);
        CarService service = new CarService(repository);

        List<Car> expectedCar =
                new ArrayList<>(List.of(new Car("Volkswagen", "Passat", "black", 2016, BigDecimal.TWO)));

        when(repository.findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN)).thenReturn(expectedCar);

        assertEquals(expectedCar.toString(), service.findCarsInPriceRange("1", "10"));
        assertEquals(expectedCar.toString(), service.findCarsInPriceRange("1", "10"));

        verify(repository, atLeastOnce()).findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN);
        verify(repository, times(2)).findCarsInPriceRange(BigDecimal.ONE, BigDecimal.TEN);
    }
}
