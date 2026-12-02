package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p359p0.InterfaceC10521b0;
import p407v.C11347N;
import p415w.C11633D0;

/* renamed from: T.j */
/* loaded from: classes3.dex */
public final class C4374j extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16807n = 0;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f16808o;

    /* renamed from: p */
    public final /* synthetic */ C11347N f16809p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f16810q;

    /* renamed from: r */
    public final /* synthetic */ C11633D0 f16811r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC10521b0 f16812s;

    /* renamed from: t */
    public final /* synthetic */ long f16813t;

    /* renamed from: u */
    public final /* synthetic */ float f16814u;

    /* renamed from: v */
    public final /* synthetic */ float f16815v;

    /* renamed from: w */
    public final /* synthetic */ C6928a f16816w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4374j(InterfaceC7738q interfaceC7738q, C11347N c11347n, InterfaceC5122Z interfaceC5122Z, C11633D0 c11633d0, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, float f9, C6928a c6928a) {
        super(2);
        this.f16808o = interfaceC7738q;
        this.f16809p = c11347n;
        this.f16810q = interfaceC5122Z;
        this.f16811r = c11633d0;
        this.f16812s = interfaceC10521b0;
        this.f16813t = j8;
        this.f16814u = f8;
        this.f16815v = f9;
        this.f16816w = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f16807n) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4274M0.m7416a(this.f16808o, this.f16809p, this.f16810q, this.f16811r, this.f16812s, this.f16813t, this.f16814u, this.f16815v, this.f16816w, c5155q, 384);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(385);
                C6928a c6928a = this.f16816w;
                C11347N c11347n = this.f16809p;
                float f8 = this.f16814u;
                float f9 = this.f16815v;
                AbstractC4274M0.m7416a(this.f16808o, c11347n, this.f16810q, this.f16811r, this.f16812s, this.f16813t, f8, f9, c6928a, (C5155q) obj, m8587h0);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4374j(InterfaceC7738q interfaceC7738q, C11347N c11347n, InterfaceC5122Z interfaceC5122Z, C11633D0 c11633d0, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, float f9, C6928a c6928a, int i8) {
        super(2);
        this.f16808o = interfaceC7738q;
        this.f16809p = c11347n;
        this.f16810q = interfaceC5122Z;
        this.f16811r = c11633d0;
        this.f16812s = interfaceC10521b0;
        this.f16813t = j8;
        this.f16814u = f8;
        this.f16815v = f9;
        this.f16816w = c6928a;
    }
}
