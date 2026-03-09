package com.company.tesrt111.repository;

import com.company.tesrt111.model.Item;
import com.company.tesrt111.model.ItemStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/** Spring Data JPA repository for {@link Item}. */
@Repository
public interface ItemRepository extends JpaRepository<Item, String> {

    /**
     * Find items by status with pagination.
     *
     * @param status   item status filter
     * @param pageable pagination params
     * @return filtered page
     */
    Page<Item> findByStatus(ItemStatus status, Pageable pageable);
}
