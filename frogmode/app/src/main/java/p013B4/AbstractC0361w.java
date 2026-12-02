package p013B4;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1148q;
import p152R6.C3998j;
import p152R6.EnumC3999k;
import p259d7.AbstractC6904o;
import p259d7.C6897h;

/* renamed from: B4.w */
/* loaded from: classes3.dex */
public abstract class AbstractC0361w {

    /* renamed from: a */
    public static final List f1241a = AbstractC1148q.m2345h0("media", "images", "http");

    /* renamed from: a */
    public static long m864a(Context context) {
        long j8;
        File cacheDir = context.getApplicationContext().getCacheDir();
        Iterator it = f1241a.iterator();
        long j9 = 0;
        while (it.hasNext()) {
            File file = new File(cacheDir, (String) it.next());
            if (file.exists()) {
                EnumC3999k enumC3999k = EnumC3999k.f14688m;
                C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(new C3998j(file), C0360v.f1240u));
                j8 = 0;
                while (c6897h.hasNext()) {
                    j8 += ((File) c6897h.next()).length();
                }
            } else {
                j8 = 0;
            }
            j9 += j8;
        }
        return j9;
    }
}
