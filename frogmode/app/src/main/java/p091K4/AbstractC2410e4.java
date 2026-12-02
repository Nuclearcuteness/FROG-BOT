package p091K4;

import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p259d7.AbstractC6904o;
import p266e7.C7047n;
import p266e7.EnumC7048o;

/* renamed from: K4.e4 */
/* loaded from: classes.dex */
public abstract class AbstractC2410e4 {

    /* renamed from: a */
    public static final C7047n f8727a = new C7047n("/([0-9a-f]{32})(?=/)");

    /* renamed from: b */
    public static final C7047n f8728b;

    /* renamed from: c */
    public static final C7047n f8729c;

    /* renamed from: d */
    public static final C7047n f8730d;

    /* renamed from: e */
    public static final C7047n f8731e;

    /* renamed from: f */
    public static final C7047n f8732f;

    /* renamed from: g */
    public static final C7047n f8733g;

    /* renamed from: h */
    public static final C7047n f8734h;

    /* renamed from: i */
    public static final C7047n f8735i;

    /* renamed from: j */
    public static final C7047n f8736j;

    /* renamed from: k */
    public static final C7047n f8737k;

    static {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        f8728b = new C7047n("[\"'](stream/getSources[\\w/-]*)", enumC7048o);
        f8729c = new C7047n("<script\\b[^>]*\\bsrc=[\"']([^\"']+)[\"']", enumC7048o);
        f8730d = new C7047n("babastream\\.[^/]+/embed/", enumC7048o);
        f8731e = new C7047n("^/anime/[0-9a-f]{32}/[0-9a-f]{32}/", enumC7048o);
        f8732f = new C7047n("<div\\b[^>]*\\bdata-type=[\"']([^\"']+)[\"'][^>]*>([\\s\\S]*?)(?=<div\\b[^>]*\\bdata-type=|$)", enumC7048o);
        f8733g = new C7047n("<li\\b[^>]*\\bdata-link-id=[\"'][^\"']+[\"'][^>]*>[\\s\\S]*?</li>", AbstractC1130L.m2244W(enumC7048o, EnumC7048o.f28391p));
        f8734h = new C7047n("<a\\b[^>]*>", enumC7048o);
        f8735i = new C7047n("<li\\b[^>]*>([\\s\\S]*?)</li>", enumC7048o);
        f8736j = new C7047n("<strong[^>]*>[\\s\\S]*?(\\d+)\\s*</strong>", enumC7048o);
        f8737k = new C7047n("<a\\b[^>]*class=[\"'][^\"']*anm_det_pop[^\"']*[\"'][^>]*>", enumC7048o);
    }

    /* renamed from: a */
    public static final String m4601a(String str) {
        if (str != null) {
            return (String) AbstractC1147p.m2302N0(1, AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(C7047n.m12321c(f8727a, str), new C2394d2(9))));
        }
        return null;
    }
}
