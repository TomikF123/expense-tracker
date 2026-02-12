package com.tomas.expense_tracker.model

import jakarta.persistence.*
import org.springframework.context.annotation.Description
import java.util.UUID

@Entity
@Table(name = "expenses")
class Expense(
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    val id: UUID? = null,
    val amount: Float?,
    val description: String?
)

