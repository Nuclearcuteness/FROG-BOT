package p339m6;

import android.animation.ValueAnimator;
import android.app.Application;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.BinderC6737q;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p003A2.C0064d0;
import p026D.C0478A;
import p040E5.BinderC0871G;
import p040E5.C0872H;
import p040E5.C0876d;
import p040E5.C0897y;
import p041E6.C0900B;
import p049F5.C1092H;
import p064H2.C1426f;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p083J5.C1931c;
import p083J5.C1932d;
import p083J5.C1950v;
import p101L5.C2959a;
import p110M5.InterfaceC3084c;
import p118N5.BinderC3178A;
import p118N5.C3196p;
import p118N5.C3198r;
import p129P.AbstractC3487a;
import p134P5.AbstractBinderC3538a;
import p134P5.AbstractC3556s;
import p134P5.C3537E;
import p134P5.C3552o;
import p134P5.InterfaceC3543f;
import p174U3.AbstractC4759u;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p210Y3.AbstractC5757n;
import p238b4.C6346a;
import p247c4.C6510s;
import p274f6.C7324e;
import p283g6.C7518f;
import p283g6.InterfaceC7513a;
import p283g6.InterfaceC7514b;
import p283g6.InterfaceC7515c;
import p287h1.AbstractC7533g;
import p293h7.AbstractC7719z;
import p293h7.C7674c0;
import p293h7.C7691l;
import p302i7.C8383e;
import p307j1.AbstractC8893e;
import p307j1.C8892d;
import p317k2.C8991t;
import p348n6.AbstractC10298a;
import p369q1.C10681f;
import p394t1.C10924U;
import p394t1.C10928Y;
import p403u3.AbstractServiceC11307z;
import p403u3.C11271Q;
import p403u3.C11272S;
import p403u3.C11297p;
import p403u3.C11298q;
import p403u3.InterfaceC11289h;
import p436y3.C12104p;
import p442z0.AbstractC12295c;

/* renamed from: m6.z */
/* loaded from: classes3.dex */
public final class RunnableC10201z implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f43566m;

    /* renamed from: n */
    public final Object f43567n;

    /* renamed from: o */
    public final Object f43568o;

    public /* synthetic */ RunnableC10201z(Object obj, int i8, Object obj2) {
        this.f43566m = i8;
        this.f43567n = obj;
        this.f43568o = obj2;
    }

    /* renamed from: a */
    private final void m16296a() {
        synchronized (((C7518f) this.f43568o).f30986b) {
            ((InterfaceC7513a) ((C7518f) this.f43568o).f30988d).mo2192c((C0478A) this.f43567n);
        }
    }

    /* renamed from: b */
    private final void m16297b() {
        synchronized (((C7518f) this.f43568o).f30986b) {
            InterfaceC7514b interfaceC7514b = (InterfaceC7514b) ((C7518f) this.f43568o).f30988d;
            Exception m1211c = ((C0478A) this.f43567n).m1211c();
            AbstractC3556s.m6544e(m1211c);
            interfaceC7514b.mo1738J(m1211c);
        }
    }

    /* renamed from: c */
    private final void m16298c() {
        synchronized (((C7518f) this.f43568o).f30986b) {
            ((InterfaceC7515c) ((C7518f) this.f43568o).f30988d).mo2178d(((C0478A) this.f43567n).m1212d());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable mo16285a;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        InterfaceC3543f interfaceC3543f;
        Set set;
        InterfaceC3543f interfaceC3543f2 = null;
        switch (this.f43566m) {
            case 0:
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) this.f43567n;
                boolean z16 = interfaceFutureC10167G instanceof AbstractC10298a;
                InterfaceC10200y interfaceC10200y = (InterfaceC10200y) this.f43568o;
                if (z16 && (mo16285a = ((AbstractC10298a) interfaceFutureC10167G).mo16285a()) != null) {
                    interfaceC10200y.mo117o(mo16285a);
                    return;
                }
                try {
                    interfaceC10200y.mo107d(AbstractC6577C.m11691D(interfaceFutureC10167G));
                    return;
                } catch (ExecutionException e3) {
                    interfaceC10200y.mo117o(e3.getCause());
                    return;
                } catch (Throwable th) {
                    interfaceC10200y.mo117o(th);
                    return;
                }
            case 1:
                C0872H c0872h = ((BinderC0871G) this.f43567n).f3076f;
                C1930b c1930b = C0872H.f3077F;
                C1932d c1932d = (C1932d) this.f43568o;
                C0876d c0876d = c1932d.f6974p;
                boolean m3974e = AbstractC1929a.m3974e(c0876d, c0872h.f3093s);
                C1092H c1092h = c0872h.f3081C;
                if (!m3974e) {
                    c0872h.f3093s = c0876d;
                    c1092h.m2197e(c0876d);
                }
                double d8 = c1932d.f6971m;
                if (Double.isNaN(d8) || Math.abs(d8 - c0872h.f3095u) <= 1.0E-7d) {
                    z8 = false;
                } else {
                    c0872h.f3095u = d8;
                    z8 = true;
                }
                boolean z17 = c0872h.f3096v;
                boolean z18 = c1932d.f6972n;
                if (z18 != z17) {
                    c0872h.f3096v = z18;
                    z8 = true;
                }
                Object[] objArr = {Boolean.valueOf(z8), Boolean.valueOf(c0872h.f3086l)};
                C1930b c1930b2 = C0872H.f3077F;
                c1930b2.m3977b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr);
                if (c1092h != null && (z8 || c0872h.f3086l)) {
                    c1092h.m2203k();
                }
                Double.isNaN(c1932d.f6977s);
                int i8 = c0872h.f3097w;
                int i9 = c1932d.f6973o;
                if (i9 != i8) {
                    c0872h.f3097w = i9;
                    z9 = true;
                } else {
                    z9 = false;
                }
                c1930b2.m3977b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z9), Boolean.valueOf(c0872h.f3086l));
                if (c1092h != null && (z9 || c0872h.f3086l)) {
                    c1092h.m2193a(c0872h.f3097w);
                }
                int i10 = c0872h.f3098x;
                int i11 = c1932d.f6975q;
                if (i11 != i10) {
                    c0872h.f3098x = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
                c1930b2.m3977b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z10), Boolean.valueOf(c0872h.f3086l));
                if (c1092h != null && (z10 || c0872h.f3086l)) {
                    c1092h.m2201i(c0872h.f3098x);
                }
                C0897y c0897y = c0872h.f3099y;
                C0897y c0897y2 = c1932d.f6976r;
                if (!AbstractC1929a.m3974e(c0897y, c0897y2)) {
                    c0872h.f3099y = c0897y2;
                }
                c0872h.f3086l = false;
                return;
            case 2:
                C0872H c0872h2 = ((BinderC0871G) this.f43567n).f3076f;
                C1930b c1930b3 = C0872H.f3077F;
                String str = ((C1931c) this.f43568o).f6970m;
                if (AbstractC1929a.m3974e(str, c0872h2.f3094t)) {
                    z11 = false;
                } else {
                    c0872h2.f3094t = str;
                    z11 = true;
                }
                C0872H.f3077F.m3977b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z11), Boolean.valueOf(c0872h2.f3087m));
                C1092H c1092h2 = c0872h2.f3081C;
                if (c1092h2 != null && (z11 || c0872h2.f3087m)) {
                    c1092h2.m2199g();
                }
                c0872h2.f3087m = false;
                return;
            case 3:
                C1930b c1930b4 = C1950v.f7028e0;
                C1932d c1932d2 = (C1932d) this.f43568o;
                C0876d c0876d2 = c1932d2.f6974p;
                C1950v c1950v = (C1950v) this.f43567n;
                boolean m3974e2 = AbstractC1929a.m3974e(c0876d2, c1950v.f7031L);
                C1092H c1092h3 = c1950v.f7033N;
                if (!m3974e2) {
                    c1950v.f7031L = c0876d2;
                    c1092h3.m2197e(c0876d2);
                }
                double d9 = c1932d2.f6971m;
                if (Double.isNaN(d9) || Math.abs(d9 - c1950v.f7042W) <= 1.0E-7d) {
                    z12 = false;
                } else {
                    c1950v.f7042W = d9;
                    z12 = true;
                }
                boolean z19 = c1950v.f7039T;
                boolean z20 = c1932d2.f6972n;
                if (z20 != z19) {
                    c1950v.f7039T = z20;
                    z12 = true;
                }
                Double.isNaN(c1932d2.f6977s);
                Object[] objArr2 = {Boolean.valueOf(z12), Boolean.valueOf(c1950v.f7041V)};
                C1930b c1930b5 = C1950v.f7028e0;
                c1930b5.m3977b("hasVolumeChanged=%b, mFirstDeviceStatusUpdate=%b", objArr2);
                if (c1092h3 != null && (z12 || c1950v.f7041V)) {
                    c1092h3.m2203k();
                }
                int i12 = c1950v.f7044Y;
                int i13 = c1932d2.f6973o;
                if (i13 != i12) {
                    c1950v.f7044Y = i13;
                    z13 = true;
                } else {
                    z13 = false;
                }
                c1930b5.m3977b("hasActiveInputChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z13), Boolean.valueOf(c1950v.f7041V));
                if (c1092h3 != null && (z13 || c1950v.f7041V)) {
                    c1092h3.m2193a(c1950v.f7044Y);
                }
                int i14 = c1950v.f7045Z;
                int i15 = c1932d2.f6975q;
                if (i15 != i14) {
                    c1950v.f7045Z = i15;
                    z14 = true;
                } else {
                    z14 = false;
                }
                c1930b5.m3977b("hasStandbyStateChanged=%b, mFirstDeviceStatusUpdate=%b", Boolean.valueOf(z14), Boolean.valueOf(c1950v.f7041V));
                if (c1092h3 != null && (z14 || c1950v.f7041V)) {
                    c1092h3.m2201i(c1950v.f7045Z);
                }
                C0897y c0897y3 = c1950v.f7043X;
                C0897y c0897y4 = c1932d2.f6976r;
                if (!AbstractC1929a.m3974e(c0897y3, c0897y4)) {
                    c1950v.f7043X = c0897y4;
                }
                c1950v.f7041V = false;
                return;
            case 4:
                C1930b c1930b6 = C1950v.f7028e0;
                String str2 = ((C1931c) this.f43568o).f6970m;
                C1950v c1950v2 = (C1950v) this.f43567n;
                if (AbstractC1929a.m3974e(str2, c1950v2.f7038S)) {
                    z15 = false;
                } else {
                    c1950v2.f7038S = str2;
                    z15 = true;
                }
                C1950v.f7028e0.m3977b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z15), Boolean.valueOf(c1950v2.f7040U));
                C1092H c1092h4 = c1950v2.f7033N;
                if (c1092h4 != null && (z15 || c1950v2.f7040U)) {
                    c1092h4.m2199g();
                }
                c1950v2.f7040U = false;
                return;
            case 5:
                C3198r c3198r = (C3198r) this.f43568o;
                C3196p c3196p = (C3196p) c3198r.f11555f.f11521v.get(c3198r.f11551b);
                if (c3196p == null) {
                    return;
                }
                C2959a c2959a = (C2959a) this.f43567n;
                if ((c2959a.f10692n == 0 ? 1 : 0) == 0) {
                    c3196p.m5597m(c2959a, null);
                    return;
                }
                c3198r.f11554e = true;
                InterfaceC3084c interfaceC3084c = c3198r.f11550a;
                if (interfaceC3084c.mo5465H()) {
                    if (!c3198r.f11554e || (interfaceC3543f = c3198r.f11552c) == null) {
                        return;
                    }
                    interfaceC3084c.mo5469y(interfaceC3543f, c3198r.f11553d);
                    return;
                }
                try {
                    interfaceC3084c.mo5469y(null, interfaceC3084c.mo5467w());
                    return;
                } catch (SecurityException e8) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e8);
                    interfaceC3084c.mo5468x("Failed to get service from broker.");
                    c3196p.m5597m(new C2959a(10), null);
                    return;
                }
            case 6:
                C7324e c7324e = (C7324e) this.f43567n;
                C2959a c2959a2 = c7324e.f30087n;
                r5 = c2959a2.f10692n == 0 ? 1 : 0;
                BinderC3178A binderC3178A = (BinderC3178A) this.f43568o;
                if (r5 != 0) {
                    C3552o c3552o = c7324e.f30088o;
                    AbstractC3556s.m6544e(c3552o);
                    C2959a c2959a3 = c3552o.f12902o;
                    if (c2959a3.f10692n != 0) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(c2959a3)), new Exception());
                        binderC3178A.f11492l.m5601b(c2959a3);
                        binderC3178A.f11491k.mo4023F();
                        return;
                    }
                    C3198r c3198r2 = binderC3178A.f11492l;
                    IBinder iBinder = c3552o.f12901n;
                    if (iBinder != null) {
                        int i16 = AbstractBinderC3538a.f12842f;
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        interfaceC3543f2 = queryLocalInterface instanceof InterfaceC3543f ? (InterfaceC3543f) queryLocalInterface : new C3537E(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                    }
                    c3198r2.getClass();
                    if (interfaceC3543f2 == null || (set = binderC3178A.f11489i) == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        c3198r2.m5601b(new C2959a(4));
                    } else {
                        c3198r2.f11552c = interfaceC3543f2;
                        c3198r2.f11553d = set;
                        if (c3198r2.f11554e) {
                            c3198r2.f11550a.mo5469y(interfaceC3543f2, set);
                        }
                    }
                } else {
                    binderC3178A.f11492l.m5601b(c2959a2);
                }
                binderC3178A.f11491k.mo4023F();
                return;
            case 7:
                C6510s m7835c = ((C6346a) this.f43568o).f25642m.f18823f.m7835c((String) this.f43567n);
                if (m7835c == null || !m7835c.m11394c()) {
                    return;
                }
                synchronized (((C6346a) this.f43568o).f25644o) {
                    ((C6346a) this.f43568o).f25647r.put(AbstractC3487a.m6309N(m7835c), m7835c);
                    C6346a c6346a = (C6346a) this.f43568o;
                    ((C6346a) this.f43568o).f25648s.put(AbstractC3487a.m6309N(m7835c), AbstractC5757n.m9552a(c6346a.f25649t, m7835c, (AbstractC7719z) c6346a.f25643n.f26250b, c6346a));
                }
                return;
            case 8:
                ((BinderC6737q) this.f43567n).m12024S1((C12104p) this.f43568o);
                return;
            case 9:
                m16296a();
                return;
            case 10:
                m16297b();
                return;
            case 11:
                m16298c();
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                InterfaceFutureC10167G interfaceFutureC10167G2 = (InterfaceFutureC10167G) this.f43567n;
                boolean isCancelled = interfaceFutureC10167G2.isCancelled();
                C7691l c7691l = (C7691l) this.f43568o;
                if (isCancelled) {
                    c7691l.mo13292o(null);
                    return;
                }
                try {
                    c7691l.mo623k(AbstractC7533g.m13044f(interfaceFutureC10167G2));
                    return;
                } catch (ExecutionException e9) {
                    Throwable cause = e9.getCause();
                    AbstractC5444k.m9025e(cause);
                    c7691l.mo623k(AbstractC4759u.m7903z(cause));
                    return;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((C7691l) this.f43568o).m13301F((C7674c0) this.f43567n, C0900B.f3255a);
                return;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((C7691l) this.f43567n).m13301F((C8383e) this.f43568o, C0900B.f3255a);
                return;
            case AbstractC12295c.f51960e /* 15 */:
                ((C8892d) this.f43567n).f37184m = this.f43568o;
                return;
            case 16:
                ((Application) this.f43567n).unregisterActivityLifecycleCallbacks((C8892d) this.f43568o);
                return;
            case 17:
                try {
                    Method method = AbstractC8893e.f37193d;
                    Object obj = this.f43568o;
                    Object obj2 = this.f43567n;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        AbstractC8893e.f37194e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e10) {
                    if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                        throw e10;
                    }
                    return;
                } catch (Throwable th2) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th2);
                    return;
                }
            case 18:
                C1426f c1426f = (C1426f) ((C5179E) this.f43567n).f20878n;
                if (c1426f != null) {
                    c1426f.m3122o((Typeface) this.f43568o);
                    return;
                }
                return;
            case 19:
                ((C10681f) this.f43567n).accept(this.f43568o);
                return;
            case 20:
                C10924U.m17787g((View) this.f43567n);
                ((ValueAnimator) this.f43568o).start();
                return;
            case 21:
                C0064d0 c0064d0 = (C0064d0) this.f43568o;
                ArrayList arrayList = (ArrayList) c0064d0.f163n;
                boolean isEmpty = arrayList.isEmpty();
                C11271Q c11271q = (C11271Q) this.f43567n;
                if (!isEmpty) {
                    InterfaceC11289h m18492a = c11271q.m18492a();
                    if (m18492a != null) {
                        int size = arrayList.size();
                        while (r5 < size) {
                            Object obj3 = arrayList.get(r5);
                            r5++;
                            ((Bundle) obj3).putBinder("extra_session_binder", m18492a.asBinder());
                        }
                    }
                    arrayList.clear();
                }
                C11298q c11298q = (C11298q) c0064d0.f164o;
                c11298q.getClass();
                c11298q.setSessionToken(c11271q.f47922n);
                return;
            default:
                IBinder binder = ((Messenger) ((C10375b) this.f43567n).f44270n).getBinder();
                C11297p c11297p = (C11297p) ((AbstractServiceC11307z) ((C10375b) this.f43568o).f44270n).f48023q.remove(binder);
                if (c11297p != null) {
                    binder.unlinkToDeath(c11297p, 0);
                    return;
                }
                return;
        }
    }

    public String toString() {
        switch (this.f43566m) {
            case 0:
                C6062z c6062z = new C6062z(RunnableC10201z.class.getSimpleName());
                C11272S c11272s = new C11272S(28, false);
                ((C11272S) c6062z.f24123p).f47927o = c11272s;
                c6062z.f24123p = c11272s;
                c11272s.f47926n = (InterfaceC10200y) this.f43568o;
                return c6062z.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC10201z(Object obj, boolean z8, Object obj2, int i8) {
        this.f43566m = i8;
        this.f43568o = obj;
        this.f43567n = obj2;
    }

    public RunnableC10201z(View view, C10928Y c10928y, C8991t c8991t, ValueAnimator valueAnimator) {
        this.f43566m = 20;
        this.f43567n = view;
        this.f43568o = valueAnimator;
    }
}
