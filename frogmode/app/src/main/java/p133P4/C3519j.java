package p133P4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p248c5.AbstractC6537b;

/* renamed from: P4.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3519j implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f12787m = 1;

    /* renamed from: n */
    public final /* synthetic */ String f12788n;

    /* renamed from: o */
    public final /* synthetic */ String f12789o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f12790p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f12791q;

    public /* synthetic */ C3519j(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, int i8) {
        this.f12788n = str;
        this.f12789o = str2;
        this.f12790p = interfaceC5040a;
        this.f12791q = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f12787m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                String str = this.f12788n;
                String str2 = this.f12789o;
                InterfaceC5042c interfaceC5042c = this.f12791q;
                AbstractC3524o.m6507c(m8587h0, this.f12790p, interfaceC5042c, (C5155q) obj, str, str2);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC6537b.m11505j(AbstractC5157r.m8587h0(1), this.f12790p, this.f12791q, (C5155q) obj, this.f12788n, this.f12789o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3519j(String str, String str2, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8) {
        this.f12788n = str;
        this.f12789o = str2;
        this.f12791q = interfaceC5042c;
        this.f12790p = interfaceC5040a;
    }
}
