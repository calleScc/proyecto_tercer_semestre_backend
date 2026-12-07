package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Project
import com.example.proyecto_tercer_semestre_backend.service.ProjectsService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/project")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class ProjectsController {
    @Autowired
    lateinit var projectsService: ProjectsService

    @GetMapping
    fun list(): List<Project> = projectsService.list()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int): ResponseEntity<Project> =
        ResponseEntity(projectsService.getById(id), HttpStatus.OK)

    @PostMapping
    fun save(@RequestBody projects: Project): ResponseEntity<Project> =
        ResponseEntity(projectsService.save(projects), HttpStatus.CREATED)

    @PutMapping
    fun update(@RequestBody projects: Project): ResponseEntity<Project> =
        ResponseEntity(projectsService.update(projects), HttpStatus.OK)

    @PatchMapping
    fun updateData(@RequestBody projects: Project): ResponseEntity<Project> =
        ResponseEntity(projectsService.updateData(projects), HttpStatus.OK)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntity<Void> {
        projectsService.delete(id)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }
}