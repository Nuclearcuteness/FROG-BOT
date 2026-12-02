package p329l5;

import p026D.C0488K;
import p041E6.C0900B;
import p078J.C1879r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p264e5.C6944A;
import p293h7.InterfaceC7631D;

/* renamed from: l5.I */
/* loaded from: classes3.dex */
public final class C9660I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40767q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40768r;

    /* renamed from: s */
    public final /* synthetic */ C0488K f40769s;

    /* renamed from: t */
    public final /* synthetic */ int f40770t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40771u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40772v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f40773w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f40774x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9660I(InterfaceC5122Z interfaceC5122Z, C0488K c0488k, int i8, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40768r = interfaceC5122Z;
        this.f40769s = c0488k;
        this.f40770t = i8;
        this.f40771u = interfaceC5122Z2;
        this.f40772v = interfaceC5122Z3;
        this.f40773w = c5130d0;
        this.f40774x = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9660I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9660I(this.f40768r, this.f40769s, this.f40770t, this.f40771u, this.f40772v, this.f40773w, this.f40774x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40767q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        if (((String) this.f40768r.getValue()) == null) {
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C6944A(this.f40769s, this.f40770t, 1));
            C1879r c1879r = new C1879r(this.f40771u, this.f40772v, this.f40773w, this.f40774x, 4);
            this.f40767q = 1;
            if (m8581e0.mo5838b(c1879r, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
