package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Skills
import com.example.proyecto_tercer_semestre_backend.service.SkillsService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/skills")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class SkillsController {
    @Autowired
    lateinit var skillsService: SkillsService

    @GetMapping
    fun list(): List<Skills> = skillsService.list()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int): ResponseEntity<Skills> =
        ResponseEntity(skillsService.getById(id), HttpStatus.OK)

    @PostMapping
    fun save(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity(skillsService.save(skills), HttpStatus.CREATED)

    @PutMapping
    fun update(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity(skillsService.update(skills), HttpStatus.OK)

    @PatchMapping
    fun updateData(@RequestBody skills: Skills): ResponseEntity<Skills> =
        ResponseEntity(skillsService.updateData(skills), HttpStatus.OK)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntity<Void> {
        skillsService.delete(id)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }
}