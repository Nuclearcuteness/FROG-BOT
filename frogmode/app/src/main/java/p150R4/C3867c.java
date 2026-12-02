package p150R4;

import p015B6.C0377o;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5944M;
import p264e5.AbstractC7027x0;
import p295i0.InterfaceC7738q;
import p408v0.C11428g;

/* renamed from: R4.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3867c implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14077m = 2;

    /* renamed from: n */
    public final /* synthetic */ String f14078n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f14079o;

    /* renamed from: p */
    public final /* synthetic */ int f14080p;

    /* renamed from: q */
    public final /* synthetic */ Object f14081q;

    /* renamed from: r */
    public final /* synthetic */ Object f14082r;

    /* renamed from: s */
    public final /* synthetic */ Object f14083s;

    public /* synthetic */ C3867c(String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14078n = str;
        this.f14079o = interfaceC5040a;
        this.f14081q = interfaceC5040a2;
        this.f14083s = interfaceC5040a3;
        this.f14082r = interfaceC7738q;
        this.f14080p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14077m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                C11428g c11428g = (C11428g) this.f14081q;
                C0377o c0377o = (C0377o) this.f14083s;
                AbstractC3902j.m7091c(c11428g, this.f14078n, this.f14079o, (InterfaceC7738q) this.f14082r, c0377o, (C5155q) obj, m8587h0, this.f14080p);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14080p | 1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f14083s;
                InterfaceC5040a interfaceC5040a = this.f14079o;
                AbstractC5944M.m9842c(this.f14078n, (InterfaceC5042c) this.f14081q, (InterfaceC5042c) this.f14082r, interfaceC5042c, interfaceC5040a, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14080p | 1);
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f14083s;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f14082r;
                AbstractC7027x0.m12300k(this.f14078n, this.f14079o, (InterfaceC5040a) this.f14081q, interfaceC5040a2, interfaceC7738q, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3867c(String str, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5040a interfaceC5040a, int i8) {
        this.f14078n = str;
        this.f14081q = interfaceC5042c;
        this.f14082r = interfaceC5042c2;
        this.f14083s = interfaceC5042c3;
        this.f14079o = interfaceC5040a;
        this.f14080p = i8;
    }

    public /* synthetic */ C3867c(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C0377o c0377o, int i8, int i9) {
        this.f14081q = c11428g;
        this.f14078n = str;
        this.f14079o = interfaceC5040a;
        this.f14082r = interfaceC7738q;
        this.f14083s = c0377o;
        this.f14080p = i9;
    }
}
