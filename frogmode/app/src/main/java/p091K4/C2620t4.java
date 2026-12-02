package p091K4;

import java.io.IOException;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1148q;
import p062H0.C1353I;
import p100L4.C2792A;
import p136P7.InterfaceC3590l;
import p150R4.AbstractC3918m0;
import p150R4.AbstractC3980y2;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p316k1.AbstractC8970b;
import p320k5.C9126O5;
import p320k5.C9341l3;
import p320k5.C9452x5;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10535k;
import p359p0.C10548x;
import p377r0.C10740b;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;

/* renamed from: K4.t4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2620t4 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f9401m;

    /* renamed from: n */
    public final /* synthetic */ long f9402n;

    public /* synthetic */ C2620t4(int i8, long j8) {
        this.f9401m = i8;
        this.f9402n = j8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d;
        long j8;
        InterfaceC3590l mo2384l;
        long j9 = this.f9402n;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f9401m) {
            case 0:
                C2606s4 c2606s4 = (C2606s4) obj;
                AbstractC5444k.m9028h(c2606s4, "it");
                return Boolean.valueOf(c2606s4.f9364b - 60000 <= j9);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "it");
                return Boolean.valueOf(((Number) entry.getValue()).longValue() <= j9);
            case 2:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$drawWithContent");
                long m16895e = AbstractC10513V.m16895e(4283751659L);
                float m16552b = C10336f.m16552b(c1353i.mo2902c()) * 0.43f;
                float m16555e = C10336f.m16555e(c1353i.mo2902c()) * 0.5f;
                AbstractC10303E.m16457k(c1353i, C2792A.m5117w(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.16f, j9)), new C10548x(C10548x.f44720h)), AbstractC10102f.m16042I(m16555e, C10336f.m16552b(c1353i.mo2902c()) * 0.77f), C10336f.m16555e(c1353i.mo2902c()) * 1.25f, 8), 0L, 0L, 0.0f, null, null, 126);
                for (int i8 = 0; i8 < 9; i8++) {
                    float f8 = (i8 + 1.0f) / 9.0f;
                    float f9 = f8 * f8;
                    float m16552b2 = ((C10336f.m16552b(c1353i.mo2902c()) - m16552b) * f9) + m16552b;
                    c1353i.mo2897Q(C10548x.m17061c((f9 * 0.25f) + 0.08f, j9), AbstractC10102f.m16042I(0.0f, m16552b2), AbstractC10102f.m16042I(C10336f.m16555e(c1353i.mo2902c()), m16552b2), c1353i.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                }
                for (int i9 = -5; i9 < 6; i9++) {
                    c1353i.mo2897Q(i9 % 2 == 0 ? C10548x.m17061c(0.2f, j9) : C10548x.m17061c(0.14f, m16895e), AbstractC10102f.m16042I(m16555e, m16552b), AbstractC10102f.m16042I((C10336f.m16555e(c1353i.mo2902c()) * i9 * 0.29f) + m16555e, C10336f.m16552b(c1353i.mo2902c())), c1353i.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                }
                float f10 = 2;
                c1353i.mo2897Q(C10548x.m17061c(0.66f, AbstractC10513V.m16895e(4294921674L)), AbstractC10102f.m16042I(0.0f, C10336f.m16552b(c1353i.mo2902c()) - c1353i.mo627y(f10)), AbstractC10102f.m16042I(C10336f.m16555e(c1353i.mo2902c()) * 0.28f, C10336f.m16552b(c1353i.mo2902c()) - c1353i.mo627y(f10)), c1353i.mo627y(f10), (r19 & 16) != 0 ? 0 : 0);
                c1353i.mo2897Q(C10548x.m17061c(0.66f, m16895e), AbstractC10102f.m16042I(C10336f.m16555e(c1353i.mo2902c()) * 0.72f, C10336f.m16552b(c1353i.mo2902c()) - c1353i.mo627y(f10)), AbstractC10102f.m16042I(C10336f.m16555e(c1353i.mo2902c()), C10336f.m16552b(c1353i.mo2902c()) - c1353i.mo627y(f10)), c1353i.mo627y(f10), (r19 & 16) != 0 ? 0 : 0);
                c1353i.m2900a();
                return c0900b;
            case 3:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$Canvas");
                float mo627y = interfaceC10742d2.mo627y(78);
                float f11 = 24;
                float m16552b3 = C10336f.m16552b(interfaceC10742d2.mo2902c()) - interfaceC10742d2.mo627y(f11);
                float m16555e2 = C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.55f;
                float m16555e3 = C10336f.m16555e(interfaceC10742d2.mo2902c()) - interfaceC10742d2.mo627y(36);
                float mo627y2 = interfaceC10742d2.mo627y(3);
                long m16895e2 = AbstractC10513V.m16895e(4283823087L);
                long m16042I = AbstractC10102f.m16042I(m16555e2, mo627y);
                long m16042I2 = AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.12f) + m16555e2, mo627y);
                long j10 = this.f9402n;
                interfaceC10742d2.mo2897Q(j10, m16042I, m16042I2, mo627y2, (r19 & 16) != 0 ? 0 : 0);
                interfaceC10742d2.mo2897Q(m16895e2, AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.13f) + m16555e2, mo627y), AbstractC10102f.m16042I(m16555e3, mo627y), mo627y2, (r19 & 16) != 0 ? 0 : 0);
                interfaceC10742d2.mo2897Q(C10548x.m17061c(0.8f, m16895e2), AbstractC10102f.m16042I(m16555e3, mo627y), AbstractC10102f.m16042I(m16555e3, m16552b3 - interfaceC10742d2.mo627y(22)), mo627y2, (r19 & 16) != 0 ? 0 : 0);
                interfaceC10742d2.mo2897Q(AbstractC10513V.m16895e(4294921674L), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.78f, m16552b3), AbstractC10102f.m16042I(m16555e3, m16552b3), mo627y2, (r19 & 16) != 0 ? 0 : 0);
                interfaceC10742d2.mo2897Q(AbstractC10513V.m16895e(4294958146L), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.7f, m16552b3), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d2.mo2902c()) * 0.77f, m16552b3), mo627y2, (r19 & 16) != 0 ? 0 : 0);
                InterfaceC10742d interfaceC10742d3 = interfaceC10742d2;
                float mo627y3 = interfaceC10742d3.mo627y(9);
                int i10 = 0;
                while (i10 < 5) {
                    float mo627y4 = (interfaceC10742d3.mo627y(28) * i10) + interfaceC10742d3.mo627y(f11) + mo627y;
                    if (mo627y4 < m16552b3 - interfaceC10742d3.mo627y(34)) {
                        interfaceC10742d = interfaceC10742d3;
                        j8 = j10;
                        interfaceC10742d.mo2897Q(j8, AbstractC10102f.m16042I(m16555e3 - mo627y3, mo627y4), AbstractC10102f.m16042I(m16555e3, mo627y4), interfaceC10742d3.mo627y((float) 1.5d), (r19 & 16) != 0 ? 0 : 0);
                    } else {
                        interfaceC10742d = interfaceC10742d3;
                        j8 = j10;
                    }
                    i10++;
                    interfaceC10742d3 = interfaceC10742d;
                    j10 = j8;
                }
                return c0900b;
            case 4:
                C1353I c1353i2 = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i2, "$this$drawWithContent");
                c1353i2.m2900a();
                float mo627y5 = c1353i2.mo627y(5);
                float mo627y6 = c1353i2.mo627y(7);
                C10740b c10740b = c1353i2.f4678m;
                float m16555e4 = C10336f.m16555e(c10740b.f45701n.m11270B()) - mo627y5;
                float m16552b4 = C10336f.m16552b(c10740b.f45701n.m11270B()) - mo627y5;
                C10535k m16899i = AbstractC10513V.m16899i();
                float f12 = mo627y5 + mo627y6;
                m16899i.m17046d(f12, mo627y5);
                float f13 = m16555e4 - mo627y6;
                m16899i.m17045c(f13, mo627y5);
                m16899i.m17045c(m16555e4, f12);
                float f14 = m16552b4 - mo627y6;
                m16899i.m17045c(m16555e4, f14);
                m16899i.m17045c(f13, m16552b4);
                m16899i.m17045c(f12, m16552b4);
                m16899i.m17045c(mo627y5, f14);
                m16899i.m17045c(mo627y5, f12);
                m16899i.m17043a();
                AbstractC10303E.m16456j(c1353i2, m16899i, C10548x.m17061c(0.88f, j9), new C10746h(c1353i2.mo627y((float) 1.7d), 0.0f, 0, 0, 30), 52);
                c1353i2.mo2897Q(AbstractC3918m0.m7101e(j9), AbstractC10102f.m16042I(f13 - c1353i2.mo627y(10), m16552b4), AbstractC10102f.m16042I(f13, m16552b4), c1353i2.mo627y((float) 2.5d), (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 5:
                C1353I c1353i3 = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i3, "$this$drawWithContent");
                c1353i3.m2900a();
                float m16552b5 = C10336f.m16552b(c1353i3.f4678m.f45701n.m11270B()) - c1353i3.mo627y(1);
                float mo627y7 = c1353i3.mo627y(20);
                long m16042I3 = AbstractC10102f.m16042I(mo627y7, m16552b5);
                long m16042I4 = AbstractC10102f.m16042I(c1353i3.mo627y(76) + mo627y7, m16552b5);
                float mo627y8 = c1353i3.mo627y(3);
                long j11 = this.f9402n;
                c1353i3.mo2897Q(j11, m16042I3, m16042I4, mo627y8, (r19 & 16) != 0 ? 0 : 0);
                c1353i3.mo2897Q(AbstractC3918m0.m7101e(j11), AbstractC10102f.m16042I(c1353i3.mo627y(82) + mo627y7, m16552b5), AbstractC10102f.m16042I(c1353i3.mo627y(112) + mo627y7, m16552b5), c1353i3.mo627y(2), (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 6:
                C1353I c1353i4 = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i4, "$this$drawWithContent");
                c1353i4.m2900a();
                float f15 = (float) 2.5d;
                float mo627y9 = c1353i4.mo627y(f15);
                float mo627y10 = c1353i4.mo627y(11);
                C10740b c10740b2 = c1353i4.f4678m;
                float m16555e5 = C10336f.m16555e(c10740b2.f45701n.m11270B()) - mo627y9;
                C6491A c6491a = c10740b2.f45701n;
                float m16552b6 = C10336f.m16552b(c6491a.m11270B()) - mo627y9;
                C10535k m16899i2 = AbstractC10513V.m16899i();
                float f16 = mo627y9 + mo627y10;
                m16899i2.m17046d(f16, mo627y9);
                m16899i2.m17045c(m16555e5, mo627y9);
                float f17 = m16552b6 - mo627y10;
                m16899i2.m17045c(m16555e5, f17);
                float f18 = m16555e5 - mo627y10;
                m16899i2.m17045c(f18, m16552b6);
                m16899i2.m17045c(mo627y9, m16552b6);
                m16899i2.m17045c(mo627y9, f16);
                m16899i2.m17043a();
                AbstractC10303E.m16456j(c1353i4, m16899i2, C10548x.m17061c(0.94f, j9), new C10746h(c1353i4.mo627y(f15), 0.0f, 0, 0, 30), 52);
                float f19 = 3;
                c1353i4.mo2897Q(AbstractC3918m0.m7101e(j9), AbstractC10102f.m16042I(m16555e5 - (C10336f.m16555e(c6491a.m11270B()) * 0.34f), m16552b6), AbstractC10102f.m16042I(f18, m16552b6), c1353i4.mo627y(f19), (r19 & 16) != 0 ? 0 : 0);
                c1353i4.mo2897Q(AbstractC10513V.m16895e(4294921674L), AbstractC10102f.m16042I(mo627y9, m16552b6 - (C10336f.m16552b(c6491a.m11270B()) * 0.18f)), AbstractC10102f.m16042I(mo627y9, f17), c1353i4.mo627y(f19), (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 7:
                C1353I c1353i5 = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i5, "$this$drawWithContent");
                float f20 = 18;
                float mo627y11 = c1353i5.mo627y(f20);
                C10535k m16899i3 = AbstractC10513V.m16899i();
                float f21 = 1;
                m16899i3.m17046d(mo627y11, c1353i5.mo627y(f21));
                C10740b c10740b3 = c1353i5.f4678m;
                m16899i3.m17045c(C10336f.m16555e(c10740b3.f45701n.m11270B()) - mo627y11, c1353i5.mo627y(f21));
                C6491A c6491a2 = c10740b3.f45701n;
                m16899i3.m17045c(C10336f.m16555e(c6491a2.m11270B()), mo627y11);
                m16899i3.m17045c(C10336f.m16555e(c6491a2.m11270B()), C10336f.m16552b(c6491a2.m11270B()) - mo627y11);
                m16899i3.m17045c(C10336f.m16555e(c6491a2.m11270B()) - mo627y11, C10336f.m16552b(c6491a2.m11270B()));
                m16899i3.m17045c(mo627y11, C10336f.m16552b(c6491a2.m11270B()));
                m16899i3.m17045c(0.0f, C10336f.m16552b(c6491a2.m11270B()) - mo627y11);
                m16899i3.m17045c(0.0f, mo627y11);
                m16899i3.m17043a();
                AbstractC10303E.m16456j(c1353i5, m16899i3, AbstractC10513V.m16895e(3859286546L), null, 60);
                float min = Math.min(C10336f.m16552b(c6491a2.m11270B()), c1353i5.mo627y(112));
                long j12 = this.f9402n;
                AbstractC10303E.m16455i(c1353i5, m16899i3, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(C10548x.m17061c(0.24f, j12)), new C10548x(C10548x.f44720h)), 0.0f, min, 8), 0.0f, null, 60);
                c1353i5.m2900a();
                AbstractC10303E.m16456j(c1353i5, m16899i3, C10548x.m17061c(0.65f, j12), new C10746h(c1353i5.mo627y((float) 1.5d), 0.0f, 0, 0, 30), 52);
                float f22 = 2;
                float mo627y12 = c1353i5.mo627y(f22);
                float f23 = 20;
                float m16555e6 = C10336f.m16555e(c6491a2.m11270B()) - c1353i5.mo627y(f23);
                float f24 = 3;
                c1353i5.mo2897Q(j12, AbstractC10102f.m16042I(c1353i5.mo627y(f23), mo627y12), AbstractC10102f.m16042I(c1353i5.mo627y(140), mo627y12), c1353i5.mo627y(f24), (r19 & 16) != 0 ? 0 : 0);
                c1353i5.mo2897Q(AbstractC3918m0.m7101e(j12), AbstractC10102f.m16042I(m16555e6 - c1353i5.mo627y(70), mo627y12), AbstractC10102f.m16042I(m16555e6, mo627y12), c1353i5.mo627y(f24), (r19 & 16) != 0 ? 0 : 0);
                float m16552b7 = C10336f.m16552b(c6491a2.m11270B()) - c1353i5.mo627y(f22);
                c1353i5.mo2897Q(j12, AbstractC10102f.m16042I(c1353i5.mo627y(f20), m16552b7), AbstractC10102f.m16042I(c1353i5.mo627y(96), m16552b7), c1353i5.mo627y(f24), (r19 & 16) != 0 ? 0 : 0);
                c1353i5.mo2897Q(AbstractC3918m0.m7101e(j12), AbstractC10102f.m16042I(C10336f.m16555e(c6491a2.m11270B()) - c1353i5.mo627y(72), m16552b7), AbstractC10102f.m16042I(C10336f.m16555e(c6491a2.m11270B()) - c1353i5.mo627y(f20), m16552b7), c1353i5.mo627y(f24), (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 8:
                C1353I c1353i6 = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i6, "$this$drawWithContent");
                c1353i6.m2900a();
                float mo627y13 = c1353i6.mo627y(2);
                float mo627y14 = c1353i6.mo627y(22);
                long m16042I5 = AbstractC10102f.m16042I(mo627y14, mo627y13);
                long m16042I6 = AbstractC10102f.m16042I(c1353i6.mo627y(66) + mo627y14, mo627y13);
                float mo627y15 = c1353i6.mo627y(3);
                long j13 = this.f9402n;
                c1353i6.mo2897Q(j13, m16042I5, m16042I6, mo627y15, (r19 & 16) != 0 ? 0 : 0);
                long m7101e = AbstractC3918m0.m7101e(j13);
                C10740b c10740b4 = c1353i6.f4678m;
                c1353i6.mo2897Q(m7101e, AbstractC10102f.m16042I((C10336f.m16555e(c10740b4.f45701n.m11270B()) - mo627y14) - c1353i6.mo627y(46), mo627y13), AbstractC10102f.m16042I(C10336f.m16555e(c10740b4.f45701n.m11270B()) - mo627y14, mo627y13), c1353i6.mo627y((float) 2.5d), (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 9:
                InterfaceC10742d interfaceC10742d4 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d4, "$this$Canvas");
                float mo627y16 = interfaceC10742d4.mo627y(2);
                float mo627y17 = interfaceC10742d4.mo627y(1);
                float m16555e7 = C10336f.m16555e(interfaceC10742d4.mo2902c()) / 3.0f;
                for (int i11 = 0; i11 < 3; i11++) {
                    float f25 = i11;
                    float f26 = (m16555e7 * f25) + mo627y17;
                    interfaceC10742d4.mo2897Q(C10548x.m17061c(1.0f - (f25 * 0.22f), j9), AbstractC10102f.m16042I(f26, C10336f.m16552b(interfaceC10742d4.mo2902c()) - mo627y17), AbstractC10102f.m16042I((m16555e7 * 0.72f) + f26, mo627y17), mo627y16, (r19 & 16) != 0 ? 0 : 0);
                }
                return c0900b;
            case 10:
                InterfaceC10742d interfaceC10742d5 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d5, "$this$Canvas");
                AbstractC3980y2.m7132d(interfaceC10742d5, j9, 0.78f);
                return c0900b;
            case 11:
                InterfaceC10742d interfaceC10742d6 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d6, "$this$Canvas");
                AbstractC3980y2.m7132d(interfaceC10742d6, j9, 0.78f);
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                InterfaceC10742d interfaceC10742d7 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d7, "$this$drawBehind");
                AbstractC10303E.m16458l(interfaceC10742d7, this.f9402n, 0L, AbstractC10102f.m16043J(interfaceC10742d7.mo627y(2), C10336f.m16552b(interfaceC10742d7.mo2902c())), 0.0f, null, 0, 122);
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                InterfaceC10742d interfaceC10742d8 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d8, "$this$Canvas");
                float m16552b8 = C10336f.m16552b(interfaceC10742d8.mo2902c()) * 0.22f;
                long m16042I7 = AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d8.mo2902c()) * 0.62f, m16552b8);
                for (int i12 = -4; i12 < 7; i12++) {
                    interfaceC10742d8.mo2897Q(C10548x.m17061c(0.09f, j9), m16042I7, AbstractC10102f.m16042I((C10336f.m16555e(interfaceC10742d8.mo2902c()) * i12) / 3.0f, C10336f.m16552b(interfaceC10742d8.mo2902c())), interfaceC10742d8.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                }
                for (int i13 = 1; i13 < 9; i13++) {
                    float f27 = i13 / 8.0f;
                    float m16552b9 = ((C10336f.m16552b(interfaceC10742d8.mo2902c()) - m16552b8) * f27 * f27) + m16552b8;
                    interfaceC10742d8.mo2897Q(C10548x.m17061c(0.09f, j9), AbstractC10102f.m16042I(0.0f, m16552b9), AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d8.mo2902c()), m16552b9), interfaceC10742d8.mo627y(1), (r19 & 16) != 0 ? 0 : 0);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry2, "it");
                return Boolean.valueOf(j9 - ((Number) entry2.getValue()).longValue() > 2000);
            case AbstractC12295c.f51960e /* 15 */:
                return Boolean.valueOf(j9 - ((C9341l3) ((Map.Entry) obj).getValue()).f39347b > 600000);
            case 16:
                Map.Entry entry3 = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry3, "it");
                return Boolean.valueOf(((C9452x5) entry3.getValue()).f39921b <= j9);
            case 17:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                if (!c12476j.m19739e()) {
                    throw new C9126O5(c12476j.f52603p);
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null || (mo2384l = abstractC12477K.mo2384l()) == null) {
                    throw new IOException("Empty source response");
                }
                if (mo2384l.mo6574j(j9 + 1)) {
                    throw new IllegalStateException("Source response exceeds limit");
                }
                return mo2384l.mo6583v();
            case 18:
                InterfaceC10742d interfaceC10742d9 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d9, "$this$Canvas");
                float m16554d = C10336f.m16554d(interfaceC10742d9.mo2902c()) * 0.16f;
                AbstractC10303E.m16460n(interfaceC10742d9, this.f9402n, 0L, 0L, AbstractC8970b.m15017b(m16554d, m16554d), null, 246);
                float m16554d2 = C10336f.m16554d(interfaceC10742d9.mo2902c()) * 0.085f;
                long m17061c = C10548x.m17061c(0.8f, C10548x.f44714b);
                for (C0911j c0911j : AbstractC1148q.m2345h0(new C0911j(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C0911j(Float.valueOf(0.72f), Float.valueOf(0.28f)), new C0911j(Float.valueOf(0.5f), Float.valueOf(0.5f)), new C0911j(Float.valueOf(0.28f), Float.valueOf(0.72f)), new C0911j(Float.valueOf(0.72f), Float.valueOf(0.72f)))) {
                    AbstractC10303E.m16451e(interfaceC10742d9, m17061c, m16554d2, AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d9.mo2902c()) * ((Number) c0911j.f3268m).floatValue(), C10336f.m16552b(interfaceC10742d9.mo2902c()) * ((Number) c0911j.f3269n).floatValue()), null, 120);
                }
                return c0900b;
            case 19:
                InterfaceC10742d interfaceC10742d10 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d10, "$this$Canvas");
                float m16555e8 = C10336f.m16555e(interfaceC10742d10.mo2902c());
                float m16552b10 = C10336f.m16552b(interfaceC10742d10.mo2902c());
                float f28 = m16555e8 * 0.13f;
                float f29 = m16555e8 * 0.5f;
                long m16042I8 = AbstractC10102f.m16042I(f29, 0.1f * m16552b10);
                long m16042I9 = AbstractC10102f.m16042I(f29, 0.62f * m16552b10);
                long j14 = this.f9402n;
                interfaceC10742d10.mo2897Q(j14, m16042I8, m16042I9, f28, (r19 & 16) != 0 ? 0 : 0);
                C10535k m16899i4 = AbstractC10513V.m16899i();
                float f30 = 0.4f * m16552b10;
                m16899i4.m17046d(m16555e8 * 0.22f, f30);
                m16899i4.m17045c(f29, m16552b10 * 0.7f);
                m16899i4.m17045c(0.78f * m16555e8, f30);
                m16899i4.m17043a();
                AbstractC10303E.m16456j(interfaceC10742d10, m16899i4, j14, null, 60);
                float f31 = m16552b10 * 0.88f;
                interfaceC10742d10.mo2897Q(j14, AbstractC10102f.m16042I(0.18f * m16555e8, f31), AbstractC10102f.m16042I(m16555e8 * 0.82f, f31), f28, (r19 & 16) != 0 ? 0 : 0);
                return c0900b;
            case 20:
                InterfaceC10742d interfaceC10742d11 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d11, "$this$Canvas");
                float m16555e9 = C10336f.m16555e(interfaceC10742d11.mo2902c());
                float m16552b11 = C10336f.m16552b(interfaceC10742d11.mo2902c());
                C10535k m16899i5 = AbstractC10513V.m16899i();
                float f32 = m16555e9 * 0.12f;
                float f33 = 0.3f * m16552b11;
                m16899i5.m17046d(f32, f33);
                float f34 = m16552b11 * 0.9f;
                m16899i5.m17045c(f32, f34);
                float f35 = m16555e9 * 0.7f;
                m16899i5.m17045c(f35, f34);
                float f36 = m16552b11 * 0.78f;
                m16899i5.m17045c(f35, f36);
                float f37 = m16555e9 * 0.24f;
                m16899i5.m17045c(f37, f36);
                m16899i5.m17045c(f37, f33);
                m16899i5.m17043a();
                C10535k m16899i6 = AbstractC10513V.m16899i();
                float f38 = 0.34f * m16555e9;
                float f39 = 0.1f * m16552b11;
                m16899i6.m17046d(f38, f39);
                float f40 = 0.9f * m16555e9;
                m16899i6.m17045c(f40, f39);
                float f41 = 0.68f * m16552b11;
                m16899i6.m17045c(f40, f41);
                m16899i6.m17045c(f38, f41);
                m16899i6.m17043a();
                C10535k m16899i7 = AbstractC10513V.m16899i();
                float f42 = 0.56f * m16555e9;
                m16899i7.m17046d(f42, f39);
                float f43 = 0.78f * m16555e9;
                m16899i7.m17045c(f43, f39);
                float f44 = 0.42f * m16552b11;
                m16899i7.m17045c(f43, f44);
                m16899i7.m17045c(m16555e9 * 0.67f, m16552b11 * 0.33f);
                m16899i7.m17045c(f42, f44);
                m16899i7.m17043a();
                long j15 = this.f9402n;
                AbstractC10303E.m16456j(interfaceC10742d11, m16899i5, j15, null, 60);
                AbstractC10303E.m16456j(interfaceC10742d11, m16899i6, j15, null, 60);
                AbstractC10303E.m16456j(interfaceC10742d11, m16899i7, C10548x.m17061c(0.75f, C10548x.f44714b), null, 60);
                return c0900b;
            default:
                InterfaceC10742d interfaceC10742d12 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d12, "$this$Canvas");
                float m16555e10 = C10336f.m16555e(interfaceC10742d12.mo2902c()) * 0.16f;
                float f45 = 2;
                float m16555e11 = (C10336f.m16555e(interfaceC10742d12.mo2902c()) - m16555e10) / f45;
                C10746h c10746h = new C10746h(C10336f.m16555e(interfaceC10742d12.mo2902c()) * 0.12f, 0.0f, 0, 0, 30);
                for (int i14 = 0; i14 < 2; i14++) {
                    for (int i15 = 0; i15 < 2; i15++) {
                        float f46 = m16555e11 + m16555e10;
                        float f47 = c10746h.f45706a;
                        float f48 = f47 / f45;
                        float f49 = m16555e11 - f47;
                        AbstractC10303E.m16458l(interfaceC10742d12, this.f9402n, AbstractC10102f.m16042I((i14 * f46) + f48, (i15 * f46) + f48), AbstractC10102f.m16043J(f49, f49), 0.0f, c10746h, 0, 104);
                    }
                }
                return c0900b;
        }
    }
}
