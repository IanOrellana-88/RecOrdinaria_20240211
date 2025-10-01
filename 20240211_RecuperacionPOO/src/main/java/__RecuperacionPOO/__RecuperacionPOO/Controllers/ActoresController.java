package __RecuperacionPOO.__RecuperacionPOO.Controllers;


import __RecuperacionPOO.__RecuperacionPOO.Models.ActoresDTO;
import __RecuperacionPOO.__RecuperacionPOO.Services.ActoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping ("Actores")
public class ActoresController {

    @Autowired private ActoresService service;
    @GetMapping ("/Obtener")
    public List <ActoresDTO> obtener () {
        return service.obtenertodos();



    @GetMapping ("/Buscar/{id}")
    public ResponseEntity <ActoresDTO>  obtenerID
            @PathVariable Long id)
        {
            ActoresDTO busca = service.obtenerid(id);
            return  ResponseEntity.ok(busca);
        }

}

