package p050F6;

import java.util.RandomAccess;
import p008B.AbstractC0203L;
import p213Y6.AbstractC5779a;

/* renamed from: F6.e */
/* loaded from: classes3.dex */
public final class C1136e extends AbstractC1137f implements RandomAccess {

    /* renamed from: m */
    public final AbstractC1137f f3943m;

    /* renamed from: n */
    public final int f3944n;

    /* renamed from: o */
    public final int f3945o;

    public C1136e(AbstractC1137f abstractC1137f, int i8, int i9) {
        this.f3943m = abstractC1137f;
        this.f3944n = i8;
        AbstractC5779a.m9594l(i8, i9, abstractC1137f.mo2237a());
        this.f3945o = i9 - i8;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f3945o;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        int i9 = this.f3945o;
        if (i8 < 0 || i8 >= i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, i9, "index: ", ", size: "));
        }
        return this.f3943m.get(this.f3944n + i8);
    }
}
