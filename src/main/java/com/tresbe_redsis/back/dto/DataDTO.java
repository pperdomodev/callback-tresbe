package com.tresbe_redsis.back.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Setter;


/**
 * Class Data
 * 
 * @author Paulo Perdomo
 */
@Data
@Setter
@Schema(description = "Objeto encargado de administrar la informacion del data para el response")
public class DataDTO {
	
	@Schema(description = "Id", example = "12345")
	private String id;
}
