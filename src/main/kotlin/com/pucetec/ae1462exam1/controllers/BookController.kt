package com.pucetec.ae1462exam1.controllers

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.services.BookService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/books")
class BookController(private val bookService: BookService) {

    @PostMapping
    fun createBook(@RequestBody request: BookRequest): ResponseEntity<BookResponse> {
        val response = bookService.createBook(request)
        return ResponseEntity(response, HttpStatus.CREATED)
    }

    @GetMapping
    fun getAllBooks(): ResponseEntity<List<BookResponse>> {
        val response = bookService.getAllBooks()
        return ResponseEntity.ok(response)
    }
}