package com.infuse.credito.controller;

import com.infuse.credito.dto.CreditoResponseDTO;
import com.infuse.credito.service.CreditoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/creditos")
@Tag(name = "Créditos", description = "Endpoints para consulta de créditos constituídos")
public class CreditoController {

    private final CreditoService creditoService;

    public CreditoController(CreditoService creditoService) {
        this.creditoService = creditoService;
    }

    @Operation(
            summary = "Consulta crédito por número da NFS-e",
            description = "Retorna os dados do crédito constituído associado ao número da NFS-e informado.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Crédito encontrado",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = CreditoResponseDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Crédito não encontrado", content = @Content),
                    @ApiResponse(responseCode = "400", description = "Parâmetro inválido", content = @Content)
            }
    )
    @GetMapping("/{nfseNumber}")
    public ResponseEntity<CreditoResponseDTO> getByNfseNumber(
            @Parameter(description = "Número identificador da NFS-e", example = "7891011", required = true)
            @PathVariable String nfseNumber
    ) {
        return ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Consulta crédito por número do crédito",
            description = "Retorna os detalhes de um crédito constituído específico a partir do seu número.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Crédito encontrado",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                                    schema = @Schema(implementation = CreditoResponseDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Crédito não encontrado", content = @Content),
                    @ApiResponse(responseCode = "400", description = "Parâmetro inválido", content = @Content)
            }
    )
    @GetMapping("/credito/{creditNumber}")
    public ResponseEntity<CreditoResponseDTO> getByCreditNumber(
            @Parameter(description = "Número identificador do crédito constituído", example = "123456", required = true)
            @PathVariable String creditNumber
    ) {
        return ResponseEntity.notFound().build();
    }
}
