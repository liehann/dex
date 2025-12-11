package com.phloots.dex.persistence.repo

import com.phloots.dex.persistence.domain.Connection
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ConnectionRepo : JpaRepository<Connection, UUID>
