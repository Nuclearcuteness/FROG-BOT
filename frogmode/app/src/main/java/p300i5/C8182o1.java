package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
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

/* renamed from: i5.o1 */
/* loaded from: classes3.dex */
public final class C8182o1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f34910A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f34911B;

    /* renamed from: q */
    public int f34912q;

    /* renamed from: r */
    public /* synthetic */ Object f34913r;

    /* renamed from: s */
    public final /* synthetic */ C3679c f34914s;

    /* renamed from: t */
    public final /* synthetic */ boolean f34915t;

    /* renamed from: u */
    public final /* synthetic */ C0911j f34916u;

    /* renamed from: v */
    public final /* synthetic */ boolean f34917v;

    /* renamed from: w */
    public final /* synthetic */ boolean f34918w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5040a f34919x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34920y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f34921z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8182o1(C3679c c3679c, boolean z8, C0911j c0911j, boolean z9, boolean z10, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34914s = c3679c;
        this.f34915t = z8;
        this.f34916u = c0911j;
        this.f34917v = z9;
        this.f34918w = z10;
        this.f34919x = interfaceC5040a;
        this.f34920y = interfaceC5122Z;
        this.f34921z = c5136g0;
        this.f34910A = interfaceC5122Z2;
        this.f34911B = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8182o1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8182o1 c8182o1 = new C8182o1(this.f34914s, this.f34915t, this.f34916u, this.f34917v, this.f34918w, this.f34919x, this.f34920y, this.f34921z, this.f34910A, this.f34911B, interfaceC2717d);
        c8182o1.f34913r = obj;
        return c8182o1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34912q;
        C3679c c3679c = this.f34914s;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f34920y;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f34913r;
            if (c3679c.m6847i() && this.f34915t) {
                if (this.f34916u != null) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    return c0900b;
                }
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    this.f34913r = interfaceC7631D;
                    this.f34912q = 1;
                    if (AbstractC7635F.m13231l(64L, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(Boolean.FALSE);
        boolean m6847i = c3679c.m6847i();
        C5136g0 c5136g0 = this.f34921z;
        Set set = AbstractC7979T1.f33363a;
        boolean booleanValue = ((Boolean) c5136g0.getValue()).booleanValue();
        boolean booleanValue2 = ((Boolean) this.f34910A.getValue()).booleanValue();
        int ordinal = AbstractC8197p6.m13786i(m6847i, this.f34915t, this.f34917v, this.f34918w, booleanValue, booleanValue2).ordinal();
        if (ordinal == 0) {
            C3057n0.f11008a.m5415e("EmbedWebView TV controls refocused after overlay dismissed");
            this.f34919x.mo15a();
        } else if (ordinal == 1) {
            try {
                WebView webView = (WebView) this.f34911B.getValue();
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
