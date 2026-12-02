package p125O4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import java.util.Set;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: O4.t1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3448t1 {

    /* renamed from: a */
    public static final Set f12446a = AbstractC1130L.m2244W("app.mpvnova.player", "org.videolan.vlc", "com.mxtech.videoplayer.tv", "net.gtvbox.videoplayer", "net.gtvbox.vimuhd");

    /* renamed from: b */
    public static final Set f12447b = AbstractC1130L.m2244W("com.android.tv.frameworkpackagestubs", "com.android.fallback");

    /* renamed from: a */
    public static final boolean m6240a(Context context, String str, Intent intent) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        try {
            AbstractC5444k.m9027g(context.getPackageManager().queryIntentActivities(new Intent(intent).setPackage(str), 65536), "queryIntentActivities(...)");
            m7903z = Boolean.valueOf(!r1.isEmpty());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* renamed from: b */
    public static final String m6241b(Context context, String str) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "packageName");
        if (AbstractC7049p.m12354c1(str)) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            m7903z = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str2 = (String) m7903z;
        if (str2 == null || AbstractC7049p.m12354c1(str2)) {
            return null;
        }
        return str2;
    }
}
