package ee.taltech.iti0202.exam.rental.client;

import ee.taltech.iti0202.exam.rental.RentalAgency;
import ee.taltech.iti0202.exam.rental.property.Property;

/**
 * Represents a person who can book or cancel rental properties.
 */
public class Client {
    private final int id;
    private float money;
    private static int lastId = 0;

    /**
     * Constructor for the Client.
     *
     * @param money initial amount of money the client has
     */
    public Client(float money) {
        this.money = money;
        this.id = lastId++;
    }

    /**
     * Returns the client ID.
     *
     * @return the id of the client
     */
    public int getId() {
        return this.id;
    }

    /**
     * Returns the amount of money the client has.
     *
     * @return the current amount of money the client has
     */
    public float getMoney() {
        return money;
    }

    /**
     * Adds money to the client's account.
     *
     * @param sum amount of money to add to the client's balance
     */
    public void addMoney(float sum) {
        money += sum;
    }

    /**
     * Attempts to book a property through the agency.
     *
     * @param agency   the rental agency to book through
     * @param property the property to book
     * @param nights   number of nights to book
     * @return true if booking succeeded, false otherwise
     */
    public boolean bookProperty(RentalAgency agency, Property property, int nights) {
        float thePrice = property.calculatePrice(nights);
        if (money <= thePrice) {
            return false;
        }
        if (!agency.rentOutProperty(property, nights, this.getId())) {
            return false;
        }
        money -= thePrice;
        return true;
    }

    /**
     * Cancels a previously booked property.
     *
     * @param agency   the rental agency where the booking was made
     * @param property the property to cancel
     * @return true if cancellation succeeded and a refund was issued, false otherwise
     */
    public boolean cancelBooking(RentalAgency agency, Property property) {
        float theMoney = agency.returnProperty(property, this.getId());

        money += theMoney;

        return theMoney != 0;
    }
}
