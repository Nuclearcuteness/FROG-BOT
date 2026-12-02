package p415w;

import p009B0.C0307x;
import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.AbstractC10331a;
import p350o0.C10336f;
import p359p0.AbstractC10543s;
import p377r0.C10740b;
import p377r0.C10746h;

/* renamed from: w.u */
/* loaded from: classes.dex */
public final class C11696u extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ boolean f49514n;

    /* renamed from: o */
    public final /* synthetic */ AbstractC10543s f49515o;

    /* renamed from: p */
    public final /* synthetic */ long f49516p;

    /* renamed from: q */
    public final /* synthetic */ float f49517q;

    /* renamed from: r */
    public final /* synthetic */ float f49518r;

    /* renamed from: s */
    public final /* synthetic */ long f49519s;

    /* renamed from: t */
    public final /* synthetic */ long f49520t;

    /* renamed from: u */
    public final /* synthetic */ C10746h f49521u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11696u(boolean z8, AbstractC10543s abstractC10543s, long j8, float f8, float f9, long j9, long j10, C10746h c10746h) {
        super(1);
        this.f49514n = z8;
        this.f49515o = abstractC10543s;
        this.f49516p = j8;
        this.f49517q = f8;
        this.f49518r = f9;
        this.f49519s = j9;
        this.f49520t = j10;
        this.f49521u = c10746h;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C1353I c1353i = (C1353I) obj;
        c1353i.m2900a();
        if (this.f49514n) {
            AbstractC10303E.m16459m(c1353i, this.f49515o, 0L, 0L, this.f49516p, null, 246);
        } else {
            long j8 = this.f49516p;
            float m16523b = AbstractC10331a.m16523b(j8);
            float f8 = this.f49517q;
            if (m16523b < f8) {
                float f9 = this.f49518r;
                C10740b c10740b = c1353i.f4678m;
                float m16555e = C10336f.m16555e(c10740b.f45701n.m11270B());
                float f10 = this.f49518r;
                float f11 = m16555e - f10;
                float m16552b = C10336f.m16552b(c10740b.f45701n.m11270B()) - f10;
                AbstractC10543s abstractC10543s = this.f49515o;
                long j9 = this.f49516p;
                C6491A c6491a = c10740b.f45701n;
                long m11270B = c6491a.m11270B();
                c6491a.m11306w().mo17011m();
                try {
                    ((C0307x) c6491a.f26214n).m739r(f9, f9, f11, m16552b, 0);
                    AbstractC10303E.m16459m(c1353i, abstractC10543s, 0L, 0L, j9, null, 246);
                } finally {
                    AbstractC10303E.m16438B(c6491a, m11270B);
                }
            } else {
                AbstractC10303E.m16459m(c1353i, this.f49515o, this.f49519s, this.f49520t, AbstractC10102f.m16033A0(f8, j8), this.f49521u, 208);
            }
        }
        return C0900B.f3255a;
    }
}
