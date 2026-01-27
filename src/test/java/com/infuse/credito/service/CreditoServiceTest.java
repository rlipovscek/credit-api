package com.infuse.credito.service;

import com.infuse.credito.exception.CreditoNotFoundException;
import com.infuse.credito.model.Credito;
import com.infuse.credito.repository.CreditoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreditoServiceTest {

    @Mock
    private CreditoRepository creditoRepository;

    @InjectMocks
    private CreditoService creditoService;

    private static Credito credito(String numeroCredito, String numeroNfse) {
        Credito c = new Credito();
        c.setNumeroCredito(numeroCredito);
        c.setNumeroNfse(numeroNfse);
        return c;
    }

    @Test
    @DisplayName("findAllByNfseNumber deve retornar lista quando encontrar créditos")
    void findAllByNfseNumber_shouldReturnList_whenFound() {
        String nfse = "7891011";
        List<Credito> expected = List.of(
                credito("123456", nfse),
                credito("789012", nfse)
        );

        when(creditoRepository.findAllByNumeroNfse(nfse)).thenReturn(expected);

        List<Credito> result = creditoService.findAllByNfseNumber(nfse);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertSame(expected, result);
        verify(creditoRepository, times(1)
        ).findAllByNumeroNfse(nfse);
        verifyNoMoreInteractions(creditoRepository);
    }

    @Test
    @DisplayName("findAllByNfseNumber deve lançar CreditoNotFoundException quando repo retornar vazio")
    void findAllByNfseNumber_shouldThrow_whenEmpty() {
        String nfse = "0000";
        when(creditoRepository.findAllByNumeroNfse(nfse)).thenReturn(List.of());

        CreditoNotFoundException ex = assertThrows(
                CreditoNotFoundException.class,
                () -> creditoService.findAllByNfseNumber(nfse)
        );

        assertTrue(ex.getMessage().contains("Crédito não encontrado para a NFSe: " + nfse));
        verify(creditoRepository, times(1)).findAllByNumeroNfse(nfse);
        verifyNoMoreInteractions(creditoRepository);
    }

    @Test
    @DisplayName("findByCreditNumber deve retornar crédito quando encontrar")
    void findByCreditNumber_shouldReturnCredito_whenFound() {
        String creditNumber = "123456";
        Credito expected = credito(creditNumber, "7891011");

        when(creditoRepository.findByNumeroCredito(creditNumber))
                .thenReturn(Optional.of(expected));

        Credito result = creditoService.findByCreditNumber(creditNumber);

        assertNotNull(result);
        assertSame(expected, result);
        verify(creditoRepository, times(1)).findByNumeroCredito(creditNumber);
        verifyNoMoreInteractions(creditoRepository);
    }

    @Test
    @DisplayName("findByCreditNumber deve lançar CreditoNotFoundException quando não encontrar")
    void findByCreditNumber_shouldThrow_whenNotFound() {
        String creditNumber = "999999";
        when(creditoRepository.findByNumeroCredito(creditNumber))
                .thenReturn(Optional.empty());

        CreditoNotFoundException ex = assertThrows(
                CreditoNotFoundException.class,
                () -> creditoService.findByCreditNumber(creditNumber)
        );

        assertTrue(ex.getMessage().contains("Crédito não encontrado para o número: " + creditNumber));
        verify(creditoRepository, times(1)).findByNumeroCredito(creditNumber);
        verifyNoMoreInteractions(creditoRepository);
    }
}
