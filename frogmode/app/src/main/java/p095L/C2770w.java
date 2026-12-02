package p095L;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.media.MediaCodec;
import android.media.session.MediaController;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.BinderC6043g;
import android.support.v4.media.session.C6044h;
import android.support.v4.media.session.C6045i;
import android.support.v4.media.session.C6048l;
import android.support.v4.media.session.C6049m;
import android.support.v4.media.session.C6050n;
import android.support.v4.media.session.C6051o;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6230w;
import androidx.mediarouter.app.C6266p;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.C0158f;
import p017C.C0399L;
import p021C3.AbstractC0449a;
import p026D.C0478A;
import p038E3.C0745F;
import p038E3.C0776f0;
import p040E5.C0872H;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p041E6.EnumC0909h;
import p042E7.C0937j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p057G4.AbstractC1258P;
import p057G4.C1297z;
import p058G5.C1305h;
import p062H0.AbstractC1383g0;
import p062H0.C1351G;
import p064H2.C1426f;
import p066H4.C1467t;
import p068H7.C1497g;
import p083J5.AbstractC1929a;
import p083J5.C1934f;
import p083J5.C1940l;
import p083J5.C1951w;
import p083J5.InterfaceC1941m;
import p093K6.InterfaceC2717d;
import p101L5.C2962d;
import p101L5.C2967i;
import p102L6.EnumC2975a;
import p106M1.C2996a;
import p109M4.C3057n0;
import p117N4.C3173d;
import p118N5.InterfaceC3191k;
import p125O4.C3347Y1;
import p126O5.C3474a;
import p129P.AbstractC3489c;
import p131P1.C3491a;
import p131P1.C3492b;
import p134P5.AbstractC3556s;
import p137Q0.C3616L;
import p137Q0.C3625f;
import p162T.C4308U2;
import p170U.C4632s;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p174U3.AbstractC4759u;
import p184V4.C5000n1;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p189W0.C5176B;
import p189W0.C5197k;
import p189W0.InterfaceC5196j;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p195W6.C5438e;
import p199X1.AbstractC5619b;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p283g6.C7516d;
import p283g6.InterfaceC7513a;
import p293h7.C7691l;
import p301i6.AbstractC8318Q;
import p322k7.C9528m0;
import p384s.C10818I;
import p388s3.InterfaceC10876a;
import p388s3.InterfaceC10877b;
import p403u3.C11272S;
import p411v3.C11531w;
import p415w.EnumC11677k0;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;
import p432y.C11973S;
import p432y.C11979V;
import p432y.InterfaceC11987Z;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;
import p449z7.InterfaceC12489j;

/* renamed from: L.w */
/* loaded from: classes3.dex */
public final class C2770w implements InterfaceC3191k, InterfaceC1941m, InterfaceC12489j, InterfaceC7513a, InterfaceC10876a, InterfaceC11987Z, InterfaceC4717v {

    /* renamed from: m */
    public final /* synthetic */ int f9797m;

    /* renamed from: n */
    public Object f9798n;

    /* renamed from: o */
    public Object f9799o;

    public /* synthetic */ C2770w(int i8, Object obj) {
        this.f9797m = i8;
        this.f9799o = obj;
    }

    /* renamed from: H */
    public static void m5031H(C2770w c2770w, long j8) {
        c2770w.m5051i(Long.valueOf(j8), "exo_len");
    }

    /* renamed from: I */
    public static String m5032I(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: L */
    public static String m5033L(C2770w c2770w) {
        StringBuilder sb = new StringBuilder("com.google.android.gms.cast.CATEGORY_CAST");
        String str = (String) c2770w.f9798n;
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            if (!upperCase.matches("[A-F0-9]+")) {
                throw new IllegalArgumentException("Invalid application ID: ".concat(str));
            }
            sb.append("/");
            sb.append(upperCase);
        }
        List<String> list = (List) c2770w.f9799o;
        if (list != null) {
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must specify at least one namespace");
            }
            if (str == null) {
                sb.append("/");
            }
            sb.append("/");
            boolean z8 = true;
            for (String str2 : list) {
                AbstractC1929a.m3972c(str2);
                if (!z8) {
                    sb.append(",");
                }
                if (!AbstractC1929a.f6965a.matcher(str2).matches()) {
                    StringBuilder sb2 = new StringBuilder(str2.length());
                    for (int i8 = 0; i8 < str2.length(); i8++) {
                        char charAt = str2.charAt(i8);
                        if ((charAt < 'A' || charAt > 'Z') && ((charAt < 'a' || charAt > 'z') && !((charAt >= '0' && charAt <= '9') || charAt == '_' || charAt == '-' || charAt == '.' || charAt == ':'))) {
                            sb2.append(String.format("%%%04x", Integer.valueOf(charAt)));
                        } else {
                            sb2.append(charAt);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                z8 = false;
            }
        }
        if (str == null && list == null) {
            sb.append("/");
        }
        if (list == null) {
            sb.append("/");
        }
        sb.append("//ALLOW_IPV6");
        return sb.toString();
    }

    /* renamed from: q */
    public static C2770w m5034q(InterfaceC6230w interfaceC6230w) {
        return new C2770w(interfaceC6230w, ((InterfaceC6210d0) interfaceC6230w).mo3696g());
    }

    /* renamed from: w */
    public static int m5035w(int i8, int i9) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            i10++;
            if (i10 == i9) {
                i11++;
                i10 = 0;
            } else if (i10 > i9) {
                i11++;
                i10 = 1;
            }
        }
        return i10 + 1 > i9 ? i11 + 1 : i11;
    }

    /* renamed from: A */
    public boolean m5036A(View view) {
        C0745F c0745f = (C0745F) this.f9798n;
        int m1618d = c0745f.m1618d();
        int m1617c = c0745f.m1617c();
        int m1616b = c0745f.m1616b(view);
        int m1615a = c0745f.m1615a(view);
        C0776f0 c0776f0 = (C0776f0) this.f9799o;
        c0776f0.f2736b = m1618d;
        c0776f0.f2737c = m1617c;
        c0776f0.f2738d = m1616b;
        c0776f0.f2739e = m1615a;
        c0776f0.f2735a = 24579;
        return c0776f0.m1776a();
    }

    /* renamed from: B */
    public int m5037B(int i8) {
        InterfaceC0997J m5059s = m5059s();
        C1351G c1351g = (C1351G) this.f9798n;
        return m5059s.mo461a((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2873m(), i8);
    }

    /* renamed from: C */
    public int m5038C(int i8) {
        InterfaceC0997J m5059s = m5059s();
        C1351G c1351g = (C1351G) this.f9798n;
        return m5059s.mo466f((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2873m(), i8);
    }

    /* renamed from: D */
    public int m5039D(int i8) {
        InterfaceC0997J m5059s = m5059s();
        C1351G c1351g = (C1351G) this.f9798n;
        return m5059s.mo468h((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2873m(), i8);
    }

    /* renamed from: E */
    public int m5040E(int i8) {
        InterfaceC0997J m5059s = m5059s();
        C1351G c1351g = (C1351G) this.f9798n;
        return m5059s.mo464d((AbstractC1383g0) c1351g.f4651J.f4809d, c1351g.m2873m(), i8);
    }

    /* renamed from: F */
    public void m5041F(int i8, String str, Set set) {
        Object m7903z;
        AbstractC5444k.m9028h(str, "sessionId");
        if (((C1297z) this.f9799o) != null) {
            return;
        }
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "";
        }
        if (AbstractC7049p.m12354c1(str2)) {
            str2 = "this TV";
        }
        String str3 = "Frog Anime on " + ((Object) str2);
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceName(str3);
        nsdServiceInfo.setServiceType("_anilili._tcp.");
        nsdServiceInfo.setPort(i8);
        nsdServiceInfo.setAttribute("v", "1");
        nsdServiceInfo.setAttribute("id", str);
        nsdServiceInfo.setAttribute("svc", AbstractC1147p.m2306R0(set, ",", null, null, 0, null, null, 62));
        C9528m0 c9528m0 = AbstractC1258P.f4355a;
        AbstractC1258P.m2672a("mDNS registering \"" + str3 + "\" _anilili._tcp. port " + i8);
        C1297z c1297z = new C1297z(str3);
        this.f9799o = c1297z;
        try {
            ((NsdManager) this.f9798n).registerService(nsdServiceInfo, 1, c1297z);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            this.f9799o = null;
            C9528m0 c9528m02 = AbstractC1258P.f4355a;
            AbstractC1258P.m2672a("mDNS registerService threw: ".concat(m1988a.getClass().getSimpleName()));
            C3057n0.f11008a.m5419t("Pairing advertisement could not start", m1988a);
        }
    }

    /* renamed from: G */
    public void m5042G(C6266p c6266p) {
        if (c6266p == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (!((Set) this.f9799o).add(c6266p)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        c6266p.m10668f(handler);
        C6044h c6044h = (C6044h) this.f9798n;
        c6044h.f24090a.registerCallback(c6266p.f25165a, handler);
        synchronized (c6044h.f24091b) {
            if (c6044h.f24094e.m9952a() != null) {
                BinderC6043g binderC6043g = new BinderC6043g(c6266p);
                c6044h.f24093d.put(c6266p, binderC6043g);
                c6266p.f25167c = binderC6043g;
                try {
                    c6044h.f24094e.m9952a().mo9963C(binderC6043g);
                    c6266p.m10667e(13, null, null);
                } catch (RemoteException e3) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e3);
                }
            } else {
                c6266p.f25167c = null;
                c6044h.f24092c.add(c6266p);
            }
        }
    }

    /* renamed from: J */
    public void m5043J(C6266p c6266p) {
        if (c6266p == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        if (!((Set) this.f9799o).remove(c6266p)) {
            Log.w("MediaControllerCompat", "the callback has never been registered");
            return;
        }
        try {
            ((C6044h) this.f9798n).m10011b(c6266p);
        } finally {
            c6266p.m10668f(null);
        }
    }

    /* renamed from: K */
    public void m5044K(InterfaceC0997J interfaceC0997J) {
        ((C5136g0) this.f9799o).setValue(interfaceC0997J);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: a */
    public EGLSurface mo5045a(EGLDisplay eGLDisplay, Object obj, int i8, boolean z8) {
        return ((C11272S) this.f9798n).mo5045a(eGLDisplay, obj, i8, z8);
    }

    @Override // p118N5.InterfaceC3191k
    public void accept(Object obj, Object obj2) {
        C1951w c1951w = (C1951w) obj;
        C7516d c7516d = (C7516d) obj2;
        AbstractC3556s.m6546g("Not active connection", ((C0872H) this.f9798n).f3083E != 1);
        C1934f c1934f = (C1934f) c1951w.m11621e();
        String str = (String) this.f9799o;
        Parcel m9630k0 = c1934f.m9630k0();
        m9630k0.writeString(str);
        c1934f.m9628Q1(m9630k0, 12);
        C1934f c1934f2 = (C1934f) c1951w.m11621e();
        Parcel m9630k02 = c1934f2.m9630k0();
        m9630k02.writeString(str);
        c1934f2.m9628Q1(m9630k02, 11);
        c7516d.m13036b(null);
    }

    @Override // p388s3.InterfaceC10876a
    /* renamed from: b */
    public AbstractC8318Q mo5046b(int i8) {
        AbstractC8318Q mo5046b = ((InterfaceC10876a) this.f9798n).mo5046b(i8);
        AbstractC5444k.m9027g(mo5046b, "getSupportedSampleMimeTypes(...)");
        return mo5046b;
    }

    @Override // p283g6.InterfaceC7513a
    /* renamed from: c */
    public void mo2192c(C0478A c0478a) {
        ((Map) ((C11272S) this.f9799o).f47927o).remove((C7516d) this.f9798n);
    }

    @Override // p432y.InterfaceC11987Z
    /* renamed from: d */
    public Object mo5047d(C11979V c11979v, C11973S c11973s) {
        Object m7676b = ((C4632s) this.f9799o).m7676b(EnumC11677k0.f49444n, new C1467t(this, c11979v, (InterfaceC2717d) null), c11973s);
        return m7676b == EnumC2975a.f10724m ? m7676b : C0900B.f3255a;
    }

    @Override // p388s3.InterfaceC10876a
    /* renamed from: e */
    public InterfaceC10877b mo5048e(String str) {
        AbstractC5444k.m9028h(str, "path");
        return new C3347Y1(((InterfaceC10876a) this.f9798n).mo5048e(str), (InterfaceC5042c) this.f9799o);
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: f */
    public void mo435f(C0937j c0937j, IOException iOException) {
        switch (this.f9797m) {
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h(c0937j, "call");
                ((C7691l) this.f9798n).mo623k(AbstractC4759u.m7903z(iOException));
                break;
            default:
                AbstractC5444k.m9028h(c0937j, "call");
                ((C7691l) this.f9798n).mo623k(AbstractC4759u.m7903z(iOException));
                break;
        }
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: g */
    public EGLContext mo5049g(EGLDisplay eGLDisplay, int i8, int[] iArr) {
        if (((EGLContext) this.f9799o) == null) {
            this.f9799o = ((C11272S) this.f9798n).mo5049g(eGLDisplay, i8, iArr);
        }
        return (EGLContext) this.f9799o;
    }

    /* renamed from: h */
    public C5176B m5050h(List list) {
        InterfaceC5196j interfaceC5196j;
        Exception e3;
        InterfaceC5196j interfaceC5196j2;
        try {
            int size = list.size();
            int i8 = 0;
            interfaceC5196j = null;
            while (i8 < size) {
                try {
                    interfaceC5196j2 = (InterfaceC5196j) list.get(i8);
                } catch (Exception e8) {
                    e3 = e8;
                }
                try {
                    interfaceC5196j2.mo5030a((C5197k) this.f9799o);
                    i8++;
                    interfaceC5196j = interfaceC5196j2;
                } catch (Exception e9) {
                    e3 = e9;
                    interfaceC5196j = interfaceC5196j2;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((C1426f) ((C5197k) this.f9799o).f20938f).m3116i());
                    sb2.append(", composition=");
                    sb2.append(((C5197k) this.f9799o).m8680h());
                    sb2.append(", selection=");
                    C5197k c5197k = (C5197k) this.f9799o;
                    sb2.append((Object) C3616L.m6722g(AbstractC3489c.m6471m(c5197k.f20934b, c5197k.f20935c)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    AbstractC1147p.m2305Q0(list, sb, new C5000n1(interfaceC5196j, 3, this), 60);
                    String sb3 = sb.toString();
                    AbstractC5444k.m9027g(sb3, "StringBuilder().apply(builderAction).toString()");
                    throw new RuntimeException(sb3, e3);
                }
            }
            C5197k c5197k2 = (C5197k) this.f9799o;
            c5197k2.getClass();
            C3625f c3625f = new C3625f(((C1426f) c5197k2.f20938f).toString(), null, 6);
            C5197k c5197k3 = (C5197k) this.f9799o;
            long m6471m = AbstractC3489c.m6471m(c5197k3.f20934b, c5197k3.f20935c);
            C3616L c3616l = C3616L.m6721f(((C5176B) this.f9798n).f20868b) ? null : new C3616L(m6471m);
            C5176B c5176b = new C5176B(c3625f, c3616l != null ? c3616l.f13121a : AbstractC3489c.m6471m(C3616L.m6719d(m6471m), C3616L.m6720e(m6471m)), ((C5197k) this.f9799o).m8680h());
            this.f9798n = c5176b;
            return c5176b;
        } catch (Exception e10) {
            interfaceC5196j = null;
            e3 = e10;
        }
    }

    /* renamed from: i */
    public void m5051i(Object obj, String str) {
        HashMap hashMap = (HashMap) this.f9798n;
        obj.getClass();
        hashMap.put(str, obj);
        ((ArrayList) this.f9799o).remove(str);
    }

    /* renamed from: j */
    public void m5052j(String str, PrintWriter printWriter) {
        C10818I c10818i = ((C3492b) this.f9799o).f12676b;
        if (c10818i.m17381f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (c10818i.m17381f() <= 0) {
                return;
            }
            if (c10818i.m17382g(0) != null) {
                throw new ClassCastException();
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c10818i.m17379d(0));
            printWriter.print(": ");
            throw null;
        }
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: k */
    public C4719w mo5053k(int i8, int i9, int i10) {
        return ((C11272S) this.f9798n).mo5053k(i8, i9, i10);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: l */
    public EGLSurface mo5054l(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        ((C11272S) this.f9798n).getClass();
        return AbstractC5619b.m9337j(eGLContext, eGLDisplay);
    }

    @Override // p172U1.InterfaceC4717v
    /* renamed from: m */
    public void mo5055m(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.f9799o;
        if (eGLContext != null) {
            AbstractC5619b.m9340m(eGLContext, eGLDisplay);
        }
    }

    /* renamed from: n */
    public View m5056n(int i8, int i9, int i10, int i11) {
        View m1685t;
        C0745F c0745f = (C0745F) this.f9798n;
        int m1618d = c0745f.m1618d();
        int m1617c = c0745f.m1617c();
        int i12 = i9 > i8 ? 1 : -1;
        View view = null;
        while (i8 != i9) {
            switch (c0745f.f2597a) {
                case 0:
                    m1685t = c0745f.f2598b.m1685t(i8);
                    break;
                default:
                    m1685t = c0745f.f2598b.m1685t(i8);
                    break;
            }
            int m1616b = c0745f.m1616b(m1685t);
            int m1615a = c0745f.m1615a(m1685t);
            C0776f0 c0776f0 = (C0776f0) this.f9799o;
            c0776f0.f2736b = m1618d;
            c0776f0.f2737c = m1617c;
            c0776f0.f2738d = m1616b;
            c0776f0.f2739e = m1615a;
            if (i10 != 0) {
                c0776f0.f2735a = i10;
                if (c0776f0.m1776a()) {
                    return m1685t;
                }
            }
            if (i11 != 0) {
                c0776f0.f2735a = i11;
                if (c0776f0.m1776a()) {
                    view = m1685t;
                }
            }
            i8 += i12;
        }
        return view;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E6.g, java.lang.Object] */
    /* renamed from: o */
    public InputMethodManager m5057o() {
        return (InputMethodManager) this.f9799o.getValue();
    }

    @Override // p449z7.InterfaceC12489j
    /* renamed from: p */
    public void mo445p(C0937j c0937j, C12476J c12476j) {
        switch (this.f9797m) {
            case AbstractC12295c.f51960e /* 15 */:
                C7691l c7691l = (C7691l) this.f9798n;
                AbstractC5444k.m9028h(c0937j, "call");
                try {
                    C1497g c1497g = (C1497g) this.f9799o;
                    try {
                        if (c12476j.m19739e()) {
                            AbstractC12477K abstractC12477K = c12476j.f52606s;
                            String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                            if (m19744m == null) {
                                m19744m = "";
                            }
                            c12476j.close();
                            c7691l.mo623k(m19744m);
                            return;
                        }
                        throw new IOException("HTTP " + c12476j.f52603p + " fetching " + ((C12505z) c1497g.f5254b));
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                } catch (Exception e3) {
                    c7691l.mo623k(AbstractC4759u.m7903z(e3));
                    return;
                }
            default:
                C7691l c7691l2 = (C7691l) this.f9798n;
                AbstractC5444k.m9028h(c0937j, "call");
                try {
                    String str = (String) this.f9799o;
                    try {
                        if (!c12476j.m19739e()) {
                            throw new IOException("HTTP " + c12476j.f52603p + " fetching " + str);
                        }
                        AbstractC12477K abstractC12477K2 = c12476j.f52606s;
                        C12468B mo2383i = abstractC12477K2 != null ? abstractC12477K2.mo2383i() : null;
                        if (!AbstractC5444k.m9023c(mo2383i != null ? mo2383i.f52511b : null, "video")) {
                            if (!AbstractC5444k.m9023c(mo2383i != null ? mo2383i.f52511b : null, "audio")) {
                                String m19744m2 = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                                if (m19744m2 == null) {
                                    m19744m2 = "";
                                }
                                c12476j.close();
                                c7691l2.mo623k(m19744m2);
                                return;
                            }
                        }
                        throw new IOException("Not a page (" + mo2383i + ") at " + str);
                    } finally {
                    }
                } catch (Exception e8) {
                    c7691l2.mo623k(AbstractC4759u.m7903z(e8));
                    return;
                }
        }
    }

    /* renamed from: r */
    public C11869z m5058r(String str) {
        Object m7903z;
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19714d();
        C1497g m19712b = c12472f.m19712b();
        C12476J m2010f = ((C12470D) this.f9798n).m19710b(m19712b).m2010f();
        Object obj = null;
        int i8 = m2010f.f52603p;
        if (i8 == 404) {
            m2010f.close();
            return null;
        }
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException(("ani.pm HTTP " + i8 + " for " + ((C12505z) m19712b.f5254b).m19787b()).toString());
            }
            try {
                C11862s c11862s = (C11862s) this.f9799o;
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                if (m19744m == null) {
                    m19744m = "";
                }
                Object m19040d = c11862s.m19040d(m19744m);
                m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                obj = m7903z;
            }
            C11869z c11869z = (C11869z) obj;
            m2010f.close();
            return c11869z;
        } finally {
        }
    }

    /* renamed from: s */
    public InterfaceC0997J m5059s() {
        return (InterfaceC0997J) ((C5136g0) this.f9799o).getValue();
    }

    /* renamed from: t */
    public MotionEvent m5060t() {
        return (MotionEvent) this.f9799o;
    }

    public String toString() {
        int lastIndexOf;
        switch (this.f9797m) {
            case 20:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                InterfaceC6230w interfaceC6230w = (InterfaceC6230w) this.f9798n;
                if (interfaceC6230w == null) {
                    sb.append("null");
                } else {
                    String simpleName = interfaceC6230w.getClass().getSimpleName();
                    if (simpleName.length() <= 0 && (lastIndexOf = (simpleName = interfaceC6230w.getClass().getName()).lastIndexOf(46)) > 0) {
                        simpleName = simpleName.substring(lastIndexOf + 1);
                    }
                    sb.append(simpleName);
                    sb.append('{');
                    sb.append(Integer.toHexString(System.identityHashCode(interfaceC6230w)));
                }
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public List m5061u() {
        return (ArrayList) this.f9798n;
    }

    @Override // p083J5.InterfaceC1941m
    /* renamed from: v */
    public void mo1082v(String str, long j8, int i8, C2967i c2967i, long j9, long j10) {
        ((C1940l) this.f9799o).f6982g = null;
        InterfaceC1941m interfaceC1941m = (InterfaceC1941m) this.f9798n;
        if (interfaceC1941m != null) {
            interfaceC1941m.mo1082v(str, j8, i8, c2967i, j9, j10);
        }
    }

    /* renamed from: x */
    public C6048l m5062x() {
        MediaController.TransportControls transportControls = ((C6044h) this.f9798n).f24090a.getTransportControls();
        int i8 = Build.VERSION.SDK_INT;
        return i8 >= 29 ? new C6051o(transportControls) : i8 >= 24 ? new C6050n(transportControls) : i8 >= 23 ? new C6049m(transportControls) : new C6048l(transportControls);
    }

    /* renamed from: y */
    public void m5063y() {
        ((SparseIntArray) this.f9798n).clear();
    }

    @Override // p083J5.InterfaceC1941m
    /* renamed from: z */
    public void mo1085z(String str, long j8, long j9, long j10) {
        InterfaceC1941m interfaceC1941m = (InterfaceC1941m) this.f9798n;
        if (interfaceC1941m != null) {
            interfaceC1941m.mo1085z(str, j8, j9, j10);
        }
    }

    public /* synthetic */ C2770w(C0872H c0872h, String str, C1305h c1305h) {
        this.f9797m = 4;
        this.f9798n = c0872h;
        this.f9799o = str;
    }

    public /* synthetic */ C2770w(Object obj, int i8, Object obj2) {
        this.f9797m = i8;
        this.f9798n = obj;
        this.f9799o = obj2;
    }

    public /* synthetic */ C2770w(Object obj, boolean z8, Object obj2, int i8) {
        this.f9797m = i8;
        this.f9799o = obj;
        this.f9798n = obj2;
    }

    public /* synthetic */ C2770w(String str, List list) {
        this.f9797m = 5;
        this.f9798n = str;
        this.f9799o = list;
    }

    public C2770w(C3474a c3474a) {
        this.f9797m = 10;
        this.f9798n = c3474a == null ? null : c3474a.f12586n;
    }

    public C2770w(C1351G c1351g, InterfaceC0997J interfaceC0997J) {
        this.f9797m = 9;
        this.f9798n = c1351g;
        this.f9799o = AbstractC5157r.m8564S(interfaceC0997J, C5112U.f20651r);
    }

    public C2770w(InterfaceC6230w interfaceC6230w, C6208c0 c6208c0) {
        this.f9797m = 20;
        this.f9798n = interfaceC6230w;
        C3491a c3491a = C3492b.f12675c;
        AbstractC5444k.m9028h(c6208c0, "store");
        C2996a c2996a = C2996a.f10825b;
        AbstractC5444k.m9028h(c2996a, "defaultCreationExtras");
        C6491A c6491a = new C6491A(c6208c0, c3491a, c2996a);
        C5438e m9035a = AbstractC5458y.m9035a(C3492b.class);
        String m9016b = m9035a.m9016b();
        if (m9016b != null) {
            this.f9799o = (C3492b) c6491a.m11272D(m9035a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(m9016b));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public C2770w(Context context, int i8) {
        this.f9797m = i8;
        switch (i8) {
            case 27:
                this.f9798n = context;
                break;
            default:
                AbstractC5444k.m9028h(context, "context");
                Object systemService = context.getApplicationContext().getSystemService("servicediscovery");
                AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                this.f9798n = (NsdManager) systemService;
                break;
        }
    }

    public C2770w(View view) {
        this.f9797m = 0;
        this.f9798n = view;
        this.f9799o = AbstractC12295c.m19506A(EnumC0909h.f3266o, new C0399L(9, this));
    }

    public C2770w(C0158f c0158f, int i8) {
        this.f9797m = 19;
        C11531w c11531w = new C11531w();
        InterfaceC5042c c3173d = (i8 & 2) != 0 ? new C3173d(19) : c0158f;
        this.f9798n = c11531w;
        this.f9799o = c3173d;
    }

    public C2770w(C0745F c0745f) {
        this.f9797m = 3;
        this.f9798n = c0745f;
        C0776f0 c0776f0 = new C0776f0();
        c0776f0.f2735a = 0;
        this.f9799o = c0776f0;
    }

    public C2770w(MediaCodec.CryptoInfo cryptoInfo) {
        this.f9797m = 28;
        this.f9798n = cryptoInfo;
        this.f9799o = AbstractC0449a.m1106e();
    }

    public C2770w(Animation animation) {
        this.f9797m = 11;
        this.f9798n = animation;
        this.f9799o = null;
    }

    public C2770w(Animator animator) {
        this.f9797m = 11;
        this.f9798n = null;
        AnimatorSet animatorSet = new AnimatorSet();
        this.f9799o = animatorSet;
        animatorSet.play(animator);
    }

    public C2770w(String str, byte[] bArr) {
        this.f9797m = 8;
        AbstractC5444k.m9028h(str, "sas");
        this.f9798n = bArr;
        this.f9799o = str;
    }

    public C2770w(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.f9797m = 25;
        if (mediaSessionCompat$Token != null) {
            this.f9799o = Collections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.f9798n = new C6045i(context, mediaSessionCompat$Token);
                return;
            } else {
                this.f9798n = new C6044h(context, mediaSessionCompat$Token);
                return;
            }
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    public C2770w(C4632s c4632s) {
        this.f9797m = 23;
        this.f9799o = c4632s;
        this.f9798n = new C4308U2(1, c4632s);
    }

    public C2770w(int i8) {
        this.f9797m = i8;
        switch (i8) {
            case 21:
                C2962d c2962d = C2962d.f10702d;
                this.f9798n = new SparseIntArray();
                this.f9799o = c2962d;
                break;
            case 24:
                break;
            case 26:
                this.f9798n = new HashMap();
                this.f9799o = new ArrayList();
                break;
            case 29:
                this.f9798n = new C11272S(26);
                break;
            default:
                this.f9798n = new SparseIntArray();
                this.f9799o = new SparseIntArray();
                break;
        }
    }
}
