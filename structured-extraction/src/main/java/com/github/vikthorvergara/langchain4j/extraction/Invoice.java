package com.github.vikthorvergara.langchain4j.extraction;

import dev.langchain4j.model.output.structured.Description;

import java.util.List;

public record Invoice(
    @Description("Invoice number or ID")
    String invoiceNumber,

    @Description("Invoice date in ISO format (YYYY-MM-DD)")
    String date,

    @Description("Name of the vendor or seller")
    String vendor,

    @Description("Name of the customer or buyer")
    String customer,

    @Description("List of line items")
    List<InvoiceItem> items,

    @Description("Subtotal before tax")
    Double subtotal,

    @Description("Tax amount")
    Double tax,

    @Description("Total amount due")
    Double total,

    @Description("Currency code (USD, EUR, etc)")
    String currency
) {}
