package p239b5;

import p195W6.AbstractC5444k;

/* renamed from: b5.x */
/* loaded from: classes3.dex */
public final class C6421x implements InterfaceC6350B {

    /* renamed from: a */
    public final String f25919a;

    /* renamed from: b */
    public final InterfaceC6350B f25920b;

    public C6421x(String str, InterfaceC6350B interfaceC6350B) {
        this.f25919a = str;
        this.f25920b = interfaceC6350B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6421x)) {
            return false;
        }
        C6421x c6421x = (C6421x) obj;
        return AbstractC5444k.m9023c(this.f25919a, c6421x.f25919a) && AbstractC5444k.m9023c(this.f25920b, c6421x.f25920b);
    }

    public final int hashCode() {
        String str = this.f25919a;
        return this.f25920b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Edit(profileId=" + this.f25919a + ", returnTo=" + this.f25920b + ")";
    }
}
