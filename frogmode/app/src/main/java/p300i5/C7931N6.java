package p300i5;

import java.util.List;
import java.util.Set;
import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p320k5.C9186V3;
import p329l5.AbstractC9790W4;

/* renamed from: i5.N6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7931N6 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33096m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f33097n;

    /* renamed from: o */
    public final /* synthetic */ List f33098o;

    /* renamed from: p */
    public final /* synthetic */ Object f33099p;

    /* renamed from: q */
    public final /* synthetic */ Object f33100q;

    /* renamed from: r */
    public final /* synthetic */ Object f33101r;

    /* renamed from: s */
    public final /* synthetic */ Object f33102s;

    /* renamed from: t */
    public final /* synthetic */ Object f33103t;

    /* renamed from: u */
    public final /* synthetic */ Object f33104u;

    /* renamed from: v */
    public final /* synthetic */ Object f33105v;

    /* renamed from: w */
    public final /* synthetic */ Object f33106w;

    /* renamed from: x */
    public final /* synthetic */ Object f33107x;

    /* renamed from: y */
    public final /* synthetic */ Object f33108y;

    public /* synthetic */ C7931N6(C0183B c0183b, C7851F6 c7851f6, List list, Set set, List list2, EnumC8040a enumC8040a, InterfaceC5042c interfaceC5042c, String str, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5040a interfaceC5040a, int i8) {
        this.f33099p = c0183b;
        this.f33100q = c7851f6;
        this.f33098o = list;
        this.f33102s = set;
        this.f33101r = list2;
        this.f33103t = enumC8040a;
        this.f33104u = interfaceC5042c;
        this.f33107x = str;
        this.f33105v = interfaceC5042c2;
        this.f33106w = interfaceC5042c3;
        this.f33108y = interfaceC5040a;
        this.f33097n = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f33096m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f33097n | 1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f33106w;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f33108y;
                AbstractC7985T7.m13659m((C0183B) this.f33099p, (C7851F6) this.f33100q, this.f33098o, (Set) this.f33102s, (List) this.f33101r, (EnumC8040a) this.f33103t, (InterfaceC5042c) this.f33104u, (String) this.f33107x, (InterfaceC5042c) this.f33105v, interfaceC5042c, interfaceC5040a, (C5155q) obj, m8587h0);
                break;
            default:
                ((Long) obj2).getClass();
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                String str = ((C9186V3) this.f33099p).f38675a;
                AbstractC9790W4.m15980e(this.f33098o, (C5130d0) this.f33100q, (C5130d0) this.f33101r, (InterfaceC5122Z) this.f33102s, (InterfaceC5122Z) this.f33103t, (InterfaceC5122Z) this.f33104u, (InterfaceC5122Z) this.f33105v, (InterfaceC5122Z) this.f33106w, (C5130d0) this.f33107x, (InterfaceC5122Z) this.f33108y, "The live feed stalled.", str, this.f33097n, null, true, 0L, 40960);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7931N6(C9186V3 c9186v3, int i8, List list, C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z6) {
        this.f33099p = c9186v3;
        this.f33097n = i8;
        this.f33098o = list;
        this.f33100q = c5130d0;
        this.f33101r = c5130d02;
        this.f33102s = interfaceC5122Z;
        this.f33103t = interfaceC5122Z2;
        this.f33104u = interfaceC5122Z3;
        this.f33105v = interfaceC5122Z4;
        this.f33106w = interfaceC5122Z5;
        this.f33107x = c5130d03;
        this.f33108y = interfaceC5122Z6;
    }
}
