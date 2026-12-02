package p320k5;

import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: k5.C */
/* loaded from: classes3.dex */
public final class C9012C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37730q;

    /* renamed from: r */
    public /* synthetic */ Object f37731r;

    /* renamed from: s */
    public final /* synthetic */ C9365o f37732s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9012C(C9365o c9365o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37732s = c9365o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9012C) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9012C c9012c = new C9012C(this.f37732s, interfaceC2717d);
        c9012c.f37731r = obj;
        return c9012c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37730q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C9365o c9365o = this.f37732s;
                C9278f0 c9278f0 = C9278f0.f39110a;
                String str = c9365o.f39503a;
                String str2 = c9365o.f39505c;
                this.f37730q = 1;
                obj = C9278f0.f39110a.m15442l(1, this, "", str, str2);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (List) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return m7903z instanceof C0913l ? C1157z.f3959m : m7903z;
    }
}
