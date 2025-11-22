package com.pucetec.invoice.services

import com.pucetec.invoice.exceptions.EntityNotFoundException
import com.pucetec.invoice.models.entities.Product
import com.pucetec.invoice.repositories.productRepository
import org.slf4j.LoggerFactory
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service



@Service
class ProductService (
    private val productRepository: productRepository
) {
    companion object {
        var logger = LoggerFactory.getLogger(ProductService::class.java)
    }

    fun findAll(): List<Product> {
        return productRepository.findAll()
    }


    fun findById(id: Long): Product {
        val product = productRepository.findByIdOrNull(id)
        if (product == null) {
            logger.warn("Product with ID $id not found")
            throw EntityNotFoundException("Product: $id not found")
        } else {
            logger.info("Product with ID $id not found")
            return product
        }
    }

    fun save(product: Product): Product {
        return productRepository.save(product)
    }
}