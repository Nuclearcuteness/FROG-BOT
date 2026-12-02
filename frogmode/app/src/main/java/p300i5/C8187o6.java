package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.o6 */
/* loaded from: classes3.dex */
public final class C8187o6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f34946q;

    /* renamed from: r */
    public int f34947r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f34948s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34949t;

    /* renamed from: u */
    public final /* synthetic */ C5130d0 f34950u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8187o6(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34948s = interfaceC5042c;
        this.f34949t = interfaceC5122Z;
        this.f34950u = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8187o6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8187o6(this.f34948s, this.f34949t, this.f34950u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34947r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34949t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float f8 = AbstractC8197p6.f35031a;
            Long l8 = (Long) interfaceC5122Z.getValue();
            if (l8 != null) {
                long longValue = l8.longValue();
                this.f34946q = longValue;
                this.f34947r = 1;
                if (AbstractC7635F.m13231l(900L, this) == enumC2975a) {
                    return enumC2975a;
                }
                j8 = longValue;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f34946q;
        AbstractC4759u.m7881Y(obj);
        float f9 = AbstractC8197p6.f35031a;
        Long l9 = (Long) interfaceC5122Z.getValue();
        if (l9 != null && l9.longValue() == j8) {
            InterfaceC5042c interfaceC5042c = this.f34948s;
            if (interfaceC5042c != null) {
                interfaceC5042c.mo350c(new Long(j8));
            }
            interfaceC5122Z.setValue(null);
            AbstractC8197p6.m13781d(this.f34950u, 0);
        }
        return c0900b;
    }
}
