package androidx.compose.foundation.text.modifiers;

import java.util.List;
import p050F6.C1157z;
import p062H0.AbstractC1368Y;
import p062H0.AbstractC1382g;
import p104M.C2984d;
import p104M.C2988h;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7737p;
import p395t2.AbstractC10980c;

/* loaded from: classes.dex */
public final class TextAnnotatedStringElement extends AbstractC1368Y {

    /* renamed from: m */
    public final C3625f f24464m;

    /* renamed from: n */
    public final C3617M f24465n;

    /* renamed from: o */
    public final InterfaceC4859h f24466o;

    /* renamed from: p */
    public final InterfaceC5042c f24467p;

    /* renamed from: q */
    public final int f24468q;

    /* renamed from: r */
    public final boolean f24469r;

    /* renamed from: s */
    public final int f24470s;

    /* renamed from: t */
    public final int f24471t;

    /* renamed from: u */
    public final List f24472u;

    /* renamed from: v */
    public final InterfaceC5042c f24473v;

    /* renamed from: w */
    public final InterfaceC5042c f24474w;

    public TextAnnotatedStringElement(C3625f c3625f, C3617M c3617m, InterfaceC4859h interfaceC4859h, InterfaceC5042c interfaceC5042c, int i8, boolean z8, int i9, int i10, List list, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3) {
        this.f24464m = c3625f;
        this.f24465n = c3617m;
        this.f24466o = interfaceC4859h;
        this.f24467p = interfaceC5042c;
        this.f24468q = i8;
        this.f24469r = z8;
        this.f24470s = i9;
        this.f24471t = i10;
        this.f24472u = list;
        this.f24473v = interfaceC5042c2;
        this.f24474w = interfaceC5042c3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        textAnnotatedStringElement.getClass();
        return AbstractC5444k.m9023c(this.f24464m, textAnnotatedStringElement.f24464m) && AbstractC5444k.m9023c(this.f24465n, textAnnotatedStringElement.f24465n) && AbstractC5444k.m9023c(this.f24472u, textAnnotatedStringElement.f24472u) && AbstractC5444k.m9023c(this.f24466o, textAnnotatedStringElement.f24466o) && this.f24467p == textAnnotatedStringElement.f24467p && this.f24474w == textAnnotatedStringElement.f24474w && this.f24468q == textAnnotatedStringElement.f24468q && this.f24469r == textAnnotatedStringElement.f24469r && this.f24470s == textAnnotatedStringElement.f24470s && this.f24471t == textAnnotatedStringElement.f24471t && this.f24473v == textAnnotatedStringElement.f24473v;
    }

    public final int hashCode() {
        int hashCode = (this.f24466o.hashCode() + ((this.f24465n.hashCode() + (this.f24464m.hashCode() * 31)) * 31)) * 31;
        InterfaceC5042c interfaceC5042c = this.f24467p;
        int m17930l = (((((AbstractC10980c.m17930l(this.f24469r) + ((((hashCode + (interfaceC5042c != null ? interfaceC5042c.hashCode() : 0)) * 31) + this.f24468q) * 31)) * 31) + this.f24470s) * 31) + this.f24471t) * 31;
        List list = this.f24472u;
        int hashCode2 = (m17930l + (list != null ? list.hashCode() : 0)) * 31;
        InterfaceC5042c interfaceC5042c2 = this.f24473v;
        int hashCode3 = (hashCode2 + (interfaceC5042c2 != null ? interfaceC5042c2.hashCode() : 0)) * 29791;
        InterfaceC5042c interfaceC5042c3 = this.f24474w;
        return hashCode3 + (interfaceC5042c3 != null ? interfaceC5042c3.hashCode() : 0);
    }

    @Override // p062H0.AbstractC1368Y
    /* renamed from: i */
    public final AbstractC7737p mo2971i() {
        InterfaceC5042c interfaceC5042c = this.f24473v;
        InterfaceC5042c interfaceC5042c2 = this.f24474w;
        C3625f c3625f = this.f24464m;
        C3617M c3617m = this.f24465n;
        InterfaceC4859h interfaceC4859h = this.f24466o;
        InterfaceC5042c interfaceC5042c3 = this.f24467p;
        int i8 = this.f24468q;
        boolean z8 = this.f24469r;
        int i9 = this.f24470s;
        int i10 = this.f24471t;
        List list = this.f24472u;
        C2988h c2988h = new C2988h();
        c2988h.f10801z = c3625f;
        c2988h.f10787A = c3617m;
        c2988h.f10788B = interfaceC4859h;
        c2988h.f10789C = interfaceC5042c3;
        c2988h.f10790D = i8;
        c2988h.f10791E = z8;
        c2988h.f10792F = i9;
        c2988h.f10793G = i10;
        c2988h.f10794H = list;
        c2988h.f10795I = interfaceC5042c;
        c2988h.f10796J = interfaceC5042c2;
        return c2988h;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003b  */
    @Override // p062H0.AbstractC1368Y
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo2972o(AbstractC7737p abstractC7737p) {
        boolean z8;
        boolean m9023c;
        List list;
        List list2;
        boolean z9;
        InterfaceC4859h interfaceC4859h;
        int i8;
        List list3;
        int i9;
        int i10;
        boolean z10;
        InterfaceC5042c interfaceC5042c;
        InterfaceC5042c interfaceC5042c2;
        InterfaceC5042c interfaceC5042c3;
        boolean z11;
        C2988h c2988h = (C2988h) abstractC7737p;
        C3617M c3617m = c2988h.f10787A;
        C3617M c3617m2 = this.f24465n;
        if (c3617m2 == c3617m) {
            c3617m2.getClass();
        } else if (!c3617m2.f13123a.m6693b(c3617m.f13123a)) {
            z8 = true;
            C3625f c3625f = this.f24464m;
            m9023c = AbstractC5444k.m9023c(c2988h.f10801z.f13147m, c3625f.f13147m);
            boolean equals = c2988h.f10801z.m6745b().equals(c3625f.m6745b());
            list = c2988h.f10801z.f13149o;
            List list4 = C1157z.f3959m;
            if (list == null) {
                list = list4;
            }
            list2 = c3625f.f13149o;
            if (list2 != null) {
                list4 = list2;
            }
            z9 = (!m9023c && equals && list.equals(list4) && AbstractC5444k.m9023c(c2988h.f10801z.f13150p, c3625f.f13150p)) ? false : true;
            if (z9) {
                c2988h.f10801z = c3625f;
            }
            if (!m9023c) {
                c2988h.f10800N = null;
            }
            interfaceC4859h = this.f24466o;
            i8 = this.f24468q;
            C3617M c3617m3 = this.f24465n;
            list3 = this.f24472u;
            i9 = this.f24471t;
            i10 = this.f24470s;
            z10 = this.f24469r;
            boolean z12 = true;
            boolean z13 = !c2988h.f10787A.m6726c(c3617m3);
            c2988h.f10787A = c3617m3;
            if (!AbstractC5444k.m9023c(c2988h.f10794H, list3)) {
                c2988h.f10794H = list3;
                z13 = true;
            }
            if (c2988h.f10793G != i9) {
                c2988h.f10793G = i9;
                z13 = true;
            }
            if (c2988h.f10792F != i10) {
                c2988h.f10792F = i10;
                z13 = true;
            }
            if (c2988h.f10791E != z10) {
                c2988h.f10791E = z10;
                z13 = true;
            }
            if (!AbstractC5444k.m9023c(c2988h.f10788B, interfaceC4859h)) {
                c2988h.f10788B = interfaceC4859h;
                z13 = true;
            }
            if (c2988h.f10790D != i8) {
                z12 = z13;
            } else {
                c2988h.f10790D = i8;
            }
            interfaceC5042c = this.f24473v;
            interfaceC5042c2 = this.f24474w;
            interfaceC5042c3 = this.f24467p;
            boolean z14 = true;
            if (c2988h.f10789C == interfaceC5042c3) {
                c2988h.f10789C = interfaceC5042c3;
                z11 = true;
            } else {
                z11 = false;
            }
            if (c2988h.f10795I != interfaceC5042c) {
                c2988h.f10795I = interfaceC5042c;
                z11 = true;
            }
            if (c2988h.f10796J == interfaceC5042c2) {
                c2988h.f10796J = interfaceC5042c2;
            } else {
                z14 = z11;
            }
            if (!z9 || z12 || z14) {
                C2984d m5276y0 = c2988h.m5276y0();
                C3625f c3625f2 = c2988h.f10801z;
                C3617M c3617m4 = c2988h.f10787A;
                InterfaceC4859h interfaceC4859h2 = c2988h.f10788B;
                int i11 = c2988h.f10790D;
                boolean z15 = c2988h.f10791E;
                int i12 = c2988h.f10792F;
                int i13 = c2988h.f10793G;
                List list5 = c2988h.f10794H;
                m5276y0.f10747a = c3625f2;
                m5276y0.f10748b = c3617m4;
                m5276y0.f10749c = interfaceC4859h2;
                m5276y0.f10750d = i11;
                m5276y0.f10751e = z15;
                m5276y0.f10752f = i12;
                m5276y0.f10753g = i13;
                m5276y0.f10754h = list5;
                m5276y0.f10758l = null;
                m5276y0.f10760n = null;
                m5276y0.f10762p = -1;
                m5276y0.f10761o = -1;
            }
            if (c2988h.f31637y) {
                return;
            }
            if (z9 || (z8 && c2988h.f10799M != null)) {
                AbstractC1382g.m3011l(c2988h);
            }
            if (z9 || z12 || z14) {
                AbstractC1382g.m3010k(c2988h);
                AbstractC1382g.m3009j(c2988h);
            }
            if (z8) {
                AbstractC1382g.m3009j(c2988h);
                return;
            }
            return;
        }
        z8 = false;
        C3625f c3625f3 = this.f24464m;
        m9023c = AbstractC5444k.m9023c(c2988h.f10801z.f13147m, c3625f3.f13147m);
        boolean equals2 = c2988h.f10801z.m6745b().equals(c3625f3.m6745b());
        list = c2988h.f10801z.f13149o;
        List list42 = C1157z.f3959m;
        if (list == null) {
        }
        list2 = c3625f3.f13149o;
        if (list2 != null) {
        }
        if (!m9023c) {
        }
        if (z9) {
        }
        if (!m9023c) {
        }
        interfaceC4859h = this.f24466o;
        i8 = this.f24468q;
        C3617M c3617m32 = this.f24465n;
        list3 = this.f24472u;
        i9 = this.f24471t;
        i10 = this.f24470s;
        z10 = this.f24469r;
        boolean z122 = true;
        boolean z132 = !c2988h.f10787A.m6726c(c3617m32);
        c2988h.f10787A = c3617m32;
        if (!AbstractC5444k.m9023c(c2988h.f10794H, list3)) {
        }
        if (c2988h.f10793G != i9) {
        }
        if (c2988h.f10792F != i10) {
        }
        if (c2988h.f10791E != z10) {
        }
        if (!AbstractC5444k.m9023c(c2988h.f10788B, interfaceC4859h)) {
        }
        if (c2988h.f10790D != i8) {
        }
        interfaceC5042c = this.f24473v;
        interfaceC5042c2 = this.f24474w;
        interfaceC5042c3 = this.f24467p;
        boolean z142 = true;
        if (c2988h.f10789C == interfaceC5042c3) {
        }
        if (c2988h.f10795I != interfaceC5042c) {
        }
        if (c2988h.f10796J == interfaceC5042c2) {
        }
        if (!z9) {
        }
        C2984d m5276y02 = c2988h.m5276y0();
        C3625f c3625f22 = c2988h.f10801z;
        C3617M c3617m42 = c2988h.f10787A;
        InterfaceC4859h interfaceC4859h22 = c2988h.f10788B;
        int i112 = c2988h.f10790D;
        boolean z152 = c2988h.f10791E;
        int i122 = c2988h.f10792F;
        int i132 = c2988h.f10793G;
        List list52 = c2988h.f10794H;
        m5276y02.f10747a = c3625f22;
        m5276y02.f10748b = c3617m42;
        m5276y02.f10749c = interfaceC4859h22;
        m5276y02.f10750d = i112;
        m5276y02.f10751e = z152;
        m5276y02.f10752f = i122;
        m5276y02.f10753g = i132;
        m5276y02.f10754h = list52;
        m5276y02.f10758l = null;
        m5276y02.f10760n = null;
        m5276y02.f10762p = -1;
        m5276y02.f10761o = -1;
        if (c2988h.f31637y) {
        }
    }
}
