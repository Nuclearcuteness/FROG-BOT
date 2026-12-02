package p159S4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.C3403k;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p322k7.InterfaceC9519i;

/* renamed from: S4.b1 */
/* loaded from: classes3.dex */
public final class C4135b1 extends AbstractC3103i implements InterfaceC5045f {

    /* renamed from: q */
    public int f15300q;

    /* renamed from: r */
    public /* synthetic */ InterfaceC9519i f15301r;

    /* renamed from: s */
    public /* synthetic */ Throwable f15302s;

    /* renamed from: t */
    public final /* synthetic */ int f15303t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4135b1(int i8, InterfaceC2717d interfaceC2717d) {
        super(3, interfaceC2717d);
        this.f15303t = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C4135b1 c4135b1 = new C4135b1(this.f15303t, (InterfaceC2717d) obj3);
        c4135b1.f15301r = (InterfaceC9519i) obj;
        c4135b1.f15302s = (Throwable) obj2;
        return c4135b1.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15300q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC9519i interfaceC9519i = this.f15301r;
            Throwable th = this.f15302s;
            C3057n0.f11008a.m5419t("Download quality check failed id=" + this.f15303t, th);
            C3403k c3403k = C3403k.f12299a;
            this.f15301r = null;
            this.f15300q = 1;
            if (interfaceC9519i.mo2j(c3403k, this) == enumC2975a) {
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
