package p184V4;

import p017C.C0393F;
import p017C.C0396I;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p415w.EnumC11677k0;

/* renamed from: V4.A */
/* loaded from: classes3.dex */
public final class C4899A extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19608q;

    /* renamed from: r */
    public final /* synthetic */ C4902B f19609r;

    /* renamed from: s */
    public final /* synthetic */ int f19610s;

    /* renamed from: t */
    public final /* synthetic */ int f19611t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4899A(C4902B c4902b, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19609r = c4902b;
        this.f19610s = i8;
        this.f19611t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4899A) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4899A(this.f19609r, this.f19610s, this.f19611t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19608q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0396I c0396i = this.f19609r.f19620a;
            this.f19608q = 1;
            c0396i.getClass();
            Object mo961c = c0396i.mo961c(EnumC11677k0.f49443m, new C0393F(c0396i, this.f19610s, this.f19611t, null), this);
            if (mo961c != enumC2975a) {
                mo961c = c0900b;
            }
            if (mo961c == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return c0900b;
    }
}
