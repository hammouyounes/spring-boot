package com.example.demo.ws;

import com.example.demo.entity.Commande;
import com.example.demo.service.facade.CommandeService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/commande")
public class CommandeWs {

    private final CommandeService service;

    public CommandeWs(CommandeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Commande> findall(){
        return service.findAll();
    }


    @PostMapping
    public int save(@RequestBody Commande commande){
        int result = service.save(commande);
        return result;
    }


    @PutMapping("ref/{reference}")
    public int payer(@PathVariable String reference, @RequestBody BigDecimal montant){
        return service.payer(reference,montant);
    }

    @DeleteMapping("/{reference}")
    public int deleteByReference(@PathVariable String reference){
        return service.deleteByReference(reference);
    }

}
