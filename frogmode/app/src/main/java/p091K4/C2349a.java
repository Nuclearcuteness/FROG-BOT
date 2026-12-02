package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.a */
/* loaded from: classes3.dex */
public final class C2349a {

    /* renamed from: a */
    public final String f8452a;

    /* renamed from: b */
    public final int f8453b;

    public C2349a(String str, int i8) {
        this.f8452a = str;
        this.f8453b = i8;
    }

    /* renamed from: a */
    public final String m4492a() {
        return this.f8452a;
    }

    /* renamed from: b */
    public final int m4493b() {
        return this.f8453b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2349a)) {
            return false;
        }
        C2349a c2349a = (C2349a) obj;
        return AbstractC5444k.m9023c(this.f8452a, c2349a.f8452a) && this.f8453b == c2349a.f8453b;
    }

    public final int hashCode() {
        return (this.f8452a.hashCode() * 31) + this.f8453b;
    }

    public final String toString() {
        return "AiringSeason(season=" + this.f8452a + ", year=" + this.f8453b + ")";
    }
}
