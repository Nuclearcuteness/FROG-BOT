package p407v;

import p186V6.InterfaceC5040a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5445l;

/* renamed from: v.k */
/* loaded from: classes.dex */
public final class C11379k {

    /* renamed from: a */
    public final C11328C0 f48283a;

    /* renamed from: b */
    public final Object f48284b;

    /* renamed from: c */
    public final long f48285c;

    /* renamed from: d */
    public final AbstractC5445l f48286d;

    /* renamed from: e */
    public final C5136g0 f48287e;

    /* renamed from: f */
    public AbstractC11393r f48288f;

    /* renamed from: g */
    public long f48289g;

    /* renamed from: h */
    public long f48290h;

    /* renamed from: i */
    public final C5136g0 f48291i;

    /* JADX WARN: Multi-variable type inference failed */
    public C11379k(Object obj, C11328C0 c11328c0, AbstractC11393r abstractC11393r, long j8, Object obj2, long j9, InterfaceC5040a interfaceC5040a) {
        this.f48283a = c11328c0;
        this.f48284b = obj2;
        this.f48285c = j9;
        this.f48286d = (AbstractC5445l) interfaceC5040a;
        C5112U c5112u = C5112U.f20651r;
        this.f48287e = AbstractC5157r.m8564S(obj, c5112u);
        this.f48288f = AbstractC11365d.m18580k(abstractC11393r);
        this.f48289g = j8;
        this.f48290h = Long.MIN_VALUE;
        this.f48291i = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [V6.a, W6.l] */
    /* renamed from: a */
    public final void m18604a() {
        this.f48291i.setValue(Boolean.FALSE);
        this.f48286d.mo15a();
    }
}
