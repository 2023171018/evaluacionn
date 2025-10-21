package com.msa.msa.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "entitya")
@Data
public class EntityA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_entitya")
    private Integer idEntityA;

    @Column(name = "nombre")
    private String nombre;
}