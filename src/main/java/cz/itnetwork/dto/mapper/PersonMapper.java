package cz.itnetwork.dto.mapper;

import cz.itnetwork.dto.PersonDTO;
import cz.itnetwork.entity.PersonEntity;
import org.mapstruct.Mapper;

/**
 * Mapper interface for converting between PersonDTO and PersonEntity objects.
 */
@Mapper(componentModel = "spring")
public interface PersonMapper {

    /**
     * Converts a PersonDTO object to a PersonEntity object.
     *
     * @param source The PersonDTO object to convert.
     * @return The converted PersonEntity object.
     */
    PersonEntity toEntity(PersonDTO source);

    /**
     * Converts a PersonEntity object to a PersonDTO object.
     *
     * @param source The PersonEntity object to convert.
     * @return The converted PersonDTO object.
     */
    PersonDTO toDTO(PersonEntity source);
}