//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package org.elasticsearch.client;

import org.apache.http.HttpResponse;
import org.apache.http.nio.protocol.HttpAsyncResponseConsumer;

/**
 * 解决es查询数据出现buffer limit超过大小的问题(修改bufferlimitbytes值)
 */
public interface HttpAsyncResponseConsumerFactory {
    HttpAsyncResponseConsumerFactory DEFAULT = new HeapBufferedResponseConsumerFactory(209715200);

    HttpAsyncResponseConsumer<HttpResponse> createHttpAsyncResponseConsumer();

    public static class HeapBufferedResponseConsumerFactory implements HttpAsyncResponseConsumerFactory {
        static final int DEFAULT_BUFFER_LIMIT = 104857600;
        private final int bufferLimit;

        public HeapBufferedResponseConsumerFactory(int bufferLimitBytes) {
            this.bufferLimit = bufferLimitBytes;
        }

        @Override
        public HttpAsyncResponseConsumer<HttpResponse> createHttpAsyncResponseConsumer() {
            return new HeapBufferedAsyncResponseConsumer(this.bufferLimit);
        }
    }
}
