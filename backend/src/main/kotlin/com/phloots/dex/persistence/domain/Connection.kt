package com.phloots.dex.persistence.domain

import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "connections")
data class Connection(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID? = null,

    @Column(nullable = false)
    val name: String,

    @Column(nullable = false)
    val url: String,

    @Column(nullable = true)
    val username: String? = null,

    @Column(nullable = true)
    val password: String? = null
)
