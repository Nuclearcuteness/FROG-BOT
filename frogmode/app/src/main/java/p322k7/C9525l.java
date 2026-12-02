package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p331l7.C10093y;

/* renamed from: k7.l */
/* loaded from: classes.dex */
public final class C9525l extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40130q;

    /* renamed from: r */
    public final /* synthetic */ C9536s f40131r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9525l(C9536s c9536s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40131r = c9536s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9525l) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9525l(this.f40131r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40130q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f40130q = 1;
            Object mo5838b = this.f40131r.mo5838b(C10093y.f43253m, this);
            if (mo5838b != enumC2975a) {
                mo5838b = c0900b;
            }
            if (mo5838b == enumC2975a) {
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
