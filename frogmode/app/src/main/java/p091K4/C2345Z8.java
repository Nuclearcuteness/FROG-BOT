package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.Z8 */
/* loaded from: classes3.dex */
public final class C2345Z8 implements InterfaceC2373b9 {

    /* renamed from: a */
    public final int f8443a;

    /* renamed from: b */
    public final int f8444b;

    /* renamed from: c */
    public final EnumC2387c9 f8445c;

    /* renamed from: d */
    public final Integer f8446d;

    /* renamed from: e */
    public final Integer f8447e;

    public /* synthetic */ C2345Z8(int i8, int i9, EnumC2387c9 enumC2387c9) {
        this(i8, i9, enumC2387c9, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2345Z8)) {
            return false;
        }
        C2345Z8 c2345z8 = (C2345Z8) obj;
        return this.f8443a == c2345z8.f8443a && this.f8444b == c2345z8.f8444b && this.f8445c == c2345z8.f8445c && AbstractC5444k.m9023c(this.f8446d, c2345z8.f8446d) && AbstractC5444k.m9023c(this.f8447e, c2345z8.f8447e);
    }

    public final int hashCode() {
        int hashCode = (this.f8445c.hashCode() + (((this.f8443a * 31) + this.f8444b) * 31)) * 31;
        Integer num = this.f8446d;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f8447e;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "Skipped(anilistId=" + this.f8443a + ", targetProgress=" + this.f8444b + ", reason=" + this.f8445c + ", malId=" + this.f8446d + ", remoteProgress=" + this.f8447e + ")";
    }

    public C2345Z8(int i8, int i9, EnumC2387c9 enumC2387c9, Integer num, Integer num2) {
        this.f8443a = i8;
        this.f8444b = i9;
        this.f8445c = enumC2387c9;
        this.f8446d = num;
        this.f8447e = num2;
    }
}
