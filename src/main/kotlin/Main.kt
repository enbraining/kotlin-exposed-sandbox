package net.bricn

import org.jetbrains.exposed.v1.jdbc.Database
import org.jetbrains.exposed.v1.jdbc.SchemaUtils
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.jetbrains.exposed.v1.jdbc.transactions.transaction

fun main() {
	Database.connect("jdbc:h2:mem:test", driver = "org.h2.Driver")

	transaction {
		SchemaUtils.create(Tasks)

		Tasks.insert {
			it[title] = "Learn Exposed"
			it[description] = "Go through the Get started with Exposed tutorial"
		} get Tasks.id

		Tasks.insert {
			it[title] = "Read The Hobbit"
			it[description] = "Read the first two chapters of The Hobbit"
			it[isCompleted] = true
		} get Tasks.id

		Tasks.selectAll().toList().map {
			println(it[Tasks.title])
		}
	}
}