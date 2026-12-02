package p264e5;

import android.content.Context;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.AbstractC6201Y;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.StudioNode;
import com.anilili.data.model.WatchedFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p039E4.AbstractC0832e0;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1965l;
import p100L4.C2880c2;
import p100L4.C2933r0;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p133P4.C3530u;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p193W4.AbstractC5347f2;
import p193W4.C5257D0;
import p193W4.C5379n2;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p304j$.time.LocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p395t2.AbstractC10980c;
import p423w7.C11862s;
import p437y4.C12221l1;

/* renamed from: e5.I0 */
/* loaded from: classes.dex */
public final class C6961I0 extends AbstractC6201Y {

    /* renamed from: N */
    public static final List f27898N = AbstractC1148q.m2345h0("Action", "Adventure", "Fantasy", "Romance", "Comedy", "Drama", "Mystery", "Horror", "Sci-Fi", "Slice of Life", "Sports", "Supernatural", "Psychological", "Thriller");

    /* renamed from: O */
    public static final List f27899O = AbstractC1148q.m2345h0(new C6982b("TRENDING_DESC", "Trending"), new C6982b("POPULARITY_DESC", "Most popular"), new C6982b("SCORE_DESC", "Highest rated"), new C6982b("FAVOURITES_DESC", "Most favorited"), new C6982b("START_DATE_DESC", "Newest"), new C6982b("START_DATE", "Oldest"), new C6982b("UPDATED_AT_DESC", "Recently updated"), new C6982b("TITLE_ROMAJI", "A–Z"));

    /* renamed from: P */
    public static final List f27900P = AbstractC1148q.m2345h0("Action", "Adventure", "Comedy", "Drama", "Fantasy", "Romance", "Sci-Fi", "Slice of Life", "Sports", "Supernatural", "Mystery", "Thriller");

    /* renamed from: Q */
    public static final List f27901Q = AbstractC1148q.m2345h0(new C6982b("TRENDING_DESC", "Trending"), new C6982b("POPULARITY_DESC", "Most popular"), new C6982b("SCORE_DESC", "Highest rated"), new C6982b("FAVOURITES_DESC", "Most favorited"), new C6982b("START_DATE_DESC", "Newest"), new C6982b("START_DATE", "Oldest"), new C6982b("EPISODES_DESC", "Most episodes"), new C6982b("TITLE_ROMAJI", "A–Z"));

    /* renamed from: R */
    public static final List f27902R = AbstractC1148q.m2345h0(new C6982b("WINTER", "Winter"), new C6982b("SPRING", "Spring"), new C6982b("SUMMER", "Summer"), new C6982b("FALL", "Fall"));

    /* renamed from: S */
    public static final List f27903S = AbstractC1148q.m2345h0(new C6982b("RELEASING", "Ongoing"), new C6982b("FINISHED", "Completed"), new C6982b("NOT_YET_RELEASED", "Upcoming"), new C6982b("HIATUS", "On hiatus"), new C6982b("CANCELLED", "Cancelled"));

    /* renamed from: T */
    public static final List f27904T = AbstractC1148q.m2345h0(new C6982b("TV", "TV"), new C6982b("MOVIE", "Movie"), new C6982b("TV_SHORT", "TV short"), new C6982b("OVA", "OVA"), new C6982b("ONA", "ONA"), new C6982b("SPECIAL", "Special"), new C6982b("MUSIC", "Music"));

    /* renamed from: U */
    public static final List f27905U = AbstractC1148q.m2345h0(60, 70, 80, 90);

    /* renamed from: V */
    public static final List f27906V = AbstractC1148q.m2345h0(new C6982b("JP", "Japan"), new C6982b("CN", "China"), new C6982b("KR", "South Korea"));

    /* renamed from: W */
    public static final List f27907W = AbstractC1148q.m2345h0(new C6982b("ORIGINAL", "Original"), new C6982b("MANGA", "Manga"), new C6982b("LIGHT_NOVEL", "Light novel"), new C6982b("NOVEL", "Novel"), new C6982b("VISUAL_NOVEL", "Visual novel"), new C6982b("VIDEO_GAME", "Game"), new C6982b("OTHER", "Other"));

    /* renamed from: X */
    public static final List f27908X = AbstractC1148q.m2345h0(new C7010p("1–12", 1, 12), new C7010p("13–26", 13, 26), new C7010p("27–51", 27, 51), new C7010p("52+", 52, null));

    /* renamed from: A */
    public final C9497U f27909A;

    /* renamed from: B */
    public final C5136g0 f27910B;

    /* renamed from: C */
    public final C9528m0 f27911C;

    /* renamed from: D */
    public final C9497U f27912D;

    /* renamed from: E */
    public final C9528m0 f27913E;

    /* renamed from: F */
    public final C9497U f27914F;

    /* renamed from: G */
    public C7636F0 f27915G;

    /* renamed from: H */
    public DiscoverFilters f27916H;

    /* renamed from: I */
    public C7636F0 f27917I;

    /* renamed from: J */
    public C7636F0 f27918J;

    /* renamed from: K */
    public int f27919K;

    /* renamed from: L */
    public boolean f27920L;

    /* renamed from: M */
    public int f27921M;

    /* renamed from: b */
    public final boolean f27922b;

    /* renamed from: c */
    public final C12221l1 f27923c;

    /* renamed from: d */
    public final ConcurrentHashMap f27924d;

    /* renamed from: e */
    public final C5136g0 f27925e;

    /* renamed from: f */
    public final C9497U f27926f;

    /* renamed from: g */
    public final C9497U f27927g;

    /* renamed from: h */
    public final C9528m0 f27928h;

    /* renamed from: i */
    public final C9497U f27929i;

    /* renamed from: j */
    public C7636F0 f27930j;

    /* renamed from: k */
    public final C9528m0 f27931k;

    /* renamed from: l */
    public final C9497U f27932l;

    /* renamed from: m */
    public String f27933m;

    /* renamed from: n */
    public final C9528m0 f27934n;

    /* renamed from: o */
    public final C9497U f27935o;

    /* renamed from: p */
    public final C9528m0 f27936p;

    /* renamed from: q */
    public final C9497U f27937q;

    /* renamed from: r */
    public final C9528m0 f27938r;

    /* renamed from: s */
    public final C9497U f27939s;

    /* renamed from: t */
    public final C9528m0 f27940t;

    /* renamed from: u */
    public final C9497U f27941u;

    /* renamed from: v */
    public final C9528m0 f27942v;

    /* renamed from: w */
    public final C9497U f27943w;

    /* renamed from: x */
    public final C9528m0 f27944x;

    /* renamed from: y */
    public final C9497U f27945y;

    /* renamed from: z */
    public final C9528m0 f27946z;

    public C6961I0() {
        this(null, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x009c, code lost:
    
        if (r3 == r5) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m12245e(C6961I0 c6961i0, DiscoverFilters discoverFilters, boolean z8, AbstractC3097c abstractC3097c) {
        C6947B0 c6947b0;
        int i8;
        DiscoverFilters discoverFilters2;
        DiscoverFilters discoverFilters3;
        String str;
        MediaPage mediaPage;
        boolean z9;
        String str2;
        String str3;
        DiscoverFilters discoverFilters4;
        DiscoverFilters discoverFilters5;
        String str4;
        Object m7903z;
        Throwable m1988a;
        DiscoverFilters discoverFilters6 = discoverFilters;
        boolean z10 = z8;
        c6961i0.getClass();
        if (abstractC3097c instanceof C6947B0) {
            c6947b0 = (C6947B0) abstractC3097c;
            int i9 = c6947b0.f27824x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c6947b0.f27824x = i9 - Integer.MIN_VALUE;
                Object obj = c6947b0.f27822v;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c6947b0.f27824x;
                C12221l1 c12221l1 = c6961i0.f27923c;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (c6961i0.f27922b) {
                        c6947b0.f27816p = discoverFilters6;
                        c6947b0.f27824x = 1;
                        obj = c6961i0.m12261l(discoverFilters6, 1, c6947b0);
                        if (obj != obj2) {
                            discoverFilters2 = discoverFilters6;
                            return new C6945A0((MediaPage) obj, discoverFilters2, null);
                        }
                    } else {
                        c6947b0.f27816p = discoverFilters6;
                        c6947b0.f27821u = z10;
                        c6947b0.f27824x = 2;
                        obj = c12221l1.m19440n(discoverFilters6, 1, z10, c6947b0);
                    }
                    return obj2;
                }
                if (i8 == 1) {
                    discoverFilters2 = c6947b0.f27816p;
                    AbstractC4759u.m7881Y(obj);
                    return new C6945A0((MediaPage) obj, discoverFilters2, null);
                }
                if (i8 == 2) {
                    boolean z11 = c6947b0.f27821u;
                    DiscoverFilters discoverFilters7 = c6947b0.f27816p;
                    AbstractC4759u.m7881Y(obj);
                    z10 = z11;
                    discoverFilters6 = discoverFilters7;
                    MediaPage mediaPage2 = (MediaPage) obj;
                    String obj3 = AbstractC7049p.m12333E1(discoverFilters6.getQuery()).toString();
                    if (obj3.length() == 0 || mediaPage2.getItems().size() >= 10 || AbstractC5444k.m9023c(c6961i0.f27933m, discoverFilters6.getQuery())) {
                        return new C6945A0(mediaPage2, discoverFilters6, null);
                    }
                    c6947b0.f27816p = discoverFilters6;
                    c6947b0.f27817q = mediaPage2;
                    c6947b0.f27818r = obj3;
                    c6947b0.f27821u = z10;
                    c6947b0.f27824x = 3;
                    Object m19423b0 = c12221l1.m19423b0(obj3, c6947b0);
                    if (m19423b0 != obj2) {
                        discoverFilters3 = discoverFilters6;
                        str = obj3;
                        mediaPage = mediaPage2;
                        obj = m19423b0;
                        z9 = z10;
                        str2 = (String) obj;
                        if (str2 != null) {
                        }
                    }
                    return obj2;
                }
                if (i8 == 3) {
                    z9 = c6947b0.f27821u;
                    str = c6947b0.f27818r;
                    MediaPage mediaPage3 = c6947b0.f27817q;
                    DiscoverFilters discoverFilters8 = c6947b0.f27816p;
                    AbstractC4759u.m7881Y(obj);
                    discoverFilters3 = discoverFilters8;
                    mediaPage = mediaPage3;
                    str2 = (String) obj;
                    if (str2 != null) {
                        return new C6945A0(mediaPage, discoverFilters3, null);
                    }
                    if (!mediaPage.getItems().isEmpty()) {
                        return new C6945A0(mediaPage, discoverFilters3, new C7012q(str, str2, false));
                    }
                    DiscoverFilters copy$default = DiscoverFilters.copy$default(discoverFilters3, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null);
                    try {
                        c6947b0.f27816p = discoverFilters3;
                        c6947b0.f27817q = mediaPage;
                        c6947b0.f27818r = str;
                        c6947b0.f27819s = str2;
                        c6947b0.f27820t = copy$default;
                        c6947b0.f27824x = 4;
                        obj = c12221l1.m19440n(copy$default, 1, z9, c6947b0);
                        if (obj != obj2) {
                            str3 = str;
                            discoverFilters4 = copy$default;
                            discoverFilters5 = discoverFilters3;
                            str4 = str2;
                        }
                        return obj2;
                    } catch (Throwable th) {
                        th = th;
                        str3 = str;
                        discoverFilters4 = copy$default;
                        discoverFilters5 = discoverFilters3;
                        str4 = str2;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        MediaPage mediaPage4 = (MediaPage) m7903z;
                        if (mediaPage4 != null) {
                        }
                    }
                }
                if (i8 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                discoverFilters4 = c6947b0.f27820t;
                str4 = c6947b0.f27819s;
                str3 = c6947b0.f27818r;
                mediaPage = c6947b0.f27817q;
                discoverFilters5 = c6947b0.f27816p;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Throwable th2) {
                    th = th2;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    MediaPage mediaPage42 = (MediaPage) m7903z;
                    if (mediaPage42 != null) {
                    }
                }
                m7903z = (MediaPage) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC1302e.m2715Y(m1988a);
                    m7903z = null;
                }
                MediaPage mediaPage422 = (MediaPage) m7903z;
                return (mediaPage422 != null || mediaPage422.getItems().isEmpty()) ? new C6945A0(mediaPage, discoverFilters5, null) : new C6945A0(mediaPage422, discoverFilters4, new C7012q(str3, str4, true));
            }
        }
        c6947b0 = new C6947B0(c6961i0, abstractC3097c);
        Object obj4 = c6947b0.f27822v;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c6947b0.f27824x;
        C12221l1 c12221l12 = c6961i0.f27923c;
        if (i8 != 0) {
        }
        m7903z = (MediaPage) obj4;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        MediaPage mediaPage4222 = (MediaPage) m7903z;
        if (mediaPage4222 != null) {
        }
    }

    /* renamed from: A */
    public final void m12246A(String str) {
        AbstractC5444k.m9028h(str, "value");
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, str, 1048575, null), 120L);
    }

    /* renamed from: B */
    public final void m12247B(String str) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, false, null, null, 2080767, null), 120L);
    }

    /* renamed from: C */
    public final void m12248C(String str) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, false, null, null, 2095103, null), 120L);
    }

    /* renamed from: D */
    public final void m12249D(String str) {
        this.f27910B.setValue(str);
    }

    /* renamed from: E */
    public final void m12250E(Integer num) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, num, null, null, null, null, null, null, null, null, null, null, false, null, null, 2095487, null), 120L);
    }

    /* renamed from: F */
    public final void m12251F(Integer num, Integer num2) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, num, num2, null, null, null, null, null, null, null, false, null, null, 2095487, null), 120L);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12252G(int i8) {
        C6965K0 c6965k0;
        C6965K0 m12280e;
        if (i8 == 0) {
            return;
        }
        LocalDate now = LocalDate.now();
        C6965K0 m12277b = AbstractC6963J0.m12277b(now.getMonthValue(), now.getYear());
        String season = m12260k().getSeason();
        if (season != null) {
            if (!AbstractC6963J0.m12276a().contains(season)) {
                season = null;
            }
            if (season != null) {
                Integer year = m12260k().getYear();
                c6965k0 = new C6965K0(season, year != null ? year.intValue() : now.getYear());
                m12280e = AbstractC6963J0.m12280e(c6965k0, i8, m12277b);
                if (m12280e != null) {
                    return;
                }
                m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, Integer.valueOf(m12280e.m12283c()), m12280e.m12282b(), null, null, null, null, null, null, null, null, null, false, null, null, 2095231, null), 120L);
                return;
            }
        }
        c6965k0 = m12277b;
        m12280e = AbstractC6963J0.m12280e(c6965k0, i8, m12277b);
        if (m12280e != null) {
        }
    }

    /* renamed from: H */
    public final void m12253H(long j8, boolean z8) {
        int i8 = this.f27921M + 1;
        this.f27921M = i8;
        C7636F0 c7636f0 = this.f27915G;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        C7636F0 c7636f02 = this.f27917I;
        if (c7636f02 != null) {
            c7636f02.mo13203c(null);
        }
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m0 = this.f27940t;
        c9528m0.getClass();
        c9528m0.m15773k(null, bool);
        this.f27915G = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6957G0(j8, this, z8, i8, null), 3);
    }

    /* renamed from: I */
    public final void m12254I(DiscoverFilters discoverFilters, long j8) {
        this.f27925e.setValue(discoverFilters);
        if (!this.f27922b && discoverFilters.getHideWatched() != ((C9528m0) C2880c2.f10187V1.f40064m).getValue()) {
            WatchedFilter hideWatched = discoverFilters.getHideWatched();
            AbstractC5444k.m9028h(hideWatched, "value");
            C9528m0 c9528m0 = C2880c2.f10182U1;
            c9528m0.getClass();
            c9528m0.m15773k(null, hideWatched);
            AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2933r0(hideWatched, null), 3);
        }
        m12253H(j8, false);
    }

    /* renamed from: f */
    public final void m12255f(String str) {
        AbstractC5444k.m9028h(str, "term");
        m12265p(str);
        m12258i();
        m12254I(DiscoverFilters.copy$default(m12260k(), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null), 0L);
    }

    /* renamed from: g */
    public final void m12256g() {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2096767, null), 120L);
    }

    /* renamed from: h */
    public final void m12257h() {
        C7636F0 c7636f0 = this.f27918J;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        m12249D("");
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f27911C;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m02 = this.f27913E;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097055, null), 0L);
    }

    /* renamed from: i */
    public final void m12258i() {
        C7636F0 c7636f0 = this.f27930j;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f27928h;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
    }

    /* renamed from: j */
    public final void m12259j() {
        if (((Boolean) ((C9528m0) C2880c2.f10310r0.f40064m).getValue()).booleanValue()) {
            return;
        }
        if (AbstractC5444k.m9023c(((DiscoverFilters) this.f27936p.getValue()).getQuery(), m12260k().getQuery()) && (this.f27934n.getValue() instanceof C3531v)) {
            return;
        }
        m12253H(0L, false);
    }

    /* renamed from: k */
    public final DiscoverFilters m12260k() {
        return (DiscoverFilters) this.f27925e.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2 A[LOOP:0: B:12:0x009c->B:14:0x00a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157 A[LOOP:4: B:57:0x0155->B:58:0x0157, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m12261l(DiscoverFilters discoverFilters, int i8, AbstractC3097c abstractC3097c) {
        C6951D0 c6951d0;
        int i9;
        DiscoverFilters discoverFilters2;
        Object m8760g;
        int i10;
        int size;
        int i11;
        if (abstractC3097c instanceof C6951D0) {
            c6951d0 = (C6951D0) abstractC3097c;
            int i12 = c6951d0.f27853t;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c6951d0.f27853t = i12 - Integer.MIN_VALUE;
                C6951D0 c6951d02 = c6951d0;
                Object obj = c6951d02.f27851r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c6951d02.f27853t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C5257D0 c5257d0 = C5257D0.f21180a;
                    String obj2 = AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString();
                    String sort = discoverFilters.getSort();
                    Set<String> genres = discoverFilters.getGenres();
                    Set<String> excludedGenres = discoverFilters.getExcludedGenres();
                    Integer minimumScore = discoverFilters.getMinimumScore();
                    Integer yearFrom = discoverFilters.getYearFrom();
                    if (yearFrom == null) {
                        yearFrom = discoverFilters.getYear();
                    }
                    Integer num = yearFrom;
                    Integer yearTo = discoverFilters.getYearTo();
                    if (yearTo == null) {
                        yearTo = discoverFilters.getYear();
                    }
                    Integer num2 = yearTo;
                    String status = discoverFilters.getStatus();
                    discoverFilters2 = discoverFilters;
                    c6951d02.f27849p = discoverFilters2;
                    c6951d02.f27850q = i8;
                    c6951d02.f27853t = 1;
                    m8760g = C5257D0.m8760g(c5257d0, i8, obj2, null, sort, genres, excludedGenres, minimumScore, num, num2, status, c6951d02, 4);
                    if (m8760g == enumC2975a) {
                        return enumC2975a;
                    }
                    i10 = i8;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c6951d02.f27850q;
                    DiscoverFilters discoverFilters3 = c6951d02.f27849p;
                    AbstractC4759u.m7881Y(obj);
                    m8760g = obj;
                    discoverFilters2 = discoverFilters3;
                    i10 = i13;
                }
                List list = (List) m8760g;
                List<C5379n2> list2 = list;
                for (C5379n2 c5379n2 : list2) {
                    this.f27924d.put(new Integer(c5379n2.m8870c()), c5379n2);
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    C5379n2 c5379n22 = (C5379n2) obj3;
                    Set<String> genres2 = discoverFilters2.getGenres();
                    if (!(genres2 instanceof Collection) || !genres2.isEmpty()) {
                        Iterator<T> it = genres2.iterator();
                        while (it.hasNext()) {
                            if (!c5379n22.m8869b().contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    Set<String> excludedGenres2 = discoverFilters2.getExcludedGenres();
                    if (!(excludedGenres2 instanceof Collection) || !excludedGenres2.isEmpty()) {
                        Iterator<T> it2 = excludedGenres2.iterator();
                        while (it2.hasNext()) {
                            if (c5379n22.m8869b().contains((String) it2.next())) {
                                break;
                            }
                        }
                    }
                    if (discoverFilters2.getMinimumScore() == null || c5379n22.m8871d() >= discoverFilters2.getMinimumScore().intValue()) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                size = arrayList.size();
                i11 = 0;
                while (i11 < size) {
                    Object obj4 = arrayList.get(i11);
                    i11++;
                    arrayList2.add(AbstractC1965l.m4114h((C5379n2) obj4));
                }
                return new MediaPage(arrayList2, list.size() < 24, i10, 0, 8, (AbstractC5439f) null);
            }
        }
        c6951d0 = new C6951D0(this, abstractC3097c);
        C6951D0 c6951d022 = c6951d0;
        Object obj5 = c6951d022.f27851r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c6951d022.f27853t;
        if (i9 != 0) {
        }
        List list3 = (List) m8760g;
        List<C5379n2> list22 = list3;
        while (r4.hasNext()) {
        }
        ArrayList arrayList3 = new ArrayList();
        while (r2.hasNext()) {
        }
        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
        size = arrayList3.size();
        i11 = 0;
        while (i11 < size) {
        }
        return new MediaPage(arrayList22, list3.size() < 24, i10, 0, 8, (AbstractC5439f) null);
    }

    /* renamed from: m */
    public final void m12262m(String str) {
        AbstractC5444k.m9028h(str, "value");
        if (!((Boolean) ((C9528m0) C2880c2.f10310r0.f40064m).getValue()).booleanValue()) {
            this.f27925e.setValue(DiscoverFilters.copy$default(m12260k(), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null));
            m12258i();
            if (AbstractC7049p.m12354c1(str)) {
                m12253H(0L, false);
                return;
            }
            return;
        }
        m12254I(DiscoverFilters.copy$default(m12260k(), str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097150, null), 350L);
        C7636F0 c7636f0 = this.f27930j;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (obj.length() >= 2) {
            this.f27930j = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6959H0(null, this, obj), 3);
            return;
        }
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f27928h;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
    }

    /* renamed from: n */
    public final void m12263n(String str) {
        AbstractC5444k.m9028h(str, "value");
        m12249D(str);
        if (m12260k().getStudioId() != null && !AbstractC5444k.m9023c(AbstractC7049p.m12333E1(str).toString(), m12260k().getStudioName())) {
            m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097055, null), 120L);
        }
        C7636F0 c7636f0 = this.f27918J;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f27911C;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m02 = this.f27913E;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
        String obj = AbstractC7049p.m12333E1(str).toString();
        if (obj.length() < 2 || obj.equals(m12260k().getStudioName())) {
            return;
        }
        this.f27918J = AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C6953E0(null, this, obj), 3);
    }

    /* renamed from: o */
    public final void m12264o() {
        String query;
        C7012q c7012q = (C7012q) this.f27931k.getValue();
        if (c7012q == null || !c7012q.m12287a() || !AbstractC5444k.m9023c(c7012q.m12289c(), AbstractC7049p.m12333E1(m12260k().getQuery()).toString())) {
            c7012q = null;
        }
        if (c7012q == null || (query = c7012q.m12288b()) == null) {
            query = m12260k().getQuery();
        }
        m12265p(query);
        m12258i();
        m12259j();
    }

    /* renamed from: p */
    public final void m12265p(String str) {
        if (this.f27922b) {
            AbstractC5347f2.m8835d(str);
            return;
        }
        C11862s c11862s = AbstractC0832e0.f2984a;
        String m17932n = AbstractC10980c.m17932n(str, "query", str);
        if (m17932n.length() == 0 || AbstractC0832e0.f2985b == null) {
            return;
        }
        List m7871M = AbstractC4759u.m7871M(m17932n);
        C9528m0 c9528m0 = AbstractC0832e0.f2986c;
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC7056w.m12384B0((String) obj, m17932n, true)) {
                arrayList.add(obj);
            }
        }
        List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2317c1(m7871M, arrayList), 12);
        if (m2326l1.equals(c9528m0.getValue())) {
            return;
        }
        c9528m0.m15773k(null, m2326l1);
        AbstractC0832e0.m1886b(m2326l1);
    }

    /* renamed from: q */
    public final void m12266q(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "value");
        m12254I(z8 ? DiscoverFilters.copy$default(m12260k(), null, null, null, AbstractC1130L.m2240S(m12260k().getExcludedGenres(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097143, null) : DiscoverFilters.copy$default(m12260k(), null, AbstractC1130L.m2240S(m12260k().getGenres(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097149, null), 120L);
    }

    /* renamed from: r */
    public final void m12267r(String str) {
        AbstractC5444k.m9028h(str, "term");
        if (this.f27922b) {
            AbstractC5347f2.m8836e(str);
            return;
        }
        if (AbstractC0832e0.f2985b == null) {
            return;
        }
        C9528m0 c9528m0 = AbstractC0832e0.f2986c;
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!AbstractC7056w.m12384B0((String) obj, AbstractC7049p.m12333E1(str).toString(), true)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.equals(c9528m0.getValue())) {
            return;
        }
        c9528m0.m15773k(null, arrayList);
        AbstractC0832e0.m1886b(arrayList);
    }

    /* renamed from: s */
    public final void m12268s(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "value");
        m12254I(z8 ? DiscoverFilters.copy$default(m12260k(), null, null, null, null, AbstractC1130L.m2240S(m12260k().getExcludedTags(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097135, null) : DiscoverFilters.copy$default(m12260k(), null, null, AbstractC1130L.m2240S(m12260k().getTags(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097147, null), 120L);
    }

    /* renamed from: t */
    public final void m12269t(StudioNode studioNode) {
        String name = studioNode.getName();
        String obj = name != null ? AbstractC7049p.m12333E1(name).toString() : null;
        if (obj == null) {
            obj = "";
        }
        String str = obj;
        if (studioNode.getId() <= 0 || str.length() == 0) {
            return;
        }
        C7636F0 c7636f0 = this.f27918J;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        m12249D(str);
        C1157z c1157z = C1157z.f3959m;
        C9528m0 c9528m0 = this.f27911C;
        c9528m0.getClass();
        c9528m0.m15773k(null, c1157z);
        Boolean bool = Boolean.FALSE;
        C9528m0 c9528m02 = this.f27913E;
        c9528m02.getClass();
        c9528m02.m15773k(null, bool);
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, Integer.valueOf(studioNode.getId()), str, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097055, null), 0L);
    }

    /* renamed from: u */
    public final void m12270u(String str) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, false, null, null, 2088959, null), 120L);
    }

    /* renamed from: v */
    public final void m12271v(boolean z8) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, z8, null, null, 1835007, null), 120L);
    }

    /* renamed from: w */
    public final void m12272w(Integer num, Integer num2) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, num, num2, null, false, null, null, 1998847, null), 120L);
    }

    /* renamed from: x */
    public final void m12273x(String str) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, false, null, null, 2093055, null), 120L);
    }

    /* renamed from: y */
    public final void m12274y(WatchedFilter watchedFilter) {
        AbstractC5444k.m9028h(watchedFilter, "value");
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, watchedFilter, null, 1572863, null), 120L);
    }

    /* renamed from: z */
    public final void m12275z(Integer num) {
        m12254I(DiscoverFilters.copy$default(m12260k(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, num, false, null, null, 1966079, null), 120L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6961I0(Context context, boolean z8) {
        this.f27922b = z8;
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        List list = null;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f27923c = c12221l1;
        this.f27924d = new ConcurrentHashMap();
        DiscoverFilters discoverFilters = new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, z8 ? WatchedFilter.OFF : (WatchedFilter) ((C9528m0) C2880c2.f10187V1.f40064m).getValue(), (String) null, 1572863, (AbstractC5439f) null);
        C5112U c5112u = C5112U.f20651r;
        this.f27925e = AbstractC5157r.m8564S(discoverFilters, c5112u);
        this.f27926f = z8 ? AbstractC5347f2.m8833b() : AbstractC0832e0.f2987d;
        this.f27927g = z8 ? AbstractC5347f2.m8832a() : C2880c2.f10177T1;
        C1157z c1157z = C1157z.f3959m;
        C9528m0 m15748b = AbstractC9502Z.m15748b(c1157z);
        this.f27928h = m15748b;
        this.f27929i = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(null);
        this.f27931k = m15748b2;
        this.f27932l = new C9497U(m15748b2);
        C9528m0 m15748b3 = AbstractC9502Z.m15748b(C3530u.f12819a);
        this.f27934n = m15748b3;
        this.f27935o = new C9497U(m15748b3);
        C9528m0 m15748b4 = AbstractC9502Z.m15748b(new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097151, (AbstractC5439f) null));
        this.f27936p = m15748b4;
        this.f27937q = new C9497U(m15748b4);
        Boolean bool = Boolean.FALSE;
        C9528m0 m15748b5 = AbstractC9502Z.m15748b(bool);
        this.f27938r = m15748b5;
        this.f27939s = new C9497U(m15748b5);
        C9528m0 m15748b6 = AbstractC9502Z.m15748b(bool);
        this.f27940t = m15748b6;
        this.f27941u = new C9497U(m15748b6);
        C9528m0 m15748b7 = AbstractC9502Z.m15748b(0);
        this.f27942v = m15748b7;
        this.f27943w = new C9497U(m15748b7);
        int i8 = 2;
        C9528m0 m15748b8 = AbstractC9502Z.m15748b(new DiscoverOptions(f27900P, list, i8, (AbstractC5439f) (null == true ? 1 : 0)));
        this.f27944x = m15748b8;
        this.f27945y = new C9497U(m15748b8);
        C9528m0 m15748b9 = AbstractC9502Z.m15748b(bool);
        this.f27946z = m15748b9;
        this.f27909A = new C9497U(m15748b9);
        this.f27910B = AbstractC5157r.m8564S("", c5112u);
        C9528m0 m15748b10 = AbstractC9502Z.m15748b(c1157z);
        this.f27911C = m15748b10;
        this.f27912D = new C9497U(m15748b10);
        C9528m0 m15748b11 = AbstractC9502Z.m15748b(bool);
        this.f27913E = m15748b11;
        this.f27914F = new C9497U(m15748b11);
        this.f27916H = new DiscoverFilters((String) null, (Set) null, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097151, (AbstractC5439f) null);
        this.f27919K = 1;
        if (!z8) {
            AbstractC7635F.m13243x(AbstractC6195S.m10581j(this), null, null, new C7029y0(this, null), 3);
        } else {
            if (context == null) {
                throw new IllegalArgumentException("Manga Browse needs an application context");
            }
            AbstractC5347f2.m8834c(context);
            C5257D0 c5257d0 = C5257D0.f21180a;
            List<C5379n2> m8768p = C5257D0.m8768p(context);
            for (C5379n2 c5379n2 : m8768p) {
                this.f27924d.put(Integer.valueOf(c5379n2.m8870c()), c5379n2);
            }
            C9528m0 c9528m0 = this.f27934n;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m8768p, 10));
            Iterator it = m8768p.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC1965l.m4114h((C5379n2) it.next()));
            }
            C3531v c3531v = new C3531v(arrayList);
            c9528m0.getClass();
            c9528m0.m15773k(null, c3531v);
            C9528m0 c9528m02 = this.f27944x;
            DiscoverOptions discoverOptions = new DiscoverOptions(f27898N, (List) (null == true ? 1 : 0), i8, (AbstractC5439f) (null == true ? 1 : 0));
            c9528m02.getClass();
            c9528m02.m15773k(null, discoverOptions);
        }
        m12253H(0L, false);
    }
}
