package p301i6;

import java.io.Serializable;

/* renamed from: i6.S */
/* loaded from: classes3.dex */
public class C8319S extends AbstractC8363s implements Serializable {

    /* renamed from: p */
    public final transient C8364s0 f35905p;

    public C8319S(C8364s0 c8364s0, int i8) {
        this.f35905p = c8364s0;
    }

    @Override // p301i6.AbstractC8359q
    /* renamed from: b */
    public final boolean mo13929b(Object obj) {
        return obj != null && super.mo13929b(obj);
    }

    @Override // p301i6.AbstractC8359q
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC8321U mo13896a() {
        return this.f35905p;
    }

    /* renamed from: d */
    public final AbstractC8318Q m13930d(Object obj) {
        AbstractC8318Q abstractC8318Q = (AbstractC8318Q) this.f35905p.get(obj);
        if (abstractC8318Q != null) {
            return abstractC8318Q;
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }
}
