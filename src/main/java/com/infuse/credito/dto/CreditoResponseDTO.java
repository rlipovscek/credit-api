package com.infuse.credito.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados do crédito constituído")
public class CreditoResponseDTO {

    @Schema(description = "Número identificador do crédito", example = "123456")
    private String numeroCredito;

    @Schema(description = "Número da NFS-e associada ao crédito", example = "7891011")
    private String numeroNfse;

    @Schema(description = "Data da constituição do crédito", example = "2024-02-25")
    private LocalDate dataConstituicao;

    @Schema(description = "Valor do ISSQN", example = "1500.75")
    private BigDecimal valorIssqn;

    @Schema(description = "Tipo do crédito", example = "ISSQN")
    private String tipoCredito;

    @Schema(description = "Indica se é Simples Nacional (Sim/Não)", example = "Sim")
    private String simplesNacional;

    @Schema(description = "Alíquota", example = "5.0")
    private BigDecimal aliquota;

    @Schema(description = "Valor faturado", example = "30000.00")
    private BigDecimal valorFaturado;

    @Schema(description = "Valor de dedução", example = "5000.00")
    private BigDecimal valorDeducao;

    @Schema(description = "Base de cálculo", example = "25000.00")
    private BigDecimal baseCalculo;
}
