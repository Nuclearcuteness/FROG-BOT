package p320k5;

import p008B.AbstractC0203L;

/* renamed from: k5.r6 */
/* loaded from: classes3.dex */
public final class C9399r6 {

    /* renamed from: a */
    public final int f39667a;

    /* renamed from: b */
    public final int f39668b;

    public C9399r6(int i8, int i9) {
        this.f39667a = i8;
        this.f39668b = i9;
    }

    /* renamed from: a */
    public final int m15629a() {
        return this.f39668b;
    }

    /* renamed from: b */
    public final int m15630b() {
        return this.f39667a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9399r6)) {
            return false;
        }
        C9399r6 c9399r6 = (C9399r6) obj;
        return this.f39667a == c9399r6.f39667a && this.f39668b == c9399r6.f39668b;
    }

    public final int hashCode() {
        return (this.f39667a * 31) + this.f39668b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offline(id=");
        sb.append(this.f39667a);
        sb.append(", entry=");
        return AbstractC0203L.m514o(sb, this.f39668b, ")");
    }
}
