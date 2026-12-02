package p112N;

import p009B0.C0307x;
import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p247c4.C6491A;
import p349o.AbstractC10303E;
import p359p0.C10532h;
import p359p0.C10539o;
import p377r0.C10740b;

/* renamed from: N.g */
/* loaded from: classes3.dex */
public final class C3133g extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f11227n;

    /* renamed from: o */
    public final /* synthetic */ boolean f11228o;

    /* renamed from: p */
    public final /* synthetic */ C10532h f11229p;

    /* renamed from: q */
    public final /* synthetic */ C10539o f11230q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3133g(InterfaceC5040a interfaceC5040a, boolean z8, C10532h c10532h, C10539o c10539o) {
        super(1);
        this.f11227n = interfaceC5040a;
        this.f11228o = z8;
        this.f11229p = c10532h;
        this.f11230q = c10539o;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C1353I c1353i = (C1353I) obj;
        c1353i.m2900a();
        if (((Boolean) this.f11227n.mo15a()).booleanValue()) {
            boolean z8 = this.f11228o;
            C10539o c10539o = this.f11230q;
            C10532h c10532h = this.f11229p;
            C10740b c10740b = c1353i.f4678m;
            if (z8) {
                long mo2898R = c10740b.mo2898R();
                C6491A c6491a = c10740b.f45701n;
                long m11270B = c6491a.m11270B();
                c6491a.m11306w().mo17011m();
                try {
                    ((C0307x) c6491a.f26214n).m722N(-1.0f, 1.0f, mo2898R);
                    c10740b.m17212e(c10532h, c10539o);
                } finally {
                    AbstractC10303E.m16438B(c6491a, m11270B);
                }
            } else {
                c10740b.m17212e(c10532h, c10539o);
            }
        }
        return C0900B.f3255a;
    }
}
