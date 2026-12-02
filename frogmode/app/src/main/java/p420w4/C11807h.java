package p420w4;

import com.anilili.MainActivity;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p202X4.InterfaceC5662h;
import p293h7.InterfaceC7631D;

/* renamed from: w4.h */
/* loaded from: classes3.dex */
public final class C11807h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ MainActivity f50037q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f50038r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11807h(MainActivity mainActivity, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50037q = mainActivity;
        this.f50038r = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C11807h c11807h = (C11807h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c11807h.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11807h(this.f50037q, this.f50038r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        int i8 = MainActivity.f26527Q;
        MainActivity mainActivity = this.f50037q;
        String m11528m = mainActivity.m11528m();
        InterfaceC5122Z interfaceC5122Z = this.f50038r;
        if (m11528m != null) {
            interfaceC5122Z.setValue(Boolean.TRUE);
        } else if (mainActivity.m11529n() != null || ((InterfaceC5662h) mainActivity.f26535N.getValue()) != null) {
            interfaceC5122Z.setValue(Boolean.FALSE);
        }
        return C0900B.f3255a;
    }
}
