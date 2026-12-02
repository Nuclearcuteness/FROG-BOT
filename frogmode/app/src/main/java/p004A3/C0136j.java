package p004A3;

import p227a4.AbstractC5914g;
import p261e0.C6928a;
import p445z3.AbstractC12403y;

/* renamed from: A3.j */
/* loaded from: classes.dex */
public final class C0136j extends AbstractC5914g {

    /* renamed from: f */
    public final C0135i f511f;

    /* renamed from: g */
    public final C6928a f512g;

    public C0136j(C0135i c0135i, String str, C6928a c6928a) {
        super(c0135i, str);
        this.f511f = c0135i;
        this.f512g = c6928a;
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: a */
    public final AbstractC12403y mo366a() {
        return (C0134h) super.mo366a();
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: b */
    public final AbstractC12403y mo367b() {
        return new C0134h(this.f511f, this.f512g);
    }
}
