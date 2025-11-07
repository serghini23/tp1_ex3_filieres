package net.serghini.tpex3.mappers;

import net.serghini.tpex3.dtos.RequestFiliereDTO;
import net.serghini.tpex3.dtos.ResponseFiliereDTO;
import net.serghini.tpex3.entities.Filiere;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class FiliereMapper {
    public Filiere dto_to_entity(RequestFiliereDTO requestFiliereDTO) {
        Filiere filiere = new Filiere();
        BeanUtils.copyProperties(requestFiliereDTO, filiere);
        return filiere;
    }


    public ResponseFiliereDTO entity_to_dto(Filiere filiere) {
        ResponseFiliereDTO responseFiliereDTO = new ResponseFiliereDTO();
        BeanUtils.copyProperties(filiere, responseFiliereDTO);
        BeanUtils.copyProperties(filiere, responseFiliereDTO);
        return responseFiliereDTO;
    }
}
