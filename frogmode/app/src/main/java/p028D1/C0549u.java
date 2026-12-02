package p028D1;

import java.nio.ByteBuffer;
import p036E1.C0716a;

/* renamed from: D1.u */
/* loaded from: classes.dex */
public final class C0549u {

    /* renamed from: a */
    public int f1919a = 1;

    /* renamed from: b */
    public final C0553y f1920b;

    /* renamed from: c */
    public C0553y f1921c;

    /* renamed from: d */
    public C0553y f1922d;

    /* renamed from: e */
    public int f1923e;

    /* renamed from: f */
    public int f1924f;

    public C0549u(C0553y c0553y) {
        this.f1920b = c0553y;
        this.f1921c = c0553y;
    }

    /* renamed from: a */
    public final void m1362a() {
        this.f1919a = 1;
        this.f1921c = this.f1920b;
        this.f1924f = 0;
    }

    /* renamed from: b */
    public final boolean m1363b() {
        C0716a m1279b = this.f1921c.f1940b.m1279b();
        int m1578a = m1279b.m1578a(6);
        return !(m1578a == 0 || ((ByteBuffer) m1279b.f2508p).get(m1578a + m1279b.f2505m) == 0) || this.f1923e == 65039;
    }
}
