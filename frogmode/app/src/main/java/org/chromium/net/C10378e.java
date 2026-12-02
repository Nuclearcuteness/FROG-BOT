package org.chromium.net;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: org.chromium.net.e */
/* loaded from: classes3.dex */
public final class C10378e extends UploadDataProvider {

    /* renamed from: m */
    public volatile FileChannel f44272m;

    /* renamed from: n */
    public final InterfaceC10377d f44273n;

    /* renamed from: o */
    public final Object f44274o = new Object();

    public C10378e(InterfaceC10377d interfaceC10377d) {
        this.f44273n = interfaceC10377d;
    }

    /* renamed from: b */
    public final FileChannel m16641b() {
        if (this.f44272m == null) {
            synchronized (this.f44274o) {
                try {
                    if (this.f44272m == null) {
                        this.f44272m = this.f44273n.mo8655B();
                    }
                } finally {
                }
            }
        }
        return this.f44272m;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileChannel fileChannel = this.f44272m;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return m16641b().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }
        FileChannel m16641b = m16641b();
        int i8 = 0;
        while (i8 == 0) {
            int read = m16641b.read(byteBuffer);
            if (read == -1) {
                break;
            } else {
                i8 += read;
            }
        }
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        m16641b().position(0L);
        uploadDataSink.onRewindSucceeded();
    }
}
