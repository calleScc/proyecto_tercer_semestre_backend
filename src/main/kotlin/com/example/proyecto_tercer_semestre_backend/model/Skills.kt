package com.example.proyecto_tercer_semestre_backend.model

import jakarta.persistence.*

@Entity
@Table(name = "skills")
class Skills {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(updatable = false)
    var id: Int? = null
    @Column(name = "id_project")
    var idProject: Int? = null
    var description: String? = null
}