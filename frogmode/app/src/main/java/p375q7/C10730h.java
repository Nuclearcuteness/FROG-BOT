package p375q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p004A3.C0109A;
import p041E6.C0900B;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p293h7.AbstractC7635F;
import p293h7.C7691l;
import p293h7.InterfaceC7659R0;
import p293h7.InterfaceC7689k;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10223u;
import p340m7.C10225w;
import p349o.AbstractC10303E;
import p366p7.C10649c;
import p366p7.InterfaceC10650d;

/* renamed from: q7.h */
/* loaded from: classes.dex */
public class C10730h implements InterfaceC10727e {

    /* renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45667c = AtomicReferenceFieldUpdater.newUpdater(C10730h.class, Object.class, "head$volatile");

    /* renamed from: d */
    public static final /* synthetic */ AtomicLongFieldUpdater f45668d = AtomicLongFieldUpdater.newUpdater(C10730h.class, "deqIdx$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f45669e = AtomicReferenceFieldUpdater.newUpdater(C10730h.class, Object.class, "tail$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f45670f = AtomicLongFieldUpdater.newUpdater(C10730h.class, "enqIdx$volatile");

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f45671g = AtomicIntegerFieldUpdater.newUpdater(C10730h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a */
    public final int f45672a;

    /* renamed from: b */
    public final C0109A f45673b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public C10730h(int i8) {
        this.f45672a = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "The number of acquired permits should be in 0..").toString());
        }
        C10732j c10732j = new C10732j(0L, null, 2);
        this.head$volatile = c10732j;
        this.tail$volatile = c10732j;
        this._availablePermits$volatile = i8;
        this.f45673b = new C0109A(26, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0025, code lost:
    
        r5.mo13291g(r3, r4.f45673b);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17203a(AbstractC3097c abstractC3097c) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i8;
        do {
            atomicIntegerFieldUpdater = f45671g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i8 = this.f45672a;
        } while (andDecrement > i8);
        C0900B c0900b = C0900B.f3255a;
        if (andDecrement <= 0) {
            C7691l m13239t = AbstractC7635F.m13239t(AbstractC4759u.m7870L(abstractC3097c));
            try {
                if (!m17204b(m13239t)) {
                    while (true) {
                        int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                        if (andDecrement2 <= i8) {
                            if (andDecrement2 > 0) {
                                break;
                            }
                            if (m17204b(m13239t)) {
                                break;
                            }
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

    /* renamed from: b */
    public final boolean m17204b(InterfaceC7659R0 interfaceC7659R0) {
        Object m16301b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45669e;
        C10732j c10732j = (C10732j) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f45670f.getAndIncrement(this);
        C10728f c10728f = C10728f.f45665u;
        long j8 = andIncrement / AbstractC10731i.f45679f;
        loop0: while (true) {
            m16301b = AbstractC10203a.m16301b(c10732j, j8, c10728f);
            if (!AbstractC10203a.m16303d(m16301b)) {
                AbstractC10223u m16302c = AbstractC10203a.m16302c(m16301b);
                while (true) {
                    AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10223u.f43611o >= m16302c.f43611o) {
                        break loop0;
                    }
                    if (!m16302c.m16336j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10223u, m16302c)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10223u) {
                            if (m16302c.m16334f()) {
                                m16302c.m16316e();
                            }
                        }
                    }
                    if (abstractC10223u.m16334f()) {
                        abstractC10223u.m16316e();
                    }
                }
            } else {
                break;
            }
        }
        C10732j c10732j2 = (C10732j) AbstractC10203a.m16302c(m16301b);
        int i8 = (int) (andIncrement % AbstractC10731i.f45679f);
        AtomicReferenceArray atomicReferenceArray = c10732j2.f45680q;
        while (!atomicReferenceArray.compareAndSet(i8, null, interfaceC7659R0)) {
            if (atomicReferenceArray.get(i8) != null) {
                C10225w c10225w = AbstractC10731i.f45675b;
                C10225w c10225w2 = AbstractC10731i.f45676c;
                while (!atomicReferenceArray.compareAndSet(i8, c10225w, c10225w2)) {
                    if (atomicReferenceArray.get(i8) != c10225w) {
                        return false;
                    }
                }
                boolean z8 = interfaceC7659R0 instanceof InterfaceC7689k;
                C0900B c0900b = C0900B.f3255a;
                if (z8) {
                    ((InterfaceC7689k) interfaceC7659R0).mo13291g(c0900b, this.f45673b);
                    return true;
                }
                if (interfaceC7659R0 instanceof InterfaceC10650d) {
                    ((C10649c) ((InterfaceC10650d) interfaceC7659R0)).m17143h(c0900b);
                    return true;
                }
                throw new IllegalStateException(("unexpected: " + interfaceC7659R0).toString());
            }
        }
        interfaceC7659R0.mo13271a(c10732j2, i8);
        return true;
    }

    /* renamed from: c */
    public final void m17205c() {
        int i8;
        Object m16301b;
        boolean z8;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45671g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i9 = this.f45672a;
            if (andIncrement >= i9) {
                do {
                    i8 = atomicIntegerFieldUpdater.get(this);
                    if (i8 <= i9) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, i9));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i9).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45667c;
            C10732j c10732j = (C10732j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f45668d.getAndIncrement(this);
            long j8 = andIncrement2 / AbstractC10731i.f45679f;
            C10729g c10729g = C10729g.f45666u;
            while (true) {
                m16301b = AbstractC10203a.m16301b(c10732j, j8, c10729g);
                if (AbstractC10203a.m16303d(m16301b)) {
                    break;
                }
                AbstractC10223u m16302c = AbstractC10203a.m16302c(m16301b);
                while (true) {
                    AbstractC10223u abstractC10223u = (AbstractC10223u) atomicReferenceFieldUpdater.get(this);
                    if (abstractC10223u.f43611o >= m16302c.f43611o) {
                        break;
                    }
                    if (!m16302c.m16336j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC10223u, m16302c)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC10223u) {
                            if (m16302c.m16334f()) {
                                m16302c.m16316e();
                            }
                        }
                    }
                    if (abstractC10223u.m16334f()) {
                        abstractC10223u.m16316e();
                    }
                }
            }
            C10732j c10732j2 = (C10732j) AbstractC10203a.m16302c(m16301b);
            c10732j2.m16313a();
            z8 = false;
            if (c10732j2.f43611o <= j8) {
                int i10 = (int) (andIncrement2 % AbstractC10731i.f45679f);
                C10225w c10225w = AbstractC10731i.f45675b;
                AtomicReferenceArray atomicReferenceArray = c10732j2.f45680q;
                Object andSet = atomicReferenceArray.getAndSet(i10, c10225w);
                if (andSet == null) {
                    int i11 = AbstractC10731i.f45674a;
                    for (int i12 = 0; i12 < i11; i12++) {
                        if (atomicReferenceArray.get(i10) == AbstractC10731i.f45676c) {
                            z8 = true;
                            break;
                        }
                    }
                    C10225w c10225w2 = AbstractC10731i.f45675b;
                    C10225w c10225w3 = AbstractC10731i.f45677d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i10, c10225w2, c10225w3)) {
                            if (atomicReferenceArray.get(i10) != c10225w2) {
                                break;
                            }
                        } else {
                            z8 = true;
                            break;
                        }
                    }
                    z8 = !z8;
                } else if (andSet != AbstractC10731i.f45678e) {
                    boolean z9 = andSet instanceof InterfaceC7689k;
                    C0900B c0900b = C0900B.f3255a;
                    if (z9) {
                        InterfaceC7689k interfaceC7689k = (InterfaceC7689k) andSet;
                        C10225w mo13293r = interfaceC7689k.mo13293r(c0900b, this.f45673b);
                        if (mo13293r != null) {
                            interfaceC7689k.mo13294x(mo13293r);
                            z8 = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof InterfaceC10650d)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        z8 = ((C10649c) ((InterfaceC10650d) andSet)).m17144i(this, c0900b);
                    }
                }
            }
        } while (!z8);
    }
}
