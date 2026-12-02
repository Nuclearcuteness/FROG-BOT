package p420w4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.List;
import p041E6.C0900B;
import p082J4.AbstractC1913g;
import p082J4.C1907a;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p260e.C6922j;
import p293h7.InterfaceC7631D;
import p316k1.AbstractC8970b;

/* renamed from: w4.b0 */
/* loaded from: classes.dex */
public final class C11796b0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f50015q;

    /* renamed from: r */
    public final /* synthetic */ C3679c f50016r;

    /* renamed from: s */
    public final /* synthetic */ C6922j f50017s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f50018t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11796b0(Context context, C3679c c3679c, C6922j c6922j, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50015q = context;
        this.f50016r = c3679c;
        this.f50017s = c6922j;
        this.f50018t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11796b0 c11796b0 = (C11796b0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11796b0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f50018t;
        return new C11796b0(this.f50015q, this.f50016r, this.f50017s, interfaceC5122Z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f50018t;
        List list = AbstractC11802e0.f50029a;
        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f50015q;
        if (!booleanValue) {
            AbstractC1913g.m3949a();
            C4503d c4503d = C1907a.f6882a;
            C1907a.m3941b(context, false);
            return c0900b;
        }
        if (!this.f50016r.m6847i() && Build.VERSION.SDK_INT >= 33 && AbstractC8970b.m15025j(context, "android.permission.POST_NOTIFICATIONS") != 0) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("anilili_permissions", 0);
            if (!sharedPreferences.getBoolean("release_notifications_prompted", false)) {
                sharedPreferences.edit().putBoolean("release_notifications_prompted", true).apply();
                this.f50017s.m12217t0("android.permission.POST_NOTIFICATIONS");
                return c0900b;
            }
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5159d0(C2880c2.f10347y2, false, C2880c2.f10324u);
            AbstractC1913g.m3949a();
            C4503d c4503d2 = C1907a.f6882a;
            C1907a.m3941b(context, false);
        }
        return c0900b;
    }
}
