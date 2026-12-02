package p394t1;

import p333m0.AbstractC10108l;
import p334m1.C10110b;

/* renamed from: t1.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC10939e0 {

    /* renamed from: a */
    public final C10955m0 f46555a;

    /* renamed from: b */
    public C10110b[] f46556b;

    public AbstractC10939e0() {
        this(new C10955m0());
    }

    /* renamed from: a */
    public final void m17834a() {
        C10110b[] c10110bArr = this.f46556b;
        if (c10110bArr != null) {
            C10110b c10110b = c10110bArr[0];
            C10110b c10110b2 = c10110bArr[1];
            C10955m0 c10955m0 = this.f46555a;
            if (c10110b2 == null) {
                c10110b2 = c10955m0.f46590a.mo17840f(2);
            }
            if (c10110b == null) {
                c10110b = c10955m0.f46590a.mo17840f(1);
            }
            mo17799g(C10110b.m16170a(c10110b, c10110b2));
            C10110b c10110b3 = this.f46556b[AbstractC10108l.m16130i0(16)];
            if (c10110b3 != null) {
                mo17801f(c10110b3);
            }
            C10110b c10110b4 = this.f46556b[AbstractC10108l.m16130i0(32)];
            if (c10110b4 != null) {
                mo17800d(c10110b4);
            }
            C10110b c10110b5 = this.f46556b[AbstractC10108l.m16130i0(64)];
            if (c10110b5 != null) {
                mo17802h(c10110b5);
            }
        }
    }

    /* renamed from: b */
    public abstract C10955m0 mo17797b();

    /* renamed from: c */
    public void mo17833c(int i8, C10110b c10110b) {
        if (this.f46556b == null) {
            this.f46556b = new C10110b[9];
        }
        for (int i9 = 1; i9 <= 256; i9 <<= 1) {
            if ((i8 & i9) != 0) {
                this.f46556b[AbstractC10108l.m16130i0(i9)] = c10110b;
            }
        }
    }

    /* renamed from: e */
    public abstract void mo17798e(C10110b c10110b);

    /* renamed from: g */
    public abstract void mo17799g(C10110b c10110b);

    public AbstractC10939e0(C10955m0 c10955m0) {
        this.f46555a = c10955m0;
    }

    /* renamed from: d */
    public void mo17800d(C10110b c10110b) {
    }

    /* renamed from: f */
    public void mo17801f(C10110b c10110b) {
    }

    /* renamed from: h */
    public void mo17802h(C10110b c10110b) {
    }
}
