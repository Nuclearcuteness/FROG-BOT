package com.google.android.gms.internal.cast;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0195H;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.C0269z0;
import p008B.InterfaceC0192F0;
import p017C.InterfaceC0425y;
import p026D.AbstractC0491N;
import p026D.C0488K;
import p026D.C0495c;
import p026D.C0507o;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p043F.AbstractC0959O;
import p043F.C0966e;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p059G6.C1329g;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p085J7.AbstractC1965l;
import p091K4.C2153L5;
import p091K4.C2377c;
import p091K4.C2409e3;
import p093K6.C2724k;
import p093K6.InterfaceC2723j;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p109M4.C3016L;
import p109M4.C3036d;
import p111M6.AbstractC3103i;
import p117N4.C3172c;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p150R4.C3856Z2;
import p150R4.C3859a1;
import p150R4.C3861a3;
import p150R4.C3864b1;
import p150R4.C3869c1;
import p150R4.C3874d1;
import p150R4.C3947s;
import p150R4.C3953t0;
import p150R4.C3969w1;
import p159S4.AbstractC4069E1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p169T7.AbstractC4587d;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p174U3.AbstractC4759u;
import p175U4.C4787l;
import p181V1.AbstractC4881d;
import p184V4.C4905C;
import p184V4.C4911E;
import p184V4.C4914F;
import p184V4.C4998n;
import p184V4.C5021u1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5257D0;
import p193W4.C5273I1;
import p193W4.C5332c;
import p193W4.C5359i2;
import p193W4.C5411w;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p195W6.C5438e;
import p199X1.AbstractC5617G;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p225a2.C5872G;
import p225a2.C5887k;
import p225a2.C5888l;
import p225a2.C5889m;
import p225a2.C5901y;
import p225a2.InterfaceC5884h;
import p228a5.C5940K;
import p228a5.C5991j0;
import p228a5.C6022z;
import p235b1.C6307i;
import p241b7.C6434f;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p248c5.C6554s;
import p249c7.InterfaceC6563b;
import p257d5.C6877o;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6946B;
import p264e5.C6958H;
import p264e5.C6971Q;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p271f3.AbstractC7166j;
import p273f5.C7210J0;
import p273f5.C7242a;
import p273f5.C7295r1;
import p282g5.AbstractC7506l;
import p285h.AbstractC7522c;
import p285h.C7523d;
import p285h.InterfaceC7524e;
import p290h4.AbstractC7585p;
import p293h7.AbstractC7639H;
import p293h7.InterfaceC7660S;
import p293h7.RunnableC7650M0;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8276x5;
import p300i5.C7829D4;
import p300i5.C7930N5;
import p300i5.C7993U6;
import p300i5.C8037Z5;
import p301i6.C8354n0;
import p302i7.C8382d;
import p312j6.AbstractC8942b;
import p313j7.EnumC8943a;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9375p0;
import p320k5.AbstractC9460y4;
import p320k5.C9124O3;
import p320k5.C9132P2;
import p320k5.C9153R6;
import p320k5.C9162S6;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9227a;
import p320k5.C9247c;
import p320k5.C9277f;
import p320k5.C9278f0;
import p320k5.C9295g7;
import p320k5.C9366o0;
import p320k5.C9402s0;
import p320k5.EnumC8999A4;
import p320k5.EnumC9062H4;
import p322k7.AbstractC9502Z;
import p322k7.C9511e;
import p322k7.C9528m0;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C10005u;
import p329l5.C10014v;
import p329l5.C10023w;
import p329l5.C10028w4;
import p329l5.C10032x;
import p329l5.C10041y;
import p329l5.C9588A;
import p329l5.C9597B;
import p329l5.C9624E;
import p329l5.C9633F;
import p329l5.C9642G;
import p329l5.C9651H;
import p329l5.C9660I;
import p329l5.C9718O3;
import p329l5.C9732Q;
import p329l5.C9821a;
import p329l5.C9822a0;
import p329l5.C9831b;
import p329l5.C9870f;
import p329l5.C9879g;
import p329l5.C9880g0;
import p329l5.C9888h;
import p329l5.C9889h0;
import p329l5.C9897i;
import p329l5.C9898i0;
import p329l5.C9906j;
import p329l5.C9915k;
import p329l5.C9933m;
import p329l5.C9934m0;
import p329l5.C9942n;
import p329l5.C9960p;
import p329l5.C9969q;
import p329l5.C9978r;
import p329l5.C9987s;
import p329l5.C9996t;
import p329l5.InterfaceC9841c;
import p333m0.AbstractC10108l;
import p333m0.C10100d;
import p335m2.C10145z;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p358p.AbstractC10441d1;
import p358p.ViewOnLongClickListenerC10447f1;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10520b;
import p359p0.C10548x;
import p379r2.AbstractC10773y;
import p379r2.C10757i;
import p379r2.C10762n;
import p379r2.C10770v;
import p380r4.C10781h;
import p383r7.C10808d;
import p395t2.AbstractC10980c;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.AbstractC11371g;
import p407v.C11326B0;
import p407v.C11328C0;
import p407v.C11401v;
import p408v0.C11428g;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p437y4.C12252w;
import p442z0.AbstractC12295c;

/* renamed from: com.google.android.gms.internal.cast.e */
/* loaded from: classes3.dex */
public abstract class AbstractC6689e {
    /* renamed from: A */
    public static final Integer m11932A(InterfaceC5122Z interfaceC5122Z) {
        return (Integer) interfaceC5122Z.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [W.q] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [V6.a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: B */
    public static final void m11933B(int i8, C5155q c5155q) {
        InterfaceC5113U0 interfaceC5113U0;
        InterfaceC5122Z interfaceC5122Z;
        String str;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        ?? r42;
        ?? r02;
        String str2;
        ?? r52;
        int i9;
        InterfaceC5122Z interfaceC5122Z4;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1959769649);
        if ((i8 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q2.m8506Y(1849434622);
            Object m8497O2 = c5155q2.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8564S(null, c5112u2);
                c5155q2.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q2, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u2);
                c5155q2.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m507h2;
            c5155q2.m8536q(false);
            long j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            C12252w c12252w = (C12252w) interfaceC5122Z6.getValue();
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(c12252w != null ? c12252w.f51766a : 0.0f, AbstractC11365d.m18587r(250, 0, null, 6), "metadata-refresh-fill", c5155q2, 3120, 20);
            c5155q2.m8506Y(-2142932922);
            if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                c5155q2.m8506Y(-1224400529);
                boolean m8524i = c5155q2.m8524i(c10207e) | c5155q2.m8524i(context);
                Object m8497O3 = c5155q2.m8497O();
                if (m8524i || m8497O3 == c5112u) {
                    i9 = 5004770;
                    C2409e3 c2409e3 = new C2409e3(c10207e, interfaceC5122Z5, interfaceC5122Z7, context, interfaceC5122Z6, 5);
                    interfaceC5122Z4 = interfaceC5122Z5;
                    interfaceC5122Z3 = interfaceC5122Z7;
                    interfaceC5122Z2 = interfaceC5122Z6;
                    c5155q2.m8525i0(c2409e3);
                    m8497O3 = c2409e3;
                } else {
                    interfaceC5122Z4 = interfaceC5122Z5;
                    interfaceC5122Z2 = interfaceC5122Z6;
                    interfaceC5122Z3 = interfaceC5122Z7;
                    i9 = 5004770;
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
                Object m507h3 = AbstractC0203L.m507h(i9, c5155q2, false);
                if (m507h3 == c5112u) {
                    m507h3 = new C6946B(8, interfaceC5122Z4);
                    c5155q2.m8525i0(m507h3);
                }
                c5155q2.m8536q(false);
                str = null;
                interfaceC5113U0 = m18591b;
                interfaceC5122Z = interfaceC5122Z4;
                r02 = 0;
                AbstractC4582z.m7604c("Data", "Re-download metadata?", "Fetches the newest catalogue, title IDs and dub info from the metadata index (about 2 MB), clears cached title details, then restarts the app. Your lists, history, downloads and settings stay as they are.", "Re-download", interfaceC5040a, (InterfaceC5040a) m507h3, null, null, false, false, null, c5155q, 100863030, 1728);
                r42 = c5155q;
            } else {
                interfaceC5113U0 = m18591b;
                interfaceC5122Z = interfaceC5122Z5;
                str = null;
                interfaceC5122Z2 = interfaceC5122Z6;
                interfaceC5122Z3 = interfaceC5122Z7;
                r42 = c5155q2;
                r02 = 0;
            }
            r42.m8536q(r02);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, r42, r02);
            int i10 = r42.f20740P;
            InterfaceC5142j0 m8533n = r42.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(r42, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            r42.m8513c0();
            if (r42.f20739O) {
                r42.m8532m(c1388j);
            } else {
                r42.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, r42, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, r42, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (r42.f20739O || !AbstractC5444k.m9023c(r42.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, r42, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, r42, m13360c);
            C12252w c12252w2 = (C12252w) interfaceC5122Z2.getValue();
            r42.m8506Y(-1746271574);
            InterfaceC5113U0 interfaceC5113U02 = interfaceC5113U0;
            boolean m8520g = r42.m8520g(c12252w2) | r42.m8518f(j8) | r42.m8520g(interfaceC5113U02);
            Object m8497O4 = r42.m8497O();
            if (m8520g || m8497O4 == c5112u) {
                m8497O4 = new C5332c(c12252w2, j8, interfaceC5113U02);
                r42.m8525i0(m8497O4);
            }
            r42.m8536q(r02);
            InterfaceC7738q m10254c = AbstractC6092a.m10254c(c7735n, (InterfaceC5042c) m8497O4);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, r02);
            int i11 = r42.f20740P;
            InterfaceC5142j0 m8533n2 = r42.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(r42, m10254c);
            r42.m8513c0();
            if (r42.f20739O) {
                r42.m8532m(c1388j);
            } else {
                r42.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, r42, m587e);
            AbstractC5157r.m8579d0(c1386i2, r42, m8533n2);
            if (r42.f20739O || !AbstractC5444k.m9023c(r42.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, r42, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, r42, m13360c2);
            String str3 = c12252w2 != null ? "Re-downloading metadata" : "Re-download metadata";
            if (c12252w2 == null || (str2 = c12252w2.f51767b) == null) {
                str2 = "Get the newest catalogue, title IDs and dub info from the index, then restart";
            }
            String str4 = str2;
            String m511l = c12252w2 != null ? AbstractC0203L.m511l((int) (((Number) interfaceC5113U02.getValue()).floatValue() * 100), "%") : str;
            boolean z8 = c12252w2 == null;
            r42.m8506Y(-2022767089);
            if (c12252w2 == null) {
                r42.m8506Y(5004770);
                Object m8497O5 = r42.m8497O();
                if (m8497O5 == c5112u) {
                    m8497O5 = new C6946B(9, interfaceC5122Z);
                    r42.m8525i0(m8497O5);
                }
                r42.m8536q(r02);
                r52 = (InterfaceC5040a) m8497O5;
            } else {
                r52 = str;
            }
            r42.m8536q(r02);
            AbstractC4554b0.m7596b(str3, null, str4, m511l, r52, false, false, false, z8, null, null, null, c5155q, 0, 0, 7906);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            String str5 = (String) interfaceC5122Z3.getValue();
            c5155q2.m8506Y(-1040808858);
            if (str5 != null) {
                AbstractC4582z.m7610i(str5, null, EnumC4526A.f17482o, c5155q2, 384, 2);
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 1);
        }
    }

    /* renamed from: C */
    public static final void m11934C(boolean z8, InterfaceC7738q interfaceC7738q, C6928a c6928a, C6928a c6928a2, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC7738q, "modifier");
        c5155q.m8509a0(-582643192);
        if (((i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8520g(interfaceC7738q) ? 32 : 16)) & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC12295c.m19524a(AbstractC6065a.m10176b(interfaceC7738q, z8 ? C10548x.f44714b : ((C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a)).f38625f, AbstractC10513V.f44630a), null, false, AbstractC6929b.m12224b(793269726, new C3947s(z8, (C3679c) c5155q.m8530l(AbstractC3682f.f13371a), c6928a, c6928a2, 7), c5155q), c5155q, 3072, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(z8, interfaceC7738q, c6928a, c6928a2, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x018d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r10.m8497O(), java.lang.Integer.valueOf(r2)) == false) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0364 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03a3  */
    /* JADX WARN: Type inference failed for: r12v14, types: [i0.q] */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11935D(C9132P2 c9132p2, String str, List list, String str2, Boolean bool, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C1001N c1001n, C5155q c5155q, int i8, int i9) {
        String str3;
        int i10;
        int i11;
        InterfaceC5040a interfaceC5040a3;
        int i12;
        int i13;
        C1001N c1001n2;
        String str4;
        C1001N c1001n3;
        InterfaceC5040a interfaceC5040a4;
        boolean m8516e;
        Object m8497O;
        C1001N c1001n4;
        int i14;
        String str5;
        C7735n c7735n;
        C1001N c1001n5;
        InterfaceC5122Z interfaceC5122Z;
        boolean z8;
        int i15;
        C5155q c5155q2;
        boolean m8520g;
        Object m8497O2;
        int i16;
        C7735n c7735n2;
        int i17;
        InterfaceC5040a interfaceC5040a5;
        C0269z0 c0269z0;
        boolean z9;
        boolean z10;
        String str6;
        InterfaceC5040a interfaceC5040a6;
        C1001N c1001n6;
        C5154p0 m8541v;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(1240941863);
        int i18 = i8 | (c5155q3.m8520g(c9132p2) ? 4 : 2);
        if ((i9 & 2) == 0) {
            str3 = str;
            if (c5155q3.m8520g(str3)) {
                i10 = 32;
                int i19 = i18 | i10 | (!c5155q3.m8524i(list) ? 256 : 128) | (!c5155q3.m8520g(str2) ? 2048 : 1024) | (!c5155q3.m8520g(bool) ? 16384 : 8192) | (!c5155q3.m8524i(interfaceC5040a) ? 131072 : 65536);
                i11 = i9 & 64;
                if (i11 == 0) {
                    i12 = i19 | 1572864;
                    interfaceC5040a3 = interfaceC5040a2;
                } else {
                    interfaceC5040a3 = interfaceC5040a2;
                    i12 = i19 | (c5155q3.m8524i(interfaceC5040a3) ? 1048576 : 524288);
                }
                i13 = i9 & 128;
                if (i13 == 0) {
                    i12 |= 12582912;
                } else if ((i8 & 12582912) == 0) {
                    c1001n2 = c1001n;
                    i12 |= c5155q3.m8520g(c1001n2) ? 8388608 : 4194304;
                    if ((i12 & 4793491) == 4793490 || !c5155q3.m8487E()) {
                        c5155q3.m8502U();
                        if ((i8 & 1) != 0 || c5155q3.m8485C()) {
                            if ((i9 & 2) != 0) {
                                i12 &= -113;
                                str4 = c9132p2.f38352c;
                            } else {
                                str4 = str3;
                            }
                            if (i11 != 0) {
                                interfaceC5040a3 = null;
                            }
                            if (i13 != 0) {
                                c1001n3 = C1029i.f3680b;
                                interfaceC5040a4 = interfaceC5040a3;
                                c5155q3.m8537r();
                                C9180U6 c9180u6 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
                                Context context = (Context) c5155q3.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                                c5155q3.m8506Y(-1633490746);
                                m8516e = c5155q3.m8516e(c9132p2.f38350a) | ((((i12 & 7168) ^ 3072) <= 2048 && c5155q3.m8520g(str2)) || (i12 & 3072) == 2048);
                                m8497O = c5155q3.m8497O();
                                C5112U c5112u = C5145l.f20694a;
                                if (!m8516e || m8497O == c5112u) {
                                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                                    c5155q3.m8525i0(m8497O);
                                }
                                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
                                c5155q3.m8536q(false);
                                C7735n c7735n3 = C7735n.f31624m;
                                int i20 = i12;
                                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
                                float f8 = 12;
                                C0230g m577h = AbstractC0240l.m577h(f8);
                                C7728g c7728g = C7723b.f31611y;
                                C0181A m591a = AbstractC0266y.m591a(m577h, c7728g, c5155q3, 6);
                                int i21 = c5155q3.f20740P;
                                InterfaceC5142j0 m8533n = c5155q3.m8533n();
                                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10214e);
                                InterfaceC1392l.f4899d.getClass();
                                C1388j c1388j = C1390k.f4891b;
                                c5155q3.m8513c0();
                                String str7 = str4;
                                if (c5155q3.f20739O) {
                                    c5155q3.m8531l0();
                                } else {
                                    c5155q3.m8532m(c1388j);
                                }
                                C1386i c1386i = C1390k.f4895f;
                                AbstractC5157r.m8579d0(c1386i, c5155q3, m591a);
                                C1386i c1386i2 = C1390k.f4894e;
                                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n);
                                C1386i c1386i3 = C1390k.f4896g;
                                if (c5155q3.f20739O) {
                                    c1001n4 = c1001n3;
                                } else {
                                    c1001n4 = c1001n3;
                                }
                                AbstractC10303E.m16437A(i21, c5155q3, i21, c1386i3);
                                C1386i c1386i4 = C1390k.f4893d;
                                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
                                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31609w, c5155q3, 54);
                                i14 = c5155q3.f20740P;
                                InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, c7735n3);
                                c5155q3.m8513c0();
                                if (c5155q3.f20739O) {
                                    c5155q3.m8531l0();
                                } else {
                                    c5155q3.m8532m(c1388j);
                                }
                                AbstractC5157r.m8579d0(c1386i, c5155q3, m589b);
                                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
                                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i14))) {
                                    AbstractC10303E.m16437A(i14, c5155q3, i14, c1386i3);
                                }
                                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
                                C0269z0 c0269z02 = C0269z0.f889a;
                                c5155q3.m8506Y(-1870371484);
                                str5 = c9132p2.f38361l;
                                if (AbstractC7049p.m12354c1(str5)) {
                                    C1001N c1001n7 = c1001n4;
                                    c7735n = c7735n3;
                                    interfaceC5122Z = interfaceC5122Z2;
                                    z8 = false;
                                    AbstractC7585p.m13184c(AbstractC9778V1.m15960v(context, str5, null, null), null, AbstractC6065a.m10176b(AbstractC6079e.m10222m(c7735n3, 54, 72), c9180u6.f38628i, AbstractC10513V.f44630a), null, c1001n7, c5155q3, ((i20 >> 3) & 3670016) | 48, 4024);
                                    c1001n5 = c1001n7;
                                    c5155q3 = c5155q3;
                                } else {
                                    c7735n = c7735n3;
                                    c1001n5 = c1001n4;
                                    interfaceC5122Z = interfaceC5122Z2;
                                    z8 = false;
                                }
                                c5155q3.m8536q(z8);
                                InterfaceC7738q mo536a = c0269z02.mo536a(c7735n, 1.0f, true);
                                C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(4), c7728g, c5155q3, 6);
                                i15 = c5155q3.f20740P;
                                InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, mo536a);
                                c5155q3.m8513c0();
                                if (c5155q3.f20739O) {
                                    c5155q3.m8531l0();
                                } else {
                                    c5155q3.m8532m(c1388j);
                                }
                                AbstractC5157r.m8579d0(c1386i, c5155q3, m591a2);
                                AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n3);
                                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                                    AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i3);
                                }
                                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c3);
                                AbstractC4237E3.m7395b(str7, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41705d, c5155q, (i20 >> 3) & 14, 1575984, 55290);
                                c5155q2 = c5155q;
                                AbstractC9778V1.m15953o(c9132p2, null, c5155q2, i20 & 14, 2);
                                c5155q2.m8506Y(-1516191933);
                                if (!list.isEmpty()) {
                                    AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(list, " · ", null, null, 0, null, null, 62), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                                    c5155q2 = c5155q;
                                }
                                c5155q2.m8536q(z8);
                                c5155q2.m8536q(true);
                                c5155q2.m8536q(true);
                                boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                                c5155q2.m8506Y(5004770);
                                InterfaceC5122Z interfaceC5122Z3 = interfaceC5122Z;
                                m8520g = c5155q2.m8520g(interfaceC5122Z3);
                                m8497O2 = c5155q2.m8497O();
                                if (!m8520g || m8497O2 == c5112u) {
                                    m8497O2 = new C9718O3(28, interfaceC5122Z3);
                                    c5155q2.m8525i0(m8497O2);
                                }
                                c5155q2.m8536q(z8);
                                i16 = i20 >> 9;
                                c7735n2 = c7735n;
                                AbstractC9778V1.m15942d(i16 & 14, 8, (InterfaceC5040a) m8497O2, c5155q, null, str2, booleanValue);
                                c5155q3 = c5155q;
                                c5155q3.m8506Y(-49176836);
                                if (interfaceC5040a4 == null || interfaceC5040a != null) {
                                    InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n2, 1.0f);
                                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q3, 6);
                                    i17 = c5155q3.f20740P;
                                    InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
                                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m10214e2);
                                    c5155q3.m8513c0();
                                    if (c5155q3.f20739O) {
                                        c5155q3.m8531l0();
                                    } else {
                                        c5155q3.m8532m(c1388j);
                                    }
                                    AbstractC5157r.m8579d0(c1386i, c5155q3, m589b2);
                                    AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n4);
                                    if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i17))) {
                                        AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i3);
                                    }
                                    AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c4);
                                    c5155q3.m8506Y(-371242913);
                                    if (interfaceC5040a4 == null) {
                                        c0269z0 = c0269z02;
                                        InterfaceC5040a interfaceC5040a7 = interfaceC5040a4;
                                        AbstractC9778V1.m15952n("Details", null, interfaceC5040a7, c0269z0.mo536a(c7735n2, 1.0f, true), false, false, c5155q3, ((i20 >> 12) & 896) | 24630, 32);
                                        interfaceC5040a5 = interfaceC5040a7;
                                    } else {
                                        interfaceC5040a5 = interfaceC5040a4;
                                        c0269z0 = c0269z02;
                                    }
                                    c5155q3.m8536q(false);
                                    c5155q3.m8506Y(-371237587);
                                    if (bool != null && interfaceC5040a != null) {
                                        AbstractC9778V1.m15952n(!bool.booleanValue() ? "Saved" : "Save", !bool.booleanValue() ? AbstractC1965l.m4121q() : AbstractC5427e.m8933q(), interfaceC5040a, interfaceC5040a5 != null ? c7735n2 : c0269z0.mo536a(c7735n2, 1.0f, true), false, false, c5155q3, (i16 & 896) | 24576, 32);
                                    }
                                    z9 = false;
                                    c5155q3.m8536q(false);
                                    z10 = true;
                                    c5155q3.m8536q(true);
                                } else {
                                    interfaceC5040a5 = interfaceC5040a4;
                                    z9 = false;
                                    z10 = true;
                                }
                                c5155q3.m8536q(z9);
                                c5155q3.m8536q(z10);
                                str6 = str7;
                                interfaceC5040a6 = interfaceC5040a5;
                                c1001n6 = c1001n5;
                            }
                        } else {
                            c5155q3.m8500S();
                            if ((i9 & 2) != 0) {
                                i12 &= -113;
                            }
                            str4 = str3;
                        }
                        interfaceC5040a4 = interfaceC5040a3;
                        c1001n3 = c1001n2;
                        c5155q3.m8537r();
                        C9180U6 c9180u62 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
                        Context context2 = (Context) c5155q3.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                        c5155q3.m8506Y(-1633490746);
                        m8516e = c5155q3.m8516e(c9132p2.f38350a) | ((((i12 & 7168) ^ 3072) <= 2048 && c5155q3.m8520g(str2)) || (i12 & 3072) == 2048);
                        m8497O = c5155q3.m8497O();
                        C5112U c5112u2 = C5145l.f20694a;
                        if (!m8516e) {
                        }
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q3.m8525i0(m8497O);
                        InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m8497O;
                        c5155q3.m8536q(false);
                        C7735n c7735n32 = C7735n.f31624m;
                        int i202 = i12;
                        InterfaceC7738q m10214e3 = AbstractC6079e.m10214e(c7735n32, 1.0f);
                        float f82 = 12;
                        C0230g m577h2 = AbstractC0240l.m577h(f82);
                        C7728g c7728g2 = C7723b.f31611y;
                        C0181A m591a3 = AbstractC0266y.m591a(m577h2, c7728g2, c5155q3, 6);
                        int i212 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n5 = c5155q3.m8533n();
                        InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q3, m10214e3);
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j2 = C1390k.f4891b;
                        c5155q3.m8513c0();
                        String str72 = str4;
                        if (c5155q3.f20739O) {
                        }
                        C1386i c1386i5 = C1390k.f4895f;
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m591a3);
                        C1386i c1386i22 = C1390k.f4894e;
                        AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n5);
                        C1386i c1386i32 = C1390k.f4896g;
                        if (c5155q3.f20739O) {
                        }
                        AbstractC10303E.m16437A(i212, c5155q3, i212, c1386i32);
                        C1386i c1386i42 = C1390k.f4893d;
                        AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c5);
                        C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f82), C7723b.f31609w, c5155q3, 54);
                        i14 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n22 = c5155q3.m8533n();
                        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q3, c7735n32);
                        c5155q3.m8513c0();
                        if (c5155q3.f20739O) {
                        }
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m589b3);
                        AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n22);
                        if (!c5155q3.f20739O) {
                        }
                        AbstractC10303E.m16437A(i14, c5155q3, i14, c1386i32);
                        AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c22);
                        C0269z0 c0269z022 = C0269z0.f889a;
                        c5155q3.m8506Y(-1870371484);
                        str5 = c9132p2.f38361l;
                        if (AbstractC7049p.m12354c1(str5)) {
                        }
                        c5155q3.m8536q(z8);
                        InterfaceC7738q mo536a2 = c0269z022.mo536a(c7735n, 1.0f, true);
                        C0181A m591a22 = AbstractC0266y.m591a(AbstractC0240l.m577h(4), c7728g2, c5155q3, 6);
                        i15 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n32 = c5155q3.m8533n();
                        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q3, mo536a2);
                        c5155q3.m8513c0();
                        if (c5155q3.f20739O) {
                        }
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m591a22);
                        AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n32);
                        if (!c5155q3.f20739O) {
                        }
                        AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i32);
                        AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c32);
                        AbstractC4237E3.m7395b(str72, null, c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41705d, c5155q, (i202 >> 3) & 14, 1575984, 55290);
                        c5155q2 = c5155q;
                        AbstractC9778V1.m15953o(c9132p2, null, c5155q2, i202 & 14, 2);
                        c5155q2.m8506Y(-1516191933);
                        if (!list.isEmpty()) {
                        }
                        c5155q2.m8536q(z8);
                        c5155q2.m8536q(true);
                        c5155q2.m8536q(true);
                        boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                        c5155q2.m8506Y(5004770);
                        InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z;
                        m8520g = c5155q2.m8520g(interfaceC5122Z32);
                        m8497O2 = c5155q2.m8497O();
                        if (!m8520g) {
                        }
                        m8497O2 = new C9718O3(28, interfaceC5122Z32);
                        c5155q2.m8525i0(m8497O2);
                        c5155q2.m8536q(z8);
                        i16 = i202 >> 9;
                        c7735n2 = c7735n;
                        AbstractC9778V1.m15942d(i16 & 14, 8, (InterfaceC5040a) m8497O2, c5155q, null, str2, booleanValue2);
                        c5155q3 = c5155q;
                        c5155q3.m8506Y(-49176836);
                        if (interfaceC5040a4 == null) {
                        }
                        InterfaceC7738q m10214e22 = AbstractC6079e.m10214e(c7735n2, 1.0f);
                        C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q3, 6);
                        i17 = c5155q3.f20740P;
                        InterfaceC5142j0 m8533n42 = c5155q3.m8533n();
                        InterfaceC7738q m13360c42 = AbstractC7739r.m13360c(c5155q3, m10214e22);
                        c5155q3.m8513c0();
                        if (c5155q3.f20739O) {
                        }
                        AbstractC5157r.m8579d0(c1386i5, c5155q3, m589b22);
                        AbstractC5157r.m8579d0(c1386i22, c5155q3, m8533n42);
                        if (!c5155q3.f20739O) {
                        }
                        AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i32);
                        AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c42);
                        c5155q3.m8506Y(-371242913);
                        if (interfaceC5040a4 == null) {
                        }
                        c5155q3.m8536q(false);
                        c5155q3.m8506Y(-371237587);
                        if (bool != null) {
                            AbstractC9778V1.m15952n(!bool.booleanValue() ? "Saved" : "Save", !bool.booleanValue() ? AbstractC1965l.m4121q() : AbstractC5427e.m8933q(), interfaceC5040a, interfaceC5040a5 != null ? c7735n2 : c0269z0.mo536a(c7735n2, 1.0f, true), false, false, c5155q3, (i16 & 896) | 24576, 32);
                        }
                        z9 = false;
                        c5155q3.m8536q(false);
                        z10 = true;
                        c5155q3.m8536q(true);
                        c5155q3.m8536q(z9);
                        c5155q3.m8536q(z10);
                        str6 = str72;
                        interfaceC5040a6 = interfaceC5040a5;
                        c1001n6 = c1001n5;
                    } else {
                        c5155q3.m8500S();
                        str6 = str3;
                        interfaceC5040a6 = interfaceC5040a3;
                        c1001n6 = c1001n2;
                    }
                    m8541v = c5155q3.m8541v();
                    if (m8541v != null) {
                        m8541v.f20721d = new C9987s(c9132p2, str6, list, str2, bool, interfaceC5040a, interfaceC5040a6, c1001n6, i8, i9);
                        return;
                    }
                    return;
                }
                c1001n2 = c1001n;
                if ((i12 & 4793491) == 4793490) {
                }
                c5155q3.m8502U();
                if ((i8 & 1) != 0) {
                }
                if ((i9 & 2) != 0) {
                }
                if (i11 != 0) {
                }
                if (i13 != 0) {
                }
                interfaceC5040a4 = interfaceC5040a3;
                c1001n3 = c1001n2;
                c5155q3.m8537r();
                C9180U6 c9180u622 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
                Context context22 = (Context) c5155q3.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q3.m8506Y(-1633490746);
                m8516e = c5155q3.m8516e(c9132p2.f38350a) | ((((i12 & 7168) ^ 3072) <= 2048 && c5155q3.m8520g(str2)) || (i12 & 3072) == 2048);
                m8497O = c5155q3.m8497O();
                C5112U c5112u22 = C5145l.f20694a;
                if (!m8516e) {
                }
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q3.m8525i0(m8497O);
                InterfaceC5122Z interfaceC5122Z222 = (InterfaceC5122Z) m8497O;
                c5155q3.m8536q(false);
                C7735n c7735n322 = C7735n.f31624m;
                int i2022 = i12;
                InterfaceC7738q m10214e32 = AbstractC6079e.m10214e(c7735n322, 1.0f);
                float f822 = 12;
                C0230g m577h22 = AbstractC0240l.m577h(f822);
                C7728g c7728g22 = C7723b.f31611y;
                C0181A m591a32 = AbstractC0266y.m591a(m577h22, c7728g22, c5155q3, 6);
                int i2122 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n52 = c5155q3.m8533n();
                InterfaceC7738q m13360c52 = AbstractC7739r.m13360c(c5155q3, m10214e32);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j22 = C1390k.f4891b;
                c5155q3.m8513c0();
                String str722 = str4;
                if (c5155q3.f20739O) {
                }
                C1386i c1386i52 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i52, c5155q3, m591a32);
                C1386i c1386i222 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i222, c5155q3, m8533n52);
                C1386i c1386i322 = C1390k.f4896g;
                if (c5155q3.f20739O) {
                }
                AbstractC10303E.m16437A(i2122, c5155q3, i2122, c1386i322);
                C1386i c1386i422 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i422, c5155q3, m13360c52);
                C0265x0 m589b32 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f822), C7723b.f31609w, c5155q3, 54);
                i14 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n222 = c5155q3.m8533n();
                InterfaceC7738q m13360c222 = AbstractC7739r.m13360c(c5155q3, c7735n322);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                }
                AbstractC5157r.m8579d0(c1386i52, c5155q3, m589b32);
                AbstractC5157r.m8579d0(c1386i222, c5155q3, m8533n222);
                if (!c5155q3.f20739O) {
                }
                AbstractC10303E.m16437A(i14, c5155q3, i14, c1386i322);
                AbstractC5157r.m8579d0(c1386i422, c5155q3, m13360c222);
                C0269z0 c0269z0222 = C0269z0.f889a;
                c5155q3.m8506Y(-1870371484);
                str5 = c9132p2.f38361l;
                if (AbstractC7049p.m12354c1(str5)) {
                }
                c5155q3.m8536q(z8);
                InterfaceC7738q mo536a22 = c0269z0222.mo536a(c7735n, 1.0f, true);
                C0181A m591a222 = AbstractC0266y.m591a(AbstractC0240l.m577h(4), c7728g22, c5155q3, 6);
                i15 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n322 = c5155q3.m8533n();
                InterfaceC7738q m13360c322 = AbstractC7739r.m13360c(c5155q3, mo536a22);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                }
                AbstractC5157r.m8579d0(c1386i52, c5155q3, m591a222);
                AbstractC5157r.m8579d0(c1386i222, c5155q3, m8533n322);
                if (!c5155q3.f20739O) {
                }
                AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i322);
                AbstractC5157r.m8579d0(c1386i422, c5155q3, m13360c322);
                AbstractC4237E3.m7395b(str722, null, c9180u622.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41705d, c5155q, (i2022 >> 3) & 14, 1575984, 55290);
                c5155q2 = c5155q;
                AbstractC9778V1.m15953o(c9132p2, null, c5155q2, i2022 & 14, 2);
                c5155q2.m8506Y(-1516191933);
                if (!list.isEmpty()) {
                }
                c5155q2.m8536q(z8);
                c5155q2.m8536q(true);
                c5155q2.m8536q(true);
                boolean booleanValue22 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                c5155q2.m8506Y(5004770);
                InterfaceC5122Z interfaceC5122Z322 = interfaceC5122Z;
                m8520g = c5155q2.m8520g(interfaceC5122Z322);
                m8497O2 = c5155q2.m8497O();
                if (!m8520g) {
                }
                m8497O2 = new C9718O3(28, interfaceC5122Z322);
                c5155q2.m8525i0(m8497O2);
                c5155q2.m8536q(z8);
                i16 = i2022 >> 9;
                c7735n2 = c7735n;
                AbstractC9778V1.m15942d(i16 & 14, 8, (InterfaceC5040a) m8497O2, c5155q, null, str2, booleanValue22);
                c5155q3 = c5155q;
                c5155q3.m8506Y(-49176836);
                if (interfaceC5040a4 == null) {
                }
                InterfaceC7738q m10214e222 = AbstractC6079e.m10214e(c7735n2, 1.0f);
                C0265x0 m589b222 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q3, 6);
                i17 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n422 = c5155q3.m8533n();
                InterfaceC7738q m13360c422 = AbstractC7739r.m13360c(c5155q3, m10214e222);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                }
                AbstractC5157r.m8579d0(c1386i52, c5155q3, m589b222);
                AbstractC5157r.m8579d0(c1386i222, c5155q3, m8533n422);
                if (!c5155q3.f20739O) {
                }
                AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i322);
                AbstractC5157r.m8579d0(c1386i422, c5155q3, m13360c422);
                c5155q3.m8506Y(-371242913);
                if (interfaceC5040a4 == null) {
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-371237587);
                if (bool != null) {
                }
                z9 = false;
                c5155q3.m8536q(false);
                z10 = true;
                c5155q3.m8536q(true);
                c5155q3.m8536q(z9);
                c5155q3.m8536q(z10);
                str6 = str722;
                interfaceC5040a6 = interfaceC5040a5;
                c1001n6 = c1001n5;
                m8541v = c5155q3.m8541v();
                if (m8541v != null) {
                }
            }
        } else {
            str3 = str;
        }
        i10 = 16;
        int i192 = i18 | i10 | (!c5155q3.m8524i(list) ? 256 : 128) | (!c5155q3.m8520g(str2) ? 2048 : 1024) | (!c5155q3.m8520g(bool) ? 16384 : 8192) | (!c5155q3.m8524i(interfaceC5040a) ? 131072 : 65536);
        i11 = i9 & 64;
        if (i11 == 0) {
        }
        i13 = i9 & 128;
        if (i13 == 0) {
        }
        c1001n2 = c1001n;
        if ((i12 & 4793491) == 4793490) {
        }
        c5155q3.m8502U();
        if ((i8 & 1) != 0) {
        }
        if ((i9 & 2) != 0) {
        }
        if (i11 != 0) {
        }
        if (i13 != 0) {
        }
        interfaceC5040a4 = interfaceC5040a3;
        c1001n3 = c1001n2;
        c5155q3.m8537r();
        C9180U6 c9180u6222 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
        Context context222 = (Context) c5155q3.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q3.m8506Y(-1633490746);
        m8516e = c5155q3.m8516e(c9132p2.f38350a) | ((((i12 & 7168) ^ 3072) <= 2048 && c5155q3.m8520g(str2)) || (i12 & 3072) == 2048);
        m8497O = c5155q3.m8497O();
        C5112U c5112u222 = C5145l.f20694a;
        if (!m8516e) {
        }
        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        c5155q3.m8525i0(m8497O);
        InterfaceC5122Z interfaceC5122Z2222 = (InterfaceC5122Z) m8497O;
        c5155q3.m8536q(false);
        C7735n c7735n3222 = C7735n.f31624m;
        int i20222 = i12;
        InterfaceC7738q m10214e322 = AbstractC6079e.m10214e(c7735n3222, 1.0f);
        float f8222 = 12;
        C0230g m577h222 = AbstractC0240l.m577h(f8222);
        C7728g c7728g222 = C7723b.f31611y;
        C0181A m591a322 = AbstractC0266y.m591a(m577h222, c7728g222, c5155q3, 6);
        int i21222 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n522 = c5155q3.m8533n();
        InterfaceC7738q m13360c522 = AbstractC7739r.m13360c(c5155q3, m10214e322);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j222 = C1390k.f4891b;
        c5155q3.m8513c0();
        String str7222 = str4;
        if (c5155q3.f20739O) {
        }
        C1386i c1386i522 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i522, c5155q3, m591a322);
        C1386i c1386i2222 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i2222, c5155q3, m8533n522);
        C1386i c1386i3222 = C1390k.f4896g;
        if (c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i21222, c5155q3, i21222, c1386i3222);
        C1386i c1386i4222 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i4222, c5155q3, m13360c522);
        C0265x0 m589b322 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8222), C7723b.f31609w, c5155q3, 54);
        i14 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n2222 = c5155q3.m8533n();
        InterfaceC7738q m13360c2222 = AbstractC7739r.m13360c(c5155q3, c7735n3222);
        c5155q3.m8513c0();
        if (c5155q3.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i522, c5155q3, m589b322);
        AbstractC5157r.m8579d0(c1386i2222, c5155q3, m8533n2222);
        if (!c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i14, c5155q3, i14, c1386i3222);
        AbstractC5157r.m8579d0(c1386i4222, c5155q3, m13360c2222);
        C0269z0 c0269z02222 = C0269z0.f889a;
        c5155q3.m8506Y(-1870371484);
        str5 = c9132p2.f38361l;
        if (AbstractC7049p.m12354c1(str5)) {
        }
        c5155q3.m8536q(z8);
        InterfaceC7738q mo536a222 = c0269z02222.mo536a(c7735n, 1.0f, true);
        C0181A m591a2222 = AbstractC0266y.m591a(AbstractC0240l.m577h(4), c7728g222, c5155q3, 6);
        i15 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n3222 = c5155q3.m8533n();
        InterfaceC7738q m13360c3222 = AbstractC7739r.m13360c(c5155q3, mo536a222);
        c5155q3.m8513c0();
        if (c5155q3.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i522, c5155q3, m591a2222);
        AbstractC5157r.m8579d0(c1386i2222, c5155q3, m8533n3222);
        if (!c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i3222);
        AbstractC5157r.m8579d0(c1386i4222, c5155q3, m13360c3222);
        AbstractC4237E3.m7395b(str7222, null, c9180u6222.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41705d, c5155q, (i20222 >> 3) & 14, 1575984, 55290);
        c5155q2 = c5155q;
        AbstractC9778V1.m15953o(c9132p2, null, c5155q2, i20222 & 14, 2);
        c5155q2.m8506Y(-1516191933);
        if (!list.isEmpty()) {
        }
        c5155q2.m8536q(z8);
        c5155q2.m8536q(true);
        c5155q2.m8536q(true);
        boolean booleanValue222 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        c5155q2.m8506Y(5004770);
        InterfaceC5122Z interfaceC5122Z3222 = interfaceC5122Z;
        m8520g = c5155q2.m8520g(interfaceC5122Z3222);
        m8497O2 = c5155q2.m8497O();
        if (!m8520g) {
        }
        m8497O2 = new C9718O3(28, interfaceC5122Z3222);
        c5155q2.m8525i0(m8497O2);
        c5155q2.m8536q(z8);
        i16 = i20222 >> 9;
        c7735n2 = c7735n;
        AbstractC9778V1.m15942d(i16 & 14, 8, (InterfaceC5040a) m8497O2, c5155q, null, str2, booleanValue222);
        c5155q3 = c5155q;
        c5155q3.m8506Y(-49176836);
        if (interfaceC5040a4 == null) {
        }
        InterfaceC7738q m10214e2222 = AbstractC6079e.m10214e(c7735n2, 1.0f);
        C0265x0 m589b2222 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q3, 6);
        i17 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n4222 = c5155q3.m8533n();
        InterfaceC7738q m13360c4222 = AbstractC7739r.m13360c(c5155q3, m10214e2222);
        c5155q3.m8513c0();
        if (c5155q3.f20739O) {
        }
        AbstractC5157r.m8579d0(c1386i522, c5155q3, m589b2222);
        AbstractC5157r.m8579d0(c1386i2222, c5155q3, m8533n4222);
        if (!c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i17, c5155q3, i17, c1386i3222);
        AbstractC5157r.m8579d0(c1386i4222, c5155q3, m13360c4222);
        c5155q3.m8506Y(-371242913);
        if (interfaceC5040a4 == null) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-371237587);
        if (bool != null) {
        }
        z9 = false;
        c5155q3.m8536q(false);
        z10 = true;
        c5155q3.m8536q(true);
        c5155q3.m8536q(z9);
        c5155q3.m8536q(z10);
        str6 = str7222;
        interfaceC5040a6 = interfaceC5040a5;
        c1001n6 = c1001n5;
        m8541v = c5155q3.m8541v();
        if (m8541v != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r9 != null) goto L15;
     */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11936E(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, C5359i2 c5359i2, C5411w c5411w, int i8, AbstractC3103i abstractC3103i) {
        String lowerCase;
        Set set = null;
        if (z8) {
            return null;
        }
        BigDecimal m15694a = AbstractC9460y4.m15694a(c5411w);
        if (m15694a != null) {
            BigDecimal bigDecimal = m15694a.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : m15694a.stripTrailingZeros();
            if (bigDecimal != null) {
                lowerCase = bigDecimal.toPlainString();
            }
        }
        lowerCase = AbstractC7049p.m12333E1(c5411w.f22017a).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        C0911j c0911j = (C0911j) interfaceC5122Z.getValue();
        if (c0911j != null) {
            if (!AbstractC5444k.m9023c(c0911j.f3268m, lowerCase)) {
                c0911j = null;
            }
            if (c0911j != null) {
                set = (Set) c0911j.f3269n;
            }
        }
        if (set == null) {
            set = C1120B.f3914m;
        }
        LinkedHashSet m2243V = AbstractC1130L.m2243V(set, c5359i2.f21756b);
        interfaceC5122Z.setValue(new C0911j(lowerCase, m2243V));
        return AbstractC9502Z.m15758l(new C9511e(new C10028w4(interfaceC5122Z2, m2243V, m15694a, c5411w, context, i8, null), C2724k.f9706m, -2, EnumC8943a.f37468m), abstractC3103i);
    }

    /* renamed from: F */
    public static final void m11937F(C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C0911j c0911j, Integer num) {
        C0911j c0911j2;
        C5359i2 c5359i2 = (C5359i2) c0911j.f3268m;
        C5411w c5411w = (C5411w) c0911j.f3269n;
        c9181u7.f38647i.put(Integer.valueOf(i8), c5411w);
        if (num != null) {
            c0911j2 = new C0911j(c5411w.f22018b, Integer.valueOf(num.intValue()));
        } else {
            c0911j2 = null;
        }
        interfaceC5122Z.setValue(c0911j2);
        interfaceC5122Z2.setValue(c5359i2);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:10:0x003f). Please report as a decompilation issue!!! */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final java.lang.Object m11938G(p009B0.C0281L r8, p111M6.AbstractC3095a r9) {
        /*
            boolean r0 = r9 instanceof p424x.C11871b
            if (r0 == 0) goto L13
            r0 = r9
            x.b r0 = (p424x.C11871b) r0
            int r1 = r0.f50192r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50192r = r1
            goto L18
        L13:
            x.b r0 = new x.b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f50191q
            L6.a r1 = p102L6.EnumC2975a.f10724m
            int r2 = r0.f50192r
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            B0.L r8 = r0.f50190p
            p174U3.AbstractC4759u.m7881Y(r9)
            goto L3f
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            p174U3.AbstractC4759u.m7881Y(r9)
        L34:
            r0.f50190p = r8
            r0.f50192r = r3
            java.lang.Object r9 = p005A4.AbstractC0165m.m408t(r8, r0)
            if (r9 != r1) goto L3f
            return r1
        L3f:
            B0.j r9 = (p009B0.C0293j) r9
            int r2 = r9.f955c
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r9 = r9.f953a
            int r2 = r9.size()
            r4 = 0
            r5 = 0
        L4f:
            if (r5 >= r2) goto L68
            java.lang.Object r6 = r9.get(r5)
            B0.v r6 = (p009B0.C0305v) r6
            boolean r7 = r6.m706m()
            if (r7 != 0) goto L34
            boolean r7 = r6.f980h
            if (r7 != 0) goto L34
            boolean r6 = r6.f976d
            if (r6 == 0) goto L34
            int r5 = r5 + 1
            goto L4f
        L68:
            java.lang.Object r8 = r9.get(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.AbstractC6689e.m11938G(B0.L, M6.a):java.lang.Object");
    }

    /* renamed from: H */
    public static final String m11939H(C9132P2 c9132p2) {
        boolean m9023c = AbstractC5444k.m9023c(c9132p2.f38354e, "ADULT_VIDEO");
        String str = c9132p2.f38363n;
        if (m9023c && AbstractC5444k.m9023c(str, "Reality title from LilyPad's native adult catalogue adapter.")) {
            str = null;
        }
        return str == null ? "" : str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[RETURN] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m11940I(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        switch (str.hashCode()) {
            case -1675377642:
                return !str.equals("MODEL_POST") ? str : "POST";
            case -978612874:
                if (str.equals("ADULT_VIDEO")) {
                    return "REALITY";
                }
                break;
            case 1746537484:
                if (str.equals("CREATOR")) {
                    return "CREATOR";
                }
                break;
            case 2081933824:
                if (str.equals("HENTAI_ANIME")) {
                    return "ANIME";
                }
                break;
            case 2092633408:
                if (str.equals("HENTAI_MANGA")) {
                    return "MANGA";
                }
                break;
        }
    }

    /* renamed from: J */
    public static final boolean m11941J(int i8, int i9) {
        return i8 == i9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        r2 = r2.getSupportedPerformancePoints();
     */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m11942K(boolean z8) {
        List supportedPerformancePoints;
        boolean covers;
        try {
            C4709r c4709r = new C4709r();
            c4709r.f18480m = AbstractC4668T.m7742q("video/avc");
            C4711s c4711s = new C4711s(c4709r);
            if (c4711s.f18564n != null) {
                C8354n0 m17332f = AbstractC10773y.m17332f(C10757i.f45752b, c4711s, z8, false);
                for (int i8 = 0; i8 < m17332f.f35982p; i8++) {
                    if (((C10762n) m17332f.get(i8)).f45757d != null && (r2 = ((C10762n) m17332f.get(i8)).f45757d.getVideoCapabilities()) != null && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty()) {
                        AbstractC10520b.m16980h();
                        MediaCodecInfo.VideoCapabilities.PerformancePoint m16976d = AbstractC10520b.m16976d();
                        for (int i9 = 0; i9 < supportedPerformancePoints.size(); i9++) {
                            covers = AbstractC10520b.m16978f(supportedPerformancePoints.get(i9)).covers(m16976d);
                            if (covers) {
                                return 2;
                            }
                        }
                        return 1;
                    }
                }
            }
        } catch (C10770v unused) {
        }
        return 0;
    }

    /* renamed from: L */
    public static byte[] m11943L(InterfaceC5884h interfaceC5884h, String str, byte[] bArr, Map map) {
        Map map2;
        List list;
        C5872G c5872g = new C5872G(interfaceC5884h);
        Map map3 = Collections.EMPTY_MAP;
        Uri parse = Uri.parse(str);
        AbstractC3489c.m6428H(parse, "The uri must be set.");
        C5889m c5889m = new C5889m(parse, 0L, 2, bArr, map, 0L, -1L, null, 1);
        int i8 = 0;
        C5889m c5889m2 = c5889m;
        int i9 = 0;
        while (true) {
            try {
                C5887k c5887k = new C5887k(c5872g, c5889m2);
                try {
                    try {
                        byte[] m14911b = AbstractC8942b.m14911b(c5887k);
                        AbstractC5617G.m9294g(c5887k);
                        return m14911b;
                    } catch (C5901y e3) {
                        int i10 = e3.f23223q;
                        String str2 = null;
                        if ((i10 == 307 || i10 == 308) && i9 < 5 && (map2 = e3.f23224r) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(i8);
                        }
                        if (str2 == null) {
                            throw e3;
                        }
                        i9++;
                        C5888l m9750a = c5889m2.m9750a();
                        m9750a.f23170a = Uri.parse(str2);
                        c5889m2 = m9750a.m9748a();
                        AbstractC5617G.m9294g(c5887k);
                    }
                } catch (Throwable th) {
                    AbstractC5617G.m9294g(c5887k);
                    throw th;
                }
            } catch (Exception e8) {
                throw new C10145z(c5889m, c5872g.f23125o, c5872g.f23123m.mo344r(), c5872g.f23124n, e8);
            }
        }
    }

    /* renamed from: M */
    public static C11835b m11944M(C11835b c11835b) {
        double rint = Math.rint(c11835b.f50116b);
        boolean z8 = 90.0d <= rint && rint <= 111.0d;
        boolean z9 = Math.rint(c11835b.f50117c) > 16.0d;
        boolean z10 = Math.rint(c11835b.f50118d) < 65.0d;
        if (z8 && z9 && z10) {
            return new C11835b(AbstractC11834a.m19031f(c11835b.f50116b, c11835b.f50117c, 70.0d));
        }
        return c11835b;
    }

    /* renamed from: N */
    public static Drawable m11945N(Context context, int i8) {
        return context.getDrawable(i8);
    }

    /* renamed from: O */
    public static String m11946O(InterfaceC7524e interfaceC7524e) {
        AbstractC5444k.m9028h(interfaceC7524e, "input");
        if (interfaceC7524e instanceof C7523d) {
            return "image/*";
        }
        if (interfaceC7524e instanceof AbstractC7522c) {
            return null;
        }
        throw new C0907f();
    }

    /* renamed from: P */
    public static InterfaceC7660S m11947P(long j8, RunnableC7650M0 runnableC7650M0, InterfaceC2723j interfaceC2723j) {
        return AbstractC7639H.f31460a.mo13251l(j8, runnableC7650M0, interfaceC2723j);
    }

    /* renamed from: Q */
    public static boolean m11948Q(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    /* renamed from: R */
    public static boolean m11949R(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }

    /* renamed from: S */
    public static final long m11950S(long j8, long j9) {
        return (j9 <= 0 || j8 <= j9) ? j8 : j9;
    }

    /* renamed from: T */
    public static final boolean m11951T(long j8, Long l8, Long l9) {
        return l8 != null && l9 != null && l8.longValue() >= 0 && l9.longValue() > l8.longValue() && j8 > 0 && ((double) l9.longValue()) >= ((double) j8) * 0.75d;
    }

    /* renamed from: U */
    public static final boolean m11952U(boolean z8, boolean z9, Long l8, Long l9, C5155q c5155q) {
        Object c8037z5;
        long[] jArr;
        c5155q.m8506Y(529935585);
        c5155q.m8506Y(-1633490746);
        boolean m8520g = c5155q.m8520g(l8) | c5155q.m8520g(l9);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        Object obj2 = m8497O;
        if (m8520g || m8497O == obj) {
            long[] jArr2 = {10000};
            c5155q.m8525i0(jArr2);
            obj2 = jArr2;
        }
        long[] jArr3 = (long[]) obj2;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1633490746);
        boolean m8520g2 = c5155q.m8520g(l8) | c5155q.m8520g(l9);
        Object m8497O2 = c5155q.m8497O();
        if (m8520g2 || m8497O2 == obj) {
            m8497O2 = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
            c5155q.m8525i0(m8497O2);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
        c5155q.m8536q(false);
        Boolean valueOf = Boolean.valueOf(z8);
        Boolean valueOf2 = Boolean.valueOf(z9);
        c5155q.m8506Y(-1224400529);
        boolean m8522h = c5155q.m8522h(z8) | c5155q.m8524i(jArr3) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8522h(z9);
        Object m8497O3 = c5155q.m8497O();
        if (m8522h || m8497O3 == obj) {
            jArr = jArr3;
            c8037z5 = new C8037Z5(z8, jArr, z9, interfaceC5122Z, null);
            c5155q.m8525i0(c8037z5);
        } else {
            c8037z5 = m8497O3;
            jArr = jArr3;
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8588i(valueOf, valueOf2, jArr, (InterfaceC5044e) c8037z5, c5155q);
        boolean z10 = z8 && ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        c5155q.m8536q(false);
        return z10;
    }

    /* renamed from: V */
    public static void m11953V(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            AbstractC10441d1.m16732a(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f1 = ViewOnLongClickListenerC10447f1.f44442w;
        if (viewOnLongClickListenerC10447f1 != null && viewOnLongClickListenerC10447f1.f44444m == view) {
            ViewOnLongClickListenerC10447f1.m16734b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new ViewOnLongClickListenerC10447f1(view, charSequence);
            return;
        }
        ViewOnLongClickListenerC10447f1 viewOnLongClickListenerC10447f12 = ViewOnLongClickListenerC10447f1.f44443x;
        if (viewOnLongClickListenerC10447f12 != null && viewOnLongClickListenerC10447f12.f44444m == view) {
            viewOnLongClickListenerC10447f12.m16735a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    /* renamed from: W */
    public static final String m11954W(C9132P2 c9132p2) {
        if (AbstractC5444k.m9023c(c9132p2.f38365p, "lilypad-video")) {
            return "LilyPad Reality";
        }
        String str = c9132p2.f38365p;
        return AbstractC5444k.m9023c(str, "adult-anime") ? "Anime providers" : AbstractC5444k.m9023c(str, "hentaifox") ? "HentaiFox" : AbstractC7056w.m12391I0(str, "models-public|", false) ? "Models public feed" : "Native source";
    }

    /* renamed from: X */
    public static final void m11955X(C5438e c5438e, InterfaceC6563b interfaceC6563b) {
        AbstractC5444k.m9028h(interfaceC6563b, "baseClass");
        String m9017c = c5438e.m9017c();
        if (m9017c == null) {
            m9017c = String.valueOf(c5438e);
        }
        m11956Y(m9017c, interfaceC6563b);
        throw null;
    }

    /* renamed from: Y */
    public static final void m11956Y(String str, InterfaceC6563b interfaceC6563b) {
        String sb;
        AbstractC5444k.m9028h(interfaceC6563b, "baseClass");
        StringBuilder sb2 = new StringBuilder("in the polymorphic scope of '");
        C5438e c5438e = (C5438e) interfaceC6563b;
        sb2.append(c5438e.m9017c());
        sb2.append('\'');
        String sb3 = sb2.toString();
        if (str == null) {
            sb = AbstractC0203L.m508i('.', "Class discriminator was missing and no default serializers were registered ", sb3);
        } else {
            StringBuilder m519t = AbstractC0203L.m519t("Serializer for subclass '", str, "' is not found ", sb3, ".\nCheck if class with serial name '");
            AbstractC0203L.m525z(m519t, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            m519t.append(c5438e.m9017c());
            m519t.append("' has to be sealed and '@Serializable'.");
            sb = m519t.toString();
        }
        throw new C10808d(sb);
    }

    /* renamed from: Z */
    public static Map m11957Z(String str, Bundle bundle) {
        Map map = (Map) bundle.getSerializable(str);
        if (map == null) {
            return C6656W.f26905s;
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                hashMap.put((Integer) entry.getKey(), (Integer) entry.getValue());
            }
        }
        return Collections.unmodifiableMap(hashMap);
    }

    /* renamed from: a */
    public static final void m11958a(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(interfaceC5040a, "onAccept");
        AbstractC5444k.m9028h(interfaceC5040a2, "onLeave");
        c5155q2.m8509a0(14888675);
        int i9 = i8 | (c5155q2.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q2.m8524i(interfaceC5040a2) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            AbstractC3489c.m6447a(false, interfaceC5040a2, c5155q2, i9 & 112, 1);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, c9180u6.f38625f, AbstractC10513V.f44630a);
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(m10176b, C0222c.m557f(c5155q2).f675k);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m493a);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            float f8 = 24;
            float f9 = 22;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC9778V1.m15964z(AbstractC6075a.m10197h(AbstractC6079e.m10214e(AbstractC6079e.m10227r(c7735n, 0.0f, 520, 1), 1.0f), f8), c9180u6, f9, c9180u6.f38627h, c9180u6.f38620a, false, false, 208), f8, 30);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            AbstractC10108l.m16106I(AbstractC4759u.m7873Q(EnumC9062H4.f37942w.f37947n, 6, c5155q2), null, AbstractC6079e.m10221l(c7735n, 92), null, null, 0.0f, null, c5155q2, 432, 120);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 14));
            AbstractC4237E3.m7395b("18+", null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41702a, c5155q2, 6, 1572864, 65530);
            AbstractC4237E3.m7395b("ADULT SECTION LOCKED", null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 6, 1572864, 65530);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 18));
            AbstractC4237E3.m7395b("This section contains explicit adult material from external sources. Continue only if you are at least 18 years old and it is legal for you to view this content where you live.", null, c9180u6.f38631l, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 6, 1572864, 65018);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, f9));
            AbstractC9778V1.m15952n("I am 18 or older", AbstractC4587d.m7659u(), interfaceC5040a, AbstractC6079e.m10214e(c7735n, 1.0f), false, false, c5155q, ((i9 << 6) & 896) | 3078, 48);
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 10));
            AbstractC4237E3.m7395b("Go back", AbstractC6075a.m10198i(AbstractC6065a.m10179e(c7735n, false, null, null, interfaceC5040a2, 7), f8, 12), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q, 6, 1572864, 65528);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9879g(interfaceC5040a, interfaceC5040a2, i8, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x057a, code lost:
    
        if (r2 == r1) goto L140;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v0, types: [W.q] */
    /* JADX WARN: Type inference failed for: r1v31, types: [int] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r78v0, types: [W.q] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11959b(C9181U7 c9181u7, C9132P2 c9132p2, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        C5130d0 c5130d0;
        int i9;
        InterfaceC5122Z interfaceC5122Z2;
        Object obj;
        Integer num;
        ?? r12;
        int i10;
        InterfaceC5122Z interfaceC5122Z3;
        Object m2317c1;
        C2792A c2792a;
        C7728g c7728g;
        long j8;
        List list;
        int i11;
        C1388j c1388j;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1386i c1386i4;
        C1386i c1386i5;
        C0222c c0222c;
        C1388j c1388j2;
        Object obj2;
        Object obj3;
        C7735n c7735n;
        C9180U6 c9180u6;
        boolean z10;
        boolean z11;
        C5155q c5155q2;
        C5155q c5155q3;
        ?? r13;
        boolean z12;
        C5155q c5155q4;
        C1388j c1388j3;
        C1386i c1386i6;
        boolean z13;
        C9162S6 m15288c;
        Object obj4;
        C5155q c5155q5;
        C7735n c7735n2;
        C5155q c5155q6;
        ?? r14 = c5155q;
        r14.m8509a0(2076443616);
        int i12 = i8 | (r14.m8520g(c9181u7) ? 4 : 2) | (r14.m8520g(c9132p2) ? 32 : 16) | (r14.m8522h(z8) ? 256 : 128) | (r14.m8522h(z9) ? 2048 : 1024) | (r14.m8524i(interfaceC5040a) ? 16384 : 8192);
        if ((i12 & 9363) == 9362 && r14.m8487E()) {
            r14.m8500S();
            c5155q6 = r14;
        } else {
            C9180U6 c9180u62 = (C9180U6) r14.m8530l(AbstractC9778V1.f41423a);
            int i13 = c9132p2.f38350a;
            r14.m8506Y(5004770);
            boolean m8516e = r14.m8516e(i13);
            Object m8497O = r14.m8497O();
            Object obj5 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O == obj5) {
                C9278f0 c9278f0 = C9278f0.f39110a;
                m8497O = AbstractC5157r.m8564S(C9278f0.m15424j(c9132p2.f38365p), c5112u);
                r14.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O;
            r14.m8536q(false);
            r14.m8506Y(5004770);
            int i14 = c9132p2.f38350a;
            boolean m8516e2 = r14.m8516e(i14);
            Object m8497O2 = r14.m8497O();
            if (m8516e2 || m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                r14.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O2;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i14, r14, false);
            Object m8497O3 = r14.m8497O();
            if (m17939u || m8497O3 == obj5) {
                m8497O3 = AbstractC5157r.m8562Q(0);
                r14.m8525i0(m8497O3);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O3;
            boolean m17939u2 = AbstractC10980c.m17939u(5004770, i14, r14, false);
            Object m8497O4 = r14.m8497O();
            if (m17939u2 || m8497O4 == obj5) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                r14.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O4;
            r14.m8536q(false);
            Integer valueOf = Integer.valueOf(i14);
            Boolean valueOf2 = Boolean.valueOf(z8);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d02, r14, -1224400529);
            int i15 = i12 & 112;
            boolean m8520g = ((i12 & 896) == 256) | r14.m8520g(c5130d02) | r14.m8520g(interfaceC5122Z4) | r14.m8520g(interfaceC5122Z5) | (i15 == 32);
            Object m8497O5 = r14.m8497O();
            if (m8520g || m8497O5 == obj5) {
                interfaceC5122Z = interfaceC5122Z4;
                c5130d0 = c5130d02;
                i9 = i12;
                interfaceC5122Z2 = interfaceC5122Z6;
                obj = obj5;
                num = m7229o;
                r12 = 0;
                i10 = i15;
                m8497O5 = new C10005u(z8, c9132p2, c5130d0, interfaceC5122Z, interfaceC5122Z5, null);
                interfaceC5122Z3 = interfaceC5122Z5;
                r14.m8525i0(m8497O5);
            } else {
                interfaceC5122Z3 = interfaceC5122Z5;
                i9 = i12;
                interfaceC5122Z2 = interfaceC5122Z6;
                num = m7229o;
                r12 = 0;
                i10 = i15;
                interfaceC5122Z = interfaceC5122Z4;
                c5130d0 = c5130d02;
                obj = obj5;
            }
            r14.m8536q(r12);
            AbstractC5157r.m8588i(valueOf, valueOf2, num, (InterfaceC5044e) m8497O5, r14);
            C9277f c9277f = (C9277f) interfaceC5122Z.getValue();
            r14.m8506Y(-1633490746);
            boolean m8516e3 = r14.m8516e(i14) | r14.m8520g(c9277f);
            Object m8497O6 = r14.m8497O();
            if (m8516e3 || m8497O6 == obj) {
                if (c9277f == null) {
                    m2317c1 = C1157z.f3959m;
                } else {
                    List list2 = c9277f.f39106a;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C9821a((String) it.next()));
                    }
                    ArrayList arrayList2 = c9277f.f39107b;
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    int size = arrayList2.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj6 = arrayList2.get(i16);
                        i16++;
                        arrayList3.add(new C9831b((StreamItem) obj6));
                    }
                    m2317c1 = AbstractC9375p0.m15593d(c9132p2).equals("Videos") ? AbstractC1147p.m2317c1(arrayList3, arrayList) : AbstractC1147p.m2317c1(arrayList, arrayList3);
                }
                m8497O6 = m2317c1;
                r14.m8525i0(m8497O6);
            }
            List list3 = (List) m8497O6;
            r14.m8536q(r12);
            r14.m8506Y(5004770);
            boolean m8524i = r14.m8524i(list3);
            Object m8497O7 = r14.m8497O();
            if (m8524i || m8497O7 == obj) {
                m8497O7 = new C4911E(2, list3);
                r14.m8525i0(m8497O7);
            }
            r14.m8536q(r12);
            C0966e m2060b = AbstractC0959O.m2060b(r12, (InterfaceC5040a) m8497O7, r14, 3);
            C7735n c7735n3 = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            long j9 = C10548x.f44714b;
            C2792A c2792a2 = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, j9, c2792a2);
            C0222c c0222c2 = AbstractC0240l.f808c;
            C7728g c7728g2 = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c2, c7728g2, r14, r12);
            int i17 = r14.f20740P;
            InterfaceC5142j0 m8533n = r14.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(r14, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j4 = C1390k.f4891b;
            r14.m8513c0();
            C5130d0 c5130d03 = c5130d0;
            if (r14.f20739O) {
                r14.m8532m(c1388j4);
            } else {
                r14.m8531l0();
            }
            C1386i c1386i7 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i7, r14, m591a);
            C1386i c1386i8 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i8, r14, m8533n);
            C1386i c1386i9 = C1390k.f4896g;
            if (r14.f20739O || !AbstractC5444k.m9023c(r14.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, r14, i17, c1386i9);
            }
            C1386i c1386i10 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i10, r14, m13360c);
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n3, 1.0f)), j9, c2792a2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i18 = r14.f20740P;
            InterfaceC5142j0 m8533n2 = r14.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(r14, m10176b2);
            r14.m8513c0();
            if (r14.f20739O) {
                r14.m8532m(c1388j4);
            } else {
                r14.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i7, r14, m587e);
            AbstractC5157r.m8579d0(c1386i8, r14, m8533n2);
            if (r14.f20739O || !AbstractC5444k.m9023c(r14.m8497O(), Integer.valueOf(i18))) {
                AbstractC10303E.m16437A(i18, r14, i18, c1386i9);
            }
            AbstractC5157r.m8579d0(c1386i10, r14, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            List list4 = list3;
            if (list4.isEmpty()) {
                c2792a = c2792a2;
                Object obj7 = obj;
                c7728g = c7728g2;
                j8 = j9;
                list = list3;
                i11 = i9;
                r14.m8506Y(-867682989);
                r14.m8506Y(941841569);
                String str = c9132p2.f38361l;
                if (!AbstractC7049p.m12354c1(str)) {
                    AbstractC7585p.m13184c(AbstractC9778V1.m15960v((Context) r14.m8530l(AndroidCompositionLocals_androidKt.f24548b), str, null, null), null, fillElement, null, C1029i.f3680b, r14, 1573296, 4024);
                }
                r14.m8536q(false);
                if (((String) interfaceC5122Z3.getValue()) == null) {
                    r14.m8506Y(-867301286);
                    AbstractC4352e2.m7457b(0.0f, 0, 6, 28, c9180u62.f38620a, 0L, r14, AbstractC6079e.m10221l(c7735n3, 34));
                    r14.m8536q(false);
                    c9180u6 = c9180u62;
                    c7735n = c7735n3;
                    c1386i3 = c1386i7;
                    c1386i4 = c1386i8;
                    c1386i5 = c1386i9;
                    obj3 = obj7;
                    c0222c = c0222c2;
                    c1388j2 = c1388j4;
                    c1386i2 = c1386i10;
                    z10 = true;
                    z11 = false;
                    c5155q2 = r14;
                } else {
                    r14.m8506Y(941857316);
                    C0181A m591a2 = AbstractC0266y.m591a(c0222c2, C7723b.f31612z, r14, 48);
                    int i19 = r14.f20740P;
                    InterfaceC5142j0 m8533n3 = r14.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(r14, c7735n3);
                    r14.m8513c0();
                    if (r14.f20739O) {
                        c1388j = c1388j4;
                        r14.m8532m(c1388j);
                    } else {
                        c1388j = c1388j4;
                        r14.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i7, r14, m591a2);
                    AbstractC5157r.m8579d0(c1386i8, r14, m8533n3);
                    if (r14.f20739O || !AbstractC5444k.m9023c(r14.m8497O(), Integer.valueOf(i19))) {
                        c1386i = c1386i9;
                        AbstractC10303E.m16437A(i19, r14, i19, c1386i);
                    } else {
                        c1386i = c1386i9;
                    }
                    AbstractC5157r.m8579d0(c1386i10, r14, m13360c3);
                    String str2 = (String) interfaceC5122Z3.getValue();
                    if (str2 == null) {
                        str2 = "";
                    }
                    c1386i2 = c1386i10;
                    c1386i3 = c1386i7;
                    c1386i4 = c1386i8;
                    c1386i5 = c1386i;
                    c0222c = c0222c2;
                    c1388j2 = c1388j;
                    AbstractC4237E3.m7395b(str2, null, c9180u62.f38622c, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65018);
                    C3617M c3617m = AbstractC9820Z7.f41710i;
                    c5155q.m8506Y(5004770);
                    boolean m8520g2 = c5155q.m8520g(c5130d03);
                    Object m8497O8 = c5155q.m8497O();
                    if (m8520g2) {
                        obj2 = obj7;
                    } else {
                        obj2 = obj7;
                    }
                    m8497O8 = new C5273I1(c5130d03, 8);
                    c5155q.m8525i0(m8497O8);
                    c5155q.m8536q(false);
                    obj3 = obj2;
                    c7735n = c7735n3;
                    c9180u6 = c9180u62;
                    AbstractC4237E3.m7395b("RETRY POST", AbstractC6075a.m10197h(AbstractC6065a.m10179e(c7735n3, false, null, null, (InterfaceC5040a) m8497O8, 7), 14), c9180u62.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 1572864, 65528);
                    C5155q c5155q7 = c5155q;
                    z10 = true;
                    c5155q7.m8536q(true);
                    z11 = false;
                    c5155q7.m8536q(false);
                    c5155q2 = c5155q7;
                }
                c5155q2.m8536q(z11);
                r13 = z11;
                c5155q3 = c5155q2;
            } else {
                r14.m8506Y(-871118285);
                r14.m8506Y(5004770);
                boolean m8524i2 = r14.m8524i(list3);
                Object m8497O9 = r14.m8497O();
                if (m8524i2 || m8497O9 == obj) {
                    m8497O9 = new C4914F(2, list3);
                    r14.m8525i0(m8497O9);
                }
                r14.m8536q(false);
                c7728g = c7728g2;
                C6928a m12224b = AbstractC6929b.m12224b(492463641, new C10014v(list3, c9277f, c9132p2, c5130d03, z8, m2060b, c9181u7, z9, interfaceC5040a, interfaceC5122Z2), r14);
                Object obj8 = obj;
                list = list3;
                i11 = i9;
                AbstractC12295c.m19525b(m2060b, fillElement, null, null, 1, 0.0f, null, null, false, false, (InterfaceC5042c) m8497O9, null, null, m12224b, r14, 24624, 3072, 7148);
                if (z9 || list.size() <= 1) {
                    c5155q5 = c5155q;
                    c7735n2 = c7735n3;
                    j8 = j9;
                    c2792a = c2792a2;
                } else {
                    c7735n2 = c7735n3;
                    j8 = j9;
                    c2792a = c2792a2;
                    AbstractC4237E3.m7395b((m2060b.m2050j() + 1) + " / " + list.size(), AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31601o), 12), C10548x.m17061c(0.68f, j9), c2792a2), 9, 5), C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 384, 1572864, 65528);
                    c5155q5 = c5155q;
                }
                c5155q5.m8536q(false);
                c1386i3 = c1386i7;
                c1386i4 = c1386i8;
                c1386i5 = c1386i9;
                c9180u6 = c9180u62;
                obj3 = obj8;
                c0222c = c0222c2;
                c1388j2 = c1388j4;
                c1386i2 = c1386i10;
                c7735n = c7735n2;
                z10 = true;
                r13 = 0;
                c5155q3 = c5155q5;
            }
            c5155q3.m8536q(z10);
            c5155q3.m8506Y(-1328097828);
            if (z9) {
                z12 = true;
                c5155q4 = c5155q3;
            } else {
                C7735n c7735n4 = c7735n;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6079e.m10214e(c7735n4, 1.0f), j8, c2792a), 18, 12);
                C0181A m591a3 = AbstractC0266y.m591a(c0222c, c7728g, c5155q3, r13);
                int i20 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m10198i);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c1388j3 = c1388j2;
                    c5155q3.m8532m(c1388j3);
                } else {
                    c1388j3 = c1388j2;
                    c5155q3.m8531l0();
                }
                C1386i c1386i11 = c1386i3;
                AbstractC5157r.m8579d0(c1386i11, c5155q3, m591a3);
                C1386i c1386i12 = c1386i4;
                AbstractC5157r.m8579d0(c1386i12, c5155q3, m8533n4);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i20))) {
                    c1386i6 = c1386i5;
                    AbstractC10303E.m16437A(i20, c5155q3, i20, c1386i6);
                } else {
                    c1386i6 = c1386i5;
                }
                C1386i c1386i13 = c1386i2;
                AbstractC5157r.m8579d0(c1386i13, c5155q3, m13360c4);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
                int i21 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n5 = c5155q3.m8533n();
                InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q3, c7735n4);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8532m(c1388j3);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i11, c5155q3, m589b);
                AbstractC5157r.m8579d0(c1386i12, c5155q3, m8533n5);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i21))) {
                    AbstractC10303E.m16437A(i21, c5155q3, i21, c1386i6);
                }
                AbstractC5157r.m8579d0(c1386i13, c5155q3, m13360c5);
                String m15591b = AbstractC9375p0.m15591b(c9132p2);
                C3617M c3617m2 = AbstractC9820Z7.f41707f;
                long j10 = C10548x.f44717e;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                AbstractC4237E3.m7395b(m15591b, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z10), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 384, 1572864, 65528);
                String upperCase = AbstractC9375p0.m15593d(c9132p2).toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                AbstractC4237E3.m7395b(upperCase, null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1572864, 65530);
                c5155q.m8536q(true);
                c5155q.m8506Y(1137460396);
                if (!z8 || list4.isEmpty()) {
                    z13 = false;
                } else {
                    String m15594e = AbstractC9375p0.m15594e(c9132p2);
                    c5155q.m8506Y(5004770);
                    List list5 = list;
                    boolean m8520g3 = c5155q.m8520g(list5);
                    Object m8497O10 = c5155q.m8497O();
                    if (m8520g3 || m8497O10 == obj3) {
                        List<InterfaceC9841c> list6 = list5;
                        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list6, 10));
                        for (InterfaceC9841c interfaceC9841c : list6) {
                            if (interfaceC9841c instanceof C9821a) {
                                C9153R6 c9153r6 = C9162S6.Companion;
                                String str3 = ((C9821a) interfaceC9841c).f41711a;
                                c9153r6.getClass();
                                m15288c = C9153R6.m15286a(str3, c9132p2.f38366q);
                            } else {
                                if (!(interfaceC9841c instanceof C9831b)) {
                                    throw new C0907f();
                                }
                                C9153R6 c9153r62 = C9162S6.Companion;
                                StreamItem streamItem = ((C9831b) interfaceC9841c).f41756a;
                                c9153r62.getClass();
                                m15288c = C9153R6.m15288c(streamItem);
                            }
                            arrayList4.add(m15288c);
                        }
                        c5155q.m8525i0(arrayList4);
                        obj4 = arrayList4;
                    } else {
                        obj4 = m8497O10;
                    }
                    z13 = false;
                    c5155q.m8536q(false);
                    AbstractC6463r.m11191k(c9181u7, c9132p2, 1, m15594e, (List) obj4, 0L, null, c5155q, (i11 & 14) | 384 | i10, 96);
                }
                c5155q.m8536q(z13);
                AbstractC4237E3.m7395b(AbstractC9375p0.m15594e(c9132p2), AbstractC6075a.m10201l(c7735n4, 0.0f, 5, 0.0f, 0.0f, 13), C10548x.m17061c(0.82f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, AbstractC9820Z7.f41706e, c5155q, 432, 1575984, 55288);
                C5155q c5155q8 = c5155q;
                z12 = true;
                c5155q8.m8536q(true);
                c5155q4 = c5155q8;
            }
            c5155q4.m8536q(false);
            c5155q4.m8536q(z12);
            c5155q6 = c5155q4;
        }
        C5154p0 m8541v = c5155q6.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7242a(c9181u7, c9132p2, z8, z9, interfaceC5040a, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0264, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r8.m8497O(), java.lang.Integer.valueOf(r6)) == false) goto L105;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11960d(final C9181U7 c9181u7, final C9132P2 c9132p2, StreamItem streamItem, String str, boolean z8, InterfaceC5040a interfaceC5040a, final InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        boolean z9;
        Object m8562Q;
        C1388j c1388j;
        List list;
        C1386i c1386i;
        Object obj;
        Context context;
        InterfaceC5122Z interfaceC5122Z;
        C5132e0 c5132e0;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        final InterfaceC5122Z interfaceC5122Z4;
        boolean z10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1219901776);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8520g(c9181u7) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(c9132p2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 ? c5155q2.m8520g(streamItem) : c5155q2.m8524i(streamItem) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8520g(str) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 1048576 : 524288;
        }
        if ((599187 & i9) == 599186 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            Context context2 = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            int i10 = c9132p2.f38350a;
            String url = streamItem.getUrl();
            c5155q2.m8506Y(-1633490746);
            boolean m8516e = c5155q2.m8516e(i10) | c5155q2.m8520g(url);
            Object m8497O = c5155q2.m8497O();
            Object obj2 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O == obj2) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            String url2 = streamItem.getUrl();
            c5155q2.m8506Y(-1633490746);
            int i11 = c9132p2.f38350a;
            boolean m8516e2 = c5155q2.m8516e(i11) | c5155q2.m8520g(url2);
            Object m8497O2 = c5155q2.m8497O();
            if (m8516e2 || m8497O2 == obj2) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q2.m8525i0(m8497O2);
            }
            final InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            String url3 = streamItem.getUrl();
            c5155q2.m8506Y(-1633490746);
            boolean m8516e3 = c5155q2.m8516e(i11) | c5155q2.m8520g(url3);
            Object m8497O3 = c5155q2.m8497O();
            if (m8516e3 || m8497O3 == obj2) {
                z9 = false;
                m8562Q = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8562Q);
            } else {
                m8562Q = m8497O3;
                z9 = false;
            }
            C5130d0 c5130d0 = (C5130d0) m8562Q;
            c5155q2.m8536q(z9);
            String url4 = streamItem.getUrl();
            int i12 = i9;
            c5155q2.m8506Y(-1633490746);
            boolean m8516e4 = c5155q2.m8516e(i11) | c5155q2.m8520g(url4);
            Object m8497O4 = c5155q2.m8497O();
            if (m8516e4 || m8497O4 == obj2) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O4);
            }
            final InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m8497O4;
            c5155q2.m8536q(false);
            String url5 = streamItem.getUrl();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g = c5155q2.m8520g(url5) | c5155q2.m8516e(i11);
            Object m8497O5 = c5155q2.m8497O();
            if (m8520g || m8497O5 == obj2) {
                m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O5);
            }
            final InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m8497O5;
            c5155q2.m8536q(false);
            String url6 = streamItem.getUrl();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g2 = c5155q2.m8520g(url6) | c5155q2.m8516e(i11);
            Object m8497O6 = c5155q2.m8497O();
            if (m8520g2 || m8497O6 == obj2) {
                m8497O6 = AbstractC5157r.m8563R(0L);
                c5155q2.m8525i0(m8497O6);
            }
            final C5132e0 c5132e02 = (C5132e0) m8497O6;
            c5155q2.m8536q(false);
            Boolean bool = (Boolean) interfaceC5122Z8.getValue();
            bool.getClass();
            c5155q2.m8506Y(-1746271574);
            boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(c5130d0);
            Object m8497O7 = c5155q2.m8497O();
            if (m8520g3 || m8497O7 == obj2) {
                m8497O7 = new C10023w(interfaceC5122Z8, interfaceC5122Z5, c5130d0, null);
                c5155q2.m8525i0(m8497O7);
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q2, bool);
            C7735n c7735n = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            long j8 = C10548x.f44714b;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, j8, c2792a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c1388j = c1388j2;
            } else {
                c1388j = c1388j2;
            }
            AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i4);
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            c5155q2.m8504W(-1648829294, c5155q2.m8489G(streamItem.getUrl(), Integer.valueOf(c5130d0.m8389f())));
            List m7871M = AbstractC4759u.m7871M(streamItem);
            C1157z c1157z = C1157z.f3959m;
            String m15591b = AbstractC9375p0.m15591b(c9132p2);
            String m15594e = AbstractC9375p0.m15594e(c9132p2);
            String str2 = c9132p2.f38362m;
            if (AbstractC7049p.m12354c1(str2)) {
                str2 = c9132p2.f38361l;
            }
            String m11954W = m11954W(c9132p2);
            long m8391f = c5132e02.m8391f();
            boolean z11 = !z8;
            String str3 = str2;
            c5155q2.m8506Y(-1633490746);
            int i14 = i12 & 14;
            int i15 = i12 & 112;
            boolean z12 = (i14 == 4) | (i15 == 32);
            Object m8497O8 = c5155q2.m8497O();
            if (z12 || m8497O8 == obj2) {
                list = m7871M;
                m8497O8 = new C9996t(c9181u7, c9132p2, 0);
                c5155q2.m8525i0(m8497O8);
            } else {
                list = m7871M;
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O8;
            boolean m16445I = AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z8) | c5155q2.m8520g(c5132e02) | c5155q2.m8520g(interfaceC5122Z7);
            int i16 = i12 & 3670016;
            boolean m8520g4 = m16445I | (i16 == 1048576) | c5155q2.m8520g(interfaceC5122Z6);
            Object m8497O9 = c5155q2.m8497O();
            if (m8520g4 || m8497O9 == obj2) {
                c1386i = c1386i2;
                obj = new InterfaceC5045f() { // from class: l5.d
                    @Override // p186V6.InterfaceC5045f
                    /* renamed from: e */
                    public final Object mo360e(Object obj3, Object obj4, Object obj5) {
                        C3172c c3172c = (C3172c) obj3;
                        long longValue = ((Long) obj5).longValue();
                        AbstractC5444k.m9028h(c3172c, "failure");
                        AbstractC5444k.m9028h((String) obj4, "<unused var>");
                        String m5556e = c3172c.m5556e(null);
                        AbstractC6689e.m11961e(InterfaceC5042c.this, interfaceC5122Z8, c5132e02, interfaceC5122Z7, interfaceC5122Z6, m5556e, longValue);
                        return C0900B.f3255a;
                    }
                };
                context = context2;
                interfaceC5122Z = interfaceC5122Z8;
                c5132e0 = c5132e02;
                interfaceC5122Z2 = interfaceC5122Z6;
                c5155q2.m8525i0(obj);
            } else {
                interfaceC5122Z2 = interfaceC5122Z6;
                c5132e0 = c5132e02;
                c1386i = c1386i2;
                context = context2;
                obj = m8497O9;
                interfaceC5122Z = interfaceC5122Z8;
            }
            InterfaceC5045f interfaceC5045f = (InterfaceC5045f) obj;
            C1386i c1386i6 = c1386i;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q2, false, -1224400529, interfaceC5122Z) | c5155q2.m8520g(c5132e0) | c5155q2.m8520g(interfaceC5122Z7) | (i16 == 1048576) | c5155q2.m8520g(interfaceC5122Z2);
            Object m8497O10 = c5155q2.m8497O();
            if (m16445I2 || m8497O10 == obj2) {
                InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z2;
                interfaceC5122Z3 = interfaceC5122Z7;
                C4787l c4787l = new C4787l(interfaceC5042c, interfaceC5122Z, c5132e0, interfaceC5122Z3, interfaceC5122Z9, 8);
                interfaceC5122Z4 = interfaceC5122Z9;
                c5155q2.m8525i0(c4787l);
                m8497O10 = c4787l;
            } else {
                interfaceC5122Z4 = interfaceC5122Z2;
                interfaceC5122Z3 = interfaceC5122Z7;
            }
            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) m8497O10;
            boolean m16445I3 = AbstractC10303E.m16445I(c5155q2, false, -1746271574, interfaceC5122Z4) | (i14 == 4) | (i15 == 32);
            Object m8497O11 = c5155q2.m8497O();
            if (m16445I3 || m8497O11 == obj2) {
                m8497O11 = new InterfaceC5045f() { // from class: l5.e
                    @Override // p186V6.InterfaceC5045f
                    /* renamed from: e */
                    public final Object mo360e(Object obj3, Object obj4, Object obj5) {
                        long longValue = ((Long) obj4).longValue();
                        long longValue2 = ((Long) obj5).longValue();
                        AbstractC5444k.m9028h((String) obj3, "<unused var>");
                        if (longValue > 0) {
                            interfaceC5122Z4.setValue(null);
                        }
                        if (longValue2 > 30000) {
                            C9181U7.this.f38641c.m15212k(c9132p2, 1, AbstractC3487a.m6300D(longValue / longValue2, 0.0f, 1.0f), false);
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(m8497O11);
            }
            InterfaceC5045f interfaceC5045f2 = (InterfaceC5045f) m8497O11;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1633490746);
            boolean z13 = (i14 == 4) | (i15 == 32);
            Object m8497O12 = c5155q2.m8497O();
            if (z13 || m8497O12 == obj2) {
                m8497O12 = new C9870f(c9181u7, c9132p2, 0);
                c5155q2.m8525i0(m8497O12);
            }
            InterfaceC5045f interfaceC5045f3 = (InterfaceC5045f) m8497O12;
            boolean m16445I4 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z5);
            Object m8497O13 = c5155q2.m8497O();
            if (m16445I4 || m8497O13 == obj2) {
                m8497O13 = new C7993U6(16, interfaceC5122Z5);
                c5155q2.m8525i0(m8497O13);
            }
            c5155q2.m8536q(false);
            int i17 = StreamItem.$stable;
            InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z3;
            C1388j c1388j3 = c1388j;
            Context context3 = context;
            InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z4;
            AbstractC8276x5.m13819a(streamItem, false, null, null, list, c1157z, null, null, null, null, m15591b, m15594e, c9132p2.f38363n, str3, c9132p2.f38350a, m11954W, "models", false, "1", false, interfaceC5040a2, null, null, interfaceC5045f, interfaceC5044e, fillElement, interfaceC5040a, m8391f, interfaceC5045f2, null, interfaceC5045f3, null, (InterfaceC5042c) m8497O13, null, false, null, false, false, z8, 0L, null, null, 0, null, null, null, false, false, z11, null, false, null, null, null, null, null, c5155q, 1769472 | i17 | ((i12 >> 6) & 14) | (i17 << 12), 102236160, ((i12 << 3) & 3670016) | 196608, (234881024 & (i12 << 12)) | 14180352, 0, 3072, 543818638, 29228821);
            c5155q2 = c5155q;
            if (!((Boolean) AbstractC10303E.m16465s(c5155q2, false, -1648766955, interfaceC5122Z5)).booleanValue() && !AbstractC7049p.m12354c1(str)) {
                AbstractC7585p.m13184c(AbstractC9778V1.m15960v(context3, str, null, null), null, fillElement, null, C1029i.f3680b, c5155q2, 1573296, 4024);
            }
            c5155q2.m8536q(false);
            String str4 = (String) interfaceC5122Z11.getValue();
            c5155q2.m8506Y(-1648756330);
            if (str4 == null) {
                z10 = true;
            } else {
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(c6076b.mo590a(c7735n, C7723b.f31603q), C10548x.m17061c(0.82f, j8), c2792a), 20, 16);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
                int i18 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j3);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q2, m591a);
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i18))) {
                    AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i4);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
                AbstractC4237E3.m7395b(str4, null, C10548x.f44717e, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 384, 1572864, 65018);
                C3617M c3617m = AbstractC9820Z7.f41710i;
                long j9 = c9180u6.f38620a;
                c5155q.m8506Y(-1224400529);
                boolean m8520g5 = c5155q.m8520g(interfaceC5122Z11) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8520g(interfaceC5122Z10) | (i16 == 1048576) | c5155q.m8520g(c5130d0);
                Object m8497O14 = c5155q.m8497O();
                if (m8520g5 || m8497O14 == obj2) {
                    C2409e3 c2409e3 = new C2409e3(interfaceC5042c, interfaceC5122Z11, interfaceC5122Z5, interfaceC5122Z10, c5130d0, 9);
                    c5155q.m8525i0(c2409e3);
                    m8497O14 = c2409e3;
                }
                c5155q.m8536q(false);
                AbstractC4237E3.m7395b("RETRY VIDEO", AbstractC6075a.m10198i(AbstractC6065a.m10179e(c7735n, false, null, null, (InterfaceC5040a) m8497O14, 7), 14, 10), j9, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 1572864, 65528);
                c5155q2 = c5155q;
                z10 = true;
                c5155q2.m8536q(true);
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(z10);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7930N5(c9181u7, c9132p2, streamItem, str, z8, interfaceC5040a, interfaceC5042c, i8);
        }
    }

    /* renamed from: e */
    public static final void m11961e(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, String str, long j8) {
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
            return;
        }
        if (j8 < 0) {
            j8 = 0;
        }
        c5132e0.m8392g(j8);
        if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
            interfaceC5122Z3.setValue(str);
            return;
        }
        Boolean bool = Boolean.TRUE;
        interfaceC5122Z2.setValue(bool);
        if (((Boolean) interfaceC5042c.mo350c(bool)).booleanValue()) {
            interfaceC5122Z.setValue(bool);
        } else {
            interfaceC5122Z3.setValue(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x04b2, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r13.m8497O(), java.lang.Integer.valueOf(r7)) == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x087e, code lost:
    
        if (r4 == r48) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02df, code lost:
    
        if (r7 == r0) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x08da  */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11962f(C9181U7 c9181u7, C9132P2 c9132p2, C5155q c5155q, int i8) {
        Object m8564S;
        Object obj;
        Object c10032x;
        Integer num;
        InterfaceC5122Z interfaceC5122Z;
        char c6;
        char c8;
        C5130d0 c5130d0;
        C0966e c0966e;
        int i9;
        C9180U6 c9180u6;
        InterfaceC5122Z interfaceC5122Z2;
        Activity activity;
        InterfaceC5122Z interfaceC5122Z3;
        C5130d0 c5130d02;
        C5130d0 c5130d03;
        C5112U c5112u;
        String str;
        boolean z8;
        InterfaceC5122Z interfaceC5122Z4;
        C9181U7 c9181u72;
        InterfaceC5122Z interfaceC5122Z5;
        C5130d0 c5130d04;
        C5112U c5112u2;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        C0966e c0966e2;
        InterfaceC5122Z interfaceC5122Z8;
        boolean z9;
        Object obj3;
        ?? r12;
        Object obj4;
        InterfaceC0192F0 interfaceC0192F0;
        C1386i c1386i;
        C5112U c5112u3;
        InterfaceC5122Z interfaceC5122Z9;
        C6076b c6076b;
        long j8;
        int i10;
        C2792A c2792a;
        C1386i c1386i2;
        C9180U6 c9180u62;
        C7735n c7735n;
        C1388j c1388j;
        C9227a c9227a;
        C1386i c1386i3;
        C1386i c1386i4;
        C0966e c0966e3;
        C1386i c1386i5;
        InterfaceC5122Z interfaceC5122Z10;
        boolean z10;
        C5155q c5155q2;
        C1388j c1388j2;
        C1386i c1386i6;
        C5112U c5112u4;
        C6076b c6076b2;
        Object obj5;
        Object obj6;
        C6076b c6076b3;
        C0253r0 m10192c;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        int i11 = 3;
        c5155q4.m8509a0(-1084312790);
        int i12 = (c5155q4.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q4.m8520g(c9132p2) ? 32 : 16);
        if ((i12 & 19) == 18 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            c5155q3 = c5155q4;
        } else {
            C9227a m15592c = AbstractC9375p0.m15592c(c9132p2);
            if (m15592c == null) {
                C5154p0 m8541v = c5155q4.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9942n(c9181u7, c9132p2, i8, i11);
                    return;
                }
                return;
            }
            C9180U6 c9180u63 = (C9180U6) c5155q4.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q4.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q4.m8506Y(5004770);
            boolean m8520g = c5155q4.m8520g(context);
            Object m8497O = c5155q4.m8497O();
            C5112U c5112u5 = C5145l.f20694a;
            Object obj7 = m8497O;
            if (m8520g || m8497O == c5112u5) {
                Activity m12086g = AbstractC6773z.m12086g(context);
                c5155q4.m8525i0(m12086g);
                obj7 = m12086g;
            }
            Activity activity2 = (Activity) obj7;
            boolean m12527u = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O2 = c5155q4.m8497O();
            C5112U c5112u6 = C5112U.f20651r;
            Object obj8 = m8497O2;
            if (m12527u || m8497O2 == c5112u5) {
                List m7871M = AbstractC4759u.m7871M(c9132p2);
                List m15346n = c9181u7.f38640b.m15346n();
                ArrayList arrayList = new ArrayList();
                for (Object obj9 : m15346n) {
                    C9227a m15592c2 = AbstractC9375p0.m15592c((C9132P2) obj9);
                    if (AbstractC5444k.m9023c(m15592c2 != null ? m15592c2.m15385b() : null, m15592c.m15385b())) {
                        arrayList.add(obj9);
                    }
                }
                C5136g0 m8564S2 = AbstractC5157r.m8564S(AbstractC9375p0.m15596g(AbstractC1147p.m2317c1(m7871M, arrayList)), c5112u6);
                c5155q4.m8525i0(m8564S2);
                obj8 = m8564S2;
            }
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) obj8;
            boolean m12527u2 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O3 = c5155q4.m8497O();
            Object obj10 = m8497O3;
            if (m12527u2 || m8497O3 == c5112u5) {
                C5136g0 m8564S3 = AbstractC5157r.m8564S(AbstractC9375p0.m15591b(c9132p2), c5112u6);
                c5155q4.m8525i0(m8564S3);
                obj10 = m8564S3;
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) obj10;
            boolean m12527u3 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O4 = c5155q4.m8497O();
            Object obj11 = m8497O4;
            if (m12527u3 || m8497O4 == c5112u5) {
                C5130d0 m8562Q = AbstractC5157r.m8562Q(((List) interfaceC5122Z11.getValue()).size());
                c5155q4.m8525i0(m8562Q);
                obj11 = m8562Q;
            }
            C5130d0 c5130d05 = (C5130d0) obj11;
            boolean m12527u4 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O5 = c5155q4.m8497O();
            Object obj12 = m8497O5;
            if (m12527u4 || m8497O5 == c5112u5) {
                C5130d0 m8562Q2 = AbstractC5157r.m8562Q(0);
                c5155q4.m8525i0(m8562Q2);
                obj12 = m8562Q2;
            }
            C5130d0 c5130d06 = (C5130d0) obj12;
            boolean m12527u5 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O6 = c5155q4.m8497O();
            Object obj13 = m8497O6;
            if (m12527u5 || m8497O6 == c5112u5) {
                C5130d0 m8562Q3 = AbstractC5157r.m8562Q(50);
                c5155q4.m8525i0(m8562Q3);
                obj13 = m8562Q3;
            }
            C5130d0 c5130d07 = (C5130d0) obj13;
            boolean m12527u6 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O7 = c5155q4.m8497O();
            Object obj14 = m8497O7;
            if (m12527u6 || m8497O7 == c5112u5) {
                C5136g0 m8564S4 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u6);
                c5155q4.m8525i0(m8564S4);
                obj14 = m8564S4;
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) obj14;
            boolean m12527u7 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O8 = c5155q4.m8497O();
            Object obj15 = m8497O8;
            if (m12527u7 || m8497O8 == c5112u5) {
                C5136g0 m8564S5 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u6);
                c5155q4.m8525i0(m8564S5);
                obj15 = m8564S5;
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) obj15;
            boolean m12527u8 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O9 = c5155q4.m8497O();
            if (m12527u8 || m8497O9 == c5112u5) {
                m8564S = AbstractC5157r.m8564S(null, c5112u6);
                c5155q4.m8525i0(m8564S);
            } else {
                m8564S = m8497O9;
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m8564S;
            boolean m12527u9 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O10 = c5155q4.m8497O();
            Object obj16 = m8497O10;
            if (m12527u9 || m8497O10 == c5112u5) {
                C5130d0 m8562Q4 = AbstractC5157r.m8562Q(0);
                c5155q4.m8525i0(m8562Q4);
                obj16 = m8562Q4;
            }
            C5130d0 c5130d08 = (C5130d0) obj16;
            boolean m12527u10 = AbstractC7166j.m12527u(c5155q4, false, m15592c, 5004770);
            Object m8497O11 = c5155q4.m8497O();
            Object obj17 = m8497O11;
            if (m12527u10 || m8497O11 == c5112u5) {
                C5136g0 m8564S6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u6);
                c5155q4.m8525i0(m8564S6);
                obj17 = m8564S6;
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) obj17;
            boolean m16445I = AbstractC10303E.m16445I(c5155q4, false, 5004770, interfaceC5122Z11);
            Object m8497O12 = c5155q4.m8497O();
            if (m16445I || m8497O12 == c5112u5) {
                C7829D4 c7829d4 = new C7829D4(19, interfaceC5122Z11);
                c5155q4.m8525i0(c7829d4);
                obj = c7829d4;
            } else {
                obj = m8497O12;
            }
            c5155q4.m8536q(false);
            C0966e m2060b = AbstractC0959O.m2060b(0, (InterfaceC5040a) obj, c5155q4, 3);
            String m15385b = m15592c.m15385b();
            Integer valueOf = Integer.valueOf(c5130d06.m8389f());
            Integer m7229o = AbstractC4069E1.m7229o(c5130d08, c5155q4, -1224400529);
            boolean m8520g2 = c5155q4.m8520g(interfaceC5122Z14) | c5155q4.m8520g(interfaceC5122Z15) | ((i12 & 112) == 32) | c5155q4.m8520g(c5130d06) | c5155q4.m8520g(interfaceC5122Z12) | c5155q4.m8520g(c5130d05) | c5155q4.m8520g(interfaceC5122Z11) | c5155q4.m8520g(c5130d07) | c5155q4.m8520g(interfaceC5122Z13);
            int i13 = i12 & 14;
            boolean z11 = m8520g2 | (i13 == 4);
            Object m8497O13 = c5155q4.m8497O();
            if (z11 || m8497O13 == c5112u5) {
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z15;
                c6 = 1;
                c8 = 3;
                c5130d0 = c5130d08;
                c0966e = m2060b;
                i9 = i13;
                c9180u6 = c9180u63;
                interfaceC5122Z2 = interfaceC5122Z13;
                activity = activity2;
                interfaceC5122Z3 = interfaceC5122Z16;
                c5130d02 = c5130d07;
                c5130d03 = c5130d06;
                c5112u = c5112u5;
                str = m15385b;
                z8 = false;
                interfaceC5122Z4 = interfaceC5122Z14;
                c10032x = new C10032x(c9132p2, c9181u7, interfaceC5122Z4, interfaceC5122Z, c5130d03, interfaceC5122Z12, c5130d05, interfaceC5122Z11, c5130d02, interfaceC5122Z2, null);
                c9181u72 = c9181u7;
                interfaceC5122Z5 = interfaceC5122Z12;
                c5130d04 = c5130d05;
                c5155q4.m8525i0(c10032x);
            } else {
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z15;
                c5130d0 = c5130d08;
                c5130d04 = c5130d05;
                interfaceC5122Z5 = interfaceC5122Z12;
                c0966e = m2060b;
                c10032x = m8497O13;
                c9180u6 = c9180u63;
                i9 = i13;
                interfaceC5122Z2 = interfaceC5122Z13;
                activity = activity2;
                interfaceC5122Z3 = interfaceC5122Z16;
                c6 = 1;
                c8 = 3;
                interfaceC5122Z4 = interfaceC5122Z14;
                c5130d02 = c5130d07;
                c5130d03 = c5130d06;
                c5112u = c5112u5;
                str = m15385b;
                z8 = false;
                c9181u72 = c9181u7;
            }
            c5155q4.m8536q(z8);
            AbstractC5157r.m8588i(str, valueOf, num, (InterfaceC5044e) c10032x, c5155q4);
            c5155q4.m8506Y(-1746271574);
            C0966e c0966e4 = c0966e;
            InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z3;
            boolean m8520g3 = c5155q4.m8520g(interfaceC5122Z11) | c5155q4.m8520g(c0966e4) | c5155q4.m8520g(interfaceC5122Z17);
            Object m8497O14 = c5155q4.m8497O();
            if (m8520g3) {
                c5112u2 = c5112u;
            } else {
                c5112u2 = c5112u;
                obj2 = m8497O14;
            }
            C10041y c10041y = new C10041y(c0966e4, interfaceC5122Z11, interfaceC5122Z17, null);
            c5155q4.m8525i0(c10041y);
            obj2 = c10041y;
            c5155q4.m8536q(z8);
            AbstractC5157r.m8584g((InterfaceC5044e) obj2, c5155q4, c0966e4);
            Integer valueOf2 = Integer.valueOf(((List) interfaceC5122Z11.getValue()).size());
            Boolean bool = (Boolean) interfaceC5122Z4.getValue();
            bool.getClass();
            String str2 = (String) interfaceC5122Z.getValue();
            Boolean bool2 = (Boolean) interfaceC5122Z2.getValue();
            bool2.getClass();
            Integer valueOf3 = Integer.valueOf(c5130d02.m8389f());
            Integer valueOf4 = Integer.valueOf(c5130d03.m8389f());
            Object[] objArr = new Object[7];
            objArr[0] = c0966e4;
            objArr[c6] = valueOf2;
            objArr[2] = bool;
            objArr[c8] = str2;
            objArr[4] = bool2;
            objArr[5] = valueOf3;
            objArr[6] = valueOf4;
            c5155q4.m8506Y(-1224400529);
            boolean m8520g4 = c5155q4.m8520g(interfaceC5122Z) | c5155q4.m8520g(c0966e4) | c5155q4.m8520g(interfaceC5122Z11) | c5155q4.m8520g(interfaceC5122Z2) | c5155q4.m8520g(interfaceC5122Z4) | c5155q4.m8520g(c5130d02) | c5155q4.m8520g(c5130d03);
            Object m8497O15 = c5155q4.m8497O();
            if (m8520g4 || m8497O15 == c5112u2) {
                interfaceC5122Z6 = interfaceC5122Z4;
                interfaceC5122Z7 = interfaceC5122Z;
                m8497O15 = new C9588A(interfaceC5122Z7, c0966e4, interfaceC5122Z11, interfaceC5122Z2, interfaceC5122Z6, c5130d02, c5130d03, null);
                c0966e2 = c0966e4;
                interfaceC5122Z8 = interfaceC5122Z11;
                c5155q4.m8525i0(m8497O15);
            } else {
                interfaceC5122Z6 = interfaceC5122Z4;
                interfaceC5122Z7 = interfaceC5122Z;
                c0966e2 = c0966e4;
                interfaceC5122Z8 = interfaceC5122Z11;
            }
            c5155q4.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O15, c5155q4);
            Boolean valueOf5 = Boolean.valueOf(((Boolean) interfaceC5122Z17.getValue()).booleanValue());
            c5155q4.m8506Y(-1633490746);
            Activity activity3 = activity;
            boolean m8524i = c5155q4.m8524i(activity3) | c5155q4.m8520g(interfaceC5122Z17);
            Object m8497O16 = c5155q4.m8497O();
            Object obj18 = m8497O16;
            if (m8524i || m8497O16 == c5112u2) {
                C9597B c9597b = new C9597B(activity3, interfaceC5122Z17, null);
                c5155q4.m8525i0(c9597b);
                obj18 = c9597b;
            }
            c5155q4.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) obj18, c5155q4, valueOf5);
            String m15385b2 = m15592c.m15385b();
            c5155q4.m8506Y(-1633490746);
            int i14 = i9;
            boolean m8524i2 = c5155q4.m8524i(activity3) | (i14 == 4);
            Object m8497O17 = c5155q4.m8497O();
            if (m8524i2 || m8497O17 == c5112u2) {
                z9 = false;
                C9960p c9960p = new C9960p(activity3, c9181u72, false ? 1 : 0);
                c5155q4.m8525i0(c9960p);
                obj3 = c9960p;
            } else {
                z9 = false;
                obj3 = m8497O17;
            }
            c5155q4.m8536q(z9);
            AbstractC5157r.m8576c(m15385b2, (InterfaceC5042c) obj3, c5155q4);
            c5155q4.m8506Y(-1633490746);
            boolean m8520g5 = c5155q4.m8520g(interfaceC5122Z17) | (i14 == 4);
            Object m8497O18 = c5155q4.m8497O();
            if (m8520g5 || m8497O18 == c5112u2) {
                r12 = 0;
                C9969q c9969q = new C9969q(c9181u72, interfaceC5122Z17, false ? 1 : 0);
                c5155q4.m8525i0(c9969q);
                obj4 = c9969q;
            } else {
                r12 = 0;
                obj4 = m8497O18;
            }
            c5155q4.m8536q(r12);
            AbstractC3489c.m6447a(r12, (InterfaceC5040a) obj4, c5155q4, r12, 1);
            C7735n c7735n2 = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            long j9 = C10548x.f44714b;
            C2792A c2792a2 = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, j9, c2792a2);
            c5155q4.m8506Y(1652594736);
            if (((Boolean) interfaceC5122Z17.getValue()).booleanValue()) {
                interfaceC0192F0 = new C0195H();
            } else {
                WeakHashMap weakHashMap = C0194G0.f664w;
                interfaceC0192F0 = C0222c.m557f(c5155q4).f675k;
            }
            c5155q4.m8536q(false);
            InterfaceC7738q m493a = AbstractC0200J0.m493a(m10176b, interfaceC0192F0);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i15 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n = c5155q4.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m493a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j3 = C1390k.f4891b;
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c5155q4.m8532m(c1388j3);
            } else {
                c5155q4.m8531l0();
            }
            C1386i c1386i7 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i7, c5155q4, m587e);
            C1386i c1386i8 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i8, c5155q4, m8533n);
            C1386i c1386i9 = C1390k.f4896g;
            if (c5155q4.f20739O) {
                c1386i = c1386i7;
            } else {
                c1386i = c1386i7;
            }
            AbstractC10303E.m16437A(i15, c5155q4, i15, c1386i9);
            C1386i c1386i10 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i10, c5155q4, m13360c);
            C6076b c6076b4 = C6076b.f24403a;
            c5155q4.m8506Y(389146691);
            if (((List) interfaceC5122Z8.getValue()).isEmpty()) {
                c5112u3 = c5112u2;
                interfaceC5122Z9 = interfaceC5122Z8;
                c6076b = c6076b4;
                j8 = j9;
                i10 = i14;
                c2792a = c2792a2;
                c1386i2 = c1386i8;
                c9180u62 = c9180u6;
                c7735n = c7735n2;
                c1388j = c1388j3;
                c9227a = m15592c;
                c1386i3 = c1386i;
                c1386i4 = c1386i10;
                c0966e3 = c0966e2;
                c1386i5 = c1386i9;
                interfaceC5122Z10 = interfaceC5122Z17;
            } else {
                if (((Boolean) interfaceC5122Z17.getValue()).booleanValue()) {
                    float f8 = 0;
                    m10192c = new C0253r0(f8, f8, f8, f8);
                    c6076b3 = c6076b4;
                } else {
                    c6076b3 = c6076b4;
                    m10192c = AbstractC6075a.m10192c(0.0f, 62, 0.0f, 8, 5);
                }
                c5155q4.m8506Y(5004770);
                boolean m8520g6 = c5155q4.m8520g(interfaceC5122Z8);
                Object m8497O19 = c5155q4.m8497O();
                Object obj19 = m8497O19;
                if (m8520g6 || m8497O19 == c5112u2) {
                    C7993U6 c7993u6 = new C7993U6(19, interfaceC5122Z8);
                    c5155q4.m8525i0(c7993u6);
                    obj19 = c7993u6;
                }
                c5155q4.m8536q(false);
                C5112U c5112u7 = c5112u2;
                C0966e c0966e5 = c0966e2;
                c9180u62 = c9180u6;
                c6076b = c6076b3;
                c7735n = c7735n2;
                c1388j = c1388j3;
                c9227a = m15592c;
                c1386i3 = c1386i;
                c1386i4 = c1386i10;
                c1386i2 = c1386i8;
                c5112u3 = c5112u7;
                j8 = j9;
                interfaceC5122Z9 = interfaceC5122Z8;
                c2792a = c2792a2;
                i10 = i14;
                c1386i5 = c1386i9;
                interfaceC5122Z10 = interfaceC5122Z17;
                AbstractC12295c.m19528e(c0966e5, fillElement, m10192c, null, 1, 0.0f, null, null, false, (InterfaceC5042c) obj19, null, null, AbstractC6929b.m12224b(1118445403, new C5991j0(c9181u72, c0966e2, interfaceC5122Z17, interfaceC5122Z8), c5155q4), c5155q4, 24624);
                c0966e3 = c0966e5;
            }
            boolean booleanValue = ((Boolean) AbstractC10303E.m16465s(c5155q4, false, 389171202, interfaceC5122Z10)).booleanValue();
            C5155q c5155q5 = c5155q4;
            if (!booleanValue) {
                C7735n c7735n3 = c7735n;
                C6076b c6076b5 = c6076b;
                long j10 = j8;
                C2792A c2792a3 = c2792a;
                float f9 = 10;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6079e.m10214e(c6076b5.mo590a(c7735n3, C7723b.f31600n), 1.0f), C10548x.m17061c(0.9f, j10), c2792a3), f9, 8);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q4, 48);
                int i16 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, m10198i);
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c1388j2 = c1388j;
                    c5155q4.m8532m(c1388j2);
                } else {
                    c1388j2 = c1388j;
                    c5155q4.m8531l0();
                }
                C1386i c1386i11 = c1386i3;
                AbstractC5157r.m8579d0(c1386i11, c5155q4, m589b);
                C1386i c1386i12 = c1386i2;
                AbstractC5157r.m8579d0(c1386i12, c5155q4, m8533n2);
                if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i16))) {
                    c1386i6 = c1386i5;
                    AbstractC10303E.m16437A(i16, c5155q4, i16, c1386i6);
                } else {
                    c1386i6 = c1386i5;
                }
                C1386i c1386i13 = c1386i4;
                AbstractC5157r.m8579d0(c1386i13, c5155q4, m13360c2);
                C11428g m9601u = AbstractC5779a.m9601u();
                c5155q4.m8506Y(5004770);
                boolean z12 = i10 == 4;
                Object m8497O20 = c5155q4.m8497O();
                if (z12) {
                    c5112u4 = c5112u3;
                } else {
                    c5112u4 = c5112u3;
                    if (m8497O20 != c5112u4) {
                        c6076b2 = c6076b5;
                        obj5 = m8497O20;
                        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj5;
                        c5155q4.m8536q(false);
                        C1386i c1386i14 = c1386i6;
                        C5112U c5112u8 = c5112u4;
                        C1388j c1388j4 = c1388j2;
                        AbstractC9778V1.m15954p(m9601u, "Back", interfaceC5040a, null, 0L, c5155q4, 48, 24);
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), f9, 0.0f, 2);
                        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q4, 0);
                        int i17 = c5155q4.f20740P;
                        InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, m10199j);
                        c5155q4.m8513c0();
                        if (c5155q4.f20739O) {
                            c5155q4.m8532m(c1388j4);
                        } else {
                            c5155q4.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i11, c5155q4, m591a);
                        AbstractC5157r.m8579d0(c1386i12, c5155q4, m8533n3);
                        if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i17))) {
                            AbstractC10303E.m16437A(i17, c5155q4, i17, c1386i14);
                        }
                        AbstractC5157r.m8579d0(c1386i13, c5155q4, m13360c3);
                        String str3 = (String) interfaceC5122Z5.getValue();
                        C3617M c3617m = AbstractC9820Z7.f41707f;
                        long j11 = C10548x.f44717e;
                        C6076b c6076b6 = c6076b2;
                        AbstractC4237E3.m7395b(str3, null, j11, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q, 384, 1575984, 55290);
                        String upperCase = AbstractC9375p0.m15595f(c9227a.f38887a).toUpperCase(Locale.ROOT);
                        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                        String concat = "SWIPE POSTS  //  ".concat(upperCase);
                        C3617M c3617m2 = AbstractC9820Z7.f41710i;
                        C9180U6 c9180u64 = c9180u62;
                        AbstractC4237E3.m7395b(concat, null, c9180u64.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 0, 1572864, 65530);
                        c5155q.m8536q(true);
                        AbstractC4237E3.m7395b(((List) interfaceC5122Z9.getValue()).isEmpty() ? "0" : (c0966e3.m2050j() + 1) + " / " + Math.max(c5130d04.m8389f(), ((List) interfaceC5122Z9.getValue()).size()), null, C10548x.m17061c(0.72f, j11), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 384, 1572864, 65530);
                        C5155q c5155q6 = c5155q;
                        c5155q6.m8536q(true);
                        boolean booleanValue2 = ((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                        C7730i c7730i = C7723b.f31606t;
                        if (booleanValue2) {
                            c5155q6.m8506Y(-819521900);
                            AbstractC4237E3.m7395b("LOADING MORE POSTS", AbstractC6075a.m10198i(AbstractC6065a.m10176b(c6076b6.mo590a(c7735n3, c7730i), C10548x.m17061c(0.82f, j10), c2792a3), 12, 7), c9180u64.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 6, 1572864, 65528);
                            C5155q c5155q7 = c5155q;
                            c5155q7.m8536q(false);
                            c5155q5 = c5155q7;
                        } else {
                            if (((String) interfaceC5122Z7.getValue()) != null) {
                                c5155q6.m8506Y(-819203840);
                                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(c6076b6.mo590a(c7735n3, c7730i), C10548x.m17061c(0.86f, j10), c2792a3);
                                c5155q6.m8506Y(5004770);
                                C5130d0 c5130d09 = c5130d0;
                                boolean m8520g7 = c5155q6.m8520g(c5130d09);
                                Object m8497O21 = c5155q6.m8497O();
                                if (!m8520g7) {
                                    obj6 = m8497O21;
                                }
                                C5273I1 c5273i1 = new C5273I1(c5130d09, 6);
                                c5155q6.m8525i0(c5273i1);
                                obj6 = c5273i1;
                                c5155q6.m8536q(false);
                                AbstractC4237E3.m7395b("RETRY OLDER POSTS", AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b2, false, null, null, (InterfaceC5040a) obj6, 7), 14, 9), c9180u64.f38622c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 6, 1572864, 65528);
                                C5155q c5155q8 = c5155q;
                                z10 = false;
                                c5155q8.m8536q(false);
                                c5155q2 = c5155q8;
                            } else {
                                z10 = false;
                                c5155q6.m8506Y(-818895886);
                                c5155q6.m8536q(false);
                                c5155q2 = c5155q6;
                            }
                            c5155q2.m8536q(z10);
                            c5155q2.m8536q(true);
                            c5155q3 = c5155q2;
                        }
                    }
                }
                c6076b2 = c6076b5;
                C9897i c9897i = new C9897i(1, c9181u7);
                c5155q4.m8525i0(c9897i);
                obj5 = c9897i;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj5;
                c5155q4.m8536q(false);
                C1386i c1386i142 = c1386i6;
                C5112U c5112u82 = c5112u4;
                C1388j c1388j42 = c1388j2;
                AbstractC9778V1.m15954p(m9601u, "Back", interfaceC5040a2, null, 0L, c5155q4, 48, 24);
                if (1.0f > 0.0d) {
                }
            }
            z10 = false;
            c5155q2 = c5155q5;
            c5155q2.m8536q(z10);
            c5155q2.m8536q(true);
            c5155q3 = c5155q2;
        }
        C5154p0 m8541v2 = c5155q3.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9942n(c9181u7, c9132p2, i8, 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x021e  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11963g(C9132P2 c9132p2, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        String str;
        long j8;
        long j9;
        String m16467u;
        long j10;
        String m16467u2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-176436226);
        int i9 = i8 | (c5155q2.m8520g(c9132p2) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            String m15593d = AbstractC9375p0.m15593d(c9132p2);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10193d = AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n, 1.0f), 1.0f);
            long j11 = c9180u6.f38628i;
            long j12 = c9180u6.f38620a;
            if (z8) {
                j9 = j12;
                str = m15593d;
                j8 = j9;
            } else {
                str = m15593d;
                j8 = c9180u6.f38629j;
                j9 = j12;
            }
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC9778V1.m15959u(m10193d, c9180u6, j8, j11, z8, 16), false, null, new C3220h(0), interfaceC5040a, 3);
            c5155q2.m8506Y(-1633490746);
            int i10 = i9 & 14;
            String str2 = str;
            boolean m8520g = (i10 == 4) | c5155q2.m8520g(str2);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C6554s(c9132p2, 20, str2);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m5612a);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC9778V1.m15939a(c9132p2, AbstractC6079e.f24408c, 0, 0, false, 0, 0, null, null, c5155q2, i10 | 28080, 480);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), 6);
            long j13 = C10548x.f44714b;
            long m17061c = C10548x.m17061c(0.72f, j13);
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m10197h, m17061c, c2792a);
            float f8 = 7;
            float f9 = 4;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m10176b, f8, f9);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            if (str2.equals("Videos")) {
                m16467u2 = "▶";
            } else {
                boolean equals = str2.equals("Mixed");
                int i13 = c9132p2.f38357h;
                if (equals) {
                    m16467u2 = AbstractC10303E.m16467u(i13, "▣ ");
                } else {
                    m16467u = i13 > 1 ? AbstractC10303E.m16467u(i13, "▣ ") : "●";
                    j10 = j9;
                    C3617M c3617m = AbstractC9820Z7.f41710i;
                    long j14 = j10;
                    AbstractC4237E3.m7395b(m16467u, null, C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 384, 1572864, 65530);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    c5155q2.m8506Y(-1556381295);
                    if (z8) {
                        AbstractC4237E3.m7395b("SELECTED", AbstractC6075a.m10198i(AbstractC6065a.m10176b(c6076b.mo590a(c7735n, C7723b.f31605s), j14, c2792a), f8, f9), j13, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 390, 1572864, 65528);
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(false);
                    c5155q2.m8536q(true);
                }
            }
            m16467u = m16467u2;
            j10 = j9;
            C3617M c3617m2 = AbstractC9820Z7.f41710i;
            long j142 = j10;
            AbstractC4237E3.m7395b(m16467u, null, C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 384, 1572864, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-1556381295);
            if (z8) {
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3953t0(c9132p2, z8, interfaceC5040a, i8, 4);
        }
    }

    /* renamed from: h */
    public static final void m11964h(C9132P2 c9132p2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i8, int i9, C5155q c5155q, int i10) {
        String str8;
        c5155q.m8509a0(594409863);
        int i11 = i10 | (c5155q.m8520g(c9132p2) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8520g(str2) ? 256 : 128) | (c5155q.m8520g(str3) ? 2048 : 1024) | (c5155q.m8520g(str4) ? 16384 : 8192) | (c5155q.m8520g(str5) ? 131072 : 65536) | (c5155q.m8520g(str6) ? 1048576 : 524288) | (c5155q.m8520g(str7) ? 8388608 : 4194304) | (c5155q.m8516e(i8) ? 67108864 : 33554432) | (c5155q.m8516e(i9) ? 536870912 : 268435456);
        if ((306783379 & i11) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            String str9 = AbstractC7049p.m12354c1(str3) ? str : str3;
            if (AbstractC7049p.m12354c1(str9)) {
                str9 = str2;
            }
            c5155q.m8506Y(-1224400529);
            boolean m8520g = ((i11 & 14) == 4) | c5155q.m8520g(str9) | ((i11 & 112) == 32) | ((i11 & 896) == 256);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                str8 = str9;
                m8497O = C9132P2.m15267a(c9132p2, null, null, null, 0, 0, AbstractC7049p.m12354c1(str) ? str9 : str, AbstractC7049p.m12354c1(str2) ? c9132p2.f38362m : str2, null, null, null, null, null, 0, null, null, 16771071);
                c5155q.m8525i0(m8497O);
            } else {
                str8 = str9;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19524a(AbstractC9778V1.m15959u(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), c9180u6, 0L, 0L, false, 30), null, false, AbstractC6929b.m12224b(105277917, new C9624E(str2, str8, c9132p2, str7, c9180u6, str4, (C9132P2) m8497O, str5, i8, i9, str6), c5155q), c5155q, 3072, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9987s(c9132p2, str, str2, str3, str4, str5, str6, str7, i8, i9, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.lang.Object] */
    /* renamed from: i */
    public static final void m11965i(final C9181U7 c9181u7, C9132P2 c9132p2, C5155q c5155q, int i8) {
        Object m8564S;
        Object c9633f;
        char c6;
        int i9;
        C5112U c5112u;
        C5130d0 c5130d0;
        Integer num;
        InterfaceC5122Z interfaceC5122Z;
        C9227a c9227a;
        Integer num2;
        C9180U6 c9180u6;
        Context context;
        InterfaceC5122Z interfaceC5122Z2;
        String str;
        C5130d0 c5130d02;
        InterfaceC5122Z interfaceC5122Z3;
        C5130d0 c5130d03;
        final InterfaceC5122Z interfaceC5122Z4;
        C9132P2 c9132p22;
        InterfaceC5122Z interfaceC5122Z5;
        final C5130d0 c5130d04;
        InterfaceC5122Z interfaceC5122Z6;
        C5155q c5155q2;
        C9132P2 c9132p23;
        char c8;
        float f8;
        C0488K c0488k;
        int i10;
        InterfaceC5122Z interfaceC5122Z7;
        C0488K c0488k2;
        C0495c c0495c;
        C9181U7 c9181u72;
        int i11 = 1;
        c5155q.m8509a0(-1387502450);
        int i12 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8520g(c9132p2) ? 32 : 16);
        if ((i12 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
        } else {
            C9227a m15592c = AbstractC9375p0.m15592c(c9132p2);
            if (m15592c == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9942n(c9181u7, c9132p2, i8, i11);
                    return;
                }
                return;
            }
            C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            String m15385b = m15592c.m15385b();
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(m15385b);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            C5112U c5112u3 = C5112U.f20651r;
            Object obj = m8497O;
            if (m8520g || m8497O == c5112u2) {
                List m7871M = AbstractC4759u.m7871M(c9132p2);
                List m15346n = c9181u7.f38640b.m15346n();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : m15346n) {
                    C9227a m15592c2 = AbstractC9375p0.m15592c((C9132P2) obj2);
                    if (AbstractC5444k.m9023c(m15592c2 != null ? m15592c2.m15385b() : null, m15592c.m15385b())) {
                        arrayList.add(obj2);
                    }
                }
                C5136g0 m8564S2 = AbstractC5157r.m8564S(AbstractC9375p0.m15596g(AbstractC1147p.m2317c1(m7871M, arrayList)), c5112u3);
                c5155q.m8525i0(m8564S2);
                obj = m8564S2;
            }
            final InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) obj;
            boolean m12527u = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O2 = c5155q.m8497O();
            Object obj3 = m8497O2;
            if (m12527u || m8497O2 == c5112u2) {
                C5136g0 m8564S3 = AbstractC5157r.m8564S(AbstractC9375p0.m15591b(c9132p2), c5112u3);
                c5155q.m8525i0(m8564S3);
                obj3 = m8564S3;
            }
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) obj3;
            boolean m12527u2 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O3 = c5155q.m8497O();
            Object obj4 = m8497O3;
            if (m12527u2 || m8497O3 == c5112u2) {
                C5136g0 m8564S4 = AbstractC5157r.m8564S(m15592c.m15384a(), c5112u3);
                c5155q.m8525i0(m8564S4);
                obj4 = m8564S4;
            }
            final InterfaceC5122Z interfaceC5122Z10 = (InterfaceC5122Z) obj4;
            boolean m12527u3 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O4 = c5155q.m8497O();
            Object obj5 = m8497O4;
            if (m12527u3 || m8497O4 == c5112u2) {
                C5136g0 m8564S5 = AbstractC5157r.m8564S("", c5112u3);
                c5155q.m8525i0(m8564S5);
                obj5 = m8564S5;
            }
            InterfaceC5122Z interfaceC5122Z11 = (InterfaceC5122Z) obj5;
            boolean m12527u4 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O5 = c5155q.m8497O();
            Object obj6 = m8497O5;
            if (m12527u4 || m8497O5 == c5112u2) {
                C5136g0 m8564S6 = AbstractC5157r.m8564S("", c5112u3);
                c5155q.m8525i0(m8564S6);
                obj6 = m8564S6;
            }
            final InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) obj6;
            boolean m12527u5 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O6 = c5155q.m8497O();
            Object obj7 = m8497O6;
            if (m12527u5 || m8497O6 == c5112u2) {
                C5136g0 m8564S7 = AbstractC5157r.m8564S("", c5112u3);
                c5155q.m8525i0(m8564S7);
                obj7 = m8564S7;
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) obj7;
            boolean m12527u6 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O7 = c5155q.m8497O();
            Object obj8 = m8497O7;
            if (m12527u6 || m8497O7 == c5112u2) {
                C5130d0 m8562Q = AbstractC5157r.m8562Q(((List) interfaceC5122Z8.getValue()).size());
                c5155q.m8525i0(m8562Q);
                obj8 = m8562Q;
            }
            C5130d0 c5130d05 = (C5130d0) obj8;
            boolean m12527u7 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O8 = c5155q.m8497O();
            Object obj9 = m8497O8;
            if (m12527u7 || m8497O8 == c5112u2) {
                C5130d0 m8562Q2 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8562Q2);
                obj9 = m8562Q2;
            }
            C5130d0 c5130d06 = (C5130d0) obj9;
            boolean m12527u8 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O9 = c5155q.m8497O();
            Object obj10 = m8497O9;
            if (m12527u8 || m8497O9 == c5112u2) {
                C5130d0 m8562Q3 = AbstractC5157r.m8562Q(50);
                c5155q.m8525i0(m8562Q3);
                obj10 = m8562Q3;
            }
            C5130d0 c5130d07 = (C5130d0) obj10;
            boolean m12527u9 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O10 = c5155q.m8497O();
            Object obj11 = m8497O10;
            if (m12527u9 || m8497O10 == c5112u2) {
                C5136g0 m8564S8 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u3);
                c5155q.m8525i0(m8564S8);
                obj11 = m8564S8;
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) obj11;
            boolean m12527u10 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O11 = c5155q.m8497O();
            Object obj12 = m8497O11;
            if (m12527u10 || m8497O11 == c5112u2) {
                C5136g0 m8564S9 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u3);
                c5155q.m8525i0(m8564S9);
                obj12 = m8564S9;
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) obj12;
            boolean m12527u11 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O12 = c5155q.m8497O();
            Object obj13 = m8497O12;
            if (m12527u11 || m8497O12 == c5112u2) {
                C5136g0 m8564S10 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                c5155q.m8525i0(m8564S10);
                obj13 = m8564S10;
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) obj13;
            boolean m12527u12 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O13 = c5155q.m8497O();
            if (m12527u12 || m8497O13 == c5112u2) {
                m8564S = AbstractC5157r.m8564S(null, c5112u3);
                c5155q.m8525i0(m8564S);
            } else {
                m8564S = m8497O13;
            }
            InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8564S;
            boolean m12527u13 = AbstractC7166j.m12527u(c5155q, false, m15592c, 5004770);
            Object m8497O14 = c5155q.m8497O();
            Object obj14 = m8497O14;
            if (m12527u13 || m8497O14 == c5112u2) {
                C5130d0 m8562Q4 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8562Q4);
                obj14 = m8562Q4;
            }
            C5130d0 c5130d08 = (C5130d0) obj14;
            c5155q.m8536q(false);
            String m15385b2 = m15592c.m15385b();
            Integer valueOf = Integer.valueOf(c5130d06.m8389f());
            Integer m7229o = AbstractC4069E1.m7229o(c5130d08, c5155q, -1224400529);
            int i13 = i12 & 14;
            boolean m8520g2 = c5155q.m8520g(interfaceC5122Z14) | c5155q.m8520g(interfaceC5122Z17) | ((i12 & 112) == 32) | c5155q.m8520g(c5130d06) | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z11) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(c5130d05) | c5155q.m8520g(interfaceC5122Z8) | c5155q.m8520g(c5130d07) | c5155q.m8520g(interfaceC5122Z15) | (i13 == 4);
            Object m8497O15 = c5155q.m8497O();
            if (m8520g2 || m8497O15 == c5112u2) {
                c6 = 1;
                i9 = i13;
                c5112u = c5112u2;
                c5130d0 = c5130d08;
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z13;
                c9227a = m15592c;
                num2 = valueOf;
                c9180u6 = c9180u62;
                context = context2;
                interfaceC5122Z2 = interfaceC5122Z16;
                str = m15385b2;
                c5130d02 = c5130d07;
                interfaceC5122Z3 = interfaceC5122Z11;
                c5130d03 = c5130d05;
                c9633f = new C9633F(interfaceC5122Z14, interfaceC5122Z17, c9132p2, c5130d06, c9181u7, interfaceC5122Z9, interfaceC5122Z10, interfaceC5122Z3, interfaceC5122Z12, interfaceC5122Z, c5130d03, interfaceC5122Z8, c5130d02, interfaceC5122Z15, null);
                interfaceC5122Z4 = interfaceC5122Z14;
                c9132p22 = c9132p2;
                interfaceC5122Z5 = interfaceC5122Z15;
                c5130d04 = c5130d06;
                interfaceC5122Z6 = interfaceC5122Z17;
                c5155q2 = c5155q;
                c5155q2.m8525i0(c9633f);
            } else {
                i9 = i13;
                c9633f = m8497O15;
                interfaceC5122Z3 = interfaceC5122Z11;
                c5130d0 = c5130d08;
                num = m7229o;
                c5112u = c5112u2;
                c9227a = m15592c;
                num2 = valueOf;
                c9180u6 = c9180u62;
                context = context2;
                interfaceC5122Z2 = interfaceC5122Z16;
                str = m15385b2;
                interfaceC5122Z6 = interfaceC5122Z17;
                c6 = 1;
                c9132p22 = c9132p2;
                c5130d02 = c5130d07;
                c5130d04 = c5130d06;
                interfaceC5122Z4 = interfaceC5122Z14;
                interfaceC5122Z5 = interfaceC5122Z15;
                interfaceC5122Z = interfaceC5122Z13;
                c5130d03 = c5130d05;
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            final InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z;
            final C5130d0 c5130d09 = c5130d03;
            AbstractC5157r.m8588i(str, num2, num, (InterfaceC5044e) c9633f, c5155q2);
            Iterator it = ((List) interfaceC5122Z8.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    c9132p23 = 0;
                    break;
                }
                c9132p23 = it.next();
                C9132P2 c9132p24 = (C9132P2) c9132p23;
                if (!AbstractC7049p.m12354c1(c9132p24.f38362m) || !AbstractC7049p.m12354c1(c9132p24.f38361l)) {
                    break;
                }
            }
            C9132P2 c9132p25 = c9132p23;
            if (c9132p25 == null) {
                c9132p25 = c9132p22;
            }
            String str2 = c9132p25.f38362m;
            if (AbstractC7049p.m12354c1(str2)) {
                str2 = c9132p25.f38361l;
            }
            int i14 = (((C9402s0) c5155q2.m8530l(AbstractC9778V1.f41425c)).m15632b() ? 1 : 0) + (c3679c.m6847i() ? 6 : c3679c.m6845g() ? 5 : 3);
            C0488K m1263a = AbstractC0491N.m1263a(0, 3, c5155q2);
            if (c3679c.m6847i()) {
                f8 = 10;
                c8 = 3;
            } else {
                c8 = 3;
                f8 = 4;
            }
            Boolean bool = (Boolean) interfaceC5122Z4.getValue();
            bool.getClass();
            Integer valueOf2 = Integer.valueOf(((List) interfaceC5122Z8.getValue()).size());
            int i15 = c9132p22.f38350a;
            Integer valueOf3 = Integer.valueOf(i15);
            Integer valueOf4 = Integer.valueOf(i14);
            float f9 = f8;
            Object[] objArr = new Object[4];
            objArr[0] = bool;
            objArr[c6] = valueOf2;
            objArr[2] = valueOf3;
            objArr[c8] = valueOf4;
            c5155q2.m8506Y(-1224400529);
            boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(interfaceC5122Z2) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8516e(i15) | c5155q2.m8516e(i14) | c5155q2.m8520g(m1263a);
            Object m8497O16 = c5155q2.m8497O();
            C5112U c5112u4 = c5112u;
            if (m8520g3 || m8497O16 == c5112u4) {
                m8497O16 = new C9642G(i14, m1263a, interfaceC5122Z4, interfaceC5122Z2, interfaceC5122Z8, i15, null);
                c0488k = m1263a;
                i10 = i15;
                c5155q2.m8525i0(m8497O16);
            } else {
                i10 = i15;
                c0488k = m1263a;
            }
            final InterfaceC5122Z interfaceC5122Z19 = interfaceC5122Z3;
            c5155q2.m8536q(false);
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O16, c5155q2);
            List list = (List) interfaceC5122Z8.getValue();
            Integer valueOf5 = Integer.valueOf(i10);
            c5155q2.m8506Y(-1746271574);
            final int i16 = i10;
            final String str3 = str2;
            Context context3 = context;
            boolean m8520g4 = c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8516e(i16) | c5155q2.m8524i(context3);
            final C9132P2 c9132p26 = c9132p25;
            Object m8497O17 = c5155q2.m8497O();
            if (m8520g4 || m8497O17 == c5112u4) {
                interfaceC5122Z7 = interfaceC5122Z9;
                m8497O17 = new C9651H(interfaceC5122Z8, i16, context3, null);
                c5155q2.m8525i0(m8497O17);
            } else {
                interfaceC5122Z7 = interfaceC5122Z9;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(list, valueOf5, (InterfaceC5044e) m8497O17, c5155q2);
            Boolean bool2 = (Boolean) interfaceC5122Z5.getValue();
            bool2.getClass();
            Boolean bool3 = (Boolean) interfaceC5122Z4.getValue();
            bool3.getClass();
            String str4 = (String) interfaceC5122Z6.getValue();
            Integer valueOf6 = Integer.valueOf(c5130d02.m8389f());
            Integer valueOf7 = Integer.valueOf(c5130d04.m8389f());
            Integer valueOf8 = Integer.valueOf(((List) interfaceC5122Z8.getValue()).size());
            Integer valueOf9 = Integer.valueOf(i14);
            Object[] objArr2 = new Object[8];
            objArr2[0] = c0488k;
            objArr2[c6] = bool2;
            objArr2[2] = bool3;
            objArr2[c8] = str4;
            objArr2[4] = valueOf6;
            objArr2[5] = valueOf7;
            objArr2[6] = valueOf8;
            objArr2[7] = valueOf9;
            c5155q2.m8506Y(-1224400529);
            boolean m8520g5 = c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(c0488k) | c5155q2.m8516e(i14) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(c5130d02) | c5155q2.m8520g(c5130d04);
            Object m8497O18 = c5155q2.m8497O();
            if (m8520g5 || m8497O18 == c5112u4) {
                C0488K c0488k3 = c0488k;
                m8497O18 = new C9660I(interfaceC5122Z6, c0488k3, i14, interfaceC5122Z5, interfaceC5122Z4, c5130d02, c5130d04, null);
                c0488k2 = c0488k3;
                c5155q2.m8525i0(m8497O18);
            } else {
                c0488k2 = c0488k;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O18, c5155q2);
            C0495c c0495c2 = new C0495c(i14);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
            float f10 = 8;
            C0253r0 m10192c = AbstractC6075a.m10192c(f10, 0.0f, f10, 30, 2);
            C0230g m577h = AbstractC0240l.m577h(f9);
            C0230g m577h2 = AbstractC0240l.m577h(f9);
            c5155q2.m8506Y(-1224400529);
            final InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z7;
            boolean m8520g6 = (i9 == 4) | c5155q2.m8520g(interfaceC5122Z20) | c5155q2.m8520g(c9132p26) | c5155q2.m8520g(str3) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8520g(interfaceC5122Z12) | c5155q2.m8520g(interfaceC5122Z10);
            final C9227a c9227a2 = c9227a;
            boolean m8520g7 = m8520g6 | c5155q2.m8520g(c9227a2) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(c5130d09) | c5155q2.m8520g(interfaceC5122Z8) | c5155q2.m8520g(c9180u6) | c5155q2.m8516e(i16) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(c5130d04) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(c5130d0) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(c5130d02);
            Object m8497O19 = c5155q2.m8497O();
            if (m8520g7 || m8497O19 == c5112u4) {
                final InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z6;
                final C9180U6 c9180u63 = c9180u6;
                final C5130d0 c5130d010 = c5130d0;
                final InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z5;
                final C5130d0 c5130d011 = c5130d02;
                c0495c = c0495c2;
                m8497O19 = new InterfaceC5042c() { // from class: l5.o
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj15) {
                        int i17 = 1;
                        C0507o c0507o = (C0507o) obj15;
                        AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                        C9906j c9906j = new C9906j(2);
                        C9181U7 c9181u73 = C9181U7.this;
                        InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z20;
                        AbstractC0165m.m409u(c0507o, "creator-header", c9906j, new C6928a(new C9687L(c9181u73, interfaceC5122Z23, 0), true, -1340493668), 4);
                        C9906j c9906j2 = new C9906j(3);
                        C9132P2 c9132p27 = c9132p26;
                        C9227a c9227a3 = c9227a2;
                        InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z8;
                        AbstractC0165m.m409u(c0507o, "creator-profile", c9906j2, new C6928a(new C4998n(c9132p27, str3, c9227a3, interfaceC5122Z19, interfaceC5122Z12, interfaceC5122Z23, interfaceC5122Z10, interfaceC5122Z18, c5130d09, interfaceC5122Z24), true, 1573150163), 4);
                        C9906j c9906j3 = new C9906j(4);
                        C9180U6 c9180u64 = c9180u63;
                        AbstractC0165m.m409u(c0507o, "creator-posts-label", c9906j3, new C6928a(new C9696M(0, interfaceC5122Z24, c9180u64), true, -1998526700), 4);
                        List list2 = (List) interfaceC5122Z24.getValue();
                        C9705N c9705n = C9705N.f41005t;
                        c0507o.m1269r(list2.size(), new C7295r1(5, list2), new C8382d(new C9906j(5), 1, list2), new C6928a(new C9723P(list2, i16, c9181u73), true, 699646206));
                        boolean booleanValue = ((Boolean) interfaceC5122Z4.getValue()).booleanValue();
                        C5130d0 c5130d012 = c5130d04;
                        if (booleanValue) {
                            AbstractC0165m.m409u(c0507o, AbstractC10303E.m16467u(c5130d012.m8389f(), "creator-loading-"), new C9906j(6), new C6928a(new C9669J(0, c9180u64), true, 1032161783), 4);
                        } else {
                            InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z21;
                            if (((String) interfaceC5122Z25.getValue()) != null) {
                                AbstractC0165m.m409u(c0507o, "creator-error", new C9906j(7), new C6928a(new C9678K(c9180u64, c5130d010, interfaceC5122Z25, 0), true, 1095835680), 4);
                            } else if (((Boolean) interfaceC5122Z22.getValue()).booleanValue()) {
                                AbstractC0165m.m409u(c0507o, AbstractC10303E.m16467u(c5130d012.m8389f(), "creator-more-"), new C9906j(8), new C6928a(new C3016L(c5130d011, 18, c5130d012), true, 790201151), 4);
                            } else if (!((List) interfaceC5122Z24.getValue()).isEmpty()) {
                                AbstractC0165m.m409u(c0507o, "creator-complete", new C9906j(9), new C6928a(new C9669J(i17, c9180u64), true, 484566622), 4);
                            }
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q2 = c5155q;
                c9181u72 = c9181u7;
                c5155q2.m8525i0(m8497O19);
            } else {
                c9181u72 = c9181u7;
                c0495c = c0495c2;
            }
            c5155q2.m8536q(false);
            AbstractC4881d.m8095b(c0495c, m493a, c0488k2, m10192c, m577h2, m577h, null, false, (InterfaceC5042c) m8497O19, c5155q2, 3072, 400);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9942n(c9181u72, c9132p2, i8, 2);
        }
    }

    /* renamed from: j */
    public static final void m11966j(String str, String str2, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-196757023);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C7728g c7728g = C7723b.f31612z;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 6, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, c7728g, c5155q2, 48);
            int i10 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b(str, null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41707f, c5155q, i9 & 14, 1575984, 55290);
            AbstractC4237E3.m7395b(str2, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 6, 1572864, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(str, str2, i8, 18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1 A[SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11967k(final C9181U7 c9181u7, final int i8, C5155q c5155q, int i9) {
        Object obj;
        boolean z8;
        boolean m9023c;
        C9181U7 c9181u72;
        int i10;
        int i11 = 0;
        int i12 = 1;
        c5155q.m8509a0(1636672323);
        int i13 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16);
        if ((i13 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i10 = i8;
        } else {
            C9193W1 c9193w1 = c9181u7.f38640b;
            final C9132P2 m15345m = c9193w1.m15345m(i8);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9915k(c9181u7, i8, i9, i11);
                    return;
                }
                return;
            }
            c5155q.m8506Y(884075876);
            String str = m15345m.f38354e;
            if (AbstractC5444k.m9023c(str, "MODEL_POST")) {
                m11965i(c9181u7, m15345m, c5155q, i13 & 14);
                c5155q.m8536q(false);
                C5154p0 m8541v2 = c5155q.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new C9915k(c9181u7, i8, i9, i12);
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            final C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            final boolean m15208g = c9181u7.f38641c.m15208g(i8);
            final InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q);
            c5155q.m8506Y(5004770);
            int i14 = i13 & 112;
            boolean z9 = i14 == 32;
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (z9 || m8497O == obj2) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O);
            }
            final C5130d0 c5130d0 = (C5130d0) m8497O;
            c5155q.m8536q(false);
            int i15 = m15345m.f38357h;
            final int i16 = (((i15 < 1 ? 1 : i15) - 1) / 100) + 1;
            int m8389f = c5130d0.m8389f() * 100;
            int i17 = m8389f + 1;
            if (i15 < 1) {
                i15 = 1;
            }
            List m2332r1 = AbstractC1147p.m2332r1(new C6434f(i17, Math.min(i15, m8389f + 100), 1));
            if (((EnumC2941u) m8606z.getValue()) == EnumC2941u.f10624p) {
                m2332r1 = AbstractC1147p.m2291C0(m2332r1);
            }
            Integer valueOf = Integer.valueOf(i8);
            EnumC2941u enumC2941u = (EnumC2941u) m8606z.getValue();
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c5130d0) | c5155q.m8520g(m8606z) | c5155q.m8516e(i16);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj2) {
                m8497O2 = new C9732Q(i16, m8606z, c5130d0, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, enumC2941u, (InterfaceC5044e) m8497O2, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(m15345m.f38365p);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g2 || m8497O3 == obj2) {
                m8497O3 = AbstractC9375p0.m15592c(m15345m);
                c5155q.m8525i0(m8497O3);
            }
            final C9227a c9227a = (C9227a) m8497O3;
            c5155q.m8536q(false);
            Object m15346n = c9193w1.m15346n();
            c5155q.m8506Y(-1746271574);
            boolean m8520g3 = c5155q.m8520g(m15346n) | (i14 == 32) | c5155q.m8520g(c9227a);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g3 || m8497O4 == obj2) {
                List m15346n2 = c9193w1.m15346n();
                ArrayList arrayList = new ArrayList();
                Iterator it = m15346n2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    Iterator it2 = it;
                    C9132P2 c9132p2 = (C9132P2) next;
                    Object obj3 = obj2;
                    if (c9132p2.f38350a != i8) {
                        if (c9227a == null) {
                            m9023c = AbstractC5444k.m9023c(c9132p2.f38354e, str);
                        } else {
                            C9227a m15592c = AbstractC9375p0.m15592c(c9132p2);
                            m9023c = AbstractC5444k.m9023c(m15592c != null ? m15592c.m15385b() : null, c9227a.m15385b());
                        }
                        if (m9023c) {
                            z8 = true;
                            if (!z8) {
                                arrayList.add(next);
                            }
                            it = it2;
                            obj2 = obj3;
                        }
                    }
                    z8 = false;
                    if (!z8) {
                    }
                    it = it2;
                    obj2 = obj3;
                }
                obj = obj2;
                m8497O4 = AbstractC1147p.m2326l1(arrayList, 18);
                c5155q.m8525i0(m8497O4);
            } else {
                obj = obj2;
            }
            final List list = (List) m8497O4;
            c5155q.m8536q(false);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
            c5155q.m8506Y(-1224400529);
            boolean m8520g4 = ((i13 & 14) == 4) | c5155q.m8520g(m15345m) | (i14 == 32) | c5155q.m8522h(m15208g) | c5155q.m8520g(c9180u6) | c5155q.m8520g(c9227a) | c5155q.m8520g(m8606z) | c5155q.m8516e(i16) | c5155q.m8520g(c5130d0) | c5155q.m8524i(m2332r1) | c5155q.m8524i(list);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g4 || m8497O5 == obj) {
                final List list2 = m2332r1;
                Object obj4 = new InterfaceC5042c() { // from class: l5.l
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj5) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj5;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                        C9181U7 c9181u73 = c9181u7;
                        C9132P2 c9132p22 = C9132P2.this;
                        AbstractC0203L.m501b(interfaceC0425y, "header", new C6928a(new C9749S(c9181u73, c9132p22, 0), true, -1089066281), 2);
                        boolean z10 = m15208g;
                        C9180U6 c9180u62 = c9180u6;
                        C9227a c9227a2 = c9227a;
                        int i18 = i8;
                        AbstractC0203L.m501b(interfaceC0425y, "info", new C6928a(new C9767U(c9132p22, c9180u62, c9227a2, c9181u73, i18, z10), true, 126413262), 2);
                        if (AbstractC5444k.m9023c(c9132p22.f38354e, "HENTAI_ANIME")) {
                            AbstractC0203L.m501b(interfaceC0425y, "episode-heading", new C6928a(new C3969w1(c9132p22, m8606z, i16, c5130d0, 4, false), true, 1937065202), 2);
                            C9906j c9906j = new C9906j(1);
                            List list3 = list2;
                            interfaceC0425y.mo988c(list3.size(), new C8382d(c9906j, 2, list3), new C7295r1(9, list3, false), new C6928a(new C7210J0(list3, c9180u62, c9181u73, i18), true, -632812321));
                        }
                        List list4 = list;
                        if (!list4.isEmpty()) {
                            AbstractC0203L.m501b(interfaceC0425y, "related", new C6928a(new C3869c1(c9227a2, c9132p22, list4, c9181u73, 16), true, 545909033), 2);
                        }
                        return C0900B.f3255a;
                    }
                };
                c9181u72 = c9181u7;
                i10 = i8;
                c5155q.m8525i0(obj4);
                m8497O5 = obj4;
            } else {
                c9181u72 = c9181u7;
                i10 = i8;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(m493a, null, m10192c, null, null, null, false, (InterfaceC5042c) m8497O5, c5155q, 384, 250);
        }
        C5154p0 m8541v3 = c5155q.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C9915k(c9181u72, i10, i9, 2);
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Object, java.util.List] */
    /* renamed from: l */
    public static final void m11968l(C9181U7 c9181u7, C9132P2 c9132p2, C5155q c5155q, int i8) {
        C9132P2 c9132p22;
        C9181U7 c9181u72 = c9181u7;
        c5155q.m8509a0(-698393439);
        int i9 = (c5155q.m8520g(c9181u72) ? 4 : 2) | i8 | (c5155q.m8520g(c9132p2) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9132p22 = c9132p2;
        } else {
            c5155q.m8506Y(5004770);
            int i10 = c9132p2.f38350a;
            boolean m8516e = c5155q.m8516e(i10);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            C0900B c0900b = null;
            if (m8516e || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O2 = c5155q.m8497O();
            if (m17939u || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            boolean m17939u2 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O3 = c5155q.m8497O();
            if (m17939u2 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O3);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O3;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i10);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q, -1746271574);
            boolean m8520g = ((i9 & 112) == 32) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g || m8497O4 == obj) {
                m8497O4 = new C9822a0(c9132p2, interfaceC5122Z2, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, m7229o, (InterfaceC5044e) m8497O4, c5155q);
            C9247c c9247c = (C9247c) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1141175694);
            if (c9247c == null) {
                c9132p22 = c9132p2;
            } else {
                m11969m(c9181u72, c9132p2, c9247c.f38985a, false, c5155q, i9 & 126, 8);
                c9132p22 = c9132p2;
                c0900b = C0900B.f3255a;
            }
            c5155q.m8536q(false);
            if (c0900b == null) {
                boolean z8 = ((String) interfaceC5122Z2.getValue()) == null;
                String str = (String) interfaceC5122Z2.getValue();
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(c5130d0);
                Object m8497O5 = c5155q.m8497O();
                if (m8520g2 || m8497O5 == obj) {
                    m8497O5 = new C5273I1(c5130d0, 5);
                    c5155q.m8525i0(m8497O5);
                }
                c5155q.m8536q(false);
                c9181u72 = c9181u7;
                m11974r(c9181u72, c9132p22.f38352c, z8, str, (InterfaceC5040a) m8497O5, c5155q, i9 & 14);
            } else {
                c9181u72 = c9181u7;
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9942n(c9181u72, c9132p22, i8, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x0262, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r57.m8497O(), java.lang.Integer.valueOf(r3)) == false) goto L110;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x05df  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b0  */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean, int] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11969m(C9181U7 c9181u7, C9132P2 c9132p2, List list, boolean z8, C5155q c5155q, int i8, int i9) {
        int i10;
        boolean z9;
        Context context;
        Object m8497O;
        C5112U c5112u;
        C10207e c10207e;
        boolean z10;
        boolean m8516e;
        int size;
        boolean m8516e2;
        boolean m8516e3;
        boolean m17939u;
        InterfaceC5122Z interfaceC5122Z;
        int i11;
        boolean m17939u2;
        Object m8564S;
        boolean m17939u3;
        boolean z11;
        boolean z12;
        Object obj;
        boolean z13;
        ?? r72;
        Object obj2;
        C1386i c1386i;
        C1386i c1386i2;
        C1386i c1386i3;
        C1388j c1388j;
        C1386i c1386i4;
        C6076b c6076b;
        int i12;
        boolean m8520g;
        Object m8497O2;
        C6076b c6076b2;
        int i13;
        C1386i c1386i5;
        C1386i c1386i6;
        Context context2;
        int i14;
        C10207e c10207e2;
        C1386i c1386i7;
        int i15;
        C1386i c1386i8;
        C5112U c5112u2;
        boolean m16445I;
        boolean m16445I2;
        boolean m8520g2;
        Object m8497O3;
        boolean z14;
        boolean m16445I3;
        C5112U c5112u3;
        Object m8497O4;
        Object m8497O5;
        boolean z15;
        boolean z16;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(c9181u7, "session");
        AbstractC5444k.m9028h(c9132p2, "item");
        AbstractC5444k.m9028h(list, "pages");
        c5155q.m8509a0(625585993);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(c9132p2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(list) ? 256 : 128;
        }
        int i16 = i9 & 8;
        if (i16 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            z9 = z8;
            i10 |= c5155q.m8522h(z9) ? 2048 : 1024;
            if ((i10 & 1171) == 1170 || !c5155q.m8487E()) {
                boolean z17 = i16 == 0 ? false : z9;
                C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
                C9402s0 c9402s0 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
                context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                m8497O = c5155q.m8497O();
                c5112u = C5145l.f20694a;
                Object obj3 = m8497O;
                if (m8497O == c5112u) {
                    obj3 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                c10207e = ((C5171y) obj3).f20858m;
                z10 = z17;
                c5155q.m8506Y(5004770);
                int i17 = c9132p2.f38350a;
                m8516e = c5155q.m8516e(i17);
                Object m8497O6 = c5155q.m8497O();
                C5112U c5112u4 = C5112U.f20651r;
                Object obj4 = m8497O6;
                if (!m8516e || m8497O6 == c5112u) {
                    C5136g0 m8564S2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u4);
                    c5155q.m8525i0(m8564S2);
                    obj4 = m8564S2;
                }
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj4;
                c5155q.m8536q(false);
                size = list.size();
                if (size < 1) {
                    size = 1;
                }
                c5155q.m8506Y(-1633490746);
                m8516e2 = c5155q.m8516e(i17) | c5155q.m8520g(list);
                Object m8497O7 = c5155q.m8497O();
                Object obj5 = m8497O7;
                if (!m8516e2 || m8497O7 == c5112u) {
                    C9295g7 c9295g7 = (C9295g7) c9181u7.f38641c.f37998f.get(Integer.valueOf(i17));
                    Integer valueOf = Integer.valueOf(AbstractC9053G4.m15193x(null, c9295g7 == null ? c9295g7.f39193b : 0.0f, size));
                    c5155q.m8525i0(valueOf);
                    obj5 = valueOf;
                }
                int intValue = ((Number) obj5).intValue();
                c5155q.m8536q(false);
                c5155q.m8506Y(5004770);
                m8516e3 = c5155q.m8516e(i17);
                Object m8497O8 = c5155q.m8497O();
                Object obj6 = m8497O8;
                if (!m8516e3 || m8497O8 == c5112u) {
                    C5130d0 m8562Q = AbstractC5157r.m8562Q(intValue);
                    c5155q.m8525i0(m8562Q);
                    obj6 = m8562Q;
                }
                C5130d0 c5130d0 = (C5130d0) obj6;
                m17939u = AbstractC10980c.m17939u(5004770, i17, c5155q, false);
                Object m8497O9 = c5155q.m8497O();
                Object obj7 = m8497O9;
                if (!m17939u || m8497O9 == c5112u) {
                    C5136g0 m8564S3 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u4);
                    c5155q.m8525i0(m8564S3);
                    obj7 = m8564S3;
                }
                interfaceC5122Z = (InterfaceC5122Z) obj7;
                i11 = i10;
                m17939u2 = AbstractC10980c.m17939u(-1633490746, i17, c5155q, false) | c5155q.m8520g(list);
                Object m8497O10 = c5155q.m8497O();
                if (!m17939u2 || m8497O10 == c5112u) {
                    m8564S = AbstractC5157r.m8564S(null, c5112u4);
                    c5155q.m8525i0(m8564S);
                } else {
                    m8564S = m8497O10;
                }
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8564S;
                m17939u3 = AbstractC10980c.m17939u(5004770, i17, c5155q, false);
                Object m8497O11 = c5155q.m8497O();
                Object obj8 = m8497O11;
                if (!m17939u3 || m8497O11 == c5112u) {
                    C5136g0 m8564S4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u4);
                    c5155q.m8525i0(m8564S4);
                    obj8 = m8564S4;
                }
                InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj8;
                c5155q.m8536q(false);
                Integer valueOf2 = Integer.valueOf(i17);
                c5155q.m8506Y(5004770);
                int i18 = i11 & 14;
                z11 = i18 != 4;
                Object m8497O12 = c5155q.m8497O();
                if (!z11 || m8497O12 == c5112u) {
                    z12 = false;
                    C9888h c9888h = new C9888h(false ? 1 : 0, c9181u7);
                    c5155q.m8525i0(c9888h);
                    obj = c9888h;
                } else {
                    z12 = false;
                    obj = m8497O12;
                }
                c5155q.m8536q(z12);
                AbstractC5157r.m8576c(valueOf2, (InterfaceC5042c) obj, c5155q);
                c5155q.m8506Y(5004770);
                z13 = i18 != 4;
                Object m8497O13 = c5155q.m8497O();
                if (!z13 || m8497O13 == c5112u) {
                    r72 = 0;
                    C9897i c9897i = new C9897i(false ? 1 : 0, c9181u7);
                    c5155q.m8525i0(c9897i);
                    obj2 = c9897i;
                } else {
                    r72 = 0;
                    obj2 = m8497O13;
                }
                c5155q.m8536q(r72);
                AbstractC3489c.m6447a(r72, (InterfaceC5040a) obj2, c5155q, r72, 1);
                C7735n c7735n = C7735n.f31624m;
                FillElement fillElement = AbstractC6079e.f24408c;
                long j8 = C10548x.f44714b;
                C2792A c2792a = AbstractC10513V.f44630a;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, j8, c2792a);
                WeakHashMap weakHashMap = C0194G0.f664w;
                InterfaceC7738q m493a = AbstractC0200J0.m493a(m10176b, C0222c.m557f(c5155q).f675k);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                int i19 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m493a);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j2);
                }
                c1386i = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
                c1386i2 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
                c1386i3 = C1390k.f4896g;
                if (c5155q.f20739O) {
                    c1388j = c1388j2;
                } else {
                    c1388j = c1388j2;
                }
                AbstractC10303E.m16437A(i19, c5155q, i19, c1386i3);
                c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
                c6076b = C6076b.f24403a;
                c5155q.m8504W(-2030972680, c5155q.m8489G(Integer.valueOf(i17), list));
                C5257D0 c5257d0 = C5257D0.f21180a;
                C1329g m8767o = C5257D0.m8767o("https://hentaifox.com/");
                EnumC8999A4 m15634d = c9402s0.m15634d();
                boolean m15635e = c9402s0.m15635e();
                Integer num = (Integer) interfaceC5122Z3.getValue();
                c5155q.m8506Y(-1224400529);
                i12 = i11 & 112;
                m8520g = (i12 != 32) | (i18 != 4) | c5155q.m8520g(c5130d0) | c5155q.m8516e(size);
                m8497O2 = c5155q.m8497O();
                if (!m8520g || m8497O2 == c5112u) {
                    c6076b2 = c6076b;
                    i13 = i12;
                    c1386i5 = c1386i3;
                    c1386i6 = c1386i;
                    int i20 = size;
                    context2 = context;
                    i14 = i11;
                    c10207e2 = c10207e;
                    c1386i7 = c1386i2;
                    i15 = -1633490746;
                    c1386i8 = c1386i4;
                    c5112u2 = c5112u;
                    C2377c c2377c = new C2377c(c9181u7, c9132p2, i20, c5130d0, 8);
                    c5155q.m8525i0(c2377c);
                    m8497O2 = c2377c;
                } else {
                    c6076b2 = c6076b;
                    i13 = i12;
                    c1386i5 = c1386i3;
                    c1386i6 = c1386i;
                    context2 = context;
                    i14 = i11;
                    c10207e2 = c10207e;
                    c1386i7 = c1386i2;
                    i15 = -1633490746;
                    c1386i8 = c1386i4;
                    c5112u2 = c5112u;
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O2;
                m16445I = AbstractC10303E.m16445I(c5155q, false, i15, interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z);
                Object m8497O14 = c5155q.m8497O();
                Object obj9 = m8497O14;
                if (!m16445I || m8497O14 == c5112u2) {
                    C6022z c6022z = new C6022z(interfaceC5122Z4, interfaceC5122Z, 16);
                    c5155q.m8525i0(c6022z);
                    obj9 = c6022z;
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) obj9;
                m16445I2 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z);
                Object m8497O15 = c5155q.m8497O();
                Object obj10 = m8497O15;
                if (!m16445I2 || m8497O15 == c5112u2) {
                    C7829D4 c7829d4 = new C7829D4(16, interfaceC5122Z);
                    c5155q.m8525i0(c7829d4);
                    obj10 = c7829d4;
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj10;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1224400529);
                m8520g2 = c5155q.m8520g(interfaceC5122Z2) | ((i14 & 7168) != 2048) | c5155q.m8524i(c10207e2) | (i13 != 32) | c5155q.m8524i(context2);
                m8497O3 = c5155q.m8497O();
                if (!m8520g2 || m8497O3 == c5112u2) {
                    C3856Z2 c3856z2 = new C3856Z2(z10, c10207e2, interfaceC5122Z2, c9132p2, context2);
                    z14 = z10;
                    c5155q.m8525i0(c3856z2);
                    m8497O3 = c3856z2;
                } else {
                    z14 = z10;
                }
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O3;
                m16445I3 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z3);
                Object m8497O16 = c5155q.m8497O();
                Object obj11 = m8497O16;
                if (!m16445I3 || m8497O16 == c5112u2) {
                    C7829D4 c7829d42 = new C7829D4(17, interfaceC5122Z3);
                    c5155q.m8525i0(c7829d42);
                    obj11 = c7829d42;
                }
                c5155q.m8536q(false);
                c5112u3 = c5112u2;
                C1386i c1386i9 = c1386i8;
                C1386i c1386i10 = c1386i5;
                C1386i c1386i11 = c1386i6;
                C1388j c1388j3 = c1388j;
                AbstractC6577C.m11723k(list, m8767o, m15634d, intValue, m15635e, interfaceC5042c, interfaceC5040a, interfaceC5040a2, null, null, null, interfaceC5042c2, null, num, (InterfaceC5040a) obj11, c5155q, ((i14 >> 6) & 14) | 905969664, 5120);
                int i21 = 0;
                c5155q.m8536q(false);
                boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                C7730i c7730i = C7723b.f31600n;
                C6076b c6076b3 = c6076b2;
                InterfaceC7738q m13361d = AbstractC7739r.m13361d(c6076b3.mo590a(c7735n, c7730i), 3.0f);
                C11401v c11401v = AbstractC11323A.f48058a;
                C11326B0 m18587r = AbstractC11365d.m18587r(135, 0, c11401v, 2);
                c5155q.m8506Y(1849434622);
                m8497O4 = c5155q.m8497O();
                Object obj12 = m8497O4;
                if (m8497O4 == c5112u3) {
                    C9124O3 c9124o3 = new C9124O3(29);
                    c5155q.m8525i0(c9124o3);
                    obj12 = c9124o3;
                }
                c5155q.m8536q(false);
                C11328C0 c11328c0 = AbstractC11155I.f47475a;
                int i22 = 6;
                C11160N m18405a = new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) obj12, 4), m18587r), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18405a(AbstractC11155I.m18401b(AbstractC11365d.m18587r(90, 0, null, 6), 2));
                C11326B0 m18587r2 = AbstractC11365d.m18587r(115, 0, c11401v, 2);
                c5155q.m8506Y(1849434622);
                m8497O5 = c5155q.m8497O();
                Object obj13 = m8497O5;
                if (m8497O5 == c5112u3) {
                    C9906j c9906j = new C9906j(i21);
                    c5155q.m8525i0(c9906j);
                    obj13 = c9906j;
                }
                c5155q.m8536q(false);
                AbstractC6063a.m10171d(booleanValue, m13361d, m18405a, new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) obj13, i22), m18587r2), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18406a(AbstractC11155I.m18402c(AbstractC11365d.m18587r(85, 0, null, 6), 2)), null, AbstractC6929b.m12224b(-646243925, new C5021u1(c9180u6, c9181u7, list, interfaceC5122Z3, c9132p2, c9402s0, c5130d0, z14, interfaceC5122Z4), c5155q), c5155q, 196608, 16);
                c5155q.m8506Y(-2030837507);
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10214e(AbstractC7739r.m13361d(c6076b3.mo590a(c7735n, c7730i), 3.0f), 1.0f), 24), C10548x.m17061c(0.94f, c9180u6.f38626g), c2792a);
                    C3220h m412x = AbstractC0165m.m412x(0, 5004770, c5155q);
                    boolean m8520g3 = c5155q.m8520g(interfaceC5122Z);
                    Object m8497O17 = c5155q.m8497O();
                    Object obj14 = m8497O17;
                    if (m8520g3 || m8497O17 == c5112u3) {
                        C7829D4 c7829d43 = new C7829D4(18, interfaceC5122Z);
                        c5155q.m8525i0(c7829d43);
                        obj14 = c7829d43;
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10176b2, false, null, m412x, (InterfaceC5040a) obj14, 3);
                    c5155q.m8506Y(1849434622);
                    Object m8497O18 = c5155q.m8497O();
                    Object obj15 = m8497O18;
                    if (m8497O18 == c5112u3) {
                        C9124O3 c9124o32 = new C9124O3(28);
                        c5155q.m8525i0(c9124o32);
                        obj15 = c9124o32;
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) obj15);
                    InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                    int i23 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m5612a);
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j3);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i11, c5155q, m587e2);
                    AbstractC5157r.m8579d0(c1386i7, c5155q, m8533n2);
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i23))) {
                        AbstractC10303E.m16437A(i23, c5155q, i23, c1386i10);
                    }
                    AbstractC5157r.m8579d0(c1386i9, c5155q, m13360c2);
                    z16 = false;
                    AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 74), 3), c9180u6.f38620a, c2792a), c5155q, 0);
                    z15 = true;
                    c5155q.m8536q(true);
                } else {
                    z15 = true;
                    z16 = false;
                }
                c5155q.m8536q(z16);
                c5155q.m8536q(z15);
                z9 = z14;
            } else {
                c5155q.m8500S();
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4905C(c9181u7, c9132p2, list, z9, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        if ((i10 & 1171) == 1170) {
        }
        if (i16 == 0) {
        }
        C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
        C9402s0 c9402s02 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
        context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        m8497O = c5155q.m8497O();
        c5112u = C5145l.f20694a;
        Object obj32 = m8497O;
        if (m8497O == c5112u) {
        }
        c10207e = ((C5171y) obj32).f20858m;
        z10 = z17;
        c5155q.m8506Y(5004770);
        int i172 = c9132p2.f38350a;
        m8516e = c5155q.m8516e(i172);
        Object m8497O62 = c5155q.m8497O();
        C5112U c5112u42 = C5112U.f20651r;
        Object obj42 = m8497O62;
        if (!m8516e) {
        }
        C5136g0 m8564S22 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u42);
        c5155q.m8525i0(m8564S22);
        obj42 = m8564S22;
        InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) obj42;
        c5155q.m8536q(false);
        size = list.size();
        if (size < 1) {
        }
        c5155q.m8506Y(-1633490746);
        m8516e2 = c5155q.m8516e(i172) | c5155q.m8520g(list);
        Object m8497O72 = c5155q.m8497O();
        Object obj52 = m8497O72;
        if (!m8516e2) {
        }
        C9295g7 c9295g72 = (C9295g7) c9181u7.f38641c.f37998f.get(Integer.valueOf(i172));
        Integer valueOf3 = Integer.valueOf(AbstractC9053G4.m15193x(null, c9295g72 == null ? c9295g72.f39193b : 0.0f, size));
        c5155q.m8525i0(valueOf3);
        obj52 = valueOf3;
        int intValue2 = ((Number) obj52).intValue();
        c5155q.m8536q(false);
        c5155q.m8506Y(5004770);
        m8516e3 = c5155q.m8516e(i172);
        Object m8497O82 = c5155q.m8497O();
        Object obj62 = m8497O82;
        if (!m8516e3) {
        }
        C5130d0 m8562Q2 = AbstractC5157r.m8562Q(intValue2);
        c5155q.m8525i0(m8562Q2);
        obj62 = m8562Q2;
        C5130d0 c5130d02 = (C5130d0) obj62;
        m17939u = AbstractC10980c.m17939u(5004770, i172, c5155q, false);
        Object m8497O92 = c5155q.m8497O();
        Object obj72 = m8497O92;
        if (!m17939u) {
        }
        C5136g0 m8564S32 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u42);
        c5155q.m8525i0(m8564S32);
        obj72 = m8564S32;
        interfaceC5122Z = (InterfaceC5122Z) obj72;
        i11 = i10;
        m17939u2 = AbstractC10980c.m17939u(-1633490746, i172, c5155q, false) | c5155q.m8520g(list);
        Object m8497O102 = c5155q.m8497O();
        if (m17939u2) {
        }
        m8564S = AbstractC5157r.m8564S(null, c5112u42);
        c5155q.m8525i0(m8564S);
        InterfaceC5122Z interfaceC5122Z32 = (InterfaceC5122Z) m8564S;
        m17939u3 = AbstractC10980c.m17939u(5004770, i172, c5155q, false);
        Object m8497O112 = c5155q.m8497O();
        Object obj82 = m8497O112;
        if (!m17939u3) {
        }
        C5136g0 m8564S42 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u42);
        c5155q.m8525i0(m8564S42);
        obj82 = m8564S42;
        InterfaceC5122Z interfaceC5122Z42 = (InterfaceC5122Z) obj82;
        c5155q.m8536q(false);
        Integer valueOf22 = Integer.valueOf(i172);
        c5155q.m8506Y(5004770);
        int i182 = i11 & 14;
        if (i182 != 4) {
        }
        Object m8497O122 = c5155q.m8497O();
        if (z11) {
        }
        z12 = false;
        C9888h c9888h2 = new C9888h(false ? 1 : 0, c9181u7);
        c5155q.m8525i0(c9888h2);
        obj = c9888h2;
        c5155q.m8536q(z12);
        AbstractC5157r.m8576c(valueOf22, (InterfaceC5042c) obj, c5155q);
        c5155q.m8506Y(5004770);
        if (i182 != 4) {
        }
        Object m8497O132 = c5155q.m8497O();
        if (z13) {
        }
        r72 = 0;
        C9897i c9897i2 = new C9897i(false ? 1 : 0, c9181u7);
        c5155q.m8525i0(c9897i2);
        obj2 = c9897i2;
        c5155q.m8536q(r72);
        AbstractC3489c.m6447a(r72, (InterfaceC5040a) obj2, c5155q, r72, 1);
        C7735n c7735n2 = C7735n.f31624m;
        FillElement fillElement2 = AbstractC6079e.f24408c;
        long j82 = C10548x.f44714b;
        C2792A c2792a2 = AbstractC10513V.f44630a;
        InterfaceC7738q m10176b3 = AbstractC6065a.m10176b(fillElement2, j82, c2792a2);
        WeakHashMap weakHashMap2 = C0194G0.f664w;
        InterfaceC7738q m493a2 = AbstractC0200J0.m493a(m10176b3, C0222c.m557f(c5155q).f675k);
        InterfaceC0997J m587e3 = AbstractC0254s.m587e(C7723b.f31599m, false);
        int i192 = c5155q.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m493a2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        c1386i = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i, c5155q, m587e3);
        c1386i2 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
        c1386i3 = C1390k.f4896g;
        if (c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i192, c5155q, i192, c1386i3);
        c1386i4 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
        c6076b = C6076b.f24403a;
        c5155q.m8504W(-2030972680, c5155q.m8489G(Integer.valueOf(i172), list));
        C5257D0 c5257d02 = C5257D0.f21180a;
        C1329g m8767o2 = C5257D0.m8767o("https://hentaifox.com/");
        EnumC8999A4 m15634d2 = c9402s02.m15634d();
        boolean m15635e2 = c9402s02.m15635e();
        Integer num2 = (Integer) interfaceC5122Z32.getValue();
        c5155q.m8506Y(-1224400529);
        i12 = i11 & 112;
        m8520g = (i12 != 32) | (i182 != 4) | c5155q.m8520g(c5130d02) | c5155q.m8516e(size);
        m8497O2 = c5155q.m8497O();
        if (m8520g) {
        }
        c6076b2 = c6076b;
        i13 = i12;
        c1386i5 = c1386i3;
        c1386i6 = c1386i;
        int i202 = size;
        context2 = context;
        i14 = i11;
        c10207e2 = c10207e;
        c1386i7 = c1386i2;
        i15 = -1633490746;
        c1386i8 = c1386i4;
        c5112u2 = c5112u;
        C2377c c2377c2 = new C2377c(c9181u7, c9132p2, i202, c5130d02, 8);
        c5155q.m8525i0(c2377c2);
        m8497O2 = c2377c2;
        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O2;
        m16445I = AbstractC10303E.m16445I(c5155q, false, i15, interfaceC5122Z42) | c5155q.m8520g(interfaceC5122Z);
        Object m8497O142 = c5155q.m8497O();
        Object obj92 = m8497O142;
        if (!m16445I) {
        }
        C6022z c6022z2 = new C6022z(interfaceC5122Z42, interfaceC5122Z, 16);
        c5155q.m8525i0(c6022z2);
        obj92 = c6022z2;
        InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) obj92;
        m16445I2 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z);
        Object m8497O152 = c5155q.m8497O();
        Object obj102 = m8497O152;
        if (!m16445I2) {
        }
        C7829D4 c7829d44 = new C7829D4(16, interfaceC5122Z);
        c5155q.m8525i0(c7829d44);
        obj102 = c7829d44;
        InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) obj102;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1224400529);
        m8520g2 = c5155q.m8520g(interfaceC5122Z22) | ((i14 & 7168) != 2048) | c5155q.m8524i(c10207e2) | (i13 != 32) | c5155q.m8524i(context2);
        m8497O3 = c5155q.m8497O();
        if (m8520g2) {
        }
        C3856Z2 c3856z22 = new C3856Z2(z10, c10207e2, interfaceC5122Z22, c9132p2, context2);
        z14 = z10;
        c5155q.m8525i0(c3856z22);
        m8497O3 = c3856z22;
        InterfaceC5042c interfaceC5042c22 = (InterfaceC5042c) m8497O3;
        m16445I3 = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z32);
        Object m8497O162 = c5155q.m8497O();
        Object obj112 = m8497O162;
        if (!m16445I3) {
        }
        C7829D4 c7829d422 = new C7829D4(17, interfaceC5122Z32);
        c5155q.m8525i0(c7829d422);
        obj112 = c7829d422;
        c5155q.m8536q(false);
        c5112u3 = c5112u2;
        C1386i c1386i92 = c1386i8;
        C1386i c1386i102 = c1386i5;
        C1386i c1386i112 = c1386i6;
        C1388j c1388j32 = c1388j;
        AbstractC6577C.m11723k(list, m8767o2, m15634d2, intValue2, m15635e2, interfaceC5042c3, interfaceC5040a3, interfaceC5040a22, null, null, null, interfaceC5042c22, null, num2, (InterfaceC5040a) obj112, c5155q, ((i14 >> 6) & 14) | 905969664, 5120);
        int i212 = 0;
        c5155q.m8536q(false);
        boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        C7730i c7730i2 = C7723b.f31600n;
        C6076b c6076b32 = c6076b2;
        InterfaceC7738q m13361d2 = AbstractC7739r.m13361d(c6076b32.mo590a(c7735n2, c7730i2), 3.0f);
        C11401v c11401v2 = AbstractC11323A.f48058a;
        C11326B0 m18587r3 = AbstractC11365d.m18587r(135, 0, c11401v2, 2);
        c5155q.m8506Y(1849434622);
        m8497O4 = c5155q.m8497O();
        Object obj122 = m8497O4;
        if (m8497O4 == c5112u3) {
        }
        c5155q.m8536q(false);
        C11328C0 c11328c02 = AbstractC11155I.f47475a;
        int i222 = 6;
        C11160N m18405a2 = new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) obj122, 4), m18587r3), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18405a(AbstractC11155I.m18401b(AbstractC11365d.m18587r(90, 0, null, 6), 2));
        C11326B0 m18587r22 = AbstractC11365d.m18587r(115, 0, c11401v2, 2);
        c5155q.m8506Y(1849434622);
        m8497O5 = c5155q.m8497O();
        Object obj132 = m8497O5;
        if (m8497O5 == c5112u3) {
        }
        c5155q.m8536q(false);
        AbstractC6063a.m10171d(booleanValue2, m13361d2, m18405a2, new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) obj132, i222), m18587r22), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)).m18406a(AbstractC11155I.m18402c(AbstractC11365d.m18587r(85, 0, null, 6), 2)), null, AbstractC6929b.m12224b(-646243925, new C5021u1(c9180u62, c9181u7, list, interfaceC5122Z32, c9132p2, c9402s02, c5130d02, z14, interfaceC5122Z42), c5155q), c5155q, 196608, 16);
        c5155q.m8506Y(-2030837507);
        if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
        }
        c5155q.m8536q(z16);
        c5155q.m8536q(z15);
        z9 = z14;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: n */
    public static final void m11970n(C9181U7 c9181u7, C9132P2 c9132p2, List list, C5155q c5155q, int i8) {
        InterfaceC5122Z interfaceC5122Z;
        Object c9978r;
        InterfaceC5122Z interfaceC5122Z2;
        Activity activity;
        C3679c c3679c;
        C5130d0 c5130d0;
        boolean z8;
        C5130d0 c5130d02;
        c5155q.m8509a0(-1527184122);
        int i9 = i8 | (c5155q.m8520g(c9181u7) ? 4 : 2) | (c5155q.m8520g(c9132p2) ? 32 : 16) | (c5155q.m8524i(list) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = AbstractC6773z.m12086g(context);
                c5155q.m8525i0(m8497O);
            }
            Activity activity2 = (Activity) m8497O;
            c5155q.m8536q(false);
            C3679c m6852e = AbstractC3682f.m6852e(c5155q);
            c5155q.m8506Y(5004770);
            int i10 = c9132p2.f38350a;
            boolean m8516e = c5155q.m8516e(i10);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O3 = c5155q.m8497O();
            if (m17939u || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O3;
            boolean m17939u2 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O4 = c5155q.m8497O();
            if (m17939u2 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O4;
            boolean m17939u3 = AbstractC10980c.m17939u(-1633490746, i10, c5155q, false) | c5155q.m8520g(list);
            Object m8497O5 = c5155q.m8497O();
            if (m17939u3 || m8497O5 == obj) {
                m8497O5 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O5);
            }
            C5130d0 c5130d03 = (C5130d0) m8497O5;
            boolean m17939u4 = AbstractC10980c.m17939u(-1633490746, i10, c5155q, false) | c5155q.m8520g(list);
            Object m8497O6 = c5155q.m8497O();
            if (m17939u4 || m8497O6 == obj) {
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O6;
            boolean m17939u5 = AbstractC10980c.m17939u(-1633490746, i10, c5155q, false) | c5155q.m8520g(list);
            Object m8497O7 = c5155q.m8497O();
            if (m17939u5 || m8497O7 == obj) {
                m8497O7 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O7);
            }
            C5130d0 c5130d04 = (C5130d0) m8497O7;
            c5155q.m8536q(false);
            StreamItem streamItem = (StreamItem) list.get(AbstractC3487a.m6301E(c5130d03.m8389f(), 0, AbstractC1148q.m2344g0(list)));
            String str = c9132p2.f38362m;
            if (AbstractC7049p.m12354c1(str)) {
                str = c9132p2.f38361l;
            }
            String str2 = str;
            c5155q.m8506Y(-1224400529);
            boolean m8520g2 = c5155q.m8520g(c5130d03) | c5155q.m8524i(list) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8520g(interfaceC5122Z4);
            Object m8497O8 = c5155q.m8497O();
            if (m8520g2 || m8497O8 == obj) {
                interfaceC5122Z = interfaceC5122Z4;
                interfaceC5122Z2 = interfaceC5122Z5;
                activity = activity2;
                c3679c = m6852e;
                c5130d0 = c5130d04;
                z8 = false;
                c9978r = new C9978r(list, c5130d03, interfaceC5122Z2, interfaceC5122Z, 0);
                c5155q.m8525i0(c9978r);
            } else {
                interfaceC5122Z = interfaceC5122Z4;
                c9978r = m8497O8;
                interfaceC5122Z2 = interfaceC5122Z5;
                activity = activity2;
                c3679c = m6852e;
                c5130d0 = c5130d04;
                z8 = false;
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) c9978r;
            c5155q.m8536q(z8);
            Integer valueOf = Integer.valueOf(i10);
            String url = streamItem.getUrl();
            InterfaceC5122Z interfaceC5122Z7 = interfaceC5122Z2;
            C5130d0 c5130d05 = c5130d0;
            Integer m7229o = AbstractC4069E1.m7229o(c5130d05, c5155q, -1633490746);
            boolean m8520g3 = c5155q.m8520g(interfaceC5122Z6) | c5155q.m8520g(interfaceC5042c);
            Object m8497O9 = c5155q.m8497O();
            if (m8520g3 || m8497O9 == obj) {
                c5130d02 = c5130d05;
                m8497O9 = new C9880g0(interfaceC5042c, interfaceC5122Z6, null);
                c5155q.m8525i0(m8497O9);
            } else {
                c5130d02 = c5130d05;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(valueOf, url, m7229o, (InterfaceC5044e) m8497O9, c5155q);
            Boolean bool = (Boolean) interfaceC5122Z6.getValue();
            bool.getClass();
            String url2 = streamItem.getUrl();
            c5155q.m8506Y(-1746271574);
            boolean m8520g4 = c5155q.m8520g(interfaceC5122Z6) | ((i9 & 112) == 32) | c5155q.m8524i(context);
            Object m8497O10 = c5155q.m8497O();
            if (m8520g4 || m8497O10 == obj) {
                m8497O10 = new C9889h0(c9132p2, context, interfaceC5122Z6, null);
                c5155q.m8525i0(m8497O10);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(bool, url2, (InterfaceC5044e) m8497O10, c5155q);
            Boolean valueOf2 = Boolean.valueOf(((Boolean) interfaceC5122Z3.getValue()).booleanValue());
            c5155q.m8506Y(-1633490746);
            Activity activity3 = activity;
            boolean m8524i = c5155q.m8524i(activity3) | c5155q.m8520g(interfaceC5122Z3);
            Object m8497O11 = c5155q.m8497O();
            if (m8524i || m8497O11 == obj) {
                m8497O11 = new C9898i0(activity3, interfaceC5122Z3, null);
                c5155q.m8525i0(m8497O11);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q, valueOf2);
            Integer valueOf3 = Integer.valueOf(i10);
            c5155q.m8506Y(-1633490746);
            int i11 = i9 & 14;
            boolean m8524i2 = c5155q.m8524i(activity3) | (i11 == 4);
            Object m8497O12 = c5155q.m8497O();
            if (m8524i2 || m8497O12 == obj) {
                m8497O12 = new C9960p(activity3, c9181u7, 1);
                c5155q.m8525i0(m8497O12);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(valueOf3, (InterfaceC5042c) m8497O12, c5155q);
            c5155q.m8506Y(-1633490746);
            boolean m8520g5 = c5155q.m8520g(interfaceC5122Z3) | (i11 == 4);
            Object m8497O13 = c5155q.m8497O();
            if (m8520g5 || m8497O13 == obj) {
                m8497O13 = new C9969q(c9181u7, interfaceC5122Z3, 1);
                c5155q.m8525i0(m8497O13);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O13, c5155q, 0, 1);
            AbstractC5157r.m8572a(AbstractC3682f.f13371a.mo8381a(c3679c), AbstractC6929b.m12224b(1294793158, new C5940K(interfaceC5042c, interfaceC5122Z3, interfaceC5122Z7, interfaceC5122Z, interfaceC5122Z6, c5130d02, c5130d03, context, streamItem, str2, list, c9132p2, c9180u6, c9181u7), c5155q), c5155q, 56);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(c9181u7, c9132p2, list, i8, 29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0265, code lost:
    
        if (r9 == r7) goto L101;
     */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11971o(String str, String str2, String str3, InterfaceC7738q interfaceC7738q, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        InterfaceC5040a interfaceC5040a2;
        int i10;
        C9180U6 c9180u6;
        InterfaceC5122Z interfaceC5122Z;
        Object obj;
        InterfaceC5040a interfaceC5040a3;
        C7735n c7735n;
        Context context;
        C5130d0 c5130d0;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z8;
        Object obj2;
        InterfaceC5040a interfaceC5040a4;
        InterfaceC5040a interfaceC5040a5;
        InterfaceC5040a interfaceC5040a6;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2059944421);
        int i11 = i8 | (c5155q2.m8520g(str) ? 4 : 2);
        if ((i8 & 48) == 0) {
            i11 |= c5155q2.m8520g(str2) ? 32 : 16;
        }
        int i12 = i11 | (c5155q2.m8520g(str3) ? 256 : 128);
        int i13 = i9 & 16;
        if (i13 != 0) {
            i10 = i12 | 24576;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            interfaceC5040a2 = interfaceC5040a;
            i10 = i12 | (c5155q2.m8524i(interfaceC5040a2) ? 16384 : 8192);
        }
        if ((i10 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC5040a6 = interfaceC5040a2;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            if (i13 != 0) {
                interfaceC5040a2 = null;
            }
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            Context context2 = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q2.m8506Y(5004770);
            int i14 = i10 & 14;
            boolean z9 = i14 == 4;
            Object m8497O = c5155q2.m8497O();
            Object obj3 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (z9 || m8497O == obj3) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean z10 = i14 == 4;
            Object m8497O2 = c5155q2.m8497O();
            if (z10 || m8497O2 == obj3) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean z11 = i14 == 4;
            Object m8497O3 = c5155q2.m8497O();
            if (z11 || m8497O3 == obj3) {
                m8497O3 = AbstractC5157r.m8562Q(0);
                c5155q2.m8525i0(m8497O3);
            }
            C5130d0 c5130d02 = (C5130d0) m8497O3;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(5004770);
            boolean z12 = (i10 & 112) == 32;
            Object m8497O4 = c5155q2.m8497O();
            if (z12 || m8497O4 == obj3) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q2.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O4;
            c5155q2.m8536q(false);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i15 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            int i16 = i10;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            c5155q2.m8506Y(-904855887);
            boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
            C1001N c1001n = C1029i.f3680b;
            if (booleanValue || AbstractC7049p.m12354c1(str2) || str2.equals(str)) {
                c9180u6 = c9180u62;
                interfaceC5122Z = interfaceC5122Z5;
                obj = obj3;
                interfaceC5040a3 = interfaceC5040a2;
                c7735n = c7735n2;
                context = context2;
                c5130d0 = c5130d02;
                interfaceC5122Z2 = interfaceC5122Z4;
                z8 = false;
            } else {
                c5155q2.m8504W(-904853324, c5155q2.m8489G(str2, Integer.valueOf(c5130d02.m8389f())));
                C10781h m15960v = AbstractC9778V1.m15960v(context2, str2, null, null);
                FillElement fillElement = AbstractC6079e.f24408c;
                c5155q2.m8506Y(5004770);
                boolean m8520g = c5155q2.m8520g(interfaceC5122Z5);
                Object m8497O5 = c5155q2.m8497O();
                if (m8520g || m8497O5 == obj3) {
                    m8497O5 = new C7993U6(17, interfaceC5122Z5);
                    c5155q2.m8525i0(m8497O5);
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O5;
                boolean m16445I = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z5);
                Object m8497O6 = c5155q2.m8497O();
                if (m16445I || m8497O6 == obj3) {
                    m8497O6 = new C7993U6(18, interfaceC5122Z5);
                    c5155q2.m8525i0(m8497O6);
                }
                c5155q2.m8536q(false);
                interfaceC5122Z = interfaceC5122Z5;
                c9180u6 = c9180u62;
                c7735n = c7735n2;
                c5130d0 = c5130d02;
                interfaceC5122Z2 = interfaceC5122Z4;
                context = context2;
                obj = obj3;
                interfaceC5040a3 = interfaceC5040a2;
                z8 = false;
                AbstractC7585p.m13183b(m15960v, str3, fillElement, null, null, null, null, interfaceC5042c, (InterfaceC5042c) m8497O6, null, c1001n, c5155q2, ((i16 >> 3) & 112) | 384, 6, 64120);
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(z8);
            c5155q2.m8504W(-904838719, c5155q2.m8489G(str, Integer.valueOf(c5130d0.m8389f())));
            C10781h m15960v2 = AbstractC9778V1.m15960v(context, str, null, null);
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC6079e.f24408c, ((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? 1.0f : 0.0f);
            c5155q2.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z2;
            boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z3) | c5155q2.m8520g(interfaceC5122Z6);
            Object m8497O7 = c5155q2.m8497O();
            if (m8520g2) {
                obj2 = obj;
            } else {
                obj2 = obj;
            }
            m8497O7 = new C3874d1(interfaceC5122Z3, interfaceC5122Z6, 13);
            c5155q2.m8525i0(m8497O7);
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O7;
            boolean m16445I2 = AbstractC10303E.m16445I(c5155q2, z8, -1633490746, interfaceC5122Z3) | c5155q2.m8520g(interfaceC5122Z6);
            Object m8497O8 = c5155q2.m8497O();
            if (m16445I2 || m8497O8 == obj2) {
                m8497O8 = new C3874d1(interfaceC5122Z3, interfaceC5122Z6, 14);
                c5155q2.m8525i0(m8497O8);
            }
            InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O8;
            boolean m16445I3 = AbstractC10303E.m16445I(c5155q2, z8, -1633490746, interfaceC5122Z3) | c5155q2.m8520g(interfaceC5122Z6);
            Object m8497O9 = c5155q2.m8497O();
            if (m16445I3 || m8497O9 == obj2) {
                m8497O9 = new C3874d1(interfaceC5122Z3, interfaceC5122Z6, 15);
                c5155q2.m8525i0(m8497O9);
            }
            c5155q2.m8536q(z8);
            Object obj4 = obj2;
            AbstractC7585p.m13183b(m15960v2, str3, m11426u, null, null, null, interfaceC5042c2, interfaceC5042c3, (InterfaceC5042c) m8497O9, null, c1001n, c5155q2, (i16 >> 3) & 112, 6, 64056);
            c5155q2.m8536q(z8);
            if (((Boolean) interfaceC5122Z3.getValue()).booleanValue() || ((Boolean) interfaceC5122Z6.getValue()).booleanValue()) {
                C7735n c7735n3 = c7735n;
                if (((Boolean) interfaceC5122Z6.getValue()).booleanValue()) {
                    c5155q2.m8506Y(2015580908);
                    String str4 = ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Preview · Retry original" : "Photo unavailable · Retry";
                    C3617M c3617m = AbstractC9820Z7.f41710i;
                    long j8 = C10548x.f44717e;
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6075a.m10197h(c6076b.mo590a(c7735n3, C7723b.f31606t), 18), C10548x.m17061c(0.72f, C10548x.f44714b), AbstractC10513V.f44630a);
                    c5155q2.m8506Y(-1633490746);
                    C5130d0 c5130d03 = c5130d0;
                    boolean m8520g3 = c5155q2.m8520g(c5130d03) | ((i16 & 57344) == 16384);
                    Object m8497O10 = c5155q2.m8497O();
                    if (m8520g3 || m8497O10 == obj4) {
                        interfaceC5040a5 = interfaceC5040a3;
                        m8497O10 = new C6971Q(interfaceC5040a5, 24, c5130d03);
                        c5155q2.m8525i0(m8497O10);
                    } else {
                        interfaceC5040a5 = interfaceC5040a3;
                    }
                    c5155q2.m8536q(z8);
                    interfaceC5040a4 = interfaceC5040a5;
                    AbstractC4237E3.m7395b(str4, AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b, false, null, null, (InterfaceC5040a) m8497O10, 7), 12, 8), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 384, 1572864, 65528);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(z8);
                } else {
                    interfaceC5040a4 = interfaceC5040a3;
                    c5155q2.m8506Y(2016093121);
                    c5155q2.m8536q(z8);
                }
            } else {
                c5155q2.m8506Y(2015303396);
                AbstractC4352e2.m7457b(2, 0, 384, 24, c9180u6.f38620a, 0L, c5155q2, AbstractC6075a.m10197h(AbstractC6065a.m10176b(AbstractC6079e.m10221l(c7735n, 30), C10548x.m17061c(0.35f, C10548x.f44714b), AbstractC1523g.f5359a), 6));
                c5155q2.m8536q(z8);
                interfaceC5040a4 = interfaceC5040a3;
            }
            c5155q2.m8536q(true);
            interfaceC5040a6 = interfaceC5040a4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3864b1(str, str2, str3, interfaceC7738q, interfaceC5040a6, i8, i9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11972p(C9181U7 c9181u7, C9132P2 c9132p2, C5155q c5155q, int i8) {
        Integer num;
        InterfaceC5122Z interfaceC5122Z;
        C9132P2 c9132p22;
        C5155q c5155q2;
        C5154p0 m8541v;
        c5155q.m8509a0(-1692212200);
        int i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8520g(c9132p2) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9132p22 = c9132p2;
        } else {
            c5155q.m8506Y(5004770);
            int i10 = c9132p2.f38350a;
            boolean m8516e = c5155q.m8516e(i10);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(C1157z.f3959m, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O2 = c5155q.m8497O();
            if (m17939u || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            boolean m17939u2 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O3 = c5155q.m8497O();
            if (m17939u2 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O3;
            boolean m17939u3 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O4 = c5155q.m8497O();
            if (m17939u3 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O4);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O4;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i10);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q, -1224400529);
            boolean m8520g = ((i9 & 112) == 32) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(interfaceC5122Z2);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g || m8497O5 == obj) {
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z4;
                Object c9934m0 = new C9934m0(c9132p2, interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, null);
                c9132p22 = c9132p2;
                c5155q.m8525i0(c9934m0);
                m8497O5 = c9934m0;
            } else {
                num = m7229o;
                interfaceC5122Z = interfaceC5122Z4;
                c9132p22 = c9132p2;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, num, (InterfaceC5044e) m8497O5, c5155q);
            if (((List) interfaceC5122Z2.getValue()).isEmpty()) {
                c5155q.m8506Y(1576711132);
                boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                String str = (String) interfaceC5122Z.getValue();
                c5155q.m8506Y(5004770);
                boolean m8520g2 = c5155q.m8520g(c5130d0);
                Object m8497O6 = c5155q.m8497O();
                if (m8520g2 || m8497O6 == obj) {
                    m8497O6 = new C5273I1(c5130d0, 7);
                    c5155q.m8525i0(m8497O6);
                }
                c5155q.m8536q(false);
                c5155q2 = c5155q;
                m11974r(c9181u7, c9132p22.f38352c, booleanValue, str, (InterfaceC5040a) m8497O6, c5155q2, i9 & 14);
                c5155q2.m8536q(false);
                m8541v = c5155q2.m8541v();
                if (m8541v == null) {
                    m8541v.f20721d = new C9942n(c9181u7, c9132p22, i8, 5);
                    return;
                }
                return;
            }
            c5155q.m8506Y(1576709473);
            m11970n(c9181u7, c9132p22, (List) interfaceC5122Z2.getValue(), c5155q, i9 & 126);
            c5155q.m8536q(false);
        }
        c5155q2 = c5155q;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: q */
    public static final void m11973q(C9181U7 c9181u7, int i8, int i9, C5155q c5155q, int i10) {
        C9181U7 c9181u72;
        int i11;
        int i12;
        int i13;
        Object obj;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(-1382922137);
        int i14 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i10 | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8516e(i9) ? 256 : 128);
        if ((i14 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i11 = i8;
            i12 = i9;
            i13 = i10;
        } else {
            C9132P2 m15345m = c9181u7.f38640b.m15345m(i8);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9933m(c9181u7, i8, i9, i10, 0);
                    return;
                }
                return;
            }
            c9181u72 = c9181u7;
            i11 = i8;
            i12 = i9;
            i13 = i10;
            String str = m15345m.f38354e;
            int hashCode = str.hashCode();
            if (hashCode == -1675377642) {
                if (str.equals("MODEL_POST")) {
                    c5155q.m8506Y(-1843222932);
                    m11962f(c9181u72, m15345m, c5155q, i14 & 14);
                    c5155q.m8536q(false);
                }
                c5155q.m8506Y(-1843221210);
                m11972p(c9181u72, m15345m, c5155q, i14 & 14);
                c5155q.m8536q(false);
            } else if (hashCode != 2081933824) {
                if (hashCode == 2092633408 && str.equals("HENTAI_MANGA")) {
                    c5155q.m8506Y(-1843224792);
                    m11968l(c9181u72, m15345m, c5155q, i14 & 14);
                    c5155q.m8536q(false);
                }
                c5155q.m8506Y(-1843221210);
                m11972p(c9181u72, m15345m, c5155q, i14 & 14);
                c5155q.m8536q(false);
            } else {
                if (str.equals("HENTAI_ANIME")) {
                    c5155q.m8506Y(-1306855321);
                    C3679c m6852e = AbstractC3682f.m6852e(c5155q);
                    c5155q.m8506Y(1849434622);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        Iterator it = AbstractC1148q.m2345h0("hstream", "hentaihaven", "hanime").iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it.next();
                            String str2 = (String) obj;
                            C9366o0 c9366o0 = C9366o0.f39506a;
                            if (C9366o0.m15587b(str2) && !((Set) ((C9528m0) C2880c2.f10225c2.f40064m).getValue()).contains(str2)) {
                                break;
                            }
                        }
                        String str3 = (String) obj;
                        m8497O = str3 == null ? "hentaihaven" : str3;
                        c5155q.m8525i0(m8497O);
                    }
                    String str4 = (String) m8497O;
                    c5155q.m8536q(false);
                    InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2153L5.f7811c, c5155q);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i15 = c5155q.f20740P;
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
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                        AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C5150n0 mo8381a = AbstractC3682f.f13371a.mo8381a(m6852e);
                    C6958H c6958h = new C6958H(i12, i11, 1, str4, c9181u72);
                    i12 = i12;
                    c9181u72 = c9181u72;
                    AbstractC5157r.m8572a(mo8381a, AbstractC6929b.m12224b(174820389, c6958h, c5155q), c5155q, 56);
                    c5155q.m8506Y(-607850920);
                    if (((Boolean) m8606z.getValue()).booleanValue()) {
                        AbstractC5852a.m9667f(0, c5155q);
                    }
                    AbstractC5147m.m8422A(c5155q, false, true, false);
                }
                c5155q.m8506Y(-1843221210);
                m11972p(c9181u72, m15345m, c5155q, i14 & 14);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9933m(c9181u72, i11, i12, i13, 1);
        }
    }

    /* renamed from: r */
    public static final void m11974r(C9181U7 c9181u7, String str, boolean z8, String str2, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        C9180U6 c9180u6;
        C7735n c7735n;
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(41528119);
        int i10 = i8 | (c5155q2.m8520g(c9181u7) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8520g(str2) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C7735n c7735n2 = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
            C7728g c7728g = C7723b.f31612z;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, c7728g, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m493a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            AbstractC9761T2.m15922k(c9181u7, str, null, c5155q, i10 & 126, 4);
            C5155q c5155q3 = c5155q;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n2, 1.0f)), 28);
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f810e, c7728g, c5155q3, 54);
            int i12 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10197h);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q3, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
            if (z8) {
                c5155q3.m8506Y(-428860178);
                c9180u6 = c9180u62;
                c7735n = c7735n2;
                i9 = 16;
                AbstractC4352e2.m7457b(0.0f, 0, 0, 29, c9180u62.f38620a, 0L, c5155q, null);
                c5155q3 = c5155q;
                c5155q3.m8536q(false);
            } else {
                c9180u6 = c9180u62;
                c7735n = c7735n2;
                i9 = 16;
                c5155q3.m8506Y(-409701907);
                AbstractC4239F0.m7398b(AbstractC4587d.m7659u(), null, AbstractC6079e.m10221l(c7735n, 42), c9180u6.f38622c, c5155q3, 432, 0);
                c5155q3.m8536q(false);
            }
            AbstractC4759u.m7893n(c5155q3, AbstractC6079e.m10216g(c7735n, i9));
            AbstractC4237E3.m7395b(str2 == null ? "Resolving native media…" : str2, null, str2 == null ? c9180u6.f38631l : c9180u6.f38622c, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65018);
            c5155q2 = c5155q;
            if (z8) {
                c5155q2.m8506Y(-409400556);
                AbstractC4352e2.m7459d(0.0f, 0, 6, 24, c9180u6.f38620a, c9180u6.f38628i, c5155q, AbstractC6079e.m10216g(AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 18, 0.0f, 0.0f, 13), 3));
                c5155q2 = c5155q;
                c5155q2.m8536q(false);
            } else if (interfaceC5040a != null) {
                c5155q2.m8506Y(-409224693);
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 18));
                AbstractC9778V1.m15952n("Retry", null, interfaceC5040a, null, false, false, c5155q2, ((i10 >> 6) & 896) | 54, 56);
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8506Y(-409113217);
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6877o(c9181u7, str, z8, str2, interfaceC5040a, i8, 1);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: s */
    public static final void m11975s(p320k5.C9181U7 r132, int r133, int r134, boolean r135, p188W.C5155q r136, int r137, int r138) {
        /*
            Method dump skipped, instructions count: 6073
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.cast.AbstractC6689e.m11975s(k5.U7, int, int, boolean, W.q, int, int):void");
    }

    /* renamed from: t */
    public static final C5359i2 m11976t(InterfaceC5122Z interfaceC5122Z) {
        return (C5359i2) interfaceC5122Z.getValue();
    }

    /* renamed from: u */
    public static final List m11977u(InterfaceC5122Z interfaceC5122Z) {
        return (List) interfaceC5122Z.getValue();
    }

    /* renamed from: v */
    public static final C0911j m11978v(InterfaceC5122Z interfaceC5122Z) {
        return (C0911j) interfaceC5122Z.getValue();
    }

    /* renamed from: w */
    public static final void m11979w(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: x */
    public static final int m11980x(C5130d0 c5130d0) {
        return c5130d0.m8389f();
    }

    /* renamed from: y */
    public static final int m11981y(C5130d0 c5130d0) {
        return c5130d0.m8389f();
    }

    /* renamed from: z */
    public static final C0911j m11982z(InterfaceC5122Z interfaceC5122Z) {
        return (C0911j) interfaceC5122Z.getValue();
    }
}
