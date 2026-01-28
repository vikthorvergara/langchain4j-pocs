package com.github.vikthorvergara.langchain4j.extraction;

import dev.langchain4j.model.output.structured.Description;

public record Person(
    @Description("Full name of the person")
    String name,

    @Description("Email address")
    String email,

    @Description("Phone number in any format")
    String phone,

    @Description("Physical address")
    Address address,

    @Description("Age in years, null if not mentioned")
    Integer age,

    @Description("Job title or occupation")
    String occupation
) {}
