package p091K4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: K4.P8 */
/* loaded from: classes3.dex */
public final class C2212P8 {
    public static final C2198O8 Companion = new C2198O8();

    /* renamed from: a */
    public final C2666w8 f8046a;

    /* renamed from: b */
    public final C2293V8 f8047b;

    public /* synthetic */ C2212P8(int i8, C2666w8 c2666w8, C2293V8 c2293v8) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C2184N8.INSTANCE.getDescriptor());
            throw null;
        }
        this.f8046a = c2666w8;
        if ((i8 & 2) == 0) {
            this.f8047b = null;
        } else {
            this.f8047b = c2293v8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2212P8)) {
            return false;
        }
        C2212P8 c2212p8 = (C2212P8) obj;
        return AbstractC5444k.m9023c(this.f8046a, c2212p8.f8046a) && AbstractC5444k.m9023c(this.f8047b, c2212p8.f8047b);
    }

    public final int hashCode() {
        int hashCode = this.f8046a.hashCode() * 31;
        C2293V8 c2293v8 = this.f8047b;
        return hashCode + (c2293v8 == null ? 0 : c2293v8.hashCode());
    }

    public final String toString() {
        return "MalListItem(node=" + this.f8046a + ", listStatus=" + this.f8047b + ")";
    }
}
