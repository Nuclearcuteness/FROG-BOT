package p091K4;

import java.util.List;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: K4.f */
/* loaded from: classes3.dex */
public final class C2419f {

    /* renamed from: a */
    public final String f8763a;

    /* renamed from: b */
    public final Object f8764b;

    /* renamed from: c */
    public final C2189O f8765c;

    public C2419f(String str, List list, C2189O c2189o) {
        AbstractC5444k.m9028h(c2189o, "scheme");
        this.f8763a = str;
        this.f8764b = list;
        this.f8765c = c2189o;
    }

    /* renamed from: a */
    public final String m4604a() {
        return this.f8763a;
    }

    /* renamed from: b */
    public final C2189O m4605b() {
        return this.f8765c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: c */
    public final List m4606c() {
        return this.f8764b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2419f)) {
            return false;
        }
        C2419f c2419f = (C2419f) obj;
        return AbstractC5444k.m9023c(this.f8763a, c2419f.f8763a) && AbstractC5444k.m9023c(this.f8764b, c2419f.f8764b) && AbstractC5444k.m9023c(this.f8765c, c2419f.f8765c);
    }

    public final int hashCode() {
        return this.f8765c.hashCode() + ((this.f8764b.hashCode() + (this.f8763a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "BuildInfo(buildId=" + this.f8763a + ", seeds=" + this.f8764b + ", scheme=" + this.f8765c + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2419f() {
        this("", r0, C2189O.f7969k);
        C1157z c1157z = C1157z.f3959m;
        C2189O.Companion.getClass();
    }
}
