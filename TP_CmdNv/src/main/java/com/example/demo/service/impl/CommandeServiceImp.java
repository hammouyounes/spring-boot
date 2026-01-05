package com.example.demo.service.impl;

import com.example.demo.dao.CommandeDao;
import com.example.demo.entity.Commande;
import com.example.demo.service.facade.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CommandeServiceImp implements CommandeService {

    private CommandeDao commandeDao;

    @Autowired
    public void CommandeServiceImp(CommandeDao dao){
        this.commandeDao = dao;
    }

    @Override
    public int findByReference(String reference){
        Commande commande = commandeDao.findByRef(reference);
        if (commande != null) {
            return 1;
        }else{
            return -1;
        }
    }
    @Override
    public int save(Commande commande){
        Commande commandeExistatne = commandeDao.findByRef(commande.getRef());

        if (commandeExistatne != null) {
            return -1;
        }else{
            commandeDao.save(commande);
            return 1;
        }
    }
    @Override
    public int payer(String commandeRef, BigDecimal montant){
        Commande commandeExistante = commandeDao.findByRef(commandeRef);
        if (commandeExistante == null) {
            return -1;
        }else if(commandeExistante.getTotalPaye().add(montant).compareTo(commandeExistante.getTotal()) > 0){
            return -2;
        }else{
            commandeExistante.setTotalPaye(commandeExistante.getTotalPaye().add(montant));
            commandeDao.save(commandeExistante);
            return 1;
        }
    }
    @Override
    public int deleteByReference(String commandeRef){
        Commande commandeExistante = commandeDao.findByRef(commandeRef);
        if (commandeExistante == null) {
            return -1;
        }else if(commandeExistante.getTotalPaye().compareTo(BigDecimal.ZERO) > 0){
            return -2;
        }else{
            commandeDao.delete(commandeExistante);
            return 1;
        }
    }

    @Query("SELECT c FROM Commande c where c.total < :inputToal")
    public List<Commande> findByTotalLessThan(BigDecimal total) {
        return commandeDao.findByTotalLessThan(total);
    }

    @Override
    public List<Commande> findAll() {
        return commandeDao.findAll();
    }
    @Override
    public Commande findByRef(String ref) {
        return commandeDao.findByRef(ref);
    }
}
