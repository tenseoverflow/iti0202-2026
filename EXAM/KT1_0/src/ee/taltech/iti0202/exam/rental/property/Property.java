package ee.taltech.iti0202.exam.rental.property;

/**
 * Represents a general rental unit.
 */
public class Property {
    private final int id;
    private boolean isRented = false;
    private Integer rentedForDays;
    private final String location;
    private final float pricePerNight;
    private Integer clientID;
    private static int lastId = 0;

    /**
     * Constructor for Property.
     *
     * @param location      the location of the property
     * @param pricePerNight the price charged per night
     */
    public Property(String location, float pricePerNight) {
        this.location = location;
        this.pricePerNight = pricePerNight;
        this.id = lastId++;
    }

    /**
     * Returns the property ID.
     *
     * @return the id of the property
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the price per night.
     *
     * @return the price charged per night for this property
     */
    public float getPricePerNight() {
        return pricePerNight;
    }

    /**
     * Returns the location of the property.
     *
     * @return the location of the property
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns the ID of the client renting the property.
     *
     * @return the id of the client renting this property, or null if not rented
     */
    public Integer getClientID() {
        return clientID;
    }

    /**
     * Returns the number of nights the property is rented for.
     *
     * @return number of nights this property is rented for, or null if not rented
     */
    public Integer getRentedForDays() {
        return rentedForDays;
    }

    /**
     * Returns whether the property is currently rented.
     *
     * @return true if the property is currently rented, false otherwise
     */
    public boolean isRented() {
        return isRented;
    }

    /**
     * Sets the ID of the client renting the property.
     *
     * @param clientID id of the client who is renting the property
     */
    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    /**
     * Sets how many nights the property is rented for.
     *
     * @param rentedForDays number of nights the property will be rented for
     */
    public void setRentedForDays(Integer rentedForDays) {
        this.rentedForDays = rentedForDays;
    }

    /**
     * Toggles the availability of the property.
     * If rented, resets clientID and rentedForDays.
     */
    public void changeAvailability() {
        if (isRented) {
            isRented = false;
            clientID = null;
            rentedForDays = null;
        } else {
            isRented = true;
        }
    }

    /**
     * Calculates the total price for a given number of nights.
     *
     * @param nights number of nights to calculate price for
     * @return total price for the given number of nights
     */
    public float calculatePrice(int nights) {
        return nights * this.pricePerNight;
    }

    /**
     * Returns a formatted string with property details.
     *
     * @return formatted details of the property
     */
    public String getPropertyDetails() {
        return "Property " + id + " located in " + location + ",\nprice per night: " + pricePerNight + ",\navailable: "
                + !isRented;
    }
}
