package ee.taltech.iti0202.exam.rental.property;

/**
 * Represents a rental cabin which may have a fireplace.
 */
public class Cabin extends Property {
    private final boolean hasFirePlace;

    /**
     * Constructor for the Cabin
     *
     * @param location     the location of the cabin
     * @param pricePerNight the price per night for the cabin
     * @param hasFirePlace whether the cabin has a fireplace
     */
    public Cabin(String location, float pricePerNight, boolean hasFirePlace) {
        super(location, pricePerNight);
        this.hasFirePlace = hasFirePlace;
    }

    /**
     * Calculates the total price for the given number of nights.
     * Adds 10 if the cabin has a fireplace.
     */
    @Override
    public float calculatePrice(int nights) {
        float price = super.calculatePrice(nights);

        return hasFirePlace ? price + 10 : price;
    }

    /**
     * Returns a formatted string with cabin details.
     */
    @Override
    public String getPropertyDetails() {
        return "Cabin " + this.getId() + " located in " + this.getLocation() + ",\nhas fire place: " + hasFirePlace
                + ",\nprice per night: " + this.getPricePerNight() + ",\navailable: " + !this.isRented();
    }
}
