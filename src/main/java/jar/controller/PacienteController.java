package jar.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping

public class PacienteController {
    // GET Resquest -> Response -> Ex: Tela home
    // GET/POST  Request -> Response -> Ex: Cadastrar paciente. GET Exibe tela de cadastro e o POST é chamado quando o enviar é clicado 
    @GetMapping("/") // Aponta para Localhost:8080/paciente
    public String exibirHomeString() {
        return "a";
    }
    
    
    // GET/PUT Request -> Response -> Alterar telefone. Get exibe a tela de alteração e o PUT é chamado quando o boltão ALTERAR é clicado
  
    // DELETE


    //CRUD
}
