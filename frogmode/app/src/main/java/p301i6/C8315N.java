package p301i6;

import java.util.Iterator;

/* renamed from: i6.N */
/* loaded from: classes3.dex */
public final class C8315N extends AbstractC8312K {
    public C8315N() {
        super(4);
    }

    @Override // p301i6.AbstractC8312K
    /* renamed from: c */
    public final AbstractC8312K mo13906c(Object obj) {
        m13904a(obj);
        return this;
    }

    /* renamed from: h */
    public final void m13917h(Iterator it) {
        while (it.hasNext()) {
            m13904a(it.next());
        }
    }

    /* renamed from: i */
    public final C8354n0 m13918i() {
        this.f35896c = true;
        return AbstractC8318Q.m13920n(this.f35895b, this.f35894a);
    }

    public C8315N(int i8) {
        super(i8);
    }
}
