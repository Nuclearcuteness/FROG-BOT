package p091K4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadata;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p013B4.C0358t;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p085J7.AbstractC1957d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10108l;
import p414v7.C11588d;
import p423w7.C11862s;
import p449z7.C12470D;

/* renamed from: K4.m1 */
/* loaded from: classes3.dex */
public final class C2519m1 {

    /* renamed from: a */
    public final C12470D f9091a;

    /* renamed from: b */
    public final C11862s f9092b;

    /* renamed from: c */
    public final C0358t f9093c;

    public /* synthetic */ C2519m1(C12470D c12470d, C11862s c11862s, C0358t c0358t) {
        this.f9091a = c12470d;
        this.f9092b = c11862s;
        this.f9093c = c0358t;
    }

    /* renamed from: a */
    public static Object m4745a(C2519m1 c2519m1, AbstractC3097c abstractC3097c) {
        Object m857f;
        c2519m1.getClass();
        C11588d m16108K = AbstractC10108l.m16108K(C2073F9.Companion.serializer());
        C2171M9 c2171m9 = new C2171M9(1);
        m857f = c2519m1.f9093c.m857f("onepace-catalogue:v1", m16108K, 86400000L, (r29 & 8) != 0 ? 604800000L : 2592000000L, (r29 & 16) != 0 ? false : false, (r29 & 32) != 0 ? new C0340b(0) : c2171m9, (r29 & 64) != 0 ? null : null, (r29 & 128) != 0 ? null : null, (r29 & 256) != 0 ? null : null, new C2491k1(c2519m1, (InterfaceC2717d) null, 3), abstractC3097c);
        return m857f;
    }

    /* renamed from: c */
    public static final ArrayList m4746c(List list, EnumC2031C9 enumC2031C9) {
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : list) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C2073F9 c2073f9 = (C2073F9) obj;
            EpisodeItem episodeItem = AbstractC1302e.m2702J(c2073f9, enumC2031C9) != null ? new EpisodeItem("watch/onepace/-1000000000/" + enumC2031C9.f7362m + "/onepace-" + i9, i9, c2073f9.m4231a(), c2073f9.f7536g, false, (String) null, c2073f9.f7534e, c2073f9.m4232b(), (Double) null, false, (Long) null, 1824, (AbstractC5439f) null) : null;
            if (episodeItem != null) {
                arrayList.add(episodeItem);
            }
            i8 = i9;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m4747b(AbstractC3097c abstractC3097c) {
        C2185N9 c2185n9;
        int i8;
        if (abstractC3097c instanceof C2185N9) {
            c2185n9 = (C2185N9) abstractC3097c;
            int i9 = c2185n9.f7960r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2185n9.f7960r = i9 - Integer.MIN_VALUE;
                Object obj = c2185n9.f7958p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2185n9.f7960r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2185n9.f7960r = 1;
                    obj = m4745a(this, c2185n9);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                List list = (List) obj;
                return new EpisodesResult(AbstractC4759u.m7871M(new ProviderData("onepace", m4746c(list, EnumC2031C9.f7359n), m4746c(list, EnumC2031C9.f7360o))), null, 2, null);
            }
        }
        c2185n9 = new C2185N9(this, abstractC3097c);
        Object obj2 = c2185n9.f7958p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2185n9.f7960r;
        if (i8 != 0) {
        }
        List list2 = (List) obj2;
        return new EpisodesResult(AbstractC4759u.m7871M(new ProviderData("onepace", m4746c(list2, EnumC2031C9.f7359n), m4746c(list2, EnumC2031C9.f7360o))), null, 2, null);
    }

    /* renamed from: d */
    public Object m4748d(int i8, AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2505l1(this, i8, null), abstractC3097c);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m4749e(AbstractC3097c abstractC3097c) {
        C2199O9 c2199o9;
        int i8;
        if (abstractC3097c instanceof C2199O9) {
            c2199o9 = (C2199O9) abstractC3097c;
            int i9 = c2199o9.f8005r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2199o9.f8005r = i9 - Integer.MIN_VALUE;
                Object obj = c2199o9.f8003p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2199o9.f8005r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2199o9.f8005r = 1;
                    obj = m4745a(this, c2199o9);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return AbstractC1957d.m4046G(new Integer(((List) obj).size()));
            }
        }
        c2199o9 = new C2199O9(this, abstractC3097c);
        Object obj2 = c2199o9.f8003p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2199o9.f8005r;
        if (i8 != 0) {
        }
        return AbstractC1957d.m4046G(new Integer(((List) obj2).size()));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Serializable m4750f(AbstractC3097c abstractC3097c) {
        C2213P9 c2213p9;
        int i8;
        if (abstractC3097c instanceof C2213P9) {
            c2213p9 = (C2213P9) abstractC3097c;
            int i9 = c2213p9.f8050r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2213p9.f8050r = i9 - Integer.MIN_VALUE;
                Object obj = c2213p9.f8048p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2213p9.f8050r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c2213p9.f8050r = 1;
                    obj = m4745a(this, c2213p9);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                int i10 = 0;
                for (Object obj2 : iterable) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2073F9 c2073f9 = (C2073F9) obj2;
                    arrayList.add(new EpisodeMetadata(i11, c2073f9.m4231a(), c2073f9.f7536g, (String) null, c2073f9.f7534e, c2073f9.m4232b(), (Double) null, 72, (AbstractC5439f) null));
                    i10 = i11;
                }
                return arrayList;
            }
        }
        c2213p9 = new C2213P9(this, abstractC3097c);
        Object obj3 = c2213p9.f8048p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2213p9.f8050r;
        if (i8 != 0) {
        }
        Iterable iterable2 = (Iterable) obj3;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
        int i102 = 0;
        while (r1.hasNext()) {
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m4751g(int i8, AbstractC3097c abstractC3097c, String str) {
        C2227Q9 c2227q9;
        int i9;
        String str2;
        Object m4745a;
        int i10;
        C2073F9 c2073f9;
        String str3;
        if (abstractC3097c instanceof C2227Q9) {
            c2227q9 = (C2227Q9) abstractC3097c;
            int i11 = c2227q9.f8091t;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c2227q9.f8091t = i11 - Integer.MIN_VALUE;
                Object obj = c2227q9.f8089r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2227q9.f8091t;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    str2 = str;
                    c2227q9.f8087p = str2;
                    c2227q9.f8088q = i8;
                    c2227q9.f8091t = 1;
                    m4745a = m4745a(this, c2227q9);
                    if (m4745a == enumC2975a) {
                        return enumC2975a;
                    }
                    i10 = i8;
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = c2227q9.f8088q;
                    String str4 = c2227q9.f8087p;
                    AbstractC4759u.m7881Y(obj);
                    m4745a = obj;
                    str2 = str4;
                }
                c2073f9 = (C2073F9) AbstractC1147p.m2302N0(i10 - 1, (List) m4745a);
                if (c2073f9 != null) {
                    throw new IllegalStateException(("One Pace has no episode " + i10).toString());
                }
                EnumC2031C9 enumC2031C9 = AbstractC7056w.m12384B0(str2, "dub", true) ? EnumC2031C9.f7360o : EnumC2031C9.f7359n;
                C2157L9 m2702J = AbstractC1302e.m2702J(c2073f9, enumC2031C9);
                if (m2702J == null) {
                    throw new IllegalStateException(("One Pace has no " + enumC2031C9.f7362m + " release of " + c2073f9.m4231a()).toString());
                }
                List m2324j1 = AbstractC1147p.m2324j1(m2702J.f7838e, new C2133K(26));
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                int i12 = 0;
                for (Object obj2 : m2324j1) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    C2115I9 c2115i9 = (C2115I9) obj2;
                    String m8427F = AbstractC5147m.m8427F("https://pixeldrain.net/api/file/", c2115i9.f7667a);
                    Integer num = c2115i9.f7668b;
                    if (num == null || (str3 = AbstractC0203L.m511l(num.intValue(), "p")) == null) {
                        str3 = "One Pace";
                    }
                    arrayList.add(new StreamItem(m8427F, "mp4", str3, null, null, i12 == 0, null, c2115i9.f7668b, null, null, false, 0L, null, null, 16128, null));
                    i12 = i13;
                }
                return new SourcesResult(arrayList, C1157z.f3959m, null, null, 0L, 16, null);
            }
        }
        c2227q9 = new C2227Q9(this, abstractC3097c);
        Object obj3 = c2227q9.f8089r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2227q9.f8091t;
        if (i9 != 0) {
        }
        c2073f9 = (C2073F9) AbstractC1147p.m2302N0(i10 - 1, (List) m4745a);
        if (c2073f9 != null) {
        }
    }
}
