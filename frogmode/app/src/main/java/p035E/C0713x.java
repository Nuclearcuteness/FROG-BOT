package p035E;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5445l;
import p244c1.C6454i;
import p349o.AbstractC10303E;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: E.x */
/* loaded from: classes3.dex */
public final class C0713x extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f2495n = 1;

    /* renamed from: o */
    public final /* synthetic */ long f2496o;

    /* renamed from: p */
    public final /* synthetic */ Object f2497p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0713x(long j8, InterfaceC5113U0 interfaceC5113U0) {
        super(1);
        this.f2496o = j8;
        this.f2497p = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f2497p;
        switch (this.f2495n) {
            case 0:
                long m11109c = C6454i.m11109c(((C6454i) ((C11363c) obj).m18567d()).f25992a, this.f2496o);
                int i8 = C0647D.f2291r;
                C0647D c0647d = (C0647D) obj2;
                c0647d.m1514e(m11109c);
                c0647d.f2294c.mo15a();
                break;
            default:
                AbstractC10303E.m16458l((InterfaceC10742d) obj, this.f2496o, 0L, 0L, AbstractC3487a.m6300D(((Number) ((InterfaceC5113U0) obj2).getValue()).floatValue(), 0.0f, 1.0f), null, 0, 118);
                break;
        }
        return c0900b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0713x(C0647D c0647d, long j8) {
        super(1);
        this.f2497p = c0647d;
        this.f2496o = j8;
    }
}
