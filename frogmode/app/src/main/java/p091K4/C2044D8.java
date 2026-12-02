package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.D8 */
/* loaded from: classes3.dex */
public final class C2044D8 {
    public static final C2030C8 Companion = new C2030C8();

    /* renamed from: a */
    public final Integer f7410a;

    /* renamed from: b */
    public final C2293V8 f7411b;

    public /* synthetic */ C2044D8(int i8, Integer num, C2293V8 c2293v8) {
        if ((i8 & 1) == 0) {
            this.f7410a = null;
        } else {
            this.f7410a = num;
        }
        if ((i8 & 2) == 0) {
            this.f7411b = null;
        } else {
            this.f7411b = c2293v8;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2044D8)) {
            return false;
        }
        C2044D8 c2044d8 = (C2044D8) obj;
        return AbstractC5444k.m9023c(this.f7410a, c2044d8.f7410a) && AbstractC5444k.m9023c(this.f7411b, c2044d8.f7411b);
    }

    public final int hashCode() {
        Integer num = this.f7410a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        C2293V8 c2293v8 = this.f7411b;
        return hashCode + (c2293v8 != null ? c2293v8.hashCode() : 0);
    }

    public final String toString() {
        return "MalAnimeWithStatus(numEpisodes=" + this.f7410a + ", myListStatus=" + this.f7411b + ")";
    }
}
