package p424x;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6078d;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import p004A3.C0140n;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p026D.C0513u;
import p044F0.C1020d0;
import p061H.C1343c;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p137Q0.C3617M;
import p162T.C4364h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p278g1.AbstractC7382i;
import p278g1.C7396w;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: x.n */
/* loaded from: classes3.dex */
public abstract class AbstractC11883n {

    /* renamed from: a */
    public static final C7396w f50223a = new C7396w(14);

    /* renamed from: b */
    public static final C11870a f50224b;

    static {
        long j8 = C10548x.f44717e;
        long j9 = C10548x.f44714b;
        f50224b = new C11870a(j8, j9, j9, C10548x.m17061c(0.38f, j9), C10548x.m17061c(0.38f, j9));
    }

    /* renamed from: a */
    public static final void m19061a(C11870a c11870a, C6928a c6928a, C5155q c5155q, int i8) {
        C7735n c7735n = C7735n.f31624m;
        c5155q.m8509a0(-921259293);
        if ((((c5155q.m8520g(c11870a) ? 4 : 2) | i8 | (c5155q.m8520g(c7735n) ? 32 : 16)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m15015T = AbstractC8970b.m15015T(AbstractC6075a.m10199j(AbstractC6078d.m10209e(AbstractC6065a.m10176b(AbstractC8970b.m15013Q(c7735n, AbstractC11877h.f50205d, AbstractC1523g.m3266b(AbstractC11877h.f50206e)), c11870a.f50185a, AbstractC10513V.f44630a)), 0.0f, AbstractC11877h.f50210i, 1), AbstractC8970b.m15009J(c5155q));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m15015T);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            c6928a.mo360e(C0183B.f648a, c5155q, 54);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0140n(c11870a, c6928a, i8, 9);
        }
    }

    /* renamed from: b */
    public static final void m19062b(String str, boolean z8, C11870a c11870a, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        String str2;
        int i9;
        C5155q c5155q2 = c5155q;
        C7735n c7735n = C7735n.f31624m;
        c5155q2.m8509a0(791018367);
        if ((i8 & 6) == 0) {
            str2 = str;
            i9 = (c5155q2.m8520g(str2) ? 4 : 2) | i8;
        } else {
            str2 = str;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(c11870a) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8520g(c7735n) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8524i(null) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 131072 : 65536;
        }
        int i10 = i9;
        if ((74899 & i10) == 74898 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7729h c7729h = AbstractC11877h.f50207f;
            C0222c c0222c = AbstractC0240l.f806a;
            float f8 = AbstractC11877h.f50209h;
            C0230g m577h = AbstractC0240l.m577h(f8);
            boolean z9 = ((i10 & 112) == 32) | ((i10 & 458752) == 131072);
            Object m8497O = c5155q2.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C1343c(interfaceC5040a, z8);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(AbstractC6065a.m10179e(c7735n, z8, str2, null, (InterfaceC5040a) m8497O, 4), 1.0f);
            float f9 = AbstractC11877h.f50202a;
            float f10 = AbstractC11877h.f50203b;
            float f11 = AbstractC11877h.f50204c;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10223n(m10214e, f9, f11, f10, f11), f8, 0.0f, 2);
            C0265x0 m589b = AbstractC0261v0.m589b(m577h, c7729h, c5155q2, 54);
            int i11 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            c5155q2.m8506Y(554568909);
            c5155q2.m8536q(false);
            C3617M c3617m = new C3617M(z8 ? c11870a.f50186b : c11870a.f50188d, AbstractC11877h.f50211j, AbstractC11877h.f50212k, null, AbstractC11877h.f50214m, null, null, AbstractC11877h.f50208g, AbstractC11877h.f50213l, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC4759u.m7887e(str, new LayoutWeightElement(1.0f, true), c3617m, null, 0, false, 1, 0, c5155q2, (i10 & 14) | 1572864, 440);
            c5155q2 = c5155q2;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C11882m(str, z8, c11870a, interfaceC5040a, i8);
        }
    }

    /* renamed from: c */
    public static final void m19063c(C11875f c11875f, InterfaceC5040a interfaceC5040a, C0513u c0513u, C5155q c5155q, int i8) {
        C11875f c11875f2;
        int i9;
        InterfaceC5040a interfaceC5040a2;
        C0513u c0513u2;
        Object obj = C7735n.f31624m;
        c5155q.m8509a0(712057293);
        if ((i8 & 6) == 0) {
            c11875f2 = c11875f;
            i9 = (c5155q.m8520g(c11875f2) ? 4 : 2) | i8;
        } else {
            c11875f2 = c11875f;
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            interfaceC5040a2 = interfaceC5040a;
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 32 : 16;
        } else {
            interfaceC5040a2 = interfaceC5040a;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(obj) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            c0513u2 = c0513u;
            i9 |= c5155q.m8524i(c0513u2) ? 2048 : 1024;
        } else {
            c0513u2 = c0513u;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            boolean m8520g = c5155q.m8520g((Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a)) | c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                C11870a c11870a = f50224b;
                long j8 = c11870a.f50185a;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int m16884E = AbstractC10513V.m16884E(j8);
                int color = obtainStyledAttributes.getColor(0, m16884E);
                obtainStyledAttributes.recycle();
                if (color != m16884E) {
                    j8 = AbstractC10513V.m16893c(color);
                }
                long j9 = j8;
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = obtainStyledAttributes2.getColorStateList(0);
                obtainStyledAttributes2.recycle();
                long j10 = c11870a.f50186b;
                int m16884E2 = AbstractC10513V.m16884E(j10);
                Integer valueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, m16884E2)) : null;
                if (valueOf != null && valueOf.intValue() != m16884E2) {
                    j10 = AbstractC10513V.m16893c(valueOf.intValue());
                }
                long j11 = j10;
                long j12 = c11870a.f50188d;
                int m16884E3 = AbstractC10513V.m16884E(j12);
                Integer valueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, m16884E3)) : null;
                if (valueOf2 != null && valueOf2.intValue() != m16884E3) {
                    j12 = AbstractC10513V.m16893c(valueOf2.intValue());
                }
                long j13 = j12;
                Object c11870a2 = new C11870a(j9, j11, j11, j13, j13);
                c5155q.m8525i0(c11870a2);
                m8497O = c11870a2;
            }
            int i10 = (i9 & 1022) | ((i9 << 3) & 57344);
            m19064d(c11875f2, interfaceC5040a2, (C11870a) m8497O, c0513u2, c5155q, i10);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(c11875f, interfaceC5040a, c0513u, i8, 6);
        }
    }

    /* renamed from: d */
    public static final void m19064d(C11875f c11875f, InterfaceC5040a interfaceC5040a, C11870a c11870a, C0513u c0513u, C5155q c5155q, int i8) {
        int i9;
        C7735n c7735n = C7735n.f31624m;
        c5155q.m8509a0(1447189339);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c11875f) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(c7735n) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(c11870a) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(c0513u) ? 16384 : 8192;
        }
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC7382i.m12761a(c11875f, interfaceC5040a, f50223a, AbstractC6929b.m12224b(795909757, new C0140n(c11870a, 10, c0513u), c5155q), c5155q, (i9 & 14) | 3456 | (i9 & 112), 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4364h(c11875f, interfaceC5040a, c11870a, c0513u, i8, 4);
        }
    }
}
