package p248c5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.layout.AbstractC6101b;
import com.anilili.data.model.CoverImage;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p009B0.AbstractC0276G;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.C1001N;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1519c;
import p070I0.AbstractC1652w0;
import p091K4.C2492k2;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p117N4.C3172c;
import p121O0.AbstractC3225m;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3622c;
import p137Q0.C3625f;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.AbstractC3823R1;
import p150R4.AbstractC3918m0;
import p150R4.C3846X0;
import p150R4.C3859a1;
import p150R4.C3861a3;
import p150R4.C3866b3;
import p150R4.C3870c2;
import p150R4.C3878e0;
import p150R4.C3883f0;
import p150R4.C3887g;
import p150R4.C3909k1;
import p150R4.C3922n;
import p159S4.C4134b0;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p162T.C4417r2;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5148m0;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p235b1.C6307i;
import p239b5.C6371W;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p282g5.AbstractC7502h;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p282g5.AbstractC7508n;
import p282g5.C7503i;
import p282g5.C7511q;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.C10505M;
import p359p0.C10519a0;
import p359p0.C10548x;
import p399u.AbstractC11168W;
import p407v.AbstractC11365d;
import p407v.C11363c;
import p407v.C11368e0;
import p408v0.C11428g;
import p415w.C11700w;
import p425x0.InterfaceC11884a;
import p442z0.AbstractC12295c;

/* renamed from: c5.I */
/* loaded from: classes3.dex */
public abstract class AbstractC6526I {

    /* renamed from: a */
    public static final C10505M f26356a;

    /* renamed from: b */
    public static final C10505M f26357b;

    /* renamed from: c */
    public static final long f26358c;

    /* renamed from: d */
    public static final long f26359d;

    /* renamed from: e */
    public static final C10519a0 f26360e;

    /* renamed from: f */
    public static final float f26361f;

    /* renamed from: g */
    public static final C11368e0 f26362g;

    /* renamed from: h */
    public static final C11368e0 f26363h;

    static {
        Float valueOf = Float.valueOf(0.0f);
        long j8 = C10548x.f44714b;
        C0911j c0911j = new C0911j(valueOf, new C10548x(C10548x.m17061c(0.18f, j8)));
        Float valueOf2 = Float.valueOf(0.22f);
        long j9 = C10548x.f44720h;
        f26356a = C2792A.m5119z(new C0911j[]{c0911j, new C0911j(valueOf2, new C10548x(j9))}, 0.0f, 0.0f, 14);
        f26357b = C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(j9)), new C0911j(Float.valueOf(0.28f), new C10548x(C10548x.m17061c(0.62f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.94f, j8)))}, 0.0f, 0.0f, 14);
        f26358c = AbstractC3488b.m6368I(16);
        f26359d = AbstractC3488b.m6368I(11);
        f26360e = new C10519a0(2, C10548x.m17061c(0.7f, j8));
        f26361f = 380;
        f26362g = AbstractC11365d.m18586q(0.62f, 200.0f, 4, null);
        f26363h = AbstractC11365d.m18586q(0.55f, 400.0f, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0298  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11456a(Media media, boolean z8, String str, InterfaceC7738q interfaceC7738q, C6535S c6535s, boolean z9, boolean z10, Integer num, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        C6535S c6535s2;
        int i11;
        boolean z11;
        int i12;
        int i13;
        C1386i c1386i;
        Integer num2;
        final C6535S c6535s3;
        C7735n c7735n;
        Media media2;
        C6535S c6535s4;
        boolean z12;
        boolean z13;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(838420575);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8524i(media) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8520g(str) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q2.m8520g(interfaceC7738q2) ? 2048 : 1024;
        } else {
            interfaceC7738q2 = interfaceC7738q;
        }
        int i14 = i9 & 16;
        if (i14 != 0) {
            i10 |= 24576;
        } else if ((i8 & 24576) == 0) {
            c6535s2 = c6535s;
            i10 |= c5155q2.m8520g(c6535s2) ? 16384 : 8192;
            i11 = i9 & 32;
            if (i11 == 0) {
                i10 |= 196608;
            } else if ((196608 & i8) == 0) {
                z11 = z9;
                i10 |= c5155q2.m8522h(z11) ? 131072 : 65536;
                if ((i8 & 1572864) == 0) {
                    i10 |= c5155q2.m8522h(z10) ? 1048576 : 524288;
                }
                if ((i8 & 12582912) == 0) {
                    i10 |= c5155q2.m8520g(num) ? 8388608 : 4194304;
                }
                i12 = i10;
                if ((i12 & 4793491) == 4793490 || !c5155q2.m8487E()) {
                    C7735n c7735n2 = C7735n.f31624m;
                    C6535S c6535s5 = i14 != 0 ? null : c6535s2;
                    if (i11 != 0) {
                        z11 = false;
                    }
                    float f8 = 16;
                    C1519c m9664c = AbstractC5852a.m9664c(f8, 0.0f, f8, 0.0f, 10);
                    C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                    long j8 = ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a;
                    C6535S c6535s6 = c6535s5;
                    InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
                    boolean z14 = z11;
                    InterfaceC7738q m6848a = AbstractC3682f.m6848a(interfaceC7738q3, z14, m9664c, AbstractC3682f.f13375e, c5155q2, ((i12 >> 9) & 14) | 3072 | ((i12 >> 12) & 112), 0);
                    float f9 = 14;
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC8970b.m15013Q(m6848a, f9, m9664c), m9664c);
                    C4370i0 c4370i0 = AbstractC7504j.m13023a(c5155q2).f30948a;
                    C2792A c2792a = AbstractC10513V.f44630a;
                    InterfaceC7738q m7099c = AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N, c4370i0.f16751G, c2792a), (float) 1.5d, C10548x.m17061c(0.85f, j8), m9664c), j8);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    i13 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m7099c);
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
                    if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
                    }
                    C1386i c1386i4 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                    C6076b c6076b = C6076b.f24403a;
                    c5155q2.m8506Y(117427636);
                    c5155q2.m8506Y(-1243140003);
                    if (media == null) {
                        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
                        int i15 = c5155q2.f20740P;
                        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n2);
                        c5155q2.m8513c0();
                        if (c5155q2.f20739O) {
                            c5155q2.m8532m(c1388j);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
                        AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                        if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i15))) {
                            AbstractC10303E.m16437A(i15, c5155q2, i15, c1386i);
                        }
                        AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                        m11468m(z8, 0L, c5155q2, ((i12 >> 3) & 14) | 48);
                        c5155q2.m8506Y(1655644631);
                        if (str != null) {
                            C5115V0 c5115v02 = AbstractC4277M3.f16205a;
                            z13 = false;
                            num2 = num;
                            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(c7735n2, 28, f9), AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v02)).f16151l, c5155q, ((i12 >> 6) & 14) | 48, 0, 65016);
                            AbstractC4237E3.m7395b("Tap to try again", null, ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a, 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v02)).f16153n, c5155q, 196614, 0, 65498);
                            c5155q2 = c5155q;
                        } else {
                            num2 = num;
                            z13 = false;
                        }
                        c5155q2.m8536q(z13);
                        c5155q2.m8536q(true);
                        c5155q2.m8536q(z13);
                        c5155q2.m8536q(z13);
                        media2 = media;
                        c6535s3 = c6535s6;
                    } else {
                        num2 = num;
                        c5155q2.m8536q(false);
                        String best = media.getCoverImage().getBest();
                        C1001N c1001n = C1029i.f3679a;
                        FillElement fillElement = AbstractC6079e.f24408c;
                        AbstractC7585p.m13184c(best, null, fillElement, null, c1001n, c5155q, 1573296, 4024);
                        AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, f26356a), c5155q, 6);
                        float f10 = 5;
                        long j9 = j8;
                        AbstractC4237E3.m7395b(AbstractC5147m.m8443n("FROG // ", z10 ? "MANGA" : "ANIME", " ROULETTE"), AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10201l(c6076b.mo590a(c7735n2, C7723b.f31600n), 0.0f, 12, 0.0f, 0.0f, 13), AbstractC5852a.m9662a(f10)), C10548x.m17061c(0.82f, C10548x.f44714b), c2792a), 1, C10548x.m17061c(0.8f, j8), AbstractC5852a.m9662a(f10)), 9, 4), j9, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 196608, 0, 65496);
                        c5155q2 = c5155q;
                        c5155q2.m8506Y(-1243083890);
                        c6535s3 = c6535s6;
                        if (c6535s3 != null) {
                            c5155q2.m8506Y(5004770);
                            int i16 = i12 & 57344;
                            boolean z15 = i16 == 16384;
                            Object m8497O = c5155q2.m8497O();
                            C5112U c5112u = C5145l.f20694a;
                            if (z15 || m8497O == c5112u) {
                                m8497O = new C6547l(c6535s3, 2);
                                c5155q2.m8525i0(m8497O);
                            }
                            c5155q2.m8536q(false);
                            InterfaceC7738q m10266a = AbstractC6096a.m10266a(fillElement, (InterfaceC5042c) m8497O);
                            if (C10333c.m16533f(((C10333c) c6535s3.f26396a.m18567d()).f44133a) < 0.0f) {
                                j9 = AbstractC7504j.f30960a;
                            }
                            AbstractC0254s.m583a(AbstractC6065a.m10176b(m10266a, j9, c2792a), c5155q2, 0);
                            String str2 = z10 ? "READ" : "WATCH";
                            c5155q2.m8506Y(-1243069623);
                            long j10 = z10 ? ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a : AbstractC7504j.f30962c;
                            c5155q2.m8536q(false);
                            c5155q2.m8506Y(5004770);
                            boolean z16 = i16 == 16384;
                            Object m8497O2 = c5155q2.m8497O();
                            if (z16 || m8497O2 == c5112u) {
                                final int i17 = 0;
                                m8497O2 = new InterfaceC5040a() { // from class: c5.n
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i17) {
                                            case 0:
                                                float m11477a = c6535s3.m11477a();
                                                if (m11477a < 0.0f) {
                                                    m11477a = 0.0f;
                                                }
                                                return Float.valueOf(m11477a);
                                            default:
                                                float f11 = -c6535s3.m11477a();
                                                if (f11 < 0.0f) {
                                                    f11 = 0.0f;
                                                }
                                                return Float.valueOf(f11);
                                        }
                                    }
                                };
                                c5155q2.m8525i0(m8497O2);
                            }
                            c5155q2.m8536q(false);
                            c7735n = c7735n2;
                            float f11 = 20;
                            float f12 = 30;
                            m11466k(str2, j10, -18.0f, (InterfaceC5040a) m8497O2, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31599m), f11, f12, 0.0f, 0.0f, 12), c5155q2, 0);
                            long j11 = AbstractC7504j.f30960a;
                            c5155q2.m8506Y(5004770);
                            boolean z17 = i16 == 16384;
                            Object m8497O3 = c5155q2.m8497O();
                            if (z17 || m8497O3 == c5112u) {
                                final int i18 = 1;
                                m8497O3 = new InterfaceC5040a() { // from class: c5.n
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        switch (i18) {
                                            case 0:
                                                float m11477a = c6535s3.m11477a();
                                                if (m11477a < 0.0f) {
                                                    m11477a = 0.0f;
                                                }
                                                return Float.valueOf(m11477a);
                                            default:
                                                float f112 = -c6535s3.m11477a();
                                                if (f112 < 0.0f) {
                                                    f112 = 0.0f;
                                                }
                                                return Float.valueOf(f112);
                                        }
                                    }
                                };
                                c5155q2.m8525i0(m8497O3);
                            }
                            c5155q2.m8536q(false);
                            m11466k("SKIP", j11, 18.0f, (InterfaceC5040a) m8497O3, AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31601o), 0.0f, f12, f11, 0.0f, 9), c5155q2, 438);
                        } else {
                            c7735n = c7735n2;
                        }
                        c5155q2.m8536q(false);
                        media2 = media;
                        m11457b(media2, num2, c6076b.mo590a(c7735n, C7723b.f31605s), c5155q2, (i12 & 14) | ((i12 >> 18) & 112));
                        c5155q2.m8536q(false);
                    }
                    c5155q2.m8536q(true);
                    c6535s4 = c6535s3;
                    z12 = z14;
                } else {
                    c5155q2.m8500S();
                    media2 = media;
                    num2 = num;
                    c6535s4 = c6535s2;
                    z12 = z11;
                }
                m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3866b3(media2, z8, str, interfaceC7738q, c6535s4, z12, z10, num2, i8, i9);
                    return;
                }
                return;
            }
            z11 = z9;
            if ((i8 & 1572864) == 0) {
            }
            if ((i8 & 12582912) == 0) {
            }
            i12 = i10;
            if ((i12 & 4793491) == 4793490) {
            }
            C7735n c7735n22 = C7735n.f31624m;
            if (i14 != 0) {
            }
            if (i11 != 0) {
            }
            float f82 = 16;
            C1519c m9664c2 = AbstractC5852a.m9664c(f82, 0.0f, f82, 0.0f, 10);
            C5115V0 c5115v03 = AbstractC4380k0.f16860a;
            long j82 = ((C4370i0) c5155q2.m8530l(c5115v03)).f16768a;
            C6535S c6535s62 = c6535s5;
            InterfaceC7738q interfaceC7738q32 = interfaceC7738q2;
            boolean z142 = z11;
            InterfaceC7738q m6848a2 = AbstractC3682f.m6848a(interfaceC7738q32, z142, m9664c2, AbstractC3682f.f13375e, c5155q2, ((i12 >> 9) & 14) | 3072 | ((i12 >> 12) & 112), 0);
            float f92 = 14;
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC8970b.m15013Q(m6848a2, f92, m9664c2), m9664c2);
            C4370i0 c4370i02 = AbstractC7504j.m13023a(c5155q2).f30948a;
            C2792A c2792a2 = AbstractC10513V.f44630a;
            InterfaceC7738q m7099c2 = AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N2, c4370i02.f16751G, c2792a2), (float) 1.5d, C10548x.m17061c(0.85f, j82), m9664c2), j82);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
            i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m7099c2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            C1386i c1386i22 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i22, c5155q2, m587e2);
            C1386i c1386i32 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i32, c5155q2, m8533n3);
            c1386i = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
            C1386i c1386i42 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c3);
            C6076b c6076b2 = C6076b.f24403a;
            c5155q2.m8506Y(117427636);
            c5155q2.m8506Y(-1243140003);
            if (media == null) {
            }
            c5155q2.m8536q(true);
            c6535s4 = c6535s3;
            z12 = z142;
            m8541v = c5155q2.m8541v();
            if (m8541v != null) {
            }
        }
        c6535s2 = c6535s;
        i11 = i9 & 32;
        if (i11 == 0) {
        }
        z11 = z9;
        if ((i8 & 1572864) == 0) {
        }
        if ((i8 & 12582912) == 0) {
        }
        i12 = i10;
        if ((i12 & 4793491) == 4793490) {
        }
        C7735n c7735n222 = C7735n.f31624m;
        if (i14 != 0) {
        }
        if (i11 != 0) {
        }
        float f822 = 16;
        C1519c m9664c22 = AbstractC5852a.m9664c(f822, 0.0f, f822, 0.0f, 10);
        C5115V0 c5115v032 = AbstractC4380k0.f16860a;
        long j822 = ((C4370i0) c5155q2.m8530l(c5115v032)).f16768a;
        C6535S c6535s622 = c6535s5;
        InterfaceC7738q interfaceC7738q322 = interfaceC7738q2;
        boolean z1422 = z11;
        InterfaceC7738q m6848a22 = AbstractC3682f.m6848a(interfaceC7738q322, z1422, m9664c22, AbstractC3682f.f13375e, c5155q2, ((i12 >> 9) & 14) | 3072 | ((i12 >> 12) & 112), 0);
        float f922 = 14;
        InterfaceC7738q m16047N22 = AbstractC10102f.m16047N(AbstractC8970b.m15013Q(m6848a22, f922, m9664c22), m9664c22);
        C4370i0 c4370i022 = AbstractC7504j.m13023a(c5155q2).f30948a;
        C2792A c2792a22 = AbstractC10513V.f44630a;
        InterfaceC7738q m7099c22 = AbstractC3918m0.m7099c(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N22, c4370i022.f16751G, c2792a22), (float) 1.5d, C10548x.m17061c(0.85f, j822), m9664c22), j822);
        InterfaceC0997J m587e22 = AbstractC0254s.m587e(C7723b.f31603q, false);
        i13 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n32 = c5155q2.m8533n();
        InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q2, m7099c22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        C1386i c1386i222 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i222, c5155q2, m587e22);
        C1386i c1386i322 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i322, c5155q2, m8533n32);
        c1386i = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
        C1386i c1386i422 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i422, c5155q2, m13360c32);
        C6076b c6076b22 = C6076b.f24403a;
        c5155q2.m8506Y(117427636);
        c5155q2.m8506Y(-1243140003);
        if (media == null) {
        }
        c5155q2.m8536q(true);
        c6535s4 = c6535s3;
        z12 = z1422;
        m8541v = c5155q2.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final void m11457b(Media media, Integer num, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        Media media2;
        int i9;
        boolean z8;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1940696079);
        if ((i8 & 6) == 0) {
            media2 = media;
            i9 = (c5155q2.m8524i(media2) ? 4 : 2) | i8;
        } else {
            media2 = media;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(num) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f8 = 18;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6065a.m10175a(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), f26357b), f8, 56, f8, f8);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10200k);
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
            int i11 = i9;
            AbstractC3489c.m6469l(media2.getTitle().getPreferred(), C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16145f, 0L, 0L, C4871t.f19471r, null, 0L, f26360e, null, 0, 0L, null, 16769019), 2, null, C10548x.f44717e, f26358c, 0L, c5155q2, 221568, 72);
            m11462g(media2, num, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), c5155q2, (i11 & 14) | 3072 | (i11 & 112));
            List m2326l1 = AbstractC1147p.m2326l1(media.getGenres(), 3);
            c5155q2.m8506Y(-1241750804);
            if (!m2326l1.isEmpty()) {
                m11461f(m2326l1, AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13), c5155q2, 48);
            }
            c5155q2.m8536q(false);
            String description = media.getDescription();
            c5155q2.m8506Y(5004770);
            boolean m8520g = c5155q2.m8520g(description);
            Object m8497O = c5155q2.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                String description2 = media.getDescription();
                m8497O = null;
                if (description2 != null && !AbstractC7049p.m12354c1(description2)) {
                    List m12359h1 = AbstractC7049p.m12359h1(AbstractC8939a.m14907a("\\n{2,}").m12327g(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC8939a.m14907a("<[^>]*>").m12327g(AbstractC8939a.m14907a("(?i)<br\\s*/?>").m12327g(description2, "\n"), ""), "&quot;", "\"", false), "&#039;", "'", false), "&amp;", "&", false), "\n"));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : m12359h1) {
                        String obj2 = AbstractC7049p.m12333E1((String) obj).toString();
                        if (!AbstractC7056w.m12391I0(obj2, "(Source:", true) && !AbstractC7056w.m12391I0(obj2, "Source:", true)) {
                            arrayList.add(obj);
                        }
                    }
                    String obj3 = AbstractC7049p.m12333E1(AbstractC1147p.m2306R0(arrayList, "\n", null, null, 0, null, null, 62)).toString();
                    if (obj3.length() > 0) {
                        m8497O = obj3;
                    }
                }
                c5155q2.m8525i0(m8497O);
            }
            String str = (String) m8497O;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1241743647);
            if (str != null) {
                z8 = true;
                AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), C10548x.m17061c(0.78f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 3, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q, 432, 3120, 55288);
                c5155q2 = c5155q;
            } else {
                z8 = true;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(z8);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n(media, num, interfaceC7738q, i8, 14);
        }
    }

    /* renamed from: c */
    public static final void m11458c(C6542g c6542g, C6535S c6535s, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, boolean z8, Map map, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C0900B c0900b;
        C10257p c10257p;
        Object obj;
        C10207e c10207e;
        InterfaceC5042c interfaceC5042c2;
        InterfaceC5040a interfaceC5040a2;
        Object obj2;
        Object c6560y;
        C6542g c6542g2;
        Object obj3;
        InterfaceC5122Z interfaceC5122Z;
        int i9;
        int i10;
        InterfaceC5042c interfaceC5042c3;
        C6535S c6535s2;
        Media media;
        boolean z9;
        InterfaceC7738q m5612a;
        Map map2;
        Integer num;
        C6535S c6535s3;
        C6542g c6542g3 = c6542g;
        c5155q.m8509a0(190888240);
        int i11 = i8 | (c5155q.m8524i(c6542g3) ? 4 : 2) | (c5155q.m8520g(c6535s) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c) ? 2048 : 1024) | (c5155q.m8522h(z8) ? 16384 : 8192) | (c5155q.m8524i(map) ? 131072 : 65536) | (c5155q.m8520g(interfaceC7738q) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6542g2 = c6542g3;
            map2 = map;
        } else {
            Media media2 = c6542g3.f26432a;
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8497O == obj4) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e2 = ((C5171y) m8497O).f20858m;
            InterfaceC11884a interfaceC11884a = (InterfaceC11884a) c5155q.m8530l(AbstractC1652w0.f5730j);
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            c5155q.m8506Y(-1746271574);
            int i12 = i11 & 112;
            int i13 = i11 & 7168;
            boolean m8524i = c5155q.m8524i(c10207e2) | (i12 == 32) | (i13 == 2048);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj4) {
                m8497O2 = new C3510a(c10207e2, c6535s, interfaceC5042c, 18);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1746271574);
            int i14 = i11 & 896;
            boolean m8524i2 = (i14 == 256) | (i12 == 32) | c5155q.m8524i(c10207e2);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj4) {
                m8497O3 = new C2492k2(c10207e2, c6535s, interfaceC5040a, 16);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O3;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj4) {
                m507h = AbstractC0203L.m520u(c5155q);
            }
            C10257p c10257p2 = (C10257p) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj4) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            C0900B c0900b2 = C0900B.f3255a;
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj4) {
                m8497O4 = new C6552q(c10257p2, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q, c0900b2);
            c5155q.m8506Y(5004770);
            boolean z10 = i12 == 32;
            Object m8497O5 = c5155q.m8497O();
            if (z10 || m8497O5 == obj4) {
                m8497O5 = new C6547l(c6535s, 0);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10276a = AbstractC6101b.m10276a(interfaceC7738q, (InterfaceC5042c) m8497O5);
            c5155q.m8506Y(-1224400529);
            boolean m8524i3 = c5155q.m8524i(media2) | c5155q.m8520g(interfaceC5040a3) | c5155q.m8520g(interfaceC5042c4) | c5155q.m8524i(c6542g3) | (i14 == 256);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i3 || m8497O6 == obj4) {
                c0900b = c0900b2;
                c10257p = c10257p2;
                obj = obj4;
                c10207e = c10207e2;
                m8497O6 = new C6553r(media2, interfaceC5040a3, interfaceC5042c4, c6542g3, interfaceC5040a);
                media2 = media2;
                c6542g3 = c6542g3;
                interfaceC5042c2 = interfaceC5042c4;
                interfaceC5040a2 = interfaceC5040a;
                obj2 = interfaceC5040a3;
                c5155q.m8525i0(m8497O6);
            } else {
                c0900b = c0900b2;
                c10257p = c10257p2;
                interfaceC5042c2 = interfaceC5042c4;
                interfaceC5040a2 = interfaceC5040a;
                obj = obj4;
                obj2 = interfaceC5040a3;
                c10207e = c10207e2;
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10257b = AbstractC6093a.m10257b(AbstractC6097a.m10269b(m10276a, (InterfaceC5042c) m8497O6), c10257p);
            c5155q.m8506Y(5004770);
            Object m8497O7 = c5155q.m8497O();
            if (m8497O7 == obj) {
                m8497O7 = new C6371W(1, interfaceC5122Z2);
                c5155q.m8525i0(m8497O7);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10184c = AbstractC6070f.m10184c(AbstractC6093a.m10258c(m10257b, (InterfaceC5042c) m8497O7), false, 3);
            if (media2 == null) {
                c5155q.m8506Y(217895690);
                c5155q.m8506Y(-1633490746);
                boolean m8524i4 = c5155q.m8524i(c6542g3) | (i14 == 256);
                Object m8497O8 = c5155q.m8497O();
                if (m8524i4 || m8497O8 == obj) {
                    m8497O8 = new C6555t(c6542g3, interfaceC5040a2, null);
                    c5155q.m8525i0(m8497O8);
                }
                c5155q.m8536q(false);
                m5612a = new SuspendPointerInputElement(c6542g3.f26435d, null, null, (InterfaceC5044e) m8497O8, 6);
                c5155q.m8536q(false);
                c6535s2 = c6535s;
                c6542g2 = c6542g3;
                media = media2;
                interfaceC5122Z = interfaceC5122Z2;
                z9 = false;
                i9 = -1633490746;
                i10 = 57344;
            } else {
                c5155q.m8506Y(218222151);
                Integer valueOf = Integer.valueOf(media2.getId());
                c5155q.m8506Y(-1224400529);
                boolean m8524i5 = (i12 == 32) | c5155q.m8524i(c10207e) | (i14 == 256) | (i13 == 2048) | c5155q.m8524i(media2) | c5155q.m8524i(interfaceC11884a);
                Object m8497O9 = c5155q.m8497O();
                if (m8524i5 || m8497O9 == obj) {
                    Object obj5 = obj2;
                    Media media3 = media2;
                    c6542g2 = c6542g3;
                    obj3 = obj5;
                    interfaceC5122Z = interfaceC5122Z2;
                    i9 = -1633490746;
                    i10 = 57344;
                    interfaceC5042c3 = interfaceC5042c2;
                    c6560y = new C6560y(c6535s, c10207e, interfaceC5040a2, interfaceC5042c, media3, interfaceC11884a, null);
                    c6535s2 = c6535s;
                    media2 = media3;
                    c5155q.m8525i0(c6560y);
                } else {
                    c6535s2 = c6535s;
                    c6542g2 = c6542g3;
                    obj3 = obj2;
                    c6560y = m8497O9;
                    interfaceC5122Z = interfaceC5122Z2;
                    i9 = -1633490746;
                    i10 = 57344;
                    interfaceC5042c3 = interfaceC5042c2;
                }
                c5155q.m8536q(false);
                SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement(valueOf, null, null, (InterfaceC5044e) c6560y, 6);
                Integer valueOf2 = Integer.valueOf(media2.getId());
                c5155q.m8506Y(i9);
                boolean m8520g = c5155q.m8520g(interfaceC5042c3) | c5155q.m8524i(media2);
                Object m8497O10 = c5155q.m8497O();
                if (m8520g || m8497O10 == obj) {
                    m8497O10 = new C6561z(interfaceC5042c3, media2, null);
                    c5155q.m8525i0(m8497O10);
                }
                c5155q.m8536q(false);
                InterfaceC7738q m595a = AbstractC0276G.m595a(suspendPointerInputElement, valueOf2, (InterfaceC5044e) m8497O10);
                c5155q.m8506Y(-1224400529);
                boolean m8524i6 = c5155q.m8524i(media2) | ((i11 & i10) == 16384) | c5155q.m8520g(interfaceC5042c3) | c5155q.m8520g(obj3);
                Object m8497O11 = c5155q.m8497O();
                if (m8524i6 || m8497O11 == obj) {
                    Object c4134b0 = new C4134b0(media2, interfaceC5042c3, obj3, z8, 1);
                    media = media2;
                    c5155q.m8525i0(c4134b0);
                    m8497O11 = c4134b0;
                } else {
                    media = media2;
                }
                z9 = false;
                c5155q.m8536q(false);
                m5612a = AbstractC3225m.m5612a(m595a, false, (InterfaceC5042c) m8497O11);
                c5155q.m8536q(false);
            }
            InterfaceC7738q mo483j = m10184c.mo483j(m5612a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, z9);
            int i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a4 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a4);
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
            Media media4 = c6542g2.f26433b;
            c5155q.m8504W(1105289578, media4 != null ? Integer.valueOf(media4.getId()) : null);
            c5155q.m8506Y(1849434622);
            Object m8497O12 = c5155q.m8497O();
            if (m8497O12 == obj) {
                m8497O12 = AbstractC11365d.m18570a(0.0f);
                c5155q.m8525i0(m8497O12);
            }
            C11363c c11363c = (C11363c) m8497O12;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8524i7 = c5155q.m8524i(c11363c);
            Object m8497O13 = c5155q.m8497O();
            if (m8524i7 || m8497O13 == obj) {
                m8497O13 = new C6518A(c11363c, null);
                c5155q.m8525i0(m8497O13);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O13, c5155q, c0900b);
            Media media5 = c6542g2.f26433b;
            if (media5 != null) {
                map2 = map;
                num = (Integer) map2.get(Integer.valueOf(media5.getId()));
            } else {
                map2 = map;
                num = null;
            }
            FillElement fillElement = AbstractC6079e.f24408c;
            c5155q.m8506Y(i9);
            boolean m8524i8 = (i12 == 32) | c5155q.m8524i(c11363c);
            Object m8497O14 = c5155q.m8497O();
            if (m8524i8 || m8497O14 == obj) {
                m8497O14 = new C0163k(c6535s2, 29, c11363c);
                c5155q.m8525i0(m8497O14);
            }
            c5155q.m8536q(false);
            int i16 = (i11 << 6) & 3670016;
            m11456a(media5, c6542g2.f26434c, null, AbstractC6096a.m10266a(fillElement, (InterfaceC5042c) m8497O14), null, false, z8, num, c5155q, i16 | 384, 48);
            c5155q.m8536q(false);
            C3172c c3172c = c6542g2.f26435d;
            String m5556e = c3172c != null ? c3172c.m5556e(null) : null;
            Integer num2 = media != null ? (Integer) map2.get(Integer.valueOf(media.getId())) : null;
            boolean z11 = m6847i && ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            c5155q.m8506Y(5004770);
            boolean z12 = i12 == 32;
            Object m8497O15 = c5155q.m8497O();
            if (z12 || m8497O15 == obj) {
                c6535s3 = c6535s;
                m8497O15 = new C6547l(c6535s3, 1);
                c5155q.m8525i0(m8497O15);
            } else {
                c6535s3 = c6535s;
            }
            c5155q.m8536q(false);
            m11456a(media, c6542g2.f26434c, m5556e, AbstractC6096a.m10266a(fillElement, (InterfaceC5042c) m8497O15), c6535s3, z11, z8, num2, c5155q, ((i11 << 9) & i10) | i16, 0);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6548m(c6542g2, c6535s, interfaceC5040a, interfaceC5042c, z8, map2, interfaceC7738q, i8);
        }
    }

    /* renamed from: d */
    public static final void m11459d(InterfaceC5040a interfaceC5040a, boolean z8, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1747247046);
        int i10 = i8 | (c5155q2.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            i9 = i8;
        } else {
            long j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            float f8 = 9;
            C1519c m9662a = AbstractC5852a.m9662a(f8);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 12, 6), m9662a), C10548x.m17061c(0.82f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.62f, j8), m9662a), 10, 0.0f, 2, 0.0f, 10);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i11 = c5155q2.f20740P;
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC3823R1.m7054b((i10 & 112) | 6, 0, c5155q2, AbstractC6079e.m10221l(c7735n, 26), z8);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n, f8));
            String concat = "FROG ROULETTE // ".concat(z8 ? "MANGA" : "ANIME");
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, 0L, 0L, null, null, AbstractC3488b.m6367H(1.8d), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19471r;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(concat, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j8, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q2, 196608, 0, 65496);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            c5155q2 = c5155q;
            i9 = i8;
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10221l(c7735n, 44), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q2, 6, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(601285499, new C3846X0(m6858c, 4), c5155q2), c5155q2, (i10 & 14) | 196608, 20);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3909k1(interfaceC5040a, z8, i9, 2);
        }
    }

    /* renamed from: e */
    public static final void m11460e(String str, C5155q c5155q, int i8) {
        c5155q.m8509a0(1923358065);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1519c m9662a = AbstractC5852a.m9662a(7);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o;
            C4871t c4871t = C4871t.f19474u;
            long j8 = C10548x.f44717e;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(C7735n.f31624m, m9662a), C10548x.m17061c(0.4f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.18f, j8), m9662a), 10, 4), C10548x.m17061c(0.92f, j8), 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, (i9 & 14) | 196992, 3072, 57304);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 4, str);
        }
    }

    /* renamed from: f */
    public static final void m11461f(List list, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(1506478842);
        if ((((c5155q.m8524i(list) ? 4 : 2) | i8) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = C6521D.f26334a;
                c5155q.m8525i0(m8497O);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
            c5155q.m8536q(false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c5155q.m8506Y(-2026001942);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m11460e((String) it.next(), c5155q, 0);
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(list, interfaceC7738q, i8, 13);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x00ae, code lost:
    
        if (r8.equals("ONA") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x00b7, code lost:
    
        if (r8.equals("TV") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00a2, code lost:
    
        if (r8.equals("OVA") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00a5, code lost:
    
        r8 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0171  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11462g(final Media media, final Integer num, final long j8, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        String str;
        String str2;
        ArrayList m2317c1;
        String str3;
        c5155q.m8509a0(968301428);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(media) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(num) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8518f(j8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Integer averageScore = media.getAverageScore();
            String str4 = null;
            if (averageScore == null || averageScore.intValue() <= 0) {
                averageScore = null;
            }
            String format = media.getFormat();
            if (format != null) {
                switch (format.hashCode()) {
                    case -2113236897:
                        if (format.equals("TV_SHORT")) {
                            str = "TV Short";
                            break;
                        }
                        Locale locale = Locale.ROOT;
                        str = format.toLowerCase(locale);
                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                        if (str.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String valueOf = String.valueOf(str.charAt(0));
                            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = valueOf.toUpperCase(locale);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                            sb.append((Object) upperCase);
                            String substring = str.substring(1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            sb.append(substring);
                            str = sb.toString();
                            break;
                        }
                        break;
                    case -1290482535:
                        if (format.equals("SPECIAL")) {
                            str = "Special";
                            break;
                        }
                        Locale locale2 = Locale.ROOT;
                        str = format.toLowerCase(locale2);
                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                        if (str.length() > 0) {
                        }
                        break;
                    case 2690:
                        str3 = "TV";
                        break;
                    case 78402:
                        str3 = "ONA";
                        break;
                    case 78650:
                        str3 = "OVA";
                        break;
                    case 73549584:
                        if (format.equals("MOVIE")) {
                            str = "Movie";
                            break;
                        }
                        Locale locale22 = Locale.ROOT;
                        str = format.toLowerCase(locale22);
                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                        if (str.length() > 0) {
                        }
                        break;
                    case 73725445:
                        if (format.equals("MUSIC")) {
                            str = "Music";
                            break;
                        }
                        Locale locale222 = Locale.ROOT;
                        str = format.toLowerCase(locale222);
                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                        if (str.length() > 0) {
                        }
                        break;
                    default:
                        Locale locale2222 = Locale.ROOT;
                        str = format.toLowerCase(locale2222);
                        AbstractC5444k.m9027g(str, "toLowerCase(...)");
                        if (str.length() > 0) {
                        }
                        break;
                }
            } else {
                str = null;
            }
            Integer seasonYear = media.getSeasonYear();
            if (seasonYear == null) {
                FuzzyDate startDate = media.getStartDate();
                seasonYear = startDate != null ? startDate.getYear() : null;
            }
            Integer episodes = media.getEpisodes();
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            Integer episode = nextAiringEpisode != null ? nextAiringEpisode.getEpisode() : null;
            if (episodes == null) {
                if (episode != null) {
                    int intValue = episode.intValue() - 1;
                    Integer valueOf2 = Integer.valueOf(intValue);
                    if (intValue > 0) {
                        episodes = valueOf2;
                    }
                }
                episodes = null;
            }
            String num2 = seasonYear != null ? seasonYear.toString() : null;
            if (episodes != null) {
                if (episodes.intValue() <= 1) {
                    episodes = null;
                }
                if (episodes != null) {
                    str2 = AbstractC0203L.m511l(episodes.intValue(), " eps");
                    ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{str, num2, str2});
                    if (num != null) {
                        Integer num3 = num.intValue() > 0 ? num : null;
                        if (num3 != null) {
                            str4 = AbstractC0203L.m511l(num3.intValue(), " chapters");
                        }
                    }
                    m2317c1 = AbstractC1147p.m2317c1(m2276j0, AbstractC1148q.m2347j0(str4));
                    if (!m2317c1.isEmpty() && averageScore == null) {
                        C5154p0 m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            final int i10 = 0;
                            m8541v.f20721d = new InterfaceC5044e() { // from class: c5.i
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj, Object obj2) {
                                    switch (i10) {
                                        case 0:
                                            ((Integer) obj2).getClass();
                                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                            long j9 = j8;
                                            InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                                            AbstractC6526I.m11462g(media, num, j9, interfaceC7738q2, (C5155q) obj, m8587h0);
                                            break;
                                        default:
                                            ((Integer) obj2).getClass();
                                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                            long j10 = j8;
                                            InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
                                            AbstractC6526I.m11462g(media, num, j10, interfaceC7738q3, (C5155q) obj, m8587h02);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    AbstractC12295c.m19524a(interfaceC7738q, null, false, AbstractC6929b.m12224b(-1178931894, new C6522E(m2317c1, averageScore, C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, 0L, 0L, C4871t.f19474u, null, 0L, null, null, 0, 0L, null, 16777211), j8, AbstractC5427e.m8899L(c5155q)), c5155q), c5155q, ((i9 >> 9) & 14) | 3072, 6);
                }
            }
            str2 = null;
            ArrayList m2276j02 = AbstractC1145n.m2276j0(new String[]{str, num2, str2});
            if (num != null) {
            }
            m2317c1 = AbstractC1147p.m2317c1(m2276j02, AbstractC1148q.m2347j0(str4));
            if (!m2317c1.isEmpty()) {
            }
            AbstractC12295c.m19524a(interfaceC7738q, null, false, AbstractC6929b.m12224b(-1178931894, new C6522E(m2317c1, averageScore, C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m, 0L, 0L, C4871t.f19474u, null, 0L, null, null, 0, 0L, null, 16777211), j8, AbstractC5427e.m8899L(c5155q)), c5155q), c5155q, ((i9 >> 9) & 14) | 3072, 6);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 1;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: c5.i
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    switch (i11) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            long j9 = j8;
                            InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                            AbstractC6526I.m11462g(media, num, j9, interfaceC7738q2, (C5155q) obj, m8587h0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            long j10 = j8;
                            InterfaceC7738q interfaceC7738q3 = interfaceC7738q;
                            AbstractC6526I.m11462g(media, num, j10, interfaceC7738q3, (C5155q) obj, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: h */
    public static final void m11463h(final String str, final boolean z8, final C6928a c6928a, C5155q c5155q, final int i8) {
        int i9;
        C6928a c6928a2;
        c5155q.m8509a0(392337839);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a2 = c6928a;
        } else {
            c5155q.m8506Y(-920452026);
            if (z8) {
                c6928a.mo3i(c5155q, Integer.valueOf((i9 >> 6) & 14));
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: c5.j
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = i10;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    AbstractC6526I.m11463h(str, z8, c6928a, c5155q2, m8587h0);
                                    break;
                                default:
                                    int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                                    AbstractC6526I.m11463h(str, z8, c6928a, c5155q2, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            c6928a2 = c6928a;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10290n1, c5155q);
            AbstractC5148m0 abstractC5148m0 = AbstractC7502h.f30947a;
            Object obj = (C7503i) c5155q.m8530l(abstractC5148m0);
            C7511q c7511q = (C7511q) c5155q.m8530l(AbstractC7508n.f30970a);
            c5155q.m8506Y(5004770);
            boolean z9 = (i9 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (z9 || m8497O == obj2) {
                m8497O = AbstractC7508n.m13032c(str);
                c5155q.m8525i0(m8497O);
            }
            Integer num = (Integer) m8497O;
            c5155q.m8536q(false);
            boolean booleanValue = ((Boolean) m8606z.getValue()).booleanValue();
            c5155q.m8506Y(-1224400529);
            boolean m8522h = c5155q.m8522h(booleanValue) | c5155q.m8520g(num) | c5155q.m8520g(c7511q) | c5155q.m8520g(obj);
            Object m8497O2 = c5155q.m8497O();
            if (m8522h || m8497O2 == obj2) {
                if (!((Boolean) m8606z.getValue()).booleanValue() || num == null) {
                    m8497O2 = obj;
                } else {
                    C2792A c2792a = EnumC2892f2.f10394p;
                    m8497O2 = AbstractC7502h.m13019a(C7511q.m13034a(c7511q, num.intValue()), null);
                }
                c5155q.m8525i0(m8497O2);
            }
            C7503i c7503i = (C7503i) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-920435366);
            long j8 = c7503i == obj ? ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a : c7503i.f30948a.f16768a;
            c5155q.m8536q(false);
            AbstractC5157r.m8574b(new C5150n0[]{abstractC5148m0.mo8381a(c7503i), AbstractC0203L.m505f(((C10548x) AbstractC11168W.m18408a(j8, AbstractC11365d.m18587r(360, 0, null, 6), "pick accent", c5155q, 432, 8).getValue()).f44723a, AbstractC7506l.f30966a)}, c6928a2, c5155q, ((i9 >> 3) & 112) | 8);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 1;
            final C6928a c6928a3 = c6928a2;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: c5.j
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj22) {
                    int i112 = i11;
                    C5155q c5155q2 = (C5155q) obj3;
                    ((Integer) obj22).getClass();
                    switch (i112) {
                        case 0:
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            AbstractC6526I.m11463h(str, z8, c6928a3, c5155q2, m8587h0);
                            break;
                        default:
                            int m8587h02 = AbstractC5157r.m8587h0(i8 | 1);
                            AbstractC6526I.m11463h(str, z8, c6928a3, c5155q2, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0095  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11464i(C6542g c6542g, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a2, boolean z8, Map map, C5155q c5155q, int i8, int i9) {
        boolean z9;
        int i10;
        Map map2;
        int i11;
        int i12;
        String str;
        Media media;
        boolean m8520g;
        Object m8497O;
        CoverImage coverImage;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(c6542g, "state");
        AbstractC5444k.m9028h(interfaceC5040a, "onSkip");
        AbstractC5444k.m9028h(interfaceC5042c, "onOpen");
        AbstractC5444k.m9028h(interfaceC5042c2, "onSource");
        AbstractC5444k.m9028h(interfaceC5040a2, "onDismiss");
        c5155q.m8509a0(-2050179058);
        int i13 = (c5155q.m8524i(c6542g) ? 4 : 2) | i8 | (c5155q.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i13 |= c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i13 |= c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192;
        }
        int i14 = i9 & 32;
        if (i14 != 0) {
            i13 |= 196608;
        } else if ((196608 & i8) == 0) {
            z9 = z8;
            i13 |= c5155q.m8522h(z9) ? 131072 : 65536;
            i10 = i9 & 64;
            if (i10 == 0) {
                i11 = i13 | 1572864;
                map2 = map;
            } else {
                map2 = map;
                i11 = i13 | (c5155q.m8524i(map2) ? 1048576 : 524288);
            }
            i12 = i11;
            if ((599187 & i12) == 599186 || !c5155q.m8487E()) {
                if (i14 != 0) {
                    z9 = false;
                }
                if (i10 != 0) {
                    map2 = C1119A.f3913m;
                }
                boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
                str = null;
                media = c6542g.f26432a;
                Integer valueOf = media == null ? Integer.valueOf(media.getId()) : null;
                c5155q.m8506Y(5004770);
                m8520g = c5155q.m8520g(valueOf);
                m8497O = c5155q.m8497O();
                if (!m8520g || m8497O == C5145l.f20694a) {
                    m8497O = new C6535S();
                    c5155q.m8525i0(m8497O);
                }
                C6535S c6535s = (C6535S) m8497O;
                c5155q.m8536q(false);
                if (media != null && (coverImage = media.getCoverImage()) != null) {
                    str = coverImage.getColor();
                }
                m11463h(str, z9, AbstractC6929b.m12224b(-593617975, new C6524G(interfaceC5040a2, m6847i, z9, c6542g, interfaceC5042c2, c6535s, interfaceC5040a, interfaceC5042c, map2, 1), c5155q), c5155q, ((i12 >> 12) & 112) | 384);
            } else {
                c5155q.m8500S();
            }
            boolean z10 = z9;
            Map map3 = map2;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3887g(c6542g, interfaceC5040a, interfaceC5042c, interfaceC5042c2, interfaceC5040a2, z10, map3, i8, i9);
                return;
            }
            return;
        }
        z9 = z8;
        i10 = i9 & 64;
        if (i10 == 0) {
        }
        i12 = i11;
        if ((599187 & i12) == 599186) {
        }
        if (i14 != 0) {
        }
        if (i10 != 0) {
        }
        boolean m6847i2 = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
        str = null;
        media = c6542g.f26432a;
        if (media == null) {
        }
        c5155q.m8506Y(5004770);
        m8520g = c5155q.m8520g(valueOf);
        m8497O = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O = new C6535S();
        c5155q.m8525i0(m8497O);
        C6535S c6535s2 = (C6535S) m8497O;
        c5155q.m8536q(false);
        if (media != null) {
            str = coverImage.getColor();
        }
        m11463h(str, z9, AbstractC6929b.m12224b(-593617975, new C6524G(interfaceC5040a2, m6847i2, z9, c6542g, interfaceC5042c2, c6535s2, interfaceC5040a, interfaceC5042c, map2, 1), c5155q), c5155q, ((i12 >> 12) & 112) | 384);
        boolean z102 = z9;
        Map map32 = map2;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: j */
    public static final void m11465j(List list, String str, InterfaceC5042c interfaceC5042c, boolean z8, C5155q c5155q, int i8) {
        Object obj = str;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1633774251);
        int i9 = i8 | (c5155q2.m8524i(list) ? 4 : 2) | (c5155q2.m8520g(obj) ? 32 : 16) | (c5155q2.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q2.m8522h(z8) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            long j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC8970b.m15002C(AbstractC6079e.m10214e(c7735n, 1.0f), AbstractC8970b.m15009J(c5155q2)), z8 ? 8 : 20, 4);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31609w, c5155q2, 54);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(interfaceC5040a);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(1638335690);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6536a c6536a = (C6536a) it.next();
                boolean m9023c = AbstractC5444k.m9023c(c6536a.f26402a, obj);
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                C1519c m9662a = AbstractC5852a.m9662a(9);
                float f8 = AbstractC4219B0.f15810a;
                long j9 = C10548x.f44714b;
                long m17061c = C10548x.m17061c(0.32f, j9);
                long j10 = C10548x.f44717e;
                Iterator it2 = it;
                int i11 = i9;
                C7735n c7735n2 = c7735n;
                long j11 = j8;
                C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7374c(m17061c, C10548x.m17061c(0.85f, j10), j11, j9, c5155q2, 3452));
                C11700w m7372a = AbstractC4219B0.m7372a(m9023c, C10548x.m17061c(0.22f, j10), C10548x.f44720h, c5155q, 240);
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n2, m6858c, m9662a, 0.0f, c5155q, 6, 4);
                c5155q.m8506Y(-1633490746);
                boolean m8524i = c5155q.m8524i(c6536a) | ((i11 & 896) == 256);
                Object m8497O = c5155q.m8497O();
                if (m8524i || m8497O == C5145l.f20694a) {
                    m8497O = new C1471x(interfaceC5042c, 25, c6536a);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC4365h0.m7478c(m9023c, (InterfaceC5040a) m8497O, AbstractC6929b.m12224b(958717305, new C3883f0(c6536a, m9023c, 2), c5155q), m6856a, false, null, null, m9662a, m6863e, null, m7372a, c5155q, 384, 2672);
                obj = str;
                i9 = i11;
                c7735n = c7735n2;
                c5155q2 = c5155q;
                it = it2;
                j8 = j11;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(list, str, interfaceC5042c, z8, i8);
        }
    }

    /* renamed from: k */
    public static final void m11466k(final String str, final long j8, final float f8, final InterfaceC5040a interfaceC5040a, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        c5155q.m8509a0(1345621309);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8518f(j8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8514d(f8) ? 256 : 128;
        }
        int i10 = i9 | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1519c m9662a = AbstractC5852a.m9662a(10);
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16144e, 0L, 0L, null, null, AbstractC3488b.m6368I(3), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19476w;
            c5155q.m8506Y(-1633490746);
            boolean z8 = ((i10 & 7168) == 2048) | ((i10 & 896) == 256);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C6550o(f8, 0, interfaceC5040a);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC6096a.m10266a(interfaceC7738q, (InterfaceC5042c) m8497O), 4, j8, m9662a), 12, 2), j8, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q, (i10 & 14) | 196608 | ((i10 << 3) & 896), 0, 65496);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: c5.p
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    String str2 = str;
                    InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
                    InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
                    AbstractC6526I.m11466k(str2, j8, f8, interfaceC5040a2, interfaceC7738q2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: l */
    public static final void m11467l(final boolean z8, final boolean z9, C5155q c5155q, final int i8) {
        int m6742e;
        c5155q.m8509a0(1154699866);
        if (((i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8522h(z9) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = z9 ? "Read" : "Watch";
            c5155q.m8506Y(1565013598);
            long j8 = z9 ? ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a : AbstractC7504j.f30962c;
            c5155q.m8536q(false);
            C3622c c3622c = new C3622c();
            if (z8) {
                long j9 = AbstractC7504j.f30960a;
                C4871t c4871t = C4871t.f19471r;
                m6742e = c3622c.m6742e(new C3608D(j9, 0L, c4871t, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                try {
                    c3622c.m6740c("◀  Skip");
                    c3622c.m6741d(m6742e);
                    c3622c.m6740c("      ");
                    m6742e = c3622c.m6742e(new C3608D(j8, 0L, c4871t, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                    try {
                        c3622c.m6740c(str.concat("  ▶"));
                    } finally {
                    }
                } finally {
                }
            } else {
                c3622c.m6740c("Swipe ");
                long j10 = AbstractC7504j.f30960a;
                C4871t c4871t2 = C4871t.f19471r;
                m6742e = c3622c.m6742e(new C3608D(j10, 0L, c4871t2, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                try {
                    c3622c.m6740c("left to skip");
                    c3622c.m6741d(m6742e);
                    c3622c.m6740c("  ·  ");
                    m6742e = c3622c.m6742e(new C3608D(j8, 0L, c4871t2, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                    try {
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        c3622c.m6740c("right to ".concat(lowerCase));
                    } finally {
                    }
                } finally {
                }
            }
            AbstractC4237E3.m7396c(c3622c.m6743f(), AbstractC6075a.m10201l(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 8, 0.0f, 20, 5), C10548x.m17061c(0.72f, C10548x.f44717e), 0L, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q, 432, 0, 130552);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(i8, z8, z9) { // from class: c5.k

                /* renamed from: m */
                public final /* synthetic */ boolean f26452m;

                /* renamed from: n */
                public final /* synthetic */ boolean f26453n;

                {
                    this.f26452m = z8;
                    this.f26453n = z9;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    AbstractC6526I.m11467l(this.f26452m, this.f26453n, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: m */
    public static final void m11468m(final boolean z8, long j8, C5155q c5155q, final int i8) {
        int i9;
        long j9;
        int i10;
        final long j10;
        c5155q.m8509a0(1663337897);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8516e(48) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            j10 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                j9 = ((C10548x) c5155q.m8530l(AbstractC7506l.f30966a)).f44723a;
                i10 = i9 & (-897);
            } else {
                c5155q.m8500S();
                i10 = i9 & (-897);
                j9 = j8;
            }
            c5155q.m8537r();
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC11365d.m18570a(0.0f);
                c5155q.m8525i0(m8497O);
            }
            C11363c c11363c = (C11363c) m8497O;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = ((i10 & 14) == 4) | c5155q.m8524i(c11363c);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C6525H(null, c11363c, z8);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, valueOf);
            C11428g m8934r = AbstractC5427e.m8934r();
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(C7735n.f31624m, 48);
            c5155q.m8506Y(5004770);
            boolean m8524i2 = c5155q.m8524i(c11363c);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C3878e0(c11363c, 4);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            j10 = j9;
            AbstractC4239F0.m7398b(m8934r, null, AbstractC6096a.m10266a(m10221l, (InterfaceC5042c) m8497O3), j10, c5155q, 48, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: c5.h
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    AbstractC6526I.m11468m(z8, j10, (C5155q) obj2, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: n */
    public static final C3625f m11469n(ArrayList arrayList, Integer num, String str, long j8) {
        C3622c c3622c = new C3622c();
        c3622c.m6740c(AbstractC1147p.m2306R0(arrayList, str, null, null, 0, null, null, 62));
        if (num != null) {
            if (!arrayList.isEmpty()) {
                c3622c.m6740c(str);
            }
            int m6742e = c3622c.m6742e(new C3608D(j8, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
            try {
                c3622c.m6740c("★ ");
                c3622c.m6741d(m6742e);
                c3622c.m6740c(num + "%");
            } catch (Throwable th) {
                c3622c.m6741d(m6742e);
                throw th;
            }
        }
        return c3622c.m6743f();
    }
}
