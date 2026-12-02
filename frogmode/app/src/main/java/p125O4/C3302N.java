package p125O4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: O4.N */
/* loaded from: classes3.dex */
public final class C3302N {

    /* renamed from: a */
    public final InterfaceC3294L f11863a;

    /* renamed from: b */
    public final String f11864b;

    /* renamed from: c */
    public final String f11865c;

    /* renamed from: d */
    public final Long f11866d;

    public C3302N(InterfaceC3294L interfaceC3294L, String str, String str2, Long l8) {
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        AbstractC5444k.m9028h(str, "title");
        this.f11863a = interfaceC3294L;
        this.f11864b = str;
        this.f11865c = str2;
        this.f11866d = l8;
    }

    /* renamed from: a */
    public final InterfaceC3294L m5858a() {
        return this.f11863a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3302N)) {
            return false;
        }
        C3302N c3302n = (C3302N) obj;
        return AbstractC5444k.m9023c(this.f11863a, c3302n.f11863a) && AbstractC5444k.m9023c(this.f11864b, c3302n.f11864b) && AbstractC5444k.m9023c(this.f11865c, c3302n.f11865c) && AbstractC5444k.m9023c(this.f11866d, c3302n.f11866d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f11863a.hashCode() * 31, 31, this.f11864b), 31, this.f11865c);
        Long l8 = this.f11866d;
        return m503d + (l8 == null ? 0 : l8.hashCode());
    }

    public final String toString() {
        return "DownloadLocationOption(location=" + this.f11863a + ", title=" + this.f11864b + ", detail=" + this.f11865c + ", freeBytes=" + this.f11866d + ")";
    }
}
