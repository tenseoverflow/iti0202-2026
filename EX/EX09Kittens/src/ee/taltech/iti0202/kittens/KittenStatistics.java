package ee.taltech.iti0202.kittens;

import ee.taltech.iti0202.kittens.http.HttpException;
import ee.taltech.iti0202.kittens.http.Response;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class KittenStatistics {
    private KittenStatistics() { }

    /**
     * Finds a kitten by their unique identifier.
     * Returns the first kitten that matches the given ID.
     *
     * @param kittens the list of kittens to search through
     * @param id      the unique identifier to search for
     * @return an Optional containing the kitten if found, or empty Optional if not found
     */
    public static Optional<Kitten> findById(List<Kitten> kittens, Long id) {
        return kittens.stream().filter(kitten -> kitten.id().equals(id)).findFirst();
    }

    /**
     * Finds all kittens of a specific gender.
     * Filters the list to include only kittens matching the specified gender.
     *
     * @param kittens the list of kittens to filter
     * @param gender  the gender to filter by (MALE or FEMALE)
     * @return a list of kittens with the specified gender
     */
    public static List<Kitten> findKittensByGender(List<Kitten> kittens, Gender gender) {
        return kittens.stream().filter(kitten -> kitten.gender().equals(gender)).toList();
    }

    /**
     * Converts a list of kittens into a map indexed by their IDs.
     * Creates a mapping where each kitten's ID is the key and the kitten object is the value.
     * This allows for efficient O(1) lookup of kittens by their ID.
     *
     * @param kittens the list of kittens to convert
     * @return an unmodifiable map with kitten IDs as keys and kitten objects as values
     */
    public static Map<Long, Kitten> convertToIdKittenMap(List<Kitten> kittens) {
        return kittens.stream().collect(Collectors.toUnmodifiableMap(Kitten::id, kitten -> kitten));
    }

    /**
     * Sorts kittens by age with younger kittens first.
     * Kittens with more recent birthdates appear first in the returned list.
     *
     * @param kittens the list of kittens to sort
     * @return a new list with kittens sorted in ascending order by age (younger first)
     */
    public static List<Kitten> sortKittensYoungerFirst(List<Kitten> kittens) {
        return kittens.stream().sorted(Comparator.comparing(Kitten::birthDate).reversed()).toList();
    }

    /**
     * Finds the oldest kitten in the list.
     * The oldest kitten is determined by the earliest birthdate.
     *
     * @param kittens the list of kittens to search
     * @return an Optional containing the oldest kitten if the list is not empty, otherwise an empty Optional
     */
    public static Optional<Kitten> findOldestKitten(List<Kitten> kittens) {
        return kittens.stream().min(Comparator.comparing(Kitten::birthDate));
    }

    /**
     * Finds all kittens born on a specific day of the week.
     * For example, finds all kittens born on Friday, regardless of the year or month.
     *
     * @param kittens   the list of kittens to filter
     * @param dayOfWeek the day of the week to filter by (e.g., MONDAY, FRIDAY)
     * @return a list of kittens born on the specified day of the week
     */
    public static List<Kitten> findKittensBornOnDayOfWeek(List<Kitten> kittens, DayOfWeek dayOfWeek) {
        return kittens.stream().filter(kitten -> kitten.birthDate().getDayOfWeek().equals(dayOfWeek)).toList();
    }

    /**
     * Finds all kittens born in a specific month.
     * For example, finds all kittens born in April, regardless of the day or year.
     *
     * @param kittens the list of kittens to filter
     * @param month   the month to filter by (e.g., JANUARY, APRIL)
     * @return a list of kittens born in the specified month
     */
    public static List<Kitten> findKittensBornInMonth(List<Kitten> kittens, Month month) {
        return kittens.stream().filter(kitten -> kitten.birthDate().getMonth().equals(month)).toList();
    }

    /**
     * Finds all kittens born within a specific date range.
     * Both the minimum and maximum birthdates are inclusive in the range.
     *
     * @param kittens      the list of kittens to filter
     * @param minBirthDate the earliest birthdate (inclusive)
     * @param maxBirthDate the latest birthdate (inclusive)
     * @return an unmodifiable set of kittens born within the specified date range
     */
    public static Set<Kitten> findKittensBornBetween(List<Kitten> kittens, LocalDate minBirthDate,
                                                     LocalDate maxBirthDate) {
        return kittens.stream().filter(kitten -> (
                        (kitten.birthDate().isAfter(minBirthDate) || kitten.birthDate().isEqual(minBirthDate)) && (
                                kitten.birthDate().isBefore(maxBirthDate) || kitten.birthDate().isEqual(maxBirthDate))))
                .collect(Collectors.toUnmodifiableSet());
    }

    /**
     * Calculates the age of each kitten in full years.
     * Age is calculated from birthdate to the current date.
     * Only complete years are counted (e.g., 7 years 11 months
     * 15 days is counted as 7 years).
     * <p>
     * To get current date, use LocalDate.now()
     * Call it as few times as possible
     *
     * @param kittens the list of kittens to calculate ages for
     * @return a list of integers representing each kitten's age in full years
     */
    public static List<Integer> calculateKittensAgesInFullYear(List<Kitten> kittens) {
        if (kittens.isEmpty()) {
            return List.of();
        }

        var locale = LocalDate.now();

        return kittens.stream().mapToInt(kitten -> {
            if (kitten.birthDate().getDayOfYear() >= locale.getDayOfYear()) {
                return locale.getYear() - kitten.birthDate().getYear() - 1;
            } else {
                return locale.getYear() - kitten.birthDate().getYear();
            }
        }).boxed().toList();
    }

    /**
     * Finds kittens eligible for free health checkup based on criteria from an HTTP API.
     * The criteria (gender and birth year) are fetched from an external service, simulating
     * a real-world scenario like querying a health insurance API.
     *
     * @param kittens         the list of kittens to filter
     * @param criteriaFetcher a Supplier that executes an HTTP request to fetch eligibility criteria
     * @return a list of kittens matching the criteria (specific gender and birth year)
     * @throws HttpException if the HTTP request fails (status code != 200)
     */
    public static List<Kitten> findKittensEligibleForFreeHealthCheckup(List<Kitten> kittens,
                                                                       // @formatter:off
Supplier<Response<FreeHealthcheckCriteria>> criteriaFetcher) {
        // @formatter:on
        if (kittens.isEmpty()) {
            return kittens;
        }

        var fetchCriteria = criteriaFetcher.get();

        if (!fetchCriteria.isOk()) {
            throw new HttpException(fetchCriteria.httpStatus());
        }

        return kittens.stream().filter(kitten -> (kitten.gender().equals(fetchCriteria.body().gender())
                && kitten.birthDate().getYear() == fetchCriteria.body().year())).toList();
    }

    /**
     * Sorts kittens by wealth in descending order (richest first).
     * Excludes kittens whose wealth exceeds the specified maximum limit.
     *
     * @param kittens  the list of kittens to sort
     * @param maxLimit the maximum wealth threshold (kittens with wealth greater than this are excluded)
     * @return a list of kittens sorted by wallet balance in descending order, excluding those above the limit
     */
    public static List<Kitten> sortKittensRichestFirst(List<Kitten> kittens, BigDecimal maxLimit) {
        return kittens.stream().filter(kitten -> kitten.wallet().compareTo(maxLimit) <= 0)
                .sorted(Comparator.comparing(Kitten::wallet).reversed()).toList();
    }

    /**
     * Calculates the total combined wealth of up to the three richest kittens.
     * If there are fewer than three kittens, sums the wealth of all available kittens.
     * Uses BigDecimal for accurate financial calculations without floating-point errors.
     *
     * @param kittens the list of kittens to analyse
     * @return the total wealth of up to three richest kittens
     */
    public static BigDecimal calculateTotalWealthOfUpToThreeRichestKittens(List<Kitten> kittens) {
        return kittens.stream().map(Kitten::wallet).sorted(Comparator.reverseOrder()).limit(3).reduce(BigDecimal::add)
                .get();
    }
}
