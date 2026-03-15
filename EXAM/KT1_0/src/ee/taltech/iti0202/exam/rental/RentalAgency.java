package ee.taltech.iti0202.exam.rental;

import ee.taltech.iti0202.exam.rental.property.Property;

import java.util.ArrayList;
import java.util.List;

/**
 * RentalAgency manages properties and handles bookings.
 */
public class RentalAgency {
    private final List<Property> allProperties = new ArrayList<>();

    /**
     * Returns all properties belonging to the agency.
     */
    public List<Property> getAllProperties() {
        return allProperties;
    }

    /**
     * Adds a property to the agency if not already added.
     */
    public void addProperty(Property property) {
        allProperties.add(property);
    }

    /**
     * Removes a property from the agency.
     */
    public boolean removeProperty(Property property) {
        return allProperties.remove(property);
    }

    /**
     * Returns a list of all available (not rented) properties.
     */
    public List<Property> showAvailableProperties() {
        var tempList = new ArrayList<Property>();
        for (Property property : this.getAllProperties()) {
            if (!property.isRented()) {
                tempList.add(property);
            }
        }
        return tempList;
    }

    /**
     * Rents out a property if it is available and not currently rented.
     */
    public boolean rentOutProperty(Property property, int nights, int clientID) {
        for (Property propertyAgency : this.getAllProperties()) {
            if (property.equals(propertyAgency) && !propertyAgency.isRented()) {
                propertyAgency.setRentedForDays(nights);
                propertyAgency.setClientID(clientID);

                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a rental and returns half the rental cost if valid.
     */
    public float returnProperty(Property property, int clientID) {
        if (!this.getAllProperties().contains(property) && !property.isRented() && property.getClientID() != clientID) {
            return 0;
        }

        float money = property.calculatePrice(property.getRentedForDays());

        property.changeAvailability();

        return money;
    }
}
