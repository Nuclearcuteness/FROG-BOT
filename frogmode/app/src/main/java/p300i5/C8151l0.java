package p300i5;

import android.webkit.WebView;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.l0 */
/* loaded from: classes3.dex */
public final class C8151l0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34734q;

    /* renamed from: r */
    public final /* synthetic */ boolean f34735r;

    /* renamed from: s */
    public final /* synthetic */ boolean f34736s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34737t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f34738u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f34739v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f34740w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f34741x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34742y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8151l0(boolean z8, boolean z9, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34735r = z8;
        this.f34736s = z9;
        this.f34737t = c5136g0;
        this.f34738u = c5136g02;
        this.f34739v = c5136g03;
        this.f34740w = c5136g04;
        this.f34741x = interfaceC5122Z;
        this.f34742y = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8151l0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8151l0(this.f34735r, this.f34736s, this.f34737t, this.f34738u, this.f34739v, this.f34740w, this.f34741x, this.f34742y, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        WebView webView;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34734q;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f34737t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f34735r) {
                AbstractC7979T1.m13636p(c5136g0, false);
                return c0900b;
            }
            if (AbstractC7979T1.m13635o(c5136g0) && !this.f34736s && !AbstractC7979T1.m13630j(this.f34738u) && !AbstractC7979T1.m13629i(this.f34739v) && !AbstractC7979T1.m13628h(this.f34740w)) {
                this.f34734q = 1;
                if (AbstractC7635F.m13231l(8000L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        AbstractC7979T1.m13636p(c5136g0, false);
        if (!AbstractC7979T1.m13639s(this.f34741x) && (webView = (WebView) this.f34742y.getValue()) != null) {
            webView.requestFocus();
        }
        return c0900b;
    }
}
