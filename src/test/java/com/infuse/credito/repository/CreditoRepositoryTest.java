package com.infuse.credito.repository;

import com.infuse.credito.model.Credito;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class CreditoRepositoryTest {

    @Autowired
    private CreditoRepository creditoRepository;

    private Credito buildCredito(String numeroCredito, String numeroNfse) {
        Credito c = new Credito();
        c.setNumeroCredito(numeroCredito);
        c.setNumeroNfse(numeroNfse);
        c.setDataConstituicao(LocalDate.of(2024, 2, 25));
        c.setValorIssqn(new BigDecimal("1500.75"));
        c.setTipoCredito("ISSQN");
        c.setSimplesNacional(true);
        c.setAliquota(new BigDecimal("5.0"));
        c.setValorFaturado(new BigDecimal("30000.00"));
        c.setValorDeducao(new BigDecimal("5000.00"));
        c.setBaseCalculo(new BigDecimal("25000.00"));
        return c;
    }

    @Test
    @DisplayName("findAllByNumeroNfse deve retornar lista com créditos salvos")
    void findAllByNumeroNfse_shouldReturnList() {
        creditoRepository.save(buildCredito("123456", "7891011"));
        creditoRepository.save(buildCredito("789012", "7891011"));
        creditoRepository.save(buildCredito("999999", "0000000"));

        List<Credito> result = creditoRepository.findAllByNumeroNfse("7891011");

        assertThat(result).hasSize(2);
        assertThat(result).extracting(Credito::getNumeroCredito)
                          .containsExactlyInAnyOrder("123456", "789012");
    }

    @Test
    @DisplayName("findByNumeroCredito deve retornar Optional com crédito quando existir")
    void findByNumeroCredito_shouldReturnOptional() {
        creditoRepository.save(buildCredito("123456", "7891011"));

        var opt = creditoRepository.findByNumeroCredito("123456");

        assertThat(opt).isPresent();
        assertThat(opt.get().getNumeroNfse()).isEqualTo("7891011");
    }

    @Test
    @DisplayName("findByNumeroCredito deve retornar Optional vazio quando não existir")
    void findByNumeroCredito_shouldReturnEmpty_whenNotFound() {
        var opt = creditoRepository.findByNumeroCredito("000000");

        assertThat(opt).isEmpty();
    }
}
