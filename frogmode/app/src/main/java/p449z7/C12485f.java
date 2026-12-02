package p449z7;

import p009B0.C0309z;
import p025C7.C0471c;
import p136P7.AbstractC3595q;
import p136P7.InterfaceC3573I;

/* renamed from: z7.f */
/* loaded from: classes.dex */
public final class C12485f extends AbstractC3595q {

    /* renamed from: n */
    public final /* synthetic */ C12486g f52652n;

    /* renamed from: o */
    public final /* synthetic */ C0309z f52653o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12485f(C12486g c12486g, C0309z c0309z, InterfaceC3573I interfaceC3573I) {
        super(interfaceC3573I);
        this.f52652n = c12486g;
        this.f52653o = c0309z;
    }

    @Override // p136P7.AbstractC3595q, p136P7.InterfaceC3573I, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C12486g c12486g = this.f52652n;
        C0309z c0309z = this.f52653o;
        synchronized (c12486g) {
            if (c0309z.f1002a) {
                return;
            }
            c0309z.f1002a = true;
            super.close();
            ((C0471c) this.f52653o.f1003b).m1180b();
        }
    }
}
