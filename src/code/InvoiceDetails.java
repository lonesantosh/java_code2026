package code;

import java.util.*;
import java.util.stream.Collectors;

public class InvoiceDetails {
    record Invoice(String invoiceId, String vendor, String status, double amount) {}

    public static List<String> getTopVendorsByAmount(List<Invoice> invoices, int topN) {
        if (invoices == null || invoices.isEmpty() || topN <= 0) {
            return Collections.emptyList();
        }

        return invoices.stream()
                .filter(Objects::nonNull) // Ignore null invoice records
                // Only APPROVED invoices
                .filter(inv -> "APPROVED".equalsIgnoreCase(inv.status()))
                .filter(inv -> inv.vendor() != null && !inv.vendor().trim().isEmpty())
                // Ignore negative, NaN and infinite amounts
                .filter(inv -> Double.isFinite(inv.amount()) && inv.amount() >= 0)
                .collect(Collectors.groupingBy(Invoice::vendor, Collectors.summingDouble(Invoice::amount)
                ))
                // Sort by total amount descending
                .entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()
                                // If amounts are equal, sort by vendor ascending
                                .thenComparing(Map.Entry::getKey)
                )
                .limit(topN)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
     static void main(String[] args) {
         List<Invoice> invoices = Arrays.asList(
                 new Invoice("I1", "VENDOR_B", "APPROVED", 600.0),
                 new Invoice("I2", "VENDOR_A", "APPROVED", 350.0),
                 new Invoice("I3", "VENDOR_A", "APPROVED", 250.0),
                 new Invoice("I4", "VENDOR_C", "APPROVED", 950.0),
                 new Invoice("I5", "VENDOR_C", "REJECTED", 1200.0),
                 new Invoice("I6", "VENDOR_D", "APPROVED", 200.0),
                 new Invoice("I7", null, "APPROVED", 800.0),
                 new Invoice("I8", "VENDOR_D", "APPROVED", -50.0),
                 null);
         System.out.println(getTopVendorsByAmount(invoices, 2));
// Write a Java 8+ method getTopVendorsByAmount(List<Invoice> invoices, int topN)
//that sums "APPROVED" invoice amounts per vendor and returns a List<String> of the top N vendors ordered by total amount descending
// (breaking ties by vendor ascending; safely handle null list, topN <= 0, null elements, null/blank vendor, and non-finite/negative amounts).

// Expected [VENDOR_C, VENDOR_A]


     }
}
