package p112N;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p424x.C11878i;
import p424x.C11881l;

/* renamed from: N.S */
/* loaded from: classes3.dex */
public final class C3121S extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f11188n;

    /* renamed from: o */
    public final /* synthetic */ C11881l f11189o;

    /* renamed from: p */
    public final /* synthetic */ C3117N f11190p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3121S(C11881l c11881l, C3117N c3117n, int i8) {
        super(0);
        this.f11188n = i8;
        this.f11189o = c11881l;
        this.f11190p = c3117n;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f11188n) {
            case 0:
                this.f11190p.m5514d();
                this.f11189o.f50217a.setValue(C11878i.f50215a);
                break;
            case 1:
                this.f11190p.m5513b(false);
                this.f11189o.f50217a.setValue(C11878i.f50215a);
                break;
            case 2:
                this.f11190p.m5522l();
                this.f11189o.f50217a.setValue(C11878i.f50215a);
                break;
            default:
                this.f11190p.m5523m();
                this.f11189o.f50217a.setValue(C11878i.f50215a);
                break;
        }
        return C0900B.f3255a;
    }
}
