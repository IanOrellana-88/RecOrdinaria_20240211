package __RecuperacionPOO.__RecuperacionPOO.Services;


import __RecuperacionPOO.__RecuperacionPOO.Entities.ActoresEntity;
import __RecuperacionPOO.__RecuperacionPOO.Models.ActoresDTO;
import __RecuperacionPOO.__RecuperacionPOO.Repository.ActoresRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ActoresService {
    @Autowired
    private ActoresRepository repo;

    public List<ActoresDTO> obtenertodos() {
        List<ActoresEntity> ListEntity = repo.findAll();
        return ListEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public ActoresDTO obtenerid(Long id) {
        ActoresEntity entity = repo.findById(id).orElseThrow(() -> new RuntimeException("No se ha encontrado"));
        return convertirADTO(entity);
    }

    public ActoresDTO guardar(ActoresDTO dto) {
        if (dto == null ||
                dto.getNombre() == null ||
                dto.getFecha_Nacimiento() == null ||
                dto.getNacionalidad() == null ||
                dto.getPremios_Oscar() == null ||
                dto.getSitio_Web() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "esta vacio o nulo");
        }
        try {
            ActoresEntity ent = new ActoresEntity();
            ent.setNombre(dto.getNombre());
            ent.setFecha_Nacimiento(dto.getFecha_Nacimiento());
            ent.setNacionalidad(dto.getNacionalidad());
            ent.setPremios_Oscar(dto.getPremios_Oscar());
            ent.setSitio_Web(dto.getSitio_Web());
            ActoresEntity end = repo.save(ent);
        } catch (Exception e) {
            log.error("Error al guardar" + e.getMessage());
            throw new ErrorGuardar("Error al guardar");
        }

        public ActoresDTO actualizar (Long id, ActoresDTO dto)
        {
            ActoresEntity ent = repo.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

            if (dto == null ||
                    dto.getNombre() == null ||
                    dto.getFecha_Nacimiento() == null ||
                    dto.getNacionalidad() == null ||
                    dto.getPremios_Oscar() == null ||
                    dto.getSitio_Web() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ("campos vacios"));

            }
            try {
                ent.setNombre(dto.getNombre());
                ent.setFecha_Nacimiento(dto.getFecha_Nacimiento());
                ent.setNacionalidad(dto.getNacionalidad());
                ent.setPremios_Oscar(dto.getPremios_Oscar());
                ent.setSitio_Web(dto.getSitio_Web());
                return convertirADTO(ent);

            } catch (Exception e) {
                log.error("Error al actualizar" + e.getMessage());
                throw new ErrorActualizar("error al actualizar");
            }
        }
        public void eliminar (Long id)
        {
            ActoresEntity ent = repo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
            repo.delete(ent);
        }

        private ActoresDTO convertirADTO (ActoresEntity entity)
        {
            ActoresDTO dto = new ActoresDTO();
            dto.setId(entity.getactoresID());
            dto.setNombre(entity.getNombre());
            dto.setFecha_Nacimiento(entity.getFecha_Nacimiento());
            dto.setNacionalidad(entity.getNacionalidad());
            dto.setPremios_Oscar(entity.getPremios_Oscar);
            dto.setSitio_Web(entity.getSitio_Web);
            return dto;

        }

    }
}
