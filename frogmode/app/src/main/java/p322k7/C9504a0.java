package p322k7;

import p093K6.InterfaceC2717d;
import p293h7.C7691l;
import p331l7.AbstractC10070b;
import p331l7.AbstractC10072d;

/* renamed from: k7.a0 */
/* loaded from: classes.dex */
public final class C9504a0 extends AbstractC10072d {

    /* renamed from: a */
    public long f40091a;

    /* renamed from: b */
    public C7691l f40092b;

    @Override // p331l7.AbstractC10072d
    /* renamed from: a */
    public final boolean mo15763a(AbstractC10070b abstractC10070b) {
        C9501Y c9501y = (C9501Y) abstractC10070b;
        if (this.f40091a >= 0) {
            return false;
        }
        long j8 = c9501y.f40080u;
        if (j8 < c9501y.f40081v) {
            c9501y.f40081v = j8;
        }
        this.f40091a = j8;
        return true;
    }

    @Override // p331l7.AbstractC10072d
    /* renamed from: b */
    public final InterfaceC2717d[] mo15764b(AbstractC10070b abstractC10070b) {
        long j8 = this.f40091a;
        this.f40091a = -1L;
        this.f40092b = null;
        return ((C9501Y) abstractC10070b).m15746w(j8);
    }
}
