package com.ecommerce.com.ecommerce.order_managemen.dto;

import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PageResponseTest {
    @Test
    void mapsPageContentAndNavigationMetadata() {
        List<Integer> content = IntStream.range(10, 20).boxed().toList();
        var page = new PageImpl<>(content, PageRequest.of(1, 10), 23);

        PageResponse<Integer> response = PageResponse.from(page);

        assertEquals(content, response.content());
        assertEquals(1, response.page());
        assertEquals(10, response.size());
        assertEquals(23, response.totalElements());
        assertEquals(3, response.totalPages());
        assertTrue(response.hasNext());
        assertTrue(response.hasPrevious());
    }
}
