package p413v6;

import java.util.HashMap;
import p006A6.AbstractC0176a;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p316k1.AbstractC8970b;
import p395t2.AbstractC10980c;
import p439y6.AbstractC12273a;

/* renamed from: v6.b */
/* loaded from: classes.dex */
public final class C11549b {

    /* renamed from: a */
    public final String f49151a;

    /* renamed from: b */
    public final InterfaceC5042c f49152b;

    /* renamed from: c */
    public final InterfaceC5042c f49153c;

    /* renamed from: d */
    public final boolean f49154d;

    /* renamed from: e */
    public final InterfaceC5042c f49155e;

    /* renamed from: f */
    public final C11548a f49156f;

    /* renamed from: g */
    public final InterfaceC5042c f49157g;

    /* renamed from: h */
    public final HashMap f49158h = new HashMap();

    public C11549b(String str, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, boolean z8, InterfaceC5042c interfaceC5042c3, C11548a c11548a, InterfaceC5042c interfaceC5042c4) {
        this.f49151a = str;
        this.f49152b = interfaceC5042c;
        this.f49153c = interfaceC5042c2;
        this.f49154d = z8;
        this.f49155e = interfaceC5042c3;
        this.f49156f = c11548a;
        this.f49157g = interfaceC5042c4;
    }

    /* renamed from: a */
    public final double m18824a(AbstractC12273a abstractC12273a) {
        double d8;
        double d9 = abstractC12273a.f51855d;
        boolean z8 = d9 < 0.0d;
        InterfaceC5042c interfaceC5042c = this.f49155e;
        InterfaceC5042c interfaceC5042c2 = this.f49157g;
        if (interfaceC5042c2 == null) {
            boolean z9 = z8;
            double doubleValue = ((Number) this.f49153c.mo350c(abstractC12273a)).doubleValue();
            if (interfaceC5042c != null) {
                double m18824a = ((C11549b) interfaceC5042c.mo350c(abstractC12273a)).m18824a(abstractC12273a);
                C11548a c11548a = this.f49156f;
                if (c11548a != null) {
                    double m18823a = c11548a.m18823a(d9);
                    double m425e = AbstractC0176a.m425e(m18824a);
                    double m425e2 = AbstractC0176a.m425e(doubleValue);
                    double max = Math.max(m425e, m425e2);
                    if (max != m425e2) {
                        m425e = m425e2;
                    }
                    if ((max + 5.0d) / (m425e + 5.0d) < m18823a) {
                        doubleValue = AbstractC8970b.m15033r(m18824a, m18823a);
                    }
                    if (z9) {
                        doubleValue = AbstractC8970b.m15033r(m18824a, m18823a);
                    }
                    if (this.f49154d && 50.0d <= doubleValue && doubleValue < 60.0d) {
                        double m425e3 = AbstractC0176a.m425e(49.0d);
                        double m425e4 = AbstractC0176a.m425e(m18824a);
                        double max2 = Math.max(m425e3, m425e4);
                        if (max2 != m425e4) {
                            m425e3 = m425e4;
                        }
                        return (max2 + 5.0d) / (m425e3 + 5.0d) >= m18823a ? 49.0d : 60.0d;
                    }
                }
            }
            return doubleValue;
        }
        C11555h c11555h = (C11555h) interfaceC5042c2.mo350c(abstractC12273a);
        C11549b c11549b = c11555h.f49164a;
        EnumC11556i enumC11556i = EnumC11556i.f49166m;
        AbstractC5444k.m9025e(interfaceC5042c);
        double m18824a2 = ((C11549b) interfaceC5042c.mo350c(abstractC12273a)).m18824a(abstractC12273a);
        boolean equals = this.f49151a.equals(c11549b.f49151a);
        double d10 = abstractC12273a.f51854c ? 1 : -1;
        C11548a c11548a2 = c11549b.f49156f;
        AbstractC5444k.m9025e(c11548a2);
        double m18823a2 = c11548a2.m18823a(d9);
        C11549b c11549b2 = c11555h.f49165b;
        C11548a c11548a3 = c11549b2.f49156f;
        AbstractC5444k.m9025e(c11548a3);
        double m18823a3 = c11548a3.m18823a(d9);
        double doubleValue2 = ((Number) c11549b.f49153c.mo350c(abstractC12273a)).doubleValue();
        double m425e5 = AbstractC0176a.m425e(m18824a2);
        boolean z10 = z8;
        double m425e6 = AbstractC0176a.m425e(doubleValue2);
        double max3 = Math.max(m425e5, m425e6);
        if (max3 != m425e6) {
            m425e5 = m425e6;
        }
        if ((max3 + 5.0d) / (m425e5 + 5.0d) < m18823a2) {
            doubleValue2 = AbstractC8970b.m15033r(m18824a2, m18823a2);
        }
        double doubleValue3 = ((Number) c11549b2.f49153c.mo350c(abstractC12273a)).doubleValue();
        double m425e7 = AbstractC0176a.m425e(m18824a2);
        double m425e8 = AbstractC0176a.m425e(doubleValue3);
        double max4 = Math.max(m425e7, m425e8);
        if (max4 != m425e8) {
            m425e7 = m425e8;
        }
        if ((max4 + 5.0d) / (m425e7 + 5.0d) < m18823a3) {
            doubleValue3 = AbstractC8970b.m15033r(m18824a2, m18823a3);
        }
        if (z10) {
            doubleValue2 = AbstractC8970b.m15033r(m18824a2, m18823a2);
            doubleValue3 = AbstractC8970b.m15033r(m18824a2, m18823a3);
        }
        if ((doubleValue3 - doubleValue2) * d10 < 10.0d) {
            double d11 = 10.0d * d10;
            double m6299C = AbstractC3487a.m6299C(doubleValue2 + d11, 0.0d, 100.0d);
            if ((m6299C - doubleValue2) * d10 < 10.0d) {
                doubleValue2 = AbstractC3487a.m6299C(m6299C - d11, 0.0d, 100.0d);
            }
            doubleValue3 = m6299C;
        }
        if (50.0d > doubleValue2 || doubleValue2 >= 60.0d) {
            if (50.0d <= doubleValue3 && doubleValue3 < 60.0d) {
                doubleValue3 = d10 > 0.0d ? 60.0d : 49.0d;
            }
            d8 = doubleValue2;
        } else if (d10 > 0.0d) {
            doubleValue3 = Math.max(doubleValue3, (10.0d * d10) + 60.0d);
            d8 = 60.0d;
        } else {
            doubleValue3 = Math.min(doubleValue3, (10.0d * d10) + 49.0d);
            d8 = 49.0d;
        }
        return equals ? d8 : doubleValue3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11549b)) {
            return false;
        }
        C11549b c11549b = (C11549b) obj;
        return this.f49151a.equals(c11549b.f49151a) && this.f49152b.equals(c11549b.f49152b) && this.f49153c.equals(c11549b.f49153c) && this.f49154d == c11549b.f49154d && AbstractC5444k.m9023c(this.f49155e, c11549b.f49155e) && AbstractC5444k.m9023c(this.f49156f, c11549b.f49156f) && AbstractC5444k.m9023c(this.f49157g, c11549b.f49157g);
    }

    public final int hashCode() {
        int m17930l = (AbstractC10980c.m17930l(this.f49154d) + ((this.f49153c.hashCode() + ((this.f49152b.hashCode() + (this.f49151a.hashCode() * 31)) * 31)) * 31)) * 31;
        InterfaceC5042c interfaceC5042c = this.f49155e;
        int hashCode = (m17930l + (interfaceC5042c == null ? 0 : interfaceC5042c.hashCode())) * 961;
        C11548a c11548a = this.f49156f;
        int hashCode2 = (hashCode + (c11548a == null ? 0 : c11548a.hashCode())) * 31;
        InterfaceC5042c interfaceC5042c2 = this.f49157g;
        return (hashCode2 + (interfaceC5042c2 != null ? interfaceC5042c2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "DynamicColor(name=" + this.f49151a + ", palette=" + this.f49152b + ", tone=" + this.f49153c + ", isBackground=" + this.f49154d + ", background=" + this.f49155e + ", secondBackground=null, contrastCurve=" + this.f49156f + ", toneDeltaPair=" + this.f49157g + ", opacity=null)";
    }
}
