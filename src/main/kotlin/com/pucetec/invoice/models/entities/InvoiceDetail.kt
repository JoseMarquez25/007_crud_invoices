package com.pucetec.invoice.models.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "invoice_details")
data class InvoiceDetail (

    @Column(name = "total_price")
    val totalPrice: Double = 0.0,

    @ManyToOne
    @JoinColumn(name = "product_id")
    val product: Product? = null,

    @ManyToOne
    @JoinColumn(name = "invoice_id")
    val invoice: Invoice? = null,
): BaseEntity()
