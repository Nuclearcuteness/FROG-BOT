package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2941u;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: l5.Q */
/* loaded from: classes3.dex */
public final class C9732Q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ int f41119q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41120r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f41121s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9732Q(int i8, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41119q = i8;
        this.f41120r = interfaceC5122Z;
        this.f41121s = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9732Q c9732q = (C9732Q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9732q.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9732Q(this.f41119q, this.f41120r, this.f41121s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        this.f41121s.m8390g(((EnumC2941u) this.f41120r.getValue()) == EnumC2941u.f10624p ? this.f41119q - 1 : 0);
        return C0900B.f3255a;
    }
}
