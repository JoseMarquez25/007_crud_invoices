package com.pucetec.invoice.controllers

import com.pucetec.invoice.models.entities.InvoiceDetail
import com.pucetec.invoice.services.InvoiceDetailService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping(value = ["/invoices/details"])
class InvoiceDetailController(
    private val invoiceDetailService: InvoiceDetailService
) {

    @GetMapping
    fun findAll(): List<InvoiceDetail> {
        return invoiceDetailService.findAll()
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): InvoiceDetail? {
        return invoiceDetailService.findById(id)
    }

    @PostMapping
    fun save(@RequestBody detail: InvoiceDetail): InvoiceDetail {
        return invoiceDetailService.save(detail)
    }
}
