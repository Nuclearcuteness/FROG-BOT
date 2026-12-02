package p313j7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7659R0;
import p340m7.AbstractC10223u;
import p340m7.C10225w;

/* renamed from: j7.m */
/* loaded from: classes.dex */
public final class C8955m extends AbstractC10223u {

    /* renamed from: q */
    public final C8947e f37517q;

    /* renamed from: r */
    public final /* synthetic */ AtomicReferenceArray f37518r;

    public C8955m(long j8, C8955m c8955m, C8947e c8947e, int i8) {
        super(j8, c8955m, i8);
        this.f37517q = c8947e;
        this.f37518r = new AtomicReferenceArray(AbstractC8949g.f37493b * 2);
    }

    @Override // p340m7.AbstractC10223u
    /* renamed from: g */
    public final int mo14952g() {
        return AbstractC8949g.f37493b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0059, code lost:
    
        m14957n(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005c, code lost:
    
        if (r0 == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x005e, code lost:
    
        p195W6.AbstractC5444k.m9025e(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    @Override // p340m7.AbstractC10223u
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo14953h(int i8, InterfaceC2723j interfaceC2723j) {
        int i9 = AbstractC8949g.f37493b;
        boolean z8 = i8 >= i9;
        if (z8) {
            i8 -= i9;
        }
        this.f37518r.get(i8 * 2);
        while (true) {
            Object m14955l = m14955l(i8);
            boolean z9 = m14955l instanceof InterfaceC7659R0;
            C8947e c8947e = this.f37517q;
            if (z9 || (m14955l instanceof C8964v)) {
                if (m14954k(m14955l, i8, z8 ? AbstractC8949g.f37501j : AbstractC8949g.f37502k)) {
                    m14957n(i8, null);
                    m14956m(i8, !z8);
                    if (z8) {
                        AbstractC5444k.m9025e(c8947e);
                        return;
                    }
                    return;
                }
            } else {
                if (m14955l == AbstractC8949g.f37501j || m14955l == AbstractC8949g.f37502k) {
                    break;
                }
                if (m14955l != AbstractC8949g.f37498g && m14955l != AbstractC8949g.f37497f) {
                    if (m14955l == AbstractC8949g.f37500i || m14955l == AbstractC8949g.f37495d || m14955l == AbstractC8949g.f37503l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + m14955l).toString());
                }
            }
        }
    }

    /* renamed from: k */
    public final boolean m14954k(Object obj, int i8, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f37518r;
        int i9 = (i8 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i9, obj, obj2)) {
            if (atomicReferenceArray.get(i9) != obj) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: l */
    public final Object m14955l(int i8) {
        return this.f37518r.get((i8 * 2) + 1);
    }

    /* renamed from: m */
    public final void m14956m(int i8, boolean z8) {
        if (z8) {
            C8947e c8947e = this.f37517q;
            AbstractC5444k.m9025e(c8947e);
            c8947e.m14927J((this.f43611o * AbstractC8949g.f37493b) + i8);
        }
        m16335i();
    }

    /* renamed from: n */
    public final void m14957n(int i8, Object obj) {
        this.f37518r.set(i8 * 2, obj);
    }

    /* renamed from: o */
    public final void m14958o(int i8, C10225w c10225w) {
        this.f37518r.set((i8 * 2) + 1, c10225w);
    }
}
