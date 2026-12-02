package p329l5;

import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5405u0;
import p193W4.C5411w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: l5.u4 */
/* loaded from: classes3.dex */
public final class C10010u4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42910q;

    /* renamed from: r */
    public final /* synthetic */ Context f42911r;

    /* renamed from: s */
    public final /* synthetic */ C5359i2 f42912s;

    /* renamed from: t */
    public final /* synthetic */ C5411w f42913t;

    /* renamed from: u */
    public final /* synthetic */ int f42914u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10010u4(Context context, C5359i2 c5359i2, C5411w c5411w, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42911r = context;
        this.f42912s = c5359i2;
        this.f42913t = c5411w;
        this.f42914u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10010u4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10010u4(this.f42911r, this.f42912s, this.f42913t, this.f42914u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42910q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C5257D0 c5257d0 = C5257D0.f21180a;
        C5411w c5411w = this.f42913t;
        List m7871M = AbstractC4759u.m7871M(c5411w);
        this.f42910q = 1;
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5405u0(m7871M, c5411w.f22018b, this.f42912s, this.f42914u, this.f42911r, null), this);
        return m13216H == enumC2975a ? enumC2975a : m13216H;
    }
}
