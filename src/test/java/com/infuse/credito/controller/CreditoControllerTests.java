package com.infuse.credito.controller;

import com.infuse.credito.config.logging.messaging.kafka.KafkaLogPublisher;
import com.infuse.credito.model.Credito;
import com.infuse.credito.service.CreditoService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = CreditoController.class)
class CreditoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreditoService creditoService;

    @MockitoBean
    private KafkaLogPublisher kafkaLogPublisher;

    private static Credito credito1() {
        Credito c = new Credito();
        c.setNumeroCredito("123456");
        c.setNumeroNfse("7891011");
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

    private static Credito credito2() {
        Credito c = new Credito();
        c.setNumeroCredito("789012");
        c.setNumeroNfse("7891011");
        c.setDataConstituicao(LocalDate.of(2024, 2, 26));
        c.setValorIssqn(new BigDecimal("1200.50"));
        c.setTipoCredito("ISSQN");
        c.setSimplesNacional(false);
        c.setAliquota(new BigDecimal("4.5"));
        c.setValorFaturado(new BigDecimal("25000.00"));
        c.setValorDeducao(new BigDecimal("4000.00"));
        c.setBaseCalculo(new BigDecimal("21000.00"));
        return c;
    }

    @Test
    @DisplayName("GET /creditos/{nfseNumber} deve retornar 200 e lista mapeada")
    void getByNfseNumber_shouldReturn200AndMappedList() throws Exception {
        when(creditoService.findAllByNfseNumber("7891011"))
                .thenReturn(List.of(credito1(), credito2()));

        mockMvc.perform(get("/creditos/{nfseNumber}", "7891011")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].numeroCredito").value("123456"))
               .andExpect(jsonPath("$[0].numeroNfse").value("7891011"))
               .andExpect(jsonPath("$[0].dataConstituicao").value("2024-02-25"))
               .andExpect(jsonPath("$[0].valorIssqn").value(1500.75))
               .andExpect(jsonPath("$[0].tipoCredito").value("ISSQN"))
               .andExpect(jsonPath("$[0].simplesNacional").value("Sim"))
               .andExpect(jsonPath("$[0].aliquota").value(5.0))
               .andExpect(jsonPath("$[0].valorFaturado").value(30000.00))
               .andExpect(jsonPath("$[0].valorDeducao").value(5000.00))
               .andExpect(jsonPath("$[0].baseCalculo").value(25000.00))
               .andExpect(jsonPath("$[1].numeroCredito").value("789012"))
               .andExpect(jsonPath("$[1].simplesNacional").value("Não"));
    }

    @Test
    @DisplayName("GET /creditos/{nfseNumber} com vazio deve retornar 400 (NotBlank)")
    void getByNfseNumber_blank_shouldReturn400() throws Exception {
        mockMvc.perform(get("/creditos/{nfseNumber}", " ")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /creditos/{nfseNumber} com letras deve retornar 400 (Pattern dígitos)")
    void getByNfseNumber_nonDigits_shouldReturn400() throws Exception {
        mockMvc.perform(get("/creditos/{nfseNumber}", "78A91011")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /creditos/credito/{creditNumber} deve retornar 200 e objeto mapeado")
    void getByCreditNumber_shouldReturn200AndMappedObject() throws Exception {
        when(creditoService.findByCreditNumber("123456"))
                .thenReturn(credito1());

        mockMvc.perform(get("/creditos/credito/{creditNumber}", "123456")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.numeroCredito").value("123456"))
               .andExpect(jsonPath("$.numeroNfse").value("7891011"))
               .andExpect(jsonPath("$.dataConstituicao").value("2024-02-25"))
               .andExpect(jsonPath("$.valorIssqn").value(1500.75))
               .andExpect(jsonPath("$.tipoCredito").value("ISSQN"))
               .andExpect(jsonPath("$.simplesNacional").value("Sim"))
               .andExpect(jsonPath("$.aliquota").value(5.0))
               .andExpect(jsonPath("$.valorFaturado").value(30000.00))
               .andExpect(jsonPath("$.valorDeducao").value(5000.00))
               .andExpect(jsonPath("$.baseCalculo").value(25000.00));
    }

    @Test
    @DisplayName("GET /creditos/credito/{creditNumber} com vazio deve retornar 400 (NotBlank)")
    void getByCreditNumber_blank_shouldReturn400() throws Exception {
        mockMvc.perform(get("/creditos/credito/{creditNumber}", " ")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("GET /creditos/credito/{creditNumber} com letras deve retornar 400 (Pattern dígitos)")
    void getByCreditNumber_nonDigits_shouldReturn400() throws Exception {
        mockMvc.perform(get("/creditos/credito/{creditNumber}", "12X456")
                       .accept(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest());
    }
}
