package p214Z;

import java.util.List;
import p050F6.AbstractC1137f;
import p129P.AbstractC3487a;
import p223a0.AbstractC5855c;

/* renamed from: Z.a */
/* loaded from: classes3.dex */
public final class C5780a extends AbstractC1137f {

    /* renamed from: m */
    public final AbstractC5855c f22897m;

    /* renamed from: n */
    public final int f22898n;

    /* renamed from: o */
    public final int f22899o;

    public C5780a(AbstractC5855c abstractC5855c, int i8, int i9) {
        this.f22897m = abstractC5855c;
        this.f22898n = i8;
        AbstractC3487a.m6357x(i8, i9, abstractC5855c.mo2237a());
        this.f22899o = i9 - i8;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f22899o;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6351r(i8, this.f22899o);
        return this.f22897m.get(this.f22898n + i8);
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final List subList(int i8, int i9) {
        AbstractC3487a.m6357x(i8, i9, this.f22899o);
        int i10 = this.f22898n;
        return new C5780a(this.f22897m, i8 + i10, i10 + i9);
    }
}
