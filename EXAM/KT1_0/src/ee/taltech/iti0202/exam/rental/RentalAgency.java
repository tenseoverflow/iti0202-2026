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
     *
     * @return list of all properties managed by the agency
     */
    public List<Property> getAllProperties() {
        return allProperties;
    }

    /**
     * Adds a property to the agency if not already added.
     *
     * @param property the property to add to the agency
     */
    public void addProperty(Property property) {
        if (this.getAllProperties().contains(property)) {
            return;
        }

        allProperties.add(property);
    }

    /**
     * Removes a property from the agency.
     *
     * @param property the property to remove
     * @return true if the property was present and removed, false otherwise
     */
    public boolean removeProperty(Property property) {
        return allProperties.remove(property);
    }

    /**
     * Returns a list of all available (not rented) properties.
     *
     * @return list of properties that are currently available (not rented)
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
     *
     * @param property the property to rent
     * @param nights   number of nights to rent the property for
     * @param clientID id of the client renting the property
     * @return true if the property was successfully rented, false otherwise
     */
    public boolean rentOutProperty(Property property, int nights, int clientID) {
        for (Property propertyAgency : this.getAllProperties()) {
            if (property.equals(propertyAgency) && !propertyAgency.isRented()) {
                propertyAgency.setRentedForDays(nights);
                propertyAgency.setClientID(clientID);
                property.changeAvailability();

                return true;
            }
        }
        return false;
    }

    /**
     * Cancels a rental and returns the rental cost if valid.
     *
     * @param property the property to return
     * @param clientID the id of the client attempting the return
     * @return the amount refunded (0 if the return was invalid)
     */
    public float returnProperty(Property property, int clientID) {
        if (!this.getAllProperties().contains(property) || !property.isRented() || property.getClientID() != clientID) {
            return 0;
        }

        float money = property.calculatePrice(property.getRentedForDays());

        property.changeAvailability();

        return money / 2;
    }
}
