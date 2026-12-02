package p248c5;

import com.anilili.data.model.DiscoverOptions;
import java.util.Map;
import p041E6.C0900B;
import p141Q4.C3699w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p202X4.InterfaceC5662h;
import p264e5.AbstractC7027x0;
import p264e5.C6961I0;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p420w4.AbstractC11802e0;
import p420w4.EnumC11818m0;

/* renamed from: c5.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6548m implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f26456m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f26457n;

    /* renamed from: o */
    public final /* synthetic */ Object f26458o;

    /* renamed from: p */
    public final /* synthetic */ boolean f26459p;

    /* renamed from: q */
    public final /* synthetic */ Object f26460q;

    /* renamed from: r */
    public final /* synthetic */ Object f26461r;

    /* renamed from: s */
    public final /* synthetic */ Object f26462s;

    /* renamed from: t */
    public final /* synthetic */ Object f26463t;

    public /* synthetic */ C6548m(C6542g c6542g, C6535S c6535s, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, boolean z8, Map map, InterfaceC7738q interfaceC7738q, int i8) {
        this.f26460q = c6542g;
        this.f26461r = c6535s;
        this.f26457n = interfaceC5040a;
        this.f26458o = interfaceC5042c;
        this.f26459p = z8;
        this.f26462s = map;
        this.f26463t = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f26456m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                Map map = (Map) this.f26462s;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f26463t;
                AbstractC6526I.m11458c((C6542g) this.f26460q, (C6535S) this.f26461r, this.f26457n, (InterfaceC5042c) this.f26458o, this.f26459p, map, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(3457);
                C6961I0 c6961i0 = (C6961I0) this.f26460q;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f26458o;
                boolean z8 = this.f26459p;
                AbstractC7027x0.m12299j(c6961i0, (DiscoverOptions) this.f26461r, this.f26457n, (InterfaceC5040a) this.f26462s, (C3699w) this.f26463t, interfaceC5042c, z8, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                EnumC11818m0 enumC11818m0 = (EnumC11818m0) this.f26460q;
                C3699w c3699w = (C3699w) this.f26462s;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f26463t;
                AbstractC11802e0.m19021f(enumC11818m0, (String) this.f26461r, this.f26459p, this.f26457n, (C10257p) this.f26458o, c3699w, interfaceC5040a, (C5155q) obj, m8587h03);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(1);
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f26462s;
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) this.f26463t;
                AbstractC11802e0.m19019d(this.f26459p, (InterfaceC5042c) this.f26458o, (String) this.f26460q, this.f26457n, (InterfaceC5662h) this.f26461r, interfaceC5040a2, interfaceC5040a3, (C5155q) obj, m8587h04);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C6548m(C6961I0 c6961i0, DiscoverOptions discoverOptions, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C3699w c3699w, InterfaceC5042c interfaceC5042c, boolean z8, int i8) {
        this.f26460q = c6961i0;
        this.f26461r = discoverOptions;
        this.f26457n = interfaceC5040a;
        this.f26462s = interfaceC5040a2;
        this.f26463t = c3699w;
        this.f26458o = interfaceC5042c;
        this.f26459p = z8;
    }

    public /* synthetic */ C6548m(EnumC11818m0 enumC11818m0, String str, boolean z8, InterfaceC5040a interfaceC5040a, C10257p c10257p, C3699w c3699w, InterfaceC5040a interfaceC5040a2, int i8) {
        this.f26460q = enumC11818m0;
        this.f26461r = str;
        this.f26459p = z8;
        this.f26457n = interfaceC5040a;
        this.f26458o = c10257p;
        this.f26462s = c3699w;
        this.f26463t = interfaceC5040a2;
    }

    public /* synthetic */ C6548m(boolean z8, InterfaceC5042c interfaceC5042c, String str, InterfaceC5040a interfaceC5040a, InterfaceC5662h interfaceC5662h, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, int i8) {
        this.f26459p = z8;
        this.f26458o = interfaceC5042c;
        this.f26460q = str;
        this.f26457n = interfaceC5040a;
        this.f26461r = interfaceC5662h;
        this.f26462s = interfaceC5040a2;
        this.f26463t = interfaceC5040a3;
    }
}
