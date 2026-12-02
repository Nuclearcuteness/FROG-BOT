package p443z1;

import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;

/* renamed from: z1.j0 */
/* loaded from: classes.dex */
public final class C12342j0 implements InterfaceC2721h {

    /* renamed from: m */
    public final C12342j0 f52116m;

    /* renamed from: n */
    public final C12309L f52117n;

    public C12342j0(C12342j0 c12342j0, C12309L c12309l) {
        AbstractC5444k.m9028h(c12309l, "instance");
        this.f52116m = c12342j0;
        this.f52117n = c12309l;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: E */
    public final InterfaceC2723j mo3359E(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7872N(this, interfaceC2722i);
    }

    /* renamed from: a */
    public final void m19570a(C12309L c12309l) {
        if (this.f52117n == c12309l) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C12342j0 c12342j0 = this.f52116m;
        if (c12342j0 != null) {
            c12342j0.m19570a(c12309l);
        }
    }

    @Override // p093K6.InterfaceC2721h
    public final InterfaceC2722i getKey() {
        return C12340i0.f52111m;
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: m */
    public final Object mo3361m(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: t */
    public final InterfaceC2723j mo3362t(InterfaceC2723j interfaceC2723j) {
        return AbstractC4759u.m7874R(this, interfaceC2723j);
    }

    @Override // p093K6.InterfaceC2723j
    /* renamed from: z */
    public final InterfaceC2721h mo3363z(InterfaceC2722i interfaceC2722i) {
        return AbstractC4759u.m7866H(this, interfaceC2722i);
    }
}
