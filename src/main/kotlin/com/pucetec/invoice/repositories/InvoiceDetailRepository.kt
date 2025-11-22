package com.pucetec.invoice.repositories

import com.pucetec.invoice.models.entities.Invoice
import com.pucetec.invoice.models.entities.InvoiceDetail
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface InvoiceDetailRepository: JpaRepository<InvoiceDetail, Long> {
}
