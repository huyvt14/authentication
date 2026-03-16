package com.example.demo.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse <T>{
	private List<T> content;
	private Long totalElements;
	private Integer totalPages;
	private Integer size;
	private Integer number;
}
