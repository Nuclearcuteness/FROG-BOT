package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p002A1.C0027a;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0907f;
import p093K6.InterfaceC2717d;
import p100L4.C2917m;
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

/* renamed from: i5.B0 */
/* loaded from: classes3.dex */
public final class C7805B0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f31976q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f31977r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f31978s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7805B0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31976q = interfaceC5122Z;
        this.f31977r = interfaceC5122Z2;
        this.f31978s = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7805B0 c7805b0 = (C7805B0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7805b0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7805B0(this.f31976q, this.f31977r, this.f31978s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        WebView webView = (WebView) this.f31976q.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (webView == null || !((Boolean) this.f31977r.getValue()).booleanValue()) {
            return c0900b;
        }
        C2917m c2917m = (C2917m) this.f31978s.getValue();
        AbstractC5444k.m9028h(c2917m, "style");
        String m24c = C0027a.m24c(c2917m.f10530b.f10450o, c2917m.f10529a);
        String m24c2 = C0027a.m24c(c2917m.f10538j.f10550o, c2917m.f10532d);
        int ordinal = c2917m.f10539k.ordinal();
        if (ordinal == 0) {
            str = "none";
        } else if (ordinal == 1) {
            str = "-1px -1px 1px #000, 1px -1px 1px #000, -1px 1px 1px #000, 1px 1px 1px #000";
        } else {
            if (ordinal != 2) {
                throw new C0907f();
            }
            str = "2px 2px 3px rgba(0, 0, 0, 0.9)";
        }
        int i8 = c2917m.f10533e ? 700 : 400;
        String str2 = c2917m.f10534f.f10493p;
        String m8443n = str2 != null ? AbstractC5147m.m8443n(" font-family: ", str2, " !important;") : null;
        if (m8443n == null) {
            m8443n = "";
        }
        StringBuilder m519t = AbstractC0203L.m519t("background: ", m24c, " !important; background-color: ", m24c, " !important; color: ");
        AbstractC0203L.m525z(m519t, m24c2, " !important; text-shadow: ", str, " !important; font-size: ");
        AbstractC5147m.m8424C(m519t, c2917m.f10531c, "% !important; font-weight: ", i8, " !important;");
        m519t.append(m8443n);
        String sb = m519t.toString();
        webView.evaluateJavascript(AbstractC7050q.m12378t0("\n    (function() {\n      var css = " + AbstractC5147m.m8443n("'", AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC5147m.m8445p("::cue { ", sb, " }\n.plyr__caption, .vjs-text-track-cue > div, .jw-text-track-cue, .art-subtitle { ", sb, " }"), "\\", "\\\\", false), "'", "\\'", false), "\n", "\\n", false), "'") + ";\n      function apply(doc) {\n        if (!doc) return;\n        var el = doc.getElementById('anili-caption-style');\n        if (!el) {\n          el = doc.createElement('style');\n          el.id = 'anili-caption-style';\n          (doc.head || doc.documentElement).appendChild(el);\n        }\n        el.textContent = css;\n      }\n      try {\n        apply(document);\n        var frames = document.querySelectorAll('iframe');\n        for (var i = 0; i < frames.length; i++) {\n          try { apply(frames[i].contentDocument); } catch (e) { /* cross-origin */ }\n        }\n      } catch (e) { /* ignored */ }\n    })();\n"), null);
        return c0900b;
    }
}
