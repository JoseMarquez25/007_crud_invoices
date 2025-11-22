package com.pucetec.invoice.repositories

import com.pucetec.invoice.models.entities.Invoice
import com.pucetec.invoice.models.entities.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface productRepository: JpaRepository<Product, Long> {
}
