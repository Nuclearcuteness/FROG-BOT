package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.Y7 */
/* loaded from: classes.dex */
public final class C2331Y7 {
    public static final C2318X7 Companion = new C2318X7();

    /* renamed from: a */
    public final Integer f8410a;

    /* renamed from: b */
    public final Integer f8411b;

    public /* synthetic */ C2331Y7(int i8, Integer num, Integer num2) {
        if ((i8 & 1) == 0) {
            this.f8410a = null;
        } else {
            this.f8410a = num;
        }
        if ((i8 & 2) == 0) {
            this.f8411b = null;
        } else {
            this.f8411b = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2331Y7)) {
            return false;
        }
        C2331Y7 c2331y7 = (C2331Y7) obj;
        return AbstractC5444k.m9023c(this.f8410a, c2331y7.f8410a) && AbstractC5444k.m9023c(this.f8411b, c2331y7.f8411b);
    }

    public final int hashCode() {
        Integer num = this.f8410a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f8411b;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "KonohaIds(anilist=" + this.f8410a + ", mal=" + this.f8411b + ")";
    }

    public C2331Y7() {
        this.f8410a = null;
        this.f8411b = null;
    }
}
