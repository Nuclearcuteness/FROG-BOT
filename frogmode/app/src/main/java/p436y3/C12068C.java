package p436y3;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.C6057u;
import android.support.v4.media.session.C6062z;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import androidx.mediarouter.media.MediaTransferReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p037E2.RunnableC0732n;
import p199X1.C5640w;
import p279g2.C7400B0;
import p335m2.C10127h;

/* renamed from: y3.C */
/* loaded from: classes3.dex */
public final class C12068C {

    /* renamed from: c */
    public static C12112x f50929c;

    /* renamed from: a */
    public final Context f50930a;

    /* renamed from: b */
    public final ArrayList f50931b = new ArrayList();

    static {
        Log.isLoggable("MediaRouter", 3);
    }

    public C12068C(Context context) {
        this.f50930a = context;
    }

    /* renamed from: b */
    public static void m19243b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("The media router service must only be accessed on the application's main thread.");
        }
    }

    /* renamed from: c */
    public static C12112x m19244c() {
        C12112x c12112x = f50929c;
        if (c12112x == null) {
            return null;
        }
        if (!c12112x.f51081b) {
            c12112x.f51081b = true;
            int i8 = Build.VERSION.SDK_INT;
            Context context = c12112x.f51080a;
            if (i8 >= 30) {
                int i9 = MediaTransferReceiver.f25257a;
                Intent intent = new Intent(context, (Class<?>) MediaTransferReceiver.class);
                intent.setPackage(context.getPackageName());
                c12112x.f51084e = context.getPackageManager().queryBroadcastReceivers(intent, 0).size() > 0;
            } else {
                c12112x.f51084e = false;
            }
            if (c12112x.f51084e) {
                c12112x.f51085f = new C12095g(context, new C12108t(c12112x));
            } else {
                c12112x.f51085f = null;
            }
            c12112x.f51082c = i8 >= 24 ? new C12083S(context, c12112x) : new C12087W(context, c12112x);
            c12112x.f51095p = new C7400B0(new RunnableC0732n(22, c12112x));
            c12112x.m19336a(c12112x.f51082c, true);
            C12095g c12095g = c12112x.f51085f;
            if (c12095g != null) {
                c12112x.m19336a(c12095g, true);
            }
            C12082Q c12082q = new C12082Q(context, c12112x);
            c12112x.f51083d = c12082q;
            if (!c12082q.f50981f) {
                c12082q.f50981f = true;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
                intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
                intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
                intentFilter.addAction("android.intent.action.PACKAGE_RESTARTED");
                intentFilter.addDataScheme("package");
                Handler handler = c12082q.f50978c;
                C5640w c5640w = c12082q.f50982g;
                Context context2 = c12082q.f50976a;
                if (i8 < 33) {
                    context2.registerReceiver(c5640w, intentFilter, null, handler);
                } else {
                    AbstractC12081P.m19285a(context2, c5640w, intentFilter, handler, 4);
                }
                handler.post(c12082q.f50983h);
            }
        }
        return f50929c;
    }

    /* renamed from: d */
    public static C12068C m19245d(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        m19243b();
        if (f50929c == null) {
            f50929c = new C12112x(context.getApplicationContext());
        }
        ArrayList arrayList = f50929c.f51086g;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                C12068C c12068c = new C12068C(context);
                arrayList.add(new WeakReference(c12068c));
                return c12068c;
            }
            C12068C c12068c2 = (C12068C) ((WeakReference) arrayList.get(size)).get();
            if (c12068c2 == null) {
                arrayList.remove(size);
            } else if (c12068c2.f50930a == context) {
                return c12068c2;
            }
        }
    }

    /* renamed from: e */
    public static MediaSessionCompat$Token m19246e() {
        C12112x c12112x = f50929c;
        if (c12112x == null) {
            return null;
        }
        C10127h c10127h = c12112x.f51077D;
        if (c10127h != null) {
            C6062z c6062z = (C6062z) c10127h.f43374n;
            if (c6062z != null) {
                return ((C6057u) c6062z.f24121n).f24110c;
            }
            return null;
        }
        C6062z c6062z2 = c12112x.f51078E;
        if (c6062z2 != null) {
            return ((C6057u) c6062z2.f24121n).f24110c;
        }
        return null;
    }

    /* renamed from: f */
    public static List m19247f() {
        m19243b();
        C12112x m19244c = m19244c();
        return m19244c == null ? Collections.EMPTY_LIST : m19244c.f51087h;
    }

    /* renamed from: g */
    public static C12066A m19248g() {
        m19243b();
        return m19244c().m19340e();
    }

    /* renamed from: h */
    public static boolean m19249h() {
        Bundle bundle;
        if (f50929c == null) {
            return false;
        }
        C12073H c12073h = m19244c().f51096q;
        return c12073h == null || (bundle = c12073h.f50937d) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    /* renamed from: i */
    public static boolean m19250i(C12104p c12104p, int i8) {
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        m19243b();
        C12112x m19244c = m19244c();
        m19244c.getClass();
        if (!c12104p.m19332d()) {
            if ((i8 & 2) != 0 || !m19244c.f51094o) {
                C12073H c12073h = m19244c.f51096q;
                boolean z8 = c12073h != null && c12073h.f50935b && m19244c.m19341f();
                ArrayList arrayList = m19244c.f51087h;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    C12066A c12066a = (C12066A) arrayList.get(i9);
                    if (((i8 & 1) != 0 && c12066a.m19227d()) || ((z8 && !c12066a.m19227d() && c12066a.m19226c() != m19244c.f51085f) || !c12066a.m19231h(c12104p))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: k */
    public static void m19251k(int i8) {
        if (i8 < 0 || i8 > 3) {
            throw new IllegalArgumentException("Unsupported reason to unselect route");
        }
        m19243b();
        C12112x m19244c = m19244c();
        C12066A m19338c = m19244c.m19338c();
        if (m19244c.m19340e() != m19338c) {
            m19244c.m19345j(m19338c, i8);
        }
    }

    /* renamed from: a */
    public final void m19252a(C12104p c12104p, AbstractC12105q abstractC12105q, int i8) {
        C12106r c12106r;
        boolean z8;
        C12104p c12104p2;
        if (c12104p == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (abstractC12105q == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        m19243b();
        ArrayList arrayList = this.f50931b;
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((C12106r) arrayList.get(i10)).f51063b == abstractC12105q) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 < 0) {
            c12106r = new C12106r(this, abstractC12105q);
            arrayList.add(c12106r);
        } else {
            c12106r = (C12106r) arrayList.get(i10);
        }
        boolean z9 = true;
        if (i8 != c12106r.f51065d) {
            c12106r.f51065d = i8;
            z8 = true;
        } else {
            z8 = false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        c12106r.f51066e = elapsedRealtime;
        C12104p c12104p3 = c12106r.f51064c;
        c12104p3.m19330a();
        c12104p.m19330a();
        if (c12104p3.f51061b.containsAll(c12104p.f51061b)) {
            z9 = z8;
        } else {
            C12104p c12104p4 = c12106r.f51064c;
            if (c12104p4 == null) {
                throw new IllegalArgumentException("selector must not be null");
            }
            c12104p4.m19330a();
            ArrayList<String> arrayList2 = !c12104p4.f51061b.isEmpty() ? new ArrayList<>(c12104p4.f51061b) : null;
            ArrayList m19331c = c12104p.m19331c();
            if (!m19331c.isEmpty()) {
                int size2 = m19331c.size();
                while (i9 < size2) {
                    Object obj = m19331c.get(i9);
                    i9++;
                    String str = (String) obj;
                    if (str == null) {
                        throw new IllegalArgumentException("category must not be null");
                    }
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    if (!arrayList2.contains(str)) {
                        arrayList2.add(str);
                    }
                }
            }
            if (arrayList2 == null) {
                c12104p2 = C12104p.f51059c;
            } else {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList2);
                c12104p2 = new C12104p(bundle, arrayList2);
            }
            c12106r.f51064c = c12104p2;
        }
        if (z9) {
            m19244c().m19347l();
        }
    }

    /* renamed from: j */
    public final void m19253j(AbstractC12105q abstractC12105q) {
        if (abstractC12105q == null) {
            throw new IllegalArgumentException("callback must not be null");
        }
        m19243b();
        ArrayList arrayList = this.f50931b;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (((C12106r) arrayList.get(i8)).f51063b == abstractC12105q) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 >= 0) {
            arrayList.remove(i8);
            m19244c().m19347l();
        }
    }
}
