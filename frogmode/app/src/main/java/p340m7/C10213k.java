package p340m7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p026D.C0509q;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p293h7.AbstractC7635F;

/* renamed from: m7.k */
/* loaded from: classes.dex */
public class C10213k {

    /* renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43595m = AtomicReferenceFieldUpdater.newUpdater(C10213k.class, Object.class, "_next$volatile");

    /* renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43596n = AtomicReferenceFieldUpdater.newUpdater(C10213k.class, Object.class, "_prev$volatile");

    /* renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43597o = AtomicReferenceFieldUpdater.newUpdater(C10213k.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (p271f3.AbstractC7166j.m12505F(r5, r4, r3, ((p340m7.C10220r) r6).f43608a) != false) goto L25;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10213k m16320f() {
        C10213k c10213k;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43596n;
            C10213k c10213k2 = (C10213k) atomicReferenceFieldUpdater.get(this);
            c10213k = c10213k2;
            while (true) {
                C10213k c10213k3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f43595m;
                    Object obj = atomicReferenceFieldUpdater2.get(c10213k);
                    if (obj == this) {
                        if (c10213k2 == c10213k || AbstractC7166j.m12505F(atomicReferenceFieldUpdater, this, c10213k2, c10213k)) {
                            break;
                        }
                    } else {
                        if (mo13199j()) {
                            return null;
                        }
                        if (obj == null) {
                            break loop0;
                        }
                        if (obj instanceof AbstractC10219q) {
                            ((AbstractC10219q) obj).mo16312a(c10213k);
                            break;
                        }
                        if (!(obj instanceof C10220r)) {
                            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                            c10213k3 = c10213k;
                            c10213k = (C10213k) obj;
                        } else {
                            if (c10213k3 != null) {
                                break;
                            }
                            c10213k = (C10213k) atomicReferenceFieldUpdater.get(c10213k);
                        }
                    }
                }
                c10213k = c10213k3;
            }
        }
        return c10213k;
    }

    /* renamed from: g */
    public final void m16321g(C10213k c10213k) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43596n;
            C10213k c10213k2 = (C10213k) atomicReferenceFieldUpdater.get(c10213k);
            if (m16322h() != c10213k) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(c10213k, c10213k2, this)) {
                if (atomicReferenceFieldUpdater.get(c10213k) != c10213k2) {
                    break;
                }
            }
            if (mo13199j()) {
                c10213k.m16320f();
                return;
            }
            return;
        }
    }

    /* renamed from: h */
    public final Object m16322h() {
        while (true) {
            Object obj = f43595m.get(this);
            if (!(obj instanceof AbstractC10219q)) {
                return obj;
            }
            ((AbstractC10219q) obj).mo16312a(this);
        }
    }

    /* renamed from: i */
    public final C10213k m16323i() {
        C10213k c10213k;
        Object m16322h = m16322h();
        C10220r c10220r = m16322h instanceof C10220r ? (C10220r) m16322h : null;
        if (c10220r != null && (c10213k = c10220r.f43608a) != null) {
            return c10213k;
        }
        AbstractC5444k.m9026f(m16322h, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (C10213k) m16322h;
    }

    /* renamed from: j */
    public boolean mo13199j() {
        return m16322h() instanceof C10220r;
    }

    public String toString() {
        return new C0509q(this) + '@' + AbstractC7635F.m13237r(this);
    }
}
