package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p244c1.AbstractC6456k;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;

/* renamed from: i5.g6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8107g6 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f34349m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f34350n;

    /* renamed from: o */
    public final /* synthetic */ boolean f34351o;

    /* renamed from: p */
    public final /* synthetic */ boolean f34352p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f34353q;

    /* renamed from: r */
    public final /* synthetic */ int f34354r;

    /* renamed from: s */
    public final /* synthetic */ int f34355s;

    /* renamed from: t */
    public final /* synthetic */ Object f34356t;

    /* renamed from: u */
    public final /* synthetic */ Object f34357u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5044e f34358v;

    public /* synthetic */ C8107g6(String str, boolean z8, boolean z9, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, InterfaceC5044e interfaceC5044e, int i8, int i9) {
        this.f34350n = str;
        this.f34351o = z8;
        this.f34352p = z9;
        this.f34353q = interfaceC5042c;
        this.f34356t = interfaceC5040a;
        this.f34357u = interfaceC7738q;
        this.f34358v = interfaceC5044e;
        this.f34354r = i8;
        this.f34355s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f34349m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f34354r | 1);
                InterfaceC5044e interfaceC5044e = this.f34358v;
                AbstractC8197p6.m13778a(this.f34350n, this.f34351o, this.f34352p, this.f34353q, (InterfaceC5040a) this.f34356t, (InterfaceC7738q) this.f34357u, interfaceC5044e, (C5155q) obj, m8587h0, this.f34355s);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f34354r | 1);
                C6928a c6928a = (C6928a) this.f34358v;
                AbstractC6456k.m11122d((C9132P2) this.f34356t, (Boolean) this.f34357u, this.f34350n, this.f34351o, this.f34352p, this.f34353q, c6928a, (C5155q) obj, m8587h02, this.f34355s);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C8107g6(C9132P2 c9132p2, Boolean bool, String str, boolean z8, boolean z9, InterfaceC5042c interfaceC5042c, C6928a c6928a, int i8, int i9) {
        this.f34356t = c9132p2;
        this.f34357u = bool;
        this.f34350n = str;
        this.f34351o = z8;
        this.f34352p = z9;
        this.f34353q = interfaceC5042c;
        this.f34358v = c6928a;
        this.f34354r = i8;
        this.f34355s = i9;
    }
}
