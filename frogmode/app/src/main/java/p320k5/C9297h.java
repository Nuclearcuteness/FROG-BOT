package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.h */
/* loaded from: classes3.dex */
public final class C9297h {

    /* renamed from: a */
    public final String f39197a;

    /* renamed from: b */
    public final String f39198b;

    /* renamed from: c */
    public final int f39199c;

    public C9297h(String str, int i8, String str2) {
        this.f39197a = str;
        this.f39198b = str2;
        this.f39199c = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9297h)) {
            return false;
        }
        C9297h c9297h = (C9297h) obj;
        return AbstractC5444k.m9023c(this.f39197a, c9297h.f39197a) && AbstractC5444k.m9023c(this.f39198b, c9297h.f39198b) && this.f39199c == c9297h.f39199c;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(this.f39197a.hashCode() * 31, 31, this.f39198b) + this.f39199c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FoxIdentity(directory=");
        sb.append(this.f39197a);
        sb.append(", id=");
        sb.append(this.f39198b);
        sb.append(", pages=");
        return AbstractC0203L.m514o(sb, this.f39199c, ")");
    }
}
