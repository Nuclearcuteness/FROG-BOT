package p008B;

import java.util.List;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1038o;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p295i0.C7728g;
import p442z0.AbstractC12295c;

/* renamed from: B.A */
/* loaded from: classes.dex */
public final class C0181A implements InterfaceC0997J, InterfaceC0257t0 {

    /* renamed from: a */
    public final InterfaceC0232h f641a;

    /* renamed from: b */
    public final C7728g f642b;

    public C0181A(InterfaceC0232h interfaceC0232h, C7728g c7728g) {
        this.f641a = interfaceC0232h;
        this.f642b = c7728g;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: a */
    public final int mo461a(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0220b.m543e(i8, interfaceC1038o.mo611N(this.f641a.mo534a()), list);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: b */
    public final void mo462b(int i8, int[] iArr, int[] iArr2, InterfaceC0999L interfaceC0999L) {
        this.f641a.mo558c(interfaceC0999L, i8, iArr, iArr2);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: c */
    public final int mo463c(AbstractC1007U abstractC1007U) {
        return abstractC1007U.f3639n;
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: d */
    public final int mo464d(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0220b.m546h(i8, interfaceC1038o.mo611N(this.f641a.mo534a()), list);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: e */
    public final InterfaceC0998K mo465e(AbstractC1007U[] abstractC1007UArr, InterfaceC0999L interfaceC0999L, int[] iArr, int i8, int i9, int[] iArr2, int i10, int i11, int i12) {
        return interfaceC0999L.mo1534l0(i9, i8, C1119A.f3913m, new C0268z(abstractC1007UArr, this, i9, interfaceC0999L, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0181A)) {
            return false;
        }
        C0181A c0181a = (C0181A) obj;
        return AbstractC5444k.m9023c(this.f641a, c0181a.f641a) && this.f642b.equals(c0181a.f642b);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: f */
    public final int mo466f(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0220b.m544f(i8, interfaceC1038o.mo611N(this.f641a.mo534a()), list);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: g */
    public final long mo467g(int i8, int i9, int i10, boolean z8) {
        return AbstractC0266y.m592b(i8, i9, i10, z8);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: h */
    public final int mo468h(InterfaceC1038o interfaceC1038o, List list, int i8) {
        return AbstractC0220b.m545g(i8, interfaceC1038o.mo611N(this.f641a.mo534a()), list);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f642b.f31615a) + (this.f641a.hashCode() * 31);
    }

    @Override // p044F0.InterfaceC0997J
    /* renamed from: i */
    public final InterfaceC0998K mo469i(InterfaceC0999L interfaceC0999L, List list, long j8) {
        return AbstractC12295c.m19508C(this, C6446a.m11062i(j8), C6446a.m11063j(j8), C6446a.m11060g(j8), C6446a.m11061h(j8), interfaceC0999L.mo611N(this.f641a.mo534a()), interfaceC0999L, list, new AbstractC1007U[list.size()], 0, list.size(), null, 0);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: j */
    public final int mo470j(AbstractC1007U abstractC1007U) {
        return abstractC1007U.f3638m;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f641a + ", horizontalAlignment=" + this.f642b + ')';
    }
}
