package com.example.proyecto_tercer_semestre_backend.service

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.repository.ProjectRepository
import com.example.proyecto_tercer_semestre_backend.repository.UsersRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class UsersService {
    @Autowired
    lateinit var usersRepository: UsersRepository

    @Autowired
    lateinit var projectRepository: ProjectRepository

    fun list(): List<Users> = usersRepository.findAll()

    fun getById(id: Int): Users =
        usersRepository.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario con id $id no existe")
        }

    fun save(users: Users): Users {
        users.id = null
        checkProject(users.idProject)
        checkFullname(users.fullname)
        checkEmail(users.email, null)
        return usersRepository.save(users)
    }

    // PUT: reemplaza todos los campos
    fun update(users: Users): Users {
        val existing = getById(requireId(users.id))
        checkProject(users.idProject)
        checkFullname(users.fullname)
        checkEmail(users.email, existing.id)
        existing.apply {
            idProject = users.idProject
            fullname = users.fullname
            email = users.email
            contact = users.contact
            status = users.status ?: "ACTIVE"
        }
        return usersRepository.save(existing)
    }

    // PATCH: solo los campos que lleguen
    fun updateData(users: Users): Users {
        val existing = getById(requireId(users.id))
        users.idProject?.let {
            checkProject(it)
            existing.idProject = it
        }
        users.fullname?.let {
            checkFullname(it)
            existing.fullname = it
        }
        users.email?.let {
            checkEmail(it, existing.id)
            existing.email = it
        }
        users.contact?.let { existing.contact = it }
        users.status?.let { existing.status = it }
        return usersRepository.save(existing)
    }

    fun delete(id: Int) {
        getById(id)
        usersRepository.deleteById(id)
    }

    private fun requireId(id: Int?): Int =
        id ?: throw ResponseStatusException(HttpStatus.BAD_REQUEST, "El id es obligatorio")

    private fun checkProject(idProject: Int?) {
        if (idProject == null)
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "idProject es obligatorio")
        if (!projectRepository.existsById(idProject))
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Proyecto con id $idProject no existe")
    }

    private fun checkFullname(fullname: String?) {
        if (fullname.isNullOrBlank())
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "fullname es obligatorio")
    }

    private fun checkEmail(email: String?, currentId: Int?) {
        if (email.isNullOrBlank())
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "email es obligatorio")
        val other = usersRepository.findByEmail(email)
        if (other != null && other.id != currentId)
            throw ResponseStatusException(HttpStatus.CONFLICT, "El email ya está registrado")
    }
}