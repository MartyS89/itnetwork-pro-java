package cz.itnetwork.dto.mapper;

import cz.itnetwork.dto.InvoiceDTO;
import cz.itnetwork.entity.InvoiceEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Mapper interface for converting between InvoiceDTO and InvoiceEntity objects.
 */
@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    /**
     * Converts an InvoiceDTO object to an InvoiceEntity object.
     *
     * @param source The InvoiceDTO object to convert.
     * @return The converted InvoiceEntity object.
     */
    InvoiceEntity toEntity(InvoiceDTO source);

    /**
     * Converts an InvoiceEntity object to an InvoiceDTO object.
     *
     * @param source The InvoiceEntity object to convert.
     * @return The converted InvoiceDTO object.
     */
    InvoiceDTO toDTO(InvoiceEntity source);

    /**
     * Converts a list of InvoiceEntity objects to a list of InvoiceDTO objects.
     *
     * @param source The list of InvoiceEntity objects to convert.
     * @return The list of converted InvoiceDTO objects.
     */
    List<InvoiceDTO> toDTOs(List<InvoiceEntity> source);

    /**
     * Updates the fields of an existing InvoiceEntity object with the values from an InvoiceDTO object.
     *
     * @param source The InvoiceDTO object containing the new values.
     * @param target The InvoiceEntity object to update.
     */
    @Mapping(target = "seller", ignore = true)
    @Mapping(target = "buyer", ignore = true)
    void updateInvoiceEntity(InvoiceDTO source, @MappingTarget InvoiceEntity target);
}