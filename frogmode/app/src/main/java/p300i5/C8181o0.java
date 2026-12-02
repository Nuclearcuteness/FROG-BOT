package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.o0 */
/* loaded from: classes3.dex */
public final class C8181o0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5136g0 f34896A;

    /* renamed from: B */
    public final /* synthetic */ C5136g0 f34897B;

    /* renamed from: C */
    public final /* synthetic */ C5136g0 f34898C;

    /* renamed from: D */
    public final /* synthetic */ C5136g0 f34899D;

    /* renamed from: q */
    public int f34900q;

    /* renamed from: r */
    public /* synthetic */ Object f34901r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f34902s;

    /* renamed from: t */
    public final /* synthetic */ boolean f34903t;

    /* renamed from: u */
    public final /* synthetic */ boolean f34904u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f34905v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f34906w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f34907x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f34908y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f34909z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8181o0(C3679c c3679c, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34902s = c3679c;
        this.f34903t = z8;
        this.f34904u = z9;
        this.f34905v = interfaceC5040a;
        this.f34906w = interfaceC5122Z;
        this.f34907x = interfaceC5122Z2;
        this.f34908y = c5136g0;
        this.f34909z = c5136g02;
        this.f34896A = c5136g03;
        this.f34897B = c5136g04;
        this.f34898C = c5136g05;
        this.f34899D = c5136g06;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8181o0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f34899D;
        C8181o0 c8181o0 = new C8181o0(this.f34902s, this.f34903t, this.f34904u, this.f34905v, this.f34906w, this.f34907x, this.f34908y, this.f34909z, this.f34896A, this.f34897B, this.f34898C, c5136g0, interfaceC2717d);
        c8181o0.f34901r = obj;
        return c8181o0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC8057b6 m13786i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34900q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34907x;
        InterfaceC5122Z interfaceC5122Z2 = this.f34906w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f34901r;
            Set set = AbstractC7979T1.f33363a;
            if (!((Boolean) interfaceC5122Z2.getValue()).booleanValue() && ((WebView) interfaceC5122Z.getValue()) != null) {
                this.f34901r = interfaceC7631D;
                this.f34900q = 1;
                if (AbstractC7635F.m13231l(400L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        boolean m6847i = this.f34902s.m6847i();
        Set set2 = AbstractC7979T1.f33363a;
        boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
        boolean z8 = ((Boolean) this.f34908y.getValue()).booleanValue() || ((Boolean) this.f34909z.getValue()).booleanValue() || ((Boolean) this.f34896A.getValue()).booleanValue() || ((Boolean) this.f34897B.getValue()).booleanValue() || AbstractC7979T1.m13634n(this.f34898C);
        boolean booleanValue2 = ((Boolean) this.f34899D.getValue()).booleanValue();
        if (booleanValue) {
            float f8 = AbstractC8197p6.f35031a;
            m13786i = EnumC8057b6.f33925p;
        } else {
            m13786i = AbstractC8197p6.m13786i(m6847i, this.f34903t, this.f34904u, z8, booleanValue2, false);
        }
        int ordinal = m13786i.ordinal();
        if (ordinal == 0) {
            C3057n0.f11008a.m5415e("EmbedWebView TV focus lost; refocusing controls");
            this.f34905v.mo15a();
        } else if (ordinal == 1) {
            C3057n0.f11008a.m5415e("EmbedWebView TV focus lost; refocusing page");
            try {
                WebView webView = (WebView) interfaceC5122Z.getValue();
                if (webView != null) {
                    webView.requestFocus();
                }
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        } else if (ordinal != 2 && ordinal != 3) {
            throw new C0907f();
        }
        return c0900b;
    }
}
