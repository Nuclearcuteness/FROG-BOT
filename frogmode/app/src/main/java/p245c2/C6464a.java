package p245c2;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* renamed from: c2.a */
/* loaded from: classes3.dex */
public final class C6464a extends UploadDataProvider {

    /* renamed from: m */
    public final byte[] f26008m;

    /* renamed from: n */
    public int f26009n;

    public C6464a(byte[] bArr) {
        this.f26008m = bArr;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        return this.f26008m.length;
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = this.f26008m;
        int min = Math.min(remaining, bArr.length - this.f26009n);
        byteBuffer.put(bArr, this.f26009n, min);
        this.f26009n += min;
        uploadDataSink.onReadSucceeded(false);
    }

    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        this.f26009n = 0;
        uploadDataSink.onRewindSucceeded();
    }
}
