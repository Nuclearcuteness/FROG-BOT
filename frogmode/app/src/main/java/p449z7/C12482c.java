package p449z7;

import p136P7.AbstractC3596r;
import p136P7.InterfaceC3575K;

/* renamed from: z7.c */
/* loaded from: classes3.dex */
public final class C12482c extends AbstractC3596r {

    /* renamed from: n */
    public final /* synthetic */ C12483d f52635n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12482c(InterfaceC3575K interfaceC3575K, C12483d c12483d) {
        super(interfaceC3575K);
        this.f52635n = c12483d;
    }

    @Override // p136P7.AbstractC3596r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f52635n.f52636m.close();
        super.close();
    }
}
