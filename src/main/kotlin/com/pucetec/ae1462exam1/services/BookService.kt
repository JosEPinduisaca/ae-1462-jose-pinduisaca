package com.pucetec.ae1462exam1.services

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.entities.Book
import com.pucetec.ae1462exam1.repositories.BookRepository
import org.springframework.stereotype.Service

@Service
class BookService(private val bookRepository: BookRepository) {


    private fun formatText(text: String): String {
        return text.trim()
            .split("\\s+".toRegex())
            .filter { it.isNotEmpty() }
            .joinToString(" ") { word ->
                word.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            }
    }

   //aqui creo los libros
    fun createBook(request: BookRequest): BookResponse {

        val normalizedTitle = formatText(request.title)
        val normalizedAuthor = formatText(request.author)

        val bookEntity = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )
        val savedBook = bookRepository.save(bookEntity)

        val slug = normalizedTitle.lowercase().replace(" ", "-")
        val finalPrice = savedBook.priceUsd * 1.12

        return BookResponse(
            id = savedBook.id!!,
            title = savedBook.title,
            author = savedBook.author,
            slug = slug,
            priceUsd = savedBook.priceUsd,
            finalPrice = finalPrice
        )
    }

    // para listar los libros
    fun getAllBooks(): List<BookResponse> {

        val booksEntities = bookRepository.findAll()

        //  calculando slug e IVA correspondientes
        val responseList = booksEntities.map { book ->
            val slug = book.title.lowercase().replace(" ", "-")
            val finalPrice = book.priceUsd * 1.12

            BookResponse(
                id = book.id!!,
                title = book.title,
                author = book.author,
                slug = slug,
                priceUsd = book.priceUsd,
                finalPrice = finalPrice
            )
        }

        return responseList.sortedBy { it.title }
    }
}