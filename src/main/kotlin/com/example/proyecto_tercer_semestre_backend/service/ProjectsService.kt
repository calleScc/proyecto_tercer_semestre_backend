package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class ProjectsService {
    @Autowired
    lateinit var projectRepository: ProjectRepository

    @Autowired
    lateinit var usersRepository: UsersRepository

    fun list(): List<Project> = projectRepository.findAll()

    fun getById(id: Int): Project =
        projectRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto con id $id no existe")
        }

    fun save(project: Project): Project {
        project.id = null
        return projectRepository.save(project)
    }

    // PUT: reemplaza todos los campos
    fun update(project: Project): Project {
        val existing = getById(requireId(project.id))
        existing.apply {
            title = project.title
            estimate = project.estimate
            description = project.description
            estimatedTime = project.estimatedTime
            workLevel = project.workLevel
            typeWork = project.typeWork
        }
        return projectRepository.save(existing)
    }

    // PATCH: solo los campos que lleguen
    fun updateData(project: Project): Project {
        val existing = getById(requireId(project.id))
        existing.apply {
            project.title?.let { title = it }
            project.estimate?.let { estimate = it }
            project.description?.let { description = it }
            project.estimatedTime?.let { estimatedTime = it }
            project.workLevel?.let { workLevel = it }
            project.typeWork?.let { typeWork = it }
        }
        return projectRepository.save(existing)
    }

    // Las skills se borran solas (ON DELETE CASCADE); con usuarios no se puede
    fun delete(id: Int) {
        getById(id)
        if (usersRepository.existsByIdProject(id)) {
            throw ResponseStatusException(
                HttpStatus.CONFLICT,
                "No se puede eliminar el proyecto: tiene usuarios asociados"
            )
        }
        projectRepository.deleteById(id)
    }

    private fun requireId(id: Int?): Int =
        id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")
}