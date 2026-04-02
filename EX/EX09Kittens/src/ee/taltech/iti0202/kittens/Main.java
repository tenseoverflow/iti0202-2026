package ee.taltech.iti0202.kittens;

import ee.taltech.iti0202.kittens.http.HttpException;
import ee.taltech.iti0202.kittens.http.Response;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Demo class showing expected output for the EX09 Kittens exercise.
 */
public class Main {

    private static final LocalDate KITTEN_ONE_BIRTH_DATE = LocalDate.of(2022, 3, 14);
    private static final LocalDate KITTEN_TWO_BIRTH_DATE = LocalDate.of(2023, 7, 21);
    private static final LocalDate KITTEN_THREE_BIRTH_DATE = LocalDate.of(2021, 1, 5);
    private static final LocalDate KITTEN_FOUR_BIRTH_DATE = LocalDate.of(2023, 3, 10);
    private static final LocalDate KITTEN_FIVE_BIRTH_DATE = LocalDate.of(2024, 12, 25);

    private static final long MISSING_KITTEN_ID = 99L;

    private static final LocalDate BORN_IN_2023_FROM = LocalDate.of(2023, 1, 1);
    private static final LocalDate BORN_IN_2023_TO = LocalDate.of(2023, 12, 31);
    private static final int FREE_HEALTHCHECK_YEAR = 2023;

    private static final int HTTP_OK = 200;
    private static final int HTTP_SERVICE_UNAVAILABLE = 503;

    private static final BigDecimal MAX_RICHNESS = new BigDecimal("5000");

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Sample kittens
        List<Kitten> kittens = List.of(new Kitten(1L, Gender.MALE, KITTEN_ONE_BIRTH_DATE, new BigDecimal("150.50")),
                new Kitten(2L, Gender.FEMALE, KITTEN_TWO_BIRTH_DATE, new BigDecimal("3200.00")),
                new Kitten(3L, Gender.MALE, KITTEN_THREE_BIRTH_DATE, new BigDecimal("80.75")),
                new Kitten(4L, Gender.FEMALE, KITTEN_FOUR_BIRTH_DATE, new BigDecimal("500.00")),
                new Kitten(5L, Gender.MALE, KITTEN_FIVE_BIRTH_DATE, new BigDecimal("9999.99")));

        // =====================================================================
        // findById
        // =====================================================================
        System.out.println("========== findById ==========");
        Optional<Kitten> found = KittenStatistics.findById(kittens, 3L);
        System.out.println("Find id=3: " + found);
        // Optional[Kitten[id=3, gender=MALE, birthDate=2021-01-05, wallet=80.75]]
        Optional<Kitten> notFound = KittenStatistics.findById(kittens, MISSING_KITTEN_ID);
        System.out.println("Find id=99: " + notFound);
        // Optional.empty

        // =====================================================================
        // findKittensByGender
        // =====================================================================
        System.out.println("\n========== findKittensByGender ==========");
        List<Kitten> females = KittenStatistics.findKittensByGender(kittens, Gender.FEMALE);
        System.out.println("Female kittens:");
        females.forEach(k -> System.out.println("  " + k));
        // Kitten[id=2, ...] and Kitten[id=4, ...]

        // =====================================================================
        // convertToIdKittenMap
        // =====================================================================
        System.out.println("\n========== convertToIdKittenMap ==========");
        Map<Long, Kitten> kittenMap = KittenStatistics.convertToIdKittenMap(kittens);
        System.out.println("Map keys: " + kittenMap.keySet());
        System.out.println("Get id=1: " + kittenMap.get(1L));

        // =====================================================================
        // sortKittensYoungerFirst
        // =====================================================================
        System.out.println("\n========== sortKittensYoungerFirst ==========");
        List<Kitten> youngerFirst = KittenStatistics.sortKittensYoungerFirst(kittens);
        System.out.println("Youngest to oldest:");
        youngerFirst.forEach(k -> System.out.println("  " + k.id() + " born " + k.birthDate()));
        // id=5 (2024-12-25), id=2 (2023-07-21), id=4 (2023-03-10), id=1 (2022-03-14), id=3 (2021-01-05)

        // =====================================================================
        // findOldestKitten
        // =====================================================================
        System.out.println("\n========== findOldestKitten ==========");
        Optional<Kitten> oldest = KittenStatistics.findOldestKitten(kittens);
        System.out.println("Oldest: " + oldest);
        // Kitten id=3, born 2021-01-05

        // =====================================================================
        // findKittensBornOnDayOfWeek
        // =====================================================================
        System.out.println("\n========== findKittensBornOnDayOfWeek ==========");
        // 2022-03-14 = Monday, 2023-07-21 = Friday, 2021-01-05 = Tuesday,
        // 2023-03-10 = Friday, 2024-12-25 = Wednesday
        List<Kitten> fridayKittens = KittenStatistics.findKittensBornOnDayOfWeek(kittens, DayOfWeek.FRIDAY);
        System.out.println("Born on Friday:");
        fridayKittens.forEach(k -> System.out.println("  " + k.id() + " born " + k.birthDate()));
        // id=2 (2023-07-21) and id=4 (2023-03-10)

        // =====================================================================
        // findKittensBornInMonth
        // =====================================================================
        System.out.println("\n========== findKittensBornInMonth ==========");
        List<Kitten> marchKittens = KittenStatistics.findKittensBornInMonth(kittens, Month.MARCH);
        System.out.println("Born in March:");
        marchKittens.forEach(k -> System.out.println("  " + k.id() + " born " + k.birthDate()));
        // id=1 (2022-03-14) and id=4 (2023-03-10)

        // =====================================================================
        // findKittensBornBetween
        // =====================================================================
        System.out.println("\n========== findKittensBornBetween ==========");
        LocalDate from = BORN_IN_2023_FROM;
        LocalDate to = BORN_IN_2023_TO;
        Set<Kitten> bornIn2023 = KittenStatistics.findKittensBornBetween(kittens, from, to);
        System.out.println("Born in 2023 (between " + from + " and " + to + "):");
        bornIn2023.forEach(k -> System.out.println("  " + k.id() + " born " + k.birthDate()));
        // id=2 and id=4

        // =====================================================================
        // calculateKittensAgesInFullYear
        // =====================================================================
        System.out.println("\n========== calculateKittensAgesInFullYear ==========");
        List<Integer> ages = KittenStatistics.calculateKittensAgesInFullYear(kittens);
        System.out.println("Ages (full years): " + ages);
        // Depends on today's date. E.g. on 2026-03-26: [4, 2, 5, 3, 1]

        // =====================================================================
        // findKittensEligibleForFreeHealthCheckup
        // =====================================================================
        System.out.println("\n========== findKittensEligibleForFreeHealthCheckup ==========");

        // Simulate successful HTTP response: criteria = FEMALE kittens born in 2023
        List<Kitten> eligible = KittenStatistics.findKittensEligibleForFreeHealthCheckup(kittens,
                () -> new Response<>(HTTP_OK, new FreeHealthcheckCriteria(Gender.FEMALE, FREE_HEALTHCHECK_YEAR)));
        System.out.println("Eligible (FEMALE, born 2023):");
        eligible.forEach(k -> System.out.println("  " + k));
        // id=2 and id=4

        // Simulate failed HTTP response
        System.out.println("\nSimulating failed HTTP request (status " + HTTP_SERVICE_UNAVAILABLE + "):");
        try {
            KittenStatistics.findKittensEligibleForFreeHealthCheckup(kittens,
                    () -> new Response<>(HTTP_SERVICE_UNAVAILABLE, null));
        } catch (HttpException e) {
            System.out.println("  HttpException with code: " + e.getCode());
            // HttpException with code: 503
        }

        // =====================================================================
        // sortKittensRichestFirst
        // =====================================================================
        System.out.println("\n========== sortKittensRichestFirst ==========");
        List<Kitten> richest = KittenStatistics.sortKittensRichestFirst(kittens, MAX_RICHNESS);
        System.out.println("Richest first (max " + MAX_RICHNESS + "):");
        richest.forEach(k -> System.out.println("  " + k.id() + " wallet=" + k.wallet()));
        // id=2 (3200.00), id=4 (500.00), id=1 (150.50), id=3 (80.75)
        // id=5 excluded (wallet 9999.99 > 5000)

        // =====================================================================
        // calculateTotalWealthOfUpToThreeRichestKittens
        // =====================================================================
        System.out.println("\n========== calculateTotalWealthOfUpToThreeRichestKittens ==========");
        BigDecimal totalWealth = KittenStatistics.calculateTotalWealthOfUpToThreeRichestKittens(kittens);
        System.out.println("Total wealth of top 3: " + totalWealth);
        // 9999.99 + 3200.00 + 500.00 = 13699.99
    }
}
