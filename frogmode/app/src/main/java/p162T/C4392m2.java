package p162T;

import p008B.InterfaceC0192F0;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;

/* renamed from: T.m2 */
/* loaded from: classes3.dex */
public final class C4392m2 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16918n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f16919o;

    /* renamed from: p */
    public final /* synthetic */ C6928a f16920p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f16921q;

    /* renamed from: r */
    public final /* synthetic */ C6928a f16922r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC0192F0 f16923s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f16924t;

    /* renamed from: u */
    public final /* synthetic */ int f16925u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4392m2(int i8, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C6928a c6928a4, InterfaceC0192F0 interfaceC0192F0, C6928a c6928a5, int i9) {
        super(2);
        this.f16918n = i8;
        this.f16919o = c6928a;
        this.f16920p = c6928a2;
        this.f16921q = c6928a3;
        this.f16922r = c6928a4;
        this.f16923s = interfaceC0192F0;
        this.f16924t = c6928a5;
        this.f16925u = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f16925u | 1);
        C6928a c6928a = this.f16920p;
        C6928a c6928a2 = this.f16921q;
        C6928a c6928a3 = this.f16922r;
        AbstractC4397n2.m7497b(this.f16918n, this.f16919o, c6928a, c6928a2, c6928a3, this.f16923s, this.f16924t, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
