package p264e5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: e5.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7020u implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28301m = 1;

    /* renamed from: n */
    public final /* synthetic */ String f28302n;

    /* renamed from: o */
    public final /* synthetic */ String f28303o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f28304p;

    /* renamed from: q */
    public final /* synthetic */ List f28305q;

    public /* synthetic */ C7020u(String str, String str2, InterfaceC5042c interfaceC5042c, List list, int i8) {
        this.f28302n = str;
        this.f28303o = str2;
        this.f28304p = interfaceC5042c;
        this.f28305q = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28301m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(7);
                String str = this.f28302n;
                String str2 = this.f28303o;
                AbstractC7027x0.m12291b(m8587h0, this.f28304p, (C5155q) obj, str, str2, this.f28305q);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                String str3 = this.f28302n;
                AbstractC7027x0.m12295f(m8587h02, this.f28304p, (C5155q) obj, str3, this.f28303o, this.f28305q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7020u(String str, List list, String str2, InterfaceC5042c interfaceC5042c, int i8) {
        this.f28302n = str;
        this.f28305q = list;
        this.f28303o = str2;
        this.f28304p = interfaceC5042c;
    }
}
