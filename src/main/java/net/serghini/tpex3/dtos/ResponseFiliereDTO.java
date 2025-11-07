package net.serghini.tpex3.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ResponseFiliereDTO {
    private Long idFiliere;
    private String code;
    private String libelle;
}
