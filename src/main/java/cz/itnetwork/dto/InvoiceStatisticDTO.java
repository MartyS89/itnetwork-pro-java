package cz.itnetwork.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) representing statistics about invoices.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceStatisticDTO {
    private Long currentYearSum;    // Total sum of invoices in the current year
    private Long allTimeSum;        // Total sum of all invoices
    private Long invoicesCount;     // Total count of invoices
}