package p329l5;

import android.content.Context;
import java.math.BigDecimal;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5359i2;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.C9245b7;
import p320k5.C9285f7;

/* renamed from: l5.h4 */
/* loaded from: classes3.dex */
public final class C9893h4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42178q;

    /* renamed from: r */
    public final /* synthetic */ Context f42179r;

    /* renamed from: s */
    public final /* synthetic */ int f42180s;

    /* renamed from: t */
    public final /* synthetic */ BigDecimal f42181t;

    /* renamed from: u */
    public final /* synthetic */ C5359i2 f42182u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9893h4(Context context, int i8, BigDecimal bigDecimal, C5359i2 c5359i2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42179r = context;
        this.f42180s = i8;
        this.f42181t = bigDecimal;
        this.f42182u = c5359i2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9893h4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9893h4(this.f42179r, this.f42180s, this.f42181t, this.f42182u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42178q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9285f7 m15102b = C9285f7.f39141n.m15102b(this.f42179r);
            C9245b7 m15185p = AbstractC9053G4.m15185p(this.f42180s, this.f42181t);
            String str = this.f42182u.f21757c;
            this.f42178q = 1;
            if (m15102b.m15445b(m15185p, str, this) == enumC2975a) {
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
