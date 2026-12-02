package p026D;

import java.util.List;

/* renamed from: D.z */
/* loaded from: classes3.dex */
public final class C0518z {

    /* renamed from: a */
    public final int f1863a;

    /* renamed from: b */
    public final C0517y[] f1864b;

    /* renamed from: c */
    public final C0479B f1865c;

    /* renamed from: d */
    public final Object f1866d;

    /* renamed from: e */
    public final int f1867e;

    /* renamed from: f */
    public final int f1868f;

    /* renamed from: g */
    public final int f1869g;

    public C0518z(int i8, C0517y[] c0517yArr, C0479B c0479b, List list, int i9) {
        this.f1863a = i8;
        this.f1864b = c0517yArr;
        this.f1865c = c0479b;
        this.f1866d = list;
        this.f1867e = i9;
        int i10 = 0;
        for (C0517y c0517y : c0517yArr) {
            i10 = Math.max(i10, c0517y.f1853n);
        }
        this.f1868f = i10;
        int i11 = i10 + this.f1867e;
        this.f1869g = i11 >= 0 ? i11 : 0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* renamed from: a */
    public final C0517y[] m1272a(int i8, int i9, int i10) {
        C0517y[] c0517yArr = this.f1864b;
        int length = c0517yArr.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < length) {
            C0517y c0517y = c0517yArr[i11];
            int i14 = i12 + 1;
            int i15 = (int) ((C0498f) this.f1866d.get(i12)).f1761a;
            c0517y.m1271a(i8, this.f1865c.f1704b[i13], i9, i10, this.f1863a, i13);
            i13 += i15;
            i11++;
            i12 = i14;
        }
        return c0517yArr;
    }
}
