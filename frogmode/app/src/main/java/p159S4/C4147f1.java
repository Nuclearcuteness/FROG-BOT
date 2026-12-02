package p159S4;

import android.content.Context;
import android.widget.Toast;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourceVariant;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p091K4.C2657w;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.C3250A;
import p125O4.C3371d2;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p437y4.C12263z1;

/* renamed from: S4.f1 */
/* loaded from: classes3.dex */
public final class C4147f1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f15367A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f15368B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f15369C;

    /* renamed from: q */
    public int f15370q;

    /* renamed from: r */
    public /* synthetic */ Object f15371r;

    /* renamed from: s */
    public final /* synthetic */ String f15372s;

    /* renamed from: t */
    public final /* synthetic */ Context f15373t;

    /* renamed from: u */
    public final /* synthetic */ int f15374u;

    /* renamed from: v */
    public final /* synthetic */ Media f15375v;

    /* renamed from: w */
    public final /* synthetic */ Category f15376w;

    /* renamed from: x */
    public final /* synthetic */ EpisodeItem f15377x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5044e f15378y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f15379z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4147f1(String str, Context context, int i8, Media media, Category category, EpisodeItem episodeItem, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15372s = str;
        this.f15373t = context;
        this.f15374u = i8;
        this.f15375v = media;
        this.f15376w = category;
        this.f15377x = episodeItem;
        this.f15378y = interfaceC5044e;
        this.f15379z = interfaceC5122Z;
        this.f15367A = interfaceC5122Z2;
        this.f15368B = interfaceC5122Z3;
        this.f15369C = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4147f1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4147f1 c4147f1 = new C4147f1(this.f15372s, this.f15373t, this.f15374u, this.f15375v, this.f15376w, this.f15377x, this.f15378y, this.f15379z, this.f15367A, this.f15368B, this.f15369C, interfaceC2717d);
        c4147f1.f15371r = obj;
        return c4147f1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object mo3i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15370q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC5044e interfaceC5044e = this.f15378y;
                Integer num = new Integer(this.f15374u);
                this.f15370q = 1;
                mo3i = interfaceC5044e.mo3i(num, this);
                if (mo3i == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                mo3i = obj;
            }
            m7903z = (EpisodesResult) mo3i;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        int i9 = this.f15374u;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("Detail download catalog failed id=", i9, C3057n0.f11008a, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        EpisodesResult episodesResult = (EpisodesResult) m7903z;
        C0900B c0900b = C0900B.f3255a;
        if (episodesResult == null || episodesResult.isEmpty()) {
            InterfaceC5122Z interfaceC5122Z = this.f15379z;
            interfaceC5122Z.setValue(AbstractC1130L.m2240S((Set) interfaceC5122Z.getValue(), this.f15372s));
            Toast.makeText(this.f15373t, "No source lists this episode yet.", 1).show();
            return c0900b;
        }
        C3250A c3250a = C3250A.f11730a;
        Context context = this.f15373t;
        int i10 = this.f15374u;
        String preferred = this.f15375v.getTitle().getPreferred();
        String best = this.f15375v.getCoverImage().getBest();
        Category category = this.f15376w;
        String str = (String) this.f15367A.getValue();
        C12263z1 c12263z1 = C12263z1.f51811a;
        SourceVariant m7290b = AbstractC4112T0.m7290b(null, C12263z1.m19483k((String) this.f15367A.getValue(), this.f15376w), this.f15376w, AbstractC4002a.m7153D(this.f15368B));
        EpisodeItem episodeItem = this.f15377x;
        EnumC2935s enumC2935s = (EnumC2935s) this.f15369C.getValue();
        boolean m7153D = AbstractC4002a.m7153D(this.f15368B);
        C2657w c2657w = new C2657w(this.f15376w, this.f15377x, this.f15368B, this.f15373t, 3);
        AbstractC5444k.m9028h(preferred, "seriesTitle");
        AbstractC5444k.m9028h(category, "category");
        AbstractC5444k.m9028h(str, "preferredProvider");
        AbstractC5444k.m9028h(m7290b, "variant");
        AbstractC5444k.m9028h(episodeItem, "episode");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        C3250A.f11735f = context.getApplicationContext();
        C3371d2 c3371d2 = new C3371d2(i10, preferred, best, category, str, m7290b, episodeItem, episodesResult, enumC2935s, false, m7153D, false, null, 0, null, c2657w, 30720);
        if (!((Set) C3250A.f11738i.getValue()).contains(c3371d2.m6030g())) {
            C3250A.m5755e(false, AbstractC4759u.m7871M(c3371d2));
            C3057n0.f11008a.m5415e("Episode download queued from list id=" + c3371d2.m6030g() + " provider=" + str);
            C3250A.m5753c();
        }
        InterfaceC5122Z interfaceC5122Z2 = this.f15379z;
        interfaceC5122Z2.setValue(AbstractC1130L.m2240S((Set) interfaceC5122Z2.getValue(), this.f15372s));
        return c0900b;
    }
}
