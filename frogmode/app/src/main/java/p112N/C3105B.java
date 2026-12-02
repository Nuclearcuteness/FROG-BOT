package p112N;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p333m0.AbstractC10102f;
import p350o0.C10333c;
import p407v.C11387o;

/* renamed from: N.B */
/* loaded from: classes3.dex */
public final class C3105B extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C3105B f11121o = new C3105B(1, 0);

    /* renamed from: p */
    public static final C3105B f11122p = new C3105B(1, 1);

    /* renamed from: q */
    public static final C3105B f11123q = new C3105B(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f11124n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3105B(int i8, int i9) {
        super(i8);
        this.f11124n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11124n) {
            case 0:
                long j8 = ((C10333c) obj).f44133a;
                return AbstractC10102f.m16064l0(j8) ? new C11387o(C10333c.m16533f(j8), C10333c.m16534g(j8)) : AbstractC3109F.f11134a;
            case 1:
                C11387o c11387o = (C11387o) obj;
                return new C10333c(AbstractC10102f.m16042I(c11387o.f48318a, c11387o.f48319b));
            default:
                return C0900B.f3255a;
        }
    }
}
