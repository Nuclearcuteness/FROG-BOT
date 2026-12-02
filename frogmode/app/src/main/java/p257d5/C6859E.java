package p257d5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p322k7.C9528m0;
import p437y4.C12221l1;

/* renamed from: d5.E */
/* loaded from: classes3.dex */
public final class C6859E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27445q;

    /* renamed from: r */
    public final /* synthetic */ C6862H f27446r;

    /* renamed from: s */
    public final /* synthetic */ LocalDate f27447s;

    /* renamed from: t */
    public final /* synthetic */ boolean f27448t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6859E(C6862H c6862h, LocalDate localDate, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27446r = c6862h;
        this.f27447s = localDate;
        this.f27448t = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6859E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6859E(this.f27446r, this.f27447s, this.f27448t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f27445q;
        C0900B c0900b = C0900B.f3255a;
        LocalDate localDate = this.f27447s;
        C6862H c6862h = this.f27446r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = c6862h.f27458b;
                boolean z8 = this.f27448t;
                this.f27445q = 1;
                obj = c12221l1.m19416U(localDate, z8, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            List list = (List) obj;
            if (list != null && AbstractC5444k.m9023c(c6862h.m12182e(), localDate)) {
                C9528m0 c9528m0 = c6862h.f27459c;
                C3531v c3531v = new C3531v(list);
                c9528m0.getClass();
                c9528m0.m15773k(null, c3531v);
                return c0900b;
            }
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            C3057n0.f11008a.m5419t("Live check for today unavailable, keeping published day", e3);
        }
        return c0900b;
    }
}
