package p437y4;

import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p320k5.AbstractC9300h2;

/* renamed from: y4.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12118B implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f51134m;

    /* renamed from: n */
    public final /* synthetic */ C12221l1 f51135n;

    /* renamed from: o */
    public final /* synthetic */ int f51136o;

    /* renamed from: p */
    public final /* synthetic */ double f51137p;

    public /* synthetic */ C12118B(boolean z8, C12221l1 c12221l1, int i8, double d8) {
        this.f51134m = z8;
        this.f51135n = c12221l1;
        this.f51136o = i8;
        this.f51137p = d8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str;
        SourceVariant sourceVariant;
        C12117A1 c12117a1 = (C12117A1) obj;
        Exception exc = (Exception) obj2;
        AbstractC5444k.m9028h(c12117a1, "candidate");
        AbstractC5444k.m9028h(exc, "error");
        boolean z8 = this.f51134m;
        String str2 = c12117a1.f51131a;
        if (z8) {
            AbstractC9300h2.m15450a("anime", str2, AbstractC9300h2.m15451b(exc));
        }
        C6491A c6491a = this.f51135n.f51600m;
        EnumC12162P1 enumC12162P1 = EnumC12162P1.f51303m;
        int i8 = this.f51136o;
        double d8 = this.f51137p;
        long m11261P = C6491A.m11261P(c6491a, str2, i8, d8, enumC12162P1, exc, c12117a1.f51133c, null, null, 192);
        String m7150A = AbstractC4002a.m7150A(exc);
        String message = exc.getMessage();
        if (message == null || (str = message.toString()) == null) {
            str = "";
        }
        boolean m19464d = AbstractC12248u1.m19464d(m7150A, str);
        SourceVariant sourceVariant2 = c12117a1.f51133c;
        if (m19464d) {
            sourceVariant = sourceVariant2;
            AbstractC3656a.m6791P(EnumC3170a.f11376J, new Object[0], null, exc, AbstractC1125G.m2226e0(new C0911j("provider", str2), new C0911j("variant", sourceVariant2.getRoute()), new C0911j("anilistId", Integer.valueOf(i8)), new C0911j("episode", Double.valueOf(d8)), new C0911j("cooldownMs", Long.valueOf(m11261P))), 2);
        } else {
            sourceVariant = sourceVariant2;
        }
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder m519t = AbstractC0203L.m519t("Source resolve failed provider=", str2, " variant=", sourceVariant.getRoute(), " id=");
        m519t.append(i8);
        m519t.append(" episode=");
        m519t.append(d8);
        m519t.append(" cooldownMs=");
        m519t.append(m11261P);
        c3057n0.m5419t(m519t.toString(), exc);
        return C0900B.f3255a;
    }
}
