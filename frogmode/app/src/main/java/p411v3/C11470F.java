package p411v3;

import android.graphics.Bitmap;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import p134P5.C3540c;
import p172U1.C4711s;
import p199X1.C5626i;
import p262e2.C6939f;

/* renamed from: v3.F */
/* loaded from: classes3.dex */
public final class C11470F extends AbstractC11491a0 implements InterfaceC11482S {

    /* renamed from: o */
    public static final ByteBuffer f48711o = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* renamed from: e */
    public final C4711s f48712e;

    /* renamed from: f */
    public final long f48713f;

    /* renamed from: g */
    public final AtomicLong f48714g;

    /* renamed from: h */
    public final ConcurrentLinkedQueue f48715h;

    /* renamed from: i */
    public final ConcurrentLinkedQueue f48716i;

    /* renamed from: j */
    public volatile boolean f48717j;

    /* renamed from: k */
    public long f48718k;

    /* renamed from: l */
    public boolean f48719l;

    /* renamed from: m */
    public long f48720m;

    /* renamed from: n */
    public C6939f f48721n;

    public C11470F(C4711s c4711s, C11501f0 c11501f0, C11487X c11487x, C3540c c3540c, long j8) {
        super(c4711s, c11487x);
        this.f48712e = c4711s;
        this.f48713f = j8;
        this.f48714g = new AtomicLong();
        this.f48715h = new ConcurrentLinkedQueue();
        this.f48716i = new ConcurrentLinkedQueue();
        c3540c.m6526j(c11501f0);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: a */
    public final boolean mo18698a() {
        C6939f c6939f = this.f48721n;
        c6939f.getClass();
        this.f48721n = null;
        if (c6939f.m9532d(4)) {
            this.f48717j = true;
        } else {
            c6939f.f27788s = this.f48718k + this.f48713f + c6939f.f27788s;
            this.f48716i.add(c6939f);
        }
        if (!this.f48719l) {
            int size = this.f48716i.size() + this.f48715h.size();
            long j8 = this.f48720m;
            c6939f.f27786q.getClass();
            long capacity = j8 + r0.capacity();
            this.f48720m = capacity;
            this.f48719l = size >= 10 && (size >= 200 || capacity >= 2097152);
        }
        return true;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: b */
    public final int mo18699b(Bitmap bitmap, C5626i c5626i) {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: c */
    public final boolean mo18700c(long j8) {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: d */
    public final int mo18701d() {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11488Y
    /* renamed from: e */
    public final void mo18702e(C11534z c11534z, long j8, C4711s c4711s, boolean z8) {
        AtomicLong atomicLong = this.f48714g;
        this.f48718k = atomicLong.get();
        atomicLong.addAndGet(j8);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: f */
    public final C6939f mo18703f() {
        if (this.f48721n == null) {
            C6939f c6939f = (C6939f) this.f48715h.poll();
            this.f48721n = c6939f;
            if (!this.f48719l) {
                if (c6939f == null) {
                    C6939f c6939f2 = new C6939f(2);
                    this.f48721n = c6939f2;
                    c6939f2.f27786q = f48711o;
                } else {
                    long j8 = this.f48720m;
                    c6939f.f27786q.getClass();
                    this.f48720m = j8 - r0.capacity();
                }
            }
        }
        return this.f48721n;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: g */
    public final Surface mo18704g() {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: h */
    public final void mo18705h() {
        throw new UnsupportedOperationException();
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: k */
    public final C6939f mo18707k() {
        return (C6939f) this.f48716i.peek();
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: l */
    public final C4711s mo18708l() {
        return this.f48712e;
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: m */
    public final boolean mo18709m() {
        return this.f48717j && this.f48716i.isEmpty();
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: p */
    public final void mo18711p() {
        C6939f c6939f = (C6939f) this.f48716i.remove();
        c6939f.mo12234f();
        c6939f.f27788s = 0L;
        this.f48715h.add(c6939f);
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: o */
    public final void mo18710o() {
    }

    @Override // p411v3.AbstractC11491a0
    /* renamed from: j */
    public final InterfaceC11482S mo18706j(C11534z c11534z, C4711s c4711s, int i8) {
        return this;
    }
}
