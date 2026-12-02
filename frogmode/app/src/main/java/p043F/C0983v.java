package p043F;

import p041E6.C0900B;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;
import p340m7.C10207e;

/* renamed from: F.v */
/* loaded from: classes.dex */
public final class C0983v extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ boolean f3588n;

    /* renamed from: o */
    public final /* synthetic */ C0966e f3589o;

    /* renamed from: p */
    public final /* synthetic */ C10207e f3590p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0983v(boolean z8, C0966e c0966e, C10207e c10207e) {
        super(1);
        this.f3588n = z8;
        this.f3589o = c0966e;
        this.f3590p = c10207e;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3223k c3223k = (C3223k) obj;
        C10207e c10207e = this.f3590p;
        boolean z8 = this.f3588n;
        C0966e c0966e = this.f3589o;
        if (z8) {
            C0981t c0981t = new C0981t(0, c0966e, c10207e);
            InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
            c3223k.m5610h(AbstractC3222j.f11618w, new C3213a(null, c0981t));
            c3223k.m5610h(AbstractC3222j.f11620y, new C3213a(null, new C0981t(1, c0966e, c10207e)));
        } else {
            C0982u c0982u = new C0982u(0, c0966e, c10207e);
            InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
            c3223k.m5610h(AbstractC3222j.f11619x, new C3213a(null, c0982u));
            c3223k.m5610h(AbstractC3222j.f11621z, new C3213a(null, new C0982u(1, c0966e, c10207e)));
        }
        return C0900B.f3255a;
    }
}
