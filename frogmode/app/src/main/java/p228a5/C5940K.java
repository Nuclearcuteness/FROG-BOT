package p228a5;

import android.content.Context;
import android.webkit.WebView;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0195H;
import p008B.C0222c;
import p008B.InterfaceC0192F0;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p091K4.C2409e3;
import p091K4.C2492k2;
import p109M4.C3057n0;
import p133P4.C3510a;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3874d1;
import p162T.AbstractC4362g2;
import p175U4.C4770F;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5282L1;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p300i5.C8211r0;
import p300i5.C8221s0;
import p300i5.C8231t0;
import p300i5.C8241u0;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.C9925l0;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: a5.K */
/* loaded from: classes3.dex */
public final class C5940K implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Object f23491A;

    /* renamed from: m */
    public final /* synthetic */ int f23492m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23493n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f23494o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f23495p;

    /* renamed from: q */
    public final /* synthetic */ String f23496q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f23497r;

    /* renamed from: s */
    public final /* synthetic */ Object f23498s;

    /* renamed from: t */
    public final /* synthetic */ Object f23499t;

    /* renamed from: u */
    public final /* synthetic */ Object f23500u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f23501v;

    /* renamed from: w */
    public final /* synthetic */ Object f23502w;

    /* renamed from: x */
    public final /* synthetic */ Object f23503x;

    /* renamed from: y */
    public final /* synthetic */ Object f23504y;

    /* renamed from: z */
    public final /* synthetic */ Object f23505z;

    public C5940K(C3679c c3679c, String str, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        this.f23500u = c3679c;
        this.f23496q = str;
        this.f23501v = c5130d0;
        this.f23493n = interfaceC5122Z;
        this.f23494o = interfaceC5122Z2;
        this.f23495p = interfaceC5122Z3;
        this.f23502w = interfaceC5042c;
        this.f23503x = interfaceC5042c2;
        this.f23504y = interfaceC5042c3;
        this.f23497r = interfaceC5122Z4;
        this.f23498s = interfaceC5122Z5;
        this.f23499t = interfaceC5122Z6;
        this.f23505z = interfaceC5040a;
        this.f23491A = interfaceC5040a2;
    }

    /* renamed from: f */
    public static final void m9839f(C3679c c3679c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, WebView webView, String str, String str2) {
        int i8 = 1;
        if (str == null || str.equals("about:blank")) {
            return;
        }
        Set set = AbstractC5944M.f23518a;
        boolean z8 = ((Boolean) interfaceC5122Z.getValue()).booleanValue() || ((EnumC6018x) interfaceC5122Z2.getValue()) != null;
        interfaceC5122Z.setValue(Boolean.FALSE);
        interfaceC5122Z2.setValue(null);
        if (z8) {
            C3057n0.m5402f(C3057n0.f11008a, "auth", "oauth.page_usable", AbstractC1125G.m2226e0(new C0911j("host", AbstractC5944M.m9844e(str)), new C0911j("signal", str2), new C0911j("progress", Integer.valueOf(webView != null ? webView.getProgress() : 0))), 8);
        }
        if (!c3679c.m6847i() || webView == null) {
            return;
        }
        webView.evaluateJavascript("\n(function() {\n  if (window.__miruroTvEditorInstalled) return;\n  window.__miruroTvEditorInstalled = true;\n  window.__miruroTvEditorSequence = 0;\n\n  var focusStyle = document.createElement('style');\n  focusStyle.id = 'miruro-tv-focus-style';\n  focusStyle.textContent =\n    '[data-miruro-tv-focused=\"true\"]{' +\n    'outline:4px solid #8f7cff !important;' +\n    'outline-offset:4px !important;' +\n    'box-shadow:0 0 0 6px rgba(143,124,255,.28) !important;' +\n    '}';\n  (document.head || document.documentElement).appendChild(focusStyle);\n\n  function editable(el) {\n    if (!el) return false;\n    if (el.isContentEditable) return true;\n    var tag = (el.tagName || '').toLowerCase();\n    if (tag === 'textarea') return true;\n    if (tag !== 'input') return false;\n    var t = (el.type || 'text').toLowerCase();\n    return ['hidden','button','checkbox','radio','submit','reset','file','image','range','color'].indexOf(t) < 0;\n  }\n  function visible(el) {\n    if (!el) return false;\n    var rect = el.getBoundingClientRect();\n    var style = window.getComputedStyle(el);\n    return rect.width > 0 && rect.height > 0 &&\n      style.display !== 'none' && style.visibility !== 'hidden' &&\n      Number(style.opacity || 1) > 0;\n  }\n  function editables() {\n    return Array.prototype.filter.call(\n      document.querySelectorAll('input,textarea,[contenteditable=\"true\"]'),\n      function(el) { return editable(el) && visible(el) && !el.disabled && !el.readOnly; }\n    );\n  }\n  // Cloudflare puts the Turnstile check in a *closed* shadow root, so its iframe is unreachable\n  // from here: querySelectorAll never pierces it and el.shadowRoot is null. The walker therefore\n  // stepped straight over the widget — verified on the TV emulator, where focus went password ->\n  // Login with no stop in between and the checkbox could never be ticked. What the light DOM does\n  // expose is the hidden input the form reads the token from; its parent is the widget box. Make\n  // that box a stop of its own so the remote can at least arrive at the check, from where Tab\n  // crosses into it.\n  function markChallenges() {\n    document.querySelectorAll('input[id^=\"cf-chl-widget\"][id$=\"_response\"]').forEach(function(input) {\n      var host = input.parentElement;\n      if (!host || host.dataset.miruroTvChallenge) return;\n      host.dataset.miruroTvChallenge = 'true';\n      if (host.tabIndex < 0) host.setAttribute('tabindex', '0');\n    });\n  }\n  function inChallenge(el) {\n    return !!(el && el.closest && el.closest('[data-miruro-tv-challenge]'));\n  }\n  function controls() {\n    markChallenges();\n    return Array.prototype.filter.call(\n      document.querySelectorAll(\n        'input,textarea,[contenteditable=\"true\"],button,select,a[href],[role=\"button\"],' +\n        '[tabindex],[onclick],form .submit,iframe'\n      ),\n      function(el) {\n        return visible(el) && !el.disabled && el.getAttribute('tabindex') !== '-1';\n      }\n    );\n  }\n  function markFocused(el) {\n    var previous = window.__miruroTvControl;\n    if (previous && previous !== el) previous.removeAttribute('data-miruro-tv-focused');\n    window.__miruroTvControl = el;\n    el.setAttribute('data-miruro-tv-focused', 'true');\n  }\n  function reportEditable(el) {\n    if (!el.dataset.miruroTvEditorId) {\n      el.dataset.miruroTvEditorId = String(++window.__miruroTvEditorSequence);\n    }\n    var fields = editables();\n    var index = fields.indexOf(el);\n    var type = (el.type || (el.isContentEditable ? 'text' : el.tagName) || 'text').toLowerCase();\n    var label = el.getAttribute('aria-label') || el.placeholder || el.name ||\n      (type === 'password' ? 'Password' : 'Text field');\n    MiruroTvEditor.onEditableFocused(\n      el.dataset.miruroTvEditorId,\n      label,\n      type,\n      el.value || el.textContent || '',\n      index >= 0 && index < fields.length - 1\n    );\n  }\n  function focusControl(el) {\n    if (!el) return false;\n    markFocused(el);\n    if (el.tabIndex < 0 && !editable(el)) el.setAttribute('tabindex', '0');\n    try { el.focus({ preventScroll: false }); } catch (_) { el.focus(); }\n    try { el.scrollIntoView({ block: 'center', inline: 'nearest' }); } catch (_) {}\n    return true;\n  }\n  // Arriving at a text field must NOT open the native editor — only asking for it may.\n  //\n  // This listener used to call reportEditable() on every focusin, which made every text field a\n  // one-way trap: the walker could enter one but the modal editor opened the instant it did, and\n  // dismissing that editor moved focus on to the form's submit. On MyAnimeList's OAuth page the\n  // four social-login buttons (\"Sign in with Google\" among them) sit *above* the username box, so\n  // a viewer trying to reach them pressed Up, landed on a field, got the keyboard, backed out onto\n  // the Login button, pressed Up again — and cycled there forever, unable to sign in with Google\n  // at all. Passing over a field is now free; Select is what opens it.\n  window.__miruroTvOpenOnFocus = false;\n  document.addEventListener('focusin', function(e) {\n    var el = e.target;\n    // Claimed before anything can bail out. A request lasts for exactly one focus change, so a\n    // request that lands somewhere unexpected — an offscreen input, a control the walker skips —\n    // must still be spent there rather than left armed to fire on the next field walked over.\n    var requested = window.__miruroTvOpenOnFocus;\n    window.__miruroTvOpenOnFocus = false;\n    if (!el || !visible(el)) return;\n    markFocused(el);\n    if (editable(el) && requested) reportEditable(el);\n  }, true);\n\n  window.__miruroTvFocusKind = function() {\n    var el = document.activeElement;\n    if (!el) return 'page';\n    // Focus inside a closed shadow root reports as its host, so the challenge is recognised by the\n    // host rather than by finding an IFRAME — there is never one to find.\n    if (el.tagName === 'IFRAME' || inChallenge(el)) return 'frame';\n    return 'page';\n  };\n  window.__miruroTvMoveFocus = function(delta) {\n    var items = controls();\n    if (!items.length) return false;\n    var current = window.__miruroTvControl;\n    var index = items.indexOf(current);\n    if (index < 0) {\n      if (delta >= 0) {\n        var firstEditable = items.filter(editable)[0];\n        return focusControl(firstEditable || items[0]);\n      }\n      return focusControl(items[items.length - 1]);\n    }\n    var next = Math.max(0, Math.min(items.length - 1, index + (delta >= 0 ? 1 : -1)));\n    return focusControl(items[next]);\n  };\n  window.__miruroTvFocusInitial = function() {\n    var current = window.__miruroTvControl;\n    if (current && document.documentElement.contains(current)) return true;\n    return window.__miruroTvMoveFocus(1);\n  };\n  window.__miruroTvActivate = function() {\n    var el = window.__miruroTvControl || document.activeElement;\n    if (!el || el === document.body || el === document.documentElement) {\n      return window.__miruroTvMoveFocus(1);\n    }\n    if (editable(el)) {\n      reportEditable(el);\n      return true;\n    }\n    el.click();\n    return true;\n  };\n  window.__miruroTvFocusAfter = function(el) {\n    var form = el.form || (el.closest ? el.closest('form') : null);\n    if (form) {\n      var submit = Array.prototype.filter.call(\n        form.querySelectorAll(\n          'button[type=\"submit\"],input[type=\"submit\"],button:not([type]),.submit,[role=\"button\"],[onclick]'\n        ),\n        visible\n      )[0];\n      if (submit) return focusControl(submit);\n    }\n    var items = controls();\n    var index = items.indexOf(el);\n    if (index >= 0 && index < items.length - 1) {\n      return focusControl(items[index + 1]);\n    }\n    el.blur();\n    return false;\n  };\n})();\n", new C6020y(webView, i8));
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7738q m493a;
        C3679c c3679c;
        String str;
        final InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        final InterfaceC5122Z interfaceC5122Z4;
        boolean z8;
        boolean z9;
        boolean z10;
        final C5973a1 c5973a1;
        boolean z11;
        Object obj3;
        Object obj4;
        Object obj5;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        C5136g0 c5136g0;
        InterfaceC0192F0 interfaceC0192F0;
        C5112U c5112u = C5145l.f20694a;
        C7735n c7735n = C7735n.f31624m;
        C0900B c0900b = C0900B.f3255a;
        Object obj6 = this.f23491A;
        Object obj7 = this.f23505z;
        Object obj8 = this.f23503x;
        Object obj9 = this.f23498s;
        Object obj10 = this.f23502w;
        Object obj11 = this.f23499t;
        InterfaceC5122Z interfaceC5122Z9 = this.f23501v;
        Object obj12 = this.f23504y;
        Object obj13 = this.f23500u;
        switch (this.f23492m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q.m8487E()) {
                    FillElement fillElement = AbstractC6079e.f24408c;
                    c5155q.m8506Y(463395130);
                    if (((C3679c) obj13).m6847i()) {
                        m493a = c7735n;
                    } else {
                        WeakHashMap weakHashMap = C0194G0.f664w;
                        m493a = AbstractC0200J0.m493a(c7735n, C0222c.m557f(c5155q).f675k);
                    }
                    c5155q.m8536q(false);
                    InterfaceC7738q mo483j = fillElement.mo483j(m493a);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i8 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    C6076b c6076b = C6076b.f24403a;
                    C5130d0 c5130d0 = (C5130d0) interfaceC5122Z9;
                    Integer valueOf = Integer.valueOf(c5130d0.m8389f());
                    String str2 = this.f23496q;
                    c5155q.m8504W(-385239126, c5155q.m8489G(str2, valueOf));
                    c5155q.m8506Y(-1224400529);
                    boolean m8520g = c5155q.m8520g(str2) | c5155q.m8520g(c5130d0);
                    InterfaceC5122Z interfaceC5122Z10 = this.f23493n;
                    boolean m8520g2 = m8520g | c5155q.m8520g(interfaceC5122Z10);
                    InterfaceC5122Z interfaceC5122Z11 = this.f23494o;
                    boolean m8520g3 = m8520g2 | c5155q.m8520g(interfaceC5122Z11);
                    InterfaceC5122Z interfaceC5122Z12 = this.f23495p;
                    C3679c c3679c2 = (C3679c) obj13;
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj10;
                    boolean m8520g4 = m8520g3 | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8520g(c3679c2) | c5155q.m8520g(interfaceC5042c);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj8;
                    boolean m8520g5 = m8520g4 | c5155q.m8520g(interfaceC5042c2);
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj12;
                    boolean m8520g6 = m8520g5 | c5155q.m8520g(interfaceC5042c3);
                    InterfaceC5122Z interfaceC5122Z13 = this.f23497r;
                    InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) obj9;
                    InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) obj11;
                    boolean m8520g7 = m8520g6 | c5155q.m8520g(interfaceC5122Z13) | c5155q.m8520g(interfaceC5122Z14) | c5155q.m8520g(interfaceC5122Z15);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g7 || m8497O == c5112u) {
                        c3679c = c3679c2;
                        m8497O = new C5928E(str2, c5130d0, c3679c, interfaceC5122Z10, interfaceC5122Z11, interfaceC5122Z12, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5122Z13, interfaceC5122Z14, interfaceC5122Z15);
                        str = str2;
                        interfaceC5122Z = interfaceC5122Z10;
                        interfaceC5122Z2 = interfaceC5122Z11;
                        interfaceC5122Z3 = interfaceC5122Z12;
                        interfaceC5122Z4 = interfaceC5122Z13;
                        c5155q.m8525i0(m8497O);
                    } else {
                        interfaceC5122Z4 = interfaceC5122Z13;
                        str = str2;
                        interfaceC5122Z2 = interfaceC5122Z11;
                        interfaceC5122Z = interfaceC5122Z10;
                        interfaceC5122Z3 = interfaceC5122Z12;
                        c3679c = c3679c2;
                    }
                    InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) m8497O;
                    boolean m8520g8 = c5155q.m8520g(interfaceC5122Z4) | AbstractC10303E.m16445I(c5155q, false, -1746271574, interfaceC5122Z);
                    Object m8497O2 = c5155q.m8497O();
                    Object obj14 = m8497O2;
                    if (m8520g8 || m8497O2 == c5112u) {
                        C3874d1 c3874d1 = new C3874d1(interfaceC5122Z, interfaceC5122Z4, 6);
                        c5155q.m8525i0(c3874d1);
                        obj14 = c3874d1;
                    }
                    c5155q.m8536q(false);
                    AbstractC6102a.m10280a(interfaceC5042c4, fillElement, (InterfaceC5042c) obj14, null, c5155q, 48, 20);
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, false, -384712624, interfaceC5122Z2)).booleanValue() || ((EnumC6018x) interfaceC5122Z3.getValue()) != null) {
                        EnumC6018x enumC6018x = (EnumC6018x) interfaceC5122Z3.getValue();
                        c5155q.m8506Y(-1224400529);
                        boolean m8520g9 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(str) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(c5130d0);
                        Object m8497O3 = c5155q.m8497O();
                        if (m8520g9 || m8497O3 == c5112u) {
                            m8497O3 = new C2409e3(str, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, c5130d0, 3);
                            c5155q.m8525i0(m8497O3);
                        }
                        z8 = false;
                        c5155q.m8536q(false);
                        AbstractC5944M.m9841b(enumC6018x, (InterfaceC5040a) m8497O3, c5155q, 0);
                    } else {
                        z8 = false;
                    }
                    c5155q.m8536q(z8);
                    c5155q.m8506Y(-384668600);
                    if (!c3679c.m6847i() || (c5973a1 = (C5973a1) interfaceC5122Z4.getValue()) == null) {
                        z9 = false;
                    } else {
                        c5155q.m8506Y(-1746271574);
                        boolean m8520g10 = c5155q.m8520g(interfaceC5122Z4) | c5155q.m8520g(c5973a1) | c5155q.m8520g(interfaceC5122Z);
                        Object m8497O4 = c5155q.m8497O();
                        Object obj15 = m8497O4;
                        if (m8520g10 || m8497O4 == c5112u) {
                            C3510a c3510a = new C3510a(c5973a1, interfaceC5122Z4, interfaceC5122Z, 12);
                            c5155q.m8525i0(c3510a);
                            obj15 = c3510a;
                        }
                        InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) obj15;
                        boolean m8520g11 = c5155q.m8520g(interfaceC5122Z) | AbstractC10303E.m16445I(c5155q, false, -1746271574, interfaceC5122Z4) | c5155q.m8520g(c5973a1);
                        Object m8497O5 = c5155q.m8497O();
                        if (m8520g11 || m8497O5 == c5112u) {
                            z11 = false;
                            final boolean z12 = false ? 1 : 0;
                            InterfaceC5040a interfaceC5040a = new InterfaceC5040a() { // from class: a5.H
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    C0900B c0900b2 = C0900B.f3255a;
                                    C5973a1 c5973a12 = c5973a1;
                                    InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z;
                                    InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z4;
                                    switch (z12) {
                                        case 0:
                                            Set set = AbstractC5944M.f23518a;
                                            interfaceC5122Z17.setValue(null);
                                            WebView webView = (WebView) interfaceC5122Z16.getValue();
                                            if (webView != null) {
                                                webView.evaluateJavascript(AbstractC5944M.m9848i(c5973a12.f23694a, 16, c5973a12.f23697d), null);
                                                break;
                                            }
                                            break;
                                        default:
                                            Set set2 = AbstractC5944M.f23518a;
                                            WebView webView2 = (WebView) interfaceC5122Z17.getValue();
                                            interfaceC5122Z16.setValue(null);
                                            if (webView2 != null) {
                                                webView2.evaluateJavascript(AbstractC5944M.m9848i(c5973a12.f23694a, 8, c5973a12.f23697d), new C6020y(webView2, 2));
                                                break;
                                            }
                                            break;
                                    }
                                    return c0900b2;
                                }
                            };
                            c5155q.m8525i0(interfaceC5040a);
                            obj3 = interfaceC5040a;
                        } else {
                            z11 = false;
                            obj3 = m8497O5;
                        }
                        InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj3;
                        boolean m8520g12 = c5155q.m8520g(interfaceC5122Z4) | AbstractC10303E.m16445I(c5155q, z11, -1746271574, interfaceC5122Z) | c5155q.m8520g(c5973a1);
                        Object m8497O6 = c5155q.m8497O();
                        Object obj16 = m8497O6;
                        if (m8520g12 || m8497O6 == c5112u) {
                            final int i9 = 1;
                            InterfaceC5040a interfaceC5040a3 = new InterfaceC5040a() { // from class: a5.H
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    C0900B c0900b2 = C0900B.f3255a;
                                    C5973a1 c5973a12 = c5973a1;
                                    InterfaceC5122Z interfaceC5122Z16 = interfaceC5122Z4;
                                    InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z;
                                    switch (i9) {
                                        case 0:
                                            Set set = AbstractC5944M.f23518a;
                                            interfaceC5122Z17.setValue(null);
                                            WebView webView = (WebView) interfaceC5122Z16.getValue();
                                            if (webView != null) {
                                                webView.evaluateJavascript(AbstractC5944M.m9848i(c5973a12.f23694a, 16, c5973a12.f23697d), null);
                                                break;
                                            }
                                            break;
                                        default:
                                            Set set2 = AbstractC5944M.f23518a;
                                            WebView webView2 = (WebView) interfaceC5122Z17.getValue();
                                            interfaceC5122Z16.setValue(null);
                                            if (webView2 != null) {
                                                webView2.evaluateJavascript(AbstractC5944M.m9848i(c5973a12.f23694a, 8, c5973a12.f23697d), new C6020y(webView2, 2));
                                                break;
                                            }
                                            break;
                                    }
                                    return c0900b2;
                                }
                            };
                            c5155q.m8525i0(interfaceC5040a3);
                            obj16 = interfaceC5040a3;
                        }
                        InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) obj16;
                        z9 = false;
                        c5155q.m8536q(false);
                        AbstractC7972S3.m13591f(c5973a1, interfaceC5042c5, interfaceC5040a2, interfaceC5040a4, (InterfaceC5040a) obj6, c5155q, 0);
                    }
                    if (((Boolean) AbstractC10303E.m16465s(c5155q, z9, -384611806, interfaceC5122Z14)).booleanValue() && !((Boolean) interfaceC5122Z2.getValue()).booleanValue() && ((EnumC6018x) interfaceC5122Z3.getValue()) == null) {
                        c5155q.m8506Y(-1746271574);
                        boolean m8520g13 = c5155q.m8520g(interfaceC5122Z14) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(str);
                        Object m8497O7 = c5155q.m8497O();
                        Object obj17 = m8497O7;
                        if (m8520g13 || m8497O7 == c5112u) {
                            C2492k2 c2492k2 = new C2492k2(str, interfaceC5122Z14, interfaceC5122Z, 12);
                            c5155q.m8525i0(c2492k2);
                            obj17 = c2492k2;
                        }
                        InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) obj17;
                        boolean m16445I = AbstractC10303E.m16445I(c5155q, false, 5004770, interfaceC5122Z14);
                        Object m8497O8 = c5155q.m8497O();
                        Object obj18 = m8497O8;
                        if (m16445I || m8497O8 == c5112u) {
                            C4770F c4770f = new C4770F(22, interfaceC5122Z14);
                            c5155q.m8525i0(c4770f);
                            obj18 = c4770f;
                        }
                        c5155q.m8536q(false);
                        z10 = false;
                        AbstractC5944M.m9840a(interfaceC5040a5, (InterfaceC5040a) obj18, AbstractC6075a.m10201l(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 0.92f), 0.0f, 0.0f, 0.0f, 16, 7), c5155q, 0);
                    } else {
                        z10 = false;
                    }
                    c5155q.m8536q(z10);
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                    AbstractC4362g2.m7468c((InterfaceC5040a) obj7, AbstractC3692p.m6856a(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31601o), c3679c.m6840b()), m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q, 0, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC5998n.f23801a, c5155q, 196608, 20);
                    c5155q.m8536q(true);
                    break;
                } else {
                    c5155q.m8500S();
                    break;
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q2.m8487E()) {
                    InterfaceC5122Z interfaceC5122Z16 = this.f23493n;
                    String str3 = (String) interfaceC5122Z16.getValue();
                    InterfaceC5122Z interfaceC5122Z17 = this.f23494o;
                    Boolean bool = (Boolean) interfaceC5122Z17.getValue();
                    bool.booleanValue();
                    C5136g0 c5136g02 = (C5136g0) obj13;
                    String str4 = (String) c5136g02.getValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g14 = c5155q2.m8520g(interfaceC5122Z16) | c5155q2.m8520g(interfaceC5122Z17);
                    InterfaceC5122Z interfaceC5122Z18 = this.f23495p;
                    boolean m8520g15 = m8520g14 | c5155q2.m8520g(interfaceC5122Z18);
                    String str5 = this.f23496q;
                    boolean m8520g16 = m8520g15 | c5155q2.m8520g(str5);
                    InterfaceC5122Z interfaceC5122Z19 = this.f23497r;
                    InterfaceC5122Z interfaceC5122Z20 = (InterfaceC5122Z) obj9;
                    boolean m8520g17 = m8520g16 | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8520g(interfaceC5122Z20);
                    Object m8497O9 = c5155q2.m8497O();
                    if (m8520g17 || m8497O9 == c5112u) {
                        obj4 = obj7;
                        obj5 = obj8;
                        m8497O9 = new C8211r0(this.f23496q, this.f23493n, interfaceC5122Z17, interfaceC5122Z18, interfaceC5122Z19, interfaceC5122Z20, null);
                        interfaceC5122Z5 = interfaceC5122Z17;
                        interfaceC5122Z6 = interfaceC5122Z18;
                        interfaceC5122Z7 = interfaceC5122Z19;
                        interfaceC5122Z8 = interfaceC5122Z20;
                        c5155q2.m8525i0(m8497O9);
                    } else {
                        obj4 = obj7;
                        obj5 = obj8;
                        interfaceC5122Z8 = interfaceC5122Z20;
                        interfaceC5122Z7 = interfaceC5122Z19;
                        interfaceC5122Z6 = interfaceC5122Z18;
                        interfaceC5122Z5 = interfaceC5122Z17;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8588i(str3, bool, str4, (InterfaceC5044e) m8497O9, c5155q2);
                    C0911j c0911j = (C0911j) ((InterfaceC5122Z) obj12).getValue();
                    String str6 = (String) c5136g02.getValue();
                    c5155q2.m8506Y(-1224400529);
                    boolean m8520g18 = c5155q2.m8520g(c5136g02) | c5155q2.m8520g((C5132e0) interfaceC5122Z9) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(str5) | c5155q2.m8520g(interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z8);
                    Object m8497O10 = c5155q2.m8497O();
                    if (m8520g18 || m8497O10 == c5112u) {
                        c5136g0 = c5136g02;
                        m8497O10 = new C8221s0(this.f23496q, (InterfaceC5122Z) obj12, c5136g0, (C5132e0) interfaceC5122Z9, interfaceC5122Z6, interfaceC5122Z7, interfaceC5122Z8, null);
                        c5155q2.m8525i0(m8497O10);
                    } else {
                        c5136g0 = c5136g02;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8586h(c0911j, str6, (InterfaceC5044e) m8497O10, c5155q2);
                    String str7 = (String) c5136g0.getValue();
                    c5155q2.m8506Y(-1224400529);
                    InterfaceC6230w interfaceC6230w = (InterfaceC6230w) obj10;
                    boolean m8520g19 = c5155q2.m8520g(str5) | c5155q2.m8524i(interfaceC6230w) | c5155q2.m8520g((InterfaceC5122Z) obj11) | c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(interfaceC5122Z7) | c5155q2.m8520g(interfaceC5122Z8);
                    Object m8497O11 = c5155q2.m8497O();
                    if (m8520g19 || m8497O11 == c5112u) {
                        m8497O11 = new C8231t0((InterfaceC6230w) obj10, this.f23496q, (InterfaceC5122Z) obj11, interfaceC5122Z5, (InterfaceC5122Z) obj4, interfaceC5122Z6, interfaceC5122Z7, interfaceC5122Z8, null);
                        c5155q2.m8525i0(m8497O11);
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8586h(str7, interfaceC6230w, (InterfaceC5044e) m8497O11, c5155q2);
                    Boolean bool2 = (Boolean) interfaceC5122Z5.getValue();
                    bool2.booleanValue();
                    C5128c0 c5128c0 = (C5128c0) obj5;
                    Float valueOf2 = Float.valueOf(c5128c0.m8386f());
                    InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) obj6;
                    WebView webView = (WebView) interfaceC5122Z21.getValue();
                    c5155q2.m8506Y(-1746271574);
                    boolean m8520g20 = c5155q2.m8520g(interfaceC5122Z5) | c5155q2.m8520g(c5128c0);
                    Object m8497O12 = c5155q2.m8497O();
                    Object obj19 = m8497O12;
                    if (m8520g20 || m8497O12 == c5112u) {
                        C8241u0 c8241u0 = new C8241u0(null, interfaceC5122Z21, interfaceC5122Z5, c5128c0);
                        c5155q2.m8525i0(c8241u0);
                        obj19 = c8241u0;
                    }
                    c5155q2.m8536q(false);
                    AbstractC5157r.m8588i(bool2, valueOf2, webView, (InterfaceC5044e) obj19, c5155q2);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) != 2 || !c5155q3.m8487E()) {
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, C10548x.f44714b, AbstractC10513V.f44630a);
                    c5155q3.m8506Y(-1244288244);
                    InterfaceC5122Z interfaceC5122Z22 = this.f23493n;
                    if (((Boolean) interfaceC5122Z22.getValue()).booleanValue()) {
                        interfaceC0192F0 = new C0195H();
                    } else {
                        WeakHashMap weakHashMap2 = C0194G0.f664w;
                        interfaceC0192F0 = C0222c.m557f(c5155q3).f675k;
                    }
                    c5155q3.m8536q(false);
                    InterfaceC7738q m493a2 = AbstractC0200J0.m493a(m10176b, interfaceC0192F0);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                    int i10 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m493a2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j2);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i10))) {
                        AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c2);
                    StreamItem streamItem = (StreamItem) obj13;
                    C9132P2 c9132p2 = (C9132P2) obj9;
                    C9181U7 c9181u7 = (C9181U7) obj8;
                    AbstractC6689e.m11934C(((Boolean) interfaceC5122Z22.getValue()).booleanValue(), AbstractC0165m.m388K(AbstractC6079e.m10214e(c7735n, 1.0f)), AbstractC6929b.m12224b(1593307537, new C5282L1((InterfaceC5042c) obj10, interfaceC5122Z22, this.f23494o, this.f23495p, this.f23497r, (C5130d0) interfaceC5122Z9, (C5130d0) obj6, (Context) obj12, streamItem, this.f23496q, (List) obj11, c9132p2, (C9180U6) obj7, c9181u7), c5155q3), AbstractC6929b.m12224b(-1483380142, new C9925l0(c9132p2, c9181u7, streamItem), c5155q3), c5155q3, 3456);
                    c5155q3.m8536q(true);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C5940K(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d0, C5130d0 c5130d02, Context context, StreamItem streamItem, String str, List list, C9132P2 c9132p2, C9180U6 c9180u6, C9181U7 c9181u7) {
        this.f23493n = interfaceC5122Z;
        this.f23500u = streamItem;
        this.f23498s = c9132p2;
        this.f23499t = list;
        this.f23503x = c9181u7;
        this.f23502w = interfaceC5042c;
        this.f23494o = interfaceC5122Z2;
        this.f23495p = interfaceC5122Z3;
        this.f23497r = interfaceC5122Z4;
        this.f23496q = str;
        this.f23504y = context;
        this.f23501v = c5130d0;
        this.f23505z = c9180u6;
        this.f23491A = c5130d02;
    }

    public C5940K(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, String str, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC6230w interfaceC6230w, InterfaceC5122Z interfaceC5122Z6, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z7, InterfaceC5122Z interfaceC5122Z8, InterfaceC5122Z interfaceC5122Z9) {
        this.f23493n = interfaceC5122Z;
        this.f23494o = interfaceC5122Z2;
        this.f23495p = interfaceC5122Z3;
        this.f23496q = str;
        this.f23497r = interfaceC5122Z4;
        this.f23498s = interfaceC5122Z5;
        this.f23500u = c5136g0;
        this.f23501v = c5132e0;
        this.f23502w = interfaceC6230w;
        this.f23499t = interfaceC5122Z6;
        this.f23503x = c5128c0;
        this.f23504y = interfaceC5122Z7;
        this.f23505z = interfaceC5122Z8;
        this.f23491A = interfaceC5122Z9;
    }
}
