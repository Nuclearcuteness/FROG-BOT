package p219Z4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: Z4.D */
/* loaded from: classes3.dex */
public final class C5800D implements InterfaceC5806J {

    /* renamed from: a */
    public final String f22924a;

    /* renamed from: b */
    public final String f22925b;

    public C5800D(String str, String str2) {
        AbstractC5444k.m9028h(str, "code");
        AbstractC5444k.m9028h(str2, "serviceLabel");
        this.f22924a = str;
        this.f22925b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5800D)) {
            return false;
        }
        C5800D c5800d = (C5800D) obj;
        return AbstractC5444k.m9023c(this.f22924a, c5800d.f22924a) && AbstractC5444k.m9023c(this.f22925b, c5800d.f22925b);
    }

    public final int hashCode() {
        return this.f22925b.hashCode() + (this.f22924a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Confirm(code=");
        sb.append(this.f22924a);
        sb.append(", serviceLabel=");
        return AbstractC5147m.m8448s(sb, this.f22925b, ")");
    }
}
