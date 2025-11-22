package com.pucetec.invoice.services

import com.pucetec.invoice.exceptions.EntityNotFoundException
import com.pucetec.invoice.models.entities.Invoice
import com.pucetec.invoice.models.entities.Product
import com.pucetec.invoice.repositories.InvoiceRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class InvoiceService(
    private val invoiceRepository: InvoiceRepository
) {

    fun findAll(): List<Invoice> =
        invoiceRepository.findAll()

    fun findById(id: Long): Invoice =
        invoiceRepository.findByIdOrNull(id)
            ?: throw EntityNotFoundException("Invoice with ID $id not found")

    private fun validateInvoice(invoice: Invoice) {
        if (invoice.clientId.isBlank())
            throw IllegalArgumentException("Client ID cannot be empty")

        if (invoice.clientName.isBlank())
            throw IllegalArgumentException("Client name cannot be empty")

        if (invoice.totalBeforeTaxes < 0 || invoice.taxes < 0 || invoice.totalAfterTaxes < 0)
            throw IllegalArgumentException("Totals cannot be negative")
    }


    fun save(invoice: Invoice): Invoice {
        validateInvoice(invoice)
        return invoiceRepository.save (invoice)
    }

    fun update(id: Long, updatedInvoice: Invoice): Invoice {
        validateInvoice(updatedInvoice)
        val existing = findById(id)

        val invoiceToSave = existing.copy(
            clientId = updatedInvoice.clientId,
            clientName = updatedInvoice.clientName,
            totalBeforeTaxes = updatedInvoice.totalBeforeTaxes,
            taxes = updatedInvoice.taxes,
            totalAfterTaxes = updatedInvoice.totalAfterTaxes,
            invoiceDetail = updatedInvoice.invoiceDetail
        )

        return invoiceRepository.save(invoiceToSave)
    }

    fun delete(id: Long) {
        val existing = findById(id)
        try {
            invoiceRepository.delete(existing)
        } catch (ex: Exception) {
            throw IllegalStateException("Cannot delete invoice with ID $id. It may have dependent records.")
        }
    }



}
