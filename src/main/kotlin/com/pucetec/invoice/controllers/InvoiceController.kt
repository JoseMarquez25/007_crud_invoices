package com.pucetec.invoice.controllers

import com.pucetec.invoice.models.entities.Invoice
import com.pucetec.invoice.services.InvoiceService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/invoices")
class InvoiceController(
    private val invoiceService: InvoiceService
) {

    @GetMapping
    fun findAll(): ResponseEntity<List<Invoice>> {
        return ResponseEntity.ok(invoiceService.findAll())
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): ResponseEntity<Invoice> {
        return ResponseEntity.ok(invoiceService.findById(id))
    }

    @PostMapping
    fun save(@RequestBody invoice: Invoice): ResponseEntity<Invoice> {
        val saved = invoiceService.save(invoice)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody updatedInvoice: Invoice
    ): ResponseEntity<Invoice> {
        val updated = invoiceService.update(id, updatedInvoice)
        return ResponseEntity.ok(updated)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Map<String, String>> {
        invoiceService.delete(id)
        return ResponseEntity.ok(
            mapOf("message" to "Invoice with ID $id deleted successfully")
        )
    }
}
