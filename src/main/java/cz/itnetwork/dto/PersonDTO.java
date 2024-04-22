package cz.itnetwork.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import cz.itnetwork.constant.Countries;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) representing a person.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonDTO {
    @JsonProperty("_id")
    private Long id;                        // ID of the person
    private String name;                    // Name of the person
    private String identificationNumber;    // Identification number of the person
    private String taxNumber;               // Tax number of the person
    private String accountNumber;           // Account number of the person
    private String bankCode;                // Bank code of the person
    private String iban;                    // IBAN of the person
    private String telephone;               // Telephone number of the person
    private String mail;                    // Email address of the person
    private String street;                  // Street address of the person
    private String zip;                     // ZIP code of the person's address
    private String city;                    // City of the person's address
    private Countries country;              // Country of the person
    private String note;                    // Additional note about the person
}