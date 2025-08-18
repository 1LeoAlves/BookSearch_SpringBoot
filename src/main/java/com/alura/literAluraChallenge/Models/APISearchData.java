package com.alura.literAluraChallenge.Models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record APISearchData(
        @JsonAlias("count") Integer count,
        @JsonAlias("results") List<BookData> results
) {}

