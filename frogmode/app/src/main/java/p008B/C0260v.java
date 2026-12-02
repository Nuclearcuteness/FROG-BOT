package p008B;

import java.util.List;
import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p244c1.AbstractC6453h;
import p244c1.C6446a;
import p295i0.InterfaceC7725d;
import p395t2.AbstractC10980c;

/* renamed from: B.v */
/* loaded from: classes.dex */
public final class C0260v implements InterfaceC0997J {

    /* renamed from: a */
    public final InterfaceC7725d f867a;

    /* renamed from: b */
    public final boolean f868b;

    public C0260v(InterfaceC7725d interfaceC7725d, boolean z8) {
        this.f867a = interfaceC7725d;
        this.f868b = z8;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final /* synthetic */ int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m390b(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final /* synthetic */ int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m399k(this, interfaceC1038o, list, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0260v)) {
            return false;
        }
        C0260v c0260v = (C0260v) obj;
        return AbstractC5444k.m9023c(this.f867a, c0260v.f867a) && this.f868b == c0260v.f868b;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final /* synthetic */ int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m393e(this, interfaceC1038o, list, i8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final /* synthetic */ int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0165m.m396h(this, interfaceC1038o, list, i8);
    }

    public final int hashCode() {
        return AbstractC10980c.m17930l(this.f868b) + (this.f867a.hashCode() * 31);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        int m11063j;
        int m11062i;
        AbstractC1007U mo2100d;
        boolean isEmpty = list.isEmpty();
        C1119A c1119a = C1119A.f3913m;
        if (isEmpty) {
            return interfaceC0999L.mo1534l0(C6446a.m11063j(j8), C6446a.m11062i(j8), c1119a, C0250q.f838p);
        }
        long m11054a = this.f868b ? j8 : C6446a.m11054a(j8, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(0);
            Object mo2102h = interfaceC0996I.mo2102h();
            C0246o c0246o = mo2102h instanceof C0246o ? (C0246o) mo2102h : null;
            if (c0246o != null ? c0246o.f823A : false) {
                m11063j = C6446a.m11063j(j8);
                m11062i = C6446a.m11062i(j8);
                int m11063j2 = C6446a.m11063j(j8);
                int m11062i2 = C6446a.m11062i(j8);
                if (!(m11063j2 >= 0 && m11062i2 >= 0)) {
                    AbstractC6453h.m11077F("width(" + m11063j2 + ") and height(" + m11062i2 + ") must be >= 0");
                    throw null;
                }
                mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6434N(m11063j2, m11063j2, m11062i2, m11062i2));
            } else {
                mo2100d = interfaceC0996I.mo2100d(m11054a);
                m11063j = Math.max(C6446a.m11063j(j8), mo2100d.f3638m);
                m11062i = Math.max(C6446a.m11062i(j8), mo2100d.f3639n);
            }
            int i8 = m11062i;
            int i9 = m11063j;
            return interfaceC0999L.mo1534l0(i9, i8, c1119a, new C0256t(mo2100d, interfaceC0996I, interfaceC0999L, i9, i8, this));
        }
        AbstractC1007U[] abstractC1007UArr = new AbstractC1007U[list.size()];
        C5455v c5455v = new C5455v();
        c5455v.f22111m = C6446a.m11063j(j8);
        C5455v c5455v2 = new C5455v();
        c5455v2.f22111m = C6446a.m11062i(j8);
        int size = list.size();
        boolean z8 = false;
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i10);
            Object mo2102h2 = interfaceC0996I2.mo2102h();
            C0246o c0246o2 = mo2102h2 instanceof C0246o ? (C0246o) mo2102h2 : null;
            if (c0246o2 != null ? c0246o2.f823A : false) {
                z8 = true;
            } else {
                AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(m11054a);
                abstractC1007UArr[i10] = mo2100d2;
                c5455v.f22111m = Math.max(c5455v.f22111m, mo2100d2.f3638m);
                c5455v2.f22111m = Math.max(c5455v2.f22111m, mo2100d2.f3639n);
            }
        }
        if (z8) {
            int i11 = c5455v.f22111m;
            int i12 = i11 != Integer.MAX_VALUE ? i11 : 0;
            int i13 = c5455v2.f22111m;
            long m6449b = AbstractC3489c.m6449b(i12, i11, i13 != Integer.MAX_VALUE ? i13 : 0, i13);
            int size2 = list.size();
            for (int i14 = 0; i14 < size2; i14++) {
                InterfaceC0996I interfaceC0996I3 = (InterfaceC0996I) list.get(i14);
                Object mo2102h3 = interfaceC0996I3.mo2102h();
                C0246o c0246o3 = mo2102h3 instanceof C0246o ? (C0246o) mo2102h3 : null;
                if (c0246o3 != null ? c0246o3.f823A : false) {
                    abstractC1007UArr[i14] = interfaceC0996I3.mo2100d(m6449b);
                }
            }
        }
        return interfaceC0999L.mo1534l0(c5455v.f22111m, c5455v2.f22111m, c1119a, new C0258u(abstractC1007UArr, list, interfaceC0999L, c5455v, c5455v2, this));
    }

    public final String toString() {
        return "BoxMeasurePolicy(alignment=" + this.f867a + ", propagateMinConstraints=" + this.f868b + ')';
    }
}
