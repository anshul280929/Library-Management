package com.LM.demo.DTO.Response;

import org.apache.catalina.connector.Response;

import java.util.List;

public class PaginatedResponse<T>{
    private List<T> content;

    private int page;

    private int size;

    private long totalElements;

    private int totalPages;

    private boolean last;
}
