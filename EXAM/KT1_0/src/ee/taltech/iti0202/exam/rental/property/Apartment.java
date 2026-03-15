package ee.taltech.iti0202.exam.rental.property;

/**
 * Represents a rental apartment located on a certain floor.
 */
public class Apartment extends Property {
    private final int floorNr;

    /**
     * Constructor for the Apartment.
     *
     * @param location      the location of the apartment
     * @param pricePerNight the price per night for the apartment
     * @param floorNr       the floor number the apartment is located on
     */
    public Apartment(String location, float pricePerNight, int floorNr) {
        super(location, pricePerNight);
        this.floorNr = floorNr;
    }

    /**
     * Calculates the total price including a floor-based percentage increase.
     */
    @Override
    public float calculatePrice(int nights) {
        float price = super.calculatePrice(nights);

        return price * (1 + ((float) floorNr / 100));
    }

    /**
     * Returns a formatted string with apartment details.
     */
    @Override
    public String getPropertyDetails() {
        return "Apartment " + this.getId() + " located on floor " + floorNr + " in " + this.getLocation()
                + ",\nprice per night: " + this.getPricePerNight() + ",\navailable: " + !this.isRented();
    }
}
