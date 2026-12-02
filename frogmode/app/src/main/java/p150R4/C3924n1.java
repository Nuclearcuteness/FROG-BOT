package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.n1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3924n1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14353m = 1;

    /* renamed from: n */
    public final /* synthetic */ long f14354n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f14355o;

    /* renamed from: p */
    public final /* synthetic */ Number f14356p;

    public /* synthetic */ C3924n1(long j8, Integer num, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14354n = j8;
        this.f14356p = num;
        this.f14355o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14353m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC7738q interfaceC7738q = this.f14355o;
                long j8 = this.f14354n;
                AbstractC3780G1.m7000P((Float) this.f14356p, interfaceC7738q, j8, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                Integer num = (Integer) this.f14356p;
                InterfaceC7738q interfaceC7738q2 = this.f14355o;
                AbstractC3780G1.m6989E(this.f14354n, num, interfaceC7738q2, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3924n1(Float f8, InterfaceC7738q interfaceC7738q, long j8, int i8) {
        this.f14356p = f8;
        this.f14355o = interfaceC7738q;
        this.f14354n = j8;
    }
}
