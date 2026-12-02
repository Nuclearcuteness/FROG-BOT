package p159S4;

import com.anilili.data.model.Media;
import p017C.C0404d;
import p039E4.C0798A;
import p039E4.C0799B;
import p039E4.C0854p0;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p342n0.C10257p;

/* renamed from: S4.P */
/* loaded from: classes3.dex */
public final class C4100P implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f15038m;

    /* renamed from: n */
    public final /* synthetic */ Media f15039n;

    /* renamed from: o */
    public final /* synthetic */ String f15040o;

    /* renamed from: p */
    public final /* synthetic */ boolean f15041p;

    /* renamed from: q */
    public final /* synthetic */ C0799B f15042q;

    /* renamed from: r */
    public final /* synthetic */ C0854p0 f15043r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f15044s;

    /* renamed from: t */
    public final /* synthetic */ C10257p f15045t;

    /* renamed from: u */
    public final /* synthetic */ C10257p f15046u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f15047v;

    public C4100P(boolean z8, Media media, String str, boolean z9, C0799B c0799b, C0854p0 c0854p0, InterfaceC5040a interfaceC5040a, C10257p c10257p, C10257p c10257p2, InterfaceC5040a interfaceC5040a2) {
        this.f15038m = z8;
        this.f15039n = media;
        this.f15040o = str;
        this.f15041p = z9;
        this.f15042q = c0799b;
        this.f15043r = c0854p0;
        this.f15044s = interfaceC5040a;
        this.f15045t = c10257p;
        this.f15046u = c10257p2;
        this.f15047v = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Integer num;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Media media = this.f15039n;
            String preferred = media.getTitle().getPreferred();
            String best = media.getCoverImage().getBest();
            String format = media.getFormat();
            String m12389G0 = format != null ? AbstractC7056w.m12389G0(format, '_', ' ') : null;
            Integer seasonYear = media.getSeasonYear();
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m12389G0, seasonYear != null ? seasonYear.toString() : null}), " · ", null, null, 0, null, null, 62);
            if (AbstractC7049p.m12354c1(m2306R0)) {
                m2306R0 = null;
            }
            String format2 = media.getFormat();
            int id = media.getId();
            Integer episodes = media.getEpisodes();
            if (episodes == null) {
                num = AbstractC3488b.m6374O(media.getFormat()) ? 1 : null;
            } else {
                num = episodes;
            }
            C0798A c0798a = C0799B.Companion;
            AbstractC4167m0.m7345b(this.f15038m, preferred, best, m2306R0, this.f15040o, this.f15041p, this.f15042q, format2, id, num, this.f15043r, this.f15044s, this.f15045t, this.f15046u, this.f15047v, c5155q, 18350080);
        }
        return C0900B.f3255a;
    }
}
