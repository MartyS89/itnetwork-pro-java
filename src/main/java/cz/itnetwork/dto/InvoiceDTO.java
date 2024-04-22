package cz.itnetwork.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Data Transfer Object (DTO) representing an invoice.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceDTO {
    @JsonProperty("_id")
    private long id;                    // ID of the invoice
    private int invoiceNumber;          // Invoice number
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date issued;                // Date the invoice was issued
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date dueDate;               // Due date of the invoice
    private String product;             // Product name
    private Long price;                 // Price of the product
    private int vat;                    // Value added tax (VAT)
    private String note;                // Additional note about the invoice
    private PersonDTO buyer;            // Buyer associated with the invoice
    private PersonDTO seller;           // Seller associated with the invoice
}
