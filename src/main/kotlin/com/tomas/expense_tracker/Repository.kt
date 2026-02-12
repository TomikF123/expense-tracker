package com.tomas.expense_tracker.repository
import com.tomas.expense_tracker.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UserRepository: JpaRepository<User, UUID>{
    fun findByUserName(userName: String): User?
}
