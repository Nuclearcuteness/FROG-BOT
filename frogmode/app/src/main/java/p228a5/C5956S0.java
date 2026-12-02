package p228a5;

import java.util.List;
import p041E6.C0900B;
import p100L4.EnumC2950x;
import p133P4.InterfaceC3532w;
import p141Q4.C3699w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p420w4.AbstractC11802e0;

/* renamed from: a5.S0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5956S0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23579m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f23580n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f23581o;

    /* renamed from: p */
    public final /* synthetic */ Object f23582p;

    /* renamed from: q */
    public final /* synthetic */ Object f23583q;

    /* renamed from: r */
    public final /* synthetic */ Object f23584r;

    /* renamed from: s */
    public final /* synthetic */ Object f23585s;

    /* renamed from: t */
    public final /* synthetic */ Object f23586t;

    public /* synthetic */ C5956S0(InterfaceC3532w interfaceC3532w, List list, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, int i8) {
        this.f23582p = interfaceC3532w;
        this.f23583q = list;
        this.f23580n = interfaceC5042c;
        this.f23584r = interfaceC5042c2;
        this.f23581o = interfaceC5040a;
        this.f23585s = interfaceC5040a2;
        this.f23586t = interfaceC5040a3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f23579m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1572865);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f23585s;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f23586t;
                AbstractC5852a.m9677p((InterfaceC3532w) this.f23582p, (List) this.f23583q, this.f23580n, (InterfaceC5042c) this.f23584r, this.f23581o, interfaceC5040a, interfaceC5040a2, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1597441);
                C3699w c3699w = (C3699w) this.f23585s;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f23586t;
                AbstractC11802e0.m19017b((String) this.f23582p, (EnumC2950x) this.f23583q, this.f23580n, this.f23581o, (C10257p) this.f23584r, c3699w, interfaceC7738q, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5956S0(String str, EnumC2950x enumC2950x, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C10257p c10257p, C3699w c3699w, InterfaceC7738q interfaceC7738q, int i8) {
        this.f23582p = str;
        this.f23583q = enumC2950x;
        this.f23580n = interfaceC5042c;
        this.f23581o = interfaceC5040a;
        this.f23584r = c10257p;
        this.f23585s = c3699w;
        this.f23586t = interfaceC7738q;
    }
}
