package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p002A1.C0027a;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2917m;
import p100L4.EnumC2913l;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: i5.z1 */
/* loaded from: classes3.dex */
public final class C8292z1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f35815q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f35816r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f35817s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8292z1(boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35815q = z8;
        this.f35816r = interfaceC5122Z;
        this.f35817s = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8292z1 c8292z1 = (C8292z1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8292z1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8292z1(this.f35815q, this.f35816r, this.f35817s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0900B c0900b;
        String str;
        boolean z8;
        String m510k;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        WebView webView = (WebView) this.f35816r.getValue();
        C0900B c0900b2 = C0900B.f3255a;
        if (webView == null) {
            return c0900b2;
        }
        C2917m c2917m = (C2917m) this.f35817s.getValue();
        AbstractC5444k.m9028h(c2917m, "style");
        boolean z9 = this.f35815q;
        int i8 = c2917m.f10535g;
        if (z9 && (i8 = i8 + 10) > 100) {
            i8 = 100;
        }
        String m24c = C0027a.m24c(c2917m.f10530b.f10450o, c2917m.f10529a);
        String m24c2 = C0027a.m24c(c2917m.f10538j.f10550o, c2917m.f10532d);
        String str2 = c2917m.f10533e ? "bold" : "normal";
        String str3 = c2917m.f10534f.f10493p;
        String m8443n = str3 != null ? AbstractC5147m.m8443n("font-family: ", str3, " !important;") : null;
        if (m8443n == null) {
            m8443n = "";
        }
        boolean z10 = c2917m.f10537i == EnumC2913l.f10507q;
        String m513n = z10 ? AbstractC0203L.m513n("top: ", i8, "% !important; bottom: auto !important;") : AbstractC0203L.m513n("bottom: ", i8, "% !important; top: auto !important;");
        int i9 = c2917m.f10536h;
        int i10 = i9 - 50;
        if (i9 == 50) {
            c0900b = c0900b2;
            m510k = "";
            str = m510k;
            z8 = z10;
        } else {
            c0900b = c0900b2;
            str = "";
            z8 = z10;
            m510k = AbstractC0203L.m510k(i10, -i10, " margin-left: ", "% !important; margin-right: ", "% !important;");
        }
        String m8442m = AbstractC5147m.m8442m(m513n, m510k);
        String m513n2 = z8 ? AbstractC0203L.m513n("bottom: calc(", 100 - i8, "% - 1.5em) !important; top: auto !important;") : AbstractC0203L.m513n("bottom: ", i8, "% !important; top: auto !important;");
        String m513n3 = i9 == 50 ? str : AbstractC0203L.m513n(" transform: translateX(", i10, "%) !important;");
        StringBuilder m519t = AbstractC0203L.m519t("\n        video::cue, ::cue {\n            background-color: ", m24c, " !important;\n            color: ", m24c2, " !important;\n            font-size: ");
        AbstractC5147m.m8425D(m519t, c2917m.f10531c, "% !important;\n            font-weight: ", str2, " !important;\n            ");
        AbstractC0203L.m525z(m519t, m8443n, "\n        }\n        video::-webkit-media-text-track-container {\n            ", m513n2, m513n3);
        AbstractC0203L.m525z(m519t, "\n        }\n        .jw-text-track-display, .vjs-text-track-display, .art-subtitle, .dplayer-subtitle, .shaka-text-container {\n            ", m8442m, "\n        }\n        [class*=\"subtitle\"]:not(:has(video)):not(:has([class*=\"track-display\"])),\n        [class*=\"caption\"]:not(:has(video)):not(:has([class*=\"track-display\"])) {\n            ", m8442m);
        m519t.append("\n        }\n    ");
        webView.evaluateJavascript(AbstractC7050q.m12378t0("\n        (function() {\n          var id = 'anili-caption-styles';\n          var parent = document.head || document.documentElement;\n          if (!parent) return;\n          var style = document.getElementById(id);\n          if (!style) {\n            style = document.createElement('style');\n            style.id = id;\n            parent.appendChild(style);\n          }\n          style.textContent = " + AbstractC7979T1.m13613B(AbstractC7056w.m12388F0(AbstractC7050q.m12378t0(m519t.toString()), "\n", " ", false)) + ";\n        })();\n    "), null);
        return c0900b;
    }
}
