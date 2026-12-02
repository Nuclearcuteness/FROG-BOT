package p340m7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: m7.b */
/* loaded from: classes.dex */
public abstract class AbstractC10204b extends AbstractC10219q {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43576a = AtomicReferenceFieldUpdater.newUpdater(AbstractC10204b.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = AbstractC10203a.f43571a;

    @Override // p340m7.AbstractC10219q
    /* renamed from: a */
    public final Object mo16312a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43576a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C10225w c10225w = AbstractC10203a.f43571a;
        if (obj2 == c10225w) {
            C10225w mo13326c = mo13326c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == c10225w) {
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, c10225w, mo13326c)) {
                        obj2 = mo13326c;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != c10225w) {
                        obj2 = atomicReferenceFieldUpdater.get(this);
                        break;
                    }
                }
            }
        }
        mo13325b(obj, obj2);
        return obj2;
    }

    /* renamed from: b */
    public abstract void mo13325b(Object obj, Object obj2);

    /* renamed from: c */
    public abstract C10225w mo13326c(Object obj);
}
