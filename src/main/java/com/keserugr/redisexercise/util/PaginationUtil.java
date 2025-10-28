package com.keserugr.redisexercise.util;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class PaginationUtil {

    private PaginationUtil() {}

    /**
     * Mevcut isteğin URL'ine göre RFC 5988 Link header'ları ve X-Total-Count üretir.
     * Örn: PaginationUtil.headersFromCurrentRequest(page)
     */
    public static <T> HttpHeaders headersFromCurrentRequest(Page<T> page) {
        return headers(ServletUriComponentsBuilder.fromCurrentRequest(), page);
    }

    public static <T> HttpHeaders headers(UriComponentsBuilder baseUri, Page<T> page) {
        Objects.requireNonNull(baseUri, "baseUri must not be null");
        Objects.requireNonNull(page, "page must not be null");

        final int pageNumber = page.getNumber();   // 0-based
        final int pageSize   = page.getSize();
        final int totalPages = page.getTotalPages();

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(page.getTotalElements()));

        List<String> links = new ArrayList<>(4);

        if (totalPages > 0) {
            links.add(link(build(baseUri, 0, pageSize), "first"));
            links.add(link(build(baseUri, totalPages - 1, pageSize), "last"));
        }
        if (pageNumber > 0) {
            links.add(link(build(baseUri, pageNumber - 1, pageSize), "prev"));
        }
        if (pageNumber + 1 < totalPages) {
            links.add(link(build(baseUri, pageNumber + 1, pageSize), "next"));
        }

        if (!links.isEmpty()) {
            headers.add(HttpHeaders.LINK, String.join(", ", links));
        }
        return headers;
    }

    private static URI build(UriComponentsBuilder base, int page, int size) {
        // Varolan tüm query parametrelerini (sort, filter vs.) korur; sadece page/size'ı günceller
        return base.replaceQueryParam("page", page)
                .replaceQueryParam("size", size)
                .build(true)   // already-encoded değerleri bozma
                .toUri();
    }

    private static String link(URI uri, String rel) {
        return "<" + uri + ">; rel=\"" + rel + "\"";
    }
}
