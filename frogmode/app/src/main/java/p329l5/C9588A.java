package p329l5;

import p015B6.C0374l;
import p041E6.C0900B;
import p043F.C0966e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p210Y3.C5755l;
import p293h7.InterfaceC7631D;

/* renamed from: l5.A */
/* loaded from: classes3.dex */
public final class C9588A extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40410q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40411r;

    /* renamed from: s */
    public final /* synthetic */ C0966e f40412s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40413t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40414u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40415v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f40416w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f40417x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9588A(InterfaceC5122Z interfaceC5122Z, C0966e c0966e, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0, C5130d0 c5130d02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40411r = interfaceC5122Z;
        this.f40412s = c0966e;
        this.f40413t = interfaceC5122Z2;
        this.f40414u = interfaceC5122Z3;
        this.f40415v = interfaceC5122Z4;
        this.f40416w = c5130d0;
        this.f40417x = c5130d02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9588A) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9588A(this.f40411r, this.f40412s, this.f40413t, this.f40414u, this.f40415v, this.f40416w, this.f40417x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40410q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        if (((String) this.f40411r.getValue()) == null) {
            C5755l m8581e0 = AbstractC5157r.m8581e0(new C0374l(24, this.f40412s));
            C10050z c10050z = new C10050z(this.f40413t, this.f40414u, this.f40415v, this.f40416w, this.f40417x);
            this.f40410q = 1;
            if (m8581e0.mo5838b(c10050z, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
