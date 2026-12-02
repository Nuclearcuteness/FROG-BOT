package p330l6;

import java.io.Serializable;
import p129P.AbstractC3487a;

/* renamed from: l6.a */
/* loaded from: classes3.dex */
public final class C10059a implements Serializable {

    /* renamed from: o */
    public static final C10059a f43170o = new C10059a(new int[0]);

    /* renamed from: m */
    public final int[] f43171m;

    /* renamed from: n */
    public final int f43172n;

    public C10059a(int[] iArr) {
        int length = iArr.length;
        this.f43171m = iArr;
        this.f43172n = length;
    }

    /* renamed from: b */
    public static C10059a m16018b(int i8) {
        return new C10059a(new int[]{i8});
    }

    /* renamed from: a */
    public final int m16019a(int i8) {
        AbstractC3487a.m6350q(i8, this.f43172n);
        return this.f43171m[i8];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C10059a) {
            C10059a c10059a = (C10059a) obj;
            int i8 = c10059a.f43172n;
            int i9 = this.f43172n;
            if (i9 == i8) {
                for (int i10 = 0; i10 < i9; i10++) {
                    if (m16019a(i10) == c10059a.m16019a(i10)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f43172n; i9++) {
            i8 = (i8 * 31) + this.f43171m[i9];
        }
        return i8;
    }

    public final String toString() {
        int i8 = this.f43172n;
        if (i8 == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i8 * 5);
        sb.append('[');
        int[] iArr = this.f43171m;
        sb.append(iArr[0]);
        for (int i9 = 1; i9 < i8; i9++) {
            sb.append(", ");
            sb.append(iArr[i9]);
        }
        sb.append(']');
        return sb.toString();
    }
}
