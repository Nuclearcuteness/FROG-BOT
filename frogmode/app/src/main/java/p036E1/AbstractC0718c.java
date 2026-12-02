package p036E1;

import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import p002A1.C0027a;
import p059G6.C1329g;

/* renamed from: E1.c */
/* loaded from: classes.dex */
public abstract class AbstractC0718c {

    /* renamed from: m */
    public int f2505m;

    /* renamed from: n */
    public int f2506n;

    /* renamed from: o */
    public int f2507o;

    /* renamed from: p */
    public Object f2508p;

    public AbstractC0718c() {
        if (C0027a.f48n == null) {
            C0027a.f48n = new C0027a(8);
        }
    }

    /* renamed from: a */
    public int m1578a(int i8) {
        if (i8 < this.f2507o) {
            return ((ByteBuffer) this.f2508p).getShort(this.f2506n + i8);
        }
        return 0;
    }

    /* renamed from: c */
    public void m1579c() {
        if (((C1329g) this.f2508p).f4589t != this.f2507o) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: d */
    public void m1580d() {
        while (true) {
            int i8 = this.f2505m;
            C1329g c1329g = (C1329g) this.f2508p;
            if (i8 >= c1329g.f4587r || c1329g.f4584o[i8] >= 0) {
                return;
            } else {
                this.f2505m = i8 + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.f2505m < ((C1329g) this.f2508p).f4587r;
    }

    public void remove() {
        m1579c();
        if (this.f2506n == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        C1329g c1329g = (C1329g) this.f2508p;
        c1329g.m2805d();
        c1329g.m2814m(this.f2506n);
        this.f2506n = -1;
        this.f2507o = c1329g.f4589t;
    }
}
