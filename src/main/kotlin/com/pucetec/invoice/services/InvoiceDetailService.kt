package com.pucetec.invoice.services

import com.pucetec.invoice.models.entities.InvoiceDetail
import com.pucetec.invoice.repositories.InvoiceDetailRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class InvoiceDetailService(
    private val invoiceDetailRepository: InvoiceDetailRepository
) {

    fun findAll(): List<InvoiceDetail> {
        return invoiceDetailRepository.findAll()
    }

    fun findById(id: Long): InvoiceDetail? {
        return invoiceDetailRepository.findByIdOrNull(id)
    }

    fun save(detail: InvoiceDetail): InvoiceDetail {
        return invoiceDetailRepository.save(detail)
    }
}
