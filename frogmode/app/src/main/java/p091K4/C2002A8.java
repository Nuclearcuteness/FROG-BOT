package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.A8 */
/* loaded from: classes3.dex */
public final class C2002A8 {

    /* renamed from: a */
    public final C2293V8 f7229a;

    /* renamed from: b */
    public final Integer f7230b;

    public C2002A8(C2293V8 c2293v8, Integer num) {
        this.f7229a = c2293v8;
        this.f7230b = num;
    }

    /* renamed from: a */
    public final C2293V8 m4155a() {
        return this.f7229a;
    }

    /* renamed from: b */
    public final Integer m4156b() {
        return this.f7230b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2002A8)) {
            return false;
        }
        C2002A8 c2002a8 = (C2002A8) obj;
        return AbstractC5444k.m9023c(this.f7229a, c2002a8.f7229a) && AbstractC5444k.m9023c(this.f7230b, c2002a8.f7230b);
    }

    public final int hashCode() {
        C2293V8 c2293v8 = this.f7229a;
        int hashCode = (c2293v8 == null ? 0 : c2293v8.hashCode()) * 31;
        Integer num = this.f7230b;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "MalAnimeStatus(listStatus=" + this.f7229a + ", totalEpisodes=" + this.f7230b + ")";
    }
}
