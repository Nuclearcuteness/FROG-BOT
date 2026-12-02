package p415w;

import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p349o.AbstractC10303E;
import p359p0.AbstractC10543s;
import p377r0.AbstractC10743e;

/* renamed from: w.t */
/* loaded from: classes3.dex */
public final class C11694t extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC10543s f49510n;

    /* renamed from: o */
    public final /* synthetic */ long f49511o;

    /* renamed from: p */
    public final /* synthetic */ long f49512p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC10743e f49513q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11694t(AbstractC10543s abstractC10543s, long j8, long j9, AbstractC10743e abstractC10743e) {
        super(1);
        this.f49510n = abstractC10543s;
        this.f49511o = j8;
        this.f49512p = j9;
        this.f49513q = abstractC10743e;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C1353I c1353i = (C1353I) obj;
        c1353i.m2900a();
        AbstractC10303E.m16457k(c1353i, this.f49510n, this.f49511o, this.f49512p, 0.0f, this.f49513q, null, 104);
        return C0900B.f3255a;
    }
}
