package com.pucetec.invoice.repositories

import com.pucetec.invoice.models.entities.Invoice
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface InvoiceRepository: JpaRepository<Invoice, Long> {
}
