package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p017C.C0404d;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p349o.AbstractC10303E;

/* renamed from: l5.j6 */
/* loaded from: classes3.dex */
public final class C9913j6 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C9181U7 f42295m;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f42296n;

    /* renamed from: o */
    public final /* synthetic */ boolean f42297o;

    /* renamed from: p */
    public final /* synthetic */ C9180U6 f42298p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f42299q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42300r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f42301s;

    public C9913j6(C9181U7 c9181u7, C9132P2 c9132p2, boolean z8, C9180U6 c9180u6, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f42295m = c9181u7;
        this.f42296n = c9132p2;
        this.f42297o = z8;
        this.f42298p = c9180u6;
        this.f42299q = interfaceC5122Z;
        this.f42300r = interfaceC5122Z2;
        this.f42301s = interfaceC5122Z3;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0280  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        InterfaceC5122Z interfaceC5122Z;
        C9180U6 c9180u6;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z8;
        boolean m8520g;
        Object m8497O;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9132P2 c9132p2 = this.f42296n;
            AbstractC9761T2.m15922k(this.f42295m, c9132p2.f38352c, null, c5155q, 0, 4);
            C7735n c7735n = C7735n.f31624m;
            float f8 = 18;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), f8, 9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(14), C7723b.f31609w, c5155q, 54);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            AbstractC6569A.m11648a(c9132p2.f38361l, EnumC9062H4.f37943x, AbstractC6079e.m10221l(c7735n, 76), null, c5155q, 432, 8);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(3), C7723b.f31611y, c5155q, 6);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, layoutWeightElement);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            boolean z9 = this.f42297o;
            if (z9) {
                str = "Artist";
            } else {
                str = c9132p2.f38367r;
                if (AbstractC7049p.m12354c1(str)) {
                    str = c9132p2.f38354e.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(str, "toLowerCase(...)");
                }
            }
            C9180U6 c9180u62 = this.f42298p;
            AbstractC4237E3.m7395b(str, null, c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41707f, c5155q, 0, 1572864, 65530);
            C5155q c5155q2 = c5155q;
            InterfaceC5122Z interfaceC5122Z3 = this.f42299q;
            Integer num = (Integer) interfaceC5122Z3.getValue();
            c5155q2.m8506Y(847077080);
            InterfaceC5122Z interfaceC5122Z4 = this.f42300r;
            if (num == null) {
                c9180u6 = c9180u62;
                interfaceC5122Z2 = interfaceC5122Z3;
                interfaceC5122Z = interfaceC5122Z4;
            } else {
                interfaceC5122Z = interfaceC5122Z4;
                c9180u6 = c9180u62;
                interfaceC5122Z2 = interfaceC5122Z3;
                AbstractC4237E3.m7395b(AbstractC0203L.m511l(num.intValue(), ((Boolean) interfaceC5122Z4.getValue()).booleanValue() ? " releases" : " tracks"), null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q2, 0, 1572864, 65530);
                c5155q2 = c5155q2;
            }
            if (((Integer) AbstractC10303E.m16465s(c5155q2, false, 847082317, interfaceC5122Z2)) == null) {
                InterfaceC5122Z interfaceC5122Z5 = this.f42301s;
                if (!((List) interfaceC5122Z5.getValue()).isEmpty()) {
                    int size = ((List) interfaceC5122Z5.getValue()).size();
                    C5155q c5155q3 = c5155q2;
                    z8 = false;
                    AbstractC4237E3.m7395b(AbstractC0203L.m511l(size, ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? " releases loaded" : " tracks loaded"), null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q3, 0, 1572864, 65530);
                    c5155q2 = c5155q3;
                    c5155q2.m8536q(z8);
                    c5155q2.m8536q(true);
                    C9181U7 c9181u7 = this.f42295m;
                    boolean m15208g = c9181u7.f38641c.m15208g(c9132p2.f38350a);
                    String str2 = !m15208g ? "Saved" : "Save";
                    c5155q2.m8506Y(-1633490746);
                    m8520g = c5155q2.m8520g(c9181u7) | c5155q2.m8520g(c9132p2);
                    m8497O = c5155q2.m8497O();
                    Object obj4 = C5145l.f20694a;
                    if (!m8520g || m8497O == obj4) {
                        m8497O = new C9996t(c9181u7, c9132p2, 5);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(z8);
                    AbstractC9778V1.m15941c(str2, m15208g, (InterfaceC5040a) m8497O, null, 0, c5155q2, 0, 24);
                    c5155q2.m8536q(true);
                    if (z9) {
                        InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n, f8, 0.0f, 2);
                        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31608v, c5155q2, 6);
                        int i10 = c5155q2.f20740P;
                        InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10199j);
                        c5155q2.m8513c0();
                        if (c5155q2.f20739O) {
                            c5155q2.m8532m(c1388j);
                        } else {
                            c5155q2.m8531l0();
                        }
                        AbstractC5157r.m8579d0(c1386i, c5155q2, m589b2);
                        AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n3);
                        if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                            AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
                        }
                        AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
                        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                        c5155q2.m8506Y(5004770);
                        InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z;
                        boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z6);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8520g2 || m8497O2 == obj4) {
                            m8497O2 = new C9718O3(18, interfaceC5122Z6);
                            c5155q2.m8525i0(m8497O2);
                        }
                        c5155q2.m8536q(z8);
                        AbstractC9778V1.m15941c("Discography", booleanValue, (InterfaceC5040a) m8497O2, null, 0, c5155q2, 6, 24);
                        boolean z10 = !((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                        c5155q2.m8506Y(5004770);
                        boolean m8520g3 = c5155q2.m8520g(interfaceC5122Z6);
                        Object m8497O3 = c5155q2.m8497O();
                        if (m8520g3 || m8497O3 == obj4) {
                            m8497O3 = new C9718O3(19, interfaceC5122Z6);
                            c5155q2.m8525i0(m8497O3);
                        }
                        c5155q2.m8536q(z8);
                        AbstractC9778V1.m15941c("All songs", z10, (InterfaceC5040a) m8497O3, null, 0, c5155q2, 6, 24);
                        c5155q2.m8536q(true);
                    }
                }
            }
            z8 = false;
            c5155q2.m8536q(z8);
            c5155q2.m8536q(true);
            C9181U7 c9181u72 = this.f42295m;
            boolean m15208g2 = c9181u72.f38641c.m15208g(c9132p2.f38350a);
            if (!m15208g2) {
            }
            c5155q2.m8506Y(-1633490746);
            m8520g = c5155q2.m8520g(c9181u72) | c5155q2.m8520g(c9132p2);
            m8497O = c5155q2.m8497O();
            Object obj42 = C5145l.f20694a;
            if (!m8520g) {
            }
            m8497O = new C9996t(c9181u72, c9132p2, 5);
            c5155q2.m8525i0(m8497O);
            c5155q2.m8536q(z8);
            AbstractC9778V1.m15941c(str2, m15208g2, (InterfaceC5040a) m8497O, null, 0, c5155q2, 0, 24);
            c5155q2.m8536q(true);
            if (z9) {
            }
        }
        return C0900B.f3255a;
    }
}
