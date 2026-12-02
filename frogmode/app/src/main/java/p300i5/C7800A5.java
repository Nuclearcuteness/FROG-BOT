package p300i5;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import p009B0.C0307x;
import p041E6.C0900B;
import p041E6.C0907f;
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

/* renamed from: i5.A5 */
/* loaded from: classes3.dex */
public final class C7800A5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Activity f31953q;

    /* renamed from: r */
    public final /* synthetic */ boolean f31954r;

    /* renamed from: s */
    public final /* synthetic */ boolean f31955s;

    /* renamed from: t */
    public final /* synthetic */ boolean f31956t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f31957u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7800A5(Activity activity, boolean z8, boolean z9, boolean z10, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31953q = activity;
        this.f31954r = z8;
        this.f31955s = z9;
        this.f31956t = z10;
        this.f31957u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7800A5 c7800a5 = (C7800A5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7800a5.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f31957u;
        return new C7800A5(this.f31953q, this.f31954r, this.f31955s, this.f31956t, interfaceC5122Z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Window window;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        Activity activity = this.f31953q;
        if (activity != null && (window = activity.getWindow()) != null) {
            C0307x c0307x = new C0307x(window.getDecorView());
            int i8 = Build.VERSION.SDK_INT;
            AbstractC8970b c10967s0 = i8 >= 35 ? new C10967s0(window, c0307x) : i8 >= 30 ? new C10965r0(window, c0307x) : i8 >= 26 ? new C10961p0(window, c0307x) : i8 >= 23 ? new C10959o0(window, c0307x) : new C10957n0(window, c0307x);
            c10967s0.mo15045P();
            int ordinal = (!this.f31954r ? EnumC7857G2.f32328m : (this.f31955s && !this.f31956t && ((Boolean) this.f31957u.getValue()).booleanValue()) ? EnumC7857G2.f32329n : EnumC7857G2.f32330o).ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    c10967s0.mo15042B(2);
                    c10967s0.mo15046R(1);
                    return c0900b;
                }
                if (ordinal != 2) {
                    throw new C0907f();
                }
                c10967s0.mo15042B(7);
                return c0900b;
            }
            c10967s0.mo15046R(7);
        }
        return c0900b;
    }
}
