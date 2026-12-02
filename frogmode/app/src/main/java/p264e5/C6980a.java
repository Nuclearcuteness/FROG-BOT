package p264e5;

import p008B.AbstractC0203L;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: e5.a */
/* loaded from: classes3.dex */
public final class C6980a {

    /* renamed from: a */
    public final String f28031a;

    /* renamed from: b */
    public final String f28032b;

    /* renamed from: c */
    public final InterfaceC5040a f28033c;

    public C6980a(String str, String str2, InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "label");
        this.f28031a = str;
        this.f28032b = str2;
        this.f28033c = interfaceC5040a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6980a)) {
            return false;
        }
        C6980a c6980a = (C6980a) obj;
        return AbstractC5444k.m9023c(this.f28031a, c6980a.f28031a) && AbstractC5444k.m9023c(this.f28032b, c6980a.f28032b) && AbstractC5444k.m9023c(this.f28033c, c6980a.f28033c);
    }

    public final int hashCode() {
        return this.f28033c.hashCode() + AbstractC0203L.m503d(this.f28031a.hashCode() * 31, 31, this.f28032b);
    }

    public final String toString() {
        return "ActiveFilterChip(key=" + this.f28031a + ", label=" + this.f28032b + ", onRemove=" + this.f28033c + ")";
    }
}
