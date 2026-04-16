import ee.taltech.iti0202.di.controller.CarController;
import ee.taltech.iti0202.di.repository.Car;
import ee.taltech.iti0202.di.repository.CarRepository;
import ee.taltech.iti0202.di.service.CarService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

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
}
