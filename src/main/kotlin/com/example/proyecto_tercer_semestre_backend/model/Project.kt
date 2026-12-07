package com.example.proyecto_tercer_semestre_backend.model

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDate
import java.time.LocalDateTime

@Entity
@Table(name = "projects")
class Project {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(updatable = false)
    var id: Int? = null
    var title: String? = null
    var estimate: BigDecimal? = null
    var description: String? = null
    @Column(name = "estimated_time")
    var estimatedTime: LocalDate? = null
    @Column(name = "work_level")
    var workLevel: String? = null
    @Column(name = "type_work")
    var typeWork: String? = null
    @Column(name = "created_at", insertable = false, updatable = false)
    var createdAt: LocalDateTime? = null
}