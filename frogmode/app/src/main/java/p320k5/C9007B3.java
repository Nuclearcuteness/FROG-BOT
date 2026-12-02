package p320k5;

import p195W6.AbstractC5444k;

/* renamed from: k5.B3 */
/* loaded from: classes3.dex */
public final class C9007B3 {

    /* renamed from: a */
    public final String f37704a;

    /* renamed from: b */
    public final int f37705b;

    public C9007B3(String str, int i8) {
        this.f37704a = str;
        this.f37705b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9007B3)) {
            return false;
        }
        C9007B3 c9007b3 = (C9007B3) obj;
        return AbstractC5444k.m9023c(this.f37704a, c9007b3.f37704a) && this.f37705b == c9007b3.f37705b;
    }

    public final int hashCode() {
        return (this.f37704a.hashCode() * 31) + this.f37705b;
    }

    public final String toString() {
        return "Frame(url=" + this.f37704a + ", score=" + this.f37705b + ")";
    }
}
