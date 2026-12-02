package p091K4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.J0 */
/* loaded from: classes3.dex */
public final class C2120J0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7680q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7681r;

    /* renamed from: s */
    public final /* synthetic */ int f7682s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2120J0(C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7681r = c2379c1;
        this.f7682s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2120J0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2120J0(this.f7681r, this.f7682s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7680q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f7680q = 1;
            obj = C2379c1.m4509d(this.f7681r, this.f7682s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2443g9 c2443g9 = (C2443g9) obj;
        if (c2443g9 != null) {
            return new Integer(c2443g9.f8852c);
        }
        return null;
    }
}
