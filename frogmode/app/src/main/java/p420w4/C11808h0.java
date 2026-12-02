package p420w4;

import android.content.Context;
import com.anilili.MiruroApp;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: w4.h0 */
/* loaded from: classes.dex */
public final class C11808h0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ MiruroApp f50039q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11808h0(MiruroApp miruroApp, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50039q = miruroApp;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11808h0 c11808h0 = (C11808h0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11808h0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11808h0(this.f50039q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        Context applicationContext = this.f50039q.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        c3057n0.m5418r(applicationContext, "MiruroApp.onCreate");
        return C0900B.f3255a;
    }
}
