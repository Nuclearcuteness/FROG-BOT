package p424x;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;

/* renamed from: x.m */
/* loaded from: classes3.dex */
public final class C11882m extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ String f50218n;

    /* renamed from: o */
    public final /* synthetic */ boolean f50219o;

    /* renamed from: p */
    public final /* synthetic */ C11870a f50220p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC5445l f50221q;

    /* renamed from: r */
    public final /* synthetic */ int f50222r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11882m(String str, boolean z8, C11870a c11870a, InterfaceC5040a interfaceC5040a, int i8) {
        super(2);
        this.f50218n = str;
        this.f50219o = z8;
        this.f50220p = c11870a;
        this.f50221q = (AbstractC5445l) interfaceC5040a;
        this.f50222r = i8;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f50222r | 1);
        ?? r3 = this.f50221q;
        boolean z8 = this.f50219o;
        C11870a c11870a = this.f50220p;
        AbstractC11883n.m19062b(this.f50218n, z8, c11870a, r3, (C5155q) obj, m8587h0);
        return C0900B.f3255a;
    }
}
