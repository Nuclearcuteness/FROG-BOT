package p411v3;

import java.nio.ByteBuffer;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p362p3.C10608v;
import p388s3.InterfaceC10877b;

/* renamed from: v3.x */
/* loaded from: classes3.dex */
public final class C11532x implements InterfaceC10877b, AutoCloseable {

    /* renamed from: n */
    public static final String f49103n = C11481Q.f48776r;

    /* renamed from: m */
    public final C11481Q f49104m;

    public C11532x(C11481Q c11481q) {
        this.f49104m = c11481q;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f49104m.close();
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: f */
    public final void mo5934f(int i8, ByteBuffer byteBuffer, C10608v c10608v) {
        this.f49104m.mo5934f(i8, byteBuffer, c10608v);
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: w */
    public final int mo5935w(C4711s c4711s) {
        return this.f49104m.mo5935w(c4711s);
    }

    @Override // p388s3.InterfaceC10877b
    /* renamed from: y */
    public final void mo5936y(InterfaceC4666Q interfaceC4666Q) {
        this.f49104m.mo5936y(interfaceC4666Q);
    }
}
