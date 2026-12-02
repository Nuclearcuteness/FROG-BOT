package p320k5;

import java.util.Map;
import java.util.regex.Pattern;
import p051F7.C1164g;
import p068H7.C1497g;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;
import p449z7.InterfaceC12467A;

/* renamed from: k5.V6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9189V6 implements InterfaceC12467A {
    @Override // p449z7.InterfaceC12467A
    /* renamed from: a */
    public final C12476J mo1178a(C1164g c1164g) {
        C1497g c1497g = c1164g.f3971e;
        String m19768a = ((C12503x) c1497g.f5255c).m19768a("X-Frog-Library");
        Object obj = null;
        if (m19768a == null) {
            C9149R2 c9149r2 = (C9149R2) C9149R2.class.cast(((Map) c1497g.f5258f).get(C9149R2.class));
            m19768a = c9149r2 != null ? c9149r2.f38450a : null;
            if (m19768a == null) {
                return c1164g.m2381b(c1497g);
            }
        }
        C12472F m3225k = c1497g.m3225k();
        m3225k.m19718h(C9149R2.class, new C9149R2(m19768a));
        m3225k.f52581c.m8416t("X-Frog-Library");
        m3225k.f52581c.m8416t("X-Emby-Token");
        m3225k.f52581c.m8416t("X-Plex-Token");
        for (Object obj2 : C9235a7.f38924a.m15390c()) {
            C9154R7 c9154r7 = (C9154R7) obj2;
            String str = c9154r7.f38483a.f38556c;
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            C12505z m19777d = c12504y.m19777d();
            C9167T2 c9167t2 = c9154r7.f38483a;
            if (c9167t2.f38554a.equals(m19768a)) {
                C12505z c12505z = (C12505z) c1497g.f5254b;
                if (C9235a7.m15389f(m19777d, c12505z)) {
                    String m12363l1 = AbstractC7049p.m12363l1(c12505z.m19787b(), AbstractC7049p.m12336H1(m19777d.m19787b(), '/') + "/");
                    if (c9167t2.f38555b != EnumC9176U2.f38597o) {
                        if (!AbstractC7056w.m12391I0(m12363l1, "Audio/", false) && !AbstractC7056w.m12391I0(m12363l1, "Videos/", false)) {
                            Pattern compile = Pattern.compile("Items/[A-Za-z0-9_-]+/Images/Primary");
                            AbstractC5444k.m9027g(compile, "compile(...)");
                            if (compile.matcher(m12363l1).matches()) {
                            }
                        }
                        obj = obj2;
                        break;
                    }
                    if (!AbstractC7056w.m12391I0(m12363l1, "library/parts/", false)) {
                        Pattern compile2 = Pattern.compile("library/metadata/[0-9]+/thumb(?:/[0-9]+)?");
                        AbstractC5444k.m9027g(compile2, "compile(...)");
                        if (compile2.matcher(m12363l1).matches()) {
                        }
                    }
                    obj = obj2;
                    break;
                }
                continue;
            }
        }
        C9154R7 c9154r72 = (C9154R7) obj;
        if (c9154r72 != null) {
            m3225k.m19715e(c9154r72.f38483a.f38555b == EnumC9176U2.f38597o ? "X-Plex-Token" : "X-Emby-Token", c9154r72.f38484b);
        }
        return c1164g.m2381b(m3225k.m19712b());
    }
}
