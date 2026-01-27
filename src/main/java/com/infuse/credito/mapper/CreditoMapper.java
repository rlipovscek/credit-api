package com.infuse.credito.mapper;

import com.infuse.credito.dto.CreditoResponseDTO;
import com.infuse.credito.model.Credito;

public final class CreditoMapper {

    private CreditoMapper() {}

    public static CreditoResponseDTO toResponse(Credito credito) {
        return CreditoResponseDTO.builder()
                .numeroCredito(credito.getNumeroCredito())
                .numeroNfse(credito.getNumeroNfse())
                .dataConstituicao(credito.getDataConstituicao())
                .valorIssqn(credito.getValorIssqn())
                .tipoCredito(credito.getTipoCredito())
                .simplesNacional(credito.isSimplesNacional() ? "Sim" : "Não")
                .aliquota(credito.getAliquota())
                .valorFaturado(credito.getValorFaturado())
                .valorDeducao(credito.getValorDeducao())
                .baseCalculo(credito.getBaseCalculo())
                .build();
    }
}
