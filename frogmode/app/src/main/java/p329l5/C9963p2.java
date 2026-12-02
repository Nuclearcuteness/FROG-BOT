package p329l5;

import java.util.ArrayList;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p320k5.EnumC9062H4;
import p408v0.C11428g;

/* renamed from: l5.p2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9963p2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42617m = 0;

    /* renamed from: n */
    public final /* synthetic */ EnumC9062H4 f42618n;

    /* renamed from: o */
    public final /* synthetic */ Object f42619o;

    /* renamed from: p */
    public final /* synthetic */ Object f42620p;

    public /* synthetic */ C9963p2(ArrayList arrayList, EnumC9062H4 enumC9062H4, InterfaceC5042c interfaceC5042c, int i8) {
        this.f42619o = arrayList;
        this.f42618n = enumC9062H4;
        this.f42620p = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f42617m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC9761T2.m15927p((ArrayList) this.f42619o, this.f42618n, (InterfaceC5042c) this.f42620p, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC9910j3.m16016a(this.f42618n, (C11428g) this.f42619o, (InterfaceC7738q) this.f42620p, c5155q, m8587h0);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9963p2(EnumC9062H4 enumC9062H4, C11428g c11428g, InterfaceC7738q interfaceC7738q, int i8) {
        this.f42618n = enumC9062H4;
        this.f42619o = c11428g;
        this.f42620p = interfaceC7738q;
    }
}
