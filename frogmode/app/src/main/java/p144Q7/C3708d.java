package p144Q7;

import java.io.IOException;
import p136P7.AbstractC3596r;
import p136P7.C3588j;
import p136P7.InterfaceC3575K;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Q7.d */
/* loaded from: classes3.dex */
public final class C3708d extends AbstractC3596r {

    /* renamed from: n */
    public final long f13438n;

    /* renamed from: o */
    public final boolean f13439o;

    /* renamed from: p */
    public long f13440p;

    public C3708d(InterfaceC3575K interfaceC3575K, long j8, boolean z8) {
        super(interfaceC3575K);
        this.f13438n = j8;
        this.f13439o = z8;
    }

    @Override // p136P7.AbstractC3596r, p136P7.InterfaceC3575K
    /* renamed from: d */
    public final long mo1177d(C3588j c3588j, long j8) {
        AbstractC5444k.m9028h(c3588j, "sink");
        long j9 = this.f13440p;
        long j10 = this.f13438n;
        if (j9 > j10) {
            j8 = 0;
        } else if (this.f13439o) {
            long j11 = j10 - j9;
            if (j11 == 0) {
                return -1L;
            }
            j8 = Math.min(j8, j11);
        }
        long mo1177d = super.mo1177d(c3588j, j8);
        if (mo1177d != -1) {
            this.f13440p += mo1177d;
        }
        long j12 = this.f13440p;
        if ((j12 >= j10 || mo1177d != -1) && j12 <= j10) {
            return mo1177d;
        }
        if (mo1177d > 0 && j12 > j10) {
            long j13 = c3588j.f12991n - (j12 - j10);
            C3588j c3588j2 = new C3588j();
            c3588j2.m6656Y(c3588j);
            c3588j.mo1208x(c3588j2, j13);
            c3588j2.m6659b();
        }
        StringBuilder m8449t = AbstractC5147m.m8449t(j10, "expected ", " bytes but got ");
        m8449t.append(this.f13440p);
        throw new IOException(m8449t.toString());
    }
}
