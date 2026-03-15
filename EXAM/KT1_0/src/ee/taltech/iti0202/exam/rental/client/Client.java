package ee.taltech.iti0202.exam.rental.client;

import ee.taltech.iti0202.exam.rental.RentalAgency;
import ee.taltech.iti0202.exam.rental.property.Property;

/**
 * Represents a person who can book or cancel rental properties.
 */
public class Client {
    private int id;
    private float money;

    /**
     * Constructor for the Client.
     */
    public Client(float money) {
        this.money = money;
    }

    /**
     * Returns the client ID.
     */
    public int getId() {
        return this.id;
    }

    /**
     * Returns the amount of money the client has.
     */
    public float getMoney() {
        return money;
    }

    /**
     * Adds money to the client's account.
     */
    public void addMoney(float sum) {
        money += sum;
    }

    /**
     * Attempts to book a property through the agency.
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
     */
    public boolean cancelBooking(RentalAgency agency, Property property) {
        float theMoney = agency.returnProperty(property, this.getId());

        return theMoney != 0;
    }
}
