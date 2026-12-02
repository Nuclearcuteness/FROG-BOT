package p411v3;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p181V1.C4882e;
import p181V1.C4883f;
import p181V1.C4884g;
import p181V1.C4887j;
import p181V1.C4888k;
import p181V1.C4890m;
import p181V1.InterfaceC4885h;
import p199X1.AbstractC5617G;
import p199X1.C5626i;
import p262e2.C6939f;
import p301i6.C8315N;
import p335m2.C10127h;

/* renamed from: v3.i */
/* loaded from: classes3.dex */
public final class C11506i implements InterfaceC11482S {

    /* renamed from: a */
    public final C4883f f48905a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f48906b;

    /* renamed from: c */
    public final ConcurrentLinkedQueue f48907c;

    /* renamed from: d */
    public final ConcurrentLinkedQueue f48908d;

    /* renamed from: e */
    public final AtomicLong f48909e;

    /* renamed from: f */
    public C10127h f48910f;

    /* renamed from: g */
    public C6939f f48911g;

    /* renamed from: h */
    public C4882e f48912h;

    /* renamed from: i */
    public boolean f48913i;

    /* renamed from: j */
    public boolean f48914j;

    /* renamed from: k */
    public boolean f48915k;

    /* renamed from: l */
    public long f48916l;

    /* renamed from: m */
    public long f48917m;

    /* renamed from: n */
    public boolean f48918n;

    /* renamed from: o */
    public boolean f48919o;

    public C11506i(C4883f c4883f, C11534z c11534z, C4711s c4711s) {
        C4883f c4883f2 = new C4883f(c4711s);
        AbstractC3489c.m6488y(c4883f2, (c4883f2.f19513c == -1 || c4883f2.f19511a == -1 || c4883f2.f19512b == -1) ? false : true);
        this.f48906b = new ConcurrentLinkedQueue();
        ByteBuffer order = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
        for (int i8 = 0; i8 < 10; i8++) {
            C6939f c6939f = new C6939f(2);
            c6939f.f27786q = order;
            this.f48906b.add(c6939f);
        }
        this.f48907c = new ConcurrentLinkedQueue();
        this.f48908d = new ConcurrentLinkedQueue();
        this.f48910f = new C10127h(c4883f2);
        C4882e m18758k = m18758k(c11534z, c4711s, c4883f2, c4883f);
        this.f48912h = m18758k;
        m18758k.m8123b();
        C4883f c4883f3 = this.f48912h.f19507d;
        this.f48905a = c4883f3;
        AbstractC3489c.m6488y(c4883f3, c4883f3.f19513c == 2);
        this.f48909e = new AtomicLong(-9223372036854775807L);
        this.f48916l = -9223372036854775807L;
    }

    /* renamed from: k */
    public static C4882e m18758k(C11534z c11534z, C4711s c4711s, C4883f c4883f, C4883f c4883f2) {
        int i8;
        C8315N c8315n = new C8315N(4);
        c11534z.getClass();
        c8315n.m13908e(c11534z.f49116f.f48709a);
        int i9 = c4883f2.f19511a;
        if (i9 != -1) {
            C4890m c4890m = new C4890m(false);
            AbstractC3489c.m6489z(i9 == -1 || i9 > 0);
            c4890m.f19554c = i9;
            c8315n.m13904a(c4890m);
        }
        int i10 = c4883f2.f19512b;
        if (i10 == 1 || i10 == 2) {
            C4887j c4887j = new C4887j();
            C4888k m8145a = C4888k.m8145a(1, i10);
            SparseArray sparseArray = c4887j.f19524i;
            sparseArray.put(m8145a.f19525a, m8145a);
            C4888k m8145a2 = C4888k.m8145a(2, i10);
            sparseArray.put(m8145a2.f19525a, m8145a2);
            c8315n.m13904a(c4887j);
        }
        C4882e c4882e = new C4882e(c8315n.m13918i());
        C4883f m8122a = c4882e.m8122a(c4883f);
        if ((i9 == -1 || i9 == m8122a.f19511a) && ((i10 == -1 || i10 == m8122a.f19512b) && ((i8 = c4883f2.f19513c) == -1 || i8 == m8122a.f19513c))) {
            return c4882e;
        }
        throw new C4884g("Audio can not be modified to match downstream format", c4883f);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: a */
    public final boolean mo18698a() {
        AbstractC3489c.m6426F(this.f48908d.isEmpty());
        C6939f c6939f = (C6939f) this.f48906b.remove();
        this.f48907c.add(c6939f);
        this.f48909e.compareAndSet(-9223372036854775807L, c6939f.f27788s);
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
        if (c4711s == null) {
            AbstractC3489c.m6425E("Could not generate silent audio because duration is unknown.", j8 != -9223372036854775807L);
        } else {
            AbstractC3489c.m6426F(AbstractC4668T.m7737l(c4711s.f18564n));
            C4883f c4883f = new C4883f(c4711s);
            if (c4883f.f19513c != -1 && c4883f.f19511a != -1 && c4883f.f19512b != -1) {
                r0 = true;
            }
            AbstractC3489c.m6425E(c4883f, r0);
        }
        this.f48908d.add(new C11504h(c11534z, j8, c4711s, z8));
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: f */
    public final C6939f mo18703f() {
        if (this.f48908d.isEmpty()) {
            return (C6939f) this.f48906b.peek();
        }
        return null;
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

    /* renamed from: i */
    public final void m18759i() {
        C10127h c10127h = this.f48910f;
        long j8 = this.f48916l;
        long j9 = this.f48917m;
        ((AtomicLong) c10127h.f43376p).addAndGet(r3.f19514d * AbstractC5617G.m9310p(((C4883f) c10127h.f43374n).f19511a, j8 - AbstractC5617G.m9289d0(((C4883f) c10127h.f43374n).f19511a, j9 / r5.f19514d)));
        this.f48918n = true;
        if (this.f48919o) {
            this.f48915k = true;
        }
    }

    /* renamed from: j */
    public final void m18760j(C6939f c6939f) {
        c6939f.mo12234f();
        c6939f.f27788s = 0L;
        this.f48906b.add(c6939f);
    }

    /* renamed from: l */
    public final ByteBuffer m18761l() {
        ByteBuffer m8125d;
        C4883f c4883f;
        boolean z8 = this.f48913i;
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f48908d;
        if (z8) {
            boolean m8127f = this.f48912h.m8127f();
            ConcurrentLinkedQueue concurrentLinkedQueue2 = this.f48907c;
            if (m8127f) {
                while (true) {
                    if (this.f48910f.m16221A()) {
                        ByteBuffer m16242u = this.f48910f.m16242u();
                        this.f48912h.m8130i(m16242u);
                        if (m16242u.hasRemaining()) {
                            break;
                        }
                        if (!this.f48910f.m16221A()) {
                            this.f48912h.m8129h();
                            break;
                        }
                    } else {
                        C6939f c6939f = (C6939f) concurrentLinkedQueue2.peek();
                        if (c6939f == null) {
                            if (!concurrentLinkedQueue.isEmpty()) {
                                if (!m18763n()) {
                                    this.f48912h.m8129h();
                                    break;
                                }
                                m18759i();
                            } else {
                                break;
                            }
                        } else if (!c6939f.m9532d(4)) {
                            ByteBuffer byteBuffer = c6939f.f27786q;
                            byteBuffer.getClass();
                            long remaining = byteBuffer.remaining();
                            this.f48912h.m8130i(byteBuffer);
                            this.f48917m += remaining - byteBuffer.remaining();
                            if (byteBuffer.hasRemaining()) {
                                break;
                            }
                            m18760j((C6939f) concurrentLinkedQueue2.remove());
                        } else {
                            if (!m18763n()) {
                                this.f48912h.m8129h();
                                this.f48914j = true;
                                m18760j((C6939f) concurrentLinkedQueue2.remove());
                                break;
                            }
                            m18759i();
                            m18760j((C6939f) concurrentLinkedQueue2.remove());
                        }
                    }
                }
                m8125d = this.f48912h.m8125d();
            } else if (this.f48910f.m16221A()) {
                m8125d = this.f48910f.m16242u();
            } else {
                C6939f c6939f2 = this.f48911g;
                if (c6939f2 != null) {
                    m8125d = c6939f2.f27786q;
                    AbstractC3489c.m6427G(m8125d);
                    if (!m8125d.hasRemaining()) {
                        C6939f c6939f3 = this.f48911g;
                        AbstractC3489c.m6427G(c6939f3);
                        m18760j(c6939f3);
                        this.f48911g = null;
                    }
                }
                C6939f c6939f4 = (C6939f) concurrentLinkedQueue2.poll();
                if (c6939f4 == null) {
                    if (!concurrentLinkedQueue.isEmpty() && m18763n()) {
                        m18759i();
                    }
                    m8125d = InterfaceC4885h.f19516a;
                } else {
                    ByteBuffer byteBuffer2 = c6939f4.f27786q;
                    this.f48914j = c6939f4.m9532d(4);
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining() || this.f48914j) {
                        m18760j(c6939f4);
                        if (this.f48914j && m18763n()) {
                            m18759i();
                        }
                        m8125d = InterfaceC4885h.f19516a;
                    } else {
                        this.f48911g = c6939f4;
                        this.f48917m += byteBuffer2.remaining();
                        m8125d = byteBuffer2;
                    }
                }
            }
        } else {
            m8125d = InterfaceC4885h.f19516a;
        }
        if (m8125d.hasRemaining()) {
            return m8125d;
        }
        if (!m18762m() && !concurrentLinkedQueue.isEmpty()) {
            C11504h c11504h = (C11504h) concurrentLinkedQueue.poll();
            AbstractC3489c.m6427G(c11504h);
            this.f48917m = 0L;
            this.f48919o = c11504h.f48904d;
            this.f48918n = false;
            C11534z c11534z = c11504h.f48901a;
            long j8 = c11504h.f48902b;
            C4711s c4711s = c11504h.f48903c;
            if (c4711s != null) {
                this.f48916l = j8;
                c4883f = new C4883f(c4711s);
                this.f48910f = new C10127h(c4883f);
            } else {
                if (c11534z.f49116f.f48709a.isEmpty()) {
                    this.f48916l = c11534z.m18811b(j8);
                } else {
                    this.f48916l = j8;
                }
                C4883f c4883f2 = (C4883f) this.f48910f.f43374n;
                this.f48909e.compareAndSet(-9223372036854775807L, 0L);
                m18759i();
                c4883f = c4883f2;
            }
            if (this.f48913i) {
                this.f48912h = m18758k(c11534z, c4711s, c4883f, this.f48905a);
            }
            this.f48912h.m8123b();
            this.f48914j = false;
            this.f48913i = true;
        }
        return InterfaceC4885h.f19516a;
    }

    /* renamed from: m */
    public final boolean m18762m() {
        ByteBuffer byteBuffer;
        if (!this.f48913i) {
            return false;
        }
        C6939f c6939f = this.f48911g;
        if ((c6939f == null || (byteBuffer = c6939f.f27786q) == null || !byteBuffer.hasRemaining()) && !this.f48910f.m16221A() && this.f48907c.isEmpty()) {
            return this.f48912h.m8127f() && !this.f48912h.m8126e();
        }
        return true;
    }

    /* renamed from: n */
    public final boolean m18763n() {
        if (this.f48918n) {
            return false;
        }
        long j8 = this.f48916l;
        if (j8 == -9223372036854775807L) {
            return false;
        }
        long j9 = this.f48917m;
        C4883f c4883f = (C4883f) this.f48910f.f43374n;
        return j8 - AbstractC5617G.m9289d0(c4883f.f19511a, j9 / ((long) c4883f.f19514d)) > 2000;
    }
}
