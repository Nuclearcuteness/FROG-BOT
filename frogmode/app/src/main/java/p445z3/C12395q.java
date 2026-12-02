package p445z3;

import p041E6.C0900B;
import p050F6.C1144m;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5453t;

/* renamed from: z3.q */
/* loaded from: classes.dex */
public final class C12395q extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C5453t f52320n;

    /* renamed from: o */
    public final /* synthetic */ C5453t f52321o;

    /* renamed from: p */
    public final /* synthetic */ C12363D f52322p;

    /* renamed from: q */
    public final /* synthetic */ boolean f52323q;

    /* renamed from: r */
    public final /* synthetic */ C1144m f52324r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12395q(C5453t c5453t, C5453t c5453t2, C12363D c12363d, boolean z8, C1144m c1144m) {
        super(1);
        this.f52320n = c5453t;
        this.f52321o = c5453t2;
        this.f52322p = c12363d;
        this.f52323q = z8;
        this.f52324r = c1144m;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C12391m c12391m = (C12391m) obj;
        AbstractC5444k.m9028h(c12391m, "entry");
        this.f52320n.f22109m = true;
        this.f52321o.f22109m = true;
        this.f52322p.m19598t(c12391m, this.f52323q, this.f52324r);
        return C0900B.f3255a;
    }
}
