package medi.voll.api.controller;

import medi.voll.api.medico.CadMedico;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class MedicoController {


    @PostMapping
    public void cadastrar( @RequestBody CadMedico dados){
        System.out.println(dados);
    }
}
