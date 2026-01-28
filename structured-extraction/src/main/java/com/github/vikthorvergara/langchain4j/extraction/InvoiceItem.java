package com.github.vikthorvergara.langchain4j.extraction;

import dev.langchain4j.model.output.structured.Description;

public record InvoiceItem(
    @Description("Item description or name")
    String description,

    @Description("Quantity of items")
    Integer quantity,

    @Description("Unit price per item")
    Double unitPrice,

    @Description("Total price for this line (quantity * unit price)")
    Double lineTotal
) {}
