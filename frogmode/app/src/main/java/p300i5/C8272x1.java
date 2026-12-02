package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.x1 */
/* loaded from: classes3.dex */
public final class C8272x1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f35649q;

    /* renamed from: r */
    public int f35650r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35651s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f35652t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8272x1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35651s = interfaceC5122Z;
        this.f35652t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8272x1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8272x1(this.f35651s, this.f35652t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35650r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f35651s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            Long l8 = (Long) interfaceC5122Z.getValue();
            if (l8 != null) {
                long longValue = l8.longValue();
                this.f35649q = longValue;
                this.f35650r = 1;
                if (AbstractC7635F.m13231l(180L, this) == enumC2975a) {
                    return enumC2975a;
                }
                j8 = longValue;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f35649q;
        AbstractC4759u.m7881Y(obj);
        Set set2 = AbstractC7979T1.f33363a;
        Long l9 = (Long) interfaceC5122Z.getValue();
        if (l9 != null && l9.longValue() == j8) {
            interfaceC5122Z.setValue(null);
            AbstractC7979T1.m13619H((WebView) this.f35652t.getValue(), new Long(j8));
            C3057n0.f11008a.m5415e("EmbedWebView TV seek committed targetMs=" + j8);
        }
        return c0900b;
    }
}
