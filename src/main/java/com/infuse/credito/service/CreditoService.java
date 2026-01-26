package com.infuse.credito.service;

import com.infuse.credito.model.Credito;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class CreditoService {

    public Credito findOneByNfseNumber(String nfseNumber) {
        log.info("Buscando crédito para NFSe {}", nfseNumber);

        // lógica de busca do crédito
        return null;
    }
}
