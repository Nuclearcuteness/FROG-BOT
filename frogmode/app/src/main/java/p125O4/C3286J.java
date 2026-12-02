package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.J */
/* loaded from: classes3.dex */
public final class C3286J implements InterfaceC3294L {

    /* renamed from: a */
    public final String f11832a;

    /* renamed from: b */
    public final String f11833b;

    public C3286J(String str) {
        AbstractC5444k.m9028h(str, "volumeName");
        this.f11832a = str;
        this.f11833b = AbstractC5147m.m8427F("volume:", str);
    }

    @Override // p125O4.InterfaceC3294L
    /* renamed from: a */
    public final String mo5850a() {
        return this.f11833b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3286J) && AbstractC5444k.m9023c(this.f11832a, ((C3286J) obj).f11832a);
    }

    public final int hashCode() {
        return this.f11832a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("MediaStoreVolume(volumeName="), this.f11832a, ")");
    }
}
