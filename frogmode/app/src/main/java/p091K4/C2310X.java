package p091K4;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.X */
/* loaded from: classes3.dex */
public final class C2310X {

    /* renamed from: a */
    public final String f8360a;

    /* renamed from: b */
    public final boolean f8361b;

    /* renamed from: c */
    public final boolean f8362c;

    public C2310X(String str, boolean z8, boolean z9) {
        this.f8360a = str;
        this.f8361b = z8;
        this.f8362c = z9;
    }

    /* renamed from: a */
    public final boolean m4444a() {
        return this.f8362c;
    }

    /* renamed from: b */
    public final String m4445b() {
        return this.f8360a;
    }

    /* renamed from: c */
    public final boolean m4446c() {
        return this.f8361b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2310X)) {
            return false;
        }
        C2310X c2310x = (C2310X) obj;
        return AbstractC5444k.m9023c(this.f8360a, c2310x.f8360a) && this.f8361b == c2310x.f8361b && this.f8362c == c2310x.f8362c;
    }

    public final int hashCode() {
        return (((this.f8360a.hashCode() * 31) + (this.f8361b ? 1231 : 1237)) * 31) + (this.f8362c ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteError(message=");
        sb.append(this.f8360a);
        sb.append(", needsCaptcha=");
        sb.append(this.f8361b);
        sb.append(", cryptoFailure=");
        return AbstractC7166j.m12520n(")", sb, this.f8362c);
    }
}
