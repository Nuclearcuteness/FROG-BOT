package p436y3;

import android.media.MediaRoute2Info;
import java.util.Set;

/* renamed from: y3.B */
/* loaded from: classes3.dex */
public abstract class AbstractC12067B {
    /* renamed from: a */
    public static void m19238a(MediaRoute2Info.Builder builder, C12097i c12097i) {
        if (c12097i.f51033a.getBoolean("isVisibilityPublic", true)) {
            builder.setVisibilityPublic();
        } else {
            builder.setVisibilityRestricted(c12097i.m19319a());
        }
    }

    /* renamed from: b */
    public static Set<String> m19239b(MediaRoute2Info mediaRoute2Info) {
        return mediaRoute2Info.getDeduplicationIds();
    }

    /* renamed from: c */
    public static int m19240c(MediaRoute2Info mediaRoute2Info) {
        return mediaRoute2Info.getType();
    }

    /* renamed from: d */
    public static void m19241d(MediaRoute2Info.Builder builder, Set<String> set) {
        builder.setDeduplicationIds(set);
    }

    /* renamed from: e */
    public static void m19242e(MediaRoute2Info.Builder builder, int i8) {
        builder.setType(i8);
    }
}
