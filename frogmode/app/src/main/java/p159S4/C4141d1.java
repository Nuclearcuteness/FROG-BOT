package p159S4;

import android.content.Context;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3337W;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p210Y3.C5755l;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;
import p322k7.C9536s;

/* renamed from: S4.d1 */
/* loaded from: classes3.dex */
public final class C4141d1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5044e f15323A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f15324B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f15325C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f15326D;

    /* renamed from: q */
    public EpisodeItem f15327q;

    /* renamed from: r */
    public int f15328r;

    /* renamed from: s */
    public /* synthetic */ Object f15329s;

    /* renamed from: t */
    public final /* synthetic */ EpisodeItem f15330t;

    /* renamed from: u */
    public final /* synthetic */ Context f15331u;

    /* renamed from: v */
    public final /* synthetic */ int f15332v;

    /* renamed from: w */
    public final /* synthetic */ SourceVariant f15333w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f15334x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f15335y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f15336z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4141d1(EpisodeItem episodeItem, Context context, int i8, SourceVariant sourceVariant, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15330t = episodeItem;
        this.f15331u = context;
        this.f15332v = i8;
        this.f15333w = sourceVariant;
        this.f15334x = interfaceC5122Z;
        this.f15335y = interfaceC5122Z2;
        this.f15336z = interfaceC5122Z3;
        this.f15323A = interfaceC5044e;
        this.f15324B = interfaceC5122Z4;
        this.f15325C = interfaceC5122Z5;
        this.f15326D = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4141d1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f15325C;
        InterfaceC5122Z interfaceC5122Z2 = this.f15326D;
        C4141d1 c4141d1 = new C4141d1(this.f15330t, this.f15331u, this.f15332v, this.f15333w, this.f15334x, this.f15335y, this.f15336z, this.f15323A, this.f15324B, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
        c4141d1.f15329s = obj;
        return c4141d1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(1:(1:(1:(2:6|7)(2:9|10))(11:11|12|13|14|15|16|17|(1:19)|20|(3:22|(1:24)(1:29)|(2:26|(1:28)))|30))(1:34))(3:43|(1:49)|30)|35|36|37|(8:39|15|16|17|(0)|20|(0)|30)|28|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        r8 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0072, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(600, r22) == r2) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EpisodeItem episodeItem;
        EpisodeItem episodeItem2;
        Object mo3i;
        Object m7903z;
        EpisodesResult episodesResult;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15328r;
        InterfaceC5122Z interfaceC5122Z = this.f15336z;
        C0900B c0900b = C0900B.f3255a;
        int i9 = this.f15332v;
        InterfaceC5122Z interfaceC5122Z2 = this.f15334x;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f15329s;
            interfaceC5122Z2.setValue(null);
            if (((Boolean) this.f15335y.getValue()).booleanValue() && ((EnumC2935s) interfaceC5122Z.getValue()) != EnumC2935s.f10602q && (episodeItem = this.f15330t) != null) {
                this.f15329s = interfaceC7631D;
                this.f15327q = episodeItem;
                this.f15328r = 1;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return c0900b;
            }
            episodeItem2 = (EpisodeItem) this.f15329s;
            try {
                AbstractC4759u.m7881Y(obj);
                mo3i = obj;
                m7903z = (EpisodesResult) mo3i;
            } catch (Throwable th) {
                th = th;
                m7903z = AbstractC4759u.m7903z(th);
                EpisodeItem episodeItem3 = episodeItem2;
                if (m7903z instanceof C0913l) {
                }
                episodesResult = (EpisodesResult) m7903z;
                if (episodesResult != null) {
                }
                return c0900b;
            }
            EpisodeItem episodeItem32 = episodeItem2;
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            episodesResult = (EpisodesResult) m7903z;
            if (episodesResult != null) {
                EpisodesResult episodesResult2 = !episodesResult.isEmpty() ? episodesResult : null;
                if (episodesResult2 != null) {
                    Category category = (Category) this.f15324B.getValue();
                    String str = (String) this.f15325C.getValue();
                    EnumC2935s enumC2935s = (EnumC2935s) interfaceC5122Z.getValue();
                    boolean booleanValue = ((Boolean) this.f15326D.getValue()).booleanValue();
                    Context context = this.f15331u;
                    AbstractC5444k.m9028h(episodeItem32, "episode");
                    AbstractC5444k.m9028h(category, "category");
                    SourceVariant sourceVariant = this.f15333w;
                    AbstractC5444k.m9028h(sourceVariant, "variant");
                    AbstractC5444k.m9028h(str, "preferredProvider");
                    AbstractC5444k.m9028h(enumC2935s, "quality");
                    C9536s c9536s = new C9536s(AbstractC9502Z.m15760n(new C5755l(new C3337W(context, this.f15332v, episodeItem32, episodesResult2, category, sourceVariant, str, booleanValue, enumC2935s, null)), AbstractC7655P.f31476b), new C4135b1(i9, null));
                    C4138c1 c4138c1 = new C4138c1(0, interfaceC5122Z2);
                    this.f15329s = null;
                    this.f15327q = null;
                    this.f15328r = 3;
                    if (c9536s.mo5838b(c4138c1, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
            }
            return c0900b;
        }
        EpisodeItem episodeItem4 = this.f15327q;
        AbstractC4759u.m7881Y(obj);
        episodeItem = episodeItem4;
        InterfaceC5044e interfaceC5044e = this.f15323A;
        Integer num = new Integer(i9);
        this.f15329s = episodeItem;
        this.f15327q = null;
        this.f15328r = 2;
        mo3i = interfaceC5044e.mo3i(num, this);
        if (mo3i != enumC2975a) {
            episodeItem2 = episodeItem;
            m7903z = (EpisodesResult) mo3i;
            EpisodeItem episodeItem322 = episodeItem2;
            if (m7903z instanceof C0913l) {
            }
            episodesResult = (EpisodesResult) m7903z;
            if (episodesResult != null) {
            }
            return c0900b;
        }
        return enumC2975a;
    }
}
