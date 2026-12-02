package p317k2;

import p304j$.util.Objects;

/* renamed from: k2.b */
/* loaded from: classes3.dex */
public final class C8973b {

    /* renamed from: a */
    public final String f37563a;

    /* renamed from: b */
    public final String f37564b;

    /* renamed from: c */
    public final int f37565c;

    /* renamed from: d */
    public final int f37566d;

    public C8973b(int i8, int i9, String str, String str2) {
        this.f37563a = str;
        this.f37564b = str2;
        this.f37565c = i8;
        this.f37566d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8973b)) {
            return false;
        }
        C8973b c8973b = (C8973b) obj;
        return this.f37565c == c8973b.f37565c && this.f37566d == c8973b.f37566d && Objects.equals(this.f37563a, c8973b.f37563a) && Objects.equals(this.f37564b, c8973b.f37564b);
    }

    public final int hashCode() {
        return Objects.hash(this.f37563a, this.f37564b, Integer.valueOf(this.f37565c), Integer.valueOf(this.f37566d));
    }
}
