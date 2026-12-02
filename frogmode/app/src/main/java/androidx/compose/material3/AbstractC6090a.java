package androidx.compose.material3;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6073h;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.selection.AbstractC6087d;
import p000A.C0013n;
import p008B.AbstractC0254s;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.C3220h;
import p162T.AbstractC4244G0;
import p162T.AbstractC4367h2;
import p162T.AbstractC4447x2;
import p162T.C4363g3;
import p162T.C4368h3;
import p162T.C4373i3;
import p179V.AbstractC4843x;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p407v.C11326B0;
import p407v.C11364c0;
import p407v.InterfaceC11409z;

/* renamed from: androidx.compose.material3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6090a {

    /* renamed from: a */
    public static final float f24485a;

    /* renamed from: b */
    public static final float f24486b;

    /* renamed from: c */
    public static final float f24487c;

    /* renamed from: d */
    public static final float f24488d;

    /* renamed from: e */
    public static final float f24489e;

    /* renamed from: f */
    public static final C11364c0 f24490f;

    /* renamed from: g */
    public static final C11326B0 f24491g;

    static {
        float f8 = AbstractC4843x.f19413b;
        f24485a = f8;
        f24486b = AbstractC4843x.f19418g;
        f24487c = AbstractC4843x.f19417f;
        float f9 = AbstractC4843x.f19415d;
        f24488d = f9;
        f24489e = (f9 - f8) / 2;
        f24490f = new C11364c0();
        f24491g = new C11326B0(100, (InterfaceC11409z) null, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0055  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m10247a(boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z9, C4363g3 c4363g3, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        boolean z10;
        C4363g3 c4363g32;
        int i12;
        int i13;
        boolean z11;
        Object m8497O;
        C0013n c0013n;
        boolean z12;
        C5154p0 m8541v;
        c5155q.m8509a0(1580463220);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8522h(z8) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        int i14 = i9 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q.m8520g(interfaceC7738q2) ? 256 : 128;
            int i15 = i10 | 3072;
            i11 = i9 & 16;
            if (i11 == 0) {
                i15 = i10 | 27648;
            } else if ((i8 & 24576) == 0) {
                z10 = z9;
                i15 |= c5155q.m8522h(z10) ? 16384 : 8192;
                if ((196608 & i8) == 0) {
                    c4363g32 = c4363g3;
                    i15 |= c5155q.m8520g(c4363g32) ? 131072 : 65536;
                } else {
                    c4363g32 = c4363g3;
                }
                i12 = i15 | 1572864;
                if ((599187 & i12) == 599186 || !c5155q.m8487E()) {
                    c5155q.m8502U();
                    i13 = i8 & 1;
                    InterfaceC7738q interfaceC7738q3 = C7735n.f31624m;
                    if (i13 != 0 || c5155q.m8485C()) {
                        if (i14 != 0) {
                            interfaceC7738q2 = interfaceC7738q3;
                        }
                        z11 = i11 == 0 ? z10 : true;
                    } else {
                        c5155q.m8500S();
                        z11 = z10;
                    }
                    c5155q.m8537r();
                    c5155q.m8506Y(783532531);
                    m8497O = c5155q.m8497O();
                    if (m8497O == C5145l.f20694a) {
                        m8497O = AbstractC10303E.m16463q(c5155q);
                    }
                    C0013n c0013n2 = (C0013n) m8497O;
                    c5155q.m8536q(false);
                    if (interfaceC5042c != null) {
                        C5115V0 c5115v0 = AbstractC4244G0.f15954a;
                        interfaceC7738q3 = AbstractC6087d.m10244a(MinimumInteractiveModifier.f24482m, z8, c0013n2, z11, new C3220h(2), interfaceC5042c);
                        c0013n = c0013n2;
                    } else {
                        c0013n = c0013n2;
                    }
                    boolean z13 = z11;
                    InterfaceC7738q m10219j = AbstractC6079e.m10219j(AbstractC6079e.m10229t(interfaceC7738q2.mo483j(interfaceC7738q3), C7723b.f31603q), f24487c, f24488d);
                    float f8 = AbstractC4843x.f19412a;
                    int i16 = i12 << 3;
                    int i17 = i12 >> 6;
                    m10248b(m10219j, z8, z13, c4363g32, c0013n, AbstractC4447x2.m7516a(5, c5155q), c5155q, (i16 & 112) | (i17 & 896) | (i17 & 7168) | (i16 & 57344));
                    z12 = z13;
                } else {
                    c5155q.m8500S();
                    z12 = z10;
                }
                InterfaceC7738q interfaceC7738q4 = interfaceC7738q2;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4368h3(z8, interfaceC5042c, interfaceC7738q4, z12, c4363g3, i8, i9);
                    return;
                }
                return;
            }
            z10 = z9;
            if ((196608 & i8) == 0) {
            }
            i12 = i15 | 1572864;
            if ((599187 & i12) == 599186) {
            }
            c5155q.m8502U();
            i13 = i8 & 1;
            InterfaceC7738q interfaceC7738q32 = C7735n.f31624m;
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            z11 = i11 == 0 ? z10 : true;
            c5155q.m8537r();
            c5155q.m8506Y(783532531);
            m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
            }
            C0013n c0013n22 = (C0013n) m8497O;
            c5155q.m8536q(false);
            if (interfaceC5042c != null) {
            }
            boolean z132 = z11;
            InterfaceC7738q m10219j2 = AbstractC6079e.m10219j(AbstractC6079e.m10229t(interfaceC7738q2.mo483j(interfaceC7738q32), C7723b.f31603q), f24487c, f24488d);
            float f82 = AbstractC4843x.f19412a;
            int i162 = i12 << 3;
            int i172 = i12 >> 6;
            m10248b(m10219j2, z8, z132, c4363g32, c0013n, AbstractC4447x2.m7516a(5, c5155q), c5155q, (i162 & 112) | (i172 & 896) | (i172 & 7168) | (i162 & 57344));
            z12 = z132;
            InterfaceC7738q interfaceC7738q42 = interfaceC7738q2;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        int i152 = i10 | 3072;
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        z10 = z9;
        if ((196608 & i8) == 0) {
        }
        i12 = i152 | 1572864;
        if ((599187 & i12) == 599186) {
        }
        c5155q.m8502U();
        i13 = i8 & 1;
        InterfaceC7738q interfaceC7738q322 = C7735n.f31624m;
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        z11 = i11 == 0 ? z10 : true;
        c5155q.m8537r();
        c5155q.m8506Y(783532531);
        m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
        }
        C0013n c0013n222 = (C0013n) m8497O;
        c5155q.m8536q(false);
        if (interfaceC5042c != null) {
        }
        boolean z1322 = z11;
        InterfaceC7738q m10219j22 = AbstractC6079e.m10219j(AbstractC6079e.m10229t(interfaceC7738q2.mo483j(interfaceC7738q322), C7723b.f31603q), f24487c, f24488d);
        float f822 = AbstractC4843x.f19412a;
        int i1622 = i12 << 3;
        int i1722 = i12 >> 6;
        m10248b(m10219j22, z8, z1322, c4363g32, c0013n, AbstractC4447x2.m7516a(5, c5155q), c5155q, (i1622 & 112) | (i1722 & 896) | (i1722 & 7168) | (i1622 & 57344));
        z12 = z1322;
        InterfaceC7738q interfaceC7738q422 = interfaceC7738q2;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final void m10248b(InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, C4363g3 c4363g3, C0013n c0013n, InterfaceC10521b0 interfaceC10521b0, C5155q c5155q, int i8) {
        int i9;
        long j8;
        long j9;
        c5155q.m8509a0(-1594099146);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8522h(z9) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c4363g3) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(null) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8520g(c0013n) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8520g(interfaceC10521b0) ? 1048576 : 524288;
        }
        if ((i9 & 599187) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j10 = z9 ? z8 ? c4363g3.f16700b : c4363g3.f16704f : z8 ? c4363g3.f16708j : c4363g3.f16712n;
            long j11 = z9 ? z8 ? c4363g3.f16699a : c4363g3.f16703e : z8 ? c4363g3.f16707i : c4363g3.f16711m;
            float f8 = AbstractC4843x.f19412a;
            InterfaceC10521b0 m7516a = AbstractC4447x2.m7516a(5, c5155q);
            float f9 = AbstractC4843x.f19416e;
            if (!z9) {
                j8 = j10;
                j9 = z8 ? c4363g3.f16709k : c4363g3.f16713o;
            } else if (z8) {
                j8 = j10;
                j9 = c4363g3.f16701c;
            } else {
                j8 = j10;
                j9 = c4363g3.f16705g;
            }
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16044K(interfaceC7738q, f9, j9, m7516a), j8, m7516a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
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
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC6073h.m10189a(C6076b.f24403a.mo590a(C7735n.f31624m, C7723b.f31602p).mo483j(new ThumbElement(c0013n, z8)), c0013n, AbstractC4367h2.m7481a(false, AbstractC4843x.f19414c / 2, 0L, c5155q, 54, 4)), j11, interfaceC10521b0);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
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
            c5155q.m8506Y(1163457794);
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4373i3(interfaceC7738q, z8, z9, c4363g3, c0013n, interfaceC10521b0, i8);
        }
    }
}
