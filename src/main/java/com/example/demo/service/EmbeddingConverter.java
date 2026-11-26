
package com.example.demo.service;

import org.springframework.stereotype.Component;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@Component
public class EmbeddingConverter {

    public byte[] toBytes(float[] embedding) {

        ByteBuffer buffer = ByteBuffer.allocate(embedding.length * Float.BYTES)
                .order(ByteOrder.BIG_ENDIAN);

        for (float value : embedding) {
            buffer.putFloat(value);
        }

        return buffer.array();
    }

    public float[] toFloats(byte[] bytes) {

        ByteBuffer buffer = ByteBuffer.wrap(bytes)
                .order(ByteOrder.BIG_ENDIAN);

        float[] embedding = new float[bytes.length / Float.BYTES];//float.bytes = 4

        for (int i = 0; i < embedding.length; i++) {
            embedding[i] = buffer.getFloat();
        }

        return embedding;
    }
}
