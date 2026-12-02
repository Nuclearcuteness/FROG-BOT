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
import p188W.InterfaceC5122Z;
import p228a5.C5942L;
import p244c1.AbstractC6453h;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: i5.D0 */
/* loaded from: classes3.dex */
public final class C7825D0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public WebView f32062q;

    /* renamed from: r */
    public C8071d0 f32063r;

    /* renamed from: s */
    public InterfaceC5122Z f32064s;

    /* renamed from: t */
    public int f32065t;

    /* renamed from: u */
    public int f32066u;

    /* renamed from: v */
    public int f32067v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32068w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32069x;

    /* renamed from: y */
    public final /* synthetic */ C8071d0 f32070y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f32071z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7825D0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C8071d0 c8071d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32068w = interfaceC5122Z;
        this.f32069x = interfaceC5122Z2;
        this.f32070y = c8071d0;
        this.f32071z = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7825D0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7825D0(this.f32068w, this.f32069x, this.f32070y, this.f32071z, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ae, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(1000, r13) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x00ae -> B:6:0x001c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        WebView webView;
        C8071d0 c8071d0;
        InterfaceC5122Z interfaceC5122Z;
        int i8;
        int i9;
        WebView webView2;
        C8071d0 c8071d02;
        InterfaceC5122Z interfaceC5122Z2;
        int i10;
        int i11;
        C7986U c7986u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i12 = this.f32067v;
        C0900B c0900b = C0900B.f3255a;
        if (i12 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z3 = this.f32068w;
            Set set = AbstractC7979T1.f33363a;
            webView = (WebView) interfaceC5122Z3.getValue();
            if (webView != null && ((Boolean) this.f32069x.getValue()).booleanValue()) {
                c8071d0 = this.f32070y;
                interfaceC5122Z = this.f32071z;
                i8 = 15;
                i9 = 0;
                if (i9 < i8) {
                }
            }
            return c0900b;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i11 = this.f32066u;
            i10 = this.f32065t;
            interfaceC5122Z2 = this.f32064s;
            c8071d02 = this.f32063r;
            webView2 = this.f32062q;
            AbstractC4759u.m7881Y(obj);
            InterfaceC5122Z interfaceC5122Z4 = interfaceC5122Z2;
            i8 = i10;
            interfaceC5122Z = interfaceC5122Z4;
            webView = webView2;
            C8071d0 c8071d03 = c8071d02;
            i9 = i11 + 1;
            c8071d0 = c8071d03;
            if (i9 < i8) {
                this.f32062q = webView;
                this.f32063r = c8071d0;
                this.f32064s = interfaceC5122Z;
                this.f32065t = i8;
                this.f32066u = i9;
                this.f32067v = 1;
                Set set2 = AbstractC7979T1.f33363a;
                C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(this));
                c7691l.m13310u();
                webView.evaluateJavascript("\n(function() {\n  try {\n    var jw = window.jwplayer ? window.jwplayer() : null;\n    if (!jw || !jw.getCaptionsList) return null;\n    var list = jw.getCaptionsList() || [];\n    if (list.length < 2) return null;\n    return JSON.stringify({ current: jw.getCurrentCaptions(), labels: list.slice(1).map(function(c) { return String(c.label || c.language || ''); }) });\n  } catch (e) { return null; }\n})();\n", new C5942L(c7691l, 1));
                Object m13309t = c7691l.m13309t();
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                if (m13309t != enumC2975a) {
                    webView2 = webView;
                    obj = m13309t;
                    int i13 = i9;
                    c8071d02 = c8071d0;
                    i11 = i13;
                    int i14 = i8;
                    interfaceC5122Z2 = interfaceC5122Z;
                    i10 = i14;
                    c7986u = (C7986U) obj;
                    if (c7986u != null) {
                        this.f32062q = webView2;
                        this.f32063r = c8071d02;
                        this.f32064s = interfaceC5122Z2;
                        this.f32065t = i10;
                        this.f32066u = i11;
                        this.f32067v = 2;
                    } else {
                        c8071d02.f34024C.setValue(c7986u.f33417b);
                        c8071d02.f34025D.m8390g(c7986u.f33416a);
                        String str = AbstractC6453h.f25987a;
                        int indexOf = str != null ? c7986u.f33417b.indexOf(str) + 1 : 0;
                        Set set3 = AbstractC7979T1.f33363a;
                        if (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && indexOf > 0 && indexOf != c7986u.f33416a) {
                            webView2.evaluateJavascript(AbstractC7979T1.m13646z(indexOf), null);
                            c8071d02.f34025D.m8390g(indexOf);
                            AbstractC10303E.m16439C("EmbedWebView caption language restored index=", indexOf, C3057n0.f11008a);
                        }
                    }
                }
                return enumC2975a;
            }
            return c0900b;
        }
        i11 = this.f32066u;
        i10 = this.f32065t;
        interfaceC5122Z2 = this.f32064s;
        c8071d02 = this.f32063r;
        webView2 = this.f32062q;
        AbstractC4759u.m7881Y(obj);
        c7986u = (C7986U) obj;
        if (c7986u != null) {
        }
    }
}
