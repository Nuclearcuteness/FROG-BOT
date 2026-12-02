package p125O4;

import android.content.Context;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p322k7.InterfaceC9519i;

/* renamed from: O4.W */
/* loaded from: classes3.dex */
public final class C3337W extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ EpisodeItem f11994A;

    /* renamed from: B */
    public final /* synthetic */ EpisodesResult f11995B;

    /* renamed from: C */
    public final /* synthetic */ Category f11996C;

    /* renamed from: D */
    public final /* synthetic */ SourceVariant f11997D;

    /* renamed from: E */
    public final /* synthetic */ String f11998E;

    /* renamed from: F */
    public final /* synthetic */ boolean f11999F;

    /* renamed from: G */
    public final /* synthetic */ EnumC2935s f12000G;

    /* renamed from: q */
    public Set f12001q;

    /* renamed from: r */
    public String f12002r;

    /* renamed from: s */
    public String f12003s;

    /* renamed from: t */
    public List f12004t;

    /* renamed from: u */
    public int f12005u;

    /* renamed from: v */
    public int f12006v;

    /* renamed from: w */
    public int f12007w;

    /* renamed from: x */
    public /* synthetic */ Object f12008x;

    /* renamed from: y */
    public final /* synthetic */ Context f12009y;

    /* renamed from: z */
    public final /* synthetic */ int f12010z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3337W(Context context, int i8, EpisodeItem episodeItem, EpisodesResult episodesResult, Category category, SourceVariant sourceVariant, String str, boolean z8, EnumC2935s enumC2935s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12009y = context;
        this.f12010z = i8;
        this.f11994A = episodeItem;
        this.f11995B = episodesResult;
        this.f11996C = category;
        this.f11997D = sourceVariant;
        this.f11998E = str;
        this.f11999F = z8;
        this.f12000G = enumC2935s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3337W) mo4m((InterfaceC2717d) obj2, (InterfaceC9519i) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3337W c3337w = new C3337W(this.f12009y, this.f12010z, this.f11994A, this.f11995B, this.f11996C, this.f11997D, this.f11998E, this.f11999F, this.f12000G, interfaceC2717d);
        c3337w.f12008x = obj;
        return c3337w;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00bb, code lost:
    
        if (r0.mo2j(r1, r28) == r10) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02ba A[PHI: r16
      0x02ba: PHI (r16v6 E6.B) = (r16v1 E6.B), (r16v1 E6.B), (r16v7 E6.B) binds: [B:66:0x02b7, B:57:0x0153, B:19:0x0297] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01ce -> B:9:0x01d1). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Context context;
        InterfaceC9519i interfaceC9519i;
        InterfaceC9519i interfaceC9519i2;
        C0900B c0900b;
        Context context2;
        Object m5802d;
        Set set;
        C0911j c0911j;
        Context context3;
        EpisodeItem episodeItem;
        EpisodesResult episodesResult;
        String sb;
        C3403k c3403k;
        String str;
        int i8;
        List list;
        List list2;
        int i9;
        Set set2;
        Set set3;
        InterfaceC9519i interfaceC9519i3;
        int i10;
        List list3;
        String str2;
        int i11;
        String str3;
        Context context4;
        Object m5802d2;
        C3473z2 c3473z2;
        C3398j c3398j;
        C0911j c0911j2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i12 = this.f12007w;
        C0900B c0900b2 = C0900B.f3255a;
        EnumC2935s enumC2935s = this.f12000G;
        String str4 = this.f11998E;
        Category category = this.f11996C;
        EpisodesResult episodesResult2 = this.f11995B;
        Context context5 = this.f12009y;
        EpisodeItem episodeItem2 = this.f11994A;
        switch (i12) {
            case 0:
                context = context5;
                AbstractC4759u.m7881Y(obj);
                interfaceC9519i = (InterfaceC9519i) this.f12008x;
                C3388h c3388h = C3388h.f12230a;
                this.f12008x = interfaceC9519i;
                this.f12007w = 1;
                break;
            case 1:
                context = context5;
                interfaceC9519i = (InterfaceC9519i) this.f12008x;
                AbstractC4759u.m7881Y(obj);
                interfaceC9519i2 = interfaceC9519i;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                this.f12008x = interfaceC9519i2;
                this.f12001q = linkedHashSet;
                this.f12007w = 2;
                c0900b = c0900b2;
                context2 = context;
                m5802d = AbstractC3265D2.m5802d(context2, this.f12010z, episodeItem2, episodesResult2, category, this.f11997D, str4, linkedHashSet, this.f11999F, this);
                if (m5802d != enumC2975a) {
                    set = linkedHashSet;
                    c0911j = (C0911j) m5802d;
                    String displayNumber = episodeItem2.getDisplayNumber();
                    String str5 = enumC2935s.f10606n;
                    context3 = context2;
                    StringBuilder sb2 = new StringBuilder("id=");
                    episodeItem = episodeItem2;
                    episodesResult = episodesResult2;
                    AbstractC5147m.m8425D(sb2, this.f12010z, " episode=", displayNumber, " quality=");
                    sb2.append(str5);
                    sb = sb2.toString();
                    if (c0911j != null) {
                        List list4 = (List) c0911j.f3269n;
                        if (!list4.isEmpty()) {
                            String str6 = (String) c0911j.f3268m;
                            set.add(str6);
                            Integer m5823o = AbstractC3265D2.m5823o(list4, enumC2935s);
                            int intValue = m5823o != null ? m5823o.intValue() : 0;
                            if (AbstractC3265D2.m5771B(list4, enumC2935s)) {
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                StringBuilder m519t = AbstractC0203L.m519t("Download quality check fits ", sb, " provider=", str6, " offered=");
                                m519t.append(list4);
                                c3057n0.m5415e(m519t.toString());
                                C3393i c3393i = new C3393i(str6, intValue);
                                this.f12008x = null;
                                this.f12001q = null;
                                this.f12007w = 4;
                                if (interfaceC9519i2.mo2j(c3393i, this) != enumC2975a) {
                                    return c0900b;
                                }
                            } else {
                                int i13 = intValue;
                                C3398j c3398j2 = new C3398j(str6, episodeItem.getDisplayNumber(), list4, i13, true, null);
                                str = str6;
                                i8 = i13;
                                this.f12008x = interfaceC9519i2;
                                this.f12001q = set;
                                this.f12002r = sb;
                                this.f12003s = str;
                                this.f12004t = list4;
                                this.f12005u = i8;
                                this.f12007w = 5;
                                if (interfaceC9519i2.mo2j(c3398j2, this) != enumC2975a) {
                                    list = list4;
                                    list2 = list;
                                    String str7 = str;
                                    i9 = 1;
                                    int i14 = i8;
                                    String str8 = sb;
                                    set2 = set;
                                    if (i9 < 6) {
                                        this.f12008x = interfaceC9519i2;
                                        this.f12001q = set2;
                                        this.f12002r = str8;
                                        this.f12003s = str7;
                                        this.f12004t = list2;
                                        this.f12005u = i14;
                                        this.f12006v = i9;
                                        this.f12007w = 6;
                                        EpisodesResult episodesResult3 = episodesResult;
                                        i11 = i14;
                                        episodesResult2 = episodesResult3;
                                        String str9 = str7;
                                        episodeItem2 = episodeItem;
                                        str3 = str8;
                                        context4 = context3;
                                        m5802d2 = AbstractC3265D2.m5802d(context4, this.f12010z, episodeItem2, episodesResult2, category, this.f11997D, str4, set2, this.f11999F, this);
                                        if (m5802d2 != enumC2975a) {
                                            interfaceC9519i3 = interfaceC9519i2;
                                            str2 = str9;
                                            c0911j2 = (C0911j) m5802d2;
                                            if (c0911j2 != null) {
                                                set3 = set2;
                                                str8 = str3;
                                                i10 = i11;
                                                list3 = list2;
                                                c3473z2 = null;
                                                C3057n0 c3057n02 = C3057n0.f11008a;
                                                String str10 = c3473z2 != null ? c3473z2.f12583a : null;
                                                Integer num = c3473z2 != null ? new Integer(c3473z2.f12584b) : null;
                                                StringBuilder m519t2 = AbstractC0203L.m519t("Download quality check misses ", str8, " provider=", str2, " offered=");
                                                m519t2.append(list3);
                                                m519t2.append(" alternative=");
                                                m519t2.append(str10);
                                                m519t2.append(":");
                                                m519t2.append(num);
                                                m519t2.append(" tried=");
                                                m519t2.append(set3);
                                                c3057n02.m5415e(m519t2.toString());
                                                c3398j = new C3398j(str2, episodeItem2.getDisplayNumber(), list3, i10, false, c3473z2);
                                                this.f12008x = null;
                                                this.f12001q = null;
                                                this.f12002r = null;
                                                this.f12003s = null;
                                                this.f12004t = null;
                                                this.f12007w = 7;
                                                if (interfaceC9519i3.mo2j(c3398j, this) == enumC2975a) {
                                                }
                                            } else {
                                                String str11 = (String) c0911j2.f3268m;
                                                List list5 = (List) c0911j2.f3269n;
                                                context3 = context4;
                                                set2.add(str11);
                                                if (list5.isEmpty() || !AbstractC3265D2.m5771B(list5, enumC2935s)) {
                                                    i9++;
                                                    str8 = str3;
                                                    i14 = i11;
                                                    episodeItem = episodeItem2;
                                                    episodesResult = episodesResult2;
                                                    str7 = str2;
                                                    interfaceC9519i2 = interfaceC9519i3;
                                                    if (i9 < 6) {
                                                        int i15 = i14;
                                                        String str12 = str7;
                                                        episodeItem2 = episodeItem;
                                                        set3 = set2;
                                                        interfaceC9519i3 = interfaceC9519i2;
                                                        i10 = i15;
                                                        list3 = list2;
                                                        str2 = str12;
                                                        c3473z2 = null;
                                                        C3057n0 c3057n022 = C3057n0.f11008a;
                                                        if (c3473z2 != null) {
                                                        }
                                                        if (c3473z2 != null) {
                                                        }
                                                        StringBuilder m519t22 = AbstractC0203L.m519t("Download quality check misses ", str8, " provider=", str2, " offered=");
                                                        m519t22.append(list3);
                                                        m519t22.append(" alternative=");
                                                        m519t22.append(str10);
                                                        m519t22.append(":");
                                                        m519t22.append(num);
                                                        m519t22.append(" tried=");
                                                        m519t22.append(set3);
                                                        c3057n022.m5415e(m519t22.toString());
                                                        c3398j = new C3398j(str2, episodeItem2.getDisplayNumber(), list3, i10, false, c3473z2);
                                                        this.f12008x = null;
                                                        this.f12001q = null;
                                                        this.f12002r = null;
                                                        this.f12003s = null;
                                                        this.f12004t = null;
                                                        this.f12007w = 7;
                                                        if (interfaceC9519i3.mo2j(c3398j, this) == enumC2975a) {
                                                        }
                                                    }
                                                } else {
                                                    Integer m5823o2 = AbstractC3265D2.m5823o(list5, enumC2935s);
                                                    C3473z2 c3473z22 = new C3473z2(str11, m5823o2 != null ? m5823o2.intValue() : 0);
                                                    set3 = set2;
                                                    i10 = i11;
                                                    list3 = list2;
                                                    c3473z2 = c3473z22;
                                                    str8 = str3;
                                                    C3057n0 c3057n0222 = C3057n0.f11008a;
                                                    if (c3473z2 != null) {
                                                    }
                                                    if (c3473z2 != null) {
                                                    }
                                                    StringBuilder m519t222 = AbstractC0203L.m519t("Download quality check misses ", str8, " provider=", str2, " offered=");
                                                    m519t222.append(list3);
                                                    m519t222.append(" alternative=");
                                                    m519t222.append(str10);
                                                    m519t222.append(":");
                                                    m519t222.append(num);
                                                    m519t222.append(" tried=");
                                                    m519t222.append(set3);
                                                    c3057n0222.m5415e(m519t222.toString());
                                                    c3398j = new C3398j(str2, episodeItem2.getDisplayNumber(), list3, i10, false, c3473z2);
                                                    this.f12008x = null;
                                                    this.f12001q = null;
                                                    this.f12002r = null;
                                                    this.f12003s = null;
                                                    this.f12004t = null;
                                                    this.f12007w = 7;
                                                    if (interfaceC9519i3.mo2j(c3398j, this) == enumC2975a) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    AbstractC0165m.m381D("Download quality check unknown ", sb, " provider=", c0911j == null ? (String) c0911j.f3268m : null, C3057n0.f11008a);
                    c3403k = C3403k.f12299a;
                    this.f12008x = null;
                    this.f12001q = null;
                    this.f12007w = 3;
                    if (interfaceC9519i2.mo2j(c3403k, this) == enumC2975a) {
                    }
                }
                return enumC2975a;
            case 2:
                Set set4 = this.f12001q;
                InterfaceC9519i interfaceC9519i4 = (InterfaceC9519i) this.f12008x;
                AbstractC4759u.m7881Y(obj);
                set = set4;
                interfaceC9519i2 = interfaceC9519i4;
                c0900b = c0900b2;
                context2 = context5;
                m5802d = obj;
                c0911j = (C0911j) m5802d;
                String displayNumber2 = episodeItem2.getDisplayNumber();
                String str52 = enumC2935s.f10606n;
                context3 = context2;
                StringBuilder sb22 = new StringBuilder("id=");
                episodeItem = episodeItem2;
                episodesResult = episodesResult2;
                AbstractC5147m.m8425D(sb22, this.f12010z, " episode=", displayNumber2, " quality=");
                sb22.append(str52);
                sb = sb22.toString();
                if (c0911j != null) {
                }
                AbstractC0165m.m381D("Download quality check unknown ", sb, " provider=", c0911j == null ? (String) c0911j.f3268m : null, C3057n0.f11008a);
                c3403k = C3403k.f12299a;
                this.f12008x = null;
                this.f12001q = null;
                this.f12007w = 3;
                if (interfaceC9519i2.mo2j(c3403k, this) == enumC2975a) {
                    return enumC2975a;
                }
                break;
            case 3:
                AbstractC4759u.m7881Y(obj);
                return c0900b2;
            case 4:
                AbstractC4759u.m7881Y(obj);
                return c0900b2;
            case 5:
                i8 = this.f12005u;
                list = this.f12004t;
                str = this.f12003s;
                sb = this.f12002r;
                set = this.f12001q;
                interfaceC9519i2 = (InterfaceC9519i) this.f12008x;
                AbstractC4759u.m7881Y(obj);
                episodeItem = episodeItem2;
                episodesResult = episodesResult2;
                c0900b = c0900b2;
                context3 = context5;
                list2 = list;
                String str72 = str;
                i9 = 1;
                int i142 = i8;
                String str82 = sb;
                set2 = set;
                if (i9 < 6) {
                }
                break;
            case 6:
                int i16 = this.f12006v;
                int i17 = this.f12005u;
                List list6 = this.f12004t;
                str2 = this.f12003s;
                String str13 = this.f12002r;
                Set set5 = this.f12001q;
                InterfaceC9519i interfaceC9519i5 = (InterfaceC9519i) this.f12008x;
                AbstractC4759u.m7881Y(obj);
                list2 = list6;
                i11 = i17;
                c0900b = c0900b2;
                set2 = set5;
                i9 = i16;
                str3 = str13;
                m5802d2 = obj;
                interfaceC9519i3 = interfaceC9519i5;
                context4 = context5;
                c0911j2 = (C0911j) m5802d2;
                if (c0911j2 != null) {
                }
                break;
            case 7:
                AbstractC4759u.m7881Y(obj);
                return c0900b2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
