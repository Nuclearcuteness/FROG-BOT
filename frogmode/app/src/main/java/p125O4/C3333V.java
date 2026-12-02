package p125O4;

import android.content.Context;
import android.net.Uri;
import androidx.media3.exoplayer.hls.HlsMediaSource$Factory;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.EpisodeExportWorker;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import p003A2.C0031B0;
import p003A2.C0087p;
import p003A2.C0097u;
import p003A2.InterfaceC0049S;
import p013B4.C0340b;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1155x;
import p070I0.C1557L0;
import p078J.C1799C0;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.C3173d;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p166T3.C4486B;
import p166T3.C4522w;
import p166T3.C4523x;
import p172U1.C4644B;
import p172U1.C4648D;
import p172U1.C4650E;
import p172U1.C4652F;
import p172U1.C4654G;
import p172U1.C4656H;
import p172U1.C4658I;
import p172U1.C4662M;
import p172U1.C4665P;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p247c4.C6494c;
import p259d7.AbstractC6904o;
import p259d7.C6900k;
import p259d7.C6908s;
import p293h7.AbstractC7635F;
import p301i6.C8354n0;

/* renamed from: O4.V */
/* loaded from: classes3.dex */
public final class C3333V {

    /* renamed from: a */
    public static final C3333V f11981a = new C3333V();

    /* renamed from: a */
    public static void m5901a(Context context, String str, boolean z8) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "downloadId");
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s m7851g = C4757s.m7851g(applicationContext);
        String concat = "episode-export:".concat(str);
        int i8 = z8 ? 1 : 2;
        C4522w c4522w = (C4522w) new C4522w(EpisodeExportWorker.class).m7550a("episode-export");
        C0911j[] c0911jArr = {new C0911j("download_id", str)};
        C4486B c4486b = new C4486B();
        C0911j c0911j = c0911jArr[0];
        c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
        c4522w.f17410c.f26278e = c4486b.m7542a();
        m7851g.m7549a(concat, i8, (C4523x) ((C4522w) c4522w.m7552e(2, 15L, TimeUnit.SECONDS)).m7551b());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m5903c(Context context, StreamItem streamItem, List list, AbstractC3097c abstractC3097c) {
        C3321S c3321s;
        int i8;
        Throwable th;
        List list2;
        Object m7903z;
        Throwable m1988a;
        List list3;
        Object m7903z2;
        if (abstractC3097c instanceof C3321S) {
            c3321s = (C3321S) abstractC3097c;
            int i9 = c3321s.f11941t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3321s.f11941t = i9 - Integer.MIN_VALUE;
                Object obj = c3321s.f11939r;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c3321s.f11941t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC5444k.m9028h(streamItem, "current");
                    AbstractC5444k.m9028h(list, "available");
                    ArrayList m5794Y = AbstractC3265D2.m5794Y(streamItem, list);
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m5794Y, 10));
                    int size = m5794Y.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj3 = m5794Y.get(i10);
                        i10++;
                        arrayList.add(Integer.valueOf(((Number) ((C0911j) obj3).f3269n).intValue()));
                    }
                    List m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList));
                    if (m2323i1.size() >= 2 || (!streamItem.isHls() && !m2323i1.isEmpty())) {
                        return m2323i1;
                    }
                    try {
                        c3321s.f11937p = streamItem;
                        c3321s.f11938q = m2323i1;
                        c3321s.f11941t = 1;
                        obj = m5904d(context, streamItem, c3321s);
                        if (obj == obj2) {
                            return obj2;
                        }
                        list2 = m2323i1;
                    } catch (Throwable th2) {
                        th = th2;
                        list2 = m2323i1;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        list3 = (List) m7903z;
                        if (list3 != null) {
                        }
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = c3321s.f11938q;
                    streamItem = c3321s.f11937p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th3) {
                        th = th3;
                        m7903z = AbstractC4759u.m7903z(th);
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                        }
                        if (m7903z instanceof C0913l) {
                        }
                        list3 = (List) m7903z;
                        if (list3 != null) {
                        }
                    }
                }
                m7903z = (List) obj;
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    try {
                        m7903z2 = new URI(streamItem.getUrl()).getHost();
                    } catch (Throwable th4) {
                        m7903z2 = AbstractC4759u.m7903z(th4);
                    }
                    if (m7903z2 instanceof C0913l) {
                        m7903z2 = null;
                    }
                    String str = (String) m7903z2;
                    if (str == null) {
                        str = "unknown";
                    }
                    c3057n0.m5419t("Download rendition probe failed host=".concat(str), m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                list3 = (List) m7903z;
                if (list3 != null) {
                    return list2;
                }
                List list4 = list3.isEmpty() ? null : list3;
                return list4 == null ? list2 : list4;
            }
        }
        c3321s = new C3321S(this, abstractC3097c);
        Object obj4 = c3321s.f11939r;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c3321s.f11941t;
        if (i8 != 0) {
        }
        m7903z = (List) obj4;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
        }
        if (m7903z instanceof C0913l) {
        }
        list3 = (List) m7903z;
        if (list3 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0125 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m5904d(Context context, StreamItem streamItem, AbstractC3097c abstractC3097c) {
        C3325T c3325t;
        int i8;
        C4652F c4652f;
        C4656H c4656h;
        C0031B0 c0031b0;
        if (abstractC3097c instanceof C3325T) {
            c3325t = (C3325T) abstractC3097c;
            int i9 = c3325t.f11963r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3325t.f11963r = i9 - Integer.MIN_VALUE;
                Object obj = c3325t.f11961p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3325t.f11963r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C3467y0 c3467y0 = C3467y0.f12539a;
                    AbstractC5444k.m9028h(context, "context");
                    AbstractC5444k.m9028h(streamItem, "stream");
                    c3467y0.m6273p(context);
                    C6491A c6491a = new C6491A(C3467y0.f12536A, 16);
                    String str = C3467y0.f12563y;
                    if (str == null) {
                        AbstractC5444k.m9032l("userAgent");
                        throw null;
                    }
                    c6491a.f26216p = str;
                    String referer = streamItem.getReferer();
                    String str2 = C3467y0.f12563y;
                    if (str2 == null) {
                        AbstractC5444k.m9032l("userAgent");
                        throw null;
                    }
                    ((C6494c) c6491a.f26214n).m11313a(AbstractC3265D2.m5781L(referer, str2, streamItem.getHeaders(), 8));
                    C0087p c0087p = new C0087p(c6491a, 2, streamItem.getPlaylistKey());
                    InterfaceC0049S hlsMediaSource$Factory = streamItem.isHls() ? new HlsMediaSource$Factory(c0087p) : new C0097u(c0087p);
                    C4644B c4644b = new C4644B();
                    C1557L0 c1557l0 = new C1557L0();
                    List list = Collections.EMPTY_LIST;
                    C8354n0 c8354n0 = C8354n0.f35980q;
                    C4652F c4652f2 = new C4652F();
                    C4658I c4658i = C4658I.f18085d;
                    String url = streamItem.getUrl();
                    Uri parse = url == null ? null : Uri.parse(url);
                    String str3 = streamItem.isHls() ? "application/x-mpegURL" : null;
                    AbstractC3489c.m6426F(((Uri) c1557l0.f5498e) == null || ((UUID) c1557l0.f5497d) != null);
                    if (parse != null) {
                        Uri uri = parse;
                        String str4 = str3;
                        C4650E c4650e = ((UUID) c1557l0.f5497d) != null ? new C4650E(c1557l0) : null;
                        c4652f = c4652f2;
                        c4656h = new C4656H(uri, str4, c4650e, null, list, null, c8354n0, -9223372036854775807L);
                    } else {
                        c4652f = c4652f2;
                        c4656h = null;
                    }
                    C3329U c3329u = new C3329U(hlsMediaSource$Factory, new C4662M("", new C4648D(c4644b), c4656h, new C4654G(c4652f), C4665P.f18163K, c4658i), null);
                    c3325t.f11963r = 1;
                    obj = AbstractC7635F.m13218J(20000L, c3329u, c3325t);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c0031b0 = (C0031B0) obj;
                if (c0031b0 != null) {
                    return null;
                }
                return AbstractC6904o.m12199B0(new C1155x(2, AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(new C6900k(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, c0031b0.f58a)), new C1799C0(1, c0031b0, C0031B0.class, "get", "get(I)Landroidx/media3/common/TrackGroup;", 0, 8)), new C3173d(5)), new C3173d(6), C6908s.f27715u), new C3173d(7)), new C0340b(22))));
            }
        }
        c3325t = new C3325T(this, abstractC3097c);
        Object obj2 = c3325t.f11961p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3325t.f11963r;
        if (i8 != 0) {
        }
        c0031b0 = (C0031B0) obj2;
        if (c0031b0 != null) {
        }
    }
}
