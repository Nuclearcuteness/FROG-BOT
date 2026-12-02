package p172U1;

import android.os.Build;
import android.util.SparseBooleanArray;
import p129P.AbstractC3489c;

/* renamed from: U1.q */
/* loaded from: classes3.dex */
public final class C4707q {

    /* renamed from: a */
    public final SparseBooleanArray f18446a;

    public C4707q(SparseBooleanArray sparseBooleanArray) {
        this.f18446a = sparseBooleanArray;
    }

    /* renamed from: a */
    public final boolean m7798a(int... iArr) {
        for (int i8 : iArr) {
            if (this.f18446a.get(i8)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final int m7799b(int i8) {
        SparseBooleanArray sparseBooleanArray = this.f18446a;
        AbstractC3489c.m6422B(i8, sparseBooleanArray.size());
        return sparseBooleanArray.keyAt(i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4707q)) {
            return false;
        }
        C4707q c4707q = (C4707q) obj;
        int i8 = Build.VERSION.SDK_INT;
        SparseBooleanArray sparseBooleanArray = this.f18446a;
        if (i8 >= 24) {
            return sparseBooleanArray.equals(c4707q.f18446a);
        }
        if (sparseBooleanArray.size() != c4707q.f18446a.size()) {
            return false;
        }
        for (int i9 = 0; i9 < sparseBooleanArray.size(); i9++) {
            if (m7799b(i9) != c4707q.m7799b(i9)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        int i8 = Build.VERSION.SDK_INT;
        SparseBooleanArray sparseBooleanArray = this.f18446a;
        if (i8 >= 24) {
            return sparseBooleanArray.hashCode();
        }
        int size = sparseBooleanArray.size();
        for (int i9 = 0; i9 < sparseBooleanArray.size(); i9++) {
            size = (size * 31) + m7799b(i9);
        }
        return size;
    }
}
