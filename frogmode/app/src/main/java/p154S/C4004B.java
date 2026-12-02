package p154S;

import p009B0.C0309z;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: S.B */
/* loaded from: classes.dex */
public final class C4004B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f14705q;

    /* renamed from: r */
    public final /* synthetic */ C0309z f14706r;

    /* renamed from: s */
    public final /* synthetic */ float f14707s;

    /* renamed from: t */
    public final /* synthetic */ C11326B0 f14708t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4004B(C0309z c0309z, float f8, C11326B0 c11326b0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14706r = c0309z;
        this.f14707s = f8;
        this.f14708t = c11326b0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4004B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4004B(this.f14706r, this.f14707s, this.f14708t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f14705q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = (C11363c) this.f14706r.f1004c;
            Float f8 = new Float(this.f14707s);
            this.f14705q = 1;
            if (C11363c.m18566c(c11363c, f8, this.f14708t, null, this, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
