package p028D1;

import android.util.SparseArray;

/* renamed from: D1.y */
/* loaded from: classes.dex */
public final class C0553y {

    /* renamed from: a */
    public final SparseArray f1939a;

    /* renamed from: b */
    public C0522B f1940b;

    public C0553y(int i8) {
        this.f1939a = new SparseArray(i8);
    }

    /* renamed from: a */
    public final void m1367a(C0522B c0522b, int i8, int i9) {
        int m1278a = c0522b.m1278a(i8);
        SparseArray sparseArray = this.f1939a;
        C0553y c0553y = sparseArray == null ? null : (C0553y) sparseArray.get(m1278a);
        if (c0553y == null) {
            c0553y = new C0553y(1);
            sparseArray.put(c0522b.m1278a(i8), c0553y);
        }
        if (i9 > i8) {
            c0553y.m1367a(c0522b, i8 + 1, i9);
        } else {
            c0553y.f1940b = c0522b;
        }
    }
}
