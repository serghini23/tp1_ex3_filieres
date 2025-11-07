package net.serghini.tpex3.services;

import net.serghini.tpex3.dtos.RequestFiliereDTO;
import net.serghini.tpex3.dtos.ResponseFiliereDTO;

import java.util.List;

public interface FiliereService {
    public ResponseFiliereDTO addFiliere(RequestFiliereDTO  requestFiliereDTO);
    public ResponseFiliereDTO updateFiliere( Long id , RequestFiliereDTO requestFiliereDTO);
    public void deleteFiliere(Long id);
    public ResponseFiliereDTO getFiliereById(Long id);
    public List<ResponseFiliereDTO> getFilieres();

}
