package p091K4;

import android.content.Context;
import android.content.SharedPreferences;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: K4.Q4 */
/* loaded from: classes.dex */
public final class C2222Q4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f8076q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222Q4(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8076q = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2222Q4 c2222q4 = (C2222Q4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c2222q4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2222Q4(this.f8076q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        SharedPreferences sharedPreferences = AbstractC2235R4.f8113a;
        AbstractC2235R4.f8113a = this.f8076q.getSharedPreferences("anilili_cloudflare", 0);
        return C0900B.f3255a;
    }
}
