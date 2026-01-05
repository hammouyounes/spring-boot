package com.example.demo.service.facade;

import com.example.demo.entity.Commande;

import java.math.BigDecimal;
import java.util.List;

public interface CommandeService {
    int findByReference(String reference);

    int save(Commande commande);

    int payer(String commandeRef, BigDecimal montant);

    int deleteByReference(String commandeRef);



    List<Commande> findAll();

    Commande findByRef(String ref);
}
