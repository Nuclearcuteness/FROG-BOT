package p112N;

import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1614j1;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p295i0.InterfaceC7738q;

/* renamed from: N.c */
/* loaded from: classes3.dex */
public final class C3129c extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC1614j1 f11207n;

    /* renamed from: o */
    public final /* synthetic */ long f11208o;

    /* renamed from: p */
    public final /* synthetic */ boolean f11209p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f11210q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC3138l f11211r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3129c(InterfaceC1614j1 interfaceC1614j1, long j8, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC3138l interfaceC3138l) {
        super(2);
        this.f11207n = interfaceC1614j1;
        this.f11208o = j8;
        this.f11209p = z8;
        this.f11210q = interfaceC7738q;
        this.f11211r = interfaceC3138l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5157r.m8572a(AbstractC1652w0.f5737q.mo8381a(this.f11207n), AbstractC6929b.m12224b(-1426434671, new C3128b(this.f11208o, this.f11209p, this.f11210q, this.f11211r), c5155q), c5155q, 56);
        }
        return C0900B.f3255a;
    }
}
