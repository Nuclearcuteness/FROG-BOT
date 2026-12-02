package p125O4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: O4.l1 */
/* loaded from: classes3.dex */
public final class C3410l1 {
    public static final C3405k1 Companion = new C3405k1();

    /* renamed from: a */
    public final String f12302a;

    /* renamed from: b */
    public final String f12303b;

    /* renamed from: c */
    public final String f12304c;

    /* renamed from: d */
    public final String f12305d;

    public /* synthetic */ C3410l1(String str, int i8, String str2, String str3, String str4) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C3400j1.INSTANCE.getDescriptor());
            throw null;
        }
        this.f12302a = str;
        this.f12303b = str2;
        this.f12304c = str3;
        if ((i8 & 8) == 0) {
            this.f12305d = null;
        } else {
            this.f12305d = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3410l1)) {
            return false;
        }
        C3410l1 c3410l1 = (C3410l1) obj;
        return AbstractC5444k.m9023c(this.f12302a, c3410l1.f12302a) && AbstractC5444k.m9023c(this.f12303b, c3410l1.f12303b) && AbstractC5444k.m9023c(this.f12304c, c3410l1.f12304c) && AbstractC5444k.m9023c(this.f12305d, c3410l1.f12305d);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(this.f12302a.hashCode() * 31, 31, this.f12303b), 31, this.f12304c);
        String str = this.f12305d;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExportedSubtitle(uri=");
        sb.append(this.f12302a);
        sb.append(", label=");
        sb.append(this.f12303b);
        sb.append(", language=");
        sb.append(this.f12304c);
        sb.append(", mimeType=");
        return AbstractC5147m.m8448s(sb, this.f12305d, ")");
    }

    public C3410l1(String str, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(str3, "language");
        this.f12302a = str;
        this.f12303b = str2;
        this.f12304c = str3;
        this.f12305d = str4;
    }
}
