package p420w4;

import p051F7.C1164g;
import p068H7.C1497g;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: w4.g0 */
/* loaded from: classes3.dex */
public final class C11806g0 implements InterfaceC12467A {
    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        String str;
        C1497g c1497g = c1164g.f3971e;
        String str2 = ((C12505z) c1497g.f5254b).f52735d;
        int hashCode = str2.hashCode();
        if (hashCode == -1400219595) {
            if (str2.equals("uploads.mangadex.org")) {
                str = "https://mangadex.org/";
            }
            str = null;
        } else if (hashCode != 649820203) {
            if (hashCode == 1221569880 && str2.equals("cdn.asurascans.com")) {
                str = "https://asurascans.com/";
            }
            str = null;
        } else {
            if (str2.equals("storage.vortexscans.org")) {
                str = "https://vortexscans.org/";
            }
            str = null;
        }
        if (str == null) {
            return c1164g.m2381b(c1497g);
        }
        C12472F m3225k = c1497g.m3225k();
        m3225k.m19715e("User-Agent", "FrogMode-Native/1.0.30 (Android; image)");
        m3225k.m19715e("Accept", "image/avif,image/webp,image/apng,image/*,*/*;q=0.8");
        m3225k.m19715e("Referer", str);
        return c1164g.m2381b(m3225k.m19712b());
    }
}
