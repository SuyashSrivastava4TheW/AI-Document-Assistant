
package com.example.demo.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EmbeddingConverterTest {

    @Test
    void shouldConvertEmbeddingToBytesAndBack() {

        EmbeddingConverter converter = new EmbeddingConverter();

        float[] original = {
                0.124f,
                -0.532f,
                0.891f,
                0.456f
        };

        byte[] bytes = converter.toBytes(original);

        float[] converted = converter.toFloats(bytes);

        assertEquals(16, bytes.length);

        assertArrayEquals(original, converted);
    }
}
