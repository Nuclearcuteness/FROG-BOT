package p150R4;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p295i0.InterfaceC7738q;

/* renamed from: R4.b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3865b2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14061m;

    /* renamed from: n */
    public final /* synthetic */ String f14062n;

    /* renamed from: o */
    public final /* synthetic */ List f14063o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f14064p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f14065q;

    public /* synthetic */ C3865b2(String str, List list, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14061m = i9;
        this.f14062n = str;
        this.f14063o = list;
        this.f14064p = interfaceC5042c;
        this.f14065q = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14061m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c = this.f14064p;
                InterfaceC7738q interfaceC7738q = this.f14065q;
                AbstractC3780G1.m6990F(this.f14062n, this.f14063o, interfaceC5042c, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(3073);
                InterfaceC5042c interfaceC5042c2 = this.f14064p;
                InterfaceC7738q interfaceC7738q2 = this.f14065q;
                AbstractC5852a.m9671j(this.f14062n, this.f14063o, interfaceC5042c2, interfaceC7738q2, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
