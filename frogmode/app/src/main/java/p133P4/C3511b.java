package p133P4;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p193W4.AbstractC5343e2;

/* renamed from: P4.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3511b implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f12768m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f12769n;

    /* renamed from: o */
    public final /* synthetic */ String f12770o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f12771p;

    public /* synthetic */ C3511b(InterfaceC5040a interfaceC5040a, String str, InterfaceC5042c interfaceC5042c, int i8) {
        this.f12769n = interfaceC5040a;
        this.f12770o = str;
        this.f12771p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f12768m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3487a.m6326d(AbstractC5157r.m8587h0(1), this.f12769n, this.f12771p, c5155q, this.f12770o);
                break;
            default:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                String str = this.f12770o;
                AbstractC5343e2.m8827l(m8587h0, this.f12769n, this.f12771p, c5155q, str);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3511b(String str, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8) {
        this.f12770o = str;
        this.f12771p = interfaceC5042c;
        this.f12769n = interfaceC5040a;
    }
}
