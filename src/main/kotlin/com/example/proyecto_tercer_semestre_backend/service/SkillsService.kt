package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.SkillsRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class SkillsService {
    @Autowired
    lateinit var skillsRepository: SkillsRepository

    @Autowired
    lateinit var projectRepository: ProjectRepository

    fun list(): List<Skills> = skillsRepository.findAll()

    fun getById(id: Int): Skills =
        skillsRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Skill con id $id no existe")
        }

    fun save(skills: Skills): Skills {
        skills.id = null
        checkProject(skills.idProject)
        checkDescription(skills.description)
        return skillsRepository.save(skills)
    }

    // PUT: reemplaza todos los campos
    fun update(skills: Skills): Skills {
        val existing = getById(requireId(skills.id))
        checkProject(skills.idProject)
        checkDescription(skills.description)
        existing.apply {
            idProject = skills.idProject
            description = skills.description
        }
        return skillsRepository.save(existing)
    }

    // PATCH: solo los campos que lleguen
    fun updateData(skills: Skills): Skills {
        val existing = getById(requireId(skills.id))
        skills.idProject?.let {
            checkProject(it)
            existing.idProject = it
        }
        skills.description?.let {
            checkDescription(it)
            existing.description = it
        }
        return skillsRepository.save(existing)
    }

    fun delete(id: Int) {
        getById(id)
        skillsRepository.deleteById(id)
    }

    private fun requireId(id: Int?): Int =
        id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")

    private fun checkProject(idProject: Int?) {
        if (idProject == null)
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "idProject es obligatorio")
        if (!projectRepository.existsById(idProject))
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto con id $idProject no existe")
    }

    private fun checkDescription(description: String?) {
        if (description.isNullOrBlank())
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "description es obligatoria")
    }
}