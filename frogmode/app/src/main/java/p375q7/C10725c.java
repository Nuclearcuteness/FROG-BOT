package p375q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.C7691l;
import p340m7.C10225w;

/* renamed from: q7.c */
/* loaded from: classes.dex */
public final class C10725c extends C10730h implements InterfaceC10723a {

    /* renamed from: h */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45663h = AtomicReferenceFieldUpdater.newUpdater(C10725c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public C10725c() {
        super(1);
        this.owner$volatile = AbstractC10726d.f45664a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        r0.mo13291g(r1, r4.f45673b);
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17199d(InterfaceC2717d interfaceC2717d) {
        boolean m17200e = m17200e();
        C0900B c0900b = C0900B.f3255a;
        if (!m17200e) {
            C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(interfaceC2717d));
            try {
                C10724b c10724b = new C10724b(this, m13239t);
                while (true) {
                    int andDecrement = C10730h.f45671g.getAndDecrement(this);
                    if (andDecrement <= this.f45672a) {
                        if (andDecrement > 0) {
                            break;
                        }
                        if (m17204b(c10724b)) {
                            break;
                        }
                    }
                }
                Object m13309t = m13239t.m13309t();
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                if (m13309t != enumC2975a) {
                    m13309t = c0900b;
                }
                if (m13309t == enumC2975a) {
                    return m13309t;
                }
            } catch (Throwable th) {
                m13239t.m13299D();
                throw th;
            }
        }
        return c0900b;
    }

    /* renamed from: e */
    public final boolean m17200e() {
        int i8;
        char c6;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C10730h.f45671g;
            int i9 = atomicIntegerFieldUpdater.get(this);
            int i10 = this.f45672a;
            if (i9 > i10) {
                do {
                    i8 = atomicIntegerFieldUpdater.get(this);
                    if (i8 > i10) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, i10));
            } else {
                if (i9 <= 0) {
                    c6 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i9, i9 - 1)) {
                    f45663h.set(this, null);
                    c6 = 0;
                    break;
                }
            }
        }
        if (c6 == 0) {
            return true;
        }
        if (c6 == 1) {
            return false;
        }
        if (c6 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
    }

    /* renamed from: f */
    public final void m17201f(Object obj) {
        while (Math.max(C10730h.f45671g.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45663h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C10225w c10225w = AbstractC10726d.f45664a;
            if (obj2 != c10225w) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c10225w)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    m17205c();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC7635F.m13237r(this));
        sb.append("[isLocked=");
        sb.append(Math.max(C10730h.f45671g.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f45663h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
