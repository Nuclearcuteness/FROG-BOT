package p008B;

import p044F0.AbstractC1007U;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.C6450e;
import p395t2.AbstractC10980c;

/* renamed from: B.X */
/* loaded from: classes3.dex */
public final class C0215X implements InterfaceC0257t0 {

    /* renamed from: a */
    public final InterfaceC0226e f750a;

    /* renamed from: b */
    public final InterfaceC0232h f751b;

    /* renamed from: c */
    public final float f752c;

    /* renamed from: d */
    public final C0189E f753d;

    /* renamed from: e */
    public final float f754e;

    /* renamed from: f */
    public final C0211T f755f;

    /* renamed from: g */
    public final AbstractC5445l f756g = C0213V.f743o;

    /* renamed from: h */
    public final AbstractC5445l f757h = C0213V.f744p;

    /* renamed from: i */
    public final AbstractC5445l f758i = C0213V.f745q;

    public C0215X(InterfaceC0226e interfaceC0226e, InterfaceC0232h interfaceC0232h, float f8, C0189E c0189e, float f9, C0211T c0211t) {
        this.f750a = interfaceC0226e;
        this.f751b = interfaceC0232h;
        this.f752c = f8;
        this.f753d = c0189e;
        this.f754e = f9;
        this.f755f = c0211t;
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: b */
    public final void mo462b(int i8, int[] iArr, int[] iArr2, InterfaceC0999L interfaceC0999L) {
        this.f750a.mo535b(interfaceC0999L, i8, iArr, interfaceC0999L.getLayoutDirection(), iArr2);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: c */
    public final int mo463c(AbstractC1007U abstractC1007U) {
        return abstractC1007U.mo2117a0();
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: e */
    public final InterfaceC0998K mo465e(AbstractC1007U[] abstractC1007UArr, InterfaceC0999L interfaceC0999L, int[] iArr, int i8, int i9, int[] iArr2, int i10, int i11, int i12) {
        return interfaceC0999L.mo1534l0(i8, i9, C1119A.f3913m, new C0212U(iArr2, i10, i11, i12, abstractC1007UArr, this, i9, interfaceC0999L, iArr));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0215X)) {
            return false;
        }
        C0215X c0215x = (C0215X) obj;
        c0215x.getClass();
        return this.f750a.equals(c0215x.f750a) && this.f751b.equals(c0215x.f751b) && C6450e.m11067b(this.f752c, c0215x.f752c) && AbstractC5444k.m9023c(this.f753d, c0215x.f753d) && C6450e.m11067b(this.f754e, c0215x.f754e) && AbstractC5444k.m9023c(this.f755f, c0215x.f755f);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: g */
    public final long mo467g(int i8, int i9, int i10, boolean z8) {
        return AbstractC0261v0.m588a(i8, i9, i10, z8);
    }

    public final int hashCode() {
        return this.f755f.hashCode() + ((((((Float.floatToIntBits(this.f754e) + ((this.f753d.hashCode() + AbstractC10980c.m17928j(this.f752c, (this.f751b.hashCode() + ((this.f750a.hashCode() + 38161) * 31)) * 31, 31)) * 31)) * 31) + Integer.MAX_VALUE) * 31) + Integer.MAX_VALUE) * 31);
    }

    @Override // p008B.InterfaceC0257t0
    /* renamed from: j */
    public final int mo470j(AbstractC1007U abstractC1007U) {
        return abstractC1007U.mo2116Z();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f750a + ", verticalArrangement=" + this.f751b + ", mainAxisSpacing=" + ((Object) C6450e.m11068c(this.f752c)) + ", crossAxisAlignment=" + this.f753d + ", crossAxisArrangementSpacing=" + ((Object) C6450e.m11068c(this.f754e)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f755f + ')';
    }
}
