package p109M4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: M4.p */
/* loaded from: classes.dex */
public final class C3060p {
    public static final C3058o Companion = new C3058o();

    /* renamed from: a */
    public final String f11030a;

    /* renamed from: b */
    public final String f11031b;

    /* renamed from: c */
    public final String f11032c;

    public /* synthetic */ C3060p(int i8, String str, String str2, String str3) {
        if (5 != (i8 & 5)) {
            AbstractC11572P.m18854e(i8, 5, C3056n.INSTANCE.getDescriptor());
            throw null;
        }
        this.f11030a = str;
        if ((i8 & 2) == 0) {
            this.f11031b = null;
        } else {
            this.f11031b = str2;
        }
        this.f11032c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3060p)) {
            return false;
        }
        C3060p c3060p = (C3060p) obj;
        return AbstractC5444k.m9023c(this.f11030a, c3060p.f11030a) && AbstractC5444k.m9023c(this.f11031b, c3060p.f11031b) && AbstractC5444k.m9023c(this.f11032c, c3060p.f11032c);
    }

    public final int hashCode() {
        int hashCode = this.f11030a.hashCode() * 31;
        String str = this.f11031b;
        return this.f11032c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticException(type=");
        sb.append(this.f11030a);
        sb.append(", message=");
        sb.append(this.f11031b);
        sb.append(", stackTrace=");
        return AbstractC5147m.m8448s(sb, this.f11032c, ")");
    }

    public C3060p(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "type");
        this.f11030a = str;
        this.f11031b = str2;
        this.f11032c = str3;
    }
}
