package p334m1;

import android.graphics.Insets;
import p188W.AbstractC5147m;
import p238b4.AbstractC6347b;

/* renamed from: m1.b */
/* loaded from: classes.dex */
public final class C10110b {

    /* renamed from: e */
    public static final C10110b f43289e = new C10110b(0, 0, 0, 0);

    /* renamed from: a */
    public final int f43290a;

    /* renamed from: b */
    public final int f43291b;

    /* renamed from: c */
    public final int f43292c;

    /* renamed from: d */
    public final int f43293d;

    public C10110b(int i8, int i9, int i10, int i11) {
        this.f43290a = i8;
        this.f43291b = i9;
        this.f43292c = i10;
        this.f43293d = i11;
    }

    /* renamed from: a */
    public static C10110b m16170a(C10110b c10110b, C10110b c10110b2) {
        return m16171b(Math.max(c10110b.f43290a, c10110b2.f43290a), Math.max(c10110b.f43291b, c10110b2.f43291b), Math.max(c10110b.f43292c, c10110b2.f43292c), Math.max(c10110b.f43293d, c10110b2.f43293d));
    }

    /* renamed from: b */
    public static C10110b m16171b(int i8, int i9, int i10, int i11) {
        return (i8 == 0 && i9 == 0 && i10 == 0 && i11 == 0) ? f43289e : new C10110b(i8, i9, i10, i11);
    }

    /* renamed from: c */
    public static C10110b m16172c(Insets insets) {
        int i8;
        int i9;
        int i10;
        int i11;
        i8 = insets.left;
        i9 = insets.top;
        i10 = insets.right;
        i11 = insets.bottom;
        return m16171b(i8, i9, i10, i11);
    }

    /* renamed from: d */
    public final Insets m16173d() {
        return AbstractC6347b.m10951c(this.f43290a, this.f43291b, this.f43292c, this.f43293d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C10110b.class != obj.getClass()) {
            return false;
        }
        C10110b c10110b = (C10110b) obj;
        return this.f43293d == c10110b.f43293d && this.f43290a == c10110b.f43290a && this.f43292c == c10110b.f43292c && this.f43291b == c10110b.f43291b;
    }

    public final int hashCode() {
        return (((((this.f43290a * 31) + this.f43291b) * 31) + this.f43292c) * 31) + this.f43293d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f43290a);
        sb.append(", top=");
        sb.append(this.f43291b);
        sb.append(", right=");
        sb.append(this.f43292c);
        sb.append(", bottom=");
        return AbstractC5147m.m8446q(sb, this.f43293d, '}');
    }
}
