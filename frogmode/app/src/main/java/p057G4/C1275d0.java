package p057G4;

import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: G4.d0 */
/* loaded from: classes3.dex */
public final class C1275d0 implements InterfaceC1261T {
    public static final C1273c0 Companion = new C1273c0();

    /* renamed from: a */
    public final boolean f4396a;

    /* renamed from: b */
    public final String f4397b;

    public /* synthetic */ C1275d0(int i8, String str, boolean z8) {
        if (1 != (i8 & 1)) {
            AbstractC11572P.m18854e(i8, 1, C1271b0.INSTANCE.getDescriptor());
            throw null;
        }
        this.f4396a = z8;
        if ((i8 & 2) == 0) {
            this.f4397b = null;
        } else {
            this.f4397b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1275d0)) {
            return false;
        }
        C1275d0 c1275d0 = (C1275d0) obj;
        return this.f4396a == c1275d0.f4396a && AbstractC5444k.m9023c(this.f4397b, c1275d0.f4397b);
    }

    public final int hashCode() {
        int i8 = (this.f4396a ? 1231 : 1237) * 31;
        String str = this.f4397b;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ResultFrame(ok=" + this.f4396a + ", error=" + this.f4397b + ")";
    }

    public C1275d0(boolean z8, String str) {
        this.f4396a = z8;
        this.f4397b = str;
    }
}
