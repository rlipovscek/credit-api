package com.infuse.credito.mapper;

import com.infuse.credito.dto.CreditoResponseDTO;
import com.infuse.credito.model.Credito;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class CreditoMapperTest {

    @Test
    @DisplayName("Deve mapear corretamente Credito para CreditoResponseDTO (Simples Nacional = true)")
    void toResponse_shouldMapAllFields_whenSimplesNacionalTrue() {
        Credito credito = new Credito();
        credito.setNumeroCredito("123456");
        credito.setNumeroNfse("7891011");
        credito.setDataConstituicao(LocalDate.of(2024, 2, 25));
        credito.setValorIssqn(new BigDecimal("1500.75"));
        credito.setTipoCredito("ISSQN");
        credito.setSimplesNacional(true);
        credito.setAliquota(new BigDecimal("5.0"));
        credito.setValorFaturado(new BigDecimal("30000.00"));
        credito.setValorDeducao(new BigDecimal("5000.00"));
        credito.setBaseCalculo(new BigDecimal("25000.00"));

        CreditoResponseDTO dto = CreditoMapper.toResponse(credito);

        assertThat(dto).isNotNull();
        assertThat(dto.getNumeroCredito()).isEqualTo("123456");
        assertThat(dto.getNumeroNfse()).isEqualTo("7891011");
        assertThat(dto.getDataConstituicao()).isEqualTo(LocalDate.of(2024, 2, 25));
        assertThat(dto.getValorIssqn()).isEqualByComparingTo("1500.75");
        assertThat(dto.getTipoCredito()).isEqualTo("ISSQN");
        assertThat(dto.getSimplesNacional()).isEqualTo("Sim");
        assertThat(dto.getAliquota()).isEqualByComparingTo("5.0");
        assertThat(dto.getValorFaturado()).isEqualByComparingTo("30000.00");
        assertThat(dto.getValorDeducao()).isEqualByComparingTo("5000.00");
        assertThat(dto.getBaseCalculo()).isEqualByComparingTo("25000.00");
    }

    @Test
    @DisplayName("Deve mapear corretamente Credito para CreditoResponseDTO (Simples Nacional = false)")
    void toResponse_shouldMapAllFields_whenSimplesNacionalFalse() {
        Credito credito = new Credito();
        credito.setSimplesNacional(false);

        CreditoResponseDTO dto = CreditoMapper.toResponse(credito);

        assertThat(dto.getSimplesNacional()).isEqualTo("Não");
    }
}
