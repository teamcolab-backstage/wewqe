package com.company.tesrt111.controller;

import com.company.tesrt111.dto.CreateItemRequest;
import com.company.tesrt111.dto.ItemResponse;
import com.company.tesrt111.dto.UpdateItemRequest;
import com.company.tesrt111.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

/**
 * REST controller for Item resource operations.
 * Rename "Item" to your actual domain entity.
 */
@RestController
@RequestMapping("/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    /**
     * List all items with pagination.
     *
     * @param pageable page and sort parameters
     * @return paginated list of items
     */
    @GetMapping
    public ResponseEntity<Page<ItemResponse>> listItems(
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        return ResponseEntity.ok(itemService.getItems(pageable).map(ItemResponse::from));
    }

    /**
     * Get a single item by ID.
     *
     * @param id the item UUID
     * @return the found item
     */
    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItem(@PathVariable String id) {
        return ResponseEntity.ok(ItemResponse.from(itemService.getItemById(id)));
    }

    /**
     * Create a new item.
     *
     * @param request the creation payload
     * @return 201 Created with Location header
     */
    @PostMapping
    public ResponseEntity<ItemResponse> createItem(@Valid @RequestBody CreateItemRequest request) {
        var item = itemService.createItem(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(item.getId()).toUri();
        return ResponseEntity.created(location).body(ItemResponse.from(item));
    }

    /**
     * Update an existing item.
     *
     * @param id      the item UUID
     * @param request the update payload
     * @return updated item
     */
    @PutMapping("/{id}")
    public ResponseEntity<ItemResponse> updateItem(
            @PathVariable String id,
            @Valid @RequestBody UpdateItemRequest request) {
        return ResponseEntity.ok(ItemResponse.from(itemService.updateItem(id, request)));
    }

    /**
     * Delete an item.
     *
     * @param id the item UUID
     * @return 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable String id) {
        itemService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
