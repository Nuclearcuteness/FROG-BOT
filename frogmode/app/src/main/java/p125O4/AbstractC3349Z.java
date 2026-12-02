package p125O4;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: O4.Z */
/* loaded from: classes3.dex */
public abstract class AbstractC3349Z {

    /* renamed from: a */
    public static final Object f12051a = AbstractC1125G.m2226e0(new C0911j(1080, 576716800L), new C0911j(720, 314572800L), new C0911j(480, 157286400L), new C0911j(360, 94371840L));

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    /* renamed from: a */
    public static long m5937a(Integer num) {
        Long l8 = (Long) f12051a.get(num);
        if (l8 != null) {
            return l8.longValue();
        }
        return 419430400L;
    }

    /* renamed from: b */
    public static long m5938b(Context context) {
        AbstractC5444k.m9028h(context, "context");
        return m5939c(context.getFilesDir());
    }

    /* renamed from: c */
    public static long m5939c(File file) {
        long availableBlocksLong;
        Object m7903z;
        if (file == null) {
            availableBlocksLong = 0;
        } else {
            try {
                StatFs statFs = new StatFs(file.getAbsolutePath());
                availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
        }
        m7903z = Long.valueOf(availableBlocksLong);
        if (m7903z instanceof C0913l) {
            m7903z = 0L;
        }
        return ((Number) m7903z).longValue();
    }

    /* renamed from: d */
    public static boolean m5940d(Context context, Integer num) {
        AbstractC5444k.m9028h(context, "context");
        return m5938b(context) > m5937a(num) + 1048576000;
    }
}
