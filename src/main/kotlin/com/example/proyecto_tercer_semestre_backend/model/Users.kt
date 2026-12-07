package com.example.proyecto_tercer_semestre_backend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
class Users {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(updatable = false)
    var id: Int? = null
    @Column(name = "id_project")
    var idProject: Int? = null
    var fullname: String? = null
    var email: String? = null
    var contact: String? = null
    var status: String? = "ACTIVE"
    @Column(name = "created_at", insertable = false, updatable = false)
    var createdAt: LocalDateTime? = null
}