package com.infuse.credito.service;

import com.infuse.credito.exception.CreditoNotFoundException;
import com.infuse.credito.model.Credito;
import com.infuse.credito.repository.CreditoRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class CreditoService {

    private final CreditoRepository creditoRepository;

    public CreditoService(CreditoRepository creditoRepository) {
        this.creditoRepository = creditoRepository;
    }

    public List<Credito> findAllByNfseNumber(String nfseNumber) {
        log.info("Buscando créditos pela NFSe: {}", nfseNumber);

        List<Credito> result = creditoRepository.findAllByNumeroNfse(nfseNumber);

        if (result.isEmpty()) {
            log.warn("Nenhum crédito encontrado para NFSe: {}", nfseNumber);
            throw new CreditoNotFoundException("Crédito não encontrado para a NFSe: " + nfseNumber);
        }

        return result;
    }

    public Credito findByCreditNumber(String creditNumber) {
        log.info("Buscando crédito pelo número do crédito: {}", creditNumber);

        return creditoRepository.findByNumeroCredito(creditNumber)
                .orElseThrow(() -> {
                    log.warn("Crédito não encontrado para número do crédito: {}", creditNumber);
                    return new CreditoNotFoundException("Crédito não encontrado para o número: " + creditNumber);
                });
    }
}
