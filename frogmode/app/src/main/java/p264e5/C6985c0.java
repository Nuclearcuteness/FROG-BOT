package p264e5;

import androidx.compose.foundation.layout.C6077c;
import com.anilili.data.model.DiscoverFilters;
import java.util.List;
import p026D.C0488K;
import p041E6.C0900B;
import p141Q4.C3679c;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p342n0.C10257p;

/* renamed from: e5.c0 */
/* loaded from: classes3.dex */
public final class C6985c0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5040a f28082A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5040a f28083B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5040a f28084C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5042c f28085D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5040a f28086E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5042c f28087F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5042c f28088G;

    /* renamed from: H */
    public final /* synthetic */ boolean f28089H;

    /* renamed from: I */
    public final /* synthetic */ C10257p f28090I;

    /* renamed from: m */
    public final /* synthetic */ C3679c f28091m;

    /* renamed from: n */
    public final /* synthetic */ float f28092n;

    /* renamed from: o */
    public final /* synthetic */ float f28093o;

    /* renamed from: p */
    public final /* synthetic */ C0488K f28094p;

    /* renamed from: q */
    public final /* synthetic */ List f28095q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f28096r;

    /* renamed from: s */
    public final /* synthetic */ float f28097s;

    /* renamed from: t */
    public final /* synthetic */ float f28098t;

    /* renamed from: u */
    public final /* synthetic */ DiscoverFilters f28099u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f28100v;

    /* renamed from: w */
    public final /* synthetic */ C7012q f28101w;

    /* renamed from: x */
    public final /* synthetic */ boolean f28102x;

    /* renamed from: y */
    public final /* synthetic */ int f28103y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5042c f28104z;

    public C6985c0(C3679c c3679c, float f8, float f9, C0488K c0488k, List list, InterfaceC5040a interfaceC5040a, float f10, float f11, DiscoverFilters discoverFilters, InterfaceC5040a interfaceC5040a2, C7012q c7012q, boolean z8, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, InterfaceC5040a interfaceC5040a5, InterfaceC5042c interfaceC5042c2, InterfaceC5040a interfaceC5040a6, InterfaceC5042c interfaceC5042c3, InterfaceC5042c interfaceC5042c4, boolean z9, C10257p c10257p) {
        this.f28091m = c3679c;
        this.f28092n = f8;
        this.f28093o = f9;
        this.f28094p = c0488k;
        this.f28095q = list;
        this.f28096r = interfaceC5040a;
        this.f28097s = f10;
        this.f28098t = f11;
        this.f28099u = discoverFilters;
        this.f28100v = interfaceC5040a2;
        this.f28101w = c7012q;
        this.f28102x = z8;
        this.f28103y = i8;
        this.f28104z = interfaceC5042c;
        this.f28082A = interfaceC5040a3;
        this.f28083B = interfaceC5040a4;
        this.f28084C = interfaceC5040a5;
        this.f28085D = interfaceC5042c2;
        this.f28086E = interfaceC5040a6;
        this.f28087F = interfaceC5042c3;
        this.f28088G = interfaceC5042c4;
        this.f28089H = z9;
        this.f28090I = c10257p;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8;
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float m10204c = c6077c.m10204c();
            C3679c c3679c = this.f28091m;
            float m6840b = m10204c - (c3679c.m6840b() * 2);
            float f8 = this.f28093o;
            int i9 = (int) ((m6840b + f8) / (this.f28092n + f8));
            int i10 = i9 < 1 ? 1 : i9;
            c5155q.m8506Y(5004770);
            C0488K c0488k = this.f28094p;
            boolean m8520g = c5155q.m8520g(c0488k);
            Object m8497O = c5155q.m8497O();
            Object obj4 = C5145l.f20694a;
            if (m8520g || m8497O == obj4) {
                m8497O = AbstractC5157r.m8552G(new C7014r(c0488k, 1));
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) m8497O;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(((Number) interfaceC5113U0.getValue()).intValue());
            List list = this.f28095q;
            Integer valueOf2 = Integer.valueOf(list.size());
            Integer valueOf3 = Integer.valueOf(i10);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(list) | c5155q.m8520g(interfaceC5113U0) | c5155q.m8516e(i10) | c5155q.m8520g(this.f28096r);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj4) {
                m8497O2 = new C6974U(this.f28095q, i10, this.f28096r, interfaceC5113U0, null);
                i8 = i10;
                c5155q.m8525i0(m8497O2);
            } else {
                i8 = i10;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8588i(valueOf, valueOf2, valueOf3, (InterfaceC5044e) m8497O2, c5155q);
            AbstractC4925I1.m8181a(0.0f, AbstractC6929b.m12224b(-1428015400, new C6983b0(c3679c, this.f28092n, this.f28097s, this.f28098t, this.f28093o, this.f28094p, this.f28099u, this.f28100v, this.f28101w, this.f28102x, this.f28103y, this.f28104z, this.f28082A, this.f28083B, this.f28084C, this.f28095q, i8, this.f28085D, this.f28086E, this.f28087F, this.f28088G, this.f28089H, this.f28090I), c5155q), c5155q, 48, 1);
        }
        return C0900B.f3255a;
    }
}
