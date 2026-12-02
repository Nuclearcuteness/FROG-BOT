package p167T4;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6071g;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.layout.AbstractC6101b;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Locale;
import java.util.WeakHashMap;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0265x0;
import p008B.C0269z0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p093K6.C2715b;
import p100L4.C2792A;
import p109M4.C3010F;
import p109M4.C3011G;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3846X0;
import p150R4.C3887g;
import p150R4.C3920m2;
import p150R4.C3921m3;
import p150R4.C3928o0;
import p150R4.C3940q2;
import p150R4.C3953t0;
import p150R4.C3964v1;
import p150R4.C3969w1;
import p150R4.C3979y1;
import p159S4.C4195v1;
import p159S4.C4198w1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.AbstractC4362g2;
import p162T.AbstractC4416r1;
import p162T.C4221B2;
import p162T.C4224C0;
import p162T.C4272L3;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p278g1.C7388o;
import p278g1.InterfaceC7389p;
import p282g5.AbstractC7504j;
import p282g5.AbstractC7506l;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10505M;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p415w.C11633D0;

/* renamed from: T4.z */
/* loaded from: classes3.dex */
public abstract class AbstractC4582z {

    /* renamed from: a */
    public static final float f17788a = 4;

    /* renamed from: a */
    public static final void m7602a(int i8, C5155q c5155q) {
        c5155q.m8509a0(1908083055);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            ViewParent parent = ((View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f)).getParent();
            InterfaceC7389p interfaceC7389p = parent instanceof InterfaceC7389p ? (InterfaceC7389p) parent : null;
            Window mo7451a = interfaceC7389p != null ? interfaceC7389p.mo7451a() : null;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(mo7451a);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C4569m(mo7451a, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8591k((InterfaceC5040a) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 15);
        }
    }

    /* renamed from: b */
    public static final void m7603b(final C11633D0 c11633d0, C5155q c5155q, final int i8) {
        c5155q.m8509a0(-1776861519);
        int i9 = (c5155q.m8520g(c11633d0) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (!((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    final int i10 = 0;
                    m8541v.f20721d = new InterfaceC5044e(c11633d0, i8, i10) { // from class: T4.k

                        /* renamed from: m */
                        public final /* synthetic */ int f17718m;

                        /* renamed from: n */
                        public final /* synthetic */ C11633D0 f17719n;

                        {
                            this.f17718m = i10;
                        }

                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            int i11 = this.f17718m;
                            C5155q c5155q2 = (C5155q) obj;
                            ((Integer) obj2).getClass();
                            switch (i11) {
                                case 0:
                                    AbstractC4582z.m7603b(this.f17719n, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                                default:
                                    AbstractC4582z.m7603b(this.f17719n, c5155q2, AbstractC5157r.m8587h0(1));
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 1);
            c5155q.m8506Y(-1633490746);
            boolean m8524i = c5155q.m8524i(c10207e) | ((i9 & 14) == 4);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C4568l(c11633d0, c10207e);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m10216g, (InterfaceC5042c) m8497O2);
            if (c11633d0.f49304d.m8389f() > 0) {
                interfaceC7738q = FocusTargetNode$FocusTargetElement.f24512m;
            }
            AbstractC0254s.m583a(m10258c.mo483j(interfaceC7738q), c5155q, 0);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i11 = 1;
            m8541v2.f20721d = new InterfaceC5044e(c11633d0, i8, i11) { // from class: T4.k

                /* renamed from: m */
                public final /* synthetic */ int f17718m;

                /* renamed from: n */
                public final /* synthetic */ C11633D0 f17719n;

                {
                    this.f17718m = i11;
                }

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj22) {
                    int i112 = this.f17718m;
                    C5155q c5155q2 = (C5155q) obj2;
                    ((Integer) obj22).getClass();
                    switch (i112) {
                        case 0:
                            AbstractC4582z.m7603b(this.f17719n, c5155q2, AbstractC5157r.m8587h0(1));
                            break;
                        default:
                            AbstractC4582z.m7603b(this.f17719n, c5155q2, AbstractC5157r.m8587h0(1));
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c3  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7604c(final String str, final String str2, final String str3, final String str4, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C7735n c7735n, String str5, boolean z8, boolean z9, C6928a c6928a, C5155q c5155q, final int i8, final int i9) {
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        C6928a c6928a2;
        char c6;
        final String str6;
        final C6928a c6928a3;
        final boolean z11;
        final C7735n c7735n2;
        final boolean z12;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "kicker");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(str3, "body");
        AbstractC5444k.m9028h(str4, "confirmText");
        AbstractC5444k.m9028h(interfaceC5040a, "onConfirm");
        AbstractC5444k.m9028h(interfaceC5040a2, "onDismiss");
        c5155q.m8509a0(-1233846164);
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
            i10 |= c5155q.m8520g(str4) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536;
        }
        int i14 = 14155776 | i10;
        int i15 = i9 & 256;
        if (i15 != 0) {
            i14 = 114819072 | i10;
        } else if ((100663296 & i8) == 0) {
            i14 |= c5155q.m8522h(z8) ? 67108864 : 33554432;
            i11 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i11 == 0) {
                i14 |= 805306368;
            } else if ((805306368 & i8) == 0) {
                z10 = z9;
                i14 |= c5155q.m8522h(z10) ? 536870912 : 268435456;
                i12 = i14;
                i13 = i9 & 1024;
                if (i13 != 0) {
                    c6928a2 = c6928a;
                    c6 = 6;
                } else {
                    c6928a2 = c6928a;
                    c6 = c5155q.m8524i(c6928a2) ? (char) 4 : (char) 2;
                }
                if ((i12 & 306783379) != 306783378 && (c6 & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                    str6 = str5;
                    z12 = z8;
                    c6928a3 = c6928a2;
                    z11 = z10;
                    c7735n2 = c7735n;
                } else {
                    C7735n c7735n3 = C7735n.f31624m;
                    boolean z13 = i15 != 0 ? true : z8;
                    if (i11 != 0) {
                        z10 = true;
                    }
                    if (i13 != 0) {
                        c6928a2 = null;
                    }
                    C6928a c6928a4 = c6928a2;
                    boolean z14 = z13;
                    boolean z15 = z10;
                    int i16 = i12 >> 15;
                    m7612k(interfaceC5040a2, c7735n3, AbstractC6929b.m12224b(941732268, new C4574r(str, str2, str3, c6928a4, interfaceC5040a2, z14, str4, interfaceC5040a, z15), c5155q), c5155q, (i16 & 14) | 384 | (i16 & 112), 0);
                    str6 = "Cancel";
                    c6928a3 = c6928a4;
                    z11 = z15;
                    c7735n2 = c7735n3;
                    z12 = z14;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: T4.n
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            C6928a c6928a5 = c6928a3;
                            AbstractC4582z.m7604c(str, str2, str3, str4, interfaceC5040a, interfaceC5040a2, c7735n2, str6, z12, z11, c6928a5, (C5155q) obj, m8587h0, i9);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            z10 = z9;
            i12 = i14;
            i13 = i9 & 1024;
            if (i13 != 0) {
            }
            if ((i12 & 306783379) != 306783378) {
            }
            C7735n c7735n32 = C7735n.f31624m;
            if (i15 != 0) {
            }
            if (i11 != 0) {
            }
            if (i13 != 0) {
            }
            C6928a c6928a42 = c6928a2;
            boolean z142 = z13;
            boolean z152 = z10;
            int i162 = i12 >> 15;
            m7612k(interfaceC5040a2, c7735n32, AbstractC6929b.m12224b(941732268, new C4574r(str, str2, str3, c6928a42, interfaceC5040a2, z142, str4, interfaceC5040a, z152), c5155q), c5155q, (i162 & 14) | 384 | (i162 & 112), 0);
            str6 = "Cancel";
            c6928a3 = c6928a42;
            z11 = z152;
            c7735n2 = c7735n32;
            z12 = z142;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        i11 = i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i11 == 0) {
        }
        z10 = z9;
        i12 = i14;
        i13 = i9 & 1024;
        if (i13 != 0) {
        }
        if ((i12 & 306783379) != 306783378) {
        }
        C7735n c7735n322 = C7735n.f31624m;
        if (i15 != 0) {
        }
        if (i11 != 0) {
        }
        if (i13 != 0) {
        }
        C6928a c6928a422 = c6928a2;
        boolean z1422 = z13;
        boolean z1522 = z10;
        int i1622 = i12 >> 15;
        m7612k(interfaceC5040a2, c7735n322, AbstractC6929b.m12224b(941732268, new C4574r(str, str2, str3, c6928a422, interfaceC5040a2, z1422, str4, interfaceC5040a, z1522), c5155q), c5155q, (i1622 & 14) | 384 | (i1622 & 112), 0);
        str6 = "Cancel";
        c6928a3 = c6928a422;
        z11 = z1522;
        c7735n2 = c7735n322;
        z12 = z1422;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: d */
    public static final void m7605d(String str, final boolean z8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(16045576);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | 384;
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n = C7735n.f31624m;
            c5155q2.m8506Y(-1760066151);
            final long j8 = z8 ? AbstractC7504j.f30962c : AbstractC7504j.m13023a(c5155q2).f30949b;
            c5155q2.m8536q(false);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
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
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10221l(c7735n, 5), AbstractC1523g.f5359a);
            c5155q2.m8506Y(-1633490746);
            boolean m8518f = ((i9 & 112) == 32) | c5155q2.m8518f(j8);
            Object m8497O = c5155q2.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new InterfaceC5042c() { // from class: T4.o
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                        AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                        boolean z9 = z8;
                        long j9 = j8;
                        if (z9) {
                            AbstractC10303E.m16451e(interfaceC10742d, C10548x.m17061c(0.35f, j9), C10336f.m16554d(interfaceC10742d.mo2902c()), 0L, null, 124);
                        }
                        AbstractC10303E.m16451e(interfaceC10742d, j9, C10336f.m16554d(interfaceC10742d.mo2902c()) / 2.0f, 0L, null, 124);
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC0254s.m583a(AbstractC6092a.m10252a(m16047N, (InterfaceC5042c) m8497O), c5155q2, 0);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), j8, 0L, C4871t.f19470q, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, (i9 & 14) | 196656, 0, 65496);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            interfaceC7738q2 = c7735n;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3953t0(str, z8, interfaceC7738q2, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0032  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7606e(C7735n c7735n, String str, InterfaceC5040a interfaceC5040a, final String str2, final InterfaceC5040a interfaceC5040a2, boolean z8, String str3, InterfaceC5040a interfaceC5040a3, C5155q c5155q, final int i8, final int i9) {
        final String str4;
        int i10;
        InterfaceC5040a interfaceC5040a4;
        int i11;
        int i12;
        boolean z9;
        int i13;
        int i14;
        String str5;
        int i15;
        int i16;
        InterfaceC5040a interfaceC5040a5;
        boolean z10;
        String str6;
        InterfaceC5040a interfaceC5040a6;
        boolean m8516e;
        Object m8497O;
        int i17;
        String str7;
        InterfaceC5040a interfaceC5040a7;
        boolean z11;
        boolean z12;
        String str8;
        final InterfaceC5040a interfaceC5040a8;
        C5155q c5155q2;
        boolean z13;
        boolean z14;
        final String str9;
        final boolean z15;
        final C7735n c7735n2;
        final InterfaceC5040a interfaceC5040a9;
        C5154p0 m8541v;
        c5155q.m8509a0(445321077);
        int i18 = i8 | 6;
        int i19 = i9 & 2;
        if (i19 != 0) {
            i18 = i8 | 54;
        } else if ((i8 & 48) == 0) {
            str4 = str;
            i18 |= c5155q.m8520g(str4) ? 32 : 16;
            i10 = i9 & 4;
            if (i10 == 0) {
                i11 = i18 | 384;
                interfaceC5040a4 = interfaceC5040a;
            } else {
                interfaceC5040a4 = interfaceC5040a;
                i11 = i18 | (c5155q.m8524i(interfaceC5040a4) ? 256 : 128);
            }
            int i20 = i11 | (!c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192);
            i12 = i9 & 32;
            if (i12 == 0) {
                i13 = i20 | 196608;
                z9 = z8;
            } else {
                z9 = z8;
                i13 = i20 | (c5155q.m8522h(z9) ? 131072 : 65536);
            }
            i14 = i9 & 64;
            if (i14 == 0) {
                i15 = i13 | 1572864;
                str5 = str3;
            } else {
                str5 = str3;
                i15 = i13 | (c5155q.m8520g(str5) ? 1048576 : 524288);
            }
            i16 = i9 & 128;
            if (i16 == 0) {
                i15 |= 12582912;
            } else if ((i8 & 12582912) == 0) {
                interfaceC5040a5 = interfaceC5040a3;
                i15 |= c5155q.m8524i(interfaceC5040a5) ? 8388608 : 4194304;
                if ((4793491 & i15) == 4793490 || !c5155q.m8487E()) {
                    C7735n c7735n3 = C7735n.f31624m;
                    if (i19 != 0) {
                        str4 = null;
                    }
                    if (i10 != 0) {
                        interfaceC5040a4 = null;
                    }
                    z10 = i12 != 0 ? true : z9;
                    str6 = i14 != 0 ? null : str5;
                    interfaceC5040a6 = i16 != 0 ? null : interfaceC5040a5;
                    int mo611N = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo611N(f17788a);
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13);
                    c5155q.m8506Y(5004770);
                    m8516e = c5155q.m8516e(mo611N);
                    m8497O = c5155q.m8497O();
                    if (!m8516e || m8497O == C5145l.f20694a) {
                        m8497O = new C4577u(mo611N, 0);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O;
                    c5155q.m8536q(false);
                    i17 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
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
                    if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                        AbstractC10303E.m16437A(i17, c5155q, i17, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    c5155q.m8506Y(1416827838);
                    if (str4 != null || interfaceC5040a4 == null) {
                        str7 = str4;
                        interfaceC5040a7 = interfaceC5040a4;
                        z11 = z10;
                        z12 = false;
                    } else {
                        int i21 = i15 >> 3;
                        int i22 = (i21 & 112) | (i21 & 14) | 24960 | ((i15 >> 6) & 7168);
                        String str10 = str4;
                        InterfaceC5040a interfaceC5040a10 = interfaceC5040a4;
                        z11 = z10;
                        z12 = false;
                        m7615n(i22, 0, interfaceC5040a10, c5155q, AbstractC6100a.m10274c(c7735n3, "midnightFooterDanger"), str10, z11, true);
                        interfaceC5040a7 = interfaceC5040a10;
                        str7 = str10;
                    }
                    c5155q.m8536q(z12);
                    c5155q.m8506Y(1416838901);
                    if (str6 != null || interfaceC5040a6 == null) {
                        str8 = str6;
                        interfaceC5040a8 = interfaceC5040a6;
                    } else {
                        str8 = str6;
                        interfaceC5040a8 = interfaceC5040a6;
                        m7615n(((i15 >> 18) & 126) | ((i15 >> 6) & 7168), 20, interfaceC5040a8, c5155q, null, str8, z11, false);
                    }
                    c5155q.m8536q(z12);
                    c5155q.m8506Y(1416844705);
                    if (str2 != null || interfaceC5040a2 == null) {
                        c5155q2 = c5155q;
                        z13 = true;
                        z14 = false;
                    } else {
                        c5155q2 = c5155q;
                        z13 = true;
                        z14 = false;
                        m7615n(((i15 >> 6) & 7168) | ((i15 >> 9) & 126), 20, interfaceC5040a2, c5155q2, null, str2, z11, false);
                    }
                    c5155q2.m8536q(z14);
                    c5155q2.m8536q(z13);
                    str9 = str8;
                    z15 = z11;
                    c7735n2 = c7735n3;
                    str4 = str7;
                    interfaceC5040a9 = interfaceC5040a7;
                } else {
                    c5155q.m8500S();
                    c7735n2 = c7735n;
                    interfaceC5040a9 = interfaceC5040a4;
                    z15 = z9;
                    str9 = str5;
                    interfaceC5040a8 = interfaceC5040a5;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: T4.f
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                            InterfaceC5040a interfaceC5040a11 = interfaceC5040a8;
                            AbstractC4582z.m7606e(C7735n.this, str4, interfaceC5040a9, str2, interfaceC5040a2, z15, str9, interfaceC5040a11, (C5155q) obj, m8587h0, i9);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC5040a5 = interfaceC5040a3;
            if ((4793491 & i15) == 4793490) {
            }
            C7735n c7735n32 = C7735n.f31624m;
            if (i19 != 0) {
            }
            if (i10 != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            int mo611N2 = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo611N(f17788a);
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n32, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13);
            c5155q.m8506Y(5004770);
            m8516e = c5155q.m8516e(mo611N2);
            m8497O = c5155q.m8497O();
            if (!m8516e) {
            }
            m8497O = new C4577u(mo611N2, 0);
            c5155q.m8525i0(m8497O);
            InterfaceC0997J interfaceC0997J2 = (InterfaceC0997J) m8497O;
            c5155q.m8536q(false);
            i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i17, c5155q, i17, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
            c5155q.m8506Y(1416827838);
            if (str4 != null) {
            }
            str7 = str4;
            interfaceC5040a7 = interfaceC5040a4;
            z11 = z10;
            z12 = false;
            c5155q.m8536q(z12);
            c5155q.m8506Y(1416838901);
            if (str6 != null) {
            }
            str8 = str6;
            interfaceC5040a8 = interfaceC5040a6;
            c5155q.m8536q(z12);
            c5155q.m8506Y(1416844705);
            if (str2 != null) {
            }
            c5155q2 = c5155q;
            z13 = true;
            z14 = false;
            c5155q2.m8536q(z14);
            c5155q2.m8536q(z13);
            str9 = str8;
            z15 = z11;
            c7735n2 = c7735n32;
            str4 = str7;
            interfaceC5040a9 = interfaceC5040a7;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        str4 = str;
        i10 = i9 & 4;
        if (i10 == 0) {
        }
        int i202 = i11 | (!c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192);
        i12 = i9 & 32;
        if (i12 == 0) {
        }
        i14 = i9 & 64;
        if (i14 == 0) {
        }
        i16 = i9 & 128;
        if (i16 == 0) {
        }
        interfaceC5040a5 = interfaceC5040a3;
        if ((4793491 & i15) == 4793490) {
        }
        C7735n c7735n322 = C7735n.f31624m;
        if (i19 != 0) {
        }
        if (i10 != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        int mo611N22 = ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo611N(f17788a);
        InterfaceC7738q m10201l22 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n322, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13);
        c5155q.m8506Y(5004770);
        m8516e = c5155q.m8516e(mo611N22);
        m8497O = c5155q.m8497O();
        if (!m8516e) {
        }
        m8497O = new C4577u(mo611N22, 0);
        c5155q.m8525i0(m8497O);
        InterfaceC0997J interfaceC0997J22 = (InterfaceC0997J) m8497O;
        c5155q.m8536q(false);
        i17 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10201l22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, interfaceC0997J22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i17, c5155q, i17, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
        c5155q.m8506Y(1416827838);
        if (str4 != null) {
        }
        str7 = str4;
        interfaceC5040a7 = interfaceC5040a4;
        z11 = z10;
        z12 = false;
        c5155q.m8536q(z12);
        c5155q.m8506Y(1416838901);
        if (str6 != null) {
        }
        str8 = str6;
        interfaceC5040a8 = interfaceC5040a6;
        c5155q.m8536q(z12);
        c5155q.m8506Y(1416844705);
        if (str2 != null) {
        }
        c5155q2 = c5155q;
        z13 = true;
        z14 = false;
        c5155q2.m8536q(z14);
        c5155q2.m8536q(z13);
        str9 = str8;
        z15 = z11;
        c7735n2 = c7735n322;
        str4 = str7;
        interfaceC5040a9 = interfaceC5040a7;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* renamed from: f */
    public static final void m7607f(C0183B c0183b, boolean z8, InterfaceC5046g interfaceC5046g, InterfaceC5045f interfaceC5045f, C11633D0 c11633d0, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        boolean z9;
        InterfaceC5122Z interfaceC5122Z;
        Object obj;
        boolean z10;
        ?? r11;
        Object c4579w;
        c5155q.m8509a0(-1501677804);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c0183b) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            z9 = z8;
            i9 |= c5155q.m8522h(z9) ? 32 : 16;
        } else {
            z9 = z8;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5046g) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5045f) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8520g(c11633d0) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 & 14;
            interfaceC5046g.mo358l(c0183b, Boolean.valueOf(z9), c5155q, Integer.valueOf(i9 & 1022));
            c5155q.m8506Y(-3346980);
            C11633D0 m15009J = c11633d0 == null ? AbstractC8970b.m15009J(c5155q) : c11633d0;
            c5155q.m8536q(false);
            boolean m6847i = ((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i();
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8497O == obj2) {
                m8497O = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj2) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            int i11 = i9;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj2) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-3329533);
            if (m6847i && c11633d0 == null) {
                C0900B c0900b = C0900B.f3255a;
                c5155q.m8506Y(-1224400529);
                boolean m8520g = c5155q.m8520g(m15009J);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g || m8497O2 == obj2) {
                    interfaceC5122Z = interfaceC5122Z3;
                    obj = obj2;
                    c4579w = new C4579w(m15009J, interfaceC5122Z2, interfaceC5122Z, c5130d0, null);
                    c5155q.m8525i0(c4579w);
                } else {
                    c4579w = m8497O2;
                    obj = obj2;
                    interfaceC5122Z = interfaceC5122Z3;
                }
                z10 = false;
                c5155q.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) c4579w, c5155q, c0900b);
            } else {
                interfaceC5122Z = interfaceC5122Z3;
                obj = obj2;
                z10 = false;
            }
            c5155q.m8536q(z10);
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            c0183b.getClass();
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, false);
            interfaceC7738q.mo483j(layoutWeightElement);
            c5155q.m8506Y(-3261275);
            if (m6847i) {
                c5155q.m8506Y(5004770);
                Object m8497O3 = c5155q.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = new C4564h(c5130d0, 0);
                    c5155q.m8525i0(m8497O3);
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10276a = AbstractC6101b.m10276a(interfaceC7738q, (InterfaceC5042c) m8497O3);
                c5155q.m8506Y(5004770);
                Object m8497O4 = c5155q.m8497O();
                if (m8497O4 == obj) {
                    m8497O4 = new C3010F(24, interfaceC5122Z);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                InterfaceC7738q m10186b = AbstractC6071g.m10186b(m10276a, (InterfaceC5042c) m8497O4);
                c5155q.m8506Y(5004770);
                Object m8497O5 = c5155q.m8497O();
                if (m8497O5 == obj) {
                    m8497O5 = new C3010F(25, interfaceC5122Z2);
                    c5155q.m8525i0(m8497O5);
                }
                r11 = 0;
                c5155q.m8536q(false);
                interfaceC7738q = AbstractC6100a.m10275d(m10186b, (InterfaceC5042c) m8497O5);
            } else {
                r11 = 0;
            }
            c5155q.m8536q(r11);
            InterfaceC7738q m15015T = AbstractC8970b.m15015T(layoutWeightElement.mo483j(interfaceC7738q), m15009J);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, r11);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m15015T);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C0183B c0183b2 = C0183B.f648a;
            c5155q.m8506Y(821434966);
            if (c11633d0 == null) {
                m7603b(m15009J, c5155q, 0);
            }
            c5155q.m8536q(false);
            c6928a.mo360e(c0183b2, c5155q, Integer.valueOf(((i11 >> 12) & 112) | 6));
            c5155q.m8536q(true);
            interfaceC5045f.mo360e(c0183b, c5155q, Integer.valueOf(((i11 >> 6) & 112) | i10));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4565i(c0183b, z8, interfaceC5046g, interfaceC5045f, c11633d0, c6928a, i8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0045  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7608g(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, C6928a c6928a, C6928a c6928a2, C11633D0 c11633d0, C6928a c6928a3, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        int i11;
        boolean z9;
        int i12;
        C6928a c6928a4;
        int i13;
        C6928a c6928a5;
        int i14;
        C11633D0 c11633d02;
        C3679c c3679c;
        boolean z10;
        Object m8497O;
        C6928a c6928a6;
        InterfaceC7738q interfaceC7738q3;
        C6928a c6928a7;
        C6928a c6928a8;
        C11633D0 c11633d03;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(685397354);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i15 = i9 & 2;
        if (i15 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 |= c5155q.m8520g(interfaceC7738q2) ? 32 : 16;
            i11 = i9 & 4;
            if (i11 == 0) {
                i10 |= 384;
            } else if ((i8 & 384) == 0) {
                z9 = z8;
                i10 |= c5155q.m8522h(z9) ? 256 : 128;
                i12 = i9 & 8;
                if (i12 != 0) {
                    i10 |= 3072;
                } else if ((i8 & 3072) == 0) {
                    c6928a4 = c6928a;
                    i10 |= c5155q.m8524i(c6928a4) ? 2048 : 1024;
                    i13 = i9 & 16;
                    if (i13 == 0) {
                        i10 |= 24576;
                    } else if ((i8 & 24576) == 0) {
                        c6928a5 = c6928a2;
                        i10 |= c5155q.m8524i(c6928a5) ? 16384 : 8192;
                        i14 = i9 & 32;
                        if (i14 != 0) {
                            i10 |= 196608;
                        } else if ((196608 & i8) == 0) {
                            c11633d02 = c11633d0;
                            i10 |= c5155q.m8520g(c11633d02) ? 131072 : 65536;
                            if ((i8 & 1572864) == 0) {
                                i10 |= c5155q.m8524i(c6928a3) ? 1048576 : 524288;
                            }
                            if ((i10 & 599187) == 599186 || !c5155q.m8487E()) {
                                InterfaceC7738q interfaceC7738q4 = i15 == 0 ? C7735n.f31624m : interfaceC7738q2;
                                if (i11 != 0) {
                                    z9 = true;
                                }
                                if (i12 != 0) {
                                    c6928a4 = AbstractC4555c.f17668a;
                                }
                                C6928a c6928a9 = i13 == 0 ? AbstractC4555c.f17669b : c6928a5;
                                C11633D0 c11633d04 = i14 == 0 ? null : c11633d02;
                                c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                                c5155q.m8506Y(-1633490746);
                                z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
                                m8497O = c5155q.m8497O();
                                if (!z10 || m8497O == C5145l.f20694a) {
                                    m8497O = new C3011G(z9, interfaceC5040a, 4);
                                    c5155q.m8525i0(m8497O);
                                }
                                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                                c5155q.m8536q(false);
                                if (c3679c.m6847i()) {
                                    c6928a6 = c6928a4;
                                    c5155q.m8506Y(398747905);
                                    m7617p(interfaceC5040a2, interfaceC7738q4, AbstractC6929b.m12224b(1420971284, new C4580x(c6928a6, c6928a9, c11633d04, c6928a3, 1), c5155q), c5155q, (i10 & 112) | 384);
                                    c5155q.m8536q(false);
                                } else {
                                    c5155q.m8506Y(398526751);
                                    c6928a6 = c6928a4;
                                    m7619r(interfaceC5040a2, interfaceC7738q4, AbstractC6929b.m12224b(-102087986, new C4580x(c6928a6, c6928a9, c11633d04, c6928a3, 0), c5155q), c5155q, (i10 & 112) | 384);
                                    c5155q.m8536q(false);
                                }
                                interfaceC7738q3 = interfaceC7738q4;
                                c6928a7 = c6928a6;
                                c6928a8 = c6928a9;
                                c11633d03 = c11633d04;
                            } else {
                                c5155q.m8500S();
                                interfaceC7738q3 = interfaceC7738q2;
                                c6928a7 = c6928a4;
                                c6928a8 = c6928a5;
                                c11633d03 = c11633d02;
                            }
                            boolean z11 = z9;
                            m8541v = c5155q.m8541v();
                            if (m8541v == null) {
                                m8541v.f20721d = new C3887g(interfaceC5040a, interfaceC7738q3, z11, c6928a7, c6928a8, c11633d03, c6928a3, i8, i9);
                                return;
                            }
                            return;
                        }
                        c11633d02 = c11633d0;
                        if ((i8 & 1572864) == 0) {
                        }
                        if ((i10 & 599187) == 599186) {
                        }
                        if (i15 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i13 == 0) {
                        }
                        if (i14 == 0) {
                        }
                        c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                        c5155q.m8506Y(-1633490746);
                        if ((i10 & 896) != 256) {
                        }
                        z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
                        m8497O = c5155q.m8497O();
                        if (!z10) {
                        }
                        m8497O = new C3011G(z9, interfaceC5040a, 4);
                        c5155q.m8525i0(m8497O);
                        InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m8497O;
                        c5155q.m8536q(false);
                        if (c3679c.m6847i()) {
                        }
                        interfaceC7738q3 = interfaceC7738q4;
                        c6928a7 = c6928a6;
                        c6928a8 = c6928a9;
                        c11633d03 = c11633d04;
                        boolean z112 = z9;
                        m8541v = c5155q.m8541v();
                        if (m8541v == null) {
                        }
                    }
                    c6928a5 = c6928a2;
                    i14 = i9 & 32;
                    if (i14 != 0) {
                    }
                    c11633d02 = c11633d0;
                    if ((i8 & 1572864) == 0) {
                    }
                    if ((i10 & 599187) == 599186) {
                    }
                    if (i15 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 == 0) {
                    }
                    if (i14 == 0) {
                    }
                    c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                    c5155q.m8506Y(-1633490746);
                    if ((i10 & 896) != 256) {
                    }
                    z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
                    m8497O = c5155q.m8497O();
                    if (!z10) {
                    }
                    m8497O = new C3011G(z9, interfaceC5040a, 4);
                    c5155q.m8525i0(m8497O);
                    InterfaceC5040a interfaceC5040a222 = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    if (c3679c.m6847i()) {
                    }
                    interfaceC7738q3 = interfaceC7738q4;
                    c6928a7 = c6928a6;
                    c6928a8 = c6928a9;
                    c11633d03 = c11633d04;
                    boolean z1122 = z9;
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                    }
                }
                c6928a4 = c6928a;
                i13 = i9 & 16;
                if (i13 == 0) {
                }
                c6928a5 = c6928a2;
                i14 = i9 & 32;
                if (i14 != 0) {
                }
                c11633d02 = c11633d0;
                if ((i8 & 1572864) == 0) {
                }
                if ((i10 & 599187) == 599186) {
                }
                if (i15 == 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 == 0) {
                }
                if (i14 == 0) {
                }
                c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
                c5155q.m8506Y(-1633490746);
                if ((i10 & 896) != 256) {
                }
                z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
                m8497O = c5155q.m8497O();
                if (!z10) {
                }
                m8497O = new C3011G(z9, interfaceC5040a, 4);
                c5155q.m8525i0(m8497O);
                InterfaceC5040a interfaceC5040a2222 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                if (c3679c.m6847i()) {
                }
                interfaceC7738q3 = interfaceC7738q4;
                c6928a7 = c6928a6;
                c6928a8 = c6928a9;
                c11633d03 = c11633d04;
                boolean z11222 = z9;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            z9 = z8;
            i12 = i9 & 8;
            if (i12 != 0) {
            }
            c6928a4 = c6928a;
            i13 = i9 & 16;
            if (i13 == 0) {
            }
            c6928a5 = c6928a2;
            i14 = i9 & 32;
            if (i14 != 0) {
            }
            c11633d02 = c11633d0;
            if ((i8 & 1572864) == 0) {
            }
            if ((i10 & 599187) == 599186) {
            }
            if (i15 == 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 == 0) {
            }
            if (i14 == 0) {
            }
            c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            c5155q.m8506Y(-1633490746);
            if ((i10 & 896) != 256) {
            }
            z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
            m8497O = c5155q.m8497O();
            if (!z10) {
            }
            m8497O = new C3011G(z9, interfaceC5040a, 4);
            c5155q.m8525i0(m8497O);
            InterfaceC5040a interfaceC5040a22222 = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            if (c3679c.m6847i()) {
            }
            interfaceC7738q3 = interfaceC7738q4;
            c6928a7 = c6928a6;
            c6928a8 = c6928a9;
            c11633d03 = c11633d04;
            boolean z112222 = z9;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        i11 = i9 & 4;
        if (i11 == 0) {
        }
        z9 = z8;
        i12 = i9 & 8;
        if (i12 != 0) {
        }
        c6928a4 = c6928a;
        i13 = i9 & 16;
        if (i13 == 0) {
        }
        c6928a5 = c6928a2;
        i14 = i9 & 32;
        if (i14 != 0) {
        }
        c11633d02 = c11633d0;
        if ((i8 & 1572864) == 0) {
        }
        if ((i10 & 599187) == 599186) {
        }
        if (i15 == 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 == 0) {
        }
        if (i14 == 0) {
        }
        c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
        c5155q.m8506Y(-1633490746);
        if ((i10 & 896) != 256) {
        }
        z10 = ((i10 & 14) == 4) | ((i10 & 896) != 256);
        m8497O = c5155q.m8497O();
        if (!z10) {
        }
        m8497O = new C3011G(z9, interfaceC5040a, 4);
        c5155q.m8525i0(m8497O);
        InterfaceC5040a interfaceC5040a222222 = (InterfaceC5040a) m8497O;
        c5155q.m8536q(false);
        if (c3679c.m6847i()) {
        }
        interfaceC7738q3 = interfaceC7738q4;
        c6928a7 = c6928a6;
        c6928a8 = c6928a9;
        c11633d03 = c11633d04;
        boolean z1122222 = z9;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x009f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7609h(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8, boolean z9) {
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        C3679c c3679c;
        long j8;
        long j9;
        InterfaceC7738q interfaceC7738q2;
        boolean z12;
        int i12;
        long j10;
        boolean z13;
        InterfaceC7738q interfaceC7738q3;
        boolean z14;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(-1788895752);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i13 = i9 & 4;
        if (i13 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i14 = i9 & 8;
        if (i14 != 0) {
            i11 = i10 | 3072;
            z10 = z8;
        } else {
            z10 = z8;
            i11 = i10 | (c5155q2.m8522h(z10) ? 2048 : 1024);
        }
        int i15 = i9 & 16;
        if (i15 != 0) {
            i11 |= 24576;
        } else if ((i8 & 24576) == 0) {
            z11 = z9;
            i11 |= c5155q2.m8522h(z11) ? 16384 : 8192;
            if ((i11 & 9363) == 9362 || !c5155q2.m8487E()) {
                InterfaceC7738q interfaceC7738q4 = C7735n.f31624m;
                InterfaceC7738q interfaceC7738q5 = i13 == 0 ? interfaceC7738q4 : interfaceC7738q;
                if (i14 != 0) {
                    z10 = true;
                }
                boolean z15 = i15 == 0 ? false : z11;
                c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
                C1522f m3266b = AbstractC1523g.m3266b(7);
                if (z10) {
                    c5155q2.m8506Y(-1141888956);
                    j8 = AbstractC7504j.m13023a(c5155q2).f30954g;
                    c5155q2.m8536q(false);
                } else if (z15) {
                    c5155q2.m8506Y(-1141887525);
                    c5155q2.m8536q(false);
                    j8 = AbstractC7504j.f30960a;
                } else {
                    c5155q2.m8506Y(-1141886241);
                    j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
                    c5155q2.m8536q(false);
                }
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                InterfaceC7738q m10218i = AbstractC6079e.m10218i(interfaceC7738q5, !c3679c.m6847i() ? 48 : 38, 0.0f, 2);
                c5155q2.m8506Y(-1141875204);
                if (c3679c.m6847i()) {
                    j9 = j8;
                    interfaceC7738q2 = interfaceC7738q4;
                } else {
                    j9 = j8;
                    interfaceC7738q2 = AbstractC3692p.m6856a(interfaceC7738q4, m6858c, m3266b, 0.0f, c5155q2, 6, 4);
                }
                c5155q2.m8536q(false);
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10218i.mo483j(interfaceC7738q2), m3266b), m6858c.m6859a(j9), AbstractC10513V.f44630a);
                c5155q2.m8506Y(-1141869892);
                if (!c3679c.m6847i()) {
                    interfaceC7738q4 = AbstractC3692p.m6856a(interfaceC7738q4, m6858c, m3266b, 0.0f, c5155q2, 6, 4);
                }
                c5155q2.m8536q(false);
                z12 = z10;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b.mo483j(interfaceC7738q4), z12, null, new C3220h(0), interfaceC5040a, 2), 18, 10);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                String upperCase = str.toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, 0L, 0L, null, null, AbstractC3488b.m6367H(0.8d), null, null, 0, 0L, null, 16777087);
                C4871t c4871t = C4871t.f19471r;
                if (z12) {
                    c5155q2.m8506Y(-1249649459);
                    j10 = AbstractC7504j.m13023a(c5155q2).f30955h;
                } else {
                    c5155q2.m8506Y(-1249650202);
                    j10 = AbstractC7504j.m13025c(c5155q2);
                }
                c5155q2.m8536q(false);
                AbstractC4237E3.m7395b(upperCase, null, m6858c.m6864f(j10), 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, m6723a, c5155q, 196608, 3072, 57306);
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
                z13 = z12;
                interfaceC7738q3 = interfaceC7738q5;
                z14 = z15;
            } else {
                c5155q2.m8500S();
                interfaceC7738q3 = interfaceC7738q;
                z13 = z10;
                z14 = z11;
            }
            m8541v = c5155q2.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4195v1(str, interfaceC5040a, interfaceC7738q3, z13, z14, i8, i9, 2);
                return;
            }
            return;
        }
        z11 = z9;
        if ((i11 & 9363) == 9362) {
        }
        InterfaceC7738q interfaceC7738q42 = C7735n.f31624m;
        if (i13 == 0) {
        }
        if (i14 != 0) {
        }
        if (i15 == 0) {
        }
        c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
        C1522f m3266b2 = AbstractC1523g.m3266b(7);
        if (z10) {
        }
        C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
        InterfaceC7738q m10218i2 = AbstractC6079e.m10218i(interfaceC7738q5, !c3679c.m6847i() ? 48 : 38, 0.0f, 2);
        c5155q2.m8506Y(-1141875204);
        if (c3679c.m6847i()) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(m10218i2.mo483j(interfaceC7738q2), m3266b2), m6858c2.m6859a(j9), AbstractC10513V.f44630a);
        c5155q2.m8506Y(-1141869892);
        if (!c3679c.m6847i()) {
        }
        c5155q2.m8536q(false);
        z12 = z10;
        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b2.mo483j(interfaceC7738q42), z12, null, new C3220h(0), interfaceC5040a, 2), 18, 10);
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
        String upperCase2 = str.toUpperCase(Locale.ROOT);
        AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
        C3617M m6723a2 = C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n, 0L, 0L, null, null, AbstractC3488b.m6367H(0.8d), null, null, 0, 0L, null, 16777087);
        C4871t c4871t2 = C4871t.f19471r;
        if (z12) {
        }
        c5155q2.m8536q(false);
        AbstractC4237E3.m7395b(upperCase2, null, m6858c2.m6864f(j10), 0L, c4871t2, null, 0L, null, 0L, 0, false, 1, 0, null, m6723a2, c5155q, 196608, 3072, 57306);
        c5155q2 = c5155q;
        c5155q2.m8536q(true);
        z13 = z12;
        interfaceC7738q3 = interfaceC7738q5;
        z14 = z15;
        m8541v = c5155q2.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: i */
    public static final void m7610i(String str, C7735n c7735n, EnumC4526A enumC4526A, C5155q c5155q, int i8, int i9) {
        int i10;
        C0911j c0911j;
        C7735n c7735n2;
        EnumC4526A enumC4526A2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "text");
        c5155q2.m8509a0(-491234217);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i10 | 48;
        int i12 = i9 & 4;
        if (i12 != 0) {
            i11 = i10 | 432;
        } else if ((i8 & 384) == 0) {
            i11 |= c5155q2.m8516e(enumC4526A == null ? -1 : enumC4526A.ordinal()) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
            enumC4526A2 = enumC4526A;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            EnumC4526A enumC4526A3 = i12 != 0 ? EnumC4526A.f17480m : enumC4526A;
            c5155q2.m8506Y(370325974);
            if (enumC4526A3 == EnumC4526A.f17480m) {
                c0911j = new C0911j(c5155q2.m8530l(AbstractC7506l.f30966a), new C10548x(AbstractC7504j.m13029g(c5155q2)));
            } else if (enumC4526A3 == EnumC4526A.f17481n) {
                c0911j = new C0911j(new C10548x(AbstractC7504j.f30963d), new C10548x(AbstractC10513V.m16895e(4293510527L)));
            } else if (enumC4526A3 == EnumC4526A.f17482o) {
                c0911j = new C0911j(new C10548x(AbstractC7504j.f30960a), new C10548x(AbstractC7504j.f30964e));
            } else {
                if (enumC4526A3 != EnumC4526A.f17483p) {
                    throw new C0907f();
                }
                c0911j = new C0911j(new C10548x(AbstractC7504j.f30962c), new C10548x(AbstractC10513V.m16895e(4288668870L)));
            }
            c5155q2.m8536q(false);
            long j8 = ((C10548x) c0911j.f3268m).f44723a;
            long j9 = ((C10548x) c0911j.f3269n).f44723a;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n3, 0.0f, 10, 0.0f, 0.0f, 13);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31608v, c5155q2, 0);
            int i13 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            float f8 = 2;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10222m(AbstractC6075a.m10201l(c7735n3, 0.0f, f8, 0.0f, 0.0f, 13), f8, 14), AbstractC1523g.m3266b(f8)), j8, AbstractC10513V.f44630a), c5155q2, 0);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n3, 9, 0.0f, 0.0f, 0.0f, 14), j9, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, (i11 & 14) | 48, 0, 65528);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
            enumC4526A2 = enumC4526A3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4572p(str, c7735n2, enumC4526A2, i8, i9, 1);
        }
    }

    /* renamed from: j */
    public static final void m7611j(String str, String str2, String str3, InterfaceC5040a interfaceC5040a, C7735n c7735n, String str4, C5155q c5155q, int i8, int i9) {
        int i10;
        String str5;
        int i11;
        C7728g c7728g;
        String str6;
        C1386i c1386i;
        C7735n c7735n2;
        C1386i c1386i2;
        C1388j c1388j;
        float f8;
        int i12;
        float f9;
        C7735n c7735n3;
        int i13;
        C7735n c7735n4;
        String str7;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "kicker");
        AbstractC5444k.m9028h(str2, "title");
        c5155q2.m8509a0(-619929448);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q2.m8520g(str3) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        int i14 = i10 | 24576;
        int i15 = i9 & 32;
        if (i15 != 0) {
            i11 = i10 | 221184;
            str5 = str4;
        } else {
            str5 = str4;
            i11 = i14 | (c5155q2.m8520g(str5) ? 131072 : 65536);
        }
        if ((i11 & 74899) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n4 = c7735n;
            str7 = str5;
        } else {
            C7735n c7735n5 = C7735n.f31624m;
            String str8 = i15 != 0 ? null : str5;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n5, 1.0f);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g2 = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g2, c5155q2, 0);
            int i16 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i3 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m591a);
            C1386i c1386i4 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n);
            C1386i c1386i5 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i5);
            }
            C1386i c1386i6 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n5, 1.0f), 0.0f, 0.0f, 0.0f, 14, 7);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
            int i17 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i5);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c2);
            c5155q2.m8506Y(-1307241645);
            if (str8 != null) {
                String str9 = str8;
                InterfaceC7738q m10175a = AbstractC6065a.m10175a(AbstractC10102f.m16047N(AbstractC6079e.m10222m(c7735n5, 56, 76), AbstractC1523g.m3266b(6)), new C10505M(AbstractC1148q.m2345h0(new C10548x(AbstractC7504j.m13023a(c5155q2).f30948a.f16751G), new C10548x(AbstractC7504j.m13023a(c5155q2).f30948a.f16754J)), null, 0L, 9187343241974906880L));
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                int i18 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10175a);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m587e);
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m8533n3);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i18))) {
                    AbstractC10303E.m16437A(i18, c5155q2, i18, c1386i5);
                }
                AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c3);
                c1386i2 = c1386i5;
                c7735n2 = c7735n5;
                c1386i = c1386i4;
                f8 = 1.0f;
                c7728g = c7728g2;
                c1388j = c1388j2;
                AbstractC7585p.m13184c(str9, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, ((i11 >> 15) & 14) | 1573296, 4024);
                str6 = str9;
                c5155q2 = c5155q;
                c5155q2.m8536q(true);
            } else {
                c7728g = c7728g2;
                str6 = str8;
                c1386i = c1386i4;
                c7735n2 = c7735n5;
                c1386i2 = c1386i5;
                c1388j = c1388j2;
                f8 = 1.0f;
            }
            c5155q2.m8536q(false);
            if (f8 <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", f8, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(f8 <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            if (str6 != null) {
                f9 = 12;
                i12 = 0;
            } else {
                i12 = 0;
                f9 = 0;
            }
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(layoutWeightElement, f9, 0.0f, 8, 0.0f, 10);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q2, i12);
            int i19 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10201l2);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i, c5155q2, m8533n4);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i19))) {
                AbstractC10303E.m16437A(i19, c5155q2, i19, c1386i2);
            }
            AbstractC5157r.m8579d0(c1386i6, c5155q2, m13360c4);
            String upperCase = str.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, 0L, 0L, null, null, AbstractC3488b.m6367H(1.8d), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19471r;
            AbstractC4237E3.m7395b(upperCase, null, ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q, 196608, 0, 65498);
            AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n2, 0.0f, 3, 0.0f, 0.0f, 13), AbstractC7504j.m13028f(c5155q), 0L, c4871t, null, 0L, null, 0L, 2, false, 2, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16147h, c5155q, ((i11 >> 3) & 14) | 196656, 3120, 55256);
            c5155q2 = c5155q;
            c5155q2.m8506Y(1053276681);
            if (str3 == null || AbstractC7049p.m12354c1(str3)) {
                c7735n3 = c7735n2;
            } else {
                C7735n c7735n6 = c7735n2;
                c7735n3 = c7735n6;
                AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n6, 0.0f, 4, 0.0f, 0.0f, 13), AbstractC7504j.m13023a(c5155q2).f30949b, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, c5155q, ((i11 >> 6) & 14) | 48, 3120, 55288);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-1307177678);
            if (interfaceC5040a != null) {
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q2));
                c5155q2 = c5155q;
                i13 = 3;
                AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6079e.m10221l(c7735n3, 40), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q, 6, 4), false, m6866h, AbstractC6929b.m12224b(-841988383, new C3846X0(m6858c, i13), c5155q2), c5155q2, ((i11 >> 9) & 14) | 196608, 20);
            } else {
                i13 = 3;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            m7616o(0, i13, c5155q2, null);
            c5155q2.m8536q(true);
            c7735n4 = c7735n3;
            str7 = str6;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3940q2(str, str2, str3, interfaceC5040a, c7735n4, str7, i8, i9);
        }
    }

    /* renamed from: k */
    public static final void m7612k(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC7738q interfaceC7738q2;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(62106688);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = i11 != 0 ? C7735n.f31624m : interfaceC7738q;
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(7, false), AbstractC6929b.m12224b(-991525097, new C3920m2((C3679c) c5155q.m8530l(AbstractC3682f.f13371a), interfaceC7738q3, c6928a, 1), c5155q), c5155q, (i10 & 14) | 432, 0);
            interfaceC7738q2 = interfaceC7738q3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4572p(interfaceC5040a, interfaceC7738q2, c6928a, i8, i9, 0);
        }
    }

    /* renamed from: l */
    public static final void m7613l(String str, String str2, String str3, C7735n c7735n, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "kicker");
        AbstractC5444k.m9028h(str2, "title");
        c5155q2.m8509a0(-1004645903);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8520g(str2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(str3) ? 256 : 128;
        }
        int i10 = i9 | 3072;
        if ((i10 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            String upperCase = str.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(c5115v0)).f16154o, 0L, 0L, null, null, AbstractC3488b.m6367H(1.8d), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19471r;
            AbstractC4237E3.m7395b(upperCase, null, ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, m6723a, c5155q, 196608, 0, 65498);
            AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n3, 0.0f, 5, 0.0f, 0.0f, 13), AbstractC7504j.m13028f(c5155q), 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16147h, c5155q, ((i10 >> 3) & 14) | 196656, 0, 65496);
            c5155q2 = c5155q;
            c5155q2.m8506Y(1847724583);
            if (str3 != null && !AbstractC7049p.m12354c1(str3)) {
                AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n3, 0.0f, 8, 0.0f, 0.0f, 13), AbstractC7504j.m13029g(c5155q2), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16151l, c5155q2, ((i10 >> 6) & 14) | 48, 0, 65528);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(str, (Object) str2, (Object) str3, (Object) c7735n2, i8, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [i0.q] */
    /* renamed from: m */
    public static final void m7614m(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8) {
        long j8;
        C7735n c7735n;
        long j9;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(-324536852);
        if (((i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8524i(interfaceC5040a) ? 256 : 128)) & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            C3679c c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            C1522f m3266b = AbstractC1523g.m3266b(8);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), c3679c.m6847i() ? 48 : 44);
            c5155q2.m8506Y(1652716464);
            InterfaceC7738q m6856a = c3679c.m6847i() ? AbstractC3692p.m6856a(c7735n2, m6858c, m3266b, 0.0f, c5155q2, 6, 4) : c7735n2;
            c5155q2.m8536q(false);
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(m10216g.mo483j(m6856a), m3266b);
            if (z8) {
                c5155q2.m8506Y(1652721971);
                j8 = ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            } else {
                c5155q2.m8506Y(1652722680);
                j8 = AbstractC7504j.m13023a(c5155q2).f30954g;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j8), AbstractC10513V.f44630a);
            c5155q2.m8506Y(1652723792);
            if (c3679c.m6847i()) {
                c7735n = c7735n2;
            } else {
                ?? m6856a2 = AbstractC3692p.m6856a(c7735n2, m6858c, m3266b, 0.0f, c5155q2, 6, 4);
                c7735n = c7735n2;
                c7735n2 = m6856a2;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10176b.mo483j(c7735n2), z8, null, new C3220h(0), interfaceC5040a, 2);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10179e);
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
            String upperCase = str.toUpperCase(Locale.ROOT);
            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
            C3617M m6723a = C3617M.m6723a(((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m, 0L, 0L, null, null, AbstractC3488b.m6368I(1), null, null, 0, 0L, null, 16777087);
            C4871t c4871t = C4871t.f19471r;
            if (z8) {
                c5155q2.m8506Y(-1159473106);
                j9 = AbstractC7504j.m13025c(c5155q2);
            } else {
                c5155q2.m8506Y(-1159472363);
                j9 = AbstractC7504j.m13023a(c5155q2).f30955h;
            }
            c5155q2.m8536q(false);
            AbstractC4237E3.m7395b(upperCase, AbstractC6075a.m10199j(c7735n, 12, 0.0f, 2), m6858c.m6864f(j9), 0L, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, m6723a, c5155q, 196656, 3120, 55256);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4566j(str, z8, interfaceC5040a, interfaceC7738q, i8, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0075  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7615n(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8, boolean z9) {
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        int i12;
        C3679c c3679c;
        C1522f c1522f;
        InterfaceC7738q interfaceC7738q2;
        boolean z12;
        int i13;
        long j8;
        boolean z13;
        boolean z14;
        InterfaceC7738q interfaceC7738q3;
        C5154p0 m8541v;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "text");
        AbstractC5444k.m9028h(interfaceC5040a, "onClick");
        c5155q2.m8509a0(-868467102);
        if ((i8 & 6) == 0) {
            i10 = (c5155q2.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i14 = i9 & 4;
        if (i14 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        int i15 = i9 & 8;
        if (i15 != 0) {
            i10 |= 3072;
        } else if ((i8 & 3072) == 0) {
            z10 = z8;
            i10 |= c5155q2.m8522h(z10) ? 2048 : 1024;
            i11 = i9 & 16;
            if (i11 == 0) {
                i10 |= 24576;
            } else if ((i8 & 24576) == 0) {
                z11 = z9;
                i10 |= c5155q2.m8522h(z11) ? 16384 : 8192;
                i12 = i10;
                if ((i12 & 9363) == 9362 || !c5155q2.m8487E()) {
                    InterfaceC7738q interfaceC7738q4 = C7735n.f31624m;
                    InterfaceC7738q interfaceC7738q5 = i14 != 0 ? interfaceC7738q4 : interfaceC7738q;
                    if (i15 != 0) {
                        z10 = true;
                    }
                    boolean z15 = i11 != 0 ? false : z11;
                    c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
                    C1522f m3265a = c3679c.m6847i() ? AbstractC1523g.m3265a() : AbstractC1523g.m3266b(6);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    InterfaceC7738q m10218i = AbstractC6079e.m10218i(interfaceC7738q5, 36, 0.0f, 2);
                    c5155q2.m8506Y(-1373196986);
                    if (c3679c.m6847i()) {
                        c1522f = m3265a;
                        interfaceC7738q2 = AbstractC3692p.m6856a(interfaceC7738q4, m6858c, c1522f, 0.0f, c5155q2, 6, 4);
                    } else {
                        c1522f = m3265a;
                        interfaceC7738q2 = interfaceC7738q4;
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(m10218i.mo483j(interfaceC7738q2), c1522f);
                    c5155q2.m8506Y(-1373193370);
                    if (!c3679c.m6847i()) {
                        interfaceC7738q4 = AbstractC3692p.m6856a(interfaceC7738q4, m6858c, c1522f, 0.0f, c5155q2, 6, 4);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N.mo483j(interfaceC7738q4), m6858c.m6859a(C10548x.f44720h), c1522f);
                    InterfaceC7738q interfaceC7738q6 = interfaceC7738q5;
                    z12 = z10;
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b, z12, null, new C3220h(0), interfaceC5040a, 2), c3679c.m6847i() ? 18 : 10, c3679c.m6847i() ? 6 : 8);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
                    i13 = c5155q2.f20740P;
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
                    if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
                    C4871t c4871t = z15 ? C4871t.f19470q : C4871t.f19469p;
                    if (!z12) {
                        c5155q2.m8506Y(285870699);
                        j8 = AbstractC7504j.m13023a(c5155q2).f30955h;
                        c5155q2.m8536q(false);
                    } else if (z15) {
                        c5155q2.m8506Y(285872479);
                        c5155q2.m8536q(false);
                        j8 = AbstractC7504j.f30960a;
                    } else {
                        c5155q2.m8506Y(285873665);
                        j8 = AbstractC7504j.m13023a(c5155q2).f30949b;
                        c5155q2.m8536q(false);
                    }
                    AbstractC4237E3.m7395b(str, null, m6858c.m6864f(j8), 0L, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m, c5155q, i12 & 14, 3072, 57306);
                    c5155q2 = c5155q;
                    c5155q2.m8536q(true);
                    z13 = z12;
                    z14 = z15;
                    interfaceC7738q3 = interfaceC7738q6;
                } else {
                    c5155q2.m8500S();
                    interfaceC7738q3 = interfaceC7738q;
                    z13 = z10;
                    z14 = z11;
                }
                m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C4195v1(str, interfaceC5040a, interfaceC7738q3, z13, z14, i8, i9, 1);
                    return;
                }
                return;
            }
            z11 = z9;
            i12 = i10;
            if ((i12 & 9363) == 9362) {
            }
            InterfaceC7738q interfaceC7738q42 = C7735n.f31624m;
            if (i14 != 0) {
            }
            if (i15 != 0) {
            }
            if (i11 != 0) {
            }
            c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
            if (c3679c.m6847i()) {
            }
            C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
            InterfaceC7738q m10218i2 = AbstractC6079e.m10218i(interfaceC7738q5, 36, 0.0f, 2);
            c5155q2.m8506Y(-1373196986);
            if (c3679c.m6847i()) {
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(m10218i2.mo483j(interfaceC7738q2), c1522f);
            c5155q2.m8506Y(-1373193370);
            if (!c3679c.m6847i()) {
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2.mo483j(interfaceC7738q42), m6858c2.m6859a(C10548x.f44720h), c1522f);
            InterfaceC7738q interfaceC7738q62 = interfaceC7738q5;
            z12 = z10;
            InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b2, z12, null, new C3220h(0), interfaceC5040a, 2), c3679c.m6847i() ? 18 : 10, c3679c.m6847i() ? 6 : 8);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
            i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10198i2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
            C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
            C4871t c4871t2 = z15 ? C4871t.f19470q : C4871t.f19469p;
            if (!z12) {
            }
            AbstractC4237E3.m7395b(str, null, m6858c2.m6864f(j8), 0L, c4871t2, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m2, c5155q, i12 & 14, 3072, 57306);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            z13 = z12;
            z14 = z15;
            interfaceC7738q3 = interfaceC7738q62;
            m8541v = c5155q2.m8541v();
            if (m8541v != null) {
            }
        }
        z10 = z8;
        i11 = i9 & 16;
        if (i11 == 0) {
        }
        z11 = z9;
        i12 = i10;
        if ((i12 & 9363) == 9362) {
        }
        InterfaceC7738q interfaceC7738q422 = C7735n.f31624m;
        if (i14 != 0) {
        }
        if (i15 != 0) {
        }
        if (i11 != 0) {
        }
        c3679c = (C3679c) c5155q2.m8530l(AbstractC3682f.f13371a);
        if (c3679c.m6847i()) {
        }
        C3693q m6858c22 = AbstractC3692p.m6858c(c5155q2);
        InterfaceC7738q m10218i22 = AbstractC6079e.m10218i(interfaceC7738q5, 36, 0.0f, 2);
        c5155q2.m8506Y(-1373196986);
        if (c3679c.m6847i()) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m16047N22 = AbstractC10102f.m16047N(m10218i22.mo483j(interfaceC7738q2), c1522f);
        c5155q2.m8506Y(-1373193370);
        if (!c3679c.m6847i()) {
        }
        c5155q2.m8536q(false);
        InterfaceC7738q m10176b22 = AbstractC6065a.m10176b(m16047N22.mo483j(interfaceC7738q422), m6858c22.m6859a(C10548x.f44720h), c1522f);
        InterfaceC7738q interfaceC7738q622 = interfaceC7738q5;
        z12 = z10;
        InterfaceC7738q m10198i22 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b22, z12, null, new C3220h(0), interfaceC5040a, 2), c3679c.m6847i() ? 18 : 10, c3679c.m6847i() ? 6 : 8);
        InterfaceC0997J m587e22 = AbstractC0254s.m587e(C7723b.f31603q, false);
        i13 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q2.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q2, m10198i22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c22);
        C3617M c3617m22 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
        C4871t c4871t22 = z15 ? C4871t.f19470q : C4871t.f19469p;
        if (!z12) {
        }
        AbstractC4237E3.m7395b(str, null, m6858c22.m6864f(j8), 0L, c4871t22, null, 0L, null, 0L, 0, false, 1, 0, null, c3617m22, c5155q, i12 & 14, 3072, 57306);
        c5155q2 = c5155q;
        c5155q2.m8536q(true);
        z13 = z12;
        z14 = z15;
        interfaceC7738q3 = interfaceC7738q622;
        m8541v = c5155q2.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: o */
    public static final void m7616o(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i10;
        c5155q.m8509a0(-1796769949);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if (((i10 | 48) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), 1);
            c5155q.m8506Y(-119060569);
            long j8 = AbstractC7504j.m13023a(c5155q).f30950c;
            c5155q.m8536q(false);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m10216g, j8, AbstractC10513V.f44630a), c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3928o0(i8, i9, 2, interfaceC7738q);
        }
    }

    /* renamed from: p */
    public static final void m7617p(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1035352946);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4556c0 m8898K = AbstractC5427e.m8898K(c5155q);
            WeakHashMap weakHashMap = C0194G0.f664w;
            int mo478a = C0222c.m557f(c5155q).f675k.mo478a((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f));
            C4221B2 m7507f = AbstractC4416r1.m7507f(6, 2, c5155q);
            c5155q.m8506Y(-1458207884);
            long m13027e = m8898K != null ? C10548x.f44720h : AbstractC7504j.m13027e(c5155q);
            c5155q.m8536q(false);
            float f8 = 16;
            AbstractC4416r1.m7502a(interfaceC5040a, null, m7507f, 0.0f, AbstractC1523g.m3267c(f8, f8, 0.0f, 12), m13027e, AbstractC7504j.m13028f(c5155q), 0, 0L, null, new C3964v1(1, m8898K), null, AbstractC6929b.m12224b(1147334671, new C3969w1(interfaceC7738q, m8898K, mo478a, c6928a, 1), c5155q), c5155q, (i9 & 14) | 817889280, 2314);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3921m3(interfaceC5040a, interfaceC7738q, c6928a, i8, 2);
        }
    }

    /* renamed from: q */
    public static final void m7618q(final String str, final String str2, final String str3, final String str4, final float f8, final boolean z8, C7735n c7735n, C5155q c5155q, final int i8) {
        long j8;
        long j9;
        C1388j c1388j;
        C1386i c1386i;
        final C7735n c7735n2;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "sizeLabel");
        AbstractC5444k.m9028h(str2, "noteLabel");
        AbstractC5444k.m9028h(str3, "freeLabel");
        AbstractC5444k.m9028h(str4, "afterLabel");
        c5155q2.m8509a0(50874508);
        int i9 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8520g(str2) ? 32 : 16) | (c5155q2.m8520g(str3) ? 256 : 128) | (c5155q2.m8520g(str4) ? 2048 : 1024) | (c5155q2.m8514d(f8) ? 16384 : 8192) | (c5155q2.m8522h(z8) ? 131072 : 65536) | 1572864;
        if ((i9 & 599187) == 599186 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            float m6300D = AbstractC3487a.m6300D(f8, 0.0f, 1.0f);
            c5155q2.m8506Y(1645770918);
            long j10 = z8 ? AbstractC7504j.f30960a : ((C10548x) c5155q2.m8530l(AbstractC7506l.f30966a)).f44723a;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(1645773432);
            long m13028f = z8 ? AbstractC7504j.f30960a : AbstractC7504j.m13028f(c5155q2);
            c5155q2.m8536q(false);
            c5155q2.m8506Y(1645775545);
            if (z8) {
                j9 = AbstractC7504j.f30960a;
                j8 = j10;
            } else {
                j8 = j10;
                j9 = AbstractC7504j.m13023a(c5155q2).f30949b;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 10, 0.0f, 0.0f, 13);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m591a);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i4);
            }
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c);
            m7616o(0, 3, c5155q2, null);
            InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 11, 0.0f, 0.0f, 13);
            C7729h c7729h = C7723b.f31610x;
            C0222c c0222c = AbstractC0240l.f806a;
            C0265x0 m589b = AbstractC0261v0.m589b(c0222c, c7729h, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l2);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i4);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m13360c2);
            C0269z0 c0269z0 = C0269z0.f889a;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            long j11 = j8;
            AbstractC4237E3.m7395b(str, null, m13028f, 0L, C4871t.f19471r, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16147h, c5155q, (i9 & 14) | 196608, 0, 65498);
            AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n3, 1.0f, true));
            AbstractC4237E3.m7395b(str2, null, AbstractC7504j.m13023a(c5155q).f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, (i9 >> 3) & 14, 0, 65530);
            c5155q.m8536q(true);
            float f9 = 9;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, f9, 0.0f, 7, 5), 2), AbstractC1523g.m3266b(99));
            long j12 = AbstractC7504j.m13023a(c5155q).f30953f;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, j12, c2792a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10176b);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c1388j = c1388j2;
                c5155q.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c3);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10212c(AbstractC6079e.m10214e(c7735n3, m6300D), 1.0f), j11, c2792a), c5155q, 0);
            c5155q.m8536q(true);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c, C7723b.f31608v, c5155q, 0);
            int i13 = c5155q.f20740P;
            InterfaceC5142j0 m8533n4 = c5155q.m8533n();
            InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10214e);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q, m589b2);
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n4);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q, i13, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c4);
            AbstractC4237E3.m7395b(str3, null, AbstractC7504j.m13023a(c5155q).f30949b, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, (i9 >> 6) & 14, 0, 65530);
            AbstractC4759u.m7893n(c5155q, c0269z0.mo536a(c7735n3, 1.0f, true));
            AbstractC4237E3.m7395b(str4, null, j9, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(c5115v0)).f16154o, c5155q, (i9 >> 9) & 14, 0, 65530);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            m7616o(6, 2, c5155q2, AbstractC6075a.m10201l(c7735n3, 0.0f, f9, 0.0f, 0.0f, 13));
            c5155q2.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, str2, str3, str4, f8, z8, c7735n2, i8) { // from class: T4.g

                /* renamed from: m */
                public final /* synthetic */ String f17696m;

                /* renamed from: n */
                public final /* synthetic */ String f17697n;

                /* renamed from: o */
                public final /* synthetic */ String f17698o;

                /* renamed from: p */
                public final /* synthetic */ String f17699p;

                /* renamed from: q */
                public final /* synthetic */ float f17700q;

                /* renamed from: r */
                public final /* synthetic */ boolean f17701r;

                /* renamed from: s */
                public final /* synthetic */ C7735n f17702s;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    boolean z9 = this.f17701r;
                    C7735n c7735n4 = this.f17702s;
                    AbstractC4582z.m7618q(this.f17696m, this.f17697n, this.f17698o, this.f17699p, this.f17700q, z9, c7735n4, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: r */
    public static final void m7619r(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(-734647167);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC6463r.m11186f(interfaceC5040a, new C7388o(3), AbstractC6929b.m12224b(962505866, new C3979y1(interfaceC7738q, 1, c6928a), c5155q), c5155q, (i9 & 14) | 432, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3921m3(interfaceC5040a, interfaceC7738q, c6928a, i8, 1);
        }
    }
}
