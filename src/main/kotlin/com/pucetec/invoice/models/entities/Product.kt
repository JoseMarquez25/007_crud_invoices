package com.pucetec.invoice.models.entities

import jakarta.persistence.*

@Entity
@Table(name = "products")
open class Product(

    var name: String = "",
    var price: Double = 0.0,

    @OneToMany(mappedBy = "product")
    var invoiceDetail: MutableList<InvoiceDetail> = mutableListOf()

) : BaseEntity()
