package com.github.vikthorvergara.langchain4j.extraction;

import dev.langchain4j.model.output.structured.Description;

public record Address(
    @Description("Street address including number")
    String street,

    @Description("City name")
    String city,

    @Description("State or region")
    String state,

    @Description("Postal or ZIP code")
    String postalCode,

    @Description("Country name")
    String country
) {}
