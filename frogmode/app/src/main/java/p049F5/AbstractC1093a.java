package p049F5;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.mediarouter.app.C6252b;
import com.google.android.gms.internal.cast.C6598H0;
import com.google.android.gms.internal.cast.EnumC6706i0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p083J5.C1930b;
import p134P5.AbstractC3556s;
import p436y3.C12104p;

/* renamed from: F5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC1093a {

    /* renamed from: a */
    public static final ArrayList f3854a;

    /* renamed from: b */
    public static final Object f3855b;

    static {
        AbstractC3556s.m6543d("CastButtonFactory", "The log tag cannot be null or empty.");
        TextUtils.isEmpty(null);
        new ArrayList();
        f3854a = new ArrayList();
        f3855b = new Object();
    }

    /* renamed from: a */
    public static void m2204a(Context context, C6252b c6252b) {
        C1094b c1094b;
        C12104p m2207a;
        AbstractC3556s.m6541b();
        AbstractC3556s.m6541b();
        C1930b c1930b = C1094b.f3856k;
        AbstractC3556s.m6541b();
        try {
            c1094b = C1094b.m2205b(context);
        } catch (RuntimeException e3) {
            Object[] objArr = {e3};
            C1930b c1930b2 = C1094b.f3856k;
            Log.e(c1930b2.f6967a, c1930b2.m3979d("Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently.", objArr));
            c1094b = null;
        }
        if (c1094b != null && (m2207a = c1094b.m2207a()) != null) {
            c6252b.setRouteSelector(m2207a);
        }
        synchronized (f3855b) {
            f3854a.add(new WeakReference(c6252b));
        }
        C6598H0.m11815a(EnumC6706i0.f27074U);
    }
}
