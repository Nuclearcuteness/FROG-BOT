package p239b5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: b5.f */
/* loaded from: classes3.dex */
public final class C6385f implements InterfaceC6387g {

    /* renamed from: a */
    public final String f25803a;

    public C6385f(String str) {
        AbstractC5444k.m9028h(str, "url");
        this.f25803a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6385f) && AbstractC5444k.m9023c(this.f25803a, ((C6385f) obj).f25803a);
    }

    public final int hashCode() {
        return this.f25803a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("OwnPhoto(url="), this.f25803a, ")");
    }
}
