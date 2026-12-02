package p273f5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p437y4.C12186a;

/* renamed from: f5.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7242a implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f29430m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f29431n;

    /* renamed from: o */
    public final /* synthetic */ boolean f29432o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f29433p;

    /* renamed from: q */
    public final /* synthetic */ Object f29434q;

    /* renamed from: r */
    public final /* synthetic */ Object f29435r;

    public /* synthetic */ C7242a(C9181U7 c9181u7, C9132P2 c9132p2, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, int i8) {
        this.f29434q = c9181u7;
        this.f29435r = c9132p2;
        this.f29431n = z8;
        this.f29432o = z9;
        this.f29433p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f29430m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                C12186a c12186a = (C12186a) this.f29434q;
                InterfaceC5040a interfaceC5040a = this.f29433p;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f29435r;
                AbstractC6513v.m11409d(c12186a, this.f29431n, this.f29432o, interfaceC5040a, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f29432o;
                InterfaceC5040a interfaceC5040a2 = this.f29433p;
                AbstractC6689e.m11959b((C9181U7) this.f29434q, (C9132P2) this.f29435r, this.f29431n, z8, interfaceC5040a2, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7242a(C12186a c12186a, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8) {
        this.f29434q = c12186a;
        this.f29431n = z8;
        this.f29432o = z9;
        this.f29433p = interfaceC5040a;
        this.f29435r = interfaceC7738q;
    }
}
