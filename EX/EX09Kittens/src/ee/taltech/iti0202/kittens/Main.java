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

    /**
     * Main method.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Sample kittens
        List<Kitten> kittens = List.of(new Kitten(1L, Gender.MALE, LocalDate.of(2022, 3, 14), new BigDecimal("150.50")),
                new Kitten(2L, Gender.FEMALE, LocalDate.of(2023, 7, 21), new BigDecimal("3200.00")),
                new Kitten(3L, Gender.MALE, LocalDate.of(2021, 1, 5), new BigDecimal("80.75")),
                new Kitten(4L, Gender.FEMALE, LocalDate.of(2023, 3, 10), new BigDecimal("500.00")),
                new Kitten(5L, Gender.MALE, LocalDate.of(2024, 12, 25), new BigDecimal("9999.99")));

        // =====================================================================
        // findById
        // =====================================================================
        System.out.println("========== findById ==========");
        Optional<Kitten> found = KittenStatistics.findById(kittens, 3L);
        System.out.println("Find id=3: " + found);
        // Optional[Kitten[id=3, gender=MALE, birthDate=2021-01-05, wallet=80.75]]
        Optional<Kitten> notFound = KittenStatistics.findById(kittens, 99L);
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
        LocalDate from = LocalDate.of(2023, 1, 1);
        LocalDate to = LocalDate.of(2023, 12, 31);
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
                () -> new Response<>(200, new FreeHealthcheckCriteria(Gender.FEMALE, 2023)));
        System.out.println("Eligible (FEMALE, born 2023):");
        eligible.forEach(k -> System.out.println("  " + k));
        // id=2 and id=4

        // Simulate failed HTTP response
        System.out.println("\nSimulating failed HTTP request (status 503):");
        try {
            KittenStatistics.findKittensEligibleForFreeHealthCheckup(kittens, () -> new Response<>(503, null));
        } catch (HttpException e) {
            System.out.println("  HttpException with code: " + e.getCode());
            // HttpException with code: 503
        }

        // =====================================================================
        // sortKittensRichestFirst
        // =====================================================================
        System.out.println("\n========== sortKittensRichestFirst ==========");
        List<Kitten> richest = KittenStatistics.sortKittensRichestFirst(kittens, new BigDecimal("5000"));
        System.out.println("Richest first (max 5000):");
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
