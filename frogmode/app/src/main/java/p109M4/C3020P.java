package p109M4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import com.frogmode.skeleton.R;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p085J7.AbstractC1965l;
import p100L4.C2792A;
import p129P.AbstractC3488b;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4425t0;
import p162T.C4272L3;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5144k0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: M4.P */
/* loaded from: classes3.dex */
public final class C3020P implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f10885m;

    /* renamed from: n */
    public final /* synthetic */ boolean f10886n;

    public /* synthetic */ C3020P(int i8, boolean z8) {
        this.f10885m = i8;
        this.f10886n = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11428g c11428g;
        long j8;
        C11428g m18651b;
        C2792A c2792a = AbstractC10513V.f44630a;
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = this.f10886n;
        switch (this.f10885m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    AbstractC4237E3.m7395b(z8 ? "What went wrong?" : "What were you doing? (optional)", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((3 & ((Number) obj2).intValue()) != 2 || !c5155q2.m8487E()) {
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(c7735n, z8 ? 6 : 9, z8 ? 4 : 6);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(5), C7723b.f31609w, c5155q2, 54);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C11428g c11428g2 = AbstractC4802a.f19057l;
                    if (c11428g2 == null) {
                        C11427f c11427f = new C11427f("Filled.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 7.0f);
                        m504e.m8407k(2.76f, 0.0f, 5.0f, 2.24f, 5.0f, 5.0f);
                        m504e.m8407k(0.0f, 0.65f, -0.13f, 1.26f, -0.36f, 1.83f);
                        m504e.m8412p(2.92f, 2.92f);
                        m504e.m8407k(1.51f, -1.26f, 2.7f, -2.89f, 3.43f, -4.75f);
                        m504e.m8407k(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
                        m504e.m8407k(-1.4f, 0.0f, -2.74f, 0.25f, -3.98f, 0.7f);
                        m504e.m8412p(2.16f, 2.16f);
                        m504e.m8406j(10.74f, 7.13f, 11.35f, 7.0f, 12.0f, 7.0f);
                        m504e.m8405i();
                        m504e.m8413q(2.0f, 4.27f);
                        m504e.m8412p(2.28f, 2.28f);
                        m504e.m8412p(0.46f, 0.46f);
                        m504e.m8406j(3.08f, 8.3f, 1.78f, 10.02f, 1.0f, 12.0f);
                        m504e.m8407k(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
                        m504e.m8407k(1.55f, 0.0f, 3.03f, -0.3f, 4.38f, -0.84f);
                        m504e.m8412p(0.42f, 0.42f);
                        m504e.m8411o(19.73f, 22.0f);
                        m504e.m8411o(21.0f, 20.73f);
                        m504e.m8411o(3.27f, 3.0f);
                        m504e.m8411o(2.0f, 4.27f);
                        m504e.m8405i();
                        m504e.m8413q(7.53f, 9.8f);
                        m504e.m8412p(1.55f, 1.55f);
                        m504e.m8407k(-0.05f, 0.21f, -0.08f, 0.43f, -0.08f, 0.65f);
                        m504e.m8407k(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
                        m504e.m8407k(0.22f, 0.0f, 0.44f, -0.03f, 0.65f, -0.08f);
                        m504e.m8412p(1.55f, 1.55f);
                        m504e.m8407k(-0.67f, 0.33f, -1.41f, 0.53f, -2.2f, 0.53f);
                        m504e.m8407k(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
                        m504e.m8407k(0.0f, -0.79f, 0.2f, -1.53f, 0.53f, -2.2f);
                        m504e.m8405i();
                        m504e.m8413q(11.84f, 9.02f);
                        m504e.m8412p(3.15f, 3.15f);
                        m504e.m8412p(0.02f, -0.16f);
                        m504e.m8407k(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                        m504e.m8412p(-0.17f, 0.01f);
                        m504e.m8405i();
                        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                        c11428g2 = c11427f.m18651b();
                        AbstractC4802a.f19057l = c11428g2;
                    }
                    AbstractC4239F0.m7398b(c11428g2, null, AbstractC6079e.m10221l(c7735n, z8 ? 14 : 17), 0L, c5155q2, 48, 8);
                    c5155q2.m8506Y(-1669395868);
                    if (!z8) {
                        AbstractC4237E3.m7395b("Spoilers hidden", null, 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q2, 196614, 0, 65502);
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    if (z8) {
                        AbstractC4239F0.m7398b(AbstractC1302e.m2744z(), null, AbstractC6079e.m10221l(c7735n, 18), 0L, c5155q3, 432, 8);
                        break;
                    }
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q4.m8487E()) {
                    AbstractC4237E3.m7395b(z8 ? "Espacio" : "Space", null, 0L, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q4, 196608, 0, 65502);
                    break;
                } else {
                    c5155q4.m8500S();
                    break;
                }
            case 4:
                C5155q c5155q5 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q5.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC4881d.m8116v(), z8 ? "Borrar carácter" : "Delete character", null, 0L, c5155q5, 0, 12);
                    break;
                } else {
                    c5155q5.m8500S();
                    break;
                }
            case 5:
                C5155q c5155q6 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q6.m8487E()) {
                    AbstractC4237E3.m7395b(z8 ? "Vaciar" : "Clear", null, 0L, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q6.m8530l(AbstractC4277M3.f16205a)).f16152m, c5155q6, 196608, 0, 65502);
                    break;
                } else {
                    c5155q6.m8500S();
                    break;
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q7.m8487E()) {
                    if (z8) {
                        c11428g = AbstractC4002a.f14701i;
                        if (c11428g == null) {
                            C11427f c11427f2 = new C11427f("Filled.ViewHeadline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i10 = AbstractC11418H.f48460a;
                            C10525d0 c10525d02 = new C10525d0(C10548x.f44714b);
                            C5144k0 c5144k0 = new C5144k0(3);
                            c5144k0.m8413q(4.0f, 15.0f);
                            c5144k0.m8410n(16.0f);
                            c5144k0.m8421y(-2.0f);
                            AbstractC0165m.m380C(c5144k0, 4.0f, 13.0f, 2.0f);
                            AbstractC0203L.m522w(c5144k0, 4.0f, 19.0f, 16.0f, -2.0f);
                            AbstractC0165m.m380C(c5144k0, 4.0f, 17.0f, 2.0f);
                            c5144k0.m8413q(4.0f, 11.0f);
                            c5144k0.m8410n(16.0f);
                            c5144k0.m8411o(20.0f, 9.0f);
                            AbstractC0165m.m380C(c5144k0, 4.0f, 9.0f, 2.0f);
                            c5144k0.m8413q(4.0f, 5.0f);
                            c5144k0.m8421y(2.0f);
                            c5144k0.m8410n(16.0f);
                            c5144k0.m8411o(20.0f, 5.0f);
                            c5144k0.m8411o(4.0f, 5.0f);
                            c5144k0.m8405i();
                            C11427f.m18650a(c11427f2, c5144k0.f20693a, 0, c10525d02);
                            c11428g = c11427f2.m18651b();
                            AbstractC4002a.f14701i = c11428g;
                        }
                    } else {
                        C11428g c11428g3 = AbstractC3656a.f13268i;
                        if (c11428g3 == null) {
                            C11427f c11427f3 = new C11427f("Filled.ViewAgenda", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i11 = AbstractC11418H.f48460a;
                            long j9 = C10548x.f44714b;
                            C10525d0 c10525d03 = new C10525d0(j9);
                            C5144k0 c5144k02 = new C5144k0(3);
                            c5144k02.m8413q(19.0f, 13.0f);
                            c5144k02.m8409m(5.0f);
                            c5144k02.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                            c5144k02.m8421y(4.0f);
                            c5144k02.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            c5144k02.m8410n(14.0f);
                            c5144k02.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c5144k02.m8421y(-4.0f);
                            c5144k02.m8406j(21.0f, 13.9f, 20.1f, 13.0f, 19.0f, 13.0f);
                            c5144k02.m8405i();
                            C11427f.m18650a(c11427f3, c5144k02.f20693a, 0, c10525d03);
                            C10525d0 c10525d04 = new C10525d0(j9);
                            C5144k0 c5144k03 = new C5144k0(3);
                            c5144k03.m8413q(19.0f, 3.0f);
                            c5144k03.m8409m(5.0f);
                            c5144k03.m8406j(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                            c5144k03.m8421y(4.0f);
                            c5144k03.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            c5144k03.m8410n(14.0f);
                            c5144k03.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c5144k03.m8420x(5.0f);
                            c5144k03.m8406j(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
                            c5144k03.m8405i();
                            C11427f.m18650a(c11427f3, c5144k03.f20693a, 0, c10525d04);
                            c11428g3 = c11427f3.m18651b();
                            AbstractC3656a.f13268i = c11428g3;
                        }
                        c11428g = c11428g3;
                    }
                    AbstractC4239F0.m7398b(c11428g, z8 ? "Show titles only" : "Show with artwork", null, 0L, c5155q7, 0, 12);
                    break;
                } else {
                    c5155q7.m8500S();
                    break;
                }
            case 7:
                C5155q c5155q8 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q8.m8487E()) {
                    c5155q8.m8506Y(-1346092964);
                    long j10 = ((C10548x) c5155q8.m8530l(AbstractC4425t0.f17068a)).f44723a;
                    long m17061c = z8 ? j10 : C10548x.m17061c(0.42f, j10);
                    InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, 15);
                    C1522f c1522f = AbstractC1523g.f5359a;
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC10102f.m16047N(m10221l, c1522f), 1, m17061c, c1522f);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i12 = c5155q8.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q8.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q8, m16044K);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q8.m8513c0();
                    if (c5155q8.f20739O) {
                        c5155q8.m8532m(c1388j2);
                    } else {
                        c5155q8.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q8, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q8, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q8.f20739O || !AbstractC5444k.m9023c(c5155q8.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q8, i12, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q8, m13360c2);
                    c5155q8.m8506Y(597306864);
                    if (z8) {
                        AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 9), c1522f), j10, c2792a), c5155q8, 0);
                    }
                    AbstractC5147m.m8422A(c5155q8, false, true, false);
                    break;
                } else {
                    c5155q8.m8500S();
                    break;
                }
                break;
            case 8:
                C5155q c5155q9 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q9.m8487E()) {
                    float f8 = 3;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 16), AbstractC1523g.m3266b(f8));
                    c5155q9.m8506Y(778359702);
                    long j11 = z8 ? ((C10548x) c5155q9.m8530l(AbstractC7506l.f30966a)).f44723a : C10548x.f44720h;
                    c5155q9.m8536q(false);
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j11, c2792a);
                    float f9 = 1;
                    if (z8) {
                        c5155q9.m8506Y(778366013);
                        j8 = ((C10548x) c5155q9.m8530l(AbstractC7506l.f30966a)).f44723a;
                    } else {
                        c5155q9.m8506Y(778366719);
                        j8 = AbstractC7504j.m13023a(c5155q9).f30952e;
                    }
                    c5155q9.m8536q(false);
                    InterfaceC7738q m16044K2 = AbstractC10102f.m16044K(m10176b, f9, j8, AbstractC1523g.m3266b(f8));
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i13 = c5155q9.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q9.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q9, m16044K2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q9.m8513c0();
                    if (c5155q9.f20739O) {
                        c5155q9.m8532m(c1388j3);
                    } else {
                        c5155q9.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q9, m587e2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q9, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q9.f20739O || !AbstractC5444k.m9023c(c5155q9.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q9, i13, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q9, m13360c3);
                    c5155q9.m8506Y(-1924990726);
                    if (z8) {
                        AbstractC4239F0.m7398b(AbstractC1965l.m4121q(), null, AbstractC6079e.m10221l(c7735n, 13), AbstractC7504j.m13025c(c5155q9), c5155q9, 432, 0);
                    }
                    c5155q9.m8536q(false);
                    c5155q9.m8536q(true);
                    break;
                } else {
                    c5155q9.m8500S();
                    break;
                }
            case 9:
                C5155q c5155q10 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q10.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC5427e.m8934r(), z8 ? "Random manga" : "Random anime", null, 0L, c5155q10, 0, 12);
                    break;
                } else {
                    c5155q10.m8500S();
                    break;
                }
            case 10:
                C5155q c5155q11 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q11.m8487E()) {
                    AbstractC4239F0.m7398b(AbstractC12295c.m19542s(), z8 ? "Manga calendar" : "Airing schedule", null, 0L, c5155q11, 0, 12);
                    break;
                } else {
                    c5155q11.m8500S();
                    break;
                }
            case 11:
                C5155q c5155q12 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q12.m8487E()) {
                    if (z8) {
                        m18651b = AbstractC1965l.m4100B();
                    } else {
                        C11428g c11428g4 = AbstractC4881d.f19495c;
                        if (c11428g4 != null) {
                            m18651b = c11428g4;
                        } else {
                            C11427f c11427f4 = new C11427f("Filled.CalendarMonth", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i14 = AbstractC11418H.f48460a;
                            C10525d0 c10525d05 = new C10525d0(C10548x.f44714b);
                            C5144k0 c5144k04 = new C5144k0(3);
                            c5144k04.m8413q(19.0f, 4.0f);
                            c5144k04.m8410n(-1.0f);
                            c5144k04.m8420x(2.0f);
                            c5144k04.m8410n(-2.0f);
                            c5144k04.m8421y(2.0f);
                            c5144k04.m8409m(8.0f);
                            c5144k04.m8420x(2.0f);
                            c5144k04.m8409m(6.0f);
                            c5144k04.m8421y(2.0f);
                            c5144k04.m8409m(5.0f);
                            c5144k04.m8406j(3.89f, 4.0f, 3.01f, 4.9f, 3.01f, 6.0f);
                            c5144k04.m8411o(3.0f, 20.0f);
                            c5144k04.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                            c5144k04.m8410n(14.0f);
                            c5144k04.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                            c5144k04.m8420x(6.0f);
                            c5144k04.m8406j(21.0f, 4.9f, 20.1f, 4.0f, 19.0f, 4.0f);
                            c5144k04.m8405i();
                            c5144k04.m8413q(19.0f, 20.0f);
                            c5144k04.m8409m(5.0f);
                            c5144k04.m8420x(10.0f);
                            c5144k04.m8410n(14.0f);
                            c5144k04.m8420x(20.0f);
                            c5144k04.m8405i();
                            c5144k04.m8413q(9.0f, 14.0f);
                            c5144k04.m8409m(7.0f);
                            c5144k04.m8421y(-2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(14.0f);
                            c5144k04.m8405i();
                            AbstractC0203L.m522w(c5144k04, 13.0f, 14.0f, -2.0f, -2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(14.0f);
                            c5144k04.m8405i();
                            c5144k04.m8413q(17.0f, 14.0f);
                            c5144k04.m8410n(-2.0f);
                            c5144k04.m8421y(-2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(14.0f);
                            c5144k04.m8405i();
                            c5144k04.m8413q(9.0f, 18.0f);
                            c5144k04.m8409m(7.0f);
                            c5144k04.m8421y(-2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(18.0f);
                            c5144k04.m8405i();
                            c5144k04.m8413q(13.0f, 18.0f);
                            c5144k04.m8410n(-2.0f);
                            c5144k04.m8421y(-2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(18.0f);
                            c5144k04.m8405i();
                            AbstractC0203L.m522w(c5144k04, 17.0f, 18.0f, -2.0f, -2.0f);
                            c5144k04.m8410n(2.0f);
                            c5144k04.m8420x(18.0f);
                            c5144k04.m8405i();
                            C11427f.m18650a(c11427f4, c5144k04.f20693a, 0, c10525d05);
                            m18651b = c11427f4.m18651b();
                            AbstractC4881d.f19495c = m18651b;
                        }
                    }
                    AbstractC4239F0.m7398b(m18651b, z8 ? "Show the days around today" : "Show the whole month", null, 0L, c5155q12, 0, 12);
                    break;
                } else {
                    c5155q12.m8500S();
                    break;
                }
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q13.m8487E()) {
                    AbstractC4239F0.m7398b(z8 ? AbstractC3488b.m6364E() : AbstractC4587d.m7654p(), z8 ? "Show search and filters" : "Hide search and filters", null, 0L, c5155q13, 0, 12);
                    break;
                } else {
                    c5155q13.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q14 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q14.m8487E()) {
                    AbstractC4239F0.m7397a(AbstractC4759u.m7873Q(z8 ? R.drawable.ic_player_pause : R.drawable.ic_player_play, 0, c5155q14), null, AbstractC6079e.m10221l(c7735n, 30), 0L, c5155q14, 432, 8);
                    break;
                } else {
                    c5155q14.m8500S();
                    break;
                }
        }
        return c0900b;
    }
}
