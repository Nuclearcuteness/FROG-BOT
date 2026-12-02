package p150R4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p302i7.AbstractC8384f;
import p342n0.C10257p;

/* renamed from: R4.I2 */
/* loaded from: classes3.dex */
public final class C3789I2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f13723q;

    /* renamed from: r */
    public /* synthetic */ Object f13724r;

    /* renamed from: s */
    public final /* synthetic */ C10257p f13725s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3789I2(C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f13725s = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3789I2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3789I2 c3789i2 = new C3789I2(this.f13725s, interfaceC2717d);
        c3789i2.f13724r = obj;
        return c3789i2;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f13723q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f13724r = (InterfaceC7631D) this.f13724r;
            this.f13723q = 1;
            if (AbstractC8384f.m14014c(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        try {
            this.f13725s.m16366b();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        return C0900B.f3255a;
    }
}
