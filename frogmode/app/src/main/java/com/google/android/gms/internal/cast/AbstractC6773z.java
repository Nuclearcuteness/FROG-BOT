package com.google.android.gms.internal.cast;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PathMeasure;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import kotlinx.serialization.descriptors.SerialDescriptor;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0208P;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p009B0.AbstractC0276G;
import p026D.C0517y;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p150R4.C3857a;
import p150R4.C3939q1;
import p150R4.C3979y1;
import p159S4.C4168m1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4333a3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p238b4.AbstractC6347b;
import p244c1.AbstractC6463r;
import p248c5.C6554s;
import p259d7.AbstractC6904o;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6958H;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.C7254e;
import p273f5.C7283n1;
import p273f5.C7290q;
import p281g4.C7484a;
import p287h1.AbstractC7533g;
import p287h1.EnumC7538l;
import p293h7.C7683h;
import p293h7.C7691l;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C8261w0;
import p304j$.util.Objects;
import p307j1.AbstractC8894f;
import p320k5.AbstractC9300h2;
import p320k5.C9031E0;
import p320k5.C9058H0;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9384q0;
import p320k5.C9456y0;
import p320k5.EnumC9062H4;
import p320k5.EnumC9447x0;
import p322k7.C9497U;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9961p0;
import p329l5.C9683K4;
import p329l5.C9721O6;
import p329l5.C9739Q6;
import p329l5.C9756S6;
import p329l5.C9915k;
import p329l5.C9933m;
import p329l5.C9943n0;
import p333m0.AbstractC10102f;
import p339m6.AbstractC10190o;
import p339m6.C10178c;
import p339m6.C10189n;
import p339m6.InterfaceFutureC10167G;
import p339m6.RunnableC10201z;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.C10536l;
import p363p4.C10617e;
import p408v0.C11428g;
import p414v7.AbstractC11572P;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;

/* renamed from: com.google.android.gms.internal.cast.z */
/* loaded from: classes3.dex */
public abstract class AbstractC6773z {

    /* renamed from: a */
    public static Boolean f27198a;

    /* renamed from: A */
    public static final long m12075A(long j8, long j9, long j10) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j11 = (j10 <= 0 || j8 <= Long.MAX_VALUE - j10) ? (j10 >= 0 || j8 >= (-j10)) ? j8 + j10 : 0L : Long.MAX_VALUE;
        Long valueOf = Long.valueOf(j9);
        if (valueOf.longValue() <= 0) {
            valueOf = null;
        }
        return AbstractC3487a.m6303G(j11, 0L, valueOf != null ? valueOf.longValue() : Long.MAX_VALUE);
    }

    /* renamed from: B */
    public static final boolean m12076B(C9456y0 c9456y0, C9384q0 c9384q0) {
        return (AbstractC5444k.m9023c(c9456y0.f39929b, c9384q0) && AbstractC1130L.m2244W(EnumC9447x0.f39900n, EnumC9447x0.f39903q).contains(c9456y0.f39928a)) ? false : true;
    }

    /* renamed from: C */
    public static final String m12077C(C9456y0 c9456y0, C9384q0 c9384q0) {
        int ordinal;
        String m513n;
        if (!AbstractC5444k.m9023c(c9456y0.f39929b, c9384q0) || (ordinal = c9456y0.f39928a.ordinal()) == 0) {
            return "Download & install";
        }
        if (ordinal == 1) {
            Integer m15693a = c9456y0.m15693a();
            return (m15693a == null || (m513n = AbstractC0203L.m513n("Downloading ", m15693a.intValue(), "%")) == null) ? "Downloading…" : m513n;
        }
        if (ordinal == 2) {
            return "Allow installation";
        }
        if (ordinal == 3) {
            return "Install update";
        }
        if (ordinal == 4) {
            return "Installer opened";
        }
        if (ordinal == 5) {
            return "Try again";
        }
        throw new C0907f();
    }

    /* renamed from: D */
    public static final String m12078D(C9456y0 c9456y0, C9384q0 c9384q0) {
        String m513n;
        if (!AbstractC5444k.m9023c(c9456y0.f39929b, c9384q0)) {
            return null;
        }
        if (AbstractC9961p0.f42612a[c9456y0.f39928a.ordinal()] != 1) {
            return c9456y0.f39932e;
        }
        Integer m15693a = c9456y0.m15693a();
        return (m15693a == null || (m513n = AbstractC0203L.m513n("Downloading and verifying… ", m15693a.intValue(), "%")) == null) ? "Downloading and verifying the update…" : m513n;
    }

    /* renamed from: E */
    public static String m12079E(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            char charAt = str.charAt(i8);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i8 < length) {
                    char c6 = charArray[i8];
                    if (c6 >= 'a' && c6 <= 'z') {
                        charArray[i8] = (char) (c6 ^ ' ');
                    }
                    i8++;
                }
                return String.valueOf(charArray);
            }
            i8++;
        }
        return str;
    }

    /* renamed from: a */
    public static final void m12080a(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(-739899536);
        int i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C9058H0.f37914c.f39856k, c5155q);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z((C9497U) C9058H0.f37915d.f37736p, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C9058H0.f37917f, c5155q);
            C9384q0 c9384q0 = ((C9031E0) m8606z.getValue()).f37785d;
            if (c9384q0 == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3857a(interfaceC7738q, i8, 9);
                    return;
                }
                return;
            }
            if (AbstractC5444k.m9023c((String) m8606z3.getValue(), c9384q0.f39606a + "|" + c9384q0.f39607b)) {
                C5154p0 m8541v2 = c5155q.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new C3857a(interfaceC7738q, i8, 10);
                    return;
                }
                return;
            }
            AbstractC4333a3.m7453a(interfaceC7738q, AbstractC6929b.m12224b(-89865795, new C8261w0((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b), c9384q0, m12076B((C9456y0) m8606z2.getValue(), c9384q0), c9180u6, m8606z2), c5155q), AbstractC6929b.m12224b(-1043067428, new C3979y1(c9384q0, 19, c9180u6), c5155q), null, c9180u6.f38628i, c9180u6.f38630k, 0L, 0L, AbstractC6929b.m12224b(874455733, new C3979y1(c9384q0, 20, m8606z2), c5155q), c5155q, (i9 & 14) | 805306800);
        }
        C5154p0 m8541v3 = c5155q.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C3857a(interfaceC7738q, i8, 11);
        }
    }

    /* renamed from: b */
    public static final void m12081b(int i8, C5155q c5155q) {
        String str;
        C9384q0 c9384q0;
        C9180U6 c9180u6;
        C5112U c5112u;
        boolean z8;
        C5112U c5112u2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(478357474);
        if (i8 == 0 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C9058H0 c9058h0 = C9058H0.f37912a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C9058H0.f37914c.f39856k, c5155q2);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z((C9497U) C9058H0.f37915d.f37736p, c5155q2);
            Context context = (Context) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C0230g m577h = AbstractC0240l.m577h(12);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 0.0f, 8, 1);
            C0181A m591a = AbstractC0266y.m591a(m577h, C7723b.f31611y, c5155q2, 6);
            int i9 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b("Installed version 1.0.30", null, c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q, 0, 1572864, 65530);
            if (((C9031E0) m8606z.getValue()).f37782a) {
                str = "Checking for updates…";
            } else if (((C9031E0) m8606z.getValue()).f37785d != null) {
                C9384q0 c9384q02 = ((C9031E0) m8606z.getValue()).f37785d;
                AbstractC5444k.m9025e(c9384q02);
                str = AbstractC5147m.m8448s(new StringBuilder("FrogMode "), c9384q02.f39606a, " is available.");
            } else {
                str = ((C9031E0) m8606z.getValue()).f37784c ? "Couldn’t check right now. Try again when you’re connected." : ((C9031E0) m8606z.getValue()).f37783b ? "You’re up to date." : "Updates are checked automatically when FrogMode opens.";
            }
            AbstractC4237E3.m7395b(str, null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65530);
            C5155q c5155q3 = c5155q;
            C9384q0 c9384q03 = ((C9031E0) m8606z.getValue()).f37785d;
            c5155q3.m8506Y(834847615);
            C5112U c5112u3 = C5145l.f20694a;
            if (c9384q03 == null) {
                c9180u6 = c9180u62;
                c5112u2 = c5112u3;
                z8 = false;
            } else {
                String m12078D = m12078D((C9456y0) m8606z2.getValue(), c9384q03);
                c5155q3.m8506Y(834849443);
                if (m12078D == null) {
                    c9180u6 = c9180u62;
                    c9384q0 = c9384q03;
                    c5112u = c5112u3;
                    z8 = false;
                } else {
                    c9384q0 = c9384q03;
                    c9180u6 = c9180u62;
                    c5112u = c5112u3;
                    z8 = false;
                    AbstractC4237E3.m7395b(m12078D, null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
                    c5155q3 = c5155q;
                }
                c5155q3.m8536q(z8);
                C9384q0 c9384q04 = c9384q0;
                String m12077C = m12077C((C9456y0) m8606z2.getValue(), c9384q04);
                c5155q3.m8506Y(-1633490746);
                boolean m8524i = c5155q3.m8524i(context) | c5155q3.m8520g(c9384q04);
                Object m8497O = c5155q3.m8497O();
                c5112u2 = c5112u;
                if (m8524i || m8497O == c5112u2) {
                    m8497O = new C9943n0(context, c9384q04, 0);
                    c5155q3.m8525i0(m8497O);
                }
                c5155q3.m8536q(z8);
                AbstractC9778V1.m15952n(m12077C, null, (InterfaceC5040a) m8497O, null, false, m12076B((C9456y0) m8606z2.getValue(), c9384q04), c5155q3, 48, 24);
            }
            C5155q c5155q4 = c5155q3;
            c5155q4.m8536q(z8);
            C11428g m8940x = AbstractC5427e.m8940x();
            c5155q4.m8506Y(5004770);
            boolean m8524i2 = c5155q4.m8524i(c9058h0);
            Object m8497O2 = c5155q4.m8497O();
            if (m8524i2 || m8497O2 == c5112u2) {
                C7290q c7290q = new C7290q(0, c9058h0, C9058H0.class, "checkNow", "checkNow()V", 0, 11);
                c5155q4.m8525i0(c7290q);
                m8497O2 = c7290q;
            }
            c5155q4.m8536q(z8);
            AbstractC9778V1.m15952n("Check now", m8940x, (InterfaceC5040a) ((AbstractC5442i) m8497O2), null, false, !((C9031E0) m8606z.getValue()).f37782a, c5155q, 24582, 8);
            AbstractC4237E3.m7395b("Checks automatically at launch. Downloads stay in FrogMode; Android confirms the final install.", null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 6, 1572864, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6976W(i8, 12);
        }
    }

    /* renamed from: c */
    public static final void m12082c(C9181U7 c9181u7, int i8, C5155q c5155q, int i9) {
        C9181U7 c9181u72;
        int i10;
        int i11 = 0;
        c5155q.m8509a0(-1514464594);
        int i12 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16);
        if ((i12 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i10 = i8;
        } else {
            C9193W1 c9193w1 = c9181u7.f38640b;
            C9132P2 m15345m = c9193w1.m15345m(i8);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9915k(c9181u7, i8, i9, 6);
                    return;
                }
                return;
            }
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            c5155q.m8506Y(5004770);
            int i13 = i12 & 112;
            boolean z8 = i13 == 32;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            Object m15346n = c9193w1.m15346n();
            c5155q.m8506Y(-1746271574);
            boolean m8516e = c5155q.m8516e(m15345m.f38350a) | c5155q.m8520g(m15345m.f38353d) | c5155q.m8520g(m15346n);
            Object m8497O2 = c5155q.m8497O();
            if (m8516e || m8497O2 == obj) {
                m8497O2 = AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(c9193w1.m15346n()), new C9683K4(m15345m, i11)), 16));
                c5155q.m8525i0(m8497O2);
            }
            List list = (List) m8497O2;
            c5155q.m8536q(false);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 34, 7);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q.m8506Y(-1224400529);
            boolean m8520g = ((i12 & 14) == 4) | c5155q.m8520g(m15345m) | c5155q.m8520g(c9180u6) | (i13 == 32) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(list);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g || m8497O3 == obj) {
                Object c4168m1 = new C4168m1(list, c9181u7, m15345m, c9180u6, i8, interfaceC5122Z);
                c9181u72 = c9181u7;
                i10 = i8;
                c5155q.m8525i0(c4168m1);
                m8497O3 = c4168m1;
            } else {
                c9181u72 = c9181u7;
                i10 = i8;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O3, c5155q, 24960, 234);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9915k(c9181u72, i10, i9, 7);
        }
    }

    /* renamed from: d */
    public static final C10536l m12083d() {
        return new C10536l(new PathMeasure());
    }

    /* renamed from: e */
    public static final void m12084e(C9181U7 c9181u7, int i8, int i9, C5155q c5155q, int i10) {
        int i11;
        Context context;
        int i12;
        EnumC9062H4 enumC9062H4;
        C9181U7 c9181u72;
        int i13;
        AbstractC5444k.m9028h(c9181u7, "session");
        c5155q.m8509a0(-185992140);
        int i14 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i10 | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8516e(i9) ? 256 : 128);
        if ((i14 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i11 = i8;
            i12 = i9;
            i13 = i10;
        } else {
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1650184083);
            Set m2244W = AbstractC1130L.m2244W(EnumC9062H4.f37939t, EnumC9062H4.f37940u, EnumC9062H4.f37942w);
            EnumC9062H4 enumC9062H42 = c9181u7.f38639a;
            if (m2244W.contains(enumC9062H42)) {
                StringBuilder m517r = AbstractC0203L.m517r(enumC9062H42.f37946m, i8, "m", "-i", "-e");
                m517r.append(i9);
                String sb = m517r.toString();
                c5155q.m8506Y(-1633490746);
                boolean m8524i = c5155q.m8524i(context2) | c5155q.m8520g(sb);
                Object m8497O = c5155q.m8497O();
                if (m8524i || m8497O == C5145l.f20694a) {
                    m8497O = new C9721O6(null, context2, sb);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                InterfaceC5122Z m8567V = AbstractC5157r.m8567V(null, sb, (InterfaceC5044e) m8497O, c5155q, 6);
                if (((Boolean) m8567V.getValue()) == null) {
                    c5155q.m8536q(false);
                    C5154p0 m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                        m8541v.f20721d = new C9933m(c9181u7, i8, i9, i10, 5);
                        return;
                    }
                    return;
                }
                c9181u72 = c9181u7;
                i11 = i8;
                context = context2;
                i12 = i9;
                enumC9062H4 = enumC9062H42;
                i13 = i10;
                if (AbstractC5444k.m9023c((Boolean) m8567V.getValue(), Boolean.TRUE)) {
                    AbstractC6463r.m11193m(c9181u72, sb, c5155q, i14 & 14);
                    c5155q.m8536q(false);
                    C5154p0 m8541v2 = c5155q.m8541v();
                    if (m8541v2 != null) {
                        m8541v2.f20721d = new C9933m(c9181u72, i11, i12, i13, 6);
                        return;
                    }
                    return;
                }
            } else {
                i11 = i8;
                context = context2;
                i12 = i9;
                enumC9062H4 = enumC9062H42;
                c9181u72 = c9181u7;
                i13 = i10;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8572a(AbstractC9300h2.f39203a.mo8381a(enumC9062H4), AbstractC6929b.m12224b(1606332660, new C6958H(c9181u72, context, i11, i12), c5155q), c5155q, 56);
        }
        C5154p0 m8541v3 = c5155q.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C9933m(c9181u72, i11, i12, i13, 7);
        }
    }

    /* renamed from: f */
    public static final void m12085f(InterfaceC5044e interfaceC5044e, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(interfaceC5044e, "onTap");
        c5155q.m8509a0(-293310119);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5044e) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8561P(1.0f);
                c5155q.m8525i0(m8497O);
            }
            C5128c0 c5128c0 = (C5128c0) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(new C10333c(0L), C5112U.f20651r);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5044e, c5155q);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m16048O = AbstractC10102f.m16048O(AbstractC6079e.f24408c);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(m8571Z);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = new C9739Q6(null, interfaceC5122Z, m8571Z, c5128c0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m595a = AbstractC0276G.m595a(m16048O, c0900b, (InterfaceC5044e) m8497O2);
            c5155q.m8506Y(-1633490746);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C9756S6(c5128c0, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m595a2 = AbstractC0276G.m595a(m595a, c0900b, (InterfaceC5044e) m8497O3);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m595a2);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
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
            c5155q.m8506Y(-1633490746);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = new C6554s(c5128c0, 27, interfaceC5122Z);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10266a = AbstractC6096a.m10266a(c7735n, (InterfaceC5042c) m8497O4);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10266a);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            c6928a.mo3i(c5155q, 6);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(interfaceC5044e, c6928a, i8, 16);
        }
    }

    /* renamed from: g */
    public static final Activity m12086g(Context context) {
        AbstractC5444k.m9028h(context, "<this>");
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            AbstractC5444k.m9027g(context, "getBaseContext(...)");
        }
        return (Activity) context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0011, code lost:
    
        if (r5 == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0015, code lost:
    
        return r2 - r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m12087h(int i8, int i9, int i10, boolean z8) {
        if (i9 >= i10) {
            if (z8) {
                return 0;
            }
            return i10 - i9;
        }
        if (z8) {
            if (z8) {
                if (z8) {
                }
            } else if (z8) {
            }
        } else {
            if (z8 ? i10 - i9 <= i8 : i9 > i8) {
                if (z8) {
                    return i10 - i9;
                }
                return 0;
            }
            if (z8) {
                return i8 - i9;
            }
        }
        return i8;
    }

    /* renamed from: i */
    public static final Object m12088i(InterfaceFutureC10167G interfaceFutureC10167G, AbstractC3097c abstractC3097c) {
        try {
            if (interfaceFutureC10167G.isDone()) {
                return AbstractC7533g.m13044f(interfaceFutureC10167G);
            }
            C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(abstractC3097c));
            c7691l.m13310u();
            interfaceFutureC10167G.mo11832c(new RunnableC10201z(interfaceFutureC10167G, 12, c7691l), EnumC7538l.f31027m);
            c7691l.m13312w(new C0208P(22, interfaceFutureC10167G));
            Object m13309t = c7691l.m13309t();
            EnumC2975a enumC2975a = EnumC2975a.f10724m;
            return m13309t;
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            AbstractC5444k.m9025e(cause);
            throw cause;
        }
    }

    /* renamed from: j */
    public static final void m12089j(C7691l c7691l, ScheduledFuture scheduledFuture) {
        c7691l.m13313y(new C7683h(scheduledFuture));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008a A[RETURN] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m12090n(Context context, String str) {
        int i8;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) != -1) {
            int i9 = Build.VERSION.SDK_INT;
            String m14774j = i9 >= 23 ? AbstractC8894f.m14774j(str) : null;
            if (m14774j != null) {
                if (packageName == null) {
                    String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                }
                int myUid2 = Process.myUid();
                String packageName2 = context.getPackageName();
                int i10 = 1;
                if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
                    if (i9 >= 29) {
                        AppOpsManager m10950b = AbstractC6347b.m10950b(context);
                        i8 = m10950b == null ? 1 : m10950b.checkOpNoThrow(m14774j, Binder.getCallingUid(), packageName);
                        if (i8 == 0) {
                            String m10949a = AbstractC6347b.m10949a(context);
                            if (m10950b != null) {
                                i10 = m10950b.checkOpNoThrow(m14774j, myUid, m10949a);
                            }
                        }
                        if (i8 == 0) {
                            return -2;
                        }
                    } else if (i9 >= 23) {
                        i10 = AbstractC8894f.m14773i((AppOpsManager) AbstractC8894f.m14771g(context), m14774j, packageName);
                    }
                } else if (i9 >= 23) {
                    i10 = AbstractC8894f.m14773i((AppOpsManager) AbstractC8894f.m14771g(context), m14774j, packageName);
                }
                i8 = i10;
                if (i8 == 0) {
                }
            }
            return 0;
        }
        return -1;
    }

    /* renamed from: q */
    public static final Set m12091q(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "<this>");
        return AbstractC11572P.m18851b(serialDescriptor);
    }

    /* renamed from: r */
    public static final int m12092r(C0517y c0517y, EnumC11999d0 enumC11999d0) {
        return (int) (enumC11999d0 == EnumC11999d0.f50656m ? c0517y.f1859t & 4294967295L : c0517y.f1859t >> 32);
    }

    /* renamed from: u */
    public static final void m12093u(Context context) {
        AbstractC5444k.m9028h(context, "context");
        try {
            C10617e c10617e = (C10617e) C7484a.m13007a(context).f30910c.getValue();
            if (c10617e == null) {
                return;
            }
            int mo11333C = c10617e.f45290a.mo11333C() / 1024;
            c10617e.f45290a.mo11336g();
            c10617e.f45291b.mo2037g();
            C3057n0.f11008a.m5415e("TV image cache released beforeKb=" + mo11333C + " maxKb=" + (c10617e.f45290a.mo11337h() / 1024));
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }

    /* renamed from: v */
    public static final List m12094v(int i8, String str, List list) {
        C0911j c0911j;
        int i9;
        int i10 = 2;
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(list, "entries");
        String lowerCase = AbstractC7049p.m12333E1(str).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        int i11 = 1;
        int i12 = 6;
        List m12369r1 = AbstractC7049p.m12369r1(lowerCase, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12369r1) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return C1157z.f3959m;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C7283n1 c7283n1 = (C7283n1) it.next();
            String str2 = c7283n1.f29687c;
            Locale locale = Locale.ROOT;
            String lowerCase2 = str2.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
            String lowerCase3 = c7283n1.f29686b.toLowerCase(locale);
            AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
            int size = arrayList.size();
            int i13 = Integer.MAX_VALUE;
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    c0911j = new C0911j(c7283n1, Integer.valueOf(i13));
                    break;
                }
                Object obj2 = arrayList.get(i14);
                i14++;
                String str3 = (String) obj2;
                if (!AbstractC7056w.m12391I0(lowerCase2, str3, false)) {
                    char[] cArr = new char[i10];
                    // fill-array-data instruction
                    cArr[0] = ' ';
                    cArr[1] = ',';
                    List m12369r12 = AbstractC7049p.m12369r1(lowerCase2, cArr, 0, i12);
                    if (!(m12369r12 instanceof Collection) || !m12369r12.isEmpty()) {
                        Iterator it2 = m12369r12.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC7056w.m12391I0((String) it2.next(), str3, false)) {
                                i9 = 1;
                                break;
                            }
                        }
                    }
                    if (!AbstractC7049p.m12340O0(lowerCase2, str3, false)) {
                        List list2 = c7283n1.f29688d;
                        boolean z8 = list2 instanceof Collection;
                        if (!z8 || !list2.isEmpty()) {
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC7056w.m12391I0((String) it3.next(), str3, false)) {
                                    i9 = 3;
                                    break;
                                }
                            }
                        }
                        if (!z8 || !list2.isEmpty()) {
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                if (AbstractC7049p.m12340O0((String) it4.next(), str3, false)) {
                                    i9 = 4;
                                    break;
                                }
                            }
                        }
                        if (!AbstractC7049p.m12340O0(lowerCase3, str3, false)) {
                            c0911j = null;
                            break;
                        }
                        i9 = 5;
                    } else {
                        i9 = 2;
                    }
                } else {
                    i9 = 0;
                }
                i13 = Math.min(i13, i9);
                i10 = 2;
                i12 = 6;
            }
            if (c0911j != null) {
                arrayList2.add(c0911j);
            }
            i10 = 2;
            i12 = 6;
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList2, new C7254e(i11)), i8);
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
        Iterator it5 = m2326l1.iterator();
        while (it5.hasNext()) {
            arrayList3.add((C7283n1) ((C0911j) it5.next()).f3268m);
        }
        return arrayList3;
    }

    /* renamed from: w */
    public static final C1326d m12095w(boolean z8) {
        C1326d m7859A = AbstractC4759u.m7859A();
        C0911j c0911j = new C0911j("Play when an episode opens", AbstractC1148q.m2345h0("autoplay", "start", "automatic"));
        C0911j c0911j2 = new C0911j("Open episodes in external player", AbstractC1148q.m2345h0("external", "video", "player", "vlc", "mpv", "automatic"));
        C0911j c0911j3 = new C0911j("External player", AbstractC1148q.m2345h0("external", "video", "player", "app", "open with", "chooser", "default", "vlc", "mpv", "mpvnova", "nova", "mx player", "just player", "vimu"));
        C0911j c0911j4 = new C0911j("Autoplay next episode", AbstractC1148q.m2345h0("autoplay", "next", "continue", "binge"));
        C0911j c0911j5 = new C0911j("Keep playing in a mini player", AbstractC1148q.m2345h0("mini", "pip", "picture in picture", "floating", "background", "home"));
        C0911j c0911j6 = new C0911j("Show details when paused", AbstractC1148q.m2345h0("pause", "description", "synopsis"));
        C0911j c0911j7 = new C0911j("Auto-skip intro, recap and outro", AbstractC1148q.m2345h0("skip", "opening", "ending", "op", "ed"));
        C0911j c0911j8 = new C0911j("Skip filler episodes", AbstractC1148q.m2345h0("skip", "filler", "canon", "next", "autoplay"));
        C0911j c0911j9 = new C0911j("Watched at", AbstractC1148q.m2345h0("progress", "watched", "percent", "complete"));
        C0911j c0911j10 = new C0911j("Default quality", AbstractC1148q.m2345h0("quality", "resolution", "1080", "720", "480", "data"));
        C0911j c0911j11 = new C0911j("Buffer size", AbstractC1148q.m2345h0("buffer", "buffering", "stutter", "stall", "freeze", "lag", "loading", "cache", "network", "wifi", "memory"));
        C0911j c0911j12 = new C0911j("Playback speed", AbstractC1148q.m2345h0("speed", "fast", "slow", "2x"));
        C0911j c0911j13 = new C0911j("Hold to change speed", AbstractC1148q.m2345h0("hold", "long press", "gesture", "toggle"));
        C0911j c0911j14 = new C0911j("Hold speed", AbstractC1148q.m2345h0("hold", "long press", "fast", "slow", "0.5x", "2x", "4x"));
        C0911j c0911j15 = new C0911j("Preferred audio language", AbstractC1148q.m2345h0("audio", "language", "dub", "english"));
        C0911j c0911j16 = new C0911j("Second choice audio", AbstractC1148q.m2345h0("audio", "language", "fallback"));
        C0911j c0911j17 = new C0911j("Default screen size", AbstractC1148q.m2345h0("screen", "size", "zoom", "crop", "fill", "aspect"));
        C0911j c0911j18 = new C0911j("Prefer dubbed audio", AbstractC1148q.m2345h0("dub", "dubbed", "sub", "audio"));
        C0911j c0911j19 = new C0911j("Volume gesture", AbstractC1148q.m2345h0("gesture", "volume", "swipe", "sound"));
        C0911j c0911j20 = new C0911j("Drag to seek", AbstractC1148q.m2345h0("gesture", "seek", "scrub", "drag", "swipe"));
        C0911j c0911j21 = new C0911j("Status bar over the player", AbstractC1148q.m2345h0("status", "bar", "fullscreen", "notch"));
        C0911j c0911j22 = new C0911j("Press Back twice to leave", AbstractC1148q.m2345h0("back", "exit", "leave", "twice", "double", "accident", "remote"));
        if (!z8) {
            c0911j22 = null;
        }
        m12096x(m7859A, "player", "Player", AbstractC1145n.m2276j0(new C0911j[]{c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, c0911j11, c0911j12, c0911j13, c0911j14, c0911j15, c0911j16, c0911j17, c0911j18, c0911j19, c0911j20, c0911j21, c0911j22}));
        m12096x(m7859A, "subtitles", "Subtitles", AbstractC1148q.m2345h0(new C0911j("Show subtitles by default", AbstractC1148q.m2345h0("subtitle", "caption", "cc", "default")), new C0911j("Also on dubbed audio", AbstractC1148q.m2345h0("subtitle", "dub", "caption")), new C0911j("Preferred subtitle language", AbstractC1148q.m2345h0("subtitle", "language", "english")), new C0911j("Second choice subtitles", AbstractC1148q.m2345h0("subtitle", "language", "fallback")), new C0911j("Caption appearance", AbstractC1148q.m2345h0("caption", "subtitle", "font", "size", "colour", "color", "background", "position", "opacity", "transparent", "move", "drag", "place", "margin")), new C0911j("OpenSubtitles", AbstractC1148q.m2345h0("opensubtitles", "account", "download", "subtitle")), new C0911j("Subtitle search language", AbstractC1148q.m2345h0("opensubtitles", "language", "search"))));
        m12096x(m7859A, "downloads", "Downloads", AbstractC1148q.m2345h0(new C0911j("Download resolution", AbstractC1148q.m2345h0("download", "quality", "resolution", "size")), new C0911j("Where downloads go", AbstractC1148q.m2345h0("download", "location", "folder", "sd", "card", "storage")), new C0911j("Save location", AbstractC1148q.m2345h0("download", "location", "folder", "storage"))));
        m12096x(m7859A, "servers", "Servers", AbstractC1148q.m2345h0(new C0911j("Enabled servers", AbstractC1148q.m2345h0("server", "source", "provider", "enable", "disable", "off", "on", "hide", "block")), new C0911j("Server priority", AbstractC1148q.m2345h0("server", "source", "provider", "order", "priority")), new C0911j("Preferred server languages", AbstractC1148q.m2345h0("server", "source", "language", "filter", "tag", "english", "hindi")), new C0911j("DNS over HTTPS", AbstractC1148q.m2345h0("dns", "doh", "isp", "block", "blocked", "bypass", "resolver", "unblock", "cloudflare", "google", "adguard", "quad9", "region", "censor"))));
        C0911j c0911j23 = new C0911j("Manage profiles", AbstractC1148q.m2345h0("profile", "profiles", "user", "users", "switch", "who", "family", "avatar", "account"));
        if (!z8) {
            c0911j23 = null;
        }
        C0911j c0911j24 = new C0911j("Profile lock", AbstractC1148q.m2345h0("lock", "pin", "code", "password", "profile", "parental", "private"));
        if (!z8) {
            c0911j24 = null;
        }
        C0911j c0911j25 = c0911j23;
        C0911j c0911j26 = c0911j24;
        C0911j c0911j27 = new C0911j("AniList", AbstractC1148q.m2345h0("anilist", "account", "login", "sync"));
        C0911j c0911j28 = new C0911j("MyAnimeList", AbstractC1148q.m2345h0("mal", "myanimelist", "account", "login", "sync"));
        C0911j c0911j29 = new C0911j("Link a TV", AbstractC1148q.m2345h0("tv", "television", "pair", "pairing", "link", "connect", "sign in", "login", "android tv", "google tv", "fire tv", "firestick", "device"));
        if (z8) {
            c0911j29 = null;
        }
        m12096x(m7859A, "accounts", "Accounts & sync", AbstractC1145n.m2276j0(new C0911j[]{c0911j25, c0911j26, c0911j27, c0911j28, c0911j29, new C0911j("Sync episode progress", AbstractC1148q.m2345h0("sync", "progress", "episode", "anilist", "mal")), new C0911j("Sync watchlist with Planning", AbstractC1148q.m2345h0("sync", "watchlist", "planning", "list")), new C0911j("Discord", AbstractC1148q.m2345h0("discord", "account", "login", "presence", "status", "rich")), new C0911j("Show what you're watching", AbstractC1148q.m2345h0("discord", "presence", "status", "rich", "profile", "share")), new C0911j("Status while watching", AbstractC1148q.m2345h0("discord", "status", "online", "idle", "dnd", "do not disturb", "away"))}));
        m12096x(m7859A, "notifications", "Notifications", AbstractC4759u.m7871M(new C0911j("Notification alerts", AbstractC1148q.m2345h0("notification", "alert", "release", "airing", "reminder"))));
        m12096x(m7859A, "content", "Content", AbstractC1148q.m2345h0(new C0911j("Hide adult content", AbstractC1148q.m2345h0("adult", "nsfw", "hentai", "mature", "filter")), new C0911j("Only episodes you can watch", AbstractC1148q.m2345h0("continue watching", "home", "episode", "airing", "tomorrow", "upcoming", "hide", "schedule", "row", "week", "next episode", "caught up"))));
        C1326d m7859A2 = AbstractC4759u.m7859A();
        m7859A2.add(new C0911j("Theme presets", AbstractC1148q.m2345h0("theme", "preset", "look", "crimson", "toxic", "royal", "sakura", "cyber", "ember", "gilded", "forest", "deep sea", "midnight", "high contrast")));
        m7859A2.add(new C0911j("Background", AbstractC1148q.m2345h0("theme", "amoled", "black", "oled", "dark", "grey", "gray", "canvas")));
        m7859A2.add(new C0911j("Background image", AbstractC1148q.m2345h0("background", "wallpaper", "image", "picture", "photo", "backdrop", "anime", "custom")));
        m7859A2.add(new C0911j("Accent colour", AbstractC1148q.m2345h0("theme", "color", "colour", "accent", "monochrome", "purple", "green", "neon", "red", "blood", "blue", "cyan", "pink", "orange", "gold", "emerald", "wallpaper", "material you", "dynamic")));
        m7859A2.add(new C0911j("Custom colour", AbstractC1148q.m2345h0("custom", "color", "colour", "hex", "hue", "picker", "own", "rgb")));
        m7859A2.add(new C0911j("Colour style", AbstractC1148q.m2345h0("theme", "color", "vivid", "tonal", "neutral", "vibrant", "material")));
        m7859A2.add(new C0911j("Contrast", AbstractC1148q.m2345h0("theme", "contrast", "readability", "legibility", "low vision")));
        m7859A2.add(new C0911j("Colour anime pages by the show", AbstractC1148q.m2345h0("anime page", "detail", "show", "color", "colour", "accent", "poster", "theme")));
        m7859A2.add(new C0911j("Accent in the player", AbstractC1148q.m2345h0("player", "seek", "accent", "color", "colour")));
        m7859A2.add(new C0911j("Match app icon to theme", AbstractC1148q.m2345h0("icon", "app icon", "launcher", "home screen", "logo", "color", "colour", "accent")));
        m7859A2.add(new C0911j("Reset theme", AbstractC1148q.m2345h0("theme", "reset", "default", "restore")));
        if (z8) {
            m7859A2.add(new C0911j("Interface size", AbstractC1148q.m2345h0("size", "scale", "text", "big", "small", "zoom")));
        }
        if (z8) {
            m7859A2.add(new C0911j("Overscan", AbstractC1148q.m2345h0("overscan", "edges", "cut off", "cropped", "bounds", "margin", "border", "fit")));
        }
        m7859A2.add(new C0911j("Layout", AbstractC1148q.m2345h0("layout", "tv", "tablet", "phone", "form factor", "leanback")));
        m7859A2.add(new C0911j("Keep the bars on screen", AbstractC1148q.m2345h0("bar", "chrome", "hide", "scroll", "menu", "top", "nav", "navigation", "fade", "auto hide", "always", "pin")));
        m7859A2.add(new C0911j("Search as you type", AbstractC1148q.m2345h0("search", "suggest", "suggestion", "autocomplete", "auto suggest", "typing", "keyboard", "lag", "slow", "live", "instant", "firestick", "fire tv")));
        m7859A2.add(new C0911j("Arrange Home", AbstractC1148q.m2345h0("home", "rows", "row", "order", "reorder", "arrange", "layout", "customize", "customise", "sections", "drag", "move", "hide", "show", "for you", "trending")));
        m7859A2.add(new C0911j("Card details", AbstractC1148q.m2345h0("poster", "card", "badge", "label", "tag", "dub", "score", "rating", "star", "title", "name", "caption", "details", "cover", "artwork", "hide", "show", "new", "progress", "18+", "adult", "clean", "minimal")));
        m7859A2.add(new C0911j("Blur episode images", AbstractC1148q.m2345h0("blur", "spoiler", "thumbnail", "image")));
        m7859A2.add(new C0911j("Series logos", AbstractC1148q.m2345h0("logo", "title", "name", "wordmark", "header", "clearlogo", "text")));
        m7859A2.add(new C0911j("Time format", AbstractC1148q.m2345h0("time", "clock", "12", "24", "hour", "am", "pm", "military", "schedule")));
        if (z8) {
            m7859A2.add(new C0911j("Spoken feedback", AbstractC1148q.m2345h0("talkback", "screen reader", "accessibility", "voice")));
        }
        m12096x(m7859A, "appearance", "Appearance", AbstractC4759u.m7898t(m7859A2));
        m12096x(m7859A, "data", "Data", AbstractC1148q.m2345h0(new C0911j("Back up to a file", AbstractC1148q.m2345h0("backup", "export", "save", "transfer")), new C0911j("Restore from a backup", AbstractC1148q.m2345h0("restore", "import", "backup", "transfer")), new C0911j("Export MyAnimeList XML", AbstractC1148q.m2345h0("export", "mal", "myanimelist", "xml")), new C0911j("Video cache", AbstractC1148q.m2345h0("cache", "storage", "space", "disk", "size", "seek")), new C0911j("Clear cache", AbstractC1148q.m2345h0("cache", "clear", "storage", "space")), new C0911j("Re-download metadata", AbstractC1148q.m2345h0("metadata", "refresh", "index", "catalogue", "catalog", "update", "data", "stale")), new C0911j("Clear viewing history", AbstractC1148q.m2345h0("history", "clear", "watched", "continue"))));
        m12096x(m7859A, "app", "App", AbstractC1148q.m2345h0(new C0911j("Frog Anime version", AbstractC1148q.m2345h0("version", "build")), new C0911j("Send diagnostics", AbstractC1148q.m2345h0("diagnostics", "logs", "report", "bug"))));
        m12096x(m7859A, "about", "About", AbstractC4759u.m7871M(new C0911j("Original project", AbstractC1148q.m2345h0("anilili", "source", "upstream", "github"))));
        return AbstractC4759u.m7898t(m7859A);
    }

    /* renamed from: x */
    public static final void m12096x(C1326d c1326d, String str, String str2, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0911j c0911j = (C0911j) it.next();
            c1326d.add(new C7283n1(str, str2, (String) c0911j.f3268m, (List) c0911j.f3269n));
        }
    }

    /* renamed from: y */
    public static void m12097y(SerialDescriptor serialDescriptor) {
        AbstractC5444k.m9028h(serialDescriptor, "descriptor");
    }

    /* renamed from: z */
    public static final Long m12098z(int i8, long j8) {
        if (j8 <= 0) {
            return null;
        }
        if (((7 > i8 || i8 >= 17) ? (144 > i8 || i8 >= 154) ? null : Integer.valueOf(i8 - 144) : Integer.valueOf(i8 - 7)) != null) {
            return Long.valueOf(AbstractC3487a.m6303G((r10.intValue() * j8) / 10, 0L, j8));
        }
        return null;
    }

    /* renamed from: k */
    public abstract boolean mo12099k(AbstractC10190o abstractC10190o, C10178c c10178c, C10178c c10178c2);

    /* renamed from: l */
    public abstract boolean mo12100l(AbstractC10190o abstractC10190o, Object obj, Object obj2);

    /* renamed from: m */
    public abstract boolean mo12101m(AbstractC10190o abstractC10190o, C10189n c10189n, C10189n c10189n2);

    /* renamed from: o */
    public abstract C10178c mo12102o(AbstractC10190o abstractC10190o);

    /* renamed from: p */
    public abstract C10189n mo12103p(AbstractC10190o abstractC10190o);

    /* renamed from: s */
    public abstract void mo12104s(C10189n c10189n, C10189n c10189n2);

    /* renamed from: t */
    public abstract void mo12105t(C10189n c10189n, Thread thread);
}
