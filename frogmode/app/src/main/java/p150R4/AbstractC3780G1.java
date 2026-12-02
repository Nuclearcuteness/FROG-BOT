package p150R4;

import android.content.Context;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.C6066b;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.semantics.ClearAndSetSemanticsElement;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import com.frogmode.skeleton.R;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0230g;
import p008B.C0265x0;
import p008B.C0269z0;
import p015B6.C0374l;
import p016B7.C0385a;
import p039E4.AbstractC0802E;
import p039E4.AbstractC0855q;
import p039E4.C0812O;
import p039E4.C0814Q;
import p039E4.C0827c;
import p039E4.C0844k0;
import p039E4.C0853p;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1031j;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p058G5.AbstractC1302e;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1640s0;
import p085J7.AbstractC1965l;
import p091K4.C1995A1;
import p091K4.C2172Ma;
import p091K4.C2294V9;
import p091K4.C2492k2;
import p091K4.C2620t4;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p109M4.C3010F;
import p109M4.C3011G;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3019O;
import p109M4.C3020P;
import p109M4.C3036d;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.C3172c;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p125O4.C3250A;
import p125O4.C3418n;
import p125O4.C3419n0;
import p125O4.EnumC3394i0;
import p125O4.EnumC3413m;
import p129P.AbstractC3488b;
import p133P4.C3518i;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3622c;
import p137Q0.C3625f;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3695s;
import p141Q4.C3699w;
import p153R7.AbstractC4002a;
import p159S4.C4195v1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4288P1;
import p162T.AbstractC4352e2;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4389m;
import p162T.AbstractC4425t0;
import p162T.C4224C0;
import p162T.C4228D;
import p162T.C4255I1;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4860i;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p244c1.AbstractC6463r;
import p244c1.C6450e;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p278g1.C7388o;
import p282g5.AbstractC7501g;
import p282g5.AbstractC7504j;
import p290h4.AbstractC7585p;
import p290h4.AbstractC7594y;
import p290h4.C7583n;
import p293h7.AbstractC7635F;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p333m0.C10097a;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p380r4.C10780g;
import p380r4.C10781h;
import p399u.AbstractC11155I;
import p404u4.InterfaceC11312e;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p407v.C11335G;
import p407v.C11341J;
import p407v.C11363c;
import p408v0.C11428g;
import p415w.C11633D0;
import p437y4.C12189b;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: R4.G1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3780G1 {

    /* renamed from: a */
    public static final int[] f13677a = {380, 510, 440, 610};

    /* renamed from: b */
    public static final float[] f13678b = {0.95f, 0.55f, 0.8f, 0.45f};

    /* renamed from: A */
    public static final void m6985A(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(-343164344);
        if (((i8 | 6) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            interfaceC7738q = C7735n.f31624m;
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            InterfaceC7738q m10222m = AbstractC6079e.m10222m(interfaceC7738q, 29, 15);
            c5155q.m8506Y(5004770);
            boolean m8518f = c5155q.m8518f(j8);
            Object m8497O = c5155q.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new C2620t4(9, j8);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10222m);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3857a(interfaceC7738q, i8, 2);
        }
    }

    /* renamed from: B */
    public static final void m6986B(final String str, final String str2, final String str3, final EnumC12436d enumC12436d, final String str4, final Double d8, final boolean z8, final boolean z9, final long j8, final float f8, C5155q c5155q, final int i8) {
        C7729h c7729h;
        C5155q c5155q2;
        C2792A c2792a;
        Object obj;
        C0911j c0911j;
        long j9;
        long m17061c;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-1031117357);
        int i9 = i8 | (c5155q3.m8520g(str) ? 4 : 2) | (c5155q3.m8520g(str2) ? 32 : 16) | (c5155q3.m8520g(str3) ? 256 : 128) | (c5155q3.m8516e(enumC12436d == null ? -1 : enumC12436d.ordinal()) ? 2048 : 1024) | (c5155q3.m8520g(str4) ? 16384 : 8192) | (c5155q3.m8520g(d8) ? 131072 : 65536) | (c5155q3.m8522h(z8) ? 1048576 : 524288) | (c5155q3.m8522h(z9) ? 8388608 : 4194304) | (c5155q3.m8518f(j8) ? 67108864 : 33554432) | (c5155q3.m8514d(f8) ? 536870912 : 268435456);
        if ((i9 & 306783379) == 306783378 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            C7729h c7729h2 = C7723b.f31609w;
            C7735n c7735n = C7735n.f31624m;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h2, c5155q3, 48);
            int i10 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q3, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
            float f9 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n, 84, 120), AbstractC1523g.m3266b(f9));
            long j10 = C10548x.f44717e;
            long m17061c2 = C10548x.m17061c(0.08f, j10);
            C2792A c2792a2 = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c2, c2792a2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10176b);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
            AbstractC7585p.m13184c(str2, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q3, ((i9 >> 3) & 14) | 1573296, 4024);
            c5155q3.m8536q(true);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, 18, 0.0f, f8, 0.0f, 10);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
            int i12 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10201l);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n3);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q3, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c3);
            AbstractC4237E3.m7395b(str, null, j10, AbstractC3488b.m6368I(24), C4871t.f19476w, null, 0L, null, AbstractC3488b.m6368I(28), 2, false, 2, 0, null, null, c5155q3, (i9 & 14) | 200064, 3126, 119762);
            c5155q3.m8506Y(684311674);
            if (str3 == null || AbstractC7049p.m12354c1(str3)) {
                c7729h = c7729h2;
                c5155q2 = c5155q3;
                c2792a = c2792a2;
            } else {
                c7729h = c7729h2;
                c2792a = c2792a2;
                AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), C10548x.m17061c(0.62f, j10), AbstractC3488b.m6368I(14), null, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, ((i9 >> 6) & 14) | 3504, 3072, 122864);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            Iterator it = AbstractC3838V0.f13944a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((C3831T1) obj).f13916a.equals(str4)) {
                        break;
                    }
                }
            }
            C3831T1 c3831t1 = (C3831T1) obj;
            if (c3831t1 == null || enumC12436d == null) {
                c0911j = z9 ? new C0911j(AbstractC1302e.m2744z(), "Watched") : z8 ? new C0911j(AbstractC4587d.m7652n(), "On your watchlist") : new C0911j(AbstractC4002a.m7173o(), "Not on your list yet");
            } else {
                c0911j = new C0911j(c3831t1.f13918c, AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{c3831t1.f13917b + " on " + enumC12436d.f52431m, d8 != null ? AbstractC5147m.m8442m(AbstractC0802E.m1837c(d8.doubleValue()), " / 10") : null}), " · ", null, null, 0, null, null, 62));
            }
            C11428g c11428g = (C11428g) c0911j.f3268m;
            String str5 = (String) c0911j.f3269n;
            boolean z10 = c3831t1 != null || z8 || z9;
            C1522f m3266b = AbstractC1523g.m3266b(8);
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6075a.m10201l(c7735n, 0.0f, f9, 0.0f, 0.0f, 13), m3266b);
            if (z10) {
                j9 = j8;
                m17061c = C10548x.m17061c(0.24f, j9);
            } else {
                j9 = j8;
                m17061c = C10548x.m17061c(0.1f, C10548x.f44717e);
            }
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N2, m17061c, c2792a), 1, z10 ? C10548x.m17061c(0.5f, j9) : C10548x.m17061c(0.22f, C10548x.f44717e), m3266b), 10, 5);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q2, 48);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n4);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i5);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c4);
            long j11 = C10548x.f44717e;
            AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 15), j11, c5155q2, 3504, 0);
            AbstractC4237E3.m7395b(str5, AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), j11, AbstractC3488b.m6368I(13), C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200112, 0, 131024);
            c5155q3 = c5155q;
            AbstractC5147m.m8422A(c5155q3, true, true, true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, str2, str3, enumC12436d, str4, d8, z8, z9, j8, f8, i8) { // from class: R4.c3

                /* renamed from: m */
                public final /* synthetic */ String f14095m;

                /* renamed from: n */
                public final /* synthetic */ String f14096n;

                /* renamed from: o */
                public final /* synthetic */ String f14097o;

                /* renamed from: p */
                public final /* synthetic */ EnumC12436d f14098p;

                /* renamed from: q */
                public final /* synthetic */ String f14099q;

                /* renamed from: r */
                public final /* synthetic */ Double f14100r;

                /* renamed from: s */
                public final /* synthetic */ boolean f14101s;

                /* renamed from: t */
                public final /* synthetic */ boolean f14102t;

                /* renamed from: u */
                public final /* synthetic */ long f14103u;

                /* renamed from: v */
                public final /* synthetic */ float f14104v;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    long j12 = this.f14103u;
                    float f10 = this.f14104v;
                    AbstractC3780G1.m6986B(this.f14095m, this.f14096n, this.f14097o, this.f14098p, this.f14099q, this.f14100r, this.f14101s, this.f14102t, j12, f10, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: C */
    public static final void m6987C(String str, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        String str2;
        C5155q c5155q2;
        C1001N c1001n = C1029i.f3680b;
        c5155q.m8509a0(742449257);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            str2 = str;
            c5155q2 = c5155q;
        } else {
            c5155q.m8507Z(236159766);
            str2 = str;
            c5155q2 = c5155q;
            C7583n m13187f = AbstractC7585p.m13187f(str2, AbstractC7585p.m13186e(AbstractC7594y.f31349a, c5155q), C7583n.f31306F, null, c1001n, AbstractC7585p.f31323b, c5155q2, 24648, 0);
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            C5112U c5112u = C5145l.f20694a;
            if (m507h == c5112u) {
                m507h = new C3906j3(0);
                c5155q2.m8525i0(m507h);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(interfaceC7738q, (InterfaceC5042c) m507h);
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(m13187f);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == c5112u) {
                m8497O = new C0158f(22, m13187f);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC4759u.m7893n(c5155q2, AbstractC6092a.m10252a(m10266a, (InterfaceC5042c) m8497O));
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(str2, interfaceC7738q, i8, 4);
        }
    }

    /* renamed from: D */
    public static final void m6988D(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        c5155q.m8509a0(463924659);
        int i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9 | (c5155q.m8522h(z8) ? 32 : 16) | 384;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            interfaceC7738q = C7735n.f31624m;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a(1.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c = (C11363c) m8497O;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i8);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = ((i10 & 14) == 4) | c5155q.m8524i(c11363c);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C3847X1(i8, null, c11363c);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            long m16895e = AbstractC10513V.m16895e(z8 ? 4288374783L : 4283223415L);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(c11363c) | c5155q.m8518f(m16895e);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C3839V1(c11363c, m16895e, 0);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O3, c5155q, fillElement);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3843W1(i8, z8, interfaceC7738q, i9);
        }
    }

    /* renamed from: E */
    public static final void m6989E(long j8, Integer num, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        String str;
        String m2306R0;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-509443305);
        int i9 = i8 | (c5155q2.m8518f(j8) ? 4 : 2) | (c5155q2.m8520g(num) ? 32 : 16) | (c5155q2.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            long m7024g0 = j8 - m7024g0(j8, c5155q2, i9 & 14);
            if (m7024g0 < 0) {
                m7024g0 = 0;
            }
            if (m7024g0 <= 0) {
                if (num == null || (str = AbstractC0203L.m513n("EPISODE ", num.intValue(), " IS OUT")) == null) {
                    str = "THE NEXT EPISODE IS OUT";
                }
            } else if (num != null) {
                str = "EPISODE " + num + " WILL BE RELEASED IN";
            } else {
                str = "THE NEXT EPISODE WILL BE RELEASED IN";
            }
            if (m7024g0 <= 0) {
                m2306R0 = "AVAILABLE NOW";
            } else {
                long j9 = m7024g0 < 0 ? 0L : m7024g0;
                long j10 = j9 / 86400;
                long j11 = (j9 % 86400) / 3600;
                long j12 = (j9 % 3600) / 60;
                long j13 = j9 % 60;
                C1326d m7859A = AbstractC4759u.m7859A();
                if (j10 > 0) {
                    m7859A.add(new C0911j(Long.valueOf(j10), j10 == 1 ? "DAY" : "DAYS"));
                }
                if (j10 > 0 || j11 > 0) {
                    m7859A.add(new C0911j(Long.valueOf(j11), j11 == 1 ? "HR" : "HRS"));
                }
                if (j10 > 0 || j11 > 0 || j12 > 0) {
                    m7859A.add(new C0911j(Long.valueOf(j12), j12 == 1 ? "MIN" : "MINS"));
                }
                m7859A.add(new C0911j(Long.valueOf(j13), j13 == 1 ? "SEC" : "SECS"));
                m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), " ", null, null, 0, null, new C3518i(22), 30);
            }
            String str2 = m2306R0;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), AbstractC1523g.m3266b(12)), AbstractC7504j.m13026d(c5155q2), AbstractC10513V.f44630a), 18, 14);
            c5155q2.m8506Y(-1633490746);
            boolean m8518f = c5155q2.m8518f(m7024g0) | ((i9 & 112) == 32);
            Object m8497O = c5155q2.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new C3792J1(m7024g0, num);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AtomicInteger atomicInteger = AbstractC3225m.f11625a;
            InterfaceC7738q mo483j = m10198i.mo483j(new ClearAndSetSemanticsElement((InterfaceC5042c) m8497O));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(6), C7723b.f31612z, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(str, null, AbstractC7504j.m13023a(c5155q2).f30949b, 0L, C4871t.f19474u, null, AbstractC3488b.m6367H(1.2d), new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q2, 12779520, 0, 64858);
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13028f(c5155q2), 0L, C4871t.f19475v, null, AbstractC3488b.m6367H(0.6d), new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16147h, c5155q2, 12779520, 0, 64858);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3924n1(j8, num, interfaceC7738q, i8);
        }
    }

    /* renamed from: F */
    public static final void m6990F(String str, List list, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(list, "options");
        AbstractC5444k.m9028h(interfaceC5042c, "onSelect");
        c5155q2.m8509a0(579438910);
        if (((i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8524i(list) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q2.m8520g(interfaceC7738q) ? 2048 : 1024)) & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, interfaceC7738q);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6079e.m10214e(c7735n, 1.0f), m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q2, 6, 4);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3019O(29, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(m6856a, false, null, null, (InterfaceC5040a) m8497O2, 7), AbstractC1523g.m3265a(), m6858c.m6859a(((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q2.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-542163907, new C3885f2(m6858c, str, 0), c5155q2), c5155q2, 12582912, 112);
            boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                m8497O3 = new C3880e2(0, interfaceC5122Z);
                c5155q2.m8525i0(m8497O3);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
            }
            c5155q2.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O3, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(2085704307, new C3900i2(list, interfaceC5042c, interfaceC5122Z, 0), c5155q2), c5155q, 48, 2044);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3865b2(str, list, interfaceC5042c, interfaceC7738q, i8, 0);
        }
    }

    /* renamed from: G */
    public static final void m6991G(InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(310749019);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31609w, c5155q, 54);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c6928a.mo360e(C0269z0.f889a, c5155q, 54);
            c5155q.m8536q(true);
        }
        InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(i8, i9, 3, interfaceC7738q2, c6928a);
        }
    }

    /* renamed from: H */
    public static final void m6992H(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, String str, boolean z8) {
        int i9;
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q.m8509a0(866075825);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i10 = i9 | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4389m.m7495b(AbstractC6929b.m12224b(229166817, new C3018N(str, 1), c5155q), interfaceC5040a, null, null, AbstractC6929b.m12224b(423316317, new C3020P(2, z8), c5155q), false, null, null, c5155q, ((i10 >> 3) & 112) | 24582, 492);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3860a2(str, z8, interfaceC5040a, i8, 0);
        }
    }

    /* renamed from: I */
    public static final void m6993I(String str, C5155q c5155q, int i8) {
        c5155q.m8509a0(189405831);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = 12;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10200k(C7735n.f31624m, f8, 8, f8, 4), ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 6, 0, 65528);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 0, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b2  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6994J(int i8, int i9, InterfaceC5042c interfaceC5042c, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, String str2, String str3) {
        int i10;
        String str4;
        String str5;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(str, "value");
        AbstractC5444k.m9028h(interfaceC5042c, "onValueChange");
        c5155q.m8509a0(-1925068189);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            str4 = str2;
            i10 |= c5155q.m8520g(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8520g("Clear search") ? 2048 : 1024;
        }
        int i12 = i9 & 16;
        if (i12 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 16384 : 8192;
        }
        int i13 = i9 & 32;
        if (i13 != 0) {
            i10 |= 196608;
        } else if ((i8 & 196608) == 0) {
            str5 = str3;
            i10 |= c5155q.m8520g(str5) ? 131072 : 65536;
            i11 = i10;
            if ((74899 & i11) == 74898 || !c5155q.m8487E()) {
                InterfaceC7738q interfaceC7738q3 = i12 == 0 ? C7735n.f31624m : interfaceC7738q;
                String str6 = i13 == 0 ? null : str5;
                c5155q.m8506Y(1140381976);
                if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                    m6997M(i11 & 65534, 0, interfaceC5042c, c5155q, interfaceC7738q3, str, str4, "Clear search");
                    c5155q.m8536q(false);
                    C5154p0 m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                        m8541v.f20721d = new C3910k2(str, interfaceC5042c, str2, interfaceC7738q3, str6, i8, i9, 0);
                        return;
                    }
                    return;
                }
                str5 = str6;
                Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                C5112U c5112u = C5145l.f20694a;
                if (m507h == c5112u) {
                    m507h = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q.m8525i0(m507h);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
                Object m507h2 = AbstractC0203L.m507h(5004770, c5155q, false);
                if (m507h2 == c5112u) {
                    m507h2 = new C3880e2(2, interfaceC5122Z);
                    c5155q.m8525i0(m507h2);
                }
                c5155q.m8536q(false);
                int i14 = i11 & 14;
                int i15 = i11 >> 3;
                m6995K(str, str2, (InterfaceC5040a) m507h2, interfaceC7738q3, c5155q, i14 | 384 | (i15 & 112) | (i15 & 7168));
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C3880e2(3, interfaceC5122Z);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    m6996L(str, interfaceC5042c, str2, str5, (InterfaceC5040a) m8497O, c5155q, i14 | 196608 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (57344 & i15));
                }
                interfaceC7738q2 = interfaceC7738q3;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
            }
            String str7 = str5;
            C5154p0 m8541v2 = c5155q.m8541v();
            if (m8541v2 != null) {
                m8541v2.f20721d = new C3910k2(str, interfaceC5042c, str2, interfaceC7738q2, str7, i8, i9, 1);
                return;
            }
            return;
        }
        str5 = str3;
        i11 = i10;
        if ((74899 & i11) == 74898) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        c5155q.m8506Y(1140381976);
        if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
        }
    }

    /* renamed from: K */
    public static final void m6995K(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(1180390018);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1522f m3265a = AbstractC1523g.m3265a();
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            AbstractC4358f3.m7462a(AbstractC6065a.m10179e(AbstractC3692p.m6856a(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 56, 0.0f, 2), m6858c, m3265a, 0.0f, c5155q, 0, 4), false, null, new C3220h(0), interfaceC5040a, 3), m3265a, m6858c.m6859a(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(-826574073, new C3920m2(m6858c, str, str2, 0), c5155q), c5155q, 12582912, 112);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3915l2(str, str2, interfaceC5040a, interfaceC7738q, i8);
        }
    }

    /* renamed from: L */
    public static final void m6996L(String str, InterfaceC5042c interfaceC5042c, String str2, String str3, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        InterfaceC5040a interfaceC5040a2;
        c5155q.m8509a0(106253806);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(str2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g("Clear search") ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(str3) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i9 |= c5155q.m8524i(interfaceC5040a) ? 131072 : 65536;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        int i10 = i9;
        if ((74899 & i10) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(1722121788, new C3925n2(0, str2), c5155q), null, null, AbstractC6929b.m12224b(2112932369, new C3930o2(str, interfaceC5042c, str2, interfaceC5040a2, str3), c5155q), c5155q, ((i10 >> 15) & 14) | 1575936, 54);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3982z(str, interfaceC5042c, str2, str3, interfaceC5040a, i8);
        }
    }

    /* renamed from: M */
    public static final void m6997M(int i8, int i9, InterfaceC5042c interfaceC5042c, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, String str2, String str3) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(str, "value");
        AbstractC5444k.m9028h(interfaceC5042c, "onValueChange");
        c5155q.m8509a0(1913473132);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(str2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8520g(str3) ? 2048 : 1024;
        }
        int i11 = i9 & 16;
        if (i11 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q3, 1.0f);
            c5155q.m8506Y(601692190);
            C6928a m12224b = str.length() > 0 ? AbstractC6929b.m12224b(-1437815212, new C3935p2(interfaceC5042c, str3), c5155q) : null;
            c5155q.m8536q(false);
            C1522f m3265a = AbstractC1523g.m3265a();
            C4255I1 c4255i1 = C4255I1.f16011a;
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC4288P1.m7427a(str, interfaceC5042c, m10214e, false, null, null, AbstractC6929b.m12224b(1092818643, new C3018N(str2, 3), c5155q), AbstractC3815P0.f13844a, m12224b, null, false, null, null, null, true, 0, 0, m3265a, C4255I1.m7403c(((C4370i0) c5155q.m8530l(c5115v0)).f16783p, ((C4370i0) c5155q.m8530l(c5115v0)).f16783p, ((C4370i0) c5155q.m8530l(c5115v0)).f16745A, C10548x.f44720h, c5155q, 2147477455), c5155q, (i10 & 14) | 113246208 | (i10 & 112), 12582912, 1965176);
            interfaceC7738q2 = interfaceC7738q3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3910k2(str, interfaceC5042c, str2, str3, interfaceC7738q2, i8, i9);
        }
    }

    /* renamed from: N */
    public static final void m6998N(String str, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "contentDescription");
        c5155q2.m8509a0(-749742616);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | 48;
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3265a(), 0.0f, c5155q2, 6, 4);
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3019O(27, interfaceC5122Z);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m6856a, false, null, null, (InterfaceC5040a) m8497O2, 7);
            c5155q2.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O3 = c5155q2.m8497O();
            if (z8 || m8497O3 == c5112u) {
                m8497O3 = new C1995A1(str, 13);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC4358f3.m7462a(AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O3), AbstractC1523g.m3265a(), m6858c.m6859a(((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16783p), m6858c.m6864f(((C10548x) c5155q2.m8530l(AbstractC4425t0.f17068a)).f44723a), 0.0f, 0.0f, null, AbstractC6929b.m12224b(658312615, new C3846X0(m6858c, 1), c5155q2), c5155q2, 12582912, 112);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            c5155q2.m8506Y(5004770);
            Object m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u) {
                m8497O4 = new C3019O(28, interfaceC5122Z);
                c5155q2.m8525i0(m8497O4);
            }
            c5155q2.m8536q(false);
            AbstractC4389m.m7494a(booleanValue, (InterfaceC5040a) m8497O4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, AbstractC6929b.m12224b(872883037, new C3905j2(c6928a, interfaceC5122Z, 0), c5155q2), c5155q, 48, 2044);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(str, interfaceC7738q2, c6928a, i8, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x007d  */
    /* JADX WARN: Type inference failed for: r12v4, types: [e0.a] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [e0.a] */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6999O(String str, C7735n c7735n, String str2, C6928a c6928a, C6928a c6928a2, C10548x c10548x, C5155q c5155q, int i8, int i9) {
        int i10;
        String str3;
        int i11;
        C6928a c6928a3;
        int i12;
        C6928a c6928a4;
        int i13;
        C10548x c10548x2;
        int i14;
        ?? r62;
        int i15;
        C1386i c1386i;
        String str4;
        C5155q c5155q2;
        String str5;
        C7735n c7735n2;
        C6928a c6928a5;
        C10548x c10548x3;
        C6928a c6928a6;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(str, "title");
        c5155q4.m8509a0(-175453517);
        if ((i8 & 6) == 0) {
            i10 = (c5155q4.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i16 = i10 | 48;
        int i17 = i9 & 4;
        if (i17 != 0) {
            i11 = i10 | 432;
            str3 = str2;
        } else {
            str3 = str2;
            i11 = i16 | (c5155q4.m8520g(str3) ? 256 : 128);
        }
        int i18 = i9 & 8;
        if (i18 != 0) {
            i12 = i11 | 3072;
            c6928a3 = c6928a;
        } else {
            c6928a3 = c6928a;
            i12 = i11 | (c5155q4.m8524i(c6928a3) ? 2048 : 1024);
        }
        int i19 = i9 & 16;
        if (i19 != 0) {
            i12 |= 24576;
        } else if ((i8 & 24576) == 0) {
            C6928a c6928a7 = c6928a2;
            i12 |= c5155q4.m8524i(c6928a7) ? 16384 : 8192;
            c6928a4 = c6928a7;
            i13 = i9 & 32;
            if (i13 == 0) {
                i12 |= 196608;
            } else if ((i8 & 196608) == 0) {
                c10548x2 = c10548x;
                i12 |= c5155q4.m8520g(c10548x2) ? 131072 : 65536;
                i14 = i12;
                if ((i14 & 74899) == 74898 || !c5155q4.m8487E()) {
                    C7735n c7735n3 = C7735n.f31624m;
                    String str6 = i17 != 0 ? null : str3;
                    r62 = i18 != 0 ? 0 : c6928a3;
                    if (i19 != 0) {
                        c6928a4 = null;
                    }
                    C10548x c10548x4 = i13 != 0 ? null : c10548x2;
                    C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
                    float f8 = 6;
                    InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC0220b.m551m(AbstractC6079e.m10214e(c7735n3, 1.0f).mo483j(c10548x4 == null ? AbstractC7501g.m13013b(c7735n3) : AbstractC6065a.m10176b(c7735n3, c10548x4.f44723a, AbstractC10513V.f44630a))), r62 != 0 ? 4 : c3679c.m6840b(), f8, c3679c.m6840b(), f8);
                    C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                    long j8 = ((C4370i0) c5155q4.m8530l(c5115v0)).f16768a;
                    int i20 = AbstractC3918m0.f14332b;
                    AbstractC5444k.m9028h(m10200k, "$this$arcadeTitleTrace");
                    InterfaceC7738q m10254c = AbstractC6092a.m10254c(m10200k, new C2620t4(5, j8));
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
                    i15 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10254c);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    C1386i c1386i2 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i2, c5155q4, m589b);
                    C1386i c1386i3 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i3, c5155q4, m8533n);
                    c1386i = C1390k.f4896g;
                    if (!c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q4, i15, c1386i);
                    }
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c);
                    c5155q4.m8506Y(-1116192321);
                    if (r62 != 0) {
                        r62.mo3i(c5155q4, Integer.valueOf((i14 >> 9) & 14));
                    }
                    c5155q4.m8536q(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(1), C7723b.f31611y, c5155q4, 6);
                    int i21 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, layoutWeightElement);
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q4, m591a);
                    AbstractC5157r.m8579d0(c1386i3, c5155q4, m8533n2);
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i21))) {
                        AbstractC10303E.m16437A(i21, c5155q4, i21, c1386i);
                    }
                    AbstractC5157r.m8579d0(c1386i4, c5155q4, m13360c2);
                    C5115V0 c5115v02 = AbstractC4277M3.f16205a;
                    C6928a c6928a8 = r62;
                    C10548x c10548x5 = c10548x4;
                    C6928a c6928a9 = c6928a4;
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q4.m8530l(c5115v02)).f16143d, c5155q, (i14 & 14) | 196608, 3120, 55262);
                    C5155q c5155q5 = c5155q;
                    c5155q5.m8506Y(8533923);
                    if (str6 == null || AbstractC7049p.m12354c1(str6)) {
                        str4 = str6;
                        c5155q2 = c5155q5;
                    } else {
                        C3617M c3617m = ((C4272L3) c5155q5.m8530l(c5115v02)).f16153n;
                        str4 = str6;
                        AbstractC4237E3.m7395b(str4, null, ((C4370i0) c5155q5.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, (i14 >> 6) & 14, 3120, 55290);
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                    c5155q2.m8506Y(-1116167969);
                    ?? r12 = c6928a9;
                    if (r12 != 0) {
                        r12.mo3i(c5155q2, Integer.valueOf((i14 >> 12) & 14));
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                    str5 = str4;
                    c7735n2 = c7735n3;
                    c6928a5 = c6928a8;
                    c10548x3 = c10548x5;
                    c5155q3 = c5155q2;
                    c6928a6 = r12;
                } else {
                    c5155q4.m8500S();
                    c7735n2 = c7735n;
                    str5 = str3;
                    c6928a5 = c6928a3;
                    c10548x3 = c10548x2;
                    c5155q3 = c5155q4;
                    c6928a6 = c6928a4;
                }
                C6928a c6928a10 = c6928a6;
                C5154p0 m8541v = c5155q3.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3940q2(str, c7735n2, str5, c6928a5, c6928a10, c10548x3, i8, i9);
                    return;
                }
                return;
            }
            c10548x2 = c10548x;
            i14 = i12;
            if ((i14 & 74899) == 74898) {
            }
            C7735n c7735n32 = C7735n.f31624m;
            if (i17 != 0) {
            }
            if (i18 != 0) {
            }
            if (i19 != 0) {
            }
            if (i13 != 0) {
            }
            C3679c c3679c2 = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
            float f82 = 6;
            InterfaceC7738q m10200k2 = AbstractC6075a.m10200k(AbstractC0220b.m551m(AbstractC6079e.m10214e(c7735n32, 1.0f).mo483j(c10548x4 == null ? AbstractC7501g.m13013b(c7735n32) : AbstractC6065a.m10176b(c7735n32, c10548x4.f44723a, AbstractC10513V.f44630a))), r62 != 0 ? 4 : c3679c2.m6840b(), f82, c3679c2.m6840b(), f82);
            C5115V0 c5115v03 = AbstractC4380k0.f16860a;
            long j82 = ((C4370i0) c5155q4.m8530l(c5115v03)).f16768a;
            int i202 = AbstractC3918m0.f14332b;
            AbstractC5444k.m9028h(m10200k2, "$this$arcadeTitleTrace");
            InterfaceC7738q m10254c2 = AbstractC6092a.m10254c(m10200k2, new C2620t4(5, j82));
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
            i15 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10254c2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
            }
            C1386i c1386i22 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i22, c5155q4, m589b2);
            C1386i c1386i32 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i32, c5155q4, m8533n3);
            c1386i = C1390k.f4896g;
            if (!c5155q4.f20739O) {
            }
            AbstractC10303E.m16437A(i15, c5155q4, i15, c1386i);
            C1386i c1386i42 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i42, c5155q4, m13360c3);
            c5155q4.m8506Y(-1116192321);
            if (r62 != 0) {
            }
            c5155q4.m8536q(false);
            if (1.0f <= 0.0d) {
            }
        }
        c6928a4 = c6928a2;
        i13 = i9 & 32;
        if (i13 == 0) {
        }
        c10548x2 = c10548x;
        i14 = i12;
        if ((i14 & 74899) == 74898) {
        }
        C7735n c7735n322 = C7735n.f31624m;
        if (i17 != 0) {
        }
        if (i18 != 0) {
        }
        if (i19 != 0) {
        }
        if (i13 != 0) {
        }
        C3679c c3679c22 = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
        float f822 = 6;
        InterfaceC7738q m10200k22 = AbstractC6075a.m10200k(AbstractC0220b.m551m(AbstractC6079e.m10214e(c7735n322, 1.0f).mo483j(c10548x4 == null ? AbstractC7501g.m13013b(c7735n322) : AbstractC6065a.m10176b(c7735n322, c10548x4.f44723a, AbstractC10513V.f44630a))), r62 != 0 ? 4 : c3679c22.m6840b(), f822, c3679c22.m6840b(), f822);
        C5115V0 c5115v032 = AbstractC4380k0.f16860a;
        long j822 = ((C4370i0) c5155q4.m8530l(c5115v032)).f16768a;
        int i2022 = AbstractC3918m0.f14332b;
        AbstractC5444k.m9028h(m10200k22, "$this$arcadeTitleTrace");
        InterfaceC7738q m10254c22 = AbstractC6092a.m10254c(m10200k22, new C2620t4(5, j822));
        C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
        i15 = c5155q4.f20740P;
        InterfaceC5142j0 m8533n32 = c5155q4.m8533n();
        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q4, m10254c22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q4.m8513c0();
        if (c5155q4.f20739O) {
        }
        C1386i c1386i222 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i222, c5155q4, m589b22);
        C1386i c1386i322 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i322, c5155q4, m8533n32);
        c1386i = C1390k.f4896g;
        if (!c5155q4.f20739O) {
        }
        AbstractC10303E.m16437A(i15, c5155q4, i15, c1386i);
        C1386i c1386i422 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i422, c5155q4, m13360c32);
        c5155q4.m8506Y(-1116192321);
        if (r62 != 0) {
        }
        c5155q4.m8536q(false);
        if (1.0f <= 0.0d) {
        }
    }

    /* renamed from: P */
    public static final void m7000P(final Float f8, InterfaceC7738q interfaceC7738q, final long j8, C5155q c5155q, int i8) {
        int i9;
        boolean z8;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1000036428);
        int i10 = i8 | (c5155q2.m8520g(f8) ? 4 : 2) | (c5155q2.m8520g(interfaceC7738q) ? 32 : 16) | (c5155q2.m8518f(j8) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            float floatValue = f8 != null ? f8.floatValue() : 0.0f;
            C0385a c0385a = AbstractC11323A.f48061d;
            final InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(floatValue * 360.0f, AbstractC11365d.m18587r(400, 0, c0385a, 2), "downloadSweep", c5155q2, 3072, 20);
            c5155q2 = c5155q2;
            final C11335G m18576g = AbstractC11365d.m18576g(AbstractC11365d.m18585p("downloadSpin", c5155q2, 0), 0.0f, 360.0f, AbstractC11365d.m18584o(AbstractC11365d.m18587r(1100, 0, c0385a, 2), 1, 4), "downloadSpinAngle", c5155q2, 29112, 0);
            final long m17061c = C10548x.m17061c(0.28f, C10548x.f44717e);
            c5155q2.m8506Y(-1224400529);
            boolean m8520g = ((i10 & 896) == 256) | ((i10 & 14) == 4) | c5155q2.m8520g(m18576g) | c5155q2.m8520g(m18591b);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                i9 = i10;
                z8 = false;
                InterfaceC5042c interfaceC5042c = new InterfaceC5042c() { // from class: R4.m1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                        float m16554d = C10336f.m16554d(interfaceC10742d.mo2902c()) * 0.11f;
                        float f9 = m16554d / 2.0f;
                        long m16043J = AbstractC10102f.m16043J(C10336f.m16555e(interfaceC10742d.mo2902c()) - m16554d, C10336f.m16552b(interfaceC10742d.mo2902c()) - m16554d);
                        interfaceC10742d.mo2895M(m17061c, 0.0f, 360.0f, AbstractC10102f.m16042I(f9, f9), m16043J, new C10746h(m16554d, 0.0f, 1, 0, 26));
                        Float f10 = f8;
                        interfaceC10742d.mo2895M(j8, f10 == null ? ((Number) m18576g.f48090p.getValue()).floatValue() - 90.0f : -90.0f, f10 == null ? 90.0f : ((Number) m18591b.getValue()).floatValue(), AbstractC10102f.m16042I(f9, f9), m16043J, new C10746h(m16554d, 0.0f, 1, 0, 26));
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(interfaceC5042c);
                m8497O = interfaceC5042c;
            } else {
                i9 = i10;
                z8 = false;
            }
            c5155q2.m8536q(z8);
            AbstractC8970b.m15016a((i9 >> 3) & 14, (InterfaceC5042c) m8497O, c5155q2, interfaceC7738q);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3924n1(f8, interfaceC7738q, j8, i8);
        }
    }

    /* renamed from: Q */
    public static final void m7001Q(String str, String str2, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        C5155q c5155q2;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "description");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-1970718005);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            if (AbstractC7049p.m12354c1(str2)) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3842W0(str, str2, interfaceC5040a, i8, 2);
                    return;
                }
                return;
            }
            C11633D0 m15009J = AbstractC8970b.m15009J(c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            c5155q2 = c5155q;
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(3), AbstractC6929b.m12224b(783466580, new C3785H2(interfaceC5040a, ((C5171y) m8497O2).f20858m, m15009J, AbstractC11371g.m18591b(600.0f, null, "synopsisScrollStep", c5155q, 3078, 22), c10257p, str, str2, 0), c5155q), c5155q2, ((i9 >> 6) & 14) | 432, 0);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(5004770);
            Object m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = new C3789I2(c10257p, null);
                c5155q2.m8525i0(m8497O3);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q2, c0900b);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3842W0(str, str2, interfaceC5040a, i8, 3);
        }
    }

    /* renamed from: R */
    public static final void m7002R(final String str, final String str2, final String str3, final EnumC12436d enumC12436d, final String str4, final String str5, final boolean z8, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final InterfaceC5040a interfaceC5040a, final String str6, final ArrayList arrayList, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a2, final InterfaceC5042c interfaceC5042c2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final Double d8, final InterfaceC5040a interfaceC5040a5, final InterfaceC5040a interfaceC5040a6, final InterfaceC5040a interfaceC5040a7, C5155q c5155q, final int i8, final int i9) {
        int i10;
        int i11;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onToggleWatched");
        AbstractC5444k.m9028h(interfaceC5042c, "onToggleList");
        AbstractC5444k.m9028h(interfaceC5040a2, "onNewList");
        AbstractC5444k.m9028h(interfaceC5042c2, "onMoveTo");
        AbstractC5444k.m9028h(interfaceC5040a3, "onToggleSaved");
        AbstractC5444k.m9028h(interfaceC5040a4, "onDelete");
        AbstractC5444k.m9028h(interfaceC5040a5, "onRate");
        AbstractC5444k.m9028h(interfaceC5040a6, "onEditProgress");
        AbstractC5444k.m9028h(interfaceC5040a7, "onDismiss");
        c5155q.m8509a0(-454582952);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(str3) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8516e(enumC12436d == null ? -1 : enumC12436d.ordinal()) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8520g(str4) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i10 |= c5155q.m8520g(str5) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8522h(z8) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8522h(z9) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8522h(z10) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8522h(z11) ? 536870912 : 268435456;
        }
        int i12 = (c5155q.m8522h(z12) ? (char) 4 : (char) 2) | (c5155q.m8524i(interfaceC5040a) ? ' ' : (char) 16) | (c5155q.m8520g(str6) ? 256 : 128) | (c5155q.m8524i(arrayList) ? (char) 2048 : (char) 1024) | (c5155q.m8524i(interfaceC5042c) ? (char) 16384 : (char) 8192) | (c5155q.m8524i(interfaceC5040a2) ? (char) 0 : (char) 0) | (c5155q.m8524i(interfaceC5042c2) ? (char) 0 : (char) 0) | (c5155q.m8524i(interfaceC5040a3) ? (char) 0 : (char) 0) | (c5155q.m8524i(interfaceC5040a4) ? (char) 0 : (char) 0) | (c5155q.m8520g(d8) ? (char) 0 : (char) 0);
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8524i(interfaceC5040a5) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a6) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8524i(interfaceC5040a7) ? 256 : 128;
        }
        int i13 = i11;
        if ((i10 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i13 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean z13 = ((29360128 & i10) == 8388608) | ((i13 & 896) == 256);
            Object m8497O2 = c5155q.m8497O();
            if (z13 || m8497O2 == c5112u) {
                m8497O2 = new C3011G(z9, interfaceC5040a7, 1);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC6463r.m11186f((InterfaceC5040a) m8497O2, new C7388o(3), AbstractC6929b.m12224b(640310831, new C3886f3(str2, enumC12436d, str, str3, str4, d8, z10, z12, j8, arrayList, z9, interfaceC5042c, interfaceC5040a2, str6, c10257p, interfaceC5040a, z11, interfaceC5040a3, interfaceC5040a7, str5, interfaceC5042c2, interfaceC5040a5, interfaceC5040a6, interfaceC5040a4, z8), c5155q), c5155q, 432, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.X2
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i9);
                    ArrayList arrayList2 = arrayList;
                    InterfaceC5040a interfaceC5040a8 = interfaceC5040a6;
                    InterfaceC5040a interfaceC5040a9 = interfaceC5040a7;
                    AbstractC3780G1.m7002R(str, str2, str3, enumC12436d, str4, str5, z8, z9, z10, z11, z12, interfaceC5040a, str6, arrayList2, interfaceC5042c, interfaceC5040a2, interfaceC5042c2, interfaceC5040a3, interfaceC5040a4, d8, interfaceC5040a5, interfaceC5040a8, interfaceC5040a9, (C5155q) obj, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: S */
    public static final void m7003S(ArrayList arrayList, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        c5155q.m8509a0(1803758752);
        int i9 = i8 | (c5155q.m8524i(arrayList) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long m17061c = C10548x.m17061c(0.55f, C10548x.f44717e);
            long m6368I = AbstractC3488b.m6368I(11);
            C4871t c4871t = C4871t.f19475v;
            long m6367H = AbstractC3488b.m6367H(1.6d);
            C7735n c7735n = C7735n.f31624m;
            AbstractC4237E3.m7395b("MY LISTS", AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13), m17061c, m6368I, c4871t, null, m6367H, null, 0L, 0, false, 0, 0, null, null, c5155q, 12783030, 0, 130896);
            float f8 = 10;
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, f8));
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3844W2(c10257p, 1);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10214e, (InterfaceC5042c) m8497O2));
            C0230g m577h = AbstractC0240l.m577h(f8);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = ((i9 & 112) == 32) | c5155q.m8524i(arrayList) | ((i9 & 896) == 256) | ((i9 & 7168) == 2048);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == c5112u) {
                C3856Z2 c3856z2 = new C3856Z2(arrayList, z8, c10257p, interfaceC5042c, interfaceC5040a);
                c5155q.m8525i0(c3856z2);
                m8497O3 = c3856z2;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10182a, null, null, false, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24576, 238);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(arrayList, z8, interfaceC5042c, interfaceC5040a, i8, 0);
        }
    }

    /* renamed from: T */
    public static final void m7004T(Media media, InterfaceC7738q interfaceC7738q, int i8, int i9, String str, C5155q c5155q, int i10) {
        int i11;
        int i12;
        AbstractC5444k.m9028h(media, "media");
        c5155q.m8509a0(278462607);
        int i13 = (c5155q.m8524i(media) ? 4 : 2) | i10 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16) | 384;
        if ((i10 & 24576) == 0) {
            i13 |= c5155q.m8520g(str) ? 16384 : 8192;
        }
        if ((i13 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            i11 = i8;
            i12 = i9;
        } else {
            c5155q.m8502U();
            int i14 = i10 & 1;
            C7735n c7735n = C7735n.f31624m;
            if (i14 == 0 || c5155q.m8485C()) {
                i11 = 56;
            } else {
                c5155q.m8500S();
                i11 = i8;
            }
            c5155q.m8537r();
            String best = media.getCoverImage().getBest();
            InterfaceC7738q m13013b = AbstractC7501g.m13013b(AbstractC10102f.m16048O(interfaceC7738q));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m13013b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C6076b c6076b = C6076b.f24403a;
            if (str != null) {
                c5155q.m8506Y(-1214244623);
                m6987C(str, AbstractC6079e.f24408c, c5155q, ((i13 >> 12) & 14) | 48);
                c5155q.m8536q(false);
                i12 = i9;
            } else if (best != null) {
                c5155q.m8506Y(-1214112005);
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q.m8506Y(5004770);
                boolean m8520g = c5155q.m8520g(best);
                Object m8497O = c5155q.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8520g || m8497O == c5112u) {
                    C10780g c10780g = new C10780g(context);
                    c10780g.f45883c = best;
                    c10780g.m17338b(320, 480);
                    c10780g.f45889i = InterfaceC11312e.f48033a;
                    m8497O = c10780g.m17337a();
                    c5155q.m8525i0(m8497O);
                }
                C10781h c10781h = (C10781h) m8497O;
                c5155q.m8536q(false);
                FillElement fillElement = AbstractC6079e.f24408c;
                c5155q.m8506Y(1849434622);
                Object m8497O2 = c5155q.m8497O();
                if (m8497O2 == c5112u) {
                    m8497O2 = new C3518i(29);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC7585p.m13184c(c10781h, null, AbstractC6096a.m10266a(fillElement, (InterfaceC5042c) m8497O2), null, C1029i.f3679a, c5155q, 1573296, 4024);
                AbstractC0254s.m583a(AbstractC6065a.m10176b(fillElement, C10548x.m17061c(0.3f, C10548x.f44714b), AbstractC10513V.f44630a), c5155q, 6);
                i12 = i9;
                AbstractC7585p.m13184c(best, null, AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10212c(AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31604r), 0.0f, i12, i11, 24, 1), 1.0f), 0.6666667f), AbstractC1523g.m3266b(14)), null, C1029i.f3680b, c5155q, 1572912, 4024);
                c5155q.m8536q(false);
            } else {
                i12 = i9;
                c5155q.m8506Y(-1212914599);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3901i3(media, interfaceC7738q, i11, i12, str, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011b  */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7005U(final C11428g c11428g, final String str, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, final boolean z10, C5155q c5155q, final int i8, final int i9) {
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        InterfaceC5122Z interfaceC5122Z;
        long m17061c;
        long m17061c2;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z2;
        int i12;
        C7735n c7735n;
        float f8;
        long j8;
        final boolean z13;
        final boolean z14;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1232654336);
        int i13 = (c5155q2.m8520g(c11428g) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            i13 |= c5155q2.m8520g(str) ? 32 : 16;
        }
        int i14 = i13 | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i14 |= c5155q2.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        int i15 = i9 & 16;
        if (i15 != 0) {
            i10 = i14 | 24576;
            z11 = z8;
        } else {
            z11 = z8;
            i10 = i14 | (c5155q2.m8522h(z11) ? 16384 : 8192);
        }
        int i16 = i9 & 32;
        if (i16 != 0) {
            i11 = i10 | 196608;
            z12 = z9;
        } else {
            z12 = z9;
            i11 = i10 | (c5155q2.m8522h(z12) ? 131072 : 65536);
        }
        int i17 = i11 | (c5155q2.m8522h(z10) ? 1048576 : 524288) | 12582912;
        if ((i17 & 4793491) == 4793490 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            z13 = z11;
            z14 = z12;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            boolean z15 = i15 != 0 ? false : z11;
            boolean z16 = i16 != 0 ? false : z12;
            c5155q2.m8506Y(1849434622);
            Object m8497O2 = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            long j9 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a;
            float f9 = 14;
            C1522f m3266b = AbstractC1523g.m3266b(f9);
            if (z15) {
                m17061c2 = C10548x.m17061c(0.24f, j9);
                interfaceC5122Z = interfaceC5122Z3;
            } else if (((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                interfaceC5122Z = interfaceC5122Z3;
                m17061c2 = C10548x.m17061c(0.16f, C10548x.f44717e);
            } else {
                interfaceC5122Z = interfaceC5122Z3;
                m17061c = C10548x.m17061c(0.08f, C10548x.f44717e);
                long m17061c3 = !z15 ? C10548x.m17061c(0.5f, j9) : C10548x.m17061c(0.16f, C10548x.f44717e);
                long j10 = C10548x.f44717e;
                InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6079e.m10216g(interfaceC7738q, 52), (!z10 || z16) ? 1.0f : 0.5f);
                c5155q2.m8506Y(5004770);
                m8497O = c5155q2.m8497O();
                if (m8497O != c5112u) {
                    interfaceC5122Z2 = interfaceC5122Z;
                    m8497O = new C3010F(4, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O);
                } else {
                    interfaceC5122Z2 = interfaceC5122Z;
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC7739r.m13358a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6848a(AbstractC6093a.m10258c(m11426u, (InterfaceC5042c) m8497O), ((Boolean) interfaceC5122Z2.getValue()).booleanValue(), m3266b, AbstractC3682f.f13376f, c5155q2, 3072, 0), m3266b), m17061c, AbstractC10513V.f44630a), 1, m17061c3, m3266b), new C6066b(z10, str, new C3220h(0), interfaceC5040a)), f9, 0.0f, 2);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q2, 54);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                if (z16) {
                    c7735n = c7735n2;
                    f8 = 1.0f;
                    c5155q2.m8506Y(1543028888);
                    AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 20), j10, c5155q, (i17 & 14) | 432, 0);
                    j8 = j10;
                    c5155q.m8536q(false);
                } else {
                    c5155q2.m8506Y(1542905167);
                    c7735n = c7735n2;
                    f8 = 1.0f;
                    AbstractC4352e2.m7457b(2, 0, 390, 24, j10, 0L, c5155q2, AbstractC6079e.m10221l(c7735n2, 18));
                    j8 = j10;
                    c5155q2.m8536q(false);
                }
                long j11 = j8;
                long m6368I = AbstractC3488b.m6368I(14);
                C4871t c4871t = C4871t.f19474u;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, 8, 0.0f, 0.0f, 0.0f, 14);
                if (f8 > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                C7735n c7735n3 = c7735n;
                AbstractC4237E3.m7395b(str, m10201l.mo483j(new LayoutWeightElement(f8, false)), j11, m6368I, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, ((i17 >> 3) & 14) | 199680, 3120, 120784);
                c5155q2 = c5155q;
                c5155q2.m8506Y(742525007);
                if (z15) {
                    AbstractC4239F0.m7398b(AbstractC1965l.m4121q(), "Current", AbstractC6079e.m10221l(c7735n3, 16), j11, c5155q2, 3504, 0);
                }
                c5155q2.m8536q(false);
                c5155q2.m8536q(true);
                z13 = z15;
                z14 = z16;
            }
            m17061c = m17061c2;
            if (!z15) {
            }
            long j102 = C10548x.f44717e;
            InterfaceC7738q m11426u2 = AbstractC6513v.m11426u(AbstractC6079e.m10216g(interfaceC7738q, 52), (!z10 || z16) ? 1.0f : 0.5f);
            c5155q2.m8506Y(5004770);
            m8497O = c5155q2.m8497O();
            if (m8497O != c5112u) {
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10199j2 = AbstractC6075a.m10199j(AbstractC7739r.m13358a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6848a(AbstractC6093a.m10258c(m11426u2, (InterfaceC5042c) m8497O), ((Boolean) interfaceC5122Z2.getValue()).booleanValue(), m3266b, AbstractC3682f.f13376f, c5155q2, 3072, 0), m3266b), m17061c, AbstractC10513V.f44630a), 1, m17061c3, m3266b), new C6066b(z10, str, new C3220h(0), interfaceC5040a)), f9, 0.0f, 2);
            C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q2, 54);
            i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10199j2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
            if (z16) {
            }
            long j112 = j8;
            long m6368I2 = AbstractC3488b.m6368I(14);
            C4871t c4871t2 = C4871t.f19474u;
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n, 8, 0.0f, 0.0f, 0.0f, 14);
            if (f8 > 0.0d) {
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.Y2
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    boolean z17 = z10;
                    AbstractC3780G1.m7005U(C11428g.this, str, interfaceC5040a, interfaceC7738q, z13, z14, z17, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: V */
    public static final void m7006V(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, boolean z10, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        C5155q c5155q2;
        boolean z13;
        boolean z14;
        boolean z15;
        InterfaceC7738q interfaceC7738q3;
        c5155q.m8509a0(1761114192);
        int i12 = (c5155q.m8520g(c11428g) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            i12 |= c5155q.m8520g(str) ? 32 : 16;
        }
        int i13 = i12 | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        int i14 = i9 & 16;
        if (i14 != 0) {
            i10 = i13 | 24576;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i13 | (c5155q.m8520g(interfaceC7738q2) ? 16384 : 8192);
        }
        int i15 = i9 & 32;
        if (i15 != 0) {
            i11 = i10 | 196608;
            z11 = z8;
        } else {
            z11 = z8;
            i11 = i10 | (c5155q.m8522h(z11) ? 131072 : 65536);
        }
        int i16 = i11 | (c5155q.m8522h(z9) ? 1048576 : 524288);
        int i17 = i9 & 128;
        if (i17 != 0) {
            i16 |= 12582912;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i8 & 12582912) == 0) {
                i16 |= c5155q.m8522h(z12) ? 8388608 : 4194304;
            }
        }
        if ((i16 & 4793491) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
            z15 = z12;
            interfaceC7738q3 = interfaceC7738q2;
            z14 = z11;
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q4 = i14 != 0 ? c7735n : interfaceC7738q2;
            boolean z16 = i15 != 0 ? false : z11;
            boolean z17 = i17 != 0 ? false : z12;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            long m17061c = z17 ? C10548x.m17061c(0.1f, AbstractC7504j.f30960a) : ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? C10548x.m17061c(0.16f, C10548x.f44717e) : C10548x.m17061c(0.08f, C10548x.f44717e);
            long m17061c2 = z17 ? C10548x.m17061c(0.35f, AbstractC7504j.f30960a) : C10548x.m17061c(0.16f, C10548x.f44717e);
            long j8 = z17 ? AbstractC7504j.f30960a : C10548x.f44717e;
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6079e.m10221l(interfaceC7738q4, 44), (z9 || z16) ? 1.0f : 0.5f);
            c5155q.m8506Y(-1633490746);
            InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
            boolean z18 = (i16 & 7168) == 2048;
            Object m8497O2 = c5155q.m8497O();
            if (z18 || m8497O2 == c5112u) {
                m8497O2 = new C3927o(1, interfaceC5042c, interfaceC5122Z);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m11426u, (InterfaceC5042c) m8497O2);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C1522f c1522f = AbstractC1523g.f5359a;
            c5155q2 = c5155q;
            InterfaceC7738q m13358a = AbstractC7739r.m13358a(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c, booleanValue, c1522f, AbstractC3682f.f13376f, c5155q2, 3072, 0), c1522f), m17061c, AbstractC10513V.f44630a), 1, m17061c2, c1522f), new C6066b(z9, str, new C3220h(0), interfaceC5040a));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i18 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m13358a);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i18))) {
                AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            if (z16) {
                c5155q2.m8506Y(-1995269215);
                AbstractC4352e2.m7457b(2, 0, 390, 24, j8, 0L, c5155q2, AbstractC6079e.m10221l(c7735n, 18));
                c5155q2 = c5155q2;
                c5155q2.m8536q(false);
                z13 = true;
            } else {
                int i19 = i16;
                c5155q2.m8506Y(-1995145463);
                z13 = true;
                AbstractC4239F0.m7398b(c11428g, str, AbstractC6079e.m10221l(c7735n, 21), j8, c5155q2, (i19 & 14) | 384 | (i19 & 112), 0);
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(z13);
            z14 = z16;
            z15 = z17;
            interfaceC7738q3 = interfaceC7738q5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3866b3(c11428g, str, interfaceC5040a, interfaceC5042c, interfaceC7738q3, z14, z9, z15, i8, i9);
        }
    }

    /* renamed from: W */
    public static final void m7007W(EnumC12436d enumC12436d, boolean z8, String str, String str2, int i8, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, boolean z9, Integer num, C0854p0 c0854p0, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, String str3) {
        if (enumC12436d == null || z8 || AbstractC5444k.m9023c(str3, str)) {
            return;
        }
        interfaceC5122Z.setValue(str3);
        interfaceC5122Z2.setValue(null);
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m8452w = AbstractC5147m.m8452w("List status requested from=", str2, " service=");
        m8452w.append(enumC12436d.f52431m);
        m8452w.append(" id=");
        m8452w.append(i8);
        m8452w.append(" status=");
        m8452w.append(str3);
        c3057n0.m5415e(m8452w.toString());
        AbstractC7635F.m13243x(c10207e, null, null, new C3972x(str3, z9, i8, num, c0854p0, str2, enumC12436d, interfaceC5040a, interfaceC5040a2, interfaceC5122Z2, interfaceC5122Z, null), 3);
    }

    /* renamed from: X */
    public static final void m7008X(Integer num, C5130d0 c5130d0, int i8) {
        int intValue;
        int m8389f = c5130d0.m8389f() + i8;
        if (m8389f < 0) {
            m8389f = 0;
        }
        if (num != null && m8389f > (intValue = num.intValue())) {
            m8389f = intValue;
        }
        c5130d0.m8390g(m8389f);
    }

    /* renamed from: Y */
    public static final void m7009Y(int i8, int i9, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Double d8, C10207e c10207e, EnumC12436d enumC12436d, boolean z8) {
        if (z8) {
            return;
        }
        if (d8 == null || !AbstractC5444k.m9022b(d8, i9)) {
            interfaceC5122Z.setValue(Integer.valueOf(i9));
            interfaceC5122Z2.setValue(null);
            C3057n0 c3057n0 = C3057n0.f11008a;
            StringBuilder m8450u = AbstractC5147m.m8450u("List score requested service=", i8, enumC12436d.f52431m, " id=", " score=");
            m8450u.append(i9);
            c3057n0.m5415e(m8450u.toString());
            AbstractC7635F.m13243x(c10207e, null, null, new C3825S(i8, i9, interfaceC5040a, enumC12436d, interfaceC5122Z2, interfaceC5122Z, null), 3);
        }
    }

    /* renamed from: Z */
    public static final void m7010Z(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        String m1923d = AbstractC0855q.m1923d((String) interfaceC5122Z.getValue());
        if (m1923d == null) {
            interfaceC5122Z2.setValue("Give the list a name.");
        } else if (interfaceC5042c.mo350c(m1923d) == null) {
            interfaceC5122Z2.setValue("You already have a list called " + m1923d + ".");
        }
    }

    /* renamed from: a */
    public static final void m7011a(C3419n0 c3419n0, boolean z8, C5155q c5155q, int i8) {
        C3617M c3617m;
        boolean z9;
        boolean z10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1087753024);
        if (((i8 | (c5155q2.m8520g(c3419n0) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16)) & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            float f8 = z8 ? 30 : 42;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.m17061c(0.52f, C10548x.f44714b), AbstractC10513V.f44630a);
            C7730i c7730i = C7723b.f31603q;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(3), C7723b.f31612z, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
            if (c3419n0.f12354a == EnumC3394i0.f12264o) {
                c5155q2.m8506Y(-628670936);
                AbstractC4239F0.m7398b(AbstractC1965l.m4128y(), "Download paused", AbstractC6079e.m10221l(c7735n, f8), C10548x.f44717e, c5155q, 3120, 0);
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
                z9 = false;
            } else {
                c5155q2.m8506Y(-628371445);
                m7000P(c3419n0.f12355b, AbstractC6079e.m10221l(c7735n, f8), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, c5155q2, 0);
                Float f9 = c3419n0.f12355b;
                if (f9 == null) {
                    z9 = false;
                } else {
                    String valueOf = String.valueOf((int) (f9.floatValue() * 100));
                    if (z8) {
                        c5155q2.m8506Y(633672770);
                        c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o;
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(633776961);
                        c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
                        c5155q2.m8536q(false);
                    }
                    z9 = false;
                    AbstractC4237E3.m7395b(valueOf, null, C10548x.f44717e, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196992, 0, 65498);
                    c5155q2 = c5155q;
                }
                c5155q2.m8536q(z9);
            }
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-2073100139);
            if (z8) {
                z10 = true;
            } else {
                int ordinal = c3419n0.f12354a.ordinal();
                z10 = true;
                AbstractC4237E3.m7395b(ordinal != 0 ? ordinal != 2 ? ordinal != 3 ? "Downloading" : "Converting" : "Paused" : "Queued", null, C10548x.m17061c(0.86f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 384, 0, 65530);
                c5155q2 = c5155q;
            }
            AbstractC5147m.m8422A(c5155q2, z9, z10, z10);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3909k1(c3419n0, z8, i8, 0);
        }
    }

    /* renamed from: a0 */
    public static final String m7012a0(EnumC12436d enumC12436d) {
        int i8 = enumC12436d == null ? -1 : AbstractC3899i1.f14238a[enumC12436d.ordinal()];
        if (i8 == -1) {
            return "It stays on this device until you sign in to AniList or MyAnimeList.";
        }
        if (i8 == 1) {
            return "It syncs to your AniList account as a custom list.";
        }
        if (i8 == 2) {
            return "MyAnimeList has no custom lists, so it syncs as a tag on each title in it.";
        }
        throw new C0907f();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0317 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x045a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0225 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x025e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x029e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7013b(final int i8, final String str, final String str2, final String str3, final InterfaceC5040a interfaceC5040a, String str4, InterfaceC5040a interfaceC5040a2, C0854p0 c0854p0, boolean z8, Integer num, C5155q c5155q, final int i9, final int i10) {
        int i11;
        int i12;
        String str5;
        int i13;
        InterfaceC5040a interfaceC5040a3;
        int i14;
        C0854p0 c0854p02;
        int i15;
        int i16;
        int i17;
        Object obj;
        Iterator it;
        Object obj2;
        boolean z9;
        Object m8497O;
        boolean z10;
        Object m8497O2;
        Object m8497O3;
        boolean z11;
        Object m8497O4;
        boolean z12;
        Object m8497O5;
        boolean z13;
        Object m8497O6;
        boolean z14;
        Object m8497O7;
        boolean z15;
        Object m8497O8;
        InterfaceC5122Z interfaceC5122Z;
        C0854p0 c0854p03;
        final int i18;
        InterfaceC5122Z interfaceC5122Z2;
        Object obj3;
        boolean z16;
        String str6;
        Integer num2;
        int i19;
        C0854p0 c0854p04;
        InterfaceC5122Z interfaceC5122Z3;
        C10207e c10207e;
        int i20;
        InterfaceC5040a interfaceC5040a4;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        boolean z17;
        InterfaceC5122Z interfaceC5122Z6;
        final C0854p0 c0854p05;
        boolean m8520g;
        Object m8497O9;
        InterfaceC5042c interfaceC5042c;
        List list;
        Iterator it2;
        boolean z18;
        int i21;
        int i22;
        int i23;
        boolean z19;
        Object m8497O10;
        int i24;
        InterfaceC5042c interfaceC5042c2;
        int i25;
        int i26;
        boolean z20;
        int i27;
        final Integer num3;
        final Integer num4;
        final String str7;
        final InterfaceC5040a interfaceC5040a5;
        final boolean z21;
        final C0854p0 c0854p06;
        C0854p0 c0854p07;
        Object c3932p;
        C0854p0 c0854p08;
        InterfaceC5122Z interfaceC5122Z7;
        int i28;
        Object obj4;
        ArrayList arrayList;
        int i29;
        InterfaceC5122Z interfaceC5122Z8;
        boolean z22;
        InterfaceC5122Z interfaceC5122Z9;
        boolean z23;
        C5155q c5155q2;
        C0854p0 c0854p09;
        String str8;
        boolean z24;
        InterfaceC5040a interfaceC5040a6;
        InterfaceC5040a interfaceC5040a7;
        EnumC12436d enumC12436d;
        C0854p0 c0854p010;
        C5155q c5155q3;
        InterfaceC5122Z interfaceC5122Z10;
        String str9;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(800501194);
        if ((i10 & 1) != 0) {
            i11 = i9 | 6;
        } else if ((i9 & 6) == 0) {
            i11 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i11 = i9;
        }
        if ((i10 & 2) != 0) {
            i11 |= 48;
        } else if ((i9 & 48) == 0) {
            i11 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i10 & 4) != 0) {
            i11 |= 384;
        } else if ((i9 & 384) == 0) {
            i11 |= c5155q.m8520g(str2) ? 256 : 128;
            if ((i10 & 8) == 0) {
                i11 |= 3072;
            } else if ((i9 & 3072) == 0) {
                i11 |= c5155q.m8520g(str3) ? 2048 : 1024;
            }
            if ((i10 & 16) == 0) {
                i11 |= 24576;
            } else if ((i9 & 24576) == 0) {
                i11 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
            }
            i12 = i10 & 32;
            if (i12 == 0) {
                i11 |= 196608;
            } else if ((196608 & i9) == 0) {
                str5 = str4;
                i11 |= c5155q.m8520g(str5) ? 131072 : 65536;
                i13 = i10 & 64;
                if (i13 != 0) {
                    i11 |= 1572864;
                    interfaceC5040a3 = interfaceC5040a2;
                } else {
                    interfaceC5040a3 = interfaceC5040a2;
                    if ((i9 & 1572864) == 0) {
                        i11 |= c5155q.m8524i(interfaceC5040a3) ? 1048576 : 524288;
                    }
                }
                i14 = i10 & 128;
                if (i14 != 0) {
                    i11 |= 12582912;
                    c0854p02 = c0854p0;
                } else {
                    c0854p02 = c0854p0;
                    if ((i9 & 12582912) == 0) {
                        i11 |= c5155q.m8520g(c0854p02) ? 8388608 : 4194304;
                    }
                }
                i15 = i10 & 256;
                if (i15 != 0) {
                    i11 |= 100663296;
                } else if ((i9 & 100663296) == 0) {
                    i11 |= c5155q.m8522h(z8) ? 67108864 : 33554432;
                }
                int i30 = i11;
                i16 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i16 != 0) {
                    i30 |= 805306368;
                } else if ((i9 & 805306368) == 0) {
                    i30 |= c5155q.m8520g(num) ? 536870912 : 268435456;
                }
                i17 = i30;
                if ((i17 & 306783379) == 306783378 || !c5155q.m8487E()) {
                    String str10 = i12 != 0 ? "My list" : str5;
                    obj = C5145l.f20694a;
                    if (i13 != 0) {
                        c5155q.m8506Y(1849434622);
                        Object m8497O11 = c5155q.m8497O();
                        if (m8497O11 == obj) {
                            m8497O11 = new C2294V9(24);
                            c5155q.m8525i0(m8497O11);
                        }
                        c5155q.m8536q(false);
                        interfaceC5040a3 = (InterfaceC5040a) m8497O11;
                    }
                    if (i14 != 0) {
                        c0854p02 = null;
                    }
                    boolean z25 = i15 != 0 ? false : z8;
                    Integer num5 = i16 != 0 ? null : num;
                    EnumC12436d.f52427n.getClass();
                    final EnumC12436d m19628b = C12387i.m19628b();
                    InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C0812O.f2926n, c5155q);
                    it = ((List) AbstractC5157r.m8606z(C0812O.f2924l, c5155q).getValue()).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            if (((C0854p0) obj2).f3045a == i8) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    C0854p0 c0854p011 = (C0854p0) obj2;
                    String str11 = (String) ((Map) m8606z.getValue()).get(Integer.valueOf(i8));
                    Double d8 = (Double) ((Map) AbstractC5157r.m8606z(C0812O.f2928p, c5155q).getValue()).get(Integer.valueOf(i8));
                    c5155q.m8506Y(5004770);
                    int i31 = i17 & 14;
                    z9 = i31 == 4;
                    m8497O = c5155q.m8497O();
                    C5112U c5112u = C5112U.f20651r;
                    if (!z9 || m8497O == obj) {
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z10 = i31 == 4;
                    m8497O2 = c5155q.m8497O();
                    if (!z10 || m8497O2 == obj) {
                        m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O2;
                    c5155q.m8536q(false);
                    m8497O3 = c5155q.m8497O();
                    if (m8497O3 == obj) {
                        m8497O3 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                    }
                    C10207e c10207e2 = ((C5171y) m8497O3).f20858m;
                    c5155q.m8506Y(5004770);
                    z11 = i31 == 4;
                    m8497O4 = c5155q.m8497O();
                    if (!z11 || m8497O4 == obj) {
                        Object m8564S = AbstractC5157r.m8564S(null, c5112u);
                        c5155q.m8525i0(m8564S);
                        m8497O4 = m8564S;
                    }
                    InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O4;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z12 = i31 == 4;
                    m8497O5 = c5155q.m8497O();
                    if (!z12 || m8497O5 == obj) {
                        m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O5);
                    }
                    InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O5;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z13 = i31 == 4;
                    m8497O6 = c5155q.m8497O();
                    if (!z13 || m8497O6 == obj) {
                        m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O6);
                    }
                    InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m8497O6;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z14 = i31 == 4;
                    m8497O7 = c5155q.m8497O();
                    if (!z14 || m8497O7 == obj) {
                        m8497O7 = AbstractC5157r.m8564S(null, c5112u);
                        c5155q.m8525i0(m8497O7);
                    }
                    InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m8497O7;
                    c5155q.m8536q(false);
                    boolean z26 = ((String) interfaceC5122Z13.getValue()) == null || ((Boolean) interfaceC5122Z14.getValue()).booleanValue();
                    InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C0853p.f3040g, c5155q);
                    c5155q.m8506Y(5004770);
                    z15 = i31 == 4;
                    m8497O8 = c5155q.m8497O();
                    if (!z15 || m8497O8 == obj) {
                        m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                        c5155q.m8525i0(m8497O8);
                    }
                    InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8497O8;
                    c5155q.m8536q(false);
                    if (c0854p02 != null) {
                        C0854p0 c0854p012 = c0854p02;
                        interfaceC5122Z = interfaceC5122Z11;
                        c0854p03 = c0854p012;
                        i18 = i8;
                        interfaceC5122Z2 = interfaceC5122Z12;
                        obj3 = obj;
                        z16 = z26;
                        str6 = str11;
                        num2 = num5;
                        i19 = i17;
                        c0854p04 = c0854p011;
                        interfaceC5122Z3 = interfaceC5122Z15;
                        c10207e = c10207e2;
                        i20 = i31;
                        interfaceC5040a4 = interfaceC5040a3;
                        interfaceC5122Z4 = interfaceC5122Z14;
                        interfaceC5122Z5 = interfaceC5122Z16;
                        z17 = z25;
                        interfaceC5122Z6 = interfaceC5122Z17;
                        c0854p05 = c0854p03;
                    } else if (c0854p011 == null) {
                        C0854p0 c0854p013 = c0854p02;
                        interfaceC5122Z = interfaceC5122Z11;
                        c0854p03 = c0854p013;
                        i18 = i8;
                        interfaceC5122Z2 = interfaceC5122Z12;
                        str6 = str11;
                        num2 = num5;
                        i19 = i17;
                        c0854p04 = c0854p011;
                        obj3 = obj;
                        interfaceC5122Z3 = interfaceC5122Z15;
                        i20 = i31;
                        z16 = z26;
                        c10207e = c10207e2;
                        interfaceC5040a4 = interfaceC5040a3;
                        interfaceC5122Z4 = interfaceC5122Z14;
                        interfaceC5122Z5 = interfaceC5122Z16;
                        z17 = z25;
                        interfaceC5122Z6 = interfaceC5122Z17;
                        c0854p05 = new C0854p0(i18, 56, (Integer) null, str, str2, (String) null);
                    } else {
                        C0854p0 c0854p014 = c0854p02;
                        interfaceC5122Z = interfaceC5122Z11;
                        c0854p03 = c0854p014;
                        i18 = i8;
                        interfaceC5122Z2 = interfaceC5122Z12;
                        obj3 = obj;
                        z16 = z26;
                        str6 = str11;
                        num2 = num5;
                        i19 = i17;
                        c0854p04 = c0854p011;
                        interfaceC5122Z3 = interfaceC5122Z15;
                        c10207e = c10207e2;
                        i20 = i31;
                        interfaceC5040a4 = interfaceC5040a3;
                        interfaceC5122Z4 = interfaceC5122Z14;
                        interfaceC5122Z5 = interfaceC5122Z16;
                        z17 = z25;
                        interfaceC5122Z6 = interfaceC5122Z17;
                        c0854p05 = c0854p04;
                    }
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(c0854p05) | (i20 == 4);
                    m8497O9 = c5155q.m8497O();
                    if (!m8520g || m8497O9 == obj3) {
                        m8497O9 = new C2172Ma(c0854p05, i18, 2);
                        c5155q.m8525i0(m8497O9);
                    }
                    interfaceC5042c = (InterfaceC5042c) m8497O9;
                    c5155q.m8536q(false);
                    list = (List) AbstractC5157r.m8606z(C0814Q.f2947h, c5155q).getValue();
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((C0844k0) it2.next()).f3009a == i18) {
                                z18 = true;
                                break;
                            }
                        }
                    }
                    z18 = false;
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g2 = (i20 == 4) | c5155q.m8520g(c0854p05);
                    final InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z4;
                    int i32 = i20;
                    int i33 = i19;
                    i21 = i33 & 1879048192;
                    final boolean z27 = z16;
                    i22 = i33 & 3670016;
                    boolean m8522h = (i22 == 1048576) | m8520g2 | (i21 == 536870912) | c5155q.m8522h(z18);
                    i23 = 57344 & i33;
                    z19 = m8522h | (i23 == 16384);
                    m8497O10 = c5155q.m8497O();
                    if (!z19 || m8497O10 == obj3) {
                        final boolean z28 = z18;
                        i24 = i23;
                        interfaceC5042c2 = interfaceC5042c;
                        i25 = i21;
                        final InterfaceC5040a interfaceC5040a8 = interfaceC5040a4;
                        i26 = -1633490746;
                        final Integer num6 = num2;
                        Object obj5 = new InterfaceC5040a() { // from class: R4.l
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                C0814Q c0814q = C0814Q.f2940a;
                                C0854p0 c0854p015 = c0854p05;
                                c0814q.m1878i(new C0844k0(i18, c0854p015.f3046b, c0854p015.f3047c, c0854p015.f3048d, c0854p015.f3049e, num6), !z28);
                                interfaceC5040a8.mo15a();
                                interfaceC5040a.mo15a();
                                return C0900B.f3255a;
                            }
                        };
                        z20 = z28;
                        i27 = i22;
                        num3 = num6;
                        c5155q.m8525i0(obj5);
                        m8497O10 = obj5;
                    } else {
                        z20 = z18;
                        i24 = i23;
                        interfaceC5042c2 = interfaceC5042c;
                        i27 = i22;
                        i25 = i21;
                        i26 = -1633490746;
                        num3 = num2;
                    }
                    InterfaceC5040a interfaceC5040a9 = (InterfaceC5040a) m8497O10;
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482691915, interfaceC5122Z6)).booleanValue()) {
                        c5155q.m8506Y(i26);
                        boolean m8520g3 = c5155q.m8520g(c0854p05) | c5155q.m8520g(interfaceC5122Z6);
                        Object m8497O12 = c5155q.m8497O();
                        if (m8520g3 || m8497O12 == obj3) {
                            m8497O12 = new C0163k(c0854p05, 15, interfaceC5122Z6);
                            c5155q.m8525i0(m8497O12);
                        }
                        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O12;
                        boolean m16445I = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z6);
                        Object m8497O13 = c5155q.m8497O();
                        if (m16445I || m8497O13 == obj3) {
                            m8497O13 = new C3019O(2, interfaceC5122Z6);
                            c5155q.m8525i0(m8497O13);
                        }
                        c5155q.m8536q(false);
                        m7037q(54, 16, (InterfaceC5040a) m8497O13, interfaceC5042c3, c5155q, "New list", "Create", null);
                        c5155q.m8536q(false);
                        C5154p0 m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            final int i34 = 2;
                            final boolean z29 = z17;
                            final C0854p0 c0854p015 = c0854p03;
                            final InterfaceC5040a interfaceC5040a10 = interfaceC5040a4;
                            final String str12 = str10;
                            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.k
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj6, Object obj7) {
                                    switch (i34) {
                                        case 0:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 1:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 2:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 3:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 4:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str12, interfaceC5040a10, c0854p015, z29, num3, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    final String str13 = str10;
                    final Integer num7 = num3;
                    InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z6;
                    InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z2;
                    final boolean z30 = z17;
                    final C0854p0 c0854p016 = c0854p03;
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482706313, interfaceC5122Z)).booleanValue() && m19628b != null) {
                        c5155q.m8506Y(5004770);
                        boolean m8520g4 = c5155q.m8520g(interfaceC5122Z);
                        Object m8497O14 = c5155q.m8497O();
                        if (m8520g4 || m8497O14 == obj3) {
                            m8497O14 = new C3019O(3, interfaceC5122Z);
                            c5155q.m8525i0(m8497O14);
                        }
                        c5155q.m8536q(false);
                        m7021f(i8, str, str2, m19628b, (InterfaceC5040a) m8497O14, null, c5155q, i33 & 1022);
                        c5155q.m8536q(false);
                        C5154p0 m8541v2 = c5155q.m8541v();
                        if (m8541v2 != null) {
                            final int i35 = 3;
                            final InterfaceC5040a interfaceC5040a11 = interfaceC5040a4;
                            m8541v2.f20721d = new InterfaceC5044e() { // from class: R4.k
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj6, Object obj7) {
                                    switch (i35) {
                                        case 0:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 1:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 2:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 3:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 4:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a11, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482716604, interfaceC5122Z20)).booleanValue() && m19628b != null) {
                        c5155q.m8506Y(5004770);
                        boolean m8520g5 = c5155q.m8520g(interfaceC5122Z20);
                        Object m8497O15 = c5155q.m8497O();
                        if (m8520g5 || m8497O15 == obj3) {
                            m8497O15 = new C3019O(4, interfaceC5122Z20);
                            c5155q.m8525i0(m8497O15);
                        }
                        c5155q.m8536q(false);
                        m7017d(i8, str, str2, m19628b, (InterfaceC5040a) m8497O15, null, c5155q, i33 & 1022);
                        c5155q.m8536q(false);
                        C5154p0 m8541v3 = c5155q.m8541v();
                        if (m8541v3 != null) {
                            final int i36 = 4;
                            final InterfaceC5040a interfaceC5040a12 = interfaceC5040a4;
                            m8541v3.f20721d = new InterfaceC5044e() { // from class: R4.k
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj6, Object obj7) {
                                    switch (i36) {
                                        case 0:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 1:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 2:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 3:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 4:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str13, interfaceC5040a12, c0854p016, z30, num7, (C5155q) obj6, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482725993, interfaceC5122Z3)).booleanValue() && m19628b != null) {
                        String concat = "Remove from ".concat(m19628b.f52431m);
                        String str14 = str + " comes off your " + m19628b.f52431m + " list completely — its status, episode count and score with it, and there is no undo on either service. It leaves this device's watchlist and Continue Watching too. Downloaded episodes stay.";
                        c5155q.m8506Y(-1224400529);
                        final InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                        final C10207e c10207e3 = c10207e;
                        boolean m8520g6 = (i27 == 1048576) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8516e(m19628b.ordinal()) | c5155q.m8522h(z27) | c5155q.m8520g(interfaceC5122Z18) | c5155q.m8520g(interfaceC5122Z21) | c5155q.m8524i(c10207e3) | (i32 == 4) | ((458752 & i33) == 131072) | (i24 == 16384);
                        Object m8497O16 = c5155q.m8497O();
                        if (m8520g6 || m8497O16 == obj3) {
                            final InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z3;
                            final InterfaceC5040a interfaceC5040a13 = interfaceC5040a4;
                            c5155q3 = c5155q;
                            Object obj6 = new InterfaceC5040a() { // from class: R4.m
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    InterfaceC5122Z.this.setValue(Boolean.FALSE);
                                    EnumC12436d enumC12436d2 = m19628b;
                                    if (!z27) {
                                        Boolean bool = Boolean.TRUE;
                                        InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z18;
                                        interfaceC5122Z23.setValue(bool);
                                        InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z21;
                                        interfaceC5122Z24.setValue(null);
                                        AbstractC7635F.m13243x(c10207e3, null, null, new C3967w(i8, str13, interfaceC5040a13, interfaceC5040a, enumC12436d2, interfaceC5122Z24, interfaceC5122Z23, null), 3);
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            interfaceC5122Z10 = interfaceC5122Z22;
                            str9 = str13;
                            c5155q3.m8525i0(obj6);
                            m8497O16 = obj6;
                        } else {
                            str9 = str13;
                            interfaceC5122Z10 = interfaceC5122Z3;
                            c5155q3 = c5155q;
                        }
                        InterfaceC5040a interfaceC5040a14 = (InterfaceC5040a) m8497O16;
                        boolean m16445I2 = AbstractC10303E.m16445I(c5155q3, false, 5004770, interfaceC5122Z10);
                        Object m8497O17 = c5155q3.m8497O();
                        if (m16445I2 || m8497O17 == obj3) {
                            m8497O17 = new C3019O(5, interfaceC5122Z10);
                            c5155q3.m8525i0(m8497O17);
                        }
                        c5155q3.m8536q(false);
                        AbstractC4582z.m7604c(concat, "Delete this from your list?", str14, "Delete", interfaceC5040a14, (InterfaceC5040a) m8497O17, null, null, false, false, null, c5155q3, 3120, 1984);
                        C5155q c5155q4 = c5155q3;
                        c5155q4.m8536q(false);
                        C5154p0 m8541v4 = c5155q4.m8541v();
                        if (m8541v4 != null) {
                            final int i37 = 5;
                            final String str15 = str9;
                            final InterfaceC5040a interfaceC5040a15 = interfaceC5040a4;
                            m8541v4.f20721d = new InterfaceC5044e() { // from class: R4.k
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj62, Object obj7) {
                                    switch (i37) {
                                        case 0:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 1:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 2:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 3:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 4:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj7).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str15, interfaceC5040a15, c0854p016, z30, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z3;
                    int i38 = i8;
                    C10207e c10207e4 = c10207e;
                    InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z5;
                    int i39 = i24;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(482749171);
                    if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                        String str16 = (String) interfaceC5122Z13.getValue();
                        boolean booleanValue = ((Boolean) interfaceC5122Z18.getValue()).booleanValue();
                        boolean z31 = c0854p04 != null;
                        boolean z32 = c0854p016 != null;
                        String str17 = (String) interfaceC5122Z24.getValue();
                        List list2 = (List) m8606z2.getValue();
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        for (Iterator it3 = list2.iterator(); it3.hasNext(); it3 = it3) {
                            C0827c c0827c = (C0827c) it3.next();
                            arrayList2.add(new C0911j(c0827c.f2971a, Boolean.valueOf(m7022f0(c0827c, i38))));
                            i38 = i8;
                        }
                        c5155q.m8506Y(-1633490746);
                        InterfaceC5042c interfaceC5042c4 = interfaceC5042c2;
                        boolean m8520g7 = c5155q.m8520g(m8606z2) | c5155q.m8520g(interfaceC5042c4);
                        Object m8497O18 = c5155q.m8497O();
                        if (m8520g7 || m8497O18 == obj3) {
                            c0854p07 = c0854p016;
                            m8497O18 = new C3927o(0, interfaceC5042c4, m8606z2);
                            c5155q.m8525i0(m8497O18);
                        } else {
                            c0854p07 = c0854p016;
                        }
                        InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O18;
                        boolean m16445I3 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z19);
                        Object m8497O19 = c5155q.m8497O();
                        if (m16445I3 || m8497O19 == obj3) {
                            m8497O19 = new C3019O(6, interfaceC5122Z19);
                            c5155q.m8525i0(m8497O19);
                        }
                        InterfaceC5040a interfaceC5040a16 = (InterfaceC5040a) m8497O19;
                        c5155q.m8536q(false);
                        c5155q.m8506Y(-1224400529);
                        String str18 = str6;
                        C0854p0 c0854p017 = c0854p04;
                        boolean m8516e = (i27 == 1048576) | ((i33 & 458752) == 131072) | c5155q.m8516e(m19628b == null ? -1 : m19628b.ordinal()) | c5155q.m8522h(z27) | c5155q.m8520g(str18) | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z24) | (i32 == 4) | c5155q.m8524i(c10207e4) | ((234881024 & i33) == 67108864) | (i25 == 536870912) | c5155q.m8520g(c0854p017) | (i39 == 16384);
                        Object m8497O20 = c5155q.m8497O();
                        if (m8516e || m8497O20 == obj3) {
                            c0854p08 = c0854p07;
                            interfaceC5122Z7 = interfaceC5122Z20;
                            i28 = i39;
                            obj4 = obj3;
                            arrayList = arrayList2;
                            i29 = i33;
                            interfaceC5122Z8 = interfaceC5122Z;
                            InterfaceC5040a interfaceC5040a17 = interfaceC5040a4;
                            z22 = z27;
                            interfaceC5122Z9 = interfaceC5122Z23;
                            z23 = false;
                            c5155q2 = c5155q;
                            c0854p09 = c0854p017;
                            c3932p = new C3932p(m19628b, z22, str18, str13, i8, c10207e4, interfaceC5122Z13, interfaceC5122Z24, z30, num7, c0854p09, interfaceC5040a17, interfaceC5040a);
                            str18 = str18;
                            str8 = str13;
                            z24 = z30;
                            interfaceC5040a6 = interfaceC5040a17;
                            interfaceC5040a7 = interfaceC5040a;
                            enumC12436d = m19628b;
                            c5155q2.m8525i0(c3932p);
                        } else {
                            c0854p09 = c0854p017;
                            enumC12436d = m19628b;
                            interfaceC5040a7 = interfaceC5040a;
                            c0854p08 = c0854p07;
                            interfaceC5122Z7 = interfaceC5122Z20;
                            i28 = i39;
                            obj4 = obj3;
                            arrayList = arrayList2;
                            i29 = i33;
                            interfaceC5122Z8 = interfaceC5122Z;
                            interfaceC5040a6 = interfaceC5040a4;
                            z24 = z30;
                            interfaceC5122Z9 = interfaceC5122Z23;
                            z23 = false;
                            str8 = str13;
                            c5155q2 = c5155q;
                            c3932p = m8497O20;
                            z22 = z27;
                        }
                        c5155q2.m8536q(z23);
                        InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) ((AbstractC5442i) c3932p);
                        c5155q2.m8506Y(-1746271574);
                        boolean m8520g8 = c5155q2.m8520g(c0854p09) | ((i29 & 29360128) == 8388608) | (i28 == 16384);
                        Object m8497O21 = c5155q2.m8497O();
                        Object obj7 = obj4;
                        if (m8520g8 || m8497O21 == obj7) {
                            c0854p010 = c0854p08;
                            m8497O21 = new C2492k2(c0854p09, c0854p010, interfaceC5040a7, 3);
                            c5155q2.m8525i0(m8497O21);
                        } else {
                            c0854p010 = c0854p08;
                        }
                        InterfaceC5040a interfaceC5040a18 = (InterfaceC5040a) m8497O21;
                        InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z9;
                        boolean m16445I4 = AbstractC10303E.m16445I(c5155q2, z23, 5004770, interfaceC5122Z25);
                        Object m8497O22 = c5155q2.m8497O();
                        if (m16445I4 || m8497O22 == obj7) {
                            m8497O22 = new C3019O(7, interfaceC5122Z25);
                            c5155q2.m8525i0(m8497O22);
                        }
                        InterfaceC5040a interfaceC5040a19 = (InterfaceC5040a) m8497O22;
                        InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z8;
                        boolean m16445I5 = AbstractC10303E.m16445I(c5155q2, z23, 5004770, interfaceC5122Z26);
                        Object m8497O23 = c5155q2.m8497O();
                        if (m16445I5 || m8497O23 == obj7) {
                            m8497O23 = new C3019O(8, interfaceC5122Z26);
                            c5155q2.m8525i0(m8497O23);
                        }
                        InterfaceC5040a interfaceC5040a20 = (InterfaceC5040a) m8497O23;
                        InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z7;
                        boolean m16445I6 = AbstractC10303E.m16445I(c5155q2, z23, 5004770, interfaceC5122Z27);
                        Object m8497O24 = c5155q2.m8497O();
                        if (m16445I6 || m8497O24 == obj7) {
                            m8497O24 = new C3019O(9, interfaceC5122Z27);
                            c5155q2.m8525i0(m8497O24);
                        }
                        c5155q2.m8536q(z23);
                        final C0854p0 c0854p018 = c0854p010;
                        C5155q c5155q5 = c5155q2;
                        m7002R(str, str2, str3, enumC12436d, str18, str16, booleanValue, z22, z31, z32, z20, interfaceC5040a9, str17, arrayList, interfaceC5042c5, interfaceC5040a16, interfaceC5042c6, interfaceC5040a18, interfaceC5040a19, d8, interfaceC5040a20, (InterfaceC5040a) m8497O24, interfaceC5040a7, c5155q5, (i29 >> 3) & 1022, (i29 >> 6) & 896);
                        c5155q5.m8536q(false);
                        C5154p0 m8541v5 = c5155q5.m8541v();
                        if (m8541v5 != null) {
                            final int i40 = 0;
                            final String str19 = str8;
                            final InterfaceC5040a interfaceC5040a21 = interfaceC5040a6;
                            final boolean z33 = z24;
                            m8541v5.f20721d = new InterfaceC5044e() { // from class: R4.k
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj62, Object obj72) {
                                    switch (i40) {
                                        case 0:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 1:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 2:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 3:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        case 4:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                        default:
                                            ((Integer) obj72).intValue();
                                            AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str19, interfaceC5040a21, c0854p018, z33, num7, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    C0854p0 c0854p019 = c0854p04;
                    c5155q.m8536q(false);
                    InterfaceC5040a interfaceC5040a22 = interfaceC5040a4;
                    num4 = num7;
                    AbstractC4582z.m7608g(interfaceC5040a, null, !z27, AbstractC6929b.m12224b(1085158296, new C3937q(interfaceC5040a, str13, str, str3, str2, z27), c5155q), AbstractC6929b.m12224b(2019692331, new C3947s(c0854p019, interfaceC5040a, z27, c0854p016), c5155q), null, AbstractC6929b.m12224b(234289069, new C3962v(m19628b, z27, z20, interfaceC5040a9, i8, interfaceC5042c2, interfaceC5122Z19, str6, d8, interfaceC5122Z, interfaceC5122Z20, interfaceC5122Z23, m8606z2, interfaceC5122Z13, interfaceC5122Z24, str13, c10207e4, z30, num7, c0854p019, interfaceC5040a22, interfaceC5040a, interfaceC5122Z18), c5155q), c5155q, ((i33 >> 12) & 14) | 1600512, 34);
                    str7 = str13;
                    interfaceC5040a5 = interfaceC5040a22;
                    z21 = z30;
                    c0854p06 = c0854p016;
                } else {
                    c5155q.m8500S();
                    z21 = z8;
                    num4 = num;
                    str7 = str5;
                    interfaceC5040a5 = interfaceC5040a3;
                    c0854p06 = c0854p02;
                }
                C5154p0 m8541v6 = c5155q.m8541v();
                if (m8541v6 != null) {
                    final int i41 = 1;
                    m8541v6.f20721d = new InterfaceC5044e() { // from class: R4.k
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj62, Object obj72) {
                            switch (i41) {
                                case 0:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                                case 1:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                                case 2:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                                case 3:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                                case 4:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                                default:
                                    ((Integer) obj72).intValue();
                                    AbstractC3780G1.m7013b(i8, str, str2, str3, interfaceC5040a, str7, interfaceC5040a5, c0854p06, z21, num4, (C5155q) obj62, AbstractC5157r.m8587h0(i9 | 1), i10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            str5 = str4;
            i13 = i10 & 64;
            if (i13 != 0) {
            }
            i14 = i10 & 128;
            if (i14 != 0) {
            }
            i15 = i10 & 256;
            if (i15 != 0) {
            }
            int i302 = i11;
            i16 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i16 != 0) {
            }
            i17 = i302;
            if ((i17 & 306783379) == 306783378) {
            }
            if (i12 != 0) {
            }
            obj = C5145l.f20694a;
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            if (i15 != 0) {
            }
            if (i16 != 0) {
            }
            EnumC12436d.f52427n.getClass();
            final EnumC12436d m19628b2 = C12387i.m19628b();
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C0812O.f2926n, c5155q);
            it = ((List) AbstractC5157r.m8606z(C0812O.f2924l, c5155q).getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            C0854p0 c0854p0112 = (C0854p0) obj2;
            String str112 = (String) ((Map) m8606z3.getValue()).get(Integer.valueOf(i8));
            Double d82 = (Double) ((Map) AbstractC5157r.m8606z(C0812O.f2928p, c5155q).getValue()).get(Integer.valueOf(i8));
            c5155q.m8506Y(5004770);
            int i312 = i17 & 14;
            if (i312 == 4) {
            }
            m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (!z9) {
            }
            m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O);
            InterfaceC5122Z interfaceC5122Z112 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O2 = c5155q.m8497O();
            if (!z10) {
            }
            m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O2);
            InterfaceC5122Z interfaceC5122Z122 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
            }
            C10207e c10207e22 = ((C5171y) m8497O3).f20858m;
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O4 = c5155q.m8497O();
            if (!z11) {
            }
            Object m8564S2 = AbstractC5157r.m8564S(null, c5112u2);
            c5155q.m8525i0(m8564S2);
            m8497O4 = m8564S2;
            InterfaceC5122Z interfaceC5122Z132 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O5 = c5155q.m8497O();
            if (!z12) {
            }
            m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O5);
            InterfaceC5122Z interfaceC5122Z142 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O6 = c5155q.m8497O();
            if (!z13) {
            }
            m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O6);
            InterfaceC5122Z interfaceC5122Z152 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O7 = c5155q.m8497O();
            if (!z14) {
            }
            m8497O7 = AbstractC5157r.m8564S(null, c5112u2);
            c5155q.m8525i0(m8497O7);
            InterfaceC5122Z interfaceC5122Z162 = (InterfaceC5122Z) m8497O7;
            c5155q.m8536q(false);
            if (((String) interfaceC5122Z132.getValue()) == null) {
            }
            InterfaceC5122Z m8606z22 = AbstractC5157r.m8606z(C0853p.f3040g, c5155q);
            c5155q.m8506Y(5004770);
            if (i312 == 4) {
            }
            m8497O8 = c5155q.m8497O();
            if (!z15) {
            }
            m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
            c5155q.m8525i0(m8497O8);
            InterfaceC5122Z interfaceC5122Z172 = (InterfaceC5122Z) m8497O8;
            c5155q.m8536q(false);
            if (c0854p02 != null) {
            }
            c5155q.m8506Y(-1633490746);
            m8520g = c5155q.m8520g(c0854p05) | (i20 == 4);
            m8497O9 = c5155q.m8497O();
            if (!m8520g) {
            }
            m8497O9 = new C2172Ma(c0854p05, i18, 2);
            c5155q.m8525i0(m8497O9);
            interfaceC5042c = (InterfaceC5042c) m8497O9;
            c5155q.m8536q(false);
            list = (List) AbstractC5157r.m8606z(C0814Q.f2947h, c5155q).getValue();
            if (list instanceof Collection) {
            }
            it2 = list.iterator();
            while (it2.hasNext()) {
            }
            z18 = false;
            c5155q.m8506Y(-1224400529);
            boolean m8520g22 = (i20 == 4) | c5155q.m8520g(c0854p05);
            final InterfaceC5122Z interfaceC5122Z182 = interfaceC5122Z4;
            int i322 = i20;
            int i332 = i19;
            i21 = i332 & 1879048192;
            final boolean z272 = z16;
            i22 = i332 & 3670016;
            boolean m8522h2 = (i22 == 1048576) | m8520g22 | (i21 == 536870912) | c5155q.m8522h(z18);
            i23 = 57344 & i332;
            z19 = m8522h2 | (i23 == 16384);
            m8497O10 = c5155q.m8497O();
            if (z19) {
            }
            final boolean z282 = z18;
            i24 = i23;
            interfaceC5042c2 = interfaceC5042c;
            i25 = i21;
            final InterfaceC5040a interfaceC5040a82 = interfaceC5040a4;
            i26 = -1633490746;
            final Integer num62 = num2;
            Object obj52 = new InterfaceC5040a() { // from class: R4.l
                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    C0814Q c0814q = C0814Q.f2940a;
                    C0854p0 c0854p0152 = c0854p05;
                    c0814q.m1878i(new C0844k0(i18, c0854p0152.f3046b, c0854p0152.f3047c, c0854p0152.f3048d, c0854p0152.f3049e, num62), !z282);
                    interfaceC5040a82.mo15a();
                    interfaceC5040a.mo15a();
                    return C0900B.f3255a;
                }
            };
            z20 = z282;
            i27 = i22;
            num3 = num62;
            c5155q.m8525i0(obj52);
            m8497O10 = obj52;
            InterfaceC5040a interfaceC5040a92 = (InterfaceC5040a) m8497O10;
            if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482691915, interfaceC5122Z6)).booleanValue()) {
            }
        }
        if ((i10 & 8) == 0) {
        }
        if ((i10 & 16) == 0) {
        }
        i12 = i10 & 32;
        if (i12 == 0) {
        }
        str5 = str4;
        i13 = i10 & 64;
        if (i13 != 0) {
        }
        i14 = i10 & 128;
        if (i14 != 0) {
        }
        i15 = i10 & 256;
        if (i15 != 0) {
        }
        int i3022 = i11;
        i16 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i16 != 0) {
        }
        i17 = i3022;
        if ((i17 & 306783379) == 306783378) {
        }
        if (i12 != 0) {
        }
        obj = C5145l.f20694a;
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        if (i15 != 0) {
        }
        if (i16 != 0) {
        }
        EnumC12436d.f52427n.getClass();
        final EnumC12436d m19628b22 = C12387i.m19628b();
        InterfaceC5122Z m8606z32 = AbstractC5157r.m8606z(C0812O.f2926n, c5155q);
        it = ((List) AbstractC5157r.m8606z(C0812O.f2924l, c5155q).getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        C0854p0 c0854p01122 = (C0854p0) obj2;
        String str1122 = (String) ((Map) m8606z32.getValue()).get(Integer.valueOf(i8));
        Double d822 = (Double) ((Map) AbstractC5157r.m8606z(C0812O.f2928p, c5155q).getValue()).get(Integer.valueOf(i8));
        c5155q.m8506Y(5004770);
        int i3122 = i17 & 14;
        if (i3122 == 4) {
        }
        m8497O = c5155q.m8497O();
        C5112U c5112u22 = C5112U.f20651r;
        if (!z9) {
        }
        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O);
        InterfaceC5122Z interfaceC5122Z1122 = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O2 = c5155q.m8497O();
        if (!z10) {
        }
        m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O2);
        InterfaceC5122Z interfaceC5122Z1222 = (InterfaceC5122Z) m8497O2;
        c5155q.m8536q(false);
        m8497O3 = c5155q.m8497O();
        if (m8497O3 == obj) {
        }
        C10207e c10207e222 = ((C5171y) m8497O3).f20858m;
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O4 = c5155q.m8497O();
        if (!z11) {
        }
        Object m8564S22 = AbstractC5157r.m8564S(null, c5112u22);
        c5155q.m8525i0(m8564S22);
        m8497O4 = m8564S22;
        InterfaceC5122Z interfaceC5122Z1322 = (InterfaceC5122Z) m8497O4;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O5 = c5155q.m8497O();
        if (!z12) {
        }
        m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O5);
        InterfaceC5122Z interfaceC5122Z1422 = (InterfaceC5122Z) m8497O5;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O6 = c5155q.m8497O();
        if (!z13) {
        }
        m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O6);
        InterfaceC5122Z interfaceC5122Z1522 = (InterfaceC5122Z) m8497O6;
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O7 = c5155q.m8497O();
        if (!z14) {
        }
        m8497O7 = AbstractC5157r.m8564S(null, c5112u22);
        c5155q.m8525i0(m8497O7);
        InterfaceC5122Z interfaceC5122Z1622 = (InterfaceC5122Z) m8497O7;
        c5155q.m8536q(false);
        if (((String) interfaceC5122Z1322.getValue()) == null) {
        }
        InterfaceC5122Z m8606z222 = AbstractC5157r.m8606z(C0853p.f3040g, c5155q);
        c5155q.m8506Y(5004770);
        if (i3122 == 4) {
        }
        m8497O8 = c5155q.m8497O();
        if (!z15) {
        }
        m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u22);
        c5155q.m8525i0(m8497O8);
        InterfaceC5122Z interfaceC5122Z1722 = (InterfaceC5122Z) m8497O8;
        c5155q.m8536q(false);
        if (c0854p02 != null) {
        }
        c5155q.m8506Y(-1633490746);
        m8520g = c5155q.m8520g(c0854p05) | (i20 == 4);
        m8497O9 = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O9 = new C2172Ma(c0854p05, i18, 2);
        c5155q.m8525i0(m8497O9);
        interfaceC5042c = (InterfaceC5042c) m8497O9;
        c5155q.m8536q(false);
        list = (List) AbstractC5157r.m8606z(C0814Q.f2947h, c5155q).getValue();
        if (list instanceof Collection) {
        }
        it2 = list.iterator();
        while (it2.hasNext()) {
        }
        z18 = false;
        c5155q.m8506Y(-1224400529);
        boolean m8520g222 = (i20 == 4) | c5155q.m8520g(c0854p05);
        final InterfaceC5122Z interfaceC5122Z1822 = interfaceC5122Z4;
        int i3222 = i20;
        int i3322 = i19;
        i21 = i3322 & 1879048192;
        final boolean z2722 = z16;
        i22 = i3322 & 3670016;
        boolean m8522h22 = (i22 == 1048576) | m8520g222 | (i21 == 536870912) | c5155q.m8522h(z18);
        i23 = 57344 & i3322;
        z19 = m8522h22 | (i23 == 16384);
        m8497O10 = c5155q.m8497O();
        if (z19) {
        }
        final boolean z2822 = z18;
        i24 = i23;
        interfaceC5042c2 = interfaceC5042c;
        i25 = i21;
        final InterfaceC5040a interfaceC5040a822 = interfaceC5040a4;
        i26 = -1633490746;
        final Integer num622 = num2;
        Object obj522 = new InterfaceC5040a() { // from class: R4.l
            @Override // p186V6.InterfaceC5040a
            /* renamed from: a */
            public final Object mo15a() {
                C0814Q c0814q = C0814Q.f2940a;
                C0854p0 c0854p0152 = c0854p05;
                c0814q.m1878i(new C0844k0(i18, c0854p0152.f3046b, c0854p0152.f3047c, c0854p0152.f3048d, c0854p0152.f3049e, num622), !z2822);
                interfaceC5040a822.mo15a();
                interfaceC5040a.mo15a();
                return C0900B.f3255a;
            }
        };
        z20 = z2822;
        i27 = i22;
        num3 = num622;
        c5155q.m8525i0(obj522);
        m8497O10 = obj522;
        InterfaceC5040a interfaceC5040a922 = (InterfaceC5040a) m8497O10;
        if (((Boolean) AbstractC10303E.m16465s(c5155q, false, 482691915, interfaceC5122Z6)).booleanValue()) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:30|31))(3:32|33|(2:35|(1:37))(2:38|39))|12|13|(5:15|(2:16|(2:18|(2:20|21)(1:26))(1:27))|22|(1:24)|25)|28))|42|6|7|(0)(0)|12|13|(0)|28) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x002a, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006d, code lost:
    
        r7 = p174U3.AbstractC4759u.m7903z(r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m7014b0(int i8, AbstractC3097c abstractC3097c, String str) {
        C3977y c3977y;
        int i9;
        Serializable m7903z;
        if (abstractC3097c instanceof C3977y) {
            c3977y = (C3977y) abstractC3097c;
            int i10 = c3977y.f14641r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3977y.f14641r = i10 - Integer.MIN_VALUE;
                Object obj = c3977y.f14640q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c3977y.f14641r;
                Object obj2 = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C3057n0.f11008a.m5415e("List entry removal requested from=" + str + " id=" + i8);
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c3977y.f14639p = i8;
                    c3977y.f14641r = 1;
                    obj = c12221l1.m19438m(i8, c3977y);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c3977y.f14639p;
                    AbstractC4759u.m7881Y(obj);
                }
                m7903z = (Boolean) obj;
                m7903z.getClass();
                if (!(m7903z instanceof C0913l)) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1866w(i8, null);
                    C0812O.m1861r(i8, true);
                    Iterator it = ((Iterable) ((C9528m0) C0812O.f2924l.f40064m).getValue()).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((C0854p0) next).f3045a == i8) {
                            obj2 = next;
                            break;
                        }
                    }
                    C0854p0 c0854p0 = (C0854p0) obj2;
                    if (c0854p0 != null) {
                        C0812O c0812o2 = C0812O.f2913a;
                        C0812O.m1864u(c0854p0);
                    }
                    C0812O.f2913a.m1868q(true);
                }
                return m7903z;
            }
        }
        c3977y = new C3977y(abstractC3097c);
        Object obj3 = c3977y.f14640q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c3977y.f14641r;
        Object obj22 = null;
        if (i9 != 0) {
        }
        m7903z = (Boolean) obj3;
        m7903z.getClass();
        if (!(m7903z instanceof C0913l)) {
        }
        return m7903z;
    }

    /* renamed from: c */
    public static final void m7015c(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: c0 */
    public static final String m7016c0(String str, List list) {
        AbstractC5444k.m9028h(list, "episodes");
        if (str == null) {
            return null;
        }
        if (list.size() > 1) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String image = ((EpisodeItem) it.next()).getImage();
                    if (!(image == null || AbstractC7049p.m12354c1(image))) {
                    }
                }
            }
            return null;
        }
        return str;
    }

    /* renamed from: d */
    public static final void m7017d(int i8, String str, String str2, EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, String str3, C5155q c5155q, int i9) {
        int i10;
        Object c3786i;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z8;
        Integer num;
        InterfaceC5122Z interfaceC5122Z3;
        String str4;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1775860249);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(str2) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8516e(enumC12436d.ordinal()) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        int i11 = i10 | 196608;
        if ((74899 & i11) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            str4 = str3;
        } else {
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(5004770);
            int i12 = i11 & 14;
            boolean z9 = i12 == 4;
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (z9 || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z10 = i12 == 4;
            Object m8497O3 = c5155q.m8497O();
            if (z10 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z11 = i12 == 4;
            Object m8497O4 = c5155q.m8497O();
            if (z11 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O4);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z12 = i12 == 4;
            Object m8497O5 = c5155q.m8497O();
            if (z12 || m8497O5 == obj) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z13 = i12 == 4;
            Object m8497O6 = c5155q.m8497O();
            if (z13 || m8497O6 == obj) {
                m8497O6 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m8497O6;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i8);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = c5155q.m8520g(interfaceC5122Z5) | (i12 == 4) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(c5130d0) | c5155q.m8520g(interfaceC5122Z7) | ((i11 & 7168) == 2048);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g || m8497O7 == obj) {
                interfaceC5122Z = interfaceC5122Z7;
                interfaceC5122Z2 = interfaceC5122Z5;
                z8 = false;
                num = null;
                c3786i = new C3786I(interfaceC5122Z2, i8, enumC12436d, interfaceC5122Z4, c5130d0, interfaceC5122Z, null);
                interfaceC5122Z3 = interfaceC5122Z4;
                c5155q.m8525i0(c3786i);
            } else {
                interfaceC5122Z2 = interfaceC5122Z5;
                c3786i = m8497O7;
                interfaceC5122Z = interfaceC5122Z7;
                interfaceC5122Z3 = interfaceC5122Z4;
                z8 = false;
                num = null;
            }
            c5155q.m8536q(z8);
            AbstractC5157r.m8586h(valueOf, enumC12436d, (InterfaceC5044e) c3786i, c5155q);
            C12189b c12189b = (C12189b) interfaceC5122Z3.getValue();
            if (c12189b != null) {
                num = c12189b.f51444b;
            }
            AbstractC4582z.m7608g(interfaceC5040a, null, !m7019e(interfaceC5122Z6), AbstractC6929b.m12224b(-1759526517, new C3790J(enumC12436d, interfaceC5040a, str, str2, interfaceC5122Z2, interfaceC5122Z3, interfaceC5122Z6), c5155q), AbstractC6929b.m12224b(662064408, new C3758B(interfaceC5040a, interfaceC5122Z6, 1), c5155q), null, AbstractC6929b.m12224b(1232336214, new C3802M((((Boolean) interfaceC5122Z2.getValue()).booleanValue() || ((C12189b) interfaceC5122Z3.getValue()) == null) ? false : true, enumC12436d, num, c5130d0, ((Boolean) interfaceC5122Z2.getValue()).booleanValue() || m7019e(interfaceC5122Z6), interfaceC5122Z3, interfaceC5040a, interfaceC5122Z6, interfaceC5122Z, i8, c10207e), c5155q), c5155q, ((i11 >> 12) & 14) | 1600512, 34);
            str4 = "Episodes watched";
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3782H(i8, str, str2, enumC12436d, interfaceC5040a, str4, i9, 0);
        }
    }

    /* renamed from: d0 */
    public static final String m7018d0(String str, String str2) {
        return str == null ? str2 : str;
    }

    /* renamed from: e */
    public static final boolean m7019e(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: e0 */
    public static final C3625f m7020e0(C3172c c3172c, long j8, C5155q c5155q) {
        AbstractC5444k.m9028h(c3172c, "failure");
        long j9 = AbstractC7504j.m13023a(c5155q).f30949b;
        C3622c c3622c = new C3622c();
        int m6742e = c3622c.m6742e(new C3608D(j8, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
        try {
            c3622c.m6740c(c3172c.f11450b);
            c3622c.m6741d(m6742e);
            m6742e = c3622c.m6742e(new C3608D(j9, 0L, null, null, null, AbstractC4860i.f19449o, null, 0L, null, null, null, 0L, null, null, 65502));
            try {
                c3622c.m6740c("  ");
                c3622c.m6740c(c3172c.m5552a());
                c3622c.m6741d(m6742e);
                return c3622c.m6743f();
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: f */
    public static final void m7021f(int i8, String str, String str2, EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, String str3, C5155q c5155q, int i9) {
        int i10;
        String str4;
        String str5;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1873127711);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8520g(str) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            str4 = str2;
            i10 |= c5155q.m8520g(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8516e(enumC12436d.ordinal()) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        int i11 = i10 | 196608;
        if ((74899 & i11) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            str5 = str3;
        } else {
            Double d8 = (Double) ((Map) AbstractC5157r.m8606z(C0812O.f2928p, c5155q).getValue()).get(Integer.valueOf(i8));
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(5004770);
            int i12 = i11 & 14;
            boolean z8 = i12 == 4;
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (z8 || m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z9 = i12 == 4;
            Object m8497O3 = c5155q.m8497O();
            if (z9 || m8497O3 == c5112u) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            boolean z10 = ((Integer) interfaceC5122Z.getValue()) != null;
            boolean z11 = z10;
            AbstractC4582z.m7608g(interfaceC5040a, null, !z10, AbstractC6929b.m12224b(-2092241391, new C3937q(d8, enumC12436d, interfaceC5040a, str, str4, z11), c5155q), AbstractC6929b.m12224b(203450206, new C3814P(z11, d8, interfaceC5122Z, interfaceC5122Z2, enumC12436d, i8, c10207e, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(1184405020, new C3814P(enumC12436d, d8, z11, interfaceC5122Z, interfaceC5122Z2, i8, c10207e, interfaceC5040a), c5155q), c5155q, ((i11 >> 12) & 14) | 1600512, 34);
            str5 = "Your score";
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3782H(i8, str, str2, enumC12436d, interfaceC5040a, str5, i9, 1);
        }
    }

    /* renamed from: f0 */
    public static final boolean m7022f0(C0827c c0827c, int i8) {
        AbstractC5444k.m9028h(c0827c, "<this>");
        List list = c0827c.f2972b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C0854p0) it.next()).f3045a == i8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0042  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7023g(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        boolean z9;
        int i10;
        boolean z10;
        InterfaceC7738q interfaceC7738q2;
        C5154p0 m8541v;
        c5155q.m8509a0(-836211214);
        int i11 = i8 | 6;
        int i12 = i9 & 2;
        if (i12 != 0) {
            i11 = i8 | 54;
        } else if ((i8 & 48) == 0) {
            z9 = z8;
            i11 |= c5155q.m8522h(z9) ? 32 : 16;
            if ((i11 & 19) == 18 || !c5155q.m8487E()) {
                C7735n c7735n = C7735n.f31624m;
                boolean z11 = i12 == 0 ? false : z9;
                FillElement fillElement = AbstractC6079e.f24408c;
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                i10 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                    AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                c5155q.m8506Y(2041116739);
                if (c5155q.m8530l(AbstractC7501g.f30946a) == null) {
                    z10 = true;
                } else {
                    AbstractC10108l.m16106I(AbstractC4759u.m7873Q(z11 ? R.drawable.arcade_world_manga : R.drawable.arcade_world, 0, c5155q), null, fillElement, null, C1029i.f3679a, 0.78f, null, c5155q, 221616, 72);
                    Float valueOf = Float.valueOf(0.0f);
                    long j8 = C10548x.f44714b;
                    z10 = true;
                    AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(C10548x.m17061c(0.56f, j8))), new C0911j(Float.valueOf(0.38f), new C10548x(C10548x.m17061c(0.7f, j8))), new C0911j(Float.valueOf(0.78f), new C10548x(C10548x.m17061c(0.58f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.79f, j8)))}, 0.0f, 0.0f, 14)), c5155q, 6);
                }
                c5155q.m8536q(false);
                c5155q.m8536q(z10);
                interfaceC7738q2 = c7735n;
                z9 = z11;
            } else {
                c5155q.m8500S();
                interfaceC7738q2 = interfaceC7738q;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3888g0(interfaceC7738q2, z9, i8, i9, 0);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i11 & 19) == 18) {
        }
        C7735n c7735n2 = C7735n.f31624m;
        if (i12 == 0) {
        }
        FillElement fillElement2 = AbstractC6079e.f24408c;
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i10 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, fillElement2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i10, c5155q, i10, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
        c5155q.m8506Y(2041116739);
        if (c5155q.m8530l(AbstractC7501g.f30946a) == null) {
        }
        c5155q.m8536q(false);
        c5155q.m8536q(z10);
        interfaceC7738q2 = c7735n2;
        z9 = z11;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: g0 */
    public static final long m7024g0(long j8, C5155q c5155q, int i8) {
        c5155q.m8506Y(-619126800);
        c5155q.m8506Y(5004770);
        int i9 = (i8 & 14) ^ 6;
        boolean z8 = true;
        boolean z9 = (i9 > 4 && c5155q.m8518f(j8)) || (i8 & 6) == 4;
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (z9 || m8497O == obj) {
            m8497O = AbstractC5157r.m8563R(System.currentTimeMillis() / 1000);
            c5155q.m8525i0(m8497O);
        }
        C5132e0 c5132e0 = (C5132e0) m8497O;
        c5155q.m8536q(false);
        Long valueOf = Long.valueOf(j8);
        c5155q.m8506Y(-1633490746);
        boolean m8520g = c5155q.m8520g(c5132e0);
        if ((i9 <= 4 || !c5155q.m8518f(j8)) && (i8 & 6) != 4) {
            z8 = false;
        }
        boolean z10 = m8520g | z8;
        Object m8497O2 = c5155q.m8497O();
        if (z10 || m8497O2 == obj) {
            m8497O2 = new C3851Y1(j8, c5132e0, null);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
        long m8391f = c5132e0.m8391f();
        c5155q.m8536q(false);
        return m8391f;
    }

    /* renamed from: h */
    public static final void m7025h(final float f8, InterfaceC7738q interfaceC7738q, C6450e c6450e, C5155q c5155q, int i8, int i9) {
        int i10;
        C6450e c6450e2;
        c5155q.m8509a0(-440729366);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8514d(f8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i10 | 48;
        int i12 = i9 & 4;
        if (i12 != 0) {
            i11 = i10 | 432;
        } else if ((i8 & 384) == 0) {
            i11 |= c5155q.m8520g(c6450e) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6450e2 = c6450e;
        } else {
            interfaceC7738q = C7735n.f31624m;
            final C6450e c6450e3 = i12 != 0 ? null : c6450e;
            final long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1746271574);
            boolean m8518f = ((i11 & 14) == 4) | ((i11 & 896) == 256) | c5155q.m8518f(j8);
            Object m8497O = c5155q.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new InterfaceC5042c() { // from class: R4.h0
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        long j9;
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                        float f9 = 18;
                        float mo627y = interfaceC10742d.mo627y(f9);
                        float mo627y2 = interfaceC10742d.mo627y(28);
                        float mo627y3 = interfaceC10742d.mo627y(64) + interfaceC10742d.mo627y(f8);
                        C6450e c6450e4 = c6450e3;
                        float m16552b = c6450e4 != null ? C10336f.m16552b(interfaceC10742d.mo2902c()) - interfaceC10742d.mo627y(c6450e4.f25985m) : 0.54f * C10336f.m16552b(interfaceC10742d.mo2902c());
                        float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c()) - mo627y;
                        float mo627y4 = interfaceC10742d.mo627y((float) 1.5d);
                        long j10 = j8;
                        long m17061c = C10548x.m17061c(0.82f, j10);
                        long m17061c2 = C10548x.m17061c(0.82f, AbstractC3918m0.m7101e(j10));
                        float f10 = 15;
                        float mo627y5 = interfaceC10742d.mo627y(f10) + mo627y;
                        float mo627y6 = m16555e - interfaceC10742d.mo627y(f10);
                        float mo627y7 = interfaceC10742d.mo627y(17) + mo627y3;
                        float mo627y8 = m16552b - interfaceC10742d.mo627y(12);
                        float f11 = 30;
                        float f12 = 2;
                        interfaceC10742d.mo2897Q(C10548x.m17061c(0.58f, m17061c), AbstractC10102f.m16042I(mo627y5, mo627y7), AbstractC10102f.m16042I(interfaceC10742d.mo627y(f11) + mo627y, mo627y8), interfaceC10742d.mo627y(f12), (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(C10548x.m17061c(0.58f, m17061c2), AbstractC10102f.m16042I(mo627y6, mo627y7), AbstractC10102f.m16042I(m16555e - interfaceC10742d.mo627y(f11), mo627y8), interfaceC10742d.mo627y(f12), (r19 & 16) != 0 ? 0 : 0);
                        float f13 = 70;
                        float f14 = 3;
                        interfaceC10742d.mo2897Q(m17061c, AbstractC10102f.m16042I(mo627y5, mo627y7), AbstractC10102f.m16042I(interfaceC10742d.mo627y(f13) + mo627y5, mo627y7), interfaceC10742d.mo627y(f14), (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(m17061c2, AbstractC10102f.m16042I(mo627y6 - interfaceC10742d.mo627y(f13), mo627y7), AbstractC10102f.m16042I(mo627y6, mo627y7), interfaceC10742d.mo627y(f14), (r19 & 16) != 0 ? 0 : 0);
                        long j11 = m17061c2;
                        long m17061c3 = C10548x.m17061c(0.9f, AbstractC10513V.m16895e(4294921674L));
                        long m16042I = AbstractC10102f.m16042I(interfaceC10742d.mo627y(f11) + mo627y, mo627y8);
                        float f15 = 90;
                        interfaceC10742d.mo2897Q(m17061c3, m16042I, AbstractC10102f.m16042I(interfaceC10742d.mo627y(f15) + mo627y, mo627y8), interfaceC10742d.mo627y(f14), (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(C10548x.m17061c(0.9f, (C10548x.m17064f(j10) <= C10548x.m17066h(j10) * 1.25f || C10548x.m17064f(j10) <= C10548x.m17067i(j10) * 1.1f) ? AbstractC10513V.m16895e(4294958146L) : AbstractC10513V.m16895e(4290807036L)), AbstractC10102f.m16042I(m16555e - interfaceC10742d.mo627y(f15), mo627y8), AbstractC10102f.m16042I(m16555e - interfaceC10742d.mo627y(f11), mo627y8), interfaceC10742d.mo627y(f14), (r19 & 16) != 0 ? 0 : 0);
                        long j12 = m17061c;
                        float f16 = mo627y3 + mo627y2;
                        float f17 = m16552b - mo627y2;
                        float f18 = 1;
                        interfaceC10742d.mo2897Q(C10548x.m17061c(0.16f, j12), AbstractC10102f.m16042I(mo627y, interfaceC10742d.mo627y(f9) + f16), AbstractC10102f.m16042I(mo627y, f17 - interfaceC10742d.mo627y(f9)), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(C10548x.m17061c(0.16f, j12), AbstractC10102f.m16042I(m16555e, interfaceC10742d.mo627y(f9) + f16), AbstractC10102f.m16042I(m16555e, f17 - interfaceC10742d.mo627y(f9)), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                        int i13 = 0;
                        while (i13 < 4) {
                            float mo627y9 = interfaceC10742d.mo627y(42) + f16 + (interfaceC10742d.mo627y(38) * i13);
                            if (mo627y9 < f17) {
                                float f19 = 6;
                                j9 = j12;
                                long j13 = j11;
                                interfaceC10742d.mo2897Q(j13, AbstractC10102f.m16042I(mo627y, mo627y9), AbstractC10102f.m16042I(interfaceC10742d.mo627y(f19) + mo627y, mo627y9), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                                interfaceC10742d.mo2897Q(j13, AbstractC10102f.m16042I(m16555e - interfaceC10742d.mo627y(f19), mo627y9), AbstractC10102f.m16042I(m16555e, mo627y9), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                                j11 = j13;
                            } else {
                                j9 = j12;
                            }
                            i13++;
                            j12 = j9;
                        }
                        long j14 = j12;
                        interfaceC10742d.mo2897Q(j14, AbstractC10102f.m16042I(mo627y, f16), AbstractC10102f.m16042I(mo627y, mo627y3), mo627y4, (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(j14, AbstractC10102f.m16042I(mo627y, mo627y3), AbstractC10102f.m16042I(mo627y + mo627y2, mo627y3), mo627y4, (r19 & 16) != 0 ? 0 : 0);
                        float f20 = m16555e - mo627y2;
                        interfaceC10742d.mo2897Q(j14, AbstractC10102f.m16042I(f20, m16552b), AbstractC10102f.m16042I(m16555e, m16552b), mo627y4, (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(j14, AbstractC10102f.m16042I(m16555e, m16552b), AbstractC10102f.m16042I(m16555e, f17), mo627y4, (r19 & 16) != 0 ? 0 : 0);
                        float f21 = 5;
                        float f22 = 13;
                        long j15 = j11;
                        interfaceC10742d.mo2897Q(j15, AbstractC10102f.m16042I(interfaceC10742d.mo627y(f21) + mo627y, f16), AbstractC10102f.m16042I(interfaceC10742d.mo627y(f21) + mo627y, interfaceC10742d.mo627y(f22) + mo627y3), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                        interfaceC10742d.mo2897Q(j15, AbstractC10102f.m16042I(f20, m16552b - interfaceC10742d.mo627y(f21)), AbstractC10102f.m16042I(m16555e - interfaceC10742d.mo627y(f22), m16552b - interfaceC10742d.mo627y(f21)), interfaceC10742d.mo627y(f18), (r19 & 16) != 0 ? 0 : 0);
                        return C0900B.f3255a;
                    }
                };
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, fillElement);
            c6450e2 = c6450e3;
        }
        InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3898i0(f8, interfaceC7738q2, c6450e2, i8, i9);
        }
    }

    /* renamed from: h0 */
    public static final String m7026h0(long j8, Integer num) {
        String str;
        if (num == null || (str = AbstractC10303E.m16467u(num.intValue(), "Episode ")) == null) {
            str = "The next episode";
        }
        return j8 <= 0 ? str.concat(" is available now") : AbstractC5147m.m8428G(str, " airs in ", m7028i0(j8));
    }

    /* renamed from: i */
    public static final void m7027i(final boolean z8, final float f8, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        final InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-855848544);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8514d(f8) ? 32 : 16;
        }
        int i10 = i9 | 384;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = C7735n.f31624m;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a(1.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c = (C11363c) m8497O;
            c5155q.m8536q(false);
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            long m7101e = AbstractC3918m0.m7101e(j8);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1633490746);
            int i11 = i10 & 14;
            boolean m8524i = (i11 == 4) | c5155q.m8524i(c11363c);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C3913l0(null, c11363c, z8);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(-1224400529);
            boolean m8524i2 = (i11 == 4) | c5155q.m8524i(c11363c) | ((i10 & 112) == 32) | c5155q.m8518f(j8) | c5155q.m8518f(m7101e);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                Object c3903j0 = new C3903j0(z8, c11363c, f8, j8, m7101e);
                c5155q.m8525i0(c3903j0);
                m8497O3 = c3903j0;
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O3, c5155q, fillElement);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: R4.k0
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    float f9 = f8;
                    InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
                    AbstractC3780G1.m7027i(z8, f9, interfaceC7738q3, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i0 */
    public static final String m7028i0(long j8) {
        long j9 = j8 < 0 ? 0L : j8;
        long j10 = j9 / 86400;
        long j11 = (j9 % 86400) / 3600;
        long j12 = (j9 % 3600) / 60;
        C1326d m7859A = AbstractC4759u.m7859A();
        if (j10 > 0) {
            m7859A.add(j10 + " " + (j10 == 1 ? "day" : "days"));
        }
        if (j11 > 0) {
            m7859A.add(j11 + " " + (j11 == 1 ? "hour" : "hours"));
        }
        if (j12 > 0) {
            m7859A.add(j12 + " " + (j12 == 1 ? "minute" : "minutes"));
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        return m7898t.isEmpty() ? "less than a minute" : AbstractC1147p.m2306R0(m7898t, ", ", null, null, 0, null, null, 62);
    }

    /* renamed from: j */
    public static final void m7029j(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(406400146);
        int i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
            c5155q.m8506Y(5004770);
            boolean m8518f = c5155q.m8518f(j8);
            Object m8497O = c5155q.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new C2620t4(3, j8);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC8970b.m15016a(i9 & 14, (InterfaceC5042c) m8497O, c5155q, interfaceC7738q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3857a(interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: j0 */
    public static final String m7030j0(Media media) {
        AbstractC5444k.m9028h(media, "<this>");
        return media.getBannerImage();
    }

    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* renamed from: k */
    public static final void m7031k(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i10;
        C7735n c7735n;
        InterfaceC7738q interfaceC7738q2;
        ?? r15;
        C3418n c3418n;
        String sb;
        long j8;
        InterfaceC7738q interfaceC7738q3;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1654683014);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i10 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q3 = interfaceC7738q;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q4 = i11 != 0 ? c7735n2 : interfaceC7738q;
            C3418n c3418n2 = (C3418n) AbstractC5157r.m8606z(C3250A.f11737h, c5155q2).getValue();
            if (c3418n2 == null) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3928o0(i8, i9, 0, interfaceC7738q4);
                    return;
                }
                return;
            }
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(interfaceC7738q4, 1.0f), 0.0f, 6, 1);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31609w, c5155q2, 54);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10199j);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(737958799);
            if (c3418n2.m6105g()) {
                InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n2, 14);
                c7735n = c7735n2;
                c3418n = c3418n2;
                interfaceC7738q2 = interfaceC7738q4;
                r15 = 1;
                AbstractC4352e2.m7457b(2, 0, 390, 24, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, c5155q, m10221l);
                c5155q2 = c5155q;
            } else {
                c7735n = c7735n2;
                interfaceC7738q2 = interfaceC7738q4;
                r15 = 1;
                c3418n = c3418n2;
            }
            c5155q2.m8536q(false);
            EnumC3413m enumC3413m = c3418n.f12353f;
            int ordinal = enumC3413m.ordinal();
            int i13 = c3418n.f12351d;
            int i14 = c3418n.f12349b;
            int i15 = c3418n.f12350c;
            if (ordinal == 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Downloading " + (i15 + i13 + r15) + " of " + i14);
                String str = c3418n.f12352e;
                if (str != null) {
                    sb2.append(" · episode ".concat(str));
                }
                sb = sb2.toString();
            } else if (ordinal == r15) {
                sb = AbstractC0203L.m510k(i15, i14, "Queued ", " of ", i13 > 0 ? AbstractC0203L.m513n(" · ", i13, " had no downloadable source") : "");
            } else if (ordinal == 2) {
                sb = AbstractC0203L.m509j(i15, i14, "Stopped after ", " of ");
            } else {
                if (ordinal != 3) {
                    throw new C0907f();
                }
                sb = AbstractC0203L.m509j(i15, i14, "Out of space after ", " of ");
            }
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o;
            if (enumC3413m == EnumC3413m.f12319p) {
                c5155q2.m8506Y(1402971353);
                j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16790w;
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8506Y(1403040142);
                j8 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s;
                c5155q2.m8536q(false);
            }
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            C3418n c3418n3 = c3418n;
            InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
            AbstractC4237E3.m7395b(sb, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, r15), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 0, 65528);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7393h(c5155q));
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(c3418n3);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C0374l(10, c3418n3);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7470e((InterfaceC5040a) m8497O, m6856a, false, null, m6860b, null, AbstractC6929b.m12224b(1700006247, new C3933p0(0, c3418n3), c5155q), c5155q, 805306368, 492);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            interfaceC7738q3 = interfaceC7738q5;
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3928o0(i8, i9, 1, interfaceC7738q3);
        }
    }

    /* renamed from: l */
    public static final void m7032l(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-273742530);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c6928a.mo3i(c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 4);
        }
    }

    /* renamed from: m */
    public static final void m7033m(String str, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(1035638987);
        int i9 = (c5155q.m8520g(str) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC3902j.m7094f(str, interfaceC7738q, null, null, 0L, 0L, false, c5155q, i9 & 126, 124);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3875d2(i8, 0, interfaceC7738q, str);
        }
    }

    /* renamed from: n */
    public static final void m7034n(final long j8, final boolean z8, final boolean z9, C5155q c5155q, final int i8) {
        c5155q.m8509a0(-1396938404);
        int i9 = i8 | (c5155q.m8518f(j8) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, fillElement);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC4239F0.m7398b(z9 ? AbstractC1302e.m2744z() : AbstractC4002a.m7175q(), z9 ? "Saved offline" : "Download failed", AbstractC6065a.m10176b(AbstractC6079e.m10221l(AbstractC6075a.m10197h(C6076b.f24403a.mo590a(c7735n, c7730i), 5), z8 ? 14 : 18), C10548x.m17061c(0.55f, C10548x.f44714b), AbstractC1523g.f5359a), j8, c5155q, (i9 << 9) & 7168, 0);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(j8, z8, z9, i8) { // from class: R4.l1

                /* renamed from: m */
                public final /* synthetic */ long f14305m;

                /* renamed from: n */
                public final /* synthetic */ boolean f14306n;

                /* renamed from: o */
                public final /* synthetic */ boolean f14307o;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(385);
                    boolean z10 = this.f14306n;
                    boolean z11 = this.f14307o;
                    AbstractC3780G1.m7034n(this.f14305m, z10, z11, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: o */
    public static final void m7035o(String str, String str2, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1390027639);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (str == null || AbstractC7049p.m12354c1(str)) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3842W0(str, str2, interfaceC5040a, i8, 0);
                    return;
                }
                return;
            }
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p = (C10257p) m8497O;
            c5155q.m8536q(false);
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(3), AbstractC6929b.m12224b(1614913088, new C3850Y0(interfaceC5040a, str, str2, c10257p, 0), c5155q), c5155q, ((i9 >> 6) & 14) | 432, 0);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3854Z0(c10257p, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, c0900b);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C3842W0(str, str2, interfaceC5040a, i8, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7036p(C0827c c0827c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        C0827c c0827c2;
        String str;
        C5154p0 m8541v;
        InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
        AbstractC5444k.m9028h(interfaceC5040a2, "onDismiss");
        c5155q.m8509a0(1573326444);
        if (((i8 | (c5155q.m8524i(c0827c) ? 4 : 2)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            String str2 = c0827c.f2971a;
            boolean m8520g = c5155q.m8520g(str2);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(EnumC3835U1.f13933m, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            EnumC12436d.f52427n.getClass();
            EnumC12436d m19628b = C12387i.m19628b();
            int ordinal = ((EnumC3835U1) interfaceC5122Z.getValue()).ordinal();
            if (ordinal == 0) {
                c5155q.m8506Y(138287371);
                i9 = i8;
                C3869c1 c3869c1 = new C3869c1(c0827c, m19628b, interfaceC5122Z, interfaceC5040a, 0);
                c0827c2 = c0827c;
                AbstractC4582z.m7612k(interfaceC5040a, null, AbstractC6929b.m12224b(-450031124, c3869c1, c5155q), c5155q, 390, 2);
                interfaceC5040a2 = interfaceC5040a;
                c5155q.m8536q(false);
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                    m8541v.f20721d = new C3859a1(c0827c2, interfaceC5040a2, i9, 0);
                    return;
                }
                return;
            }
            if (ordinal == 1) {
                c5155q.m8506Y(-9749564);
                String str3 = "Rename " + str2;
                c5155q.m8506Y(-1633490746);
                boolean m8524i = c5155q.m8524i(c0827c);
                Object m8497O2 = c5155q.m8497O();
                if (m8524i || m8497O2 == obj) {
                    m8497O2 = new C0163k(c0827c, 17, interfaceC5040a2);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                m7037q(3120, 0, interfaceC5040a2, (InterfaceC5042c) m8497O2, c5155q, str3, "Rename", c0827c.f2971a);
                c5155q.m8536q(false);
                interfaceC5040a2 = interfaceC5040a;
            } else {
                if (ordinal != 2) {
                    throw AbstractC0165m.m411w(138234057, c5155q, false);
                }
                c5155q.m8506Y(138243627);
                String str4 = "Delete " + str2 + "?";
                StringBuilder sb = new StringBuilder();
                List list = c0827c.f2972b;
                int size = list.size();
                sb.append(size != 0 ? size != 1 ? AbstractC0203L.m513n("The list goes, and the ", list.size(), " anime in it leave it. ") : "The list goes, and the one anime in it leaves it. " : "The list goes. It is empty. ");
                int i10 = m19628b == null ? -1 : AbstractC3899i1.f14238a[m19628b.ordinal()];
                if (i10 == -1) {
                    str = "Nothing else in your library changes.";
                } else if (i10 == 1) {
                    str = "It is deleted from your AniList account too. Titles that were only in this list come off AniList with it; anything you are watching, planning or finished keeps its status.";
                } else {
                    if (i10 != 2) {
                        throw new C0907f();
                    }
                    str = "The tag is taken off those titles on MyAnimeList too. Their status, progress and score stay.";
                }
                sb.append(str);
                String sb2 = sb.toString();
                c5155q.m8506Y(-1633490746);
                boolean m8524i2 = c5155q.m8524i(c0827c);
                Object m8497O3 = c5155q.m8497O();
                if (m8524i2 || m8497O3 == obj) {
                    m8497O3 = new C1471x(c0827c, 5, interfaceC5040a2);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC4582z.m7604c("Delete list", str4, sb2, "Delete", (InterfaceC5040a) m8497O3, interfaceC5040a, null, null, false, false, null, c5155q, 199686, 1984);
                interfaceC5040a2 = interfaceC5040a;
                c5155q.m8536q(false);
            }
        }
        i9 = i8;
        c0827c2 = c0827c;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0097  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7037q(int i8, int i9, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C5155q c5155q, String str, String str2, String str3) {
        int i10;
        String str4;
        int i11;
        Object m8497O;
        Object obj;
        Object m507h;
        Object m8497O2;
        boolean m8520g;
        Object m8497O3;
        String str5;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(interfaceC5042c, "onSave");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(228291765);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        int i12 = i9 & 16;
        if (i12 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            str4 = str3;
            i10 |= c5155q.m8520g(str4) ? 16384 : 8192;
            i11 = i10;
            if ((i11 & 9363) == 9362 || !c5155q.m8487E()) {
                String str6 = i12 == 0 ? "" : str4;
                C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                c5155q.m8506Y(1849434622);
                m8497O = c5155q.m8497O();
                obj = C5145l.f20694a;
                C5112U c5112u = C5112U.f20651r;
                if (m8497O == obj) {
                    m8497O = AbstractC5157r.m8564S(str6, c5112u);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                if (m507h == obj) {
                    m507h = AbstractC5157r.m8564S(null, c5112u);
                    c5155q.m8525i0(m507h);
                }
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
                c5155q.m8536q(false);
                C3699w m11594a = AbstractC6567a.m11594a(c5155q);
                c5155q.m8506Y(1849434622);
                m8497O2 = c5155q.m8497O();
                if (m8497O2 == obj) {
                    m8497O2 = AbstractC0203L.m520u(c5155q);
                }
                C10257p c10257p = (C10257p) m8497O2;
                c5155q.m8536q(false);
                AbstractC4582z.m7612k(interfaceC5040a, null, AbstractC6929b.m12224b(1924503029, new C3889g1(str, c3679c, interfaceC5042c, m11594a, c10257p, interfaceC5122Z, interfaceC5122Z2, interfaceC5040a, str2), c5155q), c5155q, ((i11 >> 9) & 14) | 384, 2);
                C0900B c0900b = C0900B.f3255a;
                c5155q.m8506Y(-1746271574);
                m8520g = c5155q.m8520g(c3679c) | c5155q.m8520g(m11594a);
                m8497O3 = c5155q.m8497O();
                if (!m8520g || m8497O3 == obj) {
                    m8497O3 = new C3894h1(c3679c, m11594a, c10257p, null);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, c0900b);
                str5 = str6;
            } else {
                c5155q.m8500S();
                str5 = str4;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3864b1(i8, i9, interfaceC5040a, interfaceC5042c, str, str2, str5);
                return;
            }
            return;
        }
        str4 = str3;
        i11 = i10;
        if ((i11 & 9363) == 9362) {
        }
        if (i12 == 0) {
        }
        C3679c c3679c2 = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
        c5155q.m8506Y(1849434622);
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        C5112U c5112u2 = C5112U.f20651r;
        if (m8497O == obj) {
        }
        InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == obj) {
        }
        InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m507h;
        c5155q.m8536q(false);
        C3699w m11594a2 = AbstractC6567a.m11594a(c5155q);
        c5155q.m8506Y(1849434622);
        m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj) {
        }
        C10257p c10257p2 = (C10257p) m8497O2;
        c5155q.m8536q(false);
        AbstractC4582z.m7612k(interfaceC5040a, null, AbstractC6929b.m12224b(1924503029, new C3889g1(str, c3679c2, interfaceC5042c, m11594a2, c10257p2, interfaceC5122Z3, interfaceC5122Z22, interfaceC5040a, str2), c5155q), c5155q, ((i11 >> 9) & 14) | 384, 2);
        C0900B c0900b2 = C0900B.f3255a;
        c5155q.m8506Y(-1746271574);
        m8520g = c5155q.m8520g(c3679c2) | c5155q.m8520g(m11594a2);
        m8497O3 = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O3 = new C3894h1(c3679c2, m11594a2, c10257p2, null);
        c5155q.m8525i0(m8497O3);
        c5155q.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, c0900b2);
        str5 = str6;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: r */
    public static final void m7038r(List list, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i9) {
        c5155q.m8509a0(-1936713426);
        int i10 = i9 | (c5155q.m8524i(list) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = null;
            AbstractC4537L.m7586d(6, 2, c5155q, null, "My lists");
            c5155q.m8506Y(-1460756606);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0827c c0827c = (C0827c) it.next();
                String str2 = c0827c.f2971a;
                boolean m7022f0 = m7022f0(c0827c, i8);
                c5155q.m8506Y(-1633490746);
                boolean m8524i = ((i10 & 896) == 256) | c5155q.m8524i(c0827c);
                Object m8497O = c5155q.m8497O();
                if (m8524i || m8497O == C5145l.f20694a) {
                    m8497O = new C0163k(interfaceC5042c, 16, c0827c);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC4537L.m7587e(str2, m7022f0, (InterfaceC5042c) m8497O, null, null, String.valueOf(c0827c.f2972b.size()), false, false, c5155q, 0, 216);
                str = str;
            }
            String str3 = str;
            c5155q.m8536q(false);
            AbstractC4537L.m7588f("New list…", false, interfaceC5040a, null, list.isEmpty() ? "Group titles your own way — favourites, a marathon, anything" : str3, false, false, false, false, AbstractC5427e.m8933q(), c5155q, ((i10 >> 3) & 896) | 100663350, 232);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(list, i8, interfaceC5042c, interfaceC5040a, i9);
        }
    }

    /* renamed from: s */
    public static final void m7039s(C0183B c0183b, String str, C5155q c5155q, int i8) {
        int i9;
        String str2 = str;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(46298846);
        if ((i8 & 48) == 0) {
            i9 = (c5155q2.m8520g("Detail") ? 32 : 16) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(str2) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8522h(true) ? 2048 : 1024;
        }
        if ((i9 & 1169) == 1168 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 12, 0.0f, 0.0f, 13);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            String upperCase = "Detail".toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(upperCase, null, AbstractC7504j.m13023a(c5155q2).f30949b, 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q, 196608, 0, 65498);
            str2 = str;
            AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, 3, 0.0f, 0.0f, 13), AbstractC7504j.m13029g(c5155q), 0L, null, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16153n, c5155q, ((i9 >> 6) & 14) | 48, 0, 65464);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(c0183b, str2, i8, 2);
        }
    }

    /* renamed from: t */
    public static final void m7040t(C3419n0 c3419n0, InterfaceC7738q interfaceC7738q, boolean z8, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(1697646119);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c3419n0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6063a.m10171d(c3419n0 != null, interfaceC7738q, AbstractC11155I.m18401b(AbstractC11365d.m18587r(180, 0, null, 6), 2), AbstractC11155I.m18402c(AbstractC11365d.m18587r(180, 0, null, 6), 2), null, AbstractC6929b.m12224b(51697919, new C3929o1(c3419n0, z8, 0), c5155q), c5155q, (i9 & 112) | 200064, 16);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3904j1(c3419n0, interfaceC7738q, z8, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0066  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7041u(String str, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC1031j interfaceC1031j, boolean z9, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC1031j interfaceC1031j2;
        int i11;
        boolean z10;
        int i12;
        C1386i c1386i;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        InterfaceC1031j interfaceC1031j3;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2060397960);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i13 = i9 & 8;
        if (i13 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            interfaceC1031j2 = interfaceC1031j;
            i10 |= c5155q2.m8520g(interfaceC1031j2) ? 2048 : 1024;
            i11 = i9 & 16;
            if (i11 == 0) {
                i10 |= 24576;
            } else if ((i8 & 24576) == 0) {
                z10 = z9;
                i10 |= c5155q2.m8522h(z10) ? 16384 : 8192;
                if ((i10 & 9363) == 9362 || !c5155q2.m8487E()) {
                    InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
                    InterfaceC1031j interfaceC1031j4 = i13 != 0 ? C1029i.f3680b : interfaceC1031j2;
                    boolean z16 = i11 != 0 ? false : z10;
                    InterfaceC7738q m16048O = AbstractC10102f.m16048O(interfaceC7738q);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    i12 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m16048O);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    C1386i c1386i2 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
                    C1386i c1386i3 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
                    c1386i = C1390k.f4896g;
                    if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                    }
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    c5155q2.m8506Y(-170266760);
                    if (z8) {
                        c5155q2.m8506Y(1849434622);
                        Object m8497O = c5155q2.m8497O();
                        if (m8497O == C5145l.f20694a) {
                            m8497O = new C3518i(19);
                            c5155q2.m8525i0(m8497O);
                        }
                        c5155q2.m8536q(false);
                        InterfaceC7738q m10266a = AbstractC6096a.m10266a(interfaceC7738q2, (InterfaceC5042c) m8497O);
                        float f8 = 20;
                        float f9 = 0;
                        if (Float.compare(f8, f9) > 0) {
                            Float.compare(f8, f9);
                        }
                        z11 = false;
                        interfaceC7738q2 = AbstractC6096a.m10266a(m10266a, new C10097a(f8, f8, 0, true));
                    } else {
                        z11 = false;
                    }
                    c5155q2.m8536q(z11);
                    InterfaceC1031j interfaceC1031j5 = interfaceC1031j4;
                    AbstractC7585p.m13184c(str, null, fillElement.mo483j(interfaceC7738q2), null, interfaceC1031j5, c5155q2, (i10 & 14) | 48 | ((i10 << 9) & 3670016), 4024);
                    c5155q2.m8506Y(-170247101);
                    if (z8) {
                        InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, C10548x.m17061c(0.68f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16783p), AbstractC10513V.f44630a);
                        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                        int i14 = c5155q2.f20740P;
                        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10176b);
                        c5155q2.m8513c0();
                        if (c5155q2.f20739O) {
                            c5155q2.m8532m(c1388j);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e2);
                        AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                        if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i14))) {
                            AbstractC10303E.m16437A(i14, c5155q2, i14, c1386i);
                        }
                        AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                        z12 = z16;
                        z13 = false;
                        AbstractC4358f3.m7462a(null, AbstractC1523g.m3265a(), C10548x.m17061c(0.58f, C10548x.f44714b), C10548x.f44717e, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-894656774, new C3020P(1, z16), c5155q2), c5155q, 12586368, 113);
                        c5155q2 = c5155q;
                        z14 = true;
                        c5155q2.m8536q(true);
                    } else {
                        z12 = z16;
                        z13 = false;
                        z14 = true;
                    }
                    c5155q2.m8536q(z13);
                    c5155q2.m8536q(z14);
                    z15 = z12;
                    interfaceC1031j3 = interfaceC1031j5;
                } else {
                    c5155q2.m8500S();
                    interfaceC1031j3 = interfaceC1031j2;
                    z15 = z10;
                }
                m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4195v1(str, z8, interfaceC7738q, interfaceC1031j3, z15, i8, i9);
                    return;
                }
                return;
            }
            z10 = z9;
            if ((i10 & 9363) == 9362) {
            }
            InterfaceC7738q interfaceC7738q22 = C7735n.f31624m;
            if (i13 != 0) {
            }
            if (i11 != 0) {
            }
            InterfaceC7738q m16048O2 = AbstractC10102f.m16048O(interfaceC7738q);
            InterfaceC0997J m587e3 = AbstractC0254s.m587e(C7723b.f31599m, false);
            i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m16048O2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            C1386i c1386i22 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i22, c5155q2, m587e3);
            C1386i c1386i32 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i32, c5155q2, m8533n3);
            c1386i = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
            C1386i c1386i42 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c3);
            FillElement fillElement2 = AbstractC6079e.f24408c;
            c5155q2.m8506Y(-170266760);
            if (z8) {
            }
            c5155q2.m8536q(z11);
            InterfaceC1031j interfaceC1031j52 = interfaceC1031j4;
            AbstractC7585p.m13184c(str, null, fillElement2.mo483j(interfaceC7738q22), null, interfaceC1031j52, c5155q2, (i10 & 14) | 48 | ((i10 << 9) & 3670016), 4024);
            c5155q2.m8506Y(-170247101);
            if (z8) {
            }
            c5155q2.m8536q(z13);
            c5155q2.m8536q(z14);
            z15 = z12;
            interfaceC1031j3 = interfaceC1031j52;
            m8541v = c5155q2.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC1031j2 = interfaceC1031j;
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        z10 = z9;
        if ((i10 & 9363) == 9362) {
        }
        InterfaceC7738q interfaceC7738q222 = C7735n.f31624m;
        if (i13 != 0) {
        }
        if (i11 != 0) {
        }
        InterfaceC7738q m16048O22 = AbstractC10102f.m16048O(interfaceC7738q);
        InterfaceC0997J m587e32 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n32 = c5155q2.m8533n();
        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q2, m16048O22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        C1386i c1386i222 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i222, c5155q2, m587e32);
        C1386i c1386i322 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i322, c5155q2, m8533n32);
        c1386i = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
        C1386i c1386i422 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i422, c5155q2, m13360c32);
        FillElement fillElement22 = AbstractC6079e.f24408c;
        c5155q2.m8506Y(-170266760);
        if (z8) {
        }
        c5155q2.m8536q(z11);
        InterfaceC1031j interfaceC1031j522 = interfaceC1031j4;
        AbstractC7585p.m13184c(str, null, fillElement22.mo483j(interfaceC7738q222), null, interfaceC1031j522, c5155q2, (i10 & 14) | 48 | ((i10 << 9) & 3670016), 4024);
        c5155q2.m8506Y(-170247101);
        if (z8) {
        }
        c5155q2.m8536q(z13);
        c5155q2.m8536q(z14);
        z15 = z12;
        interfaceC1031j3 = interfaceC1031j522;
        m8541v = c5155q2.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: v */
    public static final void m7042v(C3419n0 c3419n0, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, float f8, C5155q c5155q, int i8) {
        int i9;
        EnumC3756A1 enumC3756A1;
        float f9;
        c5155q.m8509a0(-559168040);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c3419n0) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        int i10 = i9 | 24576;
        if ((i10 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            f9 = f8;
        } else {
            float f10 = 18;
            if (z8) {
                enumC3756A1 = EnumC3756A1.f13574m;
            } else if (c3419n0 == null) {
                enumC3756A1 = EnumC3756A1.f13575n;
            } else {
                EnumC3394i0 enumC3394i0 = EnumC3394i0.f12267r;
                EnumC3394i0 enumC3394i02 = c3419n0.f12354a;
                enumC3756A1 = enumC3394i02 == enumC3394i0 ? EnumC3756A1.f13576o : enumC3394i02 == EnumC3394i0.f12266q ? EnumC3756A1.f13578q : EnumC3756A1.f13577p;
            }
            C4370i0 c4370i0 = (C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C4224C0 m6867i = m6858c.m6867i(c5155q);
            InterfaceC7738q m6856a = AbstractC3692p.m6856a(interfaceC7738q, m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, (i10 >> 9) & 14, 4);
            c5155q.m8506Y(-1633490746);
            boolean m8516e = ((i10 & 896) == 256) | c5155q.m8516e(enumC3756A1.ordinal());
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                m8497O = new C1471x(enumC3756A1, 6, interfaceC5042c);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O, m6856a, false, m6867i, AbstractC6929b.m12224b(-1186564581, new C3768D1(enumC3756A1, f10, m6858c, c4370i0, c3419n0), c5155q), c5155q, 196608, 20);
            f9 = f10;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3760B1(c3419n0, z8, interfaceC5042c, interfaceC7738q, f9, i8);
        }
    }

    /* renamed from: w */
    public static final void m7043w(InterfaceC7738q interfaceC7738q, final int i8, final long j8, float f8, float f9, C5155q c5155q, final int i9, final int i10) {
        InterfaceC7738q interfaceC7738q2;
        int i11;
        final float f10;
        float f11;
        final InterfaceC7738q interfaceC7738q3;
        c5155q.m8509a0(1451698256);
        int i12 = i10 & 1;
        int i13 = 2;
        int i14 = 4;
        if (i12 != 0) {
            i11 = i9 | 6;
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i11 = i9 | (c5155q.m8520g(interfaceC7738q2) ? 4 : 2);
        }
        int i15 = i11 | (c5155q.m8518f(j8) ? 256 : 128);
        if ((i15 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            f11 = f8;
            f10 = f9;
            interfaceC7738q3 = interfaceC7738q2;
        } else {
            c5155q.m8502U();
            int i16 = i9 & 1;
            C7735n c7735n = C7735n.f31624m;
            if (i16 != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            } else if (i12 != 0) {
                interfaceC7738q2 = c7735n;
            }
            InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
            c5155q.m8537r();
            int i17 = 0;
            C11341J m18585p = AbstractC11365d.m18585p("equalizer_transition", c5155q, 0);
            c5155q.m8506Y(-782336491);
            ArrayList arrayList = new ArrayList(i8);
            int i18 = 0;
            while (i18 < i8) {
                int i19 = i18 % 4;
                ArrayList arrayList2 = arrayList;
                arrayList2.add(AbstractC11365d.m18576g(m18585p, 0.2f, f13678b[i19], AbstractC11365d.m18584o(AbstractC11365d.m18587r(f13677a[i19], i17, AbstractC11323A.f48058a, i13), i13, i14), AbstractC10303E.m16467u(i18, "bar_anim_"), c5155q, 4152, 0));
                i18++;
                arrayList = arrayList2;
                c7735n = c7735n;
                i13 = 2;
                i17 = 0;
                i14 = 4;
            }
            C7735n c7735n2 = c7735n;
            ArrayList arrayList3 = arrayList;
            c5155q.m8536q(false);
            f10 = f9;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(interfaceC7738q4, f10);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(2), C7723b.f31610x, c5155q, 54);
            int i20 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10216g);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i20))) {
                AbstractC10303E.m16437A(i20, c5155q, i20, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-395797835);
            int size = arrayList3.size();
            int i21 = 0;
            while (i21 < size) {
                Object obj = arrayList3.get(i21);
                i21++;
                InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) obj;
                InterfaceC7738q m10212c = AbstractC6079e.m10212c(AbstractC6079e.m10225p(c7735n2, f8), 1.0f);
                c5155q.m8506Y(-1633490746);
                InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
                boolean m8520g = c5155q.m8520g(interfaceC5113U0) | ((((i15 & 896) ^ 384) > 256 && c5155q.m8518f(j8)) || (i15 & 384) == 256);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == C5145l.f20694a) {
                    m8497O = new C3772E1(j8, interfaceC5113U0);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC0254s.m583a(AbstractC6092a.m10252a(m10212c, (InterfaceC5042c) m8497O), c5155q, 0);
                interfaceC7738q4 = interfaceC7738q5;
            }
            f11 = f8;
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            interfaceC7738q3 = interfaceC7738q4;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            final float f12 = f11;
            m8541v.f20721d = new InterfaceC5044e(i8, j8, f12, f10, i9, i10) { // from class: R4.F1

                /* renamed from: n */
                public final /* synthetic */ int f13666n;

                /* renamed from: o */
                public final /* synthetic */ long f13667o;

                /* renamed from: p */
                public final /* synthetic */ float f13668p;

                /* renamed from: q */
                public final /* synthetic */ float f13669q;

                /* renamed from: r */
                public final /* synthetic */ int f13670r;

                {
                    this.f13670r = i10;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(27697);
                    float f13 = this.f13669q;
                    int i22 = this.f13670r;
                    AbstractC3780G1.m7043w(InterfaceC7738q.this, this.f13666n, this.f13667o, this.f13668p, f13, (C5155q) obj2, m8587h0, i22);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: x */
    public static final void m7044x(C3172c c3172c, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(c3172c, "failure");
        c5155q2.m8509a0(1913773351);
        int i9 = i8 | (c5155q2.m8520g(c3172c) ? 4 : 2);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC1640s0 interfaceC1640s0 = (InterfaceC1640s0) c5155q2.m8530l(AbstractC1652w0.f5724d);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, AbstractC1523g.m3266b(4)), AbstractC7504j.f30961b, AbstractC10513V.f44630a);
            C3220h m412x = AbstractC0165m.m412x(0, -1633490746, c5155q2);
            boolean m8524i = ((i9 & 14) == 4) | c5155q2.m8524i(interfaceC1640s0);
            Object m8497O = c5155q2.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C1471x(interfaceC1640s0, 7, c3172c);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b, false, null, m412x, (InterfaceC5040a) m8497O, 3), 6, 2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b(c3172c.m5552a(), null, AbstractC7504j.f30964e, 0L, C4871t.f19469p, AbstractC4860i.f19449o, 0L, null, 0L, 0, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 196608, 3072, 57242);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c3172c, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: y */
    public static final void m7045y(C3172c c3172c, InterfaceC5040a interfaceC5040a, C7735n c7735n, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n2;
        AbstractC5444k.m9028h(c3172c, "failure");
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-1813366102);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c3172c) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i10 = i9 | 3456;
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            c7735n2 = C7735n.f31624m;
            int i11 = i10 >> 3;
            AbstractC4582z.m7612k(interfaceC5040a, c7735n2, AbstractC6929b.m12224b(550523242, new C3016L(c3172c, 1, interfaceC5040a), c5155q), c5155q, (i11 & 14) | 384 | (i11 & 112), 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n((Object) c3172c, interfaceC5040a, (Object) c7735n2, i8, 4);
        }
    }

    /* renamed from: z */
    public static final void m7046z(InterfaceC7738q interfaceC7738q, float f8, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-1605017354);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        }
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            interfaceC7738q2 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            C11335G m18576g = AbstractC11365d.m18576g(AbstractC11365d.m18585p("frog-loading", c5155q, 0), 1.0f, 0.0f, AbstractC11365d.m18584o(AbstractC11365d.m18587r(760, 0, null, 6), 2, 4), "frog-beat", c5155q, 29112, 0);
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(interfaceC7738q2, f8);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m18576g);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = new C3827S1(m18576g, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(m10221l, (InterfaceC5042c) m8497O);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == obj) {
                m8497O2 = new C3518i(21);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC3823R1.m7054b(0, 2, c5155q, AbstractC3225m.m5612a(m10266a, false, (InterfaceC5042c) m8497O2), false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3787I0(interfaceC7738q2, f8, i8, i9);
        }
    }
}
