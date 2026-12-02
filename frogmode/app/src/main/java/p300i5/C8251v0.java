package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: i5.v0 */
/* loaded from: classes3.dex */
public final class C8251v0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5132e0 f35464A;

    /* renamed from: q */
    public WebView f35465q;

    /* renamed from: r */
    public InterfaceC5122Z f35466r;

    /* renamed from: s */
    public int f35467s;

    /* renamed from: t */
    public int f35468t;

    /* renamed from: u */
    public int f35469u;

    /* renamed from: v */
    public int f35470v;

    /* renamed from: w */
    public final /* synthetic */ boolean f35471w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f35472x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f35473y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f35474z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8251v0(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35471w = z8;
        this.f35472x = interfaceC5122Z;
        this.f35473y = interfaceC5122Z2;
        this.f35474z = c5136g0;
        this.f35464A = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8251v0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8251v0(this.f35471w, this.f35472x, this.f35473y, this.f35474z, this.f35464A, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006d -> B:5:0x006e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        WebView webView;
        InterfaceC5122Z interfaceC5122Z;
        int i8;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f35470v;
        C0900B c0900b = C0900B.f3255a;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            Set set = AbstractC7979T1.f33363a;
            WebView webView2 = (WebView) this.f35472x.getValue();
            if (webView2 != null && ((Boolean) this.f35473y.getValue()).booleanValue() && this.f35471w) {
                webView = webView2;
                interfaceC5122Z = this.f35474z;
                i8 = 0;
                i9 = 5;
                if (i8 < i9) {
                }
            }
            return c0900b;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f35469u;
        int i11 = this.f35468t;
        i9 = this.f35467s;
        interfaceC5122Z = this.f35466r;
        webView = this.f35465q;
        AbstractC4759u.m7881Y(obj);
        if (!AbstractC7979T1.m13640t(interfaceC5122Z)) {
            if (i8 > 0) {
                C3057n0.f11008a.m5415e("EmbedWebView playback started after " + (i8 + 1) + " presses");
                return c0900b;
            }
            return c0900b;
        }
        i8 = i11 + 1;
        if (i8 < i9) {
            C3057n0 c3057n0 = C3057n0.f11008a;
            Set set2 = AbstractC7979T1.f33363a;
            c3057n0.m5415e("EmbedWebView still paused after 5 presses positionMs=" + this.f35464A.m8391f());
            return c0900b;
        }
        AbstractC7979T1.m13615D(webView, "play", null, AbstractC7979T1.f33364b, 4);
        this.f35465q = webView;
        this.f35466r = interfaceC5122Z;
        this.f35467s = i9;
        this.f35468t = i8;
        this.f35469u = i8;
        this.f35470v = 1;
        if (AbstractC7635F.m13231l(1200L, this) == enumC2975a) {
            return enumC2975a;
        }
        i11 = i8;
        if (!AbstractC7979T1.m13640t(interfaceC5122Z)) {
        }
    }
}
