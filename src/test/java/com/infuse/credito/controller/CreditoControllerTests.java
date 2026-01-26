package com.infuse.credito.controller;

import com.infuse.credito.dto.CreditoResponseDTO;
import com.infuse.credito.exception.CreditoNotFoundException;
import com.infuse.credito.service.CreditoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditoController.class)
class CreditoControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreditoService creditoService;

    @Test
    void shouldReturn404WhenCreditoNotFoundByNfse() throws Exception {

        when(creditoService.findOneByNfseNumber("999"))
                .thenThrow(new CreditoNotFoundException("999"));

        mockMvc.perform(get("/api/credito/999"))
                .andExpect(status().isNotFound());
    }
}
