package p300i5;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9245b7;
import p320k5.C9285f7;

/* renamed from: i5.p8 */
/* loaded from: classes3.dex */
public final class C8199p8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35060q;

    /* renamed from: r */
    public final /* synthetic */ C9285f7 f35061r;

    /* renamed from: s */
    public final /* synthetic */ C0911j f35062s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8199p8(C9285f7 c9285f7, C0911j c0911j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35061r = c9285f7;
        this.f35062s = c0911j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8199p8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8199p8(this.f35061r, this.f35062s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35060q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0911j c0911j = this.f35062s;
            C9245b7 c9245b7 = (C9245b7) c0911j.f3268m;
            String str = (String) c0911j.f3269n;
            this.f35060q = 1;
            if (this.f35061r.m15445b(c9245b7, str, this) == enumC2975a) {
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
