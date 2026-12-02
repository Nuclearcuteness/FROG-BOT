package p159S4;

import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p141Q4.C3702z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5927D0;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: S4.D */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4064D implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14882m;

    /* renamed from: n */
    public final /* synthetic */ int f14883n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f14884o;

    /* renamed from: p */
    public final /* synthetic */ Object f14885p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC0906e f14886q;

    /* renamed from: r */
    public final /* synthetic */ Object f14887r;

    /* renamed from: s */
    public final /* synthetic */ Object f14888s;

    /* renamed from: t */
    public final /* synthetic */ String f14889t;

    /* renamed from: u */
    public final /* synthetic */ Object f14890u;

    /* renamed from: v */
    public final /* synthetic */ Object f14891v;

    public /* synthetic */ C4064D(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5046g interfaceC5046g, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, String str, C3702z c3702z, C4077H0 c4077h0, int i9, int i10) {
        this.f14882m = i10;
        this.f14883n = i8;
        this.f14884o = interfaceC5040a;
        this.f14885p = interfaceC5046g;
        this.f14886q = interfaceC5042c;
        this.f14887r = interfaceC5042c2;
        this.f14888s = interfaceC5042c3;
        this.f14889t = str;
        this.f14890u = c3702z;
        this.f14891v = c4077h0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14882m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC4167m0.m7350g(this.f14883n, this.f14884o, (InterfaceC5046g) this.f14885p, (InterfaceC5042c) this.f14886q, (InterfaceC5042c) this.f14887r, (InterfaceC5042c) this.f14888s, this.f14889t, (C3702z) this.f14890u, (C4077H0) this.f14891v, c5155q, m8587h0);
                break;
            case 1:
                int m8587h02 = AbstractC5157r.m8587h0(1);
                AbstractC4167m0.m7350g(this.f14883n, this.f14884o, (InterfaceC5046g) this.f14885p, (InterfaceC5042c) this.f14886q, (InterfaceC5042c) this.f14887r, (InterfaceC5042c) this.f14888s, this.f14889t, (C3702z) this.f14890u, (C4077H0) this.f14891v, c5155q, m8587h02);
                break;
            default:
                int m8587h03 = AbstractC5157r.m8587h0(this.f14883n | 1);
                AbstractC5927D0.m9798E(this.f14889t, (String) this.f14885p, this.f14884o, (InterfaceC5040a) this.f14886q, (String) this.f14887r, (String) this.f14888s, (InterfaceC7738q) this.f14890u, (C6928a) this.f14891v, c5155q, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4064D(String str, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, String str3, String str4, InterfaceC7738q interfaceC7738q, C6928a c6928a, int i8) {
        this.f14882m = 2;
        this.f14889t = str;
        this.f14885p = str2;
        this.f14884o = interfaceC5040a;
        this.f14886q = interfaceC5040a2;
        this.f14887r = str3;
        this.f14888s = str4;
        this.f14890u = interfaceC7738q;
        this.f14891v = c6928a;
        this.f14883n = i8;
    }
}
