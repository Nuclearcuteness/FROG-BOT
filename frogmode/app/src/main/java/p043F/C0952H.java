package p043F;

import p035E.C0666X;
import p041E6.C0900B;
import p042E7.C0932e;
import p062H0.C1351G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5130d0;
import p432y.InterfaceC12023l0;

/* renamed from: F.H */
/* loaded from: classes3.dex */
public final class C0952H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f3430q;

    /* renamed from: r */
    public final /* synthetic */ C0966e f3431r;

    /* renamed from: s */
    public final /* synthetic */ int f3432s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0952H(C0966e c0966e, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3431r = c0966e;
        this.f3432s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0952H) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0952H(this.f3431r, this.f3432s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3430q;
        C0900B c0900b = C0900B.f3255a;
        C0966e c0966e = this.f3431r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f3430q = 1;
            Object m1544i = c0966e.f3464w.m1544i(this);
            if (m1544i != enumC2975a) {
                m1544i = c0900b;
            }
            if (m1544i == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        double d8 = 0.0f;
        if (-0.5d > d8 || d8 > 0.5d) {
            throw new IllegalArgumentException("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5".toString());
        }
        int m2049i = c0966e.m2049i(this.f3432s);
        C0932e c0932e = c0966e.f3444c;
        ((C5130d0) c0932e.f3311c).m8390g(m2049i);
        ((C0666X) c0932e.f3314f).m1536a(m2049i);
        ((C5128c0) c0932e.f3312d).m8387g(0.0f);
        c0932e.f3313e = null;
        C1351G c1351g = (C1351G) c0966e.f3465x.getValue();
        if (c1351g != null) {
            c1351g.m2871k();
        }
        return c0900b;
    }
}
