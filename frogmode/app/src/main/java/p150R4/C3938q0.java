package p150R4;

import java.util.List;
import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: R4.q0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3938q0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14409m = 2;

    /* renamed from: n */
    public final /* synthetic */ int f14410n;

    /* renamed from: o */
    public final /* synthetic */ int f14411o;

    /* renamed from: p */
    public final /* synthetic */ Object f14412p;

    /* renamed from: q */
    public final /* synthetic */ Object f14413q;

    public /* synthetic */ C3938q0(int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i10) {
        this.f14410n = i8;
        this.f14411o = i9;
        this.f14413q = interfaceC5042c;
        this.f14412p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14409m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14410n | 1);
                String str = (String) this.f14413q;
                int i8 = this.f14411o;
                AbstractC3771E0.m6978a((InterfaceC5040a) this.f14412p, str, (C5155q) obj, m8587h0, i8);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14411o | 1);
                AbstractC3489c.m6453d((List) this.f14412p, this.f14410n, (InterfaceC5042c) this.f14413q, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f14413q;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14412p;
                AbstractC1957d.m4066a(this.f14410n, this.f14411o, interfaceC5042c, interfaceC5040a, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3938q0(InterfaceC5040a interfaceC5040a, String str, int i8, int i9) {
        this.f14412p = interfaceC5040a;
        this.f14413q = str;
        this.f14410n = i8;
        this.f14411o = i9;
    }

    public /* synthetic */ C3938q0(List list, int i8, InterfaceC5042c interfaceC5042c, int i9) {
        this.f14412p = list;
        this.f14410n = i8;
        this.f14413q = interfaceC5042c;
        this.f14411o = i9;
    }
}
