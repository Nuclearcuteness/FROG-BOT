package p150R4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1965l;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5144k0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;

/* renamed from: R4.z1 */
/* loaded from: classes3.dex */
public final class C3984z1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14664m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14665n;

    /* renamed from: o */
    public final /* synthetic */ C3693q f14666o;

    public C3984z1(C3693q c3693q, boolean z8) {
        this.f14664m = 3;
        this.f14666o = c3693q;
        this.f14665n = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11428g m18651b;
        long j8;
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        C3693q c3693q = this.f14666o;
        boolean z8 = this.f14665n;
        switch (this.f14664m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4239F0.m7398b(z8 ? AbstractC3487a.m6311P() : AbstractC1965l.m4100B(), z8 ? "Show as grid" : "Show as list", null, c3693q.m6864f(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q), c5155q, 0, 4);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    if (z8) {
                        m18651b = AbstractC3489c.m6446Z();
                    } else {
                        C11428g c11428g = AbstractC4881d.f19503k;
                        if (c11428g != null) {
                            m18651b = c11428g;
                        } else {
                            C11427f c11427f = new C11427f("Outlined.NotificationsNone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i8 = AbstractC11418H.f48460a;
                            C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                            C5144k0 m504e = AbstractC0203L.m504e(12.0f, 22.0f);
                            m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            m504e.m8410n(-4.0f);
                            m504e.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            m504e.m8405i();
                            m504e.m8413q(18.0f, 16.0f);
                            m504e.m8421y(-5.0f);
                            m504e.m8407k(0.0f, -3.07f, -1.63f, -5.64f, -4.5f, -6.32f);
                            m504e.m8411o(13.5f, 4.0f);
                            m504e.m8407k(0.0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                            m504e.m8415s(-1.5f, 0.67f, -1.5f, 1.5f);
                            m504e.m8421y(0.68f);
                            m504e.m8406j(7.64f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                            m504e.m8421y(5.0f);
                            m504e.m8412p(-2.0f, 2.0f);
                            m504e.m8421y(1.0f);
                            m504e.m8410n(16.0f);
                            m504e.m8421y(-1.0f);
                            m504e.m8412p(-2.0f, -2.0f);
                            m504e.m8405i();
                            m504e.m8413q(16.0f, 17.0f);
                            m504e.m8411o(8.0f, 17.0f);
                            m504e.m8421y(-6.0f);
                            m504e.m8407k(0.0f, -2.48f, 1.51f, -4.5f, 4.0f, -4.5f);
                            m504e.m8415s(4.0f, 2.02f, 4.0f, 4.5f);
                            m504e.m8421y(6.0f);
                            m504e.m8405i();
                            C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                            m18651b = c11427f.m18651b();
                            AbstractC4881d.f19503k = m18651b;
                        }
                    }
                    C11428g c11428g2 = m18651b;
                    String str = z8 ? "Remove reminder" : "Remind me";
                    if (z8) {
                        c5155q2.m8506Y(-706634886);
                        j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(-706632861);
                        j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                        c5155q2.m8536q(false);
                    }
                    AbstractC4239F0.m7398b(c11428g2, str, AbstractC6079e.m10221l(c7735n, 19), c3693q.m6864f(j8), c5155q2, 384, 0);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), z8 ? "Quitar" : "Remove", AbstractC6079e.m10221l(c7735n, 16), c3693q.m6864f(AbstractC7504j.m13023a(c5155q3).f30949b), c5155q3, 384, 0);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 14);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(12), C7723b.f31609w, c5155q4, 54);
                    int i9 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q4, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n, 20), c3693q.m6864f(AbstractC7504j.m13029g(c5155q4)), c5155q4, 432, 0);
                    AbstractC4237E3.m7395b(z8 ? "Buscar ajustes" : "Search settings", null, c3693q.m6864f(AbstractC7504j.m13029g(c5155q4)), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16149j, c5155q4, 0, 0, 65530);
                    c5155q4.m8536q(true);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    AbstractC4239F0.m7398b(z8 ? AbstractC1965l.m4100B() : AbstractC3487a.m6311P(), z8 ? "Show episodes as a list" : "Show episodes as a grid", null, c3693q.m6864f(C10548x.m17061c(0.85f, C10548x.f44717e)), c5155q5, 0, 4);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C3984z1(boolean z8, C3693q c3693q, int i8) {
        this.f14664m = i8;
        this.f14665n = z8;
        this.f14666o = c3693q;
    }
}
