package com.phloots.dex.apiserver.api.controller

import com.phloots.dex.persistence.domain.User
import com.phloots.dex.persistence.repo.UserRepo
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException
import java.util.UUID

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userRepo: UserRepo
) {

    @GetMapping
    fun listUsers(): List<User> {
        return userRepo.findAll()
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: UUID): User {
        return userRepo.findById(id).orElseThrow {
            ResponseStatusException(HttpStatus.NOT_FOUND, "User not found")
        }
    }

    @PostMapping
    fun createUser(@RequestBody user: User): User {
        return userRepo.save(user)
    }

    @DeleteMapping("/{id}")
    fun deleteUser(@PathVariable id: UUID) {
        userRepo.deleteById(id)
    }
}
