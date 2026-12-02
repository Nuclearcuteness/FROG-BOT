package p008B;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p442z0.AbstractC12295c;

/* renamed from: B.x */
/* loaded from: classes3.dex */
public final class C0264x extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f875n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7725d f876o;

    /* renamed from: p */
    public final /* synthetic */ boolean f877p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f878q;

    /* renamed from: r */
    public final /* synthetic */ int f879r;

    /* renamed from: s */
    public final /* synthetic */ int f880s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0264x(InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d, boolean z8, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f875n = interfaceC7738q;
        this.f876o = interfaceC7725d;
        this.f877p = z8;
        this.f878q = c6928a;
        this.f879r = i8;
        this.f880s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f879r | 1);
        C6928a c6928a = this.f878q;
        InterfaceC7725d interfaceC7725d = this.f876o;
        AbstractC12295c.m19524a(this.f875n, interfaceC7725d, this.f877p, c6928a, (C5155q) obj, m8587h0, this.f880s);
        return C0900B.f3255a;
    }
}
