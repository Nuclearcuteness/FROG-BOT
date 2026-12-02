package p202X4;

import android.net.Uri;
import java.util.Set;
import p008B.AbstractC0203L;
import p050F6.AbstractC1130L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p349o.AbstractC10303E;

/* renamed from: X4.j */
/* loaded from: classes.dex */
public final class C5664j {

    /* renamed from: a */
    public static final Set f22576a = AbstractC1130L.m2244W("home", "search", "schedule", "more", "downloads", "settings");

    /* renamed from: a */
    public static String m9465a(int i8, String str) {
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return AbstractC10303E.m16467u(i8, "detail/");
        }
        return "detail/" + i8 + "?episode=" + Uri.encode(str);
    }

    /* renamed from: b */
    public static String m9466b(String str) {
        AbstractC5444k.m9028h(str, "downloadId");
        return AbstractC5147m.m8427F("download/", Uri.encode(str));
    }

    /* renamed from: c */
    public static String m9467c(int i8, String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(str2, "category");
        AbstractC5444k.m9028h(str3, "episode");
        String m9468d = m9468d(i8, str, str2, str3);
        AbstractC5444k.m9028h(m9468d, "watchRoute");
        return m9468d.concat("?showEpisodes=true");
    }

    /* renamed from: d */
    public static String m9468d(int i8, String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(str2, "category");
        AbstractC5444k.m9028h(str3, "episode");
        String encode = Uri.encode(str3);
        StringBuilder sb = new StringBuilder("watch/");
        sb.append(i8);
        sb.append("/");
        sb.append(str);
        sb.append("/");
        return AbstractC0203L.m515p(sb, str2, "/", encode);
    }
}
