package p340m7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: m7.d */
/* loaded from: classes.dex */
public abstract class AbstractC10206d {

    /* renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43578m = AtomicReferenceFieldUpdater.newUpdater(AbstractC10206d.class, Object.class, "_next$volatile");

    /* renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43579n = AtomicReferenceFieldUpdater.newUpdater(AbstractC10206d.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC10206d(AbstractC10223u abstractC10223u) {
        this._prev$volatile = abstractC10223u;
    }

    /* renamed from: a */
    public final void m16313a() {
        f43579n.set(this, null);
    }

    /* renamed from: b */
    public final AbstractC10206d m16314b() {
        Object obj = f43578m.get(this);
        if (obj == AbstractC10203a.f43572b) {
            return null;
        }
        return (AbstractC10206d) obj;
    }

    /* renamed from: d */
    public abstract boolean mo16315d();

    /* renamed from: e */
    public final void m16316e() {
        Object obj;
        AbstractC10206d m16314b;
        if (m16314b() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43579n;
            AbstractC10206d abstractC10206d = (AbstractC10206d) atomicReferenceFieldUpdater.get(this);
            while (abstractC10206d != null && abstractC10206d.mo16315d()) {
                abstractC10206d = (AbstractC10206d) atomicReferenceFieldUpdater.get(abstractC10206d);
            }
            AbstractC10206d m16314b2 = m16314b();
            AbstractC5444k.m9025e(m16314b2);
            while (m16314b2.mo16315d() && (m16314b = m16314b2.m16314b()) != null) {
                m16314b2 = m16314b;
            }
            do {
                obj = atomicReferenceFieldUpdater.get(m16314b2);
            } while (!AbstractC7166j.m12504E(atomicReferenceFieldUpdater, m16314b2, obj, ((AbstractC10206d) obj) == null ? null : abstractC10206d));
            if (abstractC10206d != null) {
                f43578m.set(abstractC10206d, m16314b2);
            }
            if (!m16314b2.mo16315d() || m16314b2.m16314b() == null) {
                if (abstractC10206d == null || !abstractC10206d.mo16315d()) {
                    return;
                }
            }
        }
    }
}
