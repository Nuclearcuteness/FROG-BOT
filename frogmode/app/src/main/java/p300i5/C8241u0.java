package p300i5;

import android.webkit.WebView;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;

/* renamed from: i5.u0 */
/* loaded from: classes3.dex */
public final class C8241u0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f35386q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f35387r;

    /* renamed from: s */
    public final /* synthetic */ C5128c0 f35388s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8241u0(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5128c0 c5128c0) {
        super(2, interfaceC2717d);
        this.f35386q = interfaceC5122Z;
        this.f35387r = interfaceC5122Z2;
        this.f35388s = c5128c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8241u0 c8241u0 = (C8241u0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8241u0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8241u0(interfaceC2717d, this.f35386q, this.f35387r, this.f35388s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        WebView webView = (WebView) this.f35386q.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (webView == null || !((Boolean) this.f35387r.getValue()).booleanValue()) {
            return c0900b;
        }
        C5128c0 c5128c0 = this.f35388s;
        Double d8 = new Double(c5128c0.m8386f());
        float m8386f = c5128c0.m8386f();
        AbstractC7979T1.m13614C(webView, "speed", d8, AbstractC7050q.m12378t0("\n    (function() {\n      function findVideo() {\n        var v = document.querySelector('video');\n        if (v) return v;\n        var frames = document.querySelectorAll('iframe');\n        for (var i = 0; i < frames.length; i++) {\n          try {\n            var d = frames[i].contentDocument;\n            if (d) {\n              var fv = d.querySelector('video');\n              if (fv) return fv;\n            }\n          } catch (e) { /* cross-origin */ }\n        }\n        return null;\n      }\n      try {\n        var v = findVideo();\n        if (!v) return false;\n        v.defaultPlaybackRate = " + m8386f + ";\n        v.playbackRate = " + m8386f + ";\n        return Math.abs(v.playbackRate - " + m8386f + ") < 0.01;\n      } catch (e) {\n        return false;\n      }\n    })();\n"));
        return c0900b;
    }
}
