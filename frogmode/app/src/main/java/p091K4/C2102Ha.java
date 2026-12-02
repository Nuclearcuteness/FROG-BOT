package p091K4;

import p003A2.C0052V;
import p136P7.AbstractC3596r;
import p136P7.C3588j;
import p136P7.InterfaceC3590l;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ha */
/* loaded from: classes3.dex */
public final class C2102Ha extends AbstractC3596r {

    /* renamed from: n */
    public long f7621n;

    /* renamed from: o */
    public final /* synthetic */ C2485j9 f7622o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2102Ha(C2485j9 c2485j9, InterfaceC3590l interfaceC3590l) {
        super(interfaceC3590l);
        this.f7622o = c2485j9;
    }

    @Override // p136P7.AbstractC3596r, p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        this.f7622o.getClass();
        long mo1177d = super.mo1177d(c3588j, Math.min(j8, 8388609 - this.f7621n));
        if (mo1177d > 0) {
            long j9 = this.f7621n + mo1177d;
            this.f7621n = j9;
            if (j9 > 8388608) {
                close();
                throw new C0052V();
            }
        }
        return mo1177d;
    }
}
