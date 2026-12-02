package p125O4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: O4.H */
/* loaded from: classes3.dex */
public final class C3278H implements InterfaceC3294L {

    /* renamed from: a */
    public final String f11817a;

    /* renamed from: b */
    public final String f11818b;

    public C3278H(String str) {
        this.f11817a = str;
        this.f11818b = "dir:".concat(str);
    }

    @Override // p125O4.InterfaceC3294L
    /* renamed from: a */
    public final String mo5850a() {
        return this.f11818b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3278H) && AbstractC5444k.m9023c(this.f11817a, ((C3278H) obj).f11817a);
    }

    public final int hashCode() {
        return this.f11817a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("AppDirectory(path="), this.f11817a, ")");
    }
}
