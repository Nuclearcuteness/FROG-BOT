package p199X1;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: X1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC5622e {

    /* renamed from: a */
    public static final Object f22469a = new Object();

    /* renamed from: a */
    public static String m9354a(String str, Throwable th) {
        String replace;
        if (th != null) {
            synchronized (f22469a) {
                Throwable th2 = th;
                while (true) {
                    if (th2 == null) {
                        replace = Log.getStackTraceString(th).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th2 instanceof UnknownHostException) {
                            replace = "UnknownHostException (no network)";
                        } else {
                            th2 = th2.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            replace = null;
        }
        if (TextUtils.isEmpty(replace)) {
            return str;
        }
        StringBuilder m518s = AbstractC0203L.m518s(str, "\n  ");
        m518s.append(replace.replace("\n", "\n  "));
        m518s.append('\n');
        return m518s.toString();
    }

    /* renamed from: b */
    public static void m9355b(String str, String str2) {
        synchronized (f22469a) {
            Log.d(str, m9354a(str2, null));
        }
    }

    /* renamed from: c */
    public static void m9356c(String str, String str2, Exception exc) {
        synchronized (f22469a) {
            Log.d(str, m9354a(str2, exc));
        }
    }

    /* renamed from: d */
    public static void m9357d(String str, String str2) {
        synchronized (f22469a) {
            Log.e(str, m9354a(str2, null));
        }
    }

    /* renamed from: e */
    public static void m9358e(String str, String str2, Throwable th) {
        synchronized (f22469a) {
            Log.e(str, m9354a(str2, th));
        }
    }

    /* renamed from: f */
    public static C8354n0 m9359f(InterfaceC7618d interfaceC7618d, List list) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        int i9 = 0;
        while (i8 < list.size()) {
            Bundle bundle = (Bundle) list.get(i8);
            bundle.getClass();
            Object apply = interfaceC7618d.apply(bundle);
            apply.getClass();
            int i10 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = apply;
            i8++;
            i9 = i10;
        }
        return AbstractC8318Q.m13920n(i9, objArr);
    }

    /* renamed from: g */
    public static void m9360g(String str, String str2) {
        synchronized (f22469a) {
            Log.i(str, m9354a(str2, null));
        }
    }

    /* renamed from: h */
    public static void m9361h(Context context, Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.getClass();
        notificationManager.notify(7400, notification);
    }

    /* renamed from: i */
    public static void m9362i(Service service, int i8, Notification notification, int i9, String str) {
        try {
            service.startForeground(i8, notification, i9);
        } catch (RuntimeException e3) {
            m9357d("Util", "The service must be declared with a foregroundServiceType that includes ".concat(str));
            throw e3;
        }
    }

    /* renamed from: j */
    public static ArrayList m9363j(Collection collection, InterfaceC7618d interfaceC7618d) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) interfaceC7618d.apply(it.next()));
        }
        return arrayList;
    }

    /* renamed from: k */
    public static void m9364k(String str, String str2) {
        synchronized (f22469a) {
            Log.w(str, m9354a(str2, null));
        }
    }

    /* renamed from: l */
    public static void m9365l(String str, String str2, Throwable th) {
        synchronized (f22469a) {
            Log.w(str, m9354a(str2, th));
        }
    }
}
