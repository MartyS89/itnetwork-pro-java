package cz.itnetwork.entity.filter;

import lombok.Data;

/**
 * A filter class used for filtering invoices based on various criteria.
 */
@Data
public class InvoiceFilter {
    private Long sellerID;      // ID of the seller
    private Long buyerID;       // ID of the buyer
    private String product = "";   // Product name
    private Integer minPrice;   // Minimum price
    private Integer maxPrice;   // Maximum price
    private Integer limit = 10; // Limit for the number of results
}
