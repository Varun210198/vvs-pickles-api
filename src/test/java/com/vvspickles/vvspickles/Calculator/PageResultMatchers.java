package com.vvspickles.vvspickles.Calculator;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.MvcResult;

public class PageResultMatchers {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static <T> ResultMatcher pageEquals(PageImpl<T> expected) {
        return (MvcResult result) -> {
            String json = result.getResponse().getContentAsString();

            // Deserialize response into PageImpl-like object
            PageImpl<T> actual = objectMapper
                    .readerFor(objectMapper.getTypeFactory()
                            .constructParametricType(PageImpl.class, expected.getContent().get(0).getClass()))
                    .readValue(json);

            if (!expected.equals(actual)) {
                throw new AssertionError("Expected: " + expected + " but was: " + actual);
            }
        };
    }
}

