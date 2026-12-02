package p125O4;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: O4.F1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3272F1 {

    /* renamed from: a */
    public static final List f11802a = AbstractC1148q.m2345h0("#EXT-X-KEY", "#EXT-X-SESSION-KEY", "#EXT-X-MAP", "#EXT-X-MEDIA", "#EXT-X-I-FRAME-STREAM-INF", "#EXT-X-PART", "#EXT-X-PRELOAD-HINT", "#EXT-X-RENDITION-REPORT");

    /* renamed from: b */
    public static final Set f11803b = AbstractC1130L.m2244W("application/vnd.apple.mpegurl", "application/x-mpegurl", "application/mpegurl", "audio/mpegurl", "audio/x-mpegurl");

    /* renamed from: c */
    public static final C7047n f11804c = new C7047n("(?:^|[,:\\s])URI\\s*=\\s*\"");

    /* renamed from: a */
    public static final boolean m5840a(String str, byte[] bArr) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', str, str)).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (f11803b.contains(lowerCase)) {
            return true;
        }
        return AbstractC7056w.m12391I0(AbstractC7049p.m12337I1(AbstractC7049p.m12363l1(AbstractC7056w.m12397z0(bArr), "\ufeff")).toString(), "#EXTM3U", false);
    }

    /* renamed from: b */
    public static final String m5841b(String str, C12505z c12505z, C3312P1 c3312p1) {
        C12505z c12505z2;
        C12505z c12505z3;
        if (c12505z == null || (c12505z3 = c12505z.m19796k(str)) == null) {
            try {
                C12504y c12504y = new C12504y();
                c12504y.m19782i(null, str);
                c12505z2 = c12504y.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z2 = null;
            }
            if (c12505z2 == null) {
                return null;
            }
            c12505z3 = c12505z2;
        }
        return (String) c3312p1.mo350c(c12505z3.f52740i);
    }
}
