package com.ywcheong.demo.springboot4.board

import org.springframework.data.repository.findByIdOrNull
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/board")
class BoardAPI(
    private val boardRepository: BoardRepository,
) {
    @GetMapping("/{id}")
    fun readBoard(@PathVariable("id") id: Long): ReadResponse? {
        return boardRepository.findByIdOrNull(id)?.let {
            ReadResponse(
                title = it.title, content = it.content
            )
        }
    }

    data class ReadResponse(
        val title: String,
        val content: String,
    )

    @PostMapping
    fun createBoard(@RequestBody request: CreateRequest): CreateResponse {
        val savedBoardEntity = boardRepository.save(
            BoardEntity(
                title = request.title, content = request.content
            )
        )

        return CreateResponse(
            id = savedBoardEntity.id
        )
    }

    data class CreateRequest(
        val title: String,
        val content: String,
    )

    data class CreateResponse(
        val id: Long,
    )
}