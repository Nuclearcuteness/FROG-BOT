package p100L4;

import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p395t2.AbstractC10980c;

/* renamed from: L4.m */
/* loaded from: classes.dex */
public final class C2917m {

    /* renamed from: l */
    public static final List f10524l = AbstractC1148q.m2345h0(0, 25, 40, 60, 80, 100);

    /* renamed from: m */
    public static final List f10525m = AbstractC1148q.m2345h0(0, 25, 50, 75, 90, 100);

    /* renamed from: n */
    public static final List f10526n;

    /* renamed from: o */
    public static final List f10527o;

    /* renamed from: p */
    public static final List f10528p;

    /* renamed from: a */
    public final int f10529a;

    /* renamed from: b */
    public final EnumC2901i f10530b;

    /* renamed from: c */
    public final int f10531c;

    /* renamed from: d */
    public final int f10532d;

    /* renamed from: e */
    public final boolean f10533e;

    /* renamed from: f */
    public final EnumC2909k f10534f;

    /* renamed from: g */
    public final int f10535g;

    /* renamed from: h */
    public final int f10536h;

    /* renamed from: i */
    public final EnumC2913l f10537i;

    /* renamed from: j */
    public final EnumC2920n f10538j;

    /* renamed from: k */
    public final EnumC2905j f10539k;

    static {
        List m2345h0 = AbstractC1148q.m2345h0(0, 20, 40, 50, 60, 80, 100);
        f10526n = m2345h0;
        List list = m2345h0;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int m6301E = AbstractC3487a.m6301E(((Number) it.next()).intValue(), 0, 100);
            arrayList.add(Integer.valueOf(m6301E <= 50 ? m6301E + 50 : ((m6301E - 50) * 2) + 100));
        }
        f10527o = AbstractC1148q.m2345h0(0, 4, 8, 12, 20, 35, 60);
        f10528p = AbstractC1148q.m2345h0(0, 25, 50, 75, 100);
    }

    public C2917m(int i8, EnumC2901i enumC2901i, int i9, int i10, boolean z8, EnumC2909k enumC2909k, int i11, int i12, EnumC2913l enumC2913l, EnumC2920n enumC2920n, EnumC2905j enumC2905j) {
        this.f10529a = i8;
        this.f10530b = enumC2901i;
        this.f10531c = i9;
        this.f10532d = i10;
        this.f10533e = z8;
        this.f10534f = enumC2909k;
        this.f10535g = i11;
        this.f10536h = i12;
        this.f10537i = enumC2913l;
        this.f10538j = enumC2920n;
        this.f10539k = enumC2905j;
    }

    /* renamed from: a */
    public static C2917m m5214a(C2917m c2917m, int i8, EnumC2901i enumC2901i, int i9, int i10, boolean z8, EnumC2909k enumC2909k, int i11, int i12, EnumC2913l enumC2913l, EnumC2920n enumC2920n, EnumC2905j enumC2905j, int i13) {
        if ((i13 & 1) != 0) {
            i8 = c2917m.f10529a;
        }
        int i14 = i8;
        if ((i13 & 2) != 0) {
            enumC2901i = c2917m.f10530b;
        }
        EnumC2901i enumC2901i2 = enumC2901i;
        if ((i13 & 4) != 0) {
            i9 = c2917m.f10531c;
        }
        int i15 = i9;
        int i16 = (i13 & 8) != 0 ? c2917m.f10532d : i10;
        boolean z9 = (i13 & 16) != 0 ? c2917m.f10533e : z8;
        EnumC2909k enumC2909k2 = (i13 & 32) != 0 ? c2917m.f10534f : enumC2909k;
        int i17 = (i13 & 64) != 0 ? c2917m.f10535g : i11;
        int i18 = (i13 & 128) != 0 ? c2917m.f10536h : i12;
        EnumC2913l enumC2913l2 = (i13 & 256) != 0 ? c2917m.f10537i : enumC2913l;
        EnumC2920n enumC2920n2 = (i13 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? c2917m.f10538j : enumC2920n;
        EnumC2905j enumC2905j2 = (i13 & 1024) != 0 ? c2917m.f10539k : enumC2905j;
        c2917m.getClass();
        AbstractC5444k.m9028h(enumC2901i2, "backgroundColor");
        AbstractC5444k.m9028h(enumC2909k2, "font");
        AbstractC5444k.m9028h(enumC2913l2, "position");
        AbstractC5444k.m9028h(enumC2920n2, "textColor");
        AbstractC5444k.m9028h(enumC2905j2, "edgeStyle");
        return new C2917m(i14, enumC2901i2, i15, i16, z9, enumC2909k2, i17, i18, enumC2913l2, enumC2920n2, enumC2905j2);
    }

    /* renamed from: b */
    public final int m5215b() {
        int m6301E = AbstractC3487a.m6301E(this.f10531c, 50, 200);
        return m6301E <= 100 ? m6301E - 50 : ((m6301E - 100) / 2) + 50;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2917m)) {
            return false;
        }
        C2917m c2917m = (C2917m) obj;
        return this.f10529a == c2917m.f10529a && this.f10530b == c2917m.f10530b && this.f10531c == c2917m.f10531c && this.f10532d == c2917m.f10532d && this.f10533e == c2917m.f10533e && this.f10534f == c2917m.f10534f && this.f10535g == c2917m.f10535g && this.f10536h == c2917m.f10536h && this.f10537i == c2917m.f10537i && this.f10538j == c2917m.f10538j && this.f10539k == c2917m.f10539k;
    }

    public final int hashCode() {
        return this.f10539k.hashCode() + ((this.f10538j.hashCode() + ((this.f10537i.hashCode() + ((((((this.f10534f.hashCode() + ((AbstractC10980c.m17930l(this.f10533e) + ((((((this.f10530b.hashCode() + (this.f10529a * 31)) * 31) + this.f10531c) * 31) + this.f10532d) * 31)) * 31)) * 31) + this.f10535g) * 31) + this.f10536h) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CaptionStyle(backgroundOpacityPercent=" + this.f10529a + ", backgroundColor=" + this.f10530b + ", textScalePercent=" + this.f10531c + ", textOpacityPercent=" + this.f10532d + ", boldText=" + this.f10533e + ", font=" + this.f10534f + ", edgeMarginPercent=" + this.f10535g + ", horizontalAnchorPercent=" + this.f10536h + ", position=" + this.f10537i + ", textColor=" + this.f10538j + ", edgeStyle=" + this.f10539k + ")";
    }

    public /* synthetic */ C2917m() {
        this(60, EnumC2901i.f10445q, 100, 100, true, EnumC2909k.f10487r, 12, 50, EnumC2913l.f10506p, EnumC2920n.f10545q, EnumC2905j.f10464p);
    }
}
