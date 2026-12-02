package p091K4;

import java.util.Map;
import java.util.Set;
import p195W6.AbstractC5444k;

/* renamed from: K4.pa */
/* loaded from: classes3.dex */
public final class C2570pa {

    /* renamed from: a */
    public final int f9258a;

    /* renamed from: b */
    public final int f9259b;

    /* renamed from: c */
    public final int f9260c;

    /* renamed from: d */
    public final Object f9261d;

    /* renamed from: e */
    public final int f9262e;

    /* renamed from: f */
    public final Set f9263f;

    public C2570pa(int i8, int i9, int i10, Map map, int i11, Set set) {
        AbstractC5444k.m9028h(set, "dubbed");
        this.f9258a = i8;
        this.f9259b = i9;
        this.f9260c = i10;
        this.f9261d = map;
        this.f9262e = i11;
        this.f9263f = set;
    }

    /* renamed from: a */
    public final int m4803a() {
        return this.f9262e;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    public final Map m4804b() {
        return this.f9261d;
    }

    /* renamed from: c */
    public final int m4805c() {
        return this.f9260c;
    }

    /* renamed from: d */
    public final int m4806d() {
        return this.f9259b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2570pa)) {
            return false;
        }
        C2570pa c2570pa = (C2570pa) obj;
        return this.f9258a == c2570pa.f9258a && this.f9259b == c2570pa.f9259b && this.f9260c == c2570pa.f9260c && this.f9261d.equals(c2570pa.f9261d) && this.f9262e == c2570pa.f9262e && AbstractC5444k.m9023c(this.f9263f, c2570pa.f9263f);
    }

    public final int hashCode() {
        return this.f9263f.hashCode() + ((((this.f9261d.hashCode() + (((((this.f9258a * 31) + this.f9259b) * 31) + this.f9260c) * 31)) * 31) + this.f9262e) * 31);
    }

    public final String toString() {
        return "ReleasePage(total=" + this.f9258a + ", perPage=" + this.f9259b + ", lastPage=" + this.f9260c + ", episodes=" + this.f9261d + ", episodeOffset=" + this.f9262e + ", dubbed=" + this.f9263f + ")";
    }
}
