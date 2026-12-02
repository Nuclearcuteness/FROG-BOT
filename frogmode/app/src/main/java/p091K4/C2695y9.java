package p091K4;

import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import p041E6.C0911j;
import p042E7.C0937j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.C7691l;
import p300i5.AbstractC7972S3;
import p423w7.C11862s;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12472F;

/* renamed from: K4.y9 */
/* loaded from: classes.dex */
public final class C2695y9 {

    /* renamed from: c */
    public static final Object f9631c = AbstractC1125G.m2226e0(new C0911j("eng", new C0911j("en", "English")), new C0911j("spa", new C0911j("es", "Spanish")), new C0911j("por", new C0911j("pt", "Portuguese")), new C0911j("fre", new C0911j("fr", "French")), new C0911j("fra", new C0911j("fr", "French")), new C0911j("ger", new C0911j("de", "German")), new C0911j("deu", new C0911j("de", "German")), new C0911j("ara", new C0911j("ar", "Arabic")), new C0911j("rus", new C0911j("ru", "Russian")), new C0911j("ita", new C0911j("it", "Italian")), new C0911j("jpn", new C0911j("ja", "Japanese")));

    /* renamed from: a */
    public final C11862s f9632a;

    /* renamed from: b */
    public final C12470D f9633b;

    public C2695y9(C12470D c12470d, C11862s c11862s) {
        this.f9632a = c11862s;
        C12469C m19709a = c12470d.m19709a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m19709a.m19706b(10000L, timeUnit);
        m19709a.m19708d(10000L, timeUnit);
        m19709a.m19705a(10000L, timeUnit);
        this.f9633b = new C12470D(m19709a);
    }

    /* renamed from: a */
    public final Object m4899a(String str, C2667w9 c2667w9) {
        C7691l c7691l = new C7691l(1, AbstractC4759u.m7870L(c2667w9));
        c7691l.m13310u();
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36");
        c12472f.m19715e("Accept", "text/html,application/xhtml+xml,*/*;q=0.8");
        C0937j m19710b = this.f9633b.m19710b(c12472f.m19712b());
        c7691l.m13312w(new C2465i3(m19710b, 3));
        m19710b.m2009e(new C2770w(c7691l, 16, str));
        Object m13309t = c7691l.m13309t();
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        return m13309t;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4900b(String str, AbstractC3097c abstractC3097c) {
        C2667w9 c2667w9;
        int i8;
        String str2;
        Exception e3;
        try {
            if (abstractC3097c instanceof C2667w9) {
                c2667w9 = (C2667w9) abstractC3097c;
                int i9 = c2667w9.f9547t;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c2667w9.f9547t = i9 - Integer.MIN_VALUE;
                    Object obj = c2667w9.f9545r;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c2667w9.f9547t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        try {
                            c2667w9.f9543p = str;
                            c2667w9.f9544q = str;
                            c2667w9.f9547t = 1;
                            obj = m4899a(str, c2667w9);
                            if (obj == enumC2975a) {
                                return enumC2975a;
                            }
                            str2 = str;
                        } catch (Exception e8) {
                            str2 = str;
                            e3 = e8;
                            C3057n0.f11008a.m5419t("Embed resolve failed ".concat(AbstractC7049p.m12376y1('?', str2, str2)), e3);
                            return null;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = c2667w9.f9544q;
                        str2 = c2667w9.f9543p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (Exception e9) {
                            e3 = e9;
                            C3057n0.f11008a.m5419t("Embed resolve failed ".concat(AbstractC7049p.m12376y1('?', str2, str2)), e3);
                            return null;
                        }
                    }
                    return AbstractC7972S3.m13575F(str, (String) obj, this.f9632a);
                }
            }
            if (i8 != 0) {
            }
            return AbstractC7972S3.m13575F(str, (String) obj, this.f9632a);
        } catch (CancellationException e10) {
            throw e10;
        }
        c2667w9 = new C2667w9(this, abstractC3097c);
        Object obj2 = c2667w9.f9545r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2667w9.f9547t;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.Map] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4901c(SourcesResult sourcesResult, AbstractC3097c abstractC3097c) {
        C2681x9 c2681x9;
        int i8;
        Object obj;
        StreamItem streamItem;
        SourcesResult sourcesResult2;
        StreamItem streamItem2;
        Object obj2;
        C2709z9 c2709z9;
        StreamItem copy;
        String str;
        String str2;
        String str3;
        if (abstractC3097c instanceof C2681x9) {
            c2681x9 = (C2681x9) abstractC3097c;
            int i9 = c2681x9.f9593t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2681x9.f9593t = i9 - Integer.MIN_VALUE;
                Object obj3 = c2681x9.f9591r;
                Object obj4 = EnumC2975a.f10724m;
                i8 = c2681x9.f9593t;
                List list = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    List<StreamItem> streams = sourcesResult.getStreams();
                    AbstractC5444k.m9028h(streams, "streams");
                    List<StreamItem> list2 = streams;
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (((StreamItem) obj).isEmbed()) {
                            break;
                        }
                    }
                    StreamItem streamItem3 = (StreamItem) obj;
                    if (streamItem3 == null) {
                        Iterator<T> it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            StreamItem streamItem4 = (StreamItem) obj2;
                            if (!streamItem4.isHls() && !streamItem4.isDash() && !streamItem4.isMediaFile()) {
                                break;
                            }
                        }
                        streamItem = (StreamItem) obj2;
                    } else {
                        streamItem = streamItem3;
                    }
                    if (streamItem == null) {
                        return sourcesResult;
                    }
                    String url = streamItem.getUrl();
                    c2681x9.f9589p = sourcesResult;
                    c2681x9.f9590q = streamItem;
                    c2681x9.f9593t = 1;
                    obj3 = m4900b(url, c2681x9);
                    if (obj3 == obj4) {
                        return obj4;
                    }
                    sourcesResult2 = sourcesResult;
                    streamItem2 = streamItem;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    StreamItem streamItem5 = c2681x9.f9590q;
                    SourcesResult sourcesResult3 = c2681x9.f9589p;
                    AbstractC4759u.m7881Y(obj3);
                    streamItem2 = streamItem5;
                    sourcesResult2 = sourcesResult3;
                }
                c2709z9 = (C2709z9) obj3;
                if (c2709z9 != null) {
                    return sourcesResult2;
                }
                String m4909b = c2709z9.m4909b();
                if (m4909b != null) {
                    String m4908a = c2709z9.m4908a();
                    C0911j c0911j = (C0911j) f9631c.get(m4908a);
                    if (c0911j == null || (str = (String) c0911j.f3269n) == null) {
                        if (m4908a != null) {
                            str = m4908a.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(str, "toUpperCase(...)");
                        } else {
                            str = "Subtitle";
                        }
                    }
                    String str4 = str;
                    if (c0911j == null || (str3 = (String) c0911j.f3268m) == null) {
                        if (m4908a == null) {
                            m4908a = "und";
                        }
                        str2 = m4908a;
                    } else {
                        str2 = str3;
                    }
                    list = AbstractC4759u.m7871M(new SubtitleItem(m4909b, str4, str2, "text/vtt", (String) null, (Map) null, 48, (AbstractC5439f) null));
                }
                if (list == null) {
                    list = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : list) {
                    SubtitleItem subtitleItem = (SubtitleItem) obj5;
                    List<SubtitleItem> subtitles = sourcesResult2.getSubtitles();
                    if (!(subtitles instanceof Collection) || !subtitles.isEmpty()) {
                        Iterator<T> it3 = subtitles.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC5444k.m9023c(((SubtitleItem) it3.next()).getUrl(), subtitleItem.getUrl())) {
                                break;
                            }
                        }
                    }
                    arrayList.add(obj5);
                }
                StreamItem streamItem6 = new StreamItem(c2709z9.m4910c(), "hls", null, streamItem2.getAudio(), null, true, null, null, null, null, false, 0L, null, null, 16128, null);
                copy = streamItem2.copy((r32 & 1) != 0 ? streamItem2.url : null, (r32 & 2) != 0 ? streamItem2.type : "embed", (r32 & 4) != 0 ? streamItem2.quality : null, (r32 & 8) != 0 ? streamItem2.audio : null, (r32 & 16) != 0 ? streamItem2.referer : null, (r32 & 32) != 0 ? streamItem2.isActive : false, (r32 & 64) != 0 ? streamItem2.width : null, (r32 & 128) != 0 ? streamItem2.height : null, (r32 & 256) != 0 ? streamItem2.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem2.headers : null, (r32 & 1024) != 0 ? streamItem2.avoidCronet : false, (r32 & 2048) != 0 ? streamItem2.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem2.clipEndMs : null, (r32 & 8192) != 0 ? streamItem2.verifiedFile : null);
                List m2345h0 = AbstractC1148q.m2345h0(streamItem6, copy);
                List<StreamItem> streams2 = sourcesResult2.getStreams();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : streams2) {
                    if (!AbstractC5444k.m9023c(((StreamItem) obj6).getUrl(), streamItem2.getUrl())) {
                        arrayList2.add(obj6);
                    }
                }
                return SourcesResult.copy$default(sourcesResult2, AbstractC1147p.m2317c1(m2345h0, arrayList2), AbstractC1147p.m2317c1(sourcesResult2.getSubtitles(), arrayList), null, null, 0L, 28, null);
            }
        }
        c2681x9 = new C2681x9(this, abstractC3097c);
        Object obj32 = c2681x9.f9591r;
        Object obj42 = EnumC2975a.f10724m;
        i8 = c2681x9.f9593t;
        List list3 = null;
        if (i8 != 0) {
        }
        c2709z9 = (C2709z9) obj32;
        if (c2709z9 != null) {
        }
    }
}
