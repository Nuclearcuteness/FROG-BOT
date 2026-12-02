package p329l5;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import java.util.Set;
import p009B0.C0307x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p316k1.AbstractC8970b;
import p394t1.C10957n0;
import p394t1.C10959o0;
import p394t1.C10961p0;
import p394t1.C10965r0;
import p394t1.C10967s0;

/* renamed from: l5.P4 */
/* loaded from: classes3.dex */
public final class C9728P4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Activity f41106q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f41107r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9728P4(Activity activity, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41106q = activity;
        this.f41107r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9728P4 c9728p4 = (C9728P4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9728p4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9728P4(this.f41106q, this.f41107r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Window window;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC5122Z interfaceC5122Z = this.f41107r;
        Activity activity = this.f41106q;
        if (activity != null) {
            Set set = AbstractC9790W4.f41535a;
            activity.setRequestedOrientation(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 6 : -1);
        }
        if (activity != null && (window = activity.getWindow()) != null) {
            C0307x c0307x = new C0307x(window.getDecorView());
            int i8 = Build.VERSION.SDK_INT;
            AbstractC8970b c10967s0 = i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x);
            Set set2 = AbstractC9790W4.f41535a;
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c10967s0.mo15045P();
                c10967s0.mo15042B(7);
            } else {
                c10967s0.mo15046R(7);
            }
        }
        return C0900B.f3255a;
    }
}
