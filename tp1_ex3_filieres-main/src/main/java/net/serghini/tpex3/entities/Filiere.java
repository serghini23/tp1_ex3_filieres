package net.serghini.tpex3.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class Filiere {
    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long idFiliere;
    private String code;
    private String libelle;


}
