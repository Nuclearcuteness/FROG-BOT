package p331l7;

import p195W6.AbstractC5444k;
import p322k7.C9501Y;
import p322k7.InterfaceC9524k0;

/* renamed from: l7.F */
/* loaded from: classes.dex */
public final class C10067F extends C9501Y implements InterfaceC9524k0 {
    @Override // p322k7.InterfaceC9524k0
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.f40079t;
            AbstractC5444k.m9025e(objArr);
            valueOf = Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.f40080u + ((int) ((m15738o() + this.f40082w) - this.f40080u))) - 1))]).intValue());
        }
        return valueOf;
    }

    /* renamed from: x */
    public final void m16021x(int i8) {
        synchronized (this) {
            Object[] objArr = this.f40079t;
            AbstractC5444k.m9025e(objArr);
            m15741r(Integer.valueOf(((Number) objArr[(objArr.length - 1) & ((int) ((this.f40080u + ((int) ((m15738o() + this.f40082w) - this.f40080u))) - 1))]).intValue() + i8));
        }
    }
}
