package p282g5;

import android.view.View;
import p009B0.C0307x;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.C10505M;
import p359p0.C10532h;
import p377r0.InterfaceC10742d;
import p407v.C11363c;

/* renamed from: g5.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7497c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f30926m = 0;

    /* renamed from: n */
    public final /* synthetic */ long f30927n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f30928o;

    /* renamed from: p */
    public final /* synthetic */ Object f30929p;

    /* renamed from: q */
    public final /* synthetic */ Object f30930q;

    public /* synthetic */ C7497c(long j8, C7495a c7495a, View view, InterfaceC5122Z interfaceC5122Z) {
        this.f30927n = j8;
        this.f30929p = c7495a;
        this.f30930q = view;
        this.f30928o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8;
        switch (this.f30926m) {
            case 0:
                long j9 = this.f30927n;
                C7495a c7495a = (C7495a) this.f30929p;
                View view = (View) this.f30930q;
                InterfaceC5122Z interfaceC5122Z = this.f30928o;
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
                float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
                C6491A mo2890C = interfaceC10742d.mo2890C();
                long m11270B = mo2890C.m11270B();
                mo2890C.m11306w().mo17011m();
                try {
                    ((C0307x) mo2890C.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                    j8 = m11270B;
                    try {
                        AbstractC10303E.m16458l(interfaceC10742d, j9, 0L, 0L, 0.0f, null, 0, 126);
                        AbstractC7501g.m13017f(interfaceC10742d, c7495a, ((C10333c) interfaceC5122Z.getValue()).f44133a, AbstractC3487a.m6332g(view.getRootView().getWidth(), view.getRootView().getHeight()));
                        AbstractC10303E.m16438B(mo2890C, j8);
                        return C0900B.f3255a;
                    } catch (Throwable th) {
                        th = th;
                        AbstractC10303E.m16438B(mo2890C, j8);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j8 = m11270B;
                }
            default:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$onDrawBehind");
                C10532h c10532h = (C10532h) this.f30928o.getValue();
                C11363c c11363c = (C11363c) this.f30929p;
                if (c10532h == null || ((Number) c11363c.m18567d()).floatValue() < 1.0f) {
                    AbstractC10303E.m16457k(interfaceC10742d2, (C10505M) this.f30930q, 0L, 0L, 0.0f, null, null, 126);
                }
                if (c10532h != null) {
                    AbstractC10303E.m16452f(interfaceC10742d2, c10532h, 0L, 0L, this.f30927n, ((Number) c11363c.m18567d()).floatValue(), null, 0, 974);
                }
                return C0900B.f3255a;
        }
    }

    public /* synthetic */ C7497c(C11363c c11363c, C10505M c10505m, long j8, InterfaceC5122Z interfaceC5122Z) {
        this.f30929p = c11363c;
        this.f30930q = c10505m;
        this.f30927n = j8;
        this.f30928o = interfaceC5122Z;
    }
}
