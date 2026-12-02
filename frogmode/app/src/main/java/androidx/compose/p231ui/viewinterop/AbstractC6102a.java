package androidx.compose.p231ui.viewinterop;

import android.content.Context;
import android.view.View;
import androidx.compose.p231ui.focus.FocusTargetNode$FocusTargetElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC6230w;
import p044F0.C1020d0;
import p062H0.C1351G;
import p062H0.C1386i;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p073I3.InterfaceC1761g;
import p097L1.AbstractC2789f;
import p162T.C4249H0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5151o;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p268f0.AbstractC7071m;
import p268f0.InterfaceC7069k;
import p269f1.AbstractC7080g;
import p269f1.C7074a;
import p269f1.C7083j;
import p269f1.C7084k;
import p269f1.C7088o;
import p295i0.AbstractC7739r;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: androidx.compose.ui.viewinterop.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6102a {
    /* JADX WARN: Removed duplicated region for block: B:32:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0077  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m10280a(InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, C5155q c5155q, int i8, int i9) {
        int i10;
        InterfaceC5042c interfaceC5042c4;
        int i11;
        InterfaceC5142j0 m8533n;
        InterfaceC6230w interfaceC6230w;
        InterfaceC1761g interfaceC1761g;
        boolean m8524i;
        Object m8497O;
        InterfaceC6230w interfaceC6230w2;
        InterfaceC5142j0 interfaceC5142j0;
        InterfaceC1761g interfaceC1761g2;
        InterfaceC5042c interfaceC5042c5;
        InterfaceC5042c interfaceC5042c6;
        C5154p0 m8541v;
        c5155q.m8509a0(-180024211);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i12 = i10 | 384;
        if ((i8 & 3072) == 0) {
            i12 |= c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024;
        }
        int i13 = i9 & 16;
        if (i13 != 0) {
            i12 |= 24576;
        } else if ((i8 & 24576) == 0) {
            interfaceC5042c4 = interfaceC5042c3;
            i12 |= c5155q.m8524i(interfaceC5042c4) ? 16384 : 8192;
            if ((i12 & 9363) == 9362 || !c5155q.m8487E()) {
                InterfaceC5042c interfaceC5042c7 = i13 == 0 ? C7074a.f28438r : interfaceC5042c4;
                i11 = c5155q.f20740P;
                InterfaceC7738q mo483j = interfaceC7738q.mo483j(FocusGroupPropertiesElement.f24558m);
                FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement = FocusTargetNode$FocusTargetElement.f24512m;
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j.mo483j(focusTargetNode$FocusTargetElement).mo483j(FocusTargetPropertiesElement.f24559m).mo483j(focusTargetNode$FocusTargetElement));
                InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                EnumC6458m enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
                m8533n = c5155q.m8533n();
                interfaceC6230w = (InterfaceC6230w) c5155q.m8530l(AbstractC2789f.f9844a);
                interfaceC1761g = (InterfaceC1761g) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24551e);
                c5155q.m8506Y(608726777);
                int i14 = i12 & 14;
                int i15 = c5155q.f20740P;
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                C5151o m8570Y = AbstractC5157r.m8570Y(c5155q);
                InterfaceC7069k interfaceC7069k = (InterfaceC7069k) c5155q.m8530l(AbstractC7071m.f28433a);
                View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
                m8524i = c5155q.m8524i(context) | ((((i14 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC5042c)) || (i14 & 6) == 4) | c5155q.m8524i(m8570Y) | c5155q.m8524i(interfaceC7069k) | c5155q.m8516e(i15) | c5155q.m8524i(view);
                m8497O = c5155q.m8497O();
                if (!m8524i || m8497O == C5145l.f20694a) {
                    interfaceC6230w2 = interfaceC6230w;
                    interfaceC5142j0 = m8533n;
                    interfaceC1761g2 = interfaceC1761g;
                    Object c7084k = new C7084k(context, interfaceC5042c, m8570Y, interfaceC7069k, i15, view);
                    c5155q.m8525i0(c7084k);
                    m8497O = c7084k;
                } else {
                    interfaceC6230w2 = interfaceC6230w;
                    interfaceC5142j0 = m8533n;
                    interfaceC1761g2 = interfaceC1761g;
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                c5155q.m8501T(null, 125, null, 1);
                c5155q.f20757q = true;
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(interfaceC5040a);
                }
                InterfaceC1392l.f4899d.getClass();
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, interfaceC5142j0);
                AbstractC5157r.m8579d0(C7083j.f28481q, c5155q, m13360c);
                AbstractC5157r.m8579d0(C7083j.f28482r, c5155q, interfaceC6447b);
                AbstractC5157r.m8579d0(C7083j.f28483s, c5155q, interfaceC6230w2);
                AbstractC5157r.m8579d0(C7083j.f28484t, c5155q, interfaceC1761g2);
                AbstractC5157r.m8579d0(C7083j.f28485u, c5155q, enumC6458m);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
                }
                AbstractC5157r.m8579d0(C7083j.f28479o, c5155q, interfaceC5042c7);
                interfaceC5042c5 = interfaceC5042c2;
                AbstractC5157r.m8579d0(C7083j.f28480p, c5155q, interfaceC5042c5);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
                interfaceC5042c6 = interfaceC5042c7;
            } else {
                c5155q.m8500S();
                interfaceC5042c6 = interfaceC5042c4;
                interfaceC5042c5 = interfaceC5042c2;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4249H0(interfaceC5042c, interfaceC7738q, interfaceC5042c5, interfaceC5042c6, i8, i9, 1);
                return;
            }
            return;
        }
        interfaceC5042c4 = interfaceC5042c3;
        if ((i12 & 9363) == 9362) {
        }
        if (i13 == 0) {
        }
        i11 = c5155q.f20740P;
        InterfaceC7738q mo483j2 = interfaceC7738q.mo483j(FocusGroupPropertiesElement.f24558m);
        FocusTargetNode$FocusTargetElement focusTargetNode$FocusTargetElement2 = FocusTargetNode$FocusTargetElement.f24512m;
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, mo483j2.mo483j(focusTargetNode$FocusTargetElement2).mo483j(FocusTargetPropertiesElement.f24559m).mo483j(focusTargetNode$FocusTargetElement2));
        InterfaceC6447b interfaceC6447b2 = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        EnumC6458m enumC6458m2 = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
        m8533n = c5155q.m8533n();
        interfaceC6230w = (InterfaceC6230w) c5155q.m8530l(AbstractC2789f.f9844a);
        interfaceC1761g = (InterfaceC1761g) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24551e);
        c5155q.m8506Y(608726777);
        int i142 = i12 & 14;
        int i152 = c5155q.f20740P;
        Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        C5151o m8570Y2 = AbstractC5157r.m8570Y(c5155q);
        InterfaceC7069k interfaceC7069k2 = (InterfaceC7069k) c5155q.m8530l(AbstractC7071m.f28433a);
        View view2 = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
        m8524i = c5155q.m8524i(context2) | ((((i142 & 14) ^ 6) <= 4 && c5155q.m8520g(interfaceC5042c)) || (i142 & 6) == 4) | c5155q.m8524i(m8570Y2) | c5155q.m8524i(interfaceC7069k2) | c5155q.m8516e(i152) | c5155q.m8524i(view2);
        m8497O = c5155q.m8497O();
        if (m8524i) {
        }
        interfaceC6230w2 = interfaceC6230w;
        interfaceC5142j0 = m8533n;
        interfaceC1761g2 = interfaceC1761g;
        Object c7084k2 = new C7084k(context2, interfaceC5042c, m8570Y2, interfaceC7069k2, i152, view2);
        c5155q.m8525i0(c7084k2);
        m8497O = c7084k2;
        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
        c5155q.m8501T(null, 125, null, 1);
        c5155q.f20757q = true;
        if (c5155q.f20739O) {
        }
        InterfaceC1392l.f4899d.getClass();
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, interfaceC5142j0);
        AbstractC5157r.m8579d0(C7083j.f28481q, c5155q, m13360c2);
        AbstractC5157r.m8579d0(C7083j.f28482r, c5155q, interfaceC6447b2);
        AbstractC5157r.m8579d0(C7083j.f28483s, c5155q, interfaceC6230w2);
        AbstractC5157r.m8579d0(C7083j.f28484t, c5155q, interfaceC1761g2);
        AbstractC5157r.m8579d0(C7083j.f28485u, c5155q, enumC6458m2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q, i11, c1386i2);
        AbstractC5157r.m8579d0(C7083j.f28479o, c5155q, interfaceC5042c7);
        interfaceC5042c5 = interfaceC5042c2;
        AbstractC5157r.m8579d0(C7083j.f28480p, c5155q, interfaceC5042c5);
        c5155q.m8536q(true);
        c5155q.m8536q(false);
        interfaceC5042c6 = interfaceC5042c7;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: b */
    public static final void m10281b(InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, InterfaceC5042c interfaceC5042c2, C5155q c5155q, int i8, int i9) {
        int i10;
        C5155q c5155q2;
        InterfaceC5042c interfaceC5042c3;
        InterfaceC7738q interfaceC7738q2;
        InterfaceC5042c interfaceC5042c4;
        c5155q.m8509a0(-1783766393);
        int i11 = (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        int i12 = i9 & 4;
        if (i12 != 0) {
            i10 = i11 | 384;
        } else {
            i10 = i11 | (c5155q.m8524i(interfaceC5042c2) ? 256 : 128);
        }
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
            interfaceC5042c4 = interfaceC5042c2;
            interfaceC7738q2 = interfaceC7738q;
            interfaceC5042c3 = interfaceC5042c;
        } else {
            C7074a c7074a = C7074a.f28438r;
            InterfaceC5042c interfaceC5042c5 = i12 != 0 ? c7074a : interfaceC5042c2;
            c5155q2 = c5155q;
            m10280a(interfaceC5042c, interfaceC7738q, c7074a, interfaceC5042c5, c5155q2, (i10 & 14) | 3072 | (i10 & 112) | ((i10 << 6) & 57344), 4);
            interfaceC5042c3 = interfaceC5042c;
            interfaceC7738q2 = interfaceC7738q;
            interfaceC5042c4 = interfaceC5042c5;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(interfaceC5042c3, interfaceC7738q2, interfaceC5042c4, i8, i9);
        }
    }

    /* renamed from: c */
    public static final C7088o m10282c(C1351G c1351g) {
        AbstractC7080g abstractC7080g = c1351g.f4674w;
        if (abstractC7080g != null) {
            return (C7088o) abstractC7080g;
        }
        AbstractC5779a.m9578V("Required value was null.");
        throw null;
    }
}
