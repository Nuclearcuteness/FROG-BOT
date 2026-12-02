package p125O4;

import android.content.Context;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import java.util.Set;
import p002A1.C0027a;
import p005A4.AbstractC0165m;
import p005A4.C0158f;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p091K4.C1995A1;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p259d7.C6899j;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12193c0;
import p437y4.C12221l1;

/* renamed from: O4.z */
/* loaded from: classes3.dex */
public final class C3470z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public double f12569q;

    /* renamed from: r */
    public int f12570r;

    /* renamed from: s */
    public /* synthetic */ Object f12571s;

    /* renamed from: t */
    public final /* synthetic */ C3389h0 f12572t;

    /* renamed from: u */
    public final /* synthetic */ String f12573u;

    /* renamed from: v */
    public final /* synthetic */ String f12574v;

    /* renamed from: w */
    public final /* synthetic */ Set f12575w;

    /* renamed from: x */
    public final /* synthetic */ int f12576x;

    /* renamed from: y */
    public final /* synthetic */ Context f12577y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3470z(C3389h0 c3389h0, String str, String str2, Set set, int i8, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12572t = c3389h0;
        this.f12573u = str;
        this.f12574v = str2;
        this.f12575w = set;
        this.f12576x = i8;
        this.f12577y = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3470z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3470z c3470z = new C3470z(this.f12572t, this.f12573u, this.f12574v, this.f12575w, this.f12576x, this.f12577y, interfaceC2717d);
        c3470z.f12571s = obj;
        return c3470z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        ?? r3;
        SourceVariant defaultFor;
        double doubleValue;
        Object m13230k;
        Category category;
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f12570r;
        C0900B c0900b = C0900B.f3255a;
        C3389h0 c3389h0 = this.f12572t;
        Object obj2 = null;
        String str = this.f12573u;
        try {
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                String str2 = c3389h0.f12234c;
                Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(str2).toString());
                if (m12381w0 == null) {
                    AbstractC0165m.m381D("Episode download resend has no episode number id=", str, " episode=", str2, C3057n0.f11008a);
                    C3467y0 c3467y0 = C3467y0.f12539a;
                    C3467y0.m6267v(str);
                    return c0900b;
                }
                doubleValue = m12381w0.doubleValue();
                Category from = Category.Companion.from(c3389h0.f12239h);
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                int i10 = c3389h0.f12232a;
                this.f12571s = from;
                this.f12569q = doubleValue;
                this.f12570r = 1;
                m13230k = AbstractC7635F.m13230k(new C12193c0(c12221l1, i10, null), this);
                category = from;
                if (m13230k == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                doubleValue = this.f12569q;
                Category category2 = (Category) this.f12571s;
                AbstractC4759u.m7881Y(obj);
                m13230k = obj;
                category = category2;
            }
            m7903z = (EpisodesResult) m13230k;
            r3 = category;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
            r3 = i9;
        }
        Category category3 = r3;
        double d8 = doubleValue;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Episode download resend catalog failed", m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        EpisodesResult episodesResult = (EpisodesResult) m7903z;
        if (episodesResult == null) {
            C3467y0 c3467y02 = C3467y0.f12539a;
            C3467y0.m6267v(str);
            return c0900b;
        }
        C6899j c6899j = new C6899j(new C6900k(AbstractC1147p.m2292D0(episodesResult.getProviders()), new C0158f(14, category3), C6908s.f27715u));
        while (true) {
            if (!c6899j.hasNext()) {
                break;
            }
            Object next = c6899j.next();
            if (((EpisodeItem) next).getNumber() == d8) {
                obj2 = next;
                break;
            }
        }
        EpisodeItem episodeItem = (EpisodeItem) obj2;
        EpisodeItem episodeItem2 = episodeItem == null ? new EpisodeItem("", d8, c3389h0.f12235d, (String) null, c3389h0.f12236e, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null) : episodeItem;
        String str3 = this.f12574v;
        if (str3 == null) {
            str3 = (String) ((C9528m0) C2880c2.f10297o2.f40064m).getValue();
        }
        String str4 = str3;
        String str5 = c3389h0.f12241j;
        if (str5 == null || (defaultFor = SourceVariant.Companion.fromRoute(str5)) == null) {
            defaultFor = SourceVariant.Companion.defaultFor(category3);
        }
        SourceVariant sourceVariant = defaultFor;
        EnumC2935s.f10601p.getClass();
        EnumC2935s m28h = C0027a.m28h(c3389h0.f12249r);
        C3466y c3466y = new C3466y(i8, this.f12577y, str);
        C1995A1 c1995a1 = new C1995A1(str, 8);
        Set set = this.f12575w;
        C3371d2 c3371d2 = new C3371d2(c3389h0.f12232a, c3389h0.f12233b, c3389h0.f12237f, category3, str4, sourceVariant, episodeItem2, episodesResult, m28h, false, c3389h0.f12242k, false, set, this.f12576x, c3466y, c1995a1, 2048);
        if (((Set) C3250A.f11738i.getValue()).contains(c3371d2.m6030g())) {
            C3467y0 c3467y03 = C3467y0.f12539a;
            C3467y0.m6267v(str);
            return c0900b;
        }
        C3250A c3250a = C3250A.f11730a;
        C3250A.m5755e(false, AbstractC4759u.m7871M(c3371d2));
        C3057n0.f11008a.m5415e("Episode download resend queued id=" + c3371d2.m6030g() + " excluded=" + set + " preferred=" + str4 + " freshResolves=" + this.f12576x);
        C3250A.m5753c();
        return c0900b;
    }
}
