package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p415w.C11685o0;
import p415w.EnumC11677k0;

/* renamed from: y.q */
/* loaded from: classes.dex */
public final class C12034q implements InterfaceC11945D0 {

    /* renamed from: a */
    public final AbstractC5445l f50782a;

    /* renamed from: b */
    public final C12032p f50783b = new C12032p(this);

    /* renamed from: c */
    public final C11685o0 f50784c = new C11685o0();

    /* renamed from: d */
    public final C5136g0 f50785d;

    /* renamed from: e */
    public final C5136g0 f50786e;

    /* renamed from: f */
    public final C5136g0 f50787f;

    /* JADX WARN: Multi-variable type inference failed */
    public C12034q(InterfaceC5042c interfaceC5042c) {
        this.f50782a = (AbstractC5445l) interfaceC5042c;
        Boolean bool = Boolean.FALSE;
        C5112U c5112u = C5112U.f20651r;
        this.f50785d = AbstractC5157r.m8564S(bool, c5112u);
        this.f50786e = AbstractC5157r.m8564S(bool, c5112u);
        this.f50787f = AbstractC5157r.m8564S(bool, c5112u);
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: a */
    public final /* synthetic */ boolean mo959a() {
        return true;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: b */
    public final boolean mo960b() {
        return ((Boolean) this.f50785d.getValue()).booleanValue();
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: c */
    public final Object mo961c(EnumC11677k0 enumC11677k0, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object m13230k = AbstractC7635F.m13230k(new C12030o(this, enumC11677k0, interfaceC5044e, null), interfaceC2717d);
        return m13230k == EnumC2975a.f10724m ? m13230k : C0900B.f3255a;
    }

    @Override // p432y.InterfaceC11945D0
    /* renamed from: d */
    public final /* synthetic */ boolean mo962d() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [V6.c, W6.l] */
    @Override // p432y.InterfaceC11945D0
    /* renamed from: e */
    public final float mo963e(float f8) {
        return ((Number) this.f50782a.mo350c(Float.valueOf(f8))).floatValue();
    }
}
