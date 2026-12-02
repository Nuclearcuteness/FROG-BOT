package p184V4;

import java.util.List;
import p050F6.C1157z;
import p074I4.C1767e;
import p195W6.AbstractC5444k;

/* renamed from: V4.Y0 */
/* loaded from: classes3.dex */
public final class C4956Y0 {

    /* renamed from: a */
    public final List f19934a;

    /* renamed from: b */
    public final C1767e f19935b;

    public C4956Y0(List list, C1767e c1767e) {
        this.f19934a = list;
        this.f19935b = c1767e;
    }

    /* renamed from: a */
    public final C1767e m8207a() {
        return this.f19935b;
    }

    /* renamed from: b */
    public final List m8208b() {
        return this.f19934a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4956Y0)) {
            return false;
        }
        C4956Y0 c4956y0 = (C4956Y0) obj;
        return AbstractC5444k.m9023c(this.f19934a, c4956y0.f19934a) && AbstractC5444k.m9023c(this.f19935b, c4956y0.f19935b);
    }

    public final int hashCode() {
        int hashCode = this.f19934a.hashCode() * 31;
        C1767e c1767e = this.f19935b;
        return hashCode + (c1767e == null ? 0 : c1767e.hashCode());
    }

    public final String toString() {
        return "PersonalRows(forYou=" + this.f19934a + ", because=" + this.f19935b + ")";
    }

    public /* synthetic */ C4956Y0() {
        this(C1157z.f3959m, null);
    }
}
