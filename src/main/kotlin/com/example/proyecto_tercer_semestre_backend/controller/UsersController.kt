package com.example.proyecto_tercer_semestre_backend.controller

import com.example.proyecto_tercer_semestre_backend.model.Users
import com.example.proyecto_tercer_semestre_backend.service.UsersService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
@CrossOrigin(methods = [RequestMethod.GET, RequestMethod.POST, RequestMethod.PATCH, RequestMethod.PUT, RequestMethod.DELETE])
class UsersController {
    @Autowired
    lateinit var usersService: UsersService

    @GetMapping
    fun list(): List<Users> = usersService.list()

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int): ResponseEntity<Users> =
        ResponseEntity(usersService.getById(id), HttpStatus.OK)

    @PostMapping
    fun save(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity(usersService.save(users), HttpStatus.CREATED)

    @PutMapping
    fun update(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity(usersService.update(users), HttpStatus.OK)

    @PatchMapping
    fun updateData(@RequestBody users: Users): ResponseEntity<Users> =
        ResponseEntity(usersService.updateData(users), HttpStatus.OK)

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): ResponseEntity<Void> {
        usersService.delete(id)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }
}