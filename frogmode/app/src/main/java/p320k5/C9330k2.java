package p320k5;

import java.util.List;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.k2 */
/* loaded from: classes3.dex */
public final class C9330k2 {

    /* renamed from: a */
    public final String f39305a;

    /* renamed from: b */
    public final String f39306b;

    /* renamed from: c */
    public final Object f39307c;

    public C9330k2(String str, String str2, List list) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "artist");
        this.f39305a = str;
        this.f39306b = str2;
        this.f39307c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9330k2)) {
            return false;
        }
        C9330k2 c9330k2 = (C9330k2) obj;
        return AbstractC5444k.m9023c(this.f39305a, c9330k2.f39305a) && AbstractC5444k.m9023c(this.f39306b, c9330k2.f39306b) && this.f39307c.equals(c9330k2.f39307c);
    }

    public final int hashCode() {
        return this.f39307c.hashCode() + AbstractC0203L.m503d(this.f39305a.hashCode() * 31, 31, this.f39306b);
    }

    public final String toString() {
        return "RecordingCredit(title=" + this.f39305a + ", artist=" + this.f39306b + ", guests=" + this.f39307c + ")";
    }
}
