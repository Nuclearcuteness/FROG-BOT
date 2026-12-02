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
import p266e7.AbstractC7050q;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: i5.C0 */
/* loaded from: classes3.dex */
public final class C7815C0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f32016q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f32017r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f32018s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7815C0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32016q = interfaceC5122Z;
        this.f32017r = interfaceC5122Z2;
        this.f32018s = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7815C0 c7815c0 = (C7815C0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c7815c0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7815C0(this.f32016q, this.f32017r, this.f32018s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC7979T1.f33363a;
        WebView webView = (WebView) this.f32016q.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (webView == null || !((Boolean) this.f32017r.getValue()).booleanValue()) {
            return c0900b;
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        InterfaceC5122Z interfaceC5122Z = this.f32018s;
        c3057n0.m5415e("EmbedWebView captions enabled=" + ((Boolean) interfaceC5122Z.getValue()).booleanValue());
        webView.evaluateJavascript(AbstractC7050q.m12378t0("\n        (function() {\n          var on = " + ((Boolean) interfaceC5122Z.getValue()).booleanValue() + ";\n          var id = 'anili-captions-off';\n          function apply(doc, win) {\n            if (!doc) return;\n            var el = doc.getElementById(id);\n            if (on) {\n              if (el && el.parentNode) el.parentNode.removeChild(el);\n            } else {\n              if (!el) {\n                el = doc.createElement('style');\n                el.id = id;\n                (doc.head || doc.documentElement).appendChild(el);\n              }\n              el.textContent = " + AbstractC7979T1.m13613B(AbstractC7056w.m12388F0("::cue { visibility: hidden !important; }\nvideo::-webkit-media-text-track-display { display: none !important; }\n.jw-captions, .jw-text-track-display, .vjs-text-track-display, .art-subtitle,\n.dplayer-subtitle, .shaka-text-container, .plyr__captions, .plyr__caption {\n    display: none !important;\n}\n[class*=\"subtitle\"]:not(:has(video)), [class*=\"caption\"]:not(:has(video)) {\n    display: none !important;\n}", "\n", " ", false)) + ";\n            }\n            try {\n              var jw = win && win.jwplayer ? win.jwplayer() : null;\n              if (jw && jw.getCurrentCaptions) {\n                if (on) {\n                  if (win.__aniliCaptionIndex) {\n                    jw.setCurrentCaptions(win.__aniliCaptionIndex);\n                  } else if (jw.getCurrentCaptions() === 0) {\n                    jw.setCurrentCaptions(1);\n                  }\n                } else {\n                  var current = jw.getCurrentCaptions();\n                  if (current > 0) win.__aniliCaptionIndex = current;\n                  jw.setCurrentCaptions(0);\n                }\n              }\n            } catch (e) { /* not a JW page, or it has not set up yet */ }\n            var videos = doc.getElementsByTagName('video');\n            for (var i = 0; i < videos.length; i++) {\n              var tracks = videos[i].textTracks;\n              var restored = false;\n              var showing = false;\n              var first = null;\n              for (var j = 0; j < tracks.length; j++) {\n                var t = tracks[j];\n                if (t.kind !== 'captions' && t.kind !== 'subtitles') continue;\n                if (first === null) first = t;\n                if (on) {\n                  if (t.mode === 'showing') showing = true;\n                  if (t.__aniliWasShowing) { t.mode = 'showing'; restored = true; }\n                } else {\n                  t.__aniliWasShowing = t.mode === 'showing';\n                  if (t.mode !== 'disabled') t.mode = 'disabled';\n                }\n              }\n              if (on && !restored && !showing && first) first.mode = 'showing';\n            }\n          }\n          try {\n            apply(document, window);\n            var frames = document.querySelectorAll('iframe');\n            for (var i = 0; i < frames.length; i++) {\n              try { apply(frames[i].contentDocument, frames[i].contentWindow); } catch (e) { /* cross-origin */ }\n            }\n          } catch (e) { /* ignored */ }\n        })();\n    "), null);
        return c0900b;
    }
}
