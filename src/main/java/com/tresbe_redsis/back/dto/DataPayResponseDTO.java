package com.tresbe_redsis.back.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class DataPayResponseDTO {
	
	private String state;
	private String message;
	private DataDTO data;

}
