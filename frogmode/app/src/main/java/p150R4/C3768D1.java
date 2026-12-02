package p150R4;

import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.ArrayList;
import p005A4.AbstractC0165m;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1957d;
import p125O4.C3419n0;
import p129P.AbstractC3487a;
import p141Q4.C3693q;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p162T.C4370i0;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11411A;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11436o;
import p408v0.C11442u;
import p408v0.C11443v;

/* renamed from: R4.D1 */
/* loaded from: classes3.dex */
public final class C3768D1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ EnumC3756A1 f13637m;

    /* renamed from: n */
    public final /* synthetic */ float f13638n;

    /* renamed from: o */
    public final /* synthetic */ C3693q f13639o;

    /* renamed from: p */
    public final /* synthetic */ C4370i0 f13640p;

    /* renamed from: q */
    public final /* synthetic */ C3419n0 f13641q;

    public C3768D1(EnumC3756A1 enumC3756A1, float f8, C3693q c3693q, C4370i0 c4370i0, C3419n0 c3419n0) {
        this.f13637m = enumC3756A1;
        this.f13638n = f8;
        this.f13639o = c3693q;
        this.f13640p = c4370i0;
        this.f13641q = c3419n0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        float f8;
        float f9;
        C5155q c5155q;
        C5155q c5155q2 = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            int ordinal = this.f13637m.ordinal();
            C7735n c7735n = C7735n.f31624m;
            C3693q c3693q = this.f13639o;
            C4370i0 c4370i0 = this.f13640p;
            float f10 = this.f13638n;
            if (ordinal == 0) {
                c5155q2.m8506Y(-1364513391);
                AbstractC4352e2.m7457b(2, 0, 384, 24, c3693q.m6864f(c4370i0.f16768a), 0L, c5155q2, AbstractC6079e.m10221l(c7735n, f10));
                c5155q2.m8536q(false);
            } else if (ordinal == 1) {
                c5155q2.m8506Y(-1364285696);
                AbstractC4239F0.m7398b(AbstractC3487a.m6310O(), "Download episode", AbstractC6079e.m10221l(c7735n, f10), c3693q.m6864f(C10548x.m17061c(0.7f, c4370i0.f16786s)), c5155q2, 48, 0);
                c5155q2.m8536q(false);
            } else if (ordinal == 2) {
                c5155q2.m8506Y(-1363980656);
                AbstractC4239F0.m7398b(AbstractC4002a.m7175q(), "Download failed, try again", AbstractC6079e.m10221l(c7735n, f10), c3693q.m6864f(c4370i0.f16790w), c5155q2, 48, 0);
                c5155q2.m8536q(false);
            } else if (ordinal == 3) {
                c5155q2.m8506Y(-1363203052);
                C7730i c7730i = C7723b.f31603q;
                float f11 = 6;
                float f12 = f10 + f11;
                InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, f12);
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int i8 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10221l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                    AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                C3419n0 c3419n0 = this.f13641q;
                Float f13 = c3419n0 != null ? c3419n0.f12355b : null;
                if (f13 != null) {
                    c5155q2.m8506Y(1505461941);
                    InterfaceC7738q m10221l2 = AbstractC6079e.m10221l(c7735n, f12);
                    float f14 = 2;
                    long m6864f = c3693q.m6864f(c4370i0.f16768a);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g = c5155q2.m8520g(f13);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C3764C1(f13, 0);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    f8 = f11;
                    f9 = f10;
                    AbstractC4352e2.m7456a((InterfaceC5040a) m8497O, m10221l2, m6864f, f14, 0L, 0, 0.0f, c5155q2, 3072);
                    c5155q = c5155q2;
                    c5155q.m8536q(false);
                } else {
                    f8 = f11;
                    f9 = f10;
                    c5155q2.m8506Y(1505773894);
                    AbstractC4352e2.m7457b(2, 0, 384, 24, c3693q.m6864f(c4370i0.f16768a), 0L, c5155q2, AbstractC6079e.m10221l(c7735n, f12));
                    c5155q = c5155q2;
                    c5155q.m8536q(false);
                }
                AbstractC4239F0.m7398b(AbstractC4881d.m8117w(), "Stop downloading this episode", AbstractC6079e.m10221l(c7735n, f9 - f8), c3693q.m6864f(c4370i0.f16786s), c5155q, 48, 0);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            } else {
                if (ordinal != 4) {
                    throw AbstractC0165m.m411w(-2122226114, c5155q2, false);
                }
                c5155q2.m8506Y(-1363689628);
                C11428g c11428g = AbstractC1957d.f7069d;
                if (c11428g == null) {
                    C11427f c11427f = new C11427f("Filled.DownloadDone", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i9 = AbstractC11418H.f48460a;
                    long j8 = C10548x.f44714b;
                    C10525d0 c10525d0 = new C10525d0(j8);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new C11436o(20.13f, 5.41f));
                    arrayList.add(new C11443v(-1.41f, -1.41f));
                    arrayList.add(new C11443v(-9.19f, 9.19f));
                    arrayList.add(new C11443v(-4.25f, -4.24f));
                    arrayList.add(new C11443v(-1.41f, 1.41f));
                    arrayList.add(new C11443v(5.66f, 5.66f));
                    C11432k c11432k = C11432k.f48571c;
                    arrayList.add(c11432k);
                    C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
                    C10525d0 c10525d02 = new C10525d0(j8);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new C11436o(5.0f, 18.0f));
                    arrayList2.add(new C11442u(14.0f));
                    arrayList2.add(new C11411A(2.0f));
                    arrayList2.add(new C11442u(-14.0f));
                    arrayList2.add(c11432k);
                    C11427f.m18650a(c11427f, arrayList2, 0, c10525d02);
                    c11428g = c11427f.m18651b();
                    AbstractC1957d.f7069d = c11428g;
                }
                AbstractC4239F0.m7398b(c11428g, "Downloaded — remove from this device", AbstractC6079e.m10221l(c7735n, f10), c3693q.m6864f(c4370i0.f16768a), c5155q2, 48, 0);
                c5155q2.m8536q(false);
            }
        }
        return C0900B.f3255a;
    }
}
