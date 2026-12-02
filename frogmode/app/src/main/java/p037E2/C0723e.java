package p037E2;

import java.util.Arrays;
import p199X1.AbstractC5617G;

/* renamed from: E2.e */
/* loaded from: classes3.dex */
public final class C0723e {

    /* renamed from: c */
    public int f2521c;

    /* renamed from: d */
    public int f2522d;

    /* renamed from: a */
    public final boolean f2519a = true;

    /* renamed from: b */
    public final int f2520b = 65536;

    /* renamed from: e */
    public int f2523e = 0;

    /* renamed from: f */
    public C0719a[] f2524f = new C0719a[100];

    /* renamed from: a */
    public final synchronized void m1585a(int i8) {
        boolean z8 = i8 < this.f2521c;
        this.f2521c = i8;
        if (z8) {
            m1586b();
        }
    }

    /* renamed from: b */
    public final synchronized void m1586b() {
        int max = Math.max(0, AbstractC5617G.m9292f(this.f2521c, this.f2520b) - this.f2522d);
        int i8 = this.f2523e;
        if (max >= i8) {
            return;
        }
        Arrays.fill(this.f2524f, max, i8, (Object) null);
        this.f2523e = max;
    }
}
