package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.u3 */
/* loaded from: classes3.dex */
public final class C9423u3 {

    /* renamed from: a */
    public final String f39787a;

    /* renamed from: b */
    public final String f39788b;

    /* renamed from: c */
    public final String f39789c;

    /* renamed from: d */
    public final boolean f39790d;

    public /* synthetic */ C9423u3(String str, String str2) {
        this(str, str2, "", false);
    }

    /* renamed from: a */
    public static C9423u3 m15654a(C9423u3 c9423u3, String str, String str2, boolean z8, int i8) {
        if ((i8 & 1) != 0) {
            str = c9423u3.f39787a;
        }
        String str3 = c9423u3.f39788b;
        if ((i8 & 4) != 0) {
            str2 = c9423u3.f39789c;
        }
        if ((i8 & 8) != 0) {
            z8 = c9423u3.f39790d;
        }
        c9423u3.getClass();
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str3, "referer");
        AbstractC5444k.m9028h(str2, "wrapperUrl");
        return new C9423u3(str, str3, str2, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9423u3)) {
            return false;
        }
        C9423u3 c9423u3 = (C9423u3) obj;
        return AbstractC5444k.m9023c(this.f39787a, c9423u3.f39787a) && AbstractC5444k.m9023c(this.f39788b, c9423u3.f39788b) && AbstractC5444k.m9023c(this.f39789c, c9423u3.f39789c) && this.f39790d == c9423u3.f39790d;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39787a.hashCode() * 31, 31, this.f39788b), 31, this.f39789c) + (this.f39790d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(url=");
        sb.append(this.f39787a);
        sb.append(", referer=");
        sb.append(this.f39788b);
        sb.append(", wrapperUrl=");
        sb.append(this.f39789c);
        sb.append(", wrappedSegments=");
        return AbstractC7166j.m12520n(")", sb, this.f39790d);
    }

    public C9423u3(String str, String str2, String str3, boolean z8) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "referer");
        this.f39787a = str;
        this.f39788b = str2;
        this.f39789c = str3;
        this.f39790d = z8;
    }
}
