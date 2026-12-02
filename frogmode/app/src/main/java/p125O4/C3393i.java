package p125O4;

import p195W6.AbstractC5444k;

/* renamed from: O4.i */
/* loaded from: classes3.dex */
public final class C3393i implements InterfaceC3408l {

    /* renamed from: a */
    public final String f12260a;

    /* renamed from: b */
    public final int f12261b;

    public C3393i(String str, int i8) {
        AbstractC5444k.m9028h(str, "provider");
        this.f12260a = str;
        this.f12261b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3393i)) {
            return false;
        }
        C3393i c3393i = (C3393i) obj;
        return AbstractC5444k.m9023c(this.f12260a, c3393i.f12260a) && this.f12261b == c3393i.f12261b;
    }

    public final int hashCode() {
        return (this.f12260a.hashCode() * 31) + this.f12261b;
    }

    public final String toString() {
        return "Fits(provider=" + this.f12260a + ", height=" + this.f12261b + ")";
    }
}
