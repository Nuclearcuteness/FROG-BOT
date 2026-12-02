package p300i5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.W */
/* loaded from: classes3.dex */
public final class C8004W {

    /* renamed from: a */
    public final int f33569a;

    /* renamed from: b */
    public final String f33570b;

    /* renamed from: c */
    public final Integer f33571c;

    public C8004W(int i8, Integer num, String str) {
        this.f33569a = i8;
        this.f33570b = str;
        this.f33571c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8004W)) {
            return false;
        }
        C8004W c8004w = (C8004W) obj;
        return this.f33569a == c8004w.f33569a && AbstractC5444k.m9023c(this.f33570b, c8004w.f33570b) && AbstractC5444k.m9023c(this.f33571c, c8004w.f33571c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f33569a * 31, 31, this.f33570b);
        Integer num = this.f33571c;
        return m503d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "EmbedPageQualityLevel(id=" + this.f33569a + ", label=" + this.f33570b + ", height=" + this.f33571c + ")";
    }
}
