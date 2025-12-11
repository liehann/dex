package com.phloots.dex.persistence.repo

import com.phloots.dex.persistence.domain.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UserRepo : JpaRepository<User, UUID> {
    fun findByEmail(email: String): User?
}
