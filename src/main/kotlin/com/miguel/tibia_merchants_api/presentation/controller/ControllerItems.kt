package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.domain.usecase.UseCaseItems
import com.miguel.tibia_merchants_api.presentation.error.BadRequestException
import com.miguel.tibia_merchants_api.presentation.error.orBadRequest
import com.miguel.tibia_merchants_api.presentation.model.Response
import com.miguel.tibia_merchants_api.presentation.model.request.BodyItems
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ControllerItems(private val useCaseItems: UseCaseItems) {

    @GetMapping("/items")
    suspend fun items(): ResponseEntity<Response> {
        val items = useCaseItems.items().orBadRequest("Error getting catalog list")
        return ResponseEntity.ok(Response(200, items))
    }

    @PostMapping("/items/type/")
    suspend fun item(@RequestBody bodyItems: BodyItems): ResponseEntity<Response> {
        val title = bodyItems.title
        val name = bodyItems.name
        if (title == null || name == null) throw BadRequestException("Error send data: ")
        val items = useCaseItems.type(title, name).orBadRequest("Error getting $name list")
        return ResponseEntity.ok(Response(200, items))
    }

    @GetMapping("/item/{name}")
    suspend fun item(@PathVariable name: String): ResponseEntity<Response> {
        val item = useCaseItems.item(name).orBadRequest("Error getting $name information")
        return ResponseEntity.ok(Response(200, item))
    }
}
