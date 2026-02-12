package com.tomas.expense_tracker.service
import com.tomas.expense_tracker.model.User
import com.tomas.expense_tracker.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(val userRepository: UserRepository) {

    fun findByUsername(userName: String): User? {
        return userRepository.findByUserName(userName)
    }
}