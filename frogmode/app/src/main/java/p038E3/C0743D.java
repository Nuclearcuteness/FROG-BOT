package p038E3;

import android.view.View;

/* renamed from: E3.D */
/* loaded from: classes3.dex */
public final class C0743D {

    /* renamed from: a */
    public int f2589a;

    /* renamed from: b */
    public int f2590b;

    public /* synthetic */ C0743D(int i8, int i9) {
        this.f2589a = i8;
        this.f2590b = i9;
    }

    /* renamed from: a */
    public int m1604a() {
        int i8 = this.f2590b;
        if (i8 == 2) {
            return 10;
        }
        if (i8 == 5) {
            return 11;
        }
        if (i8 == 29) {
            return 12;
        }
        if (i8 == 42) {
            return 16;
        }
        if (i8 != 22) {
            return i8 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    /* renamed from: b */
    public int m1605b() {
        return this.f2589a | this.f2590b;
    }

    /* renamed from: c */
    public void m1606c(int i8, int i9) {
        if (i9 == 1) {
            this.f2590b = i8;
        } else {
            this.f2589a = i8;
        }
    }

    /* renamed from: d */
    public void m1607d(int i8) {
        if (i8 == 1) {
            this.f2590b = 0;
        } else {
            this.f2589a = 0;
        }
    }

    /* renamed from: e */
    public void m1608e(AbstractC0762X abstractC0762X) {
        View view = abstractC0762X.f2660a;
        this.f2589a = view.getLeft();
        this.f2590b = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public C0743D() {
    }
}
