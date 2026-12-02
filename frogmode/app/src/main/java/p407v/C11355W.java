package p407v;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: v.W */
/* loaded from: classes3.dex */
public final class C11355W extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f48165q;

    /* renamed from: r */
    public final /* synthetic */ C11362b0 f48166r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11355W(C11362b0 c11362b0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f48166r = c11362b0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11355W) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11355W(this.f48166r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f48165q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f48165q = 1;
            if (C11362b0.m18556k(this.f48166r, this) == enumC2975a) {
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
