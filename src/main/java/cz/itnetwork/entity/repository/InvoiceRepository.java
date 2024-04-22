package cz.itnetwork.entity.repository;

import cz.itnetwork.dto.InvoiceStatisticDTO;
import cz.itnetwork.entity.InvoiceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository interface for accessing and managing InvoiceEntity instances in the database.
 */
public interface InvoiceRepository extends JpaRepository<InvoiceEntity, Long>, JpaSpecificationExecutor<InvoiceEntity> {

    /**
     * Retrieves all invoices with the specified hidden status.
     *
     * @param hidden The hidden status of the invoices to retrieve.
     * @return A list of invoices with the specified hidden status.
     */
    List<InvoiceEntity> findByHidden(boolean hidden);

    /**
     * Retrieves statistics about invoices.
     *
     * @return DTO representing statistics about invoices.
     */
    @Query(value = """
            SELECT new cz.itnetwork.dto.InvoiceStatisticDTO(
            ROUND(COALESCE(SUM(actual.price), 0), 2),
            ROUND(COALESCE(SUM(everything.price), 0), 2),
            COUNT(*))
            FROM invoice everything
            LEFT JOIN invoice actual
            ON everything.id = actual.id
            AND YEAR(actual.issued) = YEAR(CURRENT_DATE)
            """)
    InvoiceStatisticDTO getInvoiceStatistics();

    /**
     * Retrieves all invoices where the seller's identification number matches the specified value.
     *
     * @param identificationNumber The identification number of the seller.
     * @return A list of invoices where the seller's identification number matches the specified value.
     */
    List<InvoiceEntity> findBySeller_IdentificationNumber(String identificationNumber);

    /**
     * Retrieves all invoices where the buyer's identification number matches the specified value.
     *
     * @param identificationNumber The identification number of the buyer.
     * @return A list of invoices where the buyer's identification number matches the specified value.
     */
    List<InvoiceEntity> findByBuyer_IdentificationNumber(String identificationNumber);
}