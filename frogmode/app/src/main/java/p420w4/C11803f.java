package p420w4;

import android.content.Context;
import com.anilili.MainActivity;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: w4.f */
/* loaded from: classes.dex */
public final class C11803f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ MainActivity f50032q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11803f(MainActivity mainActivity, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50032q = mainActivity;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11803f c11803f = (C11803f) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11803f.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11803f(this.f50032q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        Context applicationContext = this.f50032q.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        c3057n0.m5418r(applicationContext, "MainActivity.afterSuper");
        return C0900B.f3255a;
    }
}
