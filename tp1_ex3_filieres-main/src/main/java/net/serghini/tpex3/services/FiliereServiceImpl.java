package net.serghini.tpex3.services;

import lombok.AllArgsConstructor;
import net.serghini.tpex3.entities.Filiere;
import org.springframework.transaction.annotation.Transactional;
import net.serghini.tpex3.dtos.RequestFiliereDTO;
import net.serghini.tpex3.dtos.ResponseFiliereDTO;
import net.serghini.tpex3.mappers.FiliereMapper;
import net.serghini.tpex3.repository.FiliereRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
@AllArgsConstructor


public class FiliereServiceImpl implements FiliereService {
    private FiliereRepository filiereRepository;
    private FiliereMapper  filiereMapper;


    @Override
    public ResponseFiliereDTO addFiliere(RequestFiliereDTO requestFiliereDTO) {
            Filiere filiere = new Filiere();
        filiere = filiereMapper.dto_to_entity(requestFiliereDTO);
        Filiere saved = filiereRepository.save(filiere);


        return  filiereMapper.entity_to_dto(saved);
    }

    @Override
    public ResponseFiliereDTO updateFiliere( Long id, RequestFiliereDTO requestFiliereDTO) {
        Filiere new_filier=  filiereMapper.dto_to_entity(requestFiliereDTO);
        Filiere filiere1 =  filiereRepository.findById(id).orElseThrow();

        if(new_filier.getLibelle()!=null)   filiere1.setLibelle(new_filier.getLibelle());
        if(new_filier.getCode()!=null)  filiere1.setCode(new_filier.getCode());

        Filiere saved_fil = filiereRepository.save(filiere1);


        return filiereMapper.entity_to_dto(saved_fil);


    }

    @Override
    public void deleteFiliere( Long id) {
         filiereRepository.deleteById(id);

    }

    @Override
    public ResponseFiliereDTO getFiliereById(Long id) {
        return filiereMapper.entity_to_dto(filiereRepository.findById(id).orElseThrow());








    }

    @Override
    public List<ResponseFiliereDTO> getFilieres() {
        List<Filiere> filieres = filiereRepository.findAll();
        List<ResponseFiliereDTO> all_filieres = new ArrayList<>();
        for (Filiere filiere : filieres) {
            all_filieres.add(filiereMapper.entity_to_dto(filiere));
        }
return all_filieres;

    }



}

