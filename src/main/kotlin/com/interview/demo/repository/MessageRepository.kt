package com.interview.demo.repository

import com.interview.demo.model.Message
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface MessageRepository : JpaRepository<Message, Long> {
    fun findByMessageId(messageId: String): Message?
    fun findAllByOrderByTimestampDesc(): List<Message>
}