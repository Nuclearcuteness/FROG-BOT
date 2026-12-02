package p300i5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3305N2;
import p125O4.C3285I2;
import p125O4.InterfaceC3297L2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p293h7.AbstractC7635F;

/* renamed from: i5.R3 */
/* loaded from: classes3.dex */
public final class C7963R3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33273q;

    /* renamed from: r */
    public /* synthetic */ Object f33274r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC3297L2 f33275s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7963R3(InterfaceC3297L2 interfaceC3297L2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33275s = interfaceC3297L2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7963R3) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7963R3 c7963r3 = new C7963R3(this.f33275s, interfaceC2717d);
        c7963r3.f33274r = obj;
        return c7963r3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        Long m5863d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33273q;
        InterfaceC3297L2 interfaceC3297L2 = this.f33275s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f33274r;
            c5146l02.setValue(AbstractC3305N2.m5863d(interfaceC3297L2));
            c5146l0 = c5146l02;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5146l0 = (C5146l0) this.f33274r;
            AbstractC4759u.m7881Y(obj);
        }
        while ((interfaceC3297L2 instanceof C3285I2) && (m5863d = AbstractC3305N2.m5863d(interfaceC3297L2)) != null) {
            long longValue = m5863d.longValue();
            c5146l0.setValue(new Long(longValue));
            if (longValue <= 0) {
                break;
            }
            this.f33274r = c5146l0;
            this.f33273q = 1;
            if (AbstractC7635F.m13231l((longValue % 1000) + 1, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return C0900B.f3255a;
    }
}
