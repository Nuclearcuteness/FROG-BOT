package androidx.lifecycle;

import p041E6.C0900B;
import p111M6.AbstractC3103i;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p375q7.C10725c;

/* renamed from: androidx.lifecycle.J */
/* loaded from: classes3.dex */
public final class C6187J implements InterfaceC6228u {

    /* renamed from: m */
    public final /* synthetic */ EnumC6222o f24802m;

    /* renamed from: n */
    public final /* synthetic */ C5457x f24803n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7631D f24804o;

    /* renamed from: p */
    public final /* synthetic */ EnumC6222o f24805p;

    /* renamed from: q */
    public final /* synthetic */ C7691l f24806q;

    /* renamed from: r */
    public final /* synthetic */ C10725c f24807r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC3103i f24808s;

    /* JADX WARN: Multi-variable type inference failed */
    public C6187J(EnumC6222o enumC6222o, C5457x c5457x, InterfaceC7631D interfaceC7631D, EnumC6222o enumC6222o2, C7691l c7691l, C10725c c10725c, InterfaceC5044e interfaceC5044e) {
        this.f24802m = enumC6222o;
        this.f24803n = c5457x;
        this.f24804o = interfaceC7631D;
        this.f24805p = enumC6222o2;
        this.f24806q = c7691l;
        this.f24807r = c10725c;
        this.f24808s = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [M6.i, V6.e] */
    @Override // androidx.lifecycle.InterfaceC6228u
    /* renamed from: i */
    public final void mo368i(InterfaceC6230w interfaceC6230w, EnumC6222o enumC6222o) {
        C5457x c5457x = this.f24803n;
        if (enumC6222o == this.f24802m) {
            c5457x.f22113m = AbstractC7635F.m13243x(this.f24804o, null, null, new C6186I(this.f24807r, this.f24808s, null), 3);
            return;
        }
        if (enumC6222o == this.f24805p) {
            InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) c5457x.f22113m;
            if (interfaceC7692l0 != null) {
                interfaceC7692l0.mo13203c(null);
            }
            c5457x.f22113m = null;
        }
        if (enumC6222o == EnumC6222o.ON_DESTROY) {
            this.f24806q.mo623k(C0900B.f3255a);
        }
    }
}
