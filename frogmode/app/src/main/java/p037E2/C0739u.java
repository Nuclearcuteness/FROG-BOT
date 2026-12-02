package p037E2;

import java.util.ArrayList;
import java.util.Collections;
import p029D2.C0562c;
import p188W.AbstractC5147m;

/* renamed from: E2.u */
/* loaded from: classes3.dex */
public final class C0739u {

    /* renamed from: g */
    public static final C0562c f2581g = new C0562c(8);

    /* renamed from: h */
    public static final C0562c f2582h = new C0562c(9);

    /* renamed from: d */
    public int f2586d;

    /* renamed from: e */
    public int f2587e;

    /* renamed from: f */
    public int f2588f;

    /* renamed from: b */
    public final C0738t[] f2584b = new C0738t[5];

    /* renamed from: a */
    public final ArrayList f2583a = new ArrayList();

    /* renamed from: c */
    public int f2585c = -1;

    /* renamed from: a */
    public final void m1601a(int i8, float f8) {
        C0738t c0738t;
        int i9 = this.f2585c;
        ArrayList arrayList = this.f2583a;
        if (i9 != 1) {
            Collections.sort(arrayList, f2581g);
            this.f2585c = 1;
        }
        int i10 = this.f2588f;
        C0738t[] c0738tArr = this.f2584b;
        if (i10 > 0) {
            int i11 = i10 - 1;
            this.f2588f = i11;
            c0738t = c0738tArr[i11];
        } else {
            c0738t = new C0738t();
        }
        int i12 = this.f2586d;
        this.f2586d = i12 + 1;
        c0738t.f2578a = i12;
        c0738t.f2579b = i8;
        c0738t.f2580c = f8;
        arrayList.add(c0738t);
        this.f2587e += i8;
        while (true) {
            int i13 = this.f2587e;
            if (i13 <= 2000) {
                return;
            }
            int i14 = i13 - 2000;
            C0738t c0738t2 = (C0738t) arrayList.get(0);
            int i15 = c0738t2.f2579b;
            if (i15 <= i14) {
                this.f2587e -= i15;
                arrayList.remove(0);
                int i16 = this.f2588f;
                if (i16 < 5) {
                    this.f2588f = i16 + 1;
                    c0738tArr[i16] = c0738t2;
                }
            } else {
                c0738t2.f2579b = i15 - i14;
                this.f2587e -= i14;
            }
        }
    }

    /* renamed from: b */
    public final float m1602b() {
        int i8 = this.f2585c;
        ArrayList arrayList = this.f2583a;
        if (i8 != 0) {
            Collections.sort(arrayList, f2582h);
            this.f2585c = 0;
        }
        float f8 = 0.5f * this.f2587e;
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C0738t c0738t = (C0738t) arrayList.get(i10);
            i9 += c0738t.f2579b;
            if (i9 >= f8) {
                return c0738t.f2580c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((C0738t) AbstractC5147m.m8441l(1, arrayList)).f2580c;
    }
}
