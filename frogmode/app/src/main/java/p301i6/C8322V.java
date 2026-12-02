package p301i6;

import p304j$.util.Objects;

/* renamed from: i6.V */
/* loaded from: classes3.dex */
public final class C8322V extends AbstractC8312K {
    @Override // p301i6.AbstractC8312K
    /* renamed from: c */
    public final /* bridge */ /* synthetic */ AbstractC8312K mo13906c(Object obj) {
        m13938h(obj);
        return this;
    }

    /* renamed from: h */
    public final void m13938h(Object obj) {
        obj.getClass();
        m13904a(obj);
    }

    /* renamed from: i */
    public final AbstractC8323W m13939i() {
        int i8 = this.f35895b;
        if (i8 == 0) {
            int i9 = AbstractC8323W.f35912o;
            return C8366t0.f36006v;
        }
        if (i8 != 1) {
            AbstractC8323W m13941o = AbstractC8323W.m13941o(i8, this.f35894a);
            this.f35895b = m13941o.size();
            this.f35896c = true;
            return m13941o;
        }
        Object obj = this.f35894a[0];
        Objects.requireNonNull(obj);
        int i10 = AbstractC8323W.f35912o;
        return new C8378z0(obj);
    }
}
