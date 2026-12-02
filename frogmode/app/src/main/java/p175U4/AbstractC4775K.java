package p175U4;

import android.content.Context;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.InterfaceC0425y;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0861w;
import p041E6.C0900B;
import p041E6.C0907f;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1134c;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p091K4.C2186Na;
import p091K4.C2492k2;
import p100L4.C2792A;
import p109M4.C3014J;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3021Q;
import p119N6.C3208b;
import p121O0.C3220h;
import p125O4.AbstractC3265D2;
import p125O4.AbstractC3349Z;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3361b2;
import p125O4.C3365c1;
import p125O4.C3366c2;
import p125O4.C3374e0;
import p125O4.C3389h0;
import p125O4.C3467y0;
import p125O4.EnumC3360b1;
import p125O4.EnumC3399j0;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3853Z;
import p150R4.C3855Z1;
import p150R4.C3859a1;
import p150R4.C3880e2;
import p159S4.AbstractC4069E1;
import p159S4.C4066D1;
import p159S4.C4108S;
import p162T.AbstractC4219B0;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4283O0;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4278N;
import p162T.C4370i0;
import p162T.C4417r2;
import p167T4.AbstractC4582z;
import p167T4.C4546V;
import p167T4.C4565i;
import p174U3.AbstractC4759u;
import p179V.AbstractC4829j;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p282g5.AbstractC7501g;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p408v0.C11428g;
import p415w.C11643M;
import p442z0.AbstractC12295c;

/* renamed from: U4.K */
/* loaded from: classes3.dex */
public abstract class AbstractC4775K {

    /* renamed from: a */
    public static final float f18913a = 12;

    /* renamed from: a */
    public static final void m7904a(boolean z8, int i8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i9) {
        C5155q c5155q2 = c5155q;
        int i10 = 4;
        c5155q2.m8509a0(-1716806642);
        int i11 = i9 | (c5155q2.m8522h(z8) ? 4 : 2) | (c5155q2.m8516e(i8) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a3) ? 16384 : 8192) | (c5155q2.m8524i(interfaceC5040a4) ? 131072 : 65536) | (c5155q2.m8520g(interfaceC7738q) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m15002C = AbstractC8970b.m15002C(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), AbstractC8970b.m15009J(c5155q2));
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31609w, c5155q2, 54);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m15002C);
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
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            float f8 = 20;
            AbstractC4362g2.m7470e(z8 ? interfaceC5040a2 : interfaceC5040a, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q2, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC6929b.m12224b(687445423, new C3014J(i10, z8), c5155q2), c5155q2, 805306368, 492);
            C5155q c5155q3 = c5155q2;
            c5155q3.m8506Y(-727006066);
            if (i8 > 0) {
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q3);
                C4370i0 c4370i0 = (C4370i0) c5155q3.m8530l(AbstractC4380k0.f16860a);
                C4228D c4228d = c4370i0.f16756L;
                if (c4228d == null) {
                    float f9 = AbstractC4829j.f19281a;
                    c4228d = new C4228D(AbstractC4380k0.m7492c(c4370i0, 32), AbstractC4380k0.m7492c(c4370i0, AbstractC4829j.m8023g()), C10548x.m17061c(0.12f, AbstractC4380k0.m7492c(c4370i0, AbstractC4829j.m8019c())), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, AbstractC4829j.m8020d())));
                    c4370i0.f16756L = c4228d;
                }
                AbstractC4362g2.m7467b(interfaceC5040a3, AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3266b(f8), 0.0f, c5155q3, 6, 4), false, null, m6858c2.m6860b(c4228d), null, null, AbstractC6929b.m12224b(1186022559, new C4791p(i8), c5155q3), c5155q3, ((i11 >> 12) & 14) | 805306368);
                c5155q3 = c5155q3;
            }
            c5155q3.m8536q(false);
            C3693q m6858c3 = AbstractC3692p.m6858c(c5155q3);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            AbstractC4362g2.m7466a(interfaceC5040a4, AbstractC3692p.m6856a(c7735n, m6858c3, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 6, 4), false, null, m6858c3.m6860b(AbstractC4233E.m7387b(((C4370i0) c5155q3.m8530l(c5115v0)).f16790w, ((C4370i0) c5155q3.m8530l(c5115v0)).f16791x, 0L, 0L, c5155q, 12)), null, null, null, AbstractC4778c.f18941m, c5155q, ((i11 >> 15) & 14) | 805306368, 492);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4565i(z8, i8, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC7738q, i9, 1);
        }
    }

    /* renamed from: b */
    public static final void m7905b(C3366c2 c3366c2, C0799B c0799b, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        boolean z8;
        boolean z9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1114611403);
        int i9 = i8 | (c5155q2.m8524i(c3366c2) ? 4 : 2) | (c5155q2.m8524i(c0799b) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q2.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((i9 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            int m7910g = m7910g(c3366c2, c0799b);
            float f8 = 9;
            InterfaceC7738q m6850c = AbstractC3682f.m6850c(interfaceC7738q, AbstractC1523g.m3266b(f8), 0.0f, c5155q, (i9 >> 12) & 14, 6);
            StringBuilder sb = new StringBuilder("Open ");
            String str = c3366c2.f12135b;
            sb.append(str);
            InterfaceC7738q m10181g = AbstractC6065a.m10181g(m6850c, sb.toString(), null, AbstractC5147m.m8427F("Remove every episode of ", str), interfaceC5040a2, interfaceC5040a, 37);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10181g);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), 0.6666667f), AbstractC1523g.m3266b(f8));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q.m8530l(c5115v0)).f16785r;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, c2792a);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            AbstractC7585p.m13184c(c3366c2.f12136c, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
            float f9 = 5;
            AbstractC3780G1.m7033m(c3366c2.m6014b() == 1 ? "1 ep" : AbstractC0203L.m511l(c3366c2.m6014b(), " eps"), AbstractC6075a.m10197h(c6076b.mo590a(c7735n, c7730i), f9), c5155q, 0);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), 4), 28), AbstractC1523g.f5359a), C10548x.m17061c(0.6f, C10548x.f44714b), c2792a), false, null, new C3220h(0), interfaceC5040a2, 3);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10179e);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            AbstractC4239F0.m7398b(AbstractC5427e.m8935s(), AbstractC5147m.m8427F("Remove every episode of ", str), AbstractC6079e.m10221l(c7735n, 16), C10548x.f44717e, c5155q, 3456, 0);
            c5155q.m8536q(true);
            c5155q.m8506Y(1648908031);
            if (c3366c2.m6015c() > 0) {
                z8 = false;
                AbstractC3780G1.m7033m(AbstractC3265D2.m5772C(c3366c2.m6015c()), AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31605s), f9), c5155q, 0);
            } else {
                z8 = false;
            }
            c5155q.m8536q(z8);
            c5155q.m8506Y(1648916113);
            if (c3366c2.m6013a() > 0) {
                z9 = false;
                AbstractC3780G1.m7033m(AbstractC10303E.m16467u(c3366c2.m6013a(), "↓ "), AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31607u), f9), c5155q, 0);
            } else {
                z9 = false;
            }
            c5155q.m8536q(z9);
            c5155q.m8536q(true);
            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(c3366c2.f12135b, AbstractC6075a.m10201l(c7735n, 0.0f, f9, 0.0f, 0.0f, 13), 0L, 0L, C4871t.f19475v, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16152m, c5155q, 196656, 3120, 55260);
            AbstractC4237E3.m7395b(c0799b != null ? AbstractC5147m.m8427F("Last watched · EP ", AbstractC0802E.m1836b(c0799b.f2864d)) : m7910g > 0 ? AbstractC0203L.m511l(m7910g, " watched") : "Not started", null, ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16154o, c5155q, 0, 3120, 55290);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4787l(c3366c2, c0799b, interfaceC5040a, interfaceC5040a2, interfaceC7738q, i8, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:401:0x03d3, code lost:
    
        if (r12.m6013a() > 0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x03e9, code lost:
    
        if (r15 >= r12.m6014b()) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x03f0, code lost:
    
        if (r15 < r12.m6014b()) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:394:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x03ff A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x03f3  */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v54, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r51v0 */
    /* JADX WARN: Type inference failed for: r51v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r51v2 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7906c(int i8, final InterfaceC5042c interfaceC5042c, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        Object obj;
        Object obj2;
        boolean z8;
        Object obj3;
        String str;
        boolean z9;
        int ordinal;
        String str2;
        boolean z10;
        int i9;
        Object obj4;
        boolean z11;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        Object obj5;
        boolean z12;
        InterfaceC5122Z interfaceC5122Z3;
        List list;
        ArrayList arrayList;
        C5112U c5112u;
        C5130d0 c5130d0;
        boolean z13;
        Context context;
        ?? r51;
        C5155q c5155q2;
        int i10;
        InterfaceC5122Z interfaceC5122Z4;
        final InterfaceC5122Z interfaceC5122Z5;
        ArrayList arrayList2;
        Context context2;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        String str3;
        List list2;
        String m7911h;
        C6928a m12224b;
        Context context3;
        C3366c2 c3366c2;
        C7735n c7735n;
        ArrayList arrayList3;
        int i11;
        List list3;
        boolean z14;
        int i12;
        List list4;
        int i13;
        ArrayList arrayList4;
        final C3366c2 c3366c22;
        final boolean z15;
        Context context4;
        final Map map;
        int i14;
        boolean z16;
        InterfaceC7738q interfaceC7738q2;
        int i15;
        InterfaceC5042c interfaceC5042c2;
        InterfaceC7738q m10214e;
        boolean z17;
        boolean m8520g;
        Object m8497O;
        boolean m7238x;
        Object m8497O2;
        InterfaceC5040a interfaceC5040a;
        boolean m8524i;
        Object m8497O3;
        InterfaceC5040a interfaceC5040a2;
        boolean m7238x2;
        Object m8497O4;
        InterfaceC7738q interfaceC7738q3;
        String str4;
        ArrayList arrayList5;
        AbstractC5444k.m9028h(interfaceC5042c, "onPlayDownload");
        c5155q.m8509a0(-1522524892);
        int i16 = (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | i8 | 48;
        if ((i16 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q3 = interfaceC7738q;
            interfaceC5042c2 = interfaceC5042c;
            i15 = 4;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            Context context5 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context5), c5155q);
            C3355a1 c3355a1 = C3355a1.f12085a;
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c3355a1.m5982d(context5), c5155q);
            c3355a1.m5984g(context5);
            final InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C3355a1.f12089e, c5155q);
            C0812O c0812o = C0812O.f2913a;
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q);
            List list5 = (List) m8606z4.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(list5);
            Object m8497O5 = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8520g2 || m8497O5 == c5112u2) {
                List list6 = (List) m8606z4.getValue();
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list6, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                for (Object obj6 : list6) {
                    linkedHashMap.put(Integer.valueOf(((C0799B) obj6).f2861a), obj6);
                }
                c5155q.m8525i0(linkedHashMap);
                m8497O5 = linkedHashMap;
            }
            Map map2 = (Map) m8497O5;
            c5155q.m8536q(false);
            C3355a1 c3355a12 = C3355a1.f12085a;
            boolean z18 = !C3355a1.m5981r(context5);
            List list7 = (List) m8606z.getValue();
            List list8 = (List) m8606z2.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(list7) | c5155q.m8520g(list8);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == c5112u2) {
                m8497O6 = AbstractC12295c.m19510E((List) m8606z.getValue(), (List) m8606z2.getValue());
                c5155q.m8525i0(m8497O6);
            }
            List list9 = (List) m8497O6;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list9);
            Object m8497O7 = c5155q.m8497O();
            if (m7239y || m8497O7 == c5112u2) {
                m8497O7 = AbstractC12295c.m19512G(list9);
                c5155q.m8525i0(m8497O7);
            }
            List list10 = (List) m8497O7;
            c5155q.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O8 = c5155q.m8497O();
            if (m8497O8 == c5112u2) {
                m8497O8 = new C4782g(4);
                c5155q.m8525i0(m8497O8);
            }
            c5155q.m8536q(false);
            C7735n c7735n3 = c7735n2;
            InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O8, c5155q, 3072, 6);
            Object[] objArr2 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O9 = c5155q.m8497O();
            if (m8497O9 == c5112u2) {
                m8497O9 = new C4782g(0);
                c5155q.m8525i0(m8497O9);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O9, c5155q, 3072, 6);
            Object[] objArr3 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O10 = c5155q.m8497O();
            if (m8497O10 == c5112u2) {
                m8497O10 = new C4782g(1);
                c5155q.m8525i0(m8497O10);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr3, null, (InterfaceC5040a) m8497O10, c5155q, 3072, 6);
            Object[] objArr4 = new Object[0];
            c5155q.m8506Y(1849434622);
            Object m8497O11 = c5155q.m8497O();
            if (m8497O11 == c5112u2) {
                m8497O11 = new C4782g(2);
                c5155q.m8525i0(m8497O11);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr4, null, (InterfaceC5040a) m8497O11, c5155q, 3072, 6);
            C3208b c3208b = EnumC4780e.f18948p;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            while (true) {
                if (m16464r.hasNext()) {
                    obj = m16464r.next();
                    if (AbstractC5444k.m9023c(((EnumC4780e) obj).name(), (String) interfaceC5122Z9.getValue())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            EnumC4780e enumC4780e = (EnumC4780e) obj;
            if (enumC4780e == null) {
                enumC4780e = EnumC4780e.f18946n;
            }
            EnumC4780e enumC4780e2 = enumC4780e;
            C3208b c3208b2 = EnumC4779d.f18944p;
            C1134c m16464r2 = AbstractC10303E.m16464r(c3208b2, c3208b2);
            while (true) {
                if (m16464r2.hasNext()) {
                    obj2 = m16464r2.next();
                    if (AbstractC5444k.m9023c(((EnumC4779d) obj2).name(), (String) interfaceC5122Z11.getValue())) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            EnumC4779d enumC4779d = (EnumC4779d) obj2;
            if (enumC4779d == null) {
                enumC4779d = EnumC4779d.f18942n;
            }
            EnumC4779d enumC4779d2 = enumC4779d;
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(list9);
            Object m8497O12 = c5155q.m8497O();
            if (m8520g4 || m8497O12 == c5112u2) {
                List list11 = list9;
                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(list11, 10));
                Iterator it = list11.iterator();
                while (it.hasNext()) {
                    arrayList6.add(((C3356a2) it.next()).m5990b().f12239h);
                }
                ArrayList arrayList7 = new ArrayList();
                int size = arrayList6.size();
                int i17 = 0;
                while (i17 < size) {
                    Object obj7 = arrayList6.get(i17);
                    i17++;
                    if (!AbstractC7049p.m12354c1((String) obj7)) {
                        arrayList7.add(obj7);
                    }
                }
                List m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList7));
                List m7871M = AbstractC4759u.m7871M(new C3855Z1(null, "Any audio"));
                List<String> list12 = m2323i1;
                ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(list12, 10));
                for (String str5 : list12) {
                    Locale locale = Locale.US;
                    AbstractC5444k.m9027g(locale, "US");
                    String upperCase = str5.toUpperCase(locale);
                    AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    arrayList8.add(new C3855Z1(str5, upperCase));
                }
                m8497O12 = AbstractC1147p.m2317c1(m7871M, arrayList8);
                c5155q.m8525i0(m8497O12);
            }
            List list13 = (List) m8497O12;
            c5155q.m8536q(false);
            String str6 = (String) interfaceC5122Z8.getValue();
            String str7 = (String) interfaceC5122Z10.getValue();
            c5155q.m8506Y(-1224400529);
            boolean m8520g5 = c5155q.m8520g(str6) | c5155q.m8520g(list10) | c5155q.m8516e(enumC4780e2.ordinal()) | c5155q.m8520g(str7) | c5155q.m8516e(enumC4779d2.ordinal()) | c5155q.m8520g(map2);
            Object m8497O13 = c5155q.m8497O();
            if (m8520g5 || m8497O13 == c5112u2) {
                String str8 = (String) interfaceC5122Z8.getValue();
                String str9 = (String) interfaceC5122Z10.getValue();
                String obj8 = AbstractC7049p.m12333E1(str8).toString();
                ArrayList arrayList9 = new ArrayList();
                for (Object obj9 : list10) {
                    C3366c2 c3366c23 = (C3366c2) obj9;
                    boolean z19 = AbstractC7049p.m12354c1(obj8) || AbstractC7049p.m12340O0(c3366c23.f12135b, obj8, true);
                    if (str9 != null) {
                        List list14 = c3366c23.f12137d;
                        str = obj8;
                        if (!(list14 instanceof Collection) || !list14.isEmpty()) {
                            Iterator it2 = list14.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC5444k.m9023c(((C3356a2) it2.next()).m5990b().f12239h, str9)) {
                                }
                            }
                        }
                        z9 = false;
                        int m7910g = m7910g(c3366c23, (C0799B) map2.get(Integer.valueOf(c3366c23.f12134a)));
                        boolean z20 = z9;
                        ordinal = enumC4780e2.ordinal();
                        if (ordinal == 0) {
                            str2 = str9;
                            if (ordinal != 1) {
                                if (ordinal == 2) {
                                    if (c3366c23.m6014b() > 0) {
                                    }
                                    z10 = false;
                                } else if (ordinal != 3) {
                                    throw new C0907f();
                                }
                            }
                            if (!z19 && z20 && z10) {
                                arrayList9.add(obj9);
                            }
                            obj8 = str;
                            str9 = str2;
                        } else {
                            str2 = str9;
                        }
                        z10 = true;
                        if (!z19) {
                            arrayList9.add(obj9);
                        }
                        obj8 = str;
                        str9 = str2;
                    } else {
                        str = obj8;
                    }
                    z9 = true;
                    int m7910g2 = m7910g(c3366c23, (C0799B) map2.get(Integer.valueOf(c3366c23.f12134a)));
                    boolean z202 = z9;
                    ordinal = enumC4780e2.ordinal();
                    if (ordinal == 0) {
                    }
                    z10 = true;
                    if (!z19) {
                    }
                    obj8 = str;
                    str9 = str2;
                }
                int ordinal2 = enumC4779d2.ordinal();
                if (ordinal2 == 0) {
                    z8 = false;
                    obj3 = arrayList9;
                } else if (ordinal2 != 1) {
                    if (ordinal2 == 2) {
                        obj3 = AbstractC1147p.m2324j1(arrayList9, new C4774J(1));
                    } else {
                        if (ordinal2 != 3) {
                            throw new C0907f();
                        }
                        obj3 = AbstractC1147p.m2324j1(arrayList9, new C4774J(2));
                    }
                    z8 = false;
                } else {
                    z8 = false;
                    obj3 = AbstractC1147p.m2324j1(arrayList9, new C4774J(0));
                }
                c5155q.m8525i0(obj3);
                i9 = z8;
            } else {
                obj3 = m8497O13;
                i9 = 0;
            }
            List list15 = (List) obj3;
            c5155q.m8536q(i9);
            Object[] objArr5 = new Object[i9];
            c5155q.m8506Y(1849434622);
            Object m8497O14 = c5155q.m8497O();
            if (m8497O14 == c5112u2) {
                m8497O14 = new C4782g(3);
                c5155q.m8525i0(m8497O14);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr5, null, (InterfaceC5040a) m8497O14, c5155q, 3072, 6);
            Iterator it3 = list10.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj4 = null;
                    break;
                }
                obj4 = it3.next();
                int i18 = ((C3366c2) obj4).f12134a;
                Integer num = (Integer) interfaceC5122Z12.getValue();
                if (num != null && i18 == num.intValue()) {
                    break;
                }
            }
            C3366c2 c3366c24 = (C3366c2) obj4;
            Integer num2 = (Integer) interfaceC5122Z12.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g6 = c5155q.m8520g(num2);
            Object m8497O15 = c5155q.m8497O();
            C5112U c5112u3 = C5112U.f20651r;
            if (m8520g6 || m8497O15 == c5112u2) {
                C5136g0 m8564S = AbstractC5157r.m8564S(null, c5112u3);
                c5155q.m8525i0(m8564S);
                m8497O15 = m8564S;
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O15;
            c5155q.m8536q(false);
            Integer num3 = (Integer) interfaceC5122Z12.getValue();
            String str10 = (String) interfaceC5122Z13.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8520g7 = c5155q.m8520g(num3) | c5155q.m8520g(str10);
            Object m8497O16 = c5155q.m8497O();
            if (m8520g7 || m8497O16 == c5112u2) {
                z11 = false;
                m8497O16 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O16);
            } else {
                z11 = false;
            }
            C5130d0 c5130d02 = (C5130d0) m8497O16;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, z11);
            if (m507h == c5112u2) {
                m507h = AbstractC5157r.m8564S(null, c5112u3);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u2) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u3);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            Iterator it4 = list9.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    interfaceC5122Z = interfaceC5122Z15;
                    interfaceC5122Z2 = interfaceC5122Z13;
                    obj5 = null;
                    break;
                } else {
                    obj5 = it4.next();
                    interfaceC5122Z = interfaceC5122Z15;
                    interfaceC5122Z2 = interfaceC5122Z13;
                    if (AbstractC5444k.m9023c(((C3356a2) obj5).f12094a, (String) interfaceC5122Z14.getValue())) {
                        break;
                    }
                    interfaceC5122Z15 = interfaceC5122Z;
                    interfaceC5122Z13 = interfaceC5122Z2;
                }
            }
            C3356a2 c3356a2 = (C3356a2) obj5;
            Integer num4 = (Integer) interfaceC5122Z12.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g8 = c5155q.m8520g(num4);
            Object m8497O17 = c5155q.m8497O();
            if (m8520g8 || m8497O17 == c5112u2) {
                m8497O17 = AbstractC5157r.m8564S(C1120B.f3914m, c5112u3);
                c5155q.m8525i0(m8497O17);
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m8497O17;
            c5155q.m8536q(false);
            Integer num5 = (Integer) interfaceC5122Z12.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g9 = c5155q.m8520g(num5);
            Object m8497O18 = c5155q.m8497O();
            if (m8520g9 || m8497O18 == c5112u2) {
                m8497O18 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                c5155q.m8525i0(m8497O18);
            }
            InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8497O18;
            c5155q.m8536q(false);
            List list16 = c3366c24 != null ? c3366c24.f12137d : null;
            C1157z c1157z = C1157z.f3959m;
            if (list16 == null) {
                list16 = c1157z;
            }
            ArrayList arrayList10 = new ArrayList();
            Iterator it5 = list16.iterator();
            while (it5.hasNext()) {
                Iterator it6 = it5;
                Object next = it6.next();
                Map map3 = map2;
                if (((Set) interfaceC5122Z16.getValue()).contains(((C3356a2) next).m5989a())) {
                    arrayList10.add(next);
                }
                it5 = it6;
                map2 = map3;
            }
            Map map4 = map2;
            boolean isEmpty = arrayList10.isEmpty();
            final boolean z21 = !isEmpty;
            Integer m7907d = m7907d(interfaceC5122Z12);
            c5155q.m8506Y(-1633490746);
            boolean m8520g10 = c5155q.m8520g(interfaceC5122Z12) | c5155q.m8524i(c3366c24);
            Object m8497O19 = c5155q.m8497O();
            if (m8520g10 || m8497O19 == c5112u2) {
                z12 = z18;
                m8497O19 = new C4792q(c3366c24, interfaceC5122Z12, null);
                c5155q.m8525i0(m8497O19);
            } else {
                z12 = z18;
            }
            c5155q.m8539t();
            AbstractC5157r.m8586h(m7907d, c3366c24, (InterfaceC5044e) m8497O19, c5155q);
            String str11 = (String) interfaceC5122Z14.getValue();
            c5155q.m8506Y(-1633490746);
            boolean m8524i2 = c5155q.m8524i(c3356a2);
            Object m8497O20 = c5155q.m8497O();
            if (m8524i2 || m8497O20 == c5112u2) {
                m8497O20 = new C4767C(c3356a2, interfaceC5122Z14, null);
                c5155q.m8525i0(m8497O20);
            }
            c5155q.m8539t();
            AbstractC5157r.m8586h(str11, c3356a2, (InterfaceC5044e) m8497O20, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8520g11 = c5155q.m8520g(interfaceC5122Z16);
            Object m8497O21 = c5155q.m8497O();
            if (m8520g11 || m8497O21 == c5112u2) {
                m8497O21 = new C3880e2(21, interfaceC5122Z16);
                c5155q.m8525i0(m8497O21);
            }
            c5155q.m8539t();
            AbstractC3489c.m6447a(z21, (InterfaceC5040a) m8497O21, c5155q, 0, 0);
            boolean z22 = m7907d(interfaceC5122Z12) != null && isEmpty;
            c5155q.m8506Y(5004770);
            boolean m8520g12 = c5155q.m8520g(interfaceC5122Z12);
            Object m8497O22 = c5155q.m8497O();
            if (m8520g12 || m8497O22 == c5112u2) {
                m8497O22 = new C3880e2(22, interfaceC5122Z12);
                c5155q.m8525i0(m8497O22);
            }
            c5155q.m8539t();
            AbstractC3489c.m6447a(z22, (InterfaceC5040a) m8497O22, c5155q, 0, 0);
            c5155q.m8506Y(1437579399);
            if (c3356a2 != null) {
                String str12 = c3356a2.m5990b().m6086n() + " · Episode " + c3356a2.m5990b().m6078f() + " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                c5155q.m8506Y(-1746271574);
                boolean m8524i3 = c5155q.m8524i(context5) | c5155q.m8524i(c3356a2);
                Object m8497O23 = c5155q.m8497O();
                if (m8524i3 || m8497O23 == c5112u2) {
                    m8497O23 = new C4784i(context5, c3356a2, interfaceC5122Z14, 0);
                    c5155q.m8525i0(m8497O23);
                }
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O23;
                Object m413y = AbstractC0165m.m413y(5004770, c5155q);
                if (m413y == c5112u2) {
                    m413y = new C3880e2(23, interfaceC5122Z14);
                    c5155q.m8525i0(m413y);
                }
                c5155q.m8539t();
                arrayList = arrayList10;
                c5130d0 = c5130d02;
                r51 = 0;
                interfaceC5122Z3 = interfaceC5122Z14;
                list = list10;
                c5112u = c5112u2;
                z13 = z12;
                i10 = 1;
                context = context5;
                AbstractC4582z.m7604c("Remove download", "Remove this episode?", str12, "Remove episode", interfaceC5040a3, (InterfaceC5040a) m413y, null, null, false, false, null, c5155q, 199734, 1984);
                c5155q2 = c5155q;
            } else {
                interfaceC5122Z3 = interfaceC5122Z14;
                list = list10;
                arrayList = arrayList10;
                c5112u = c5112u2;
                c5130d0 = c5130d02;
                z13 = z12;
                context = context5;
                r51 = 0;
                c5155q2 = c5155q;
                i10 = 1;
            }
            c5155q2.m8539t();
            c5155q2.m8506Y(1437602417);
            if (!((Boolean) interfaceC5122Z17.getValue()).booleanValue() || isEmpty) {
                interfaceC5122Z4 = interfaceC5122Z17;
                interfaceC5122Z5 = interfaceC5122Z16;
                arrayList2 = arrayList;
            } else {
                String m513n = arrayList.size() == i10 ? "Remove this episode?" : AbstractC0203L.m513n("Remove ", arrayList.size(), " episodes?");
                String m7912i = m7912i(arrayList.size());
                if (c3366c24 == null || (str4 = c3366c24.f12135b) == null) {
                    str4 = "this anime";
                }
                String str13 = m7912i + " of " + str4 + " go from this device, along with any MP4 copies in the Downloads folder. Your watch progress is untouched.";
                String str14 = "Remove " + m7912i(arrayList.size());
                c5155q2.m8506Y(-1224400529);
                ArrayList arrayList11 = arrayList;
                boolean m8524i4 = c5155q2.m8524i(arrayList11) | c5155q2.m8524i(context) | c5155q2.m8520g(interfaceC5122Z16) | c5155q2.m8520g(interfaceC5122Z17);
                Object m8497O24 = c5155q2.m8497O();
                if (m8524i4 || m8497O24 == c5112u) {
                    m8497O24 = new C4066D1(arrayList11, context, interfaceC5122Z16, interfaceC5122Z17, 2);
                    arrayList5 = arrayList11;
                    interfaceC5122Z5 = interfaceC5122Z16;
                    interfaceC5122Z4 = interfaceC5122Z17;
                    c5155q2.m8525i0(m8497O24);
                } else {
                    interfaceC5122Z4 = interfaceC5122Z17;
                    interfaceC5122Z5 = interfaceC5122Z16;
                    arrayList5 = arrayList11;
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O24;
                boolean m7238x3 = AbstractC4069E1.m7238x(c5155q2, 5004770, interfaceC5122Z4);
                Object m8497O25 = c5155q2.m8497O();
                if (m7238x3 || m8497O25 == c5112u) {
                    m8497O25 = new C3880e2(24, interfaceC5122Z4);
                    c5155q2.m8525i0(m8497O25);
                }
                c5155q2.m8539t();
                arrayList2 = arrayList5;
                AbstractC4582z.m7604c("Remove downloads", m513n, str13, str14, interfaceC5040a4, (InterfaceC5040a) m8497O25, null, null, false, false, null, c5155q, 6, 1984);
                c5155q2 = c5155q;
            }
            c5155q2.m8539t();
            C3366c2 c3366c25 = (C3366c2) interfaceC5122Z.getValue();
            c5155q2.m8506Y(1437632125);
            if (c3366c25 == null) {
                Context context6 = context;
                interfaceC5122Z7 = interfaceC5122Z12;
                context2 = context6;
            } else {
                String str15 = "Every saved episode of " + c3366c25.f12135b + " goes from this device, along with any MP4 copies in the Downloads folder. Your watch progress is untouched.";
                c5155q2.m8506Y(-1224400529);
                boolean m8524i5 = c5155q2.m8524i(c3366c25) | c5155q2.m8524i(context) | c5155q2.m8520g(interfaceC5122Z12);
                Object m8497O26 = c5155q2.m8497O();
                if (m8524i5 || m8497O26 == c5112u) {
                    Context context7 = context;
                    InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z;
                    m8497O26 = new C4789n(c3366c25, context7, interfaceC5122Z18, interfaceC5122Z12, 0);
                    context2 = context7;
                    interfaceC5122Z6 = interfaceC5122Z18;
                    interfaceC5122Z7 = interfaceC5122Z12;
                    c5155q2.m8525i0(m8497O26);
                } else {
                    Context context8 = context;
                    interfaceC5122Z7 = interfaceC5122Z12;
                    context2 = context8;
                    interfaceC5122Z6 = interfaceC5122Z;
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O26;
                Object m413y2 = AbstractC0165m.m413y(5004770, c5155q2);
                if (m413y2 == c5112u) {
                    m413y2 = new C3880e2(25, interfaceC5122Z6);
                    c5155q2.m8525i0(m413y2);
                }
                c5155q2.m8539t();
                interfaceC5122Z = interfaceC5122Z6;
                AbstractC4582z.m7604c("Remove downloads", "Remove all episodes?", str15, "Remove all", interfaceC5040a5, (InterfaceC5040a) m413y2, null, null, false, false, null, c5155q, 199734, 1984);
                c5155q2 = c5155q;
            }
            c5155q2.m8539t();
            InterfaceC7738q m13013b = AbstractC7501g.m13013b(AbstractC6079e.m10213d(c7735n3));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int m8555J = AbstractC5157r.m8555J(c5155q2);
            InterfaceC5142j0 m8483A = c5155q2.m8483A();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m13013b);
            InterfaceC1392l.f4899d.getClass();
            C1388j m3068a = C1390k.m3068a();
            if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                AbstractC5157r.m8558M();
                throw r51;
            }
            c5155q2.m8513c0();
            if (c5155q2.m8486D()) {
                c5155q2.m8532m(m3068a);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q2, m8483A);
            C1386i m3069b = C1390k.m3069b();
            if (c5155q2.m8486D() || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(m8555J))) {
                AbstractC10303E.m16437A(m8555J, c5155q2, m8555J, m3069b);
            }
            AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q2, m13360c);
            c5155q2.m8506Y(-1480137833);
            if (!isEmpty) {
                str3 = AbstractC0203L.m511l(arrayList2.size(), " selected");
            } else if (c3366c24 == null || (str3 = c3366c24.f12135b) == null) {
                str3 = "Downloads";
            }
            if (isEmpty) {
                list2 = list;
                m7911h = m7911h(c3366c24, list2);
            } else {
                m7911h = m7916m(arrayList2);
                list2 = list;
            }
            if (!isEmpty) {
                c5155q2.m8506Y(-1479911658);
                m12224b = AbstractC6929b.m12224b(2109607964, new C3021Q(2, interfaceC5122Z5), c5155q2);
                c5155q2.m8539t();
            } else if (m7907d(interfaceC5122Z7) == null) {
                c5155q2.m8506Y(-1479319249);
                c5155q2.m8539t();
                m12224b = r51;
            } else {
                c5155q2.m8506Y(-1479272810);
                m12224b = AbstractC6929b.m12224b(-1767856333, new C3021Q(3, interfaceC5122Z7), c5155q2);
                c5155q2.m8539t();
            }
            InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z7;
            AbstractC3780G1.m6999O(str3, null, m7911h, m12224b, null, null, c5155q2, 0, 50);
            c5155q2.m8506Y(1891963587);
            if (list2.isEmpty()) {
                InterfaceC7738q m10213d = AbstractC6079e.m10213d(c7735n3);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                int m8555J2 = AbstractC5157r.m8555J(c5155q2);
                InterfaceC5142j0 m8483A2 = c5155q2.m8483A();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10213d);
                C1388j m3068a2 = C1390k.m3068a();
                if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                    AbstractC5157r.m8558M();
                    throw r51;
                }
                c5155q2.m8513c0();
                if (c5155q2.m8486D()) {
                    c5155q2.m8532m(m3068a2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q2, m587e);
                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q2, m8483A2);
                C1386i m3069b2 = C1390k.m3069b();
                if (c5155q2.m8486D() || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(m8555J2))) {
                    AbstractC10303E.m16437A(m8555J2, c5155q2, m8555J2, m3069b2);
                }
                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q2, m13360c2);
                AbstractC4237E3.m7395b("Nothing downloaded yet. Save an episode from its watch page to keep it here.", AbstractC6075a.m10199j(c7735n3, 32, 0.0f, 2), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).m7487b(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).m7413a(), c5155q, 54, 0, 65528);
                c5155q.m8538s();
                c5155q.m8539t();
                c5155q.m8539t();
                interfaceC5042c2 = interfaceC5042c;
            } else {
                c5155q2.m8539t();
                c5155q2.m8506Y(1891984750);
                if (c3366c24 == null) {
                    AbstractC12295c.m19524a(AbstractC6079e.m10213d(c7735n3), null, false, AbstractC6929b.m12224b(1691000518, new C4766B(c3679c, interfaceC5122Z8, list15, enumC4780e2, interfaceC5122Z9, list13, interfaceC5122Z10, enumC4779d2, interfaceC5122Z11, map4, interfaceC5122Z19, interfaceC5122Z), c5155q2), c5155q2, 3078, 6);
                    c5155q2.m8539t();
                    c5155q2.m8539t();
                    interfaceC5042c2 = interfaceC5042c;
                    c7735n3 = c7735n3;
                } else {
                    c5155q2.m8539t();
                    List list17 = c3366c24.f12137d;
                    List list18 = list17;
                    ArrayList arrayList12 = new ArrayList(AbstractC1149r.m2354q0(list18, 10));
                    Iterator it7 = list18.iterator();
                    while (it7.hasNext()) {
                        arrayList12.add(((C3356a2) it7.next()).m5990b().m6077e());
                    }
                    List<String> m2295G0 = AbstractC1147p.m2295G0(arrayList12);
                    ArrayList arrayList13 = new ArrayList();
                    for (Object obj10 : list17) {
                        C3356a2 c3356a22 = (C3356a2) obj10;
                        if (((String) interfaceC5122Z2.getValue()) == null || AbstractC5444k.m9023c(c3356a22.m5990b().m6077e(), (String) interfaceC5122Z2.getValue())) {
                            arrayList13.add(obj10);
                        }
                    }
                    ArrayList m19509D = AbstractC12295c.m19509D(arrayList13);
                    int m8389f = c5130d0.m8389f();
                    int m6297A = AbstractC3487a.m6297A(AbstractC1148q.m2344g0(m19509D), 0);
                    if (m8389f > m6297A) {
                        m8389f = m6297A;
                    }
                    C3361b2 c3361b2 = (C3361b2) AbstractC1147p.m2302N0(m8389f, m19509D);
                    final List list19 = c3361b2 != null ? c3361b2.f12113b : r51;
                    if (list19 == null) {
                        list19 = c1157z;
                    }
                    c5155q2.m8506Y(1892168513);
                    if (isEmpty) {
                        context3 = context2;
                        c3366c2 = c3366c24;
                        c7735n = c7735n3;
                        arrayList3 = m19509D;
                        i11 = m8389f;
                        list3 = list19;
                        z14 = z13;
                        i12 = 4;
                    } else {
                        boolean z23 = z13;
                        ArrayList m7913j = m7913j(arrayList2, (Map) m8606z3.getValue(), z23);
                        if (list19.isEmpty()) {
                            c3366c2 = c3366c24;
                        } else {
                            List list20 = list19;
                            if (!(list20 instanceof Collection) || !list20.isEmpty()) {
                                Iterator it8 = list20.iterator();
                                while (it8.hasNext()) {
                                    c3366c2 = c3366c24;
                                    if (((Set) interfaceC5122Z5.getValue()).contains(((C3356a2) it8.next()).m5989a())) {
                                        c3366c24 = c3366c2;
                                    }
                                }
                            }
                            c3366c2 = c3366c24;
                            z17 = true;
                            arrayList3 = m19509D;
                            int size2 = m7913j.size();
                            c5155q2.m8506Y(-1633490746);
                            m8520g = c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8524i(list19);
                            boolean z24 = z17;
                            m8497O = c5155q2.m8497O();
                            if (!m8520g || m8497O == c5112u) {
                                final int i19 = 0;
                                m8497O = new InterfaceC5040a() { // from class: U4.o
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i19) {
                                            case 0:
                                                InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                                                Set set = (Set) interfaceC5122Z20.getValue();
                                                List list21 = list19;
                                                ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
                                                Iterator it9 = list21.iterator();
                                                while (it9.hasNext()) {
                                                    arrayList14.add(((C3356a2) it9.next()).f12094a);
                                                }
                                                interfaceC5122Z20.setValue(AbstractC1130L.m2242U(set, arrayList14));
                                                break;
                                            default:
                                                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                                                Set set2 = (Set) interfaceC5122Z21.getValue();
                                                List list22 = list19;
                                                ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
                                                Iterator it10 = list22.iterator();
                                                while (it10.hasNext()) {
                                                    arrayList15.add(((C3356a2) it10.next()).f12094a);
                                                }
                                                interfaceC5122Z21.setValue(AbstractC1130L.m2241T(set2, AbstractC1147p.m2337w1(arrayList15)));
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q2.m8525i0(m8497O);
                            }
                            InterfaceC5040a interfaceC5040a6 = (InterfaceC5040a) m8497O;
                            m7238x = AbstractC4069E1.m7238x(c5155q2, -1633490746, interfaceC5122Z5) | c5155q2.m8524i(list19);
                            m8497O2 = c5155q2.m8497O();
                            if (!m7238x || m8497O2 == c5112u) {
                                final int i20 = 1;
                                m8497O2 = new InterfaceC5040a() { // from class: U4.o
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i20) {
                                            case 0:
                                                InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                                                Set set = (Set) interfaceC5122Z20.getValue();
                                                List list21 = list19;
                                                ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
                                                Iterator it9 = list21.iterator();
                                                while (it9.hasNext()) {
                                                    arrayList14.add(((C3356a2) it9.next()).f12094a);
                                                }
                                                interfaceC5122Z20.setValue(AbstractC1130L.m2242U(set, arrayList14));
                                                break;
                                            default:
                                                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                                                Set set2 = (Set) interfaceC5122Z21.getValue();
                                                List list22 = list19;
                                                ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
                                                Iterator it10 = list22.iterator();
                                                while (it10.hasNext()) {
                                                    arrayList15.add(((C3356a2) it10.next()).f12094a);
                                                }
                                                interfaceC5122Z21.setValue(AbstractC1130L.m2241T(set2, AbstractC1147p.m2337w1(arrayList15)));
                                                break;
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                c5155q2.m8525i0(m8497O2);
                            }
                            interfaceC5040a = (InterfaceC5040a) m8497O2;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(-1746271574);
                            m8524i = c5155q2.m8524i(m7913j) | c5155q2.m8524i(context2) | c5155q2.m8520g(interfaceC5122Z5);
                            m8497O3 = c5155q2.m8497O();
                            if (!m8524i || m8497O3 == c5112u) {
                                interfaceC5040a2 = interfaceC5040a;
                                m8497O3 = new C2492k2(m7913j, context2, interfaceC5122Z5, 5);
                                c5155q2.m8525i0(m8497O3);
                            } else {
                                interfaceC5040a2 = interfaceC5040a;
                            }
                            InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O3;
                            m7238x2 = AbstractC4069E1.m7238x(c5155q2, 5004770, interfaceC5122Z4);
                            m8497O4 = c5155q2.m8497O();
                            if (!m7238x2 || m8497O4 == c5112u) {
                                m8497O4 = new C3880e2(26, interfaceC5122Z4);
                                c5155q2.m8525i0(m8497O4);
                            }
                            c5155q2.m8539t();
                            context3 = context2;
                            i12 = 4;
                            i11 = m8389f;
                            C5155q c5155q3 = c5155q2;
                            c7735n = c7735n3;
                            z14 = z23;
                            list3 = list19;
                            m7904a(z24, size2, interfaceC5040a6, interfaceC5040a2, interfaceC5040a7, (InterfaceC5040a) m8497O4, AbstractC6075a.m10198i(c7735n3, c3679c.m6840b(), 4), c5155q3, 0);
                            c5155q2 = c5155q3;
                        }
                        z17 = false;
                        arrayList3 = m19509D;
                        int size22 = m7913j.size();
                        c5155q2.m8506Y(-1633490746);
                        m8520g = c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8524i(list19);
                        boolean z242 = z17;
                        m8497O = c5155q2.m8497O();
                        if (!m8520g) {
                        }
                        final int i192 = 0;
                        m8497O = new InterfaceC5040a() { // from class: U4.o
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i192) {
                                    case 0:
                                        InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                                        Set set = (Set) interfaceC5122Z20.getValue();
                                        List list21 = list19;
                                        ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
                                        Iterator it9 = list21.iterator();
                                        while (it9.hasNext()) {
                                            arrayList14.add(((C3356a2) it9.next()).f12094a);
                                        }
                                        interfaceC5122Z20.setValue(AbstractC1130L.m2242U(set, arrayList14));
                                        break;
                                    default:
                                        InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                                        Set set2 = (Set) interfaceC5122Z21.getValue();
                                        List list22 = list19;
                                        ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
                                        Iterator it10 = list22.iterator();
                                        while (it10.hasNext()) {
                                            arrayList15.add(((C3356a2) it10.next()).f12094a);
                                        }
                                        interfaceC5122Z21.setValue(AbstractC1130L.m2241T(set2, AbstractC1147p.m2337w1(arrayList15)));
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O);
                        InterfaceC5040a interfaceC5040a62 = (InterfaceC5040a) m8497O;
                        m7238x = AbstractC4069E1.m7238x(c5155q2, -1633490746, interfaceC5122Z5) | c5155q2.m8524i(list19);
                        m8497O2 = c5155q2.m8497O();
                        if (!m7238x) {
                        }
                        final int i202 = 1;
                        m8497O2 = new InterfaceC5040a() { // from class: U4.o
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                switch (i202) {
                                    case 0:
                                        InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                                        Set set = (Set) interfaceC5122Z20.getValue();
                                        List list21 = list19;
                                        ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
                                        Iterator it9 = list21.iterator();
                                        while (it9.hasNext()) {
                                            arrayList14.add(((C3356a2) it9.next()).f12094a);
                                        }
                                        interfaceC5122Z20.setValue(AbstractC1130L.m2242U(set, arrayList14));
                                        break;
                                    default:
                                        InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z5;
                                        Set set2 = (Set) interfaceC5122Z21.getValue();
                                        List list22 = list19;
                                        ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
                                        Iterator it10 = list22.iterator();
                                        while (it10.hasNext()) {
                                            arrayList15.add(((C3356a2) it10.next()).f12094a);
                                        }
                                        interfaceC5122Z21.setValue(AbstractC1130L.m2241T(set2, AbstractC1147p.m2337w1(arrayList15)));
                                        break;
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                        interfaceC5040a = (InterfaceC5040a) m8497O2;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(-1746271574);
                        m8524i = c5155q2.m8524i(m7913j) | c5155q2.m8524i(context2) | c5155q2.m8520g(interfaceC5122Z5);
                        m8497O3 = c5155q2.m8497O();
                        if (m8524i) {
                        }
                        interfaceC5040a2 = interfaceC5040a;
                        m8497O3 = new C2492k2(m7913j, context2, interfaceC5122Z5, 5);
                        c5155q2.m8525i0(m8497O3);
                        InterfaceC5040a interfaceC5040a72 = (InterfaceC5040a) m8497O3;
                        m7238x2 = AbstractC4069E1.m7238x(c5155q2, 5004770, interfaceC5122Z4);
                        m8497O4 = c5155q2.m8497O();
                        if (!m7238x2) {
                        }
                        m8497O4 = new C3880e2(26, interfaceC5122Z4);
                        c5155q2.m8525i0(m8497O4);
                        c5155q2.m8539t();
                        context3 = context2;
                        i12 = 4;
                        i11 = m8389f;
                        C5155q c5155q32 = c5155q2;
                        c7735n = c7735n3;
                        z14 = z23;
                        list3 = list19;
                        m7904a(z242, size22, interfaceC5040a62, interfaceC5040a2, interfaceC5040a72, (InterfaceC5040a) m8497O4, AbstractC6075a.m10198i(c7735n3, c3679c.m6840b(), 4), c5155q32, 0);
                        c5155q2 = c5155q32;
                    }
                    c5155q2.m8539t();
                    c5155q2.m8506Y(1892207449);
                    if (m2295G0.size() > 1) {
                        m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                        InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10214e, c3679c.m6840b(), i12);
                        float f8 = 8;
                        C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q2, 6);
                        int m8555J3 = AbstractC5157r.m8555J(c5155q2);
                        InterfaceC5142j0 m8483A3 = c5155q2.m8483A();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10198i);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j m3068a3 = C1390k.m3068a();
                        if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                            AbstractC5157r.m8558M();
                            throw r51;
                        }
                        c5155q2.m8513c0();
                        if (c5155q2.m8486D()) {
                            c5155q2.m8532m(m3068a3);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q2, m589b);
                        AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q2, m8483A3);
                        C1386i m3069b3 = C1390k.m3069b();
                        if (c5155q2.m8486D() || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(m8555J3))) {
                            AbstractC10303E.m16437A(m8555J3, c5155q2, m8555J3, m3069b3);
                        }
                        AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q2, m13360c3);
                        List list21 = list3;
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                        C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q2));
                        boolean z25 = ((String) interfaceC5122Z2.getValue()) == null;
                        InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                        C5112U c5112u4 = c5112u;
                        ArrayList arrayList14 = arrayList3;
                        list4 = list21;
                        i13 = i11;
                        C5155q c5155q4 = c5155q2;
                        Context context9 = context3;
                        InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z2;
                        InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q4, 6, 4);
                        c5155q4.m8506Y(5004770);
                        boolean m8520g13 = c5155q4.m8520g(interfaceC5122Z21);
                        Object m8497O27 = c5155q4.m8497O();
                        if (m8520g13 || m8497O27 == c5112u4) {
                            m8497O27 = new C3880e2(27, interfaceC5122Z21);
                            c5155q4.m8525i0(m8497O27);
                        }
                        c5155q4.m8539t();
                        boolean z26 = z14;
                        c3366c22 = c3366c2;
                        ArrayList arrayList15 = arrayList14;
                        interfaceC5122Z5 = interfaceC5122Z20;
                        c5112u = c5112u4;
                        InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z21;
                        AbstractC4365h0.m7478c(z25, (InterfaceC5040a) m8497O27, AbstractC4778c.f18932d, m6856a, false, null, null, null, m6863e, null, null, c5155q4, 384, 3824);
                        c5155q2 = c5155q4;
                        c5155q2.m8506Y(412977045);
                        for (String str16 : m2295G0) {
                            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                            C4417r2 m6863e2 = m6858c2.m6863e(AbstractC4219B0.m7373b(c5155q2));
                            boolean m9023c = AbstractC5444k.m9023c((String) interfaceC5122Z22.getValue(), str16);
                            InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z5;
                            C5112U c5112u5 = c5112u;
                            C3366c2 c3366c26 = c3366c22;
                            ArrayList arrayList16 = arrayList15;
                            C5155q c5155q5 = c5155q2;
                            InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z22;
                            boolean z27 = z26;
                            InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3266b(f8), 0.0f, c5155q5, 6, 4);
                            C7735n c7735n4 = c7735n;
                            c5155q5.m8506Y(-1633490746);
                            boolean m8520g14 = c5155q5.m8520g(interfaceC5122Z24) | c5155q5.m8520g(str16);
                            Object m8497O28 = c5155q5.m8497O();
                            if (m8520g14 || m8497O28 == c5112u5) {
                                m8497O28 = new C4781f(str16, interfaceC5122Z24, 0);
                                c5155q5.m8525i0(m8497O28);
                            }
                            c5155q5.m8539t();
                            interfaceC5122Z22 = interfaceC5122Z24;
                            z26 = z27;
                            interfaceC5122Z5 = interfaceC5122Z23;
                            c3366c22 = c3366c26;
                            c5112u = c5112u5;
                            AbstractC4365h0.m7478c(m9023c, (InterfaceC5040a) m8497O28, AbstractC6929b.m12224b(743148057, new C3018N(str16, 6), c5155q5), m6856a2, false, null, null, null, m6863e2, null, null, c5155q5, 384, 3824);
                            c5155q2 = c5155q5;
                            c7735n = c7735n4;
                            arrayList15 = arrayList16;
                        }
                        c7735n3 = c7735n;
                        arrayList4 = arrayList15;
                        context4 = context9;
                        map = map4;
                        z15 = z26;
                        i14 = 8;
                        c5155q2.m8539t();
                        c5155q2.m8538s();
                    } else {
                        c7735n3 = c7735n;
                        list4 = list3;
                        i13 = i11;
                        arrayList4 = arrayList3;
                        c3366c22 = c3366c2;
                        z15 = z14;
                        context4 = context3;
                        map = map4;
                        i14 = 8;
                    }
                    c5155q2.m8539t();
                    c5155q2.m8506Y(1892249584);
                    if (arrayList4.size() > 1) {
                        InterfaceC7738q mo483j = AbstractC6093a.m10256a(AbstractC6070f.f24351a, C11643M.f49339o).mo483j(FocusTargetNode$FocusTargetElement.f24512m);
                        C0253r0 m10190a = AbstractC6075a.m10190a(2, c3679c.m6840b());
                        C0230g m577h = AbstractC0240l.m577h(i14);
                        c5155q2.m8506Y(-1746271574);
                        ArrayList arrayList17 = arrayList4;
                        int i21 = i13;
                        C5130d0 c5130d03 = c5130d0;
                        boolean m8524i6 = c5155q2.m8524i(arrayList17) | c5155q2.m8516e(i21) | c5155q2.m8520g(c5130d03);
                        Object m8497O29 = c5155q2.m8497O();
                        if (m8524i6 || m8497O29 == c5112u) {
                            m8497O29 = new C2186Na(arrayList17, i21, c5130d03, 1);
                            c5155q2.m8525i0(m8497O29);
                        }
                        c5155q2.m8539t();
                        z16 = true;
                        AbstractC12295c.m19527d(mo483j, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O29, c5155q, 24582, 234);
                        c5155q2 = c5155q;
                    } else {
                        z16 = true;
                    }
                    c5155q2.m8539t();
                    InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6079e.m10213d(c7735n3));
                    float f9 = 8;
                    C0253r0 m10191b = AbstractC6075a.m10191b(c3679c.m6840b(), f9, c3679c.m6840b(), AbstractC3853Z.f14018e + ((C6450e) c5155q2.m8530l(AbstractC3853Z.f14016c)).f25985m);
                    C0230g m577h2 = AbstractC0240l.m577h(f9);
                    c5155q2.m8506Y(-1224400529);
                    final List list22 = list4;
                    boolean m8524i7 = c5155q2.m8524i(list22) | c5155q2.m8524i(c3366c22) | c5155q2.m8524i(map) | c5155q2.m8520g(m8606z3) | c5155q2.m8522h(z21) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8522h(z15);
                    if ((i16 & 14) != 4) {
                        z16 = false;
                    }
                    boolean m8524i8 = m8524i7 | z16 | c5155q2.m8524i(context4);
                    Object m8497O30 = c5155q2.m8497O();
                    if (m8524i8 || m8497O30 == c5112u) {
                        final Context context10 = context4;
                        final InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z5;
                        interfaceC7738q2 = m10182a;
                        final InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z3;
                        final InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z;
                        i15 = 4;
                        InterfaceC5042c interfaceC5042c3 = new InterfaceC5042c() { // from class: U4.h
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj11) {
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj11;
                                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                C4796u c4796u = C4796u.f19016t;
                                List list23 = list22;
                                int size3 = list23.size();
                                C4108S c4108s = new C4108S(3, list23);
                                C4108S c4108s2 = new C4108S(4, list23, false);
                                C3366c2 c3366c27 = c3366c22;
                                Context context11 = context10;
                                InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z26;
                                Map map5 = map;
                                boolean z28 = z21;
                                interfaceC0425y.mo988c(size3, c4108s, c4108s2, new C6928a(new C4768D(list23, c3366c27, map5, z28, z15, interfaceC5122Z25, interfaceC5042c, context11, m8606z3, interfaceC5122Z28), true, -632812321));
                                if (!z28) {
                                    AbstractC0203L.m501b(interfaceC0425y, "remove_series", new C6928a(new C3016L(c3366c27, 5, interfaceC5122Z27), true, -359420129), 2);
                                }
                                return C0900B.f3255a;
                            }
                        };
                        interfaceC5042c2 = interfaceC5042c;
                        c5155q2.m8525i0(interfaceC5042c3);
                        m8497O30 = interfaceC5042c3;
                    } else {
                        interfaceC5042c2 = interfaceC5042c;
                        interfaceC7738q2 = m10182a;
                        i15 = 4;
                    }
                    c5155q2.m8539t();
                    AbstractC12295c.m19526c(interfaceC7738q2, null, m10191b, m577h2, null, null, false, (InterfaceC5042c) m8497O30, c5155q2, 24582, 234);
                    c5155q.m8539t();
                    c5155q.m8538s();
                    interfaceC7738q3 = c7735n3;
                }
            }
            i15 = 4;
            c5155q.m8538s();
            interfaceC7738q3 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.m8481f(new C3859a1(interfaceC5042c2, interfaceC7738q3, i8, i15));
        }
    }

    /* renamed from: d */
    public static final Integer m7907d(InterfaceC5122Z interfaceC5122Z) {
        return (Integer) interfaceC5122Z.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x01ed, code lost:
    
        if ((r6 != null ? r6.f12178d : null) == p125O4.EnumC3399j0.f12293s) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x013d, code lost:
    
        if (r13 > 0) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0283 A[ADDED_TO_REGION] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7908e(final C3356a2 c3356a2, final String str, final C0799B c0799b, final C3365c1 c3365c1, final boolean z8, final boolean z9, final boolean z10, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5040a interfaceC5040a6, C5155q c5155q, final int i8) {
        Long l8;
        String str2;
        String concat;
        C3374e0 c3374e0;
        boolean m8516e;
        Object m8497O;
        C5112U c5112u;
        long m5938b;
        boolean z11;
        Object m8497O2;
        boolean m8524i;
        Object m8497O3;
        String str3;
        String str4;
        String str5;
        Object m8497O4;
        long j8;
        long m7491b;
        Object m8497O5;
        boolean z12;
        c5155q.m8509a0(-195471668);
        int i9 = i8 | (c5155q.m8524i(c3356a2) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8524i(c0799b) ? 256 : 128) | (c5155q.m8520g(c3365c1) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192) | (c5155q.m8522h(z9) ? 131072 : 65536) | (c5155q.m8522h(z10) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5040a) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5040a2) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5040a3) ? 536870912 : 268435456);
        int i10 = (c5155q.m8524i(interfaceC5040a4) ? (char) 4 : (char) 2) | (c5155q.m8524i(interfaceC5040a5) ? ' ' : (char) 16) | (c5155q.m8524i(interfaceC5040a6) ? (char) 256 : (char) 128);
        if ((i9 & 306783379) == 306783378 && (i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3389h0 m5990b = c3356a2.m5990b();
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(m5990b.f12234c).toString());
            float m6360A = m12381w0 != null ? AbstractC3488b.m6360A(c0799b, m12381w0.doubleValue()) : 0.0f;
            boolean z13 = m6360A >= 0.999f;
            float f8 = m6360A;
            if (m12381w0 != null) {
                C0861w m1844j = c0799b != null ? AbstractC0802E.m1844j(c0799b, m12381w0.doubleValue()) : null;
                if (m1844j != null) {
                    long j9 = m1844j.f3054a;
                    l8 = Long.valueOf(j9);
                }
            }
            l8 = null;
            if (z13) {
                concat = "Watched";
            } else if (l8 != null) {
                long longValue = l8.longValue();
                if (longValue < 0) {
                    longValue = 0;
                }
                long j10 = longValue / 1000;
                long j11 = j10 / 3600;
                long j12 = (j10 % 3600) / 60;
                long j13 = j10 % 60;
                concat = "Resume at ".concat(j11 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j12), Long.valueOf(j13)}, 2)));
            } else {
                str2 = null;
                c3374e0 = c3356a2.f12095b;
                EnumC3399j0 enumC3399j0 = c3374e0 == null ? c3374e0.f12178d : null;
                Boolean valueOf = c3374e0 == null ? Boolean.valueOf(c3374e0.m6062g()) : null;
                c5155q.m8506Y(-1633490746);
                m8516e = c5155q.m8516e(enumC3399j0 != null ? -1 : enumC3399j0.ordinal()) | c5155q.m8520g(valueOf);
                m8497O = c5155q.m8497O();
                c5112u = C5145l.f20694a;
                if (!m8516e || m8497O == c5112u) {
                    if ((c3374e0 == null ? c3374e0.f12178d : null) != EnumC3399j0.f12290p) {
                    }
                    m5938b = AbstractC3349Z.m5938b(context);
                    if (0 <= m5938b && m5938b < 1048576000) {
                        z11 = true;
                        m8497O = Boolean.valueOf(z11);
                        c5155q.m8525i0(m8497O);
                    }
                    z11 = false;
                    m8497O = Boolean.valueOf(z11);
                    c5155q.m8525i0(m8497O);
                }
                boolean booleanValue = ((Boolean) m8497O).booleanValue();
                c5155q.m8536q(false);
                c5155q.m8506Y(1849434622);
                m8497O2 = c5155q.m8497O();
                C5112U c5112u2 = C5112U.f20651r;
                if (m8497O2 == c5112u) {
                    m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1224400529);
                m8524i = ((i9 & 57344) == 16384) | ((i9 & 29360128) == 8388608) | c5155q.m8524i(c3356a2) | ((i9 & 234881024) == 67108864);
                m8497O3 = c5155q.m8497O();
                if (!m8524i || m8497O3 == c5112u) {
                    m8497O3 = new C4546V(z8, interfaceC5040a, c3356a2, interfaceC5040a2);
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC5040a interfaceC5040a7 = (InterfaceC5040a) m8497O3;
                c5155q.m8536q(false);
                String str6 = m5990b.f12234c;
                if (!z8 && z9) {
                    str5 = "Deselect episode ";
                } else if (z8) {
                    str5 = "Select episode ";
                } else if (c3356a2.m5994f()) {
                    str3 = z13 ? "Replay offline" : l8 != null ? "Resume offline" : "Play offline";
                    str4 = str3;
                    C1522f m3266b = AbstractC1523g.m3266b(12);
                    c5155q.m8506Y(1849434622);
                    m8497O4 = c5155q.m8497O();
                    if (m8497O4 == c5112u) {
                    }
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O4;
                    c5155q.m8536q(false);
                    if (z9) {
                    }
                    m7491b = AbstractC4380k0.m7491b(j8, c5155q);
                    long j14 = C10548x.f44721i;
                    long m17061c = C10548x.m17061c(0.38f, m7491b);
                    C4278N m7425g = AbstractC4283O0.m7425g((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
                    if (j8 == 16) {
                    }
                    long j15 = j8;
                    if (m7491b == 16) {
                    }
                    C4278N c4278n = new C4278N(j15, m7491b, j14 != 16 ? j14 : m7425g.f16208c, m17061c != 16 ? m17061c : m7425g.f16209d);
                    InterfaceC7738q m6850c = AbstractC3682f.m6850c(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m3266b, 0.0f, c5155q, 6, 6);
                    c5155q.m8506Y(5004770);
                    m8497O5 = c5155q.m8497O();
                    if (m8497O5 == c5112u) {
                    }
                    c5155q.m8536q(z12);
                    AbstractC4283O0.m7420b(AbstractC6065a.m10181g(AbstractC10102f.m16047N(AbstractC3689m.m6855a(AbstractC6093a.m10258c(m6850c, (InterfaceC5042c) m8497O5), interfaceC5040a7, interfaceC5040a, ((Boolean) interfaceC5122Z2.getValue()).booleanValue(), c5155q, (i9 >> 15) & 896, 0), m3266b), str4, null, "Select episodes", interfaceC5040a, interfaceC5040a7, 37), m3266b, c4278n, null, AbstractC6929b.m12224b(732202942, new C4773I(str, c3356a2, z8, z9, c3374e0, interfaceC5040a4, m5990b, z13, f8, str2, booleanValue, context, c3365c1, interfaceC5040a3, interfaceC5122Z, z10, interfaceC5040a5, interfaceC5040a, interfaceC5040a6), c5155q), c5155q, 196608, 24);
                } else {
                    str4 = null;
                    C1522f m3266b2 = AbstractC1523g.m3266b(12);
                    c5155q.m8506Y(1849434622);
                    m8497O4 = c5155q.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                        c5155q.m8525i0(m8497O4);
                    }
                    InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m8497O4;
                    c5155q.m8536q(false);
                    if (z9) {
                        c5155q.m8506Y(682354796);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16770c;
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(682434094);
                        j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16785r;
                        c5155q.m8536q(false);
                    }
                    m7491b = AbstractC4380k0.m7491b(j8, c5155q);
                    long j142 = C10548x.f44721i;
                    long m17061c2 = C10548x.m17061c(0.38f, m7491b);
                    C4278N m7425g2 = AbstractC4283O0.m7425g((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
                    if (j8 == 16) {
                        j8 = m7425g2.f16206a;
                    }
                    long j152 = j8;
                    if (m7491b == 16) {
                        m7491b = m7425g2.f16207b;
                    }
                    C4278N c4278n2 = new C4278N(j152, m7491b, j142 != 16 ? j142 : m7425g2.f16208c, m17061c2 != 16 ? m17061c2 : m7425g2.f16209d);
                    InterfaceC7738q m6850c2 = AbstractC3682f.m6850c(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m3266b2, 0.0f, c5155q, 6, 6);
                    c5155q.m8506Y(5004770);
                    m8497O5 = c5155q.m8497O();
                    if (m8497O5 == c5112u) {
                        z12 = false;
                        m8497O5 = new C4785j(0, interfaceC5122Z22);
                        c5155q.m8525i0(m8497O5);
                    } else {
                        z12 = false;
                    }
                    c5155q.m8536q(z12);
                    AbstractC4283O0.m7420b(AbstractC6065a.m10181g(AbstractC10102f.m16047N(AbstractC3689m.m6855a(AbstractC6093a.m10258c(m6850c2, (InterfaceC5042c) m8497O5), interfaceC5040a7, interfaceC5040a, ((Boolean) interfaceC5122Z22.getValue()).booleanValue(), c5155q, (i9 >> 15) & 896, 0), m3266b2), str4, null, "Select episodes", interfaceC5040a, interfaceC5040a7, 37), m3266b2, c4278n2, null, AbstractC6929b.m12224b(732202942, new C4773I(str, c3356a2, z8, z9, c3374e0, interfaceC5040a4, m5990b, z13, f8, str2, booleanValue, context, c3365c1, interfaceC5040a3, interfaceC5122Z, z10, interfaceC5040a5, interfaceC5040a, interfaceC5040a6), c5155q), c5155q, 196608, 24);
                }
                str3 = AbstractC5147m.m8427F(str5, str6);
                str4 = str3;
                C1522f m3266b22 = AbstractC1523g.m3266b(12);
                c5155q.m8506Y(1849434622);
                m8497O4 = c5155q.m8497O();
                if (m8497O4 == c5112u) {
                }
                InterfaceC5122Z interfaceC5122Z222 = (InterfaceC5122Z) m8497O4;
                c5155q.m8536q(false);
                if (z9) {
                }
                m7491b = AbstractC4380k0.m7491b(j8, c5155q);
                long j1422 = C10548x.f44721i;
                long m17061c22 = C10548x.m17061c(0.38f, m7491b);
                C4278N m7425g22 = AbstractC4283O0.m7425g((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
                if (j8 == 16) {
                }
                long j1522 = j8;
                if (m7491b == 16) {
                }
                C4278N c4278n22 = new C4278N(j1522, m7491b, j1422 != 16 ? j1422 : m7425g22.f16208c, m17061c22 != 16 ? m17061c22 : m7425g22.f16209d);
                InterfaceC7738q m6850c22 = AbstractC3682f.m6850c(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), m3266b22, 0.0f, c5155q, 6, 6);
                c5155q.m8506Y(5004770);
                m8497O5 = c5155q.m8497O();
                if (m8497O5 == c5112u) {
                }
                c5155q.m8536q(z12);
                AbstractC4283O0.m7420b(AbstractC6065a.m10181g(AbstractC10102f.m16047N(AbstractC3689m.m6855a(AbstractC6093a.m10258c(m6850c22, (InterfaceC5042c) m8497O5), interfaceC5040a7, interfaceC5040a, ((Boolean) interfaceC5122Z222.getValue()).booleanValue(), c5155q, (i9 >> 15) & 896, 0), m3266b22), str4, null, "Select episodes", interfaceC5040a, interfaceC5040a7, 37), m3266b22, c4278n22, null, AbstractC6929b.m12224b(732202942, new C4773I(str, c3356a2, z8, z9, c3374e0, interfaceC5040a4, m5990b, z13, f8, str2, booleanValue, context, c3365c1, interfaceC5040a3, interfaceC5122Z, z10, interfaceC5040a5, interfaceC5040a, interfaceC5040a6), c5155q), c5155q, 196608, 24);
            }
            str2 = concat;
            c3374e0 = c3356a2.f12095b;
            if (c3374e0 == null) {
            }
            if (c3374e0 == null) {
            }
            c5155q.m8506Y(-1633490746);
            m8516e = c5155q.m8516e(enumC3399j0 != null ? -1 : enumC3399j0.ordinal()) | c5155q.m8520g(valueOf);
            m8497O = c5155q.m8497O();
            c5112u = C5145l.f20694a;
            if (!m8516e) {
            }
            if ((c3374e0 == null ? c3374e0.f12178d : null) != EnumC3399j0.f12290p) {
            }
            m5938b = AbstractC3349Z.m5938b(context);
            if (0 <= m5938b) {
                z11 = true;
                m8497O = Boolean.valueOf(z11);
                c5155q.m8525i0(m8497O);
                boolean booleanValue2 = ((Boolean) m8497O).booleanValue();
                c5155q.m8536q(false);
                c5155q.m8506Y(1849434622);
                m8497O2 = c5155q.m8497O();
                C5112U c5112u22 = C5112U.f20651r;
                if (m8497O2 == c5112u) {
                }
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1224400529);
                m8524i = ((i9 & 57344) == 16384) | ((i9 & 29360128) == 8388608) | c5155q.m8524i(c3356a2) | ((i9 & 234881024) == 67108864);
                m8497O3 = c5155q.m8497O();
                if (!m8524i) {
                }
                m8497O3 = new C4546V(z8, interfaceC5040a, c3356a2, interfaceC5040a2);
                c5155q.m8525i0(m8497O3);
                InterfaceC5040a interfaceC5040a72 = (InterfaceC5040a) m8497O3;
                c5155q.m8536q(false);
                String str62 = m5990b.f12234c;
                if (!z8) {
                }
                if (z8) {
                }
            }
            z11 = false;
            m8497O = Boolean.valueOf(z11);
            c5155q.m8525i0(m8497O);
            boolean booleanValue22 = ((Boolean) m8497O).booleanValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(1849434622);
            m8497O2 = c5155q.m8497O();
            C5112U c5112u222 = C5112U.f20651r;
            if (m8497O2 == c5112u) {
            }
            InterfaceC5122Z interfaceC5122Z32 = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1224400529);
            m8524i = ((i9 & 57344) == 16384) | ((i9 & 29360128) == 8388608) | c5155q.m8524i(c3356a2) | ((i9 & 234881024) == 67108864);
            m8497O3 = c5155q.m8497O();
            if (!m8524i) {
            }
            m8497O3 = new C4546V(z8, interfaceC5040a, c3356a2, interfaceC5040a2);
            c5155q.m8525i0(m8497O3);
            InterfaceC5040a interfaceC5040a722 = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            String str622 = m5990b.f12234c;
            if (!z8) {
            }
            if (z8) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, c0799b, c3365c1, z8, z9, z10, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, i8) { // from class: U4.k

                /* renamed from: n */
                public final /* synthetic */ String f18972n;

                /* renamed from: o */
                public final /* synthetic */ C0799B f18973o;

                /* renamed from: p */
                public final /* synthetic */ C3365c1 f18974p;

                /* renamed from: q */
                public final /* synthetic */ boolean f18975q;

                /* renamed from: r */
                public final /* synthetic */ boolean f18976r;

                /* renamed from: s */
                public final /* synthetic */ boolean f18977s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f18978t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5040a f18979u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5040a f18980v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC5040a f18981w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5040a f18982x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5040a f18983y;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(Secp256k1CFunctions.SECP256K1_CONTEXT_SIGN);
                    C3356a2 c3356a22 = C3356a2.this;
                    InterfaceC5040a interfaceC5040a8 = this.f18982x;
                    InterfaceC5040a interfaceC5040a9 = this.f18983y;
                    AbstractC4775K.m7908e(c3356a22, this.f18972n, this.f18973o, this.f18974p, this.f18975q, this.f18976r, this.f18977s, this.f18978t, this.f18979u, this.f18980v, this.f18981w, interfaceC5040a8, interfaceC5040a9, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: f */
    public static final void m7909f(String str, boolean z8, boolean z9, boolean z10, C5155q c5155q, int i8) {
        c5155q.m8509a0(2136451457);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8522h(z9) ? 256 : 128) | (c5155q.m8522h(z10) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n, 104), 1.7777778f), AbstractC1523g.m3266b(8));
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j8 = ((C4370i0) c5155q.m8530l(c5115v0)).f16783p;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j8, c2792a);
            C7730i c7730i = C7723b.f31603q;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            AbstractC7585p.m13184c(str, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, (i9 & 14) | 1573296, 4024);
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 30), AbstractC1523g.f5359a), C10548x.m17061c(z9 ? 0.72f : 0.55f, C10548x.f44714b), c2792a);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10176b2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C11428g m2744z = (z9 && z10) ? AbstractC1302e.m2744z() : z9 ? AbstractC4881d.m8070D() : z8 ? AbstractC3487a.m6312Q() : AbstractC3487a.m6310O();
            c5155q.m8506Y(-476864232);
            long j9 = (z9 && z10) ? ((C4370i0) c5155q.m8530l(c5115v0)).f16768a : C10548x.f44717e;
            c5155q.m8536q(false);
            AbstractC4239F0.m7398b(m2744z, null, AbstractC6079e.m10221l(c7735n, 20), j9, c5155q, 432, 0);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4788m(str, z8, z9, z10, i8, 0);
        }
    }

    /* renamed from: g */
    public static final int m7910g(C3366c2 c3366c2, C0799B c0799b) {
        List list = c3366c2.f12137d;
        int i8 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(((C3356a2) it.next()).m5990b().f12234c).toString());
            if (m12381w0 != null && AbstractC3488b.m6360A(c0799b, m12381w0.doubleValue()) >= 0.999f && (i8 = i8 + 1) < 0) {
                AbstractC1148q.m2352o0();
                throw null;
            }
        }
        return i8;
    }

    /* renamed from: h */
    public static final String m7911h(C3366c2 c3366c2, List list) {
        if (c3366c2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(m7912i(c3366c2.m6014b()));
            if (c3366c2.m6015c() > 0) {
                sb.append(" · ".concat(AbstractC3265D2.m5772C(c3366c2.m6015c())));
            }
            return sb.toString();
        }
        if (list.isEmpty()) {
            return "";
        }
        List list2 = list;
        Iterator it = list2.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 += ((C3366c2) it.next()).m6014b();
        }
        Iterator it2 = list2.iterator();
        long j8 = 0;
        while (it2.hasNext()) {
            j8 += ((C3366c2) it2.next()).m6015c();
        }
        return list.size() + " anime · " + m7912i(i8) + (j8 > 0 ? " · ".concat(AbstractC3265D2.m5772C(j8)) : "");
    }

    /* renamed from: i */
    public static final String m7912i(int i8) {
        return i8 == 1 ? "1 episode" : AbstractC0203L.m511l(i8, " episodes");
    }

    /* renamed from: j */
    public static final ArrayList m7913j(ArrayList arrayList, Map map, boolean z8) {
        AbstractC5444k.m9028h(map, "exportStatuses");
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C3356a2 c3356a2 = (C3356a2) obj;
            if (m7914k(c3356a2, (C3365c1) map.get(c3356a2.f12094a), z8)) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: k */
    public static final boolean m7914k(C3356a2 c3356a2, C3365c1 c3365c1, boolean z8) {
        C3374e0 c3374e0;
        if (!z8 || (c3374e0 = c3356a2.f12095b) == null || !c3374e0.m6065j() || c3356a2.f12096c != null) {
            return false;
        }
        if (c3365c1 != null) {
            if (c3365c1.f12130b != EnumC3360b1.f12110p) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public static final void m7915l(C3356a2 c3356a2, Context context) {
        AbstractC5444k.m9028h(c3356a2, "episode");
        C3374e0 c3374e0 = c3356a2.f12095b;
        String str = c3356a2.f12094a;
        if (c3374e0 != null) {
            C3467y0.f12539a.m6277w(context, str);
        }
        if (c3356a2.f12096c != null) {
            C3355a1 c3355a1 = C3355a1.f12085a;
            C3355a1.m5973c(context, str);
        }
    }

    /* renamed from: m */
    public static final String m7916m(ArrayList arrayList) {
        int size = arrayList.size();
        int i8 = 0;
        long j8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            j8 += ((C3356a2) obj).m5991c();
        }
        return AbstractC5147m.m8442m(m7912i(arrayList.size()), j8 > 0 ? " · ".concat(AbstractC3265D2.m5772C(j8)) : "");
    }
}
