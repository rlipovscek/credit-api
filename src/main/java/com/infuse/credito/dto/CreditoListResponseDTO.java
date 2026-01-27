package com.infuse.credito.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Resposta contendo uma lista de créditos")
public class CreditoListResponseDTO {

    @Schema(description = "Quantidade total de créditos retornados", example = "2")
    private Integer total;

    @Schema(description = "Lista de créditos")
    private List<CreditoResponseDTO> creditos;
}
