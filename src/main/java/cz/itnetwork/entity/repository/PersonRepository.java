package cz.itnetwork.entity.repository;

import cz.itnetwork.dto.PersonStatisticDTO;
import cz.itnetwork.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository interface for accessing and managing PersonEntity instances in the database.
 */
public interface PersonRepository extends JpaRepository<PersonEntity, Long> {

    /**
     * Retrieves all persons with the specified hidden status.
     *
     * @param hidden The hidden status of the persons to retrieve.
     * @return A list of persons with the specified hidden status.
     */
    List<PersonEntity> findByHidden(boolean hidden);

    /**
     * Retrieves statistics about persons.
     *
     * @return A list of DTOs representing the statistics.
     */
    @Query(value = """
            SELECT new cz.itnetwork.dto.PersonStatisticDTO(
            person.id, person.name, ROUND(COALESCE(SUM(i.price), 0), 2)
            )
            FROM person person
            LEFT JOIN invoice i
            ON person.id = i.seller.id
            GROUP BY person.id, person.name
            """)
    List<PersonStatisticDTO> getStatistics();
}