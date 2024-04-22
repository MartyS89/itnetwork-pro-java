package cz.itnetwork.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) representing statistics about a person.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonStatisticDTO {
    private Long personId;      // ID of the person
    private String personName;  // Name of the person
    private Long revenue;       // Revenue associated with the person
}