package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1134c;
import p050F6.C1157z;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p247c4.C6491A;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: k5.N5 */
/* loaded from: classes3.dex */
public final class C9117N5 {

    /* renamed from: b */
    public static boolean f38292b;

    /* renamed from: d */
    public static final List f38294d;

    /* renamed from: e */
    public static SharedPreferences f38295e;

    /* renamed from: f */
    public static List f38296f;

    /* renamed from: g */
    public static List f38297g;

    /* renamed from: h */
    public static C6491A f38298h;

    /* renamed from: i */
    public static Set f38299i;

    /* renamed from: j */
    public static final C5130d0 f38300j;

    /* renamed from: a */
    public static final C9117N5 f38291a = new C9117N5();

    /* renamed from: c */
    public static final List f38293c = AbstractC1148q.m2345h0(new C9099L5("purstream", "PurStream", "purstream", null, null, null, false, false, 504), new C9099L5("vidnest-rpmvid", "RPMVid", "vidnest:rpmvid", null, null, null, false, false, 504), new C9099L5("vidnest-klikxxi", "KlikXXI", "vidnest:klikxxi", null, null, null, false, false, 504), new C9099L5("vidnest-vidzee", "VidZee", "vidnest:vidzee", null, null, "1Tube · Main 6", false, false, 440), new C9099L5("vidnest-ophim", "OPhim", "vidnest:ophim", null, null, null, false, false, 504), new C9099L5("vidnest-flixhq", "FlixHQ", "vidnest:flixhq", null, null, null, false, false, 504), new C9099L5("vidnest-rogflix", "RogFlix", "vidnest:rogflix", null, null, null, false, false, 504), new C9099L5("vidnest-hollymoviehd", "HollyMovieHD", "vidnest:hollymoviehd", null, null, null, false, false, 504), new C9099L5("vidnest-yflix", "YFlix", "vidnest:yflix", null, null, null, false, false, 504), new C9099L5("vidrock", "Vidrock", "vidrock", null, null, "1Tube · Main 5", false, false, 440), new C9099L5("vidbolt", "VidBolt", "vidbolt", null, null, null, false, false, 504), new C9099L5("willow", "Willow", "willow", null, null, null, false, false, 504), new C9099L5("primeflix-downloads", "Primeflix", "downloads", "https://primeflix.to/dl", null, null, false, false, 496), new C9099L5("1tube-downloads", "1Tube · Downloads", "downloads", "https://api.viduki.net/download", null, null, false, false, 496), new C9099L5("1tube-http-torrentio", "1Tube · Torrentio", "catalogue", "https://torrentio.strem.fun", null, null, false, false, 496), new C9099L5("1tube-http-comet", "1Tube · Comet", "catalogue", "https://comet.feels.legal", null, null, false, false, 496), new C9099L5("1tube-http-torz", "1Tube · Torz", "catalogue", "https://stremthru.13377001.xyz/stremio/torz/eyJpbmRleGVycyI6bnVsbCwic3RvcmVzIjpbeyJjIjoicDJwIiwidCI6IiJ9XX0=", null, null, false, false, 496), new C9099L5("1tube-hosted", "1Tube · Hosted playback", "hosted", null, null, null, false, false, 504), new C9099L5("vixsrc", "VixSrc", "website", null, null, null, false, false, 504), m15262g("main-1", "Main 1"), m15262g("main-2", "Main 2"), m15262g("main-3", "Main 3"), m15262g("main-4", "Main 4"), m15262g("multi-language", "Multi-language"), m15262g("premium", "Premium embeds"));

    static {
        List m2345h0 = AbstractC1148q.m2345h0("1tube-http-torrentio", "1tube-http-comet", "1tube-http-torz", "1tube-downloads");
        ArrayList m2317c1 = AbstractC1147p.m2317c1(m2345h0, AbstractC1148q.m2345h0("vidrock", "vidnest-vidzee"));
        C9108M5 c9108m5 = new C9108M5("1waves.gd", "Torrentio, Comet, Torz and the shared download service.", m2345h0);
        C9108M5 c9108m52 = new C9108M5("1flex.org", "Shares three catalogues, a download service, Vidrock and VidZee with 1Tube.", m2317c1);
        C9108M5 c9108m53 = new C9108M5("1tube.org", "Three catalogues, Downloads, Main 5 and Main 6. The remaining options use website players.", m2317c1);
        C1157z c1157z = C1157z.f3959m;
        f38294d = AbstractC1148q.m2345h0(c9108m5, c9108m52, c9108m53, new C9108M5("meowtv.ru", "Website player. A native feed is unverified.", c1157z), new C9108M5("cinelite.xyz", "The download service can require browser verification.", c1157z), new C9108M5("rivo.st", "The title page denied access.", c1157z), new C9108M5("rivestream.app", "Publishes web players for streaming and downloads.", c1157z), new C9108M5("flickystream.mov", "Website player. A native feed is unverified.", c1157z), new C9108M5("cinema.army", "Lists VidZee", AbstractC4759u.m7871M("vidnest-vidzee")), new C9108M5("primeflix.to", "Checks the published MP4 and MKV downloads for each title.", AbstractC4759u.m7871M("primeflix-downloads")), new C9108M5("nepu.cc", "The site denied access.", c1157z), new C9108M5("flixgaze.com", "Public title catalogue. A native feed is unverified.", c1157z), new C9108M5("netplayz.top", "The site denied access.", c1157z), new C9108M5("movy.sx", "Its playback API uses Vidy's website player.", c1157z), new C9108M5("cinejoy.pk", "Public title catalogue. A native feed is unverified.", c1157z), new C9108M5("hollymoviehd.cc", "Available through the HollyMovieHD adapter", AbstractC4759u.m7871M("vidnest-hollymoviehd")), new C9108M5("cinemacity.cc", "The site denied access.", c1157z), new C9108M5("onlyflix.to", "Lists individual stories and double features. A native feed is unverified.", c1157z), new C9108M5("bingr.st", "The watch page denied access.", c1157z), new C9108M5("popcornmovies.st", "The site denied access.", c1157z), new C9108M5("lookmovie2.to", "Its public Play link opens a website player. Direct downloads require a contributor membership.", c1157z), new C9108M5("willow.arlen.icu", "Provides a website player and downloader. Native delivery is unverified.", c1157z), new C9108M5("streamingunity.day", "Uses the VixSrc website player.", c1157z), new C9108M5("atlantic.bz", "Its file service requires a download key.", c1157z));
        f38296f = c1157z;
        f38297g = c1157z;
        f38299i = C1120B.f3914m;
        f38300j = AbstractC5157r.m8562Q(0);
    }

    /* renamed from: b */
    public static C9099L5 m15258b(String str) {
        Object obj;
        AbstractC5444k.m9028h(str, "id");
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(f38293c, f38296f), f38297g);
        int size = m2317c1.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = m2317c1.get(i8);
            i8++;
            if (AbstractC5444k.m9023c(((C9099L5) obj).f38183a, str) && (!str.equals("1tube-hosted") || f38292b)) {
                break;
            }
        }
        return (C9099L5) obj;
    }

    /* renamed from: c */
    public static ArrayList m15259c(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(f38293c, f38296f), f38297g);
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2317c1.get(i8);
            i8++;
            C9099L5 c9099l5 = (C9099L5) obj;
            EnumC9062H4 enumC9062H42 = c9099l5.f38187e;
            if (enumC9062H42 == null || enumC9062H42 == enumC9062H4) {
                if (!AbstractC5444k.m9023c(c9099l5.f38183a, "1tube-hosted") || f38292b) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static ArrayList m15260d(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        ArrayList m15259c = m15259c(enumC9062H4);
        ArrayList arrayList = new ArrayList();
        int size = m15259c.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m15259c.get(i8);
            i8++;
            C9099L5 c9099l5 = (C9099L5) obj;
            if (c9099l5.m15227a() && !f38299i.contains(c9099l5.f38183a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static boolean m15261f(String str) {
        AbstractC5444k.m9028h(str, "id");
        C9099L5 m15258b = m15258b(str);
        if (m15258b != null) {
            return (m15258b.m15227a() || m15258b.f38191i) && !f38299i.contains(str);
        }
        return false;
    }

    /* renamed from: g */
    public static C9099L5 m15262g(String str, String str2) {
        return new C9099L5("1tube-".concat(str), "1Tube · ".concat(str2), "website", null, null, null, false, false, 504);
    }

    /* renamed from: h */
    public static void m15263h() {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putStringSet;
        SharedPreferences.Editor putString;
        JSONArray jSONArray = new JSONArray();
        for (C9099L5 c9099l5 : f38296f) {
            JSONObject put = new JSONObject().put("id", c9099l5.f38183a).put("name", c9099l5.f38184b).put("template", c9099l5.f38186d);
            EnumC9062H4 enumC9062H4 = c9099l5.f38187e;
            jSONArray.put(put.put("mode", enumC9062H4 != null ? Integer.valueOf(enumC9062H4.f37946m) : null));
        }
        SharedPreferences sharedPreferences = f38295e;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (putStringSet = edit.putStringSet("disabled", f38299i)) != null && (putString = putStringSet.putString("custom", jSONArray.toString())) != null) {
            putString.apply();
        }
        AbstractC5147m.m8423B(f38300j, 1);
    }

    /* renamed from: i */
    public static void m15264i(ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C9099L5 c9099l5 = (C9099L5) obj;
            JSONObject put = new JSONObject().put("name", c9099l5.f38184b).put("manifest", c9099l5.f38186d);
            EnumC9062H4 enumC9062H4 = c9099l5.f38187e;
            jSONArray.put(put.put("mode", enumC9062H4 != null ? Integer.valueOf(enumC9062H4.f37946m) : null).put("streams", c9099l5.f38190h).put("subtitles", c9099l5.f38191i));
        }
        C6491A c6491a = f38298h;
        if (c6491a == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String jSONArray2 = jSONArray.toString();
        AbstractC5444k.m9027g(jSONArray2, "toString(...)");
        c6491a.m11282S(jSONArray2);
    }

    /* renamed from: a */
    public final synchronized String m15265a(C9276e8 c9276e8) {
        Object m7903z;
        AbstractC5444k.m9028h(c9276e8, "addon");
        if (f38298h == null) {
            return "Sources are still starting. Try again.";
        }
        LinkedHashSet<EnumC9062H4> m2242U = AbstractC1130L.m2242U(c9276e8.f39104c, c9276e8.f39105d);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2242U, 10));
        for (EnumC9062H4 enumC9062H4 : m2242U) {
            arrayList.add(new C9099L5(AbstractC9326j8.m15539d(c9276e8.f39103b, enumC9062H4), c9276e8.f39102a, "stremio", c9276e8.f39103b, enumC9062H4, null, c9276e8.f39104c.contains(enumC9062H4), c9276e8.f39105d.contains(enumC9062H4), 64));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (!f38297g.contains((C9099L5) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return "That add-on is already installed.";
        }
        List list = f38297g;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            C9099L5 c9099l5 = (C9099L5) obj2;
            if (!arrayList2.isEmpty()) {
                int size2 = arrayList2.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj3 = arrayList2.get(i10);
                    i10++;
                    if (AbstractC5444k.m9023c(((C9099L5) obj3).f38183a, c9099l5.f38183a)) {
                        break;
                    }
                }
            }
            arrayList3.add(obj2);
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(arrayList3, arrayList2);
        try {
            m15264i(m2317c1);
            m7903z = C0900B.f3255a;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            return "Could not save this add-on securely.";
        }
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size3 = arrayList2.size();
        while (i8 < size3) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            arrayList4.add(((C9099L5) obj4).f38183a);
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList4);
        List list2 = f38297g;
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList5.add(((C9099L5) it.next()).f38183a);
        }
        Set m2241T = AbstractC1130L.m2241T(m2337w1, AbstractC1147p.m2337w1(arrayList5));
        f38297g = m2317c1;
        f38299i = AbstractC1130L.m2241T(f38299i, m2241T);
        m15263h();
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(35:9|10|11|12|(29:14|(1:16)|17|(6:20|(4:29|(2:30|(2:32|(2:34|35)(1:44))(2:45|46))|36|(3:43|(3:24|25|26)(1:28)|27))|22|(0)(0)|27|18)|47|48|(3:50|(3:52|53|54)(1:56)|55)|58|59|(1:61)|62|(1:64)(1:154)|65|(1:67)(7:138|(4:141|(3:143|144|145)(1:147)|146|139)|148|149|(1:151)|152|153)|68|69|70|(5:73|(1:75)(5:110|(2:111|(4:113|114|115|(2:118|119)(1:117))(2:131|132))|120|(2:122|(2:124|(2:126|(1:128)(1:129))))|130)|(3:77|78|80)(1:109)|81|71)|133|134|85|(1:87)|88|(2:100|(2:101|(1:108)(2:103|(2:105|106)(1:107))))(1:92)|93|(1:95)|96|97|98)|155|17|(1:18)|47|48|(0)|58|59|(0)|62|(0)(0)|65|(0)(0)|68|69|70|(1:71)|133|134|85|(0)|88|(1:90)|100|(3:101|(0)(0)|107)|93|(0)|96|97|98) */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0208, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0209, code lost:
    
        r21 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0298 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:4:0x0004, B:9:0x000a, B:59:0x0119, B:62:0x0120, B:65:0x0138, B:68:0x019b, B:84:0x0261, B:85:0x0265, B:88:0x026c, B:90:0x0284, B:93:0x02b2, B:95:0x02ba, B:96:0x02c9, B:100:0x028e, B:101:0x0292, B:103:0x0298, B:106:0x02a8, B:138:0x0147, B:139:0x015a, B:141:0x0160, B:144:0x0171, B:149:0x0178, B:151:0x018a, B:153:0x0197, B:158:0x0115, B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:3:0x0004, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b2 A[EDGE_INSN: B:108:0x02b2->B:93:0x02b2 BREAK  A[LOOP:4: B:101:0x0292->B:107:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0147 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:4:0x0004, B:9:0x000a, B:59:0x0119, B:62:0x0120, B:65:0x0138, B:68:0x019b, B:84:0x0261, B:85:0x0265, B:88:0x026c, B:90:0x0284, B:93:0x02b2, B:95:0x02ba, B:96:0x02c9, B:100:0x028e, B:101:0x0292, B:103:0x0298, B:106:0x02a8, B:138:0x0147, B:139:0x015a, B:141:0x0160, B:144:0x0171, B:149:0x0178, B:151:0x018a, B:153:0x0197, B:158:0x0115, B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:3:0x0004, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[Catch: all -> 0x0036, TryCatch #2 {all -> 0x0036, blocks: (B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:11:0x0029, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0101 A[Catch: all -> 0x0036, TryCatch #2 {all -> 0x0036, blocks: (B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:11:0x0029, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bf A[Catch: all -> 0x0208, TryCatch #3 {all -> 0x0208, blocks: (B:70:0x019d, B:71:0x01bb, B:73:0x01bf, B:110:0x01ce, B:111:0x01ea, B:113:0x01f0), top: B:69:0x019d }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0284 A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:4:0x0004, B:9:0x000a, B:59:0x0119, B:62:0x0120, B:65:0x0138, B:68:0x019b, B:84:0x0261, B:85:0x0265, B:88:0x026c, B:90:0x0284, B:93:0x02b2, B:95:0x02ba, B:96:0x02c9, B:100:0x028e, B:101:0x0292, B:103:0x0298, B:106:0x02a8, B:138:0x0147, B:139:0x015a, B:141:0x0160, B:144:0x0171, B:149:0x0178, B:151:0x018a, B:153:0x0197, B:158:0x0115, B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:3:0x0004, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02ba A[Catch: all -> 0x0175, TryCatch #0 {all -> 0x0175, blocks: (B:4:0x0004, B:9:0x000a, B:59:0x0119, B:62:0x0120, B:65:0x0138, B:68:0x019b, B:84:0x0261, B:85:0x0265, B:88:0x026c, B:90:0x0284, B:93:0x02b2, B:95:0x02ba, B:96:0x02c9, B:100:0x028e, B:101:0x0292, B:103:0x0298, B:106:0x02a8, B:138:0x0147, B:139:0x015a, B:141:0x0160, B:144:0x0171, B:149:0x0178, B:151:0x018a, B:153:0x0197, B:158:0x0115, B:12:0x0029, B:14:0x002f, B:17:0x003b, B:18:0x004f, B:20:0x0053, B:25:0x00eb, B:29:0x0060, B:30:0x0070, B:32:0x0076, B:36:0x0089, B:38:0x00ae, B:40:0x00c4, B:43:0x00cb, B:48:0x00f0, B:50:0x0101, B:53:0x0111), top: B:3:0x0004, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v2, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void m15266e(MiruroApp miruroApp) {
        ?? m7903z;
        boolean z8;
        Set<String> set;
        Set<String> stringSet;
        LinkedHashSet m2240S;
        char c6;
        Object obj;
        boolean z9;
        List m2345h0;
        Iterator it;
        C6433e it2;
        Object obj2;
        C9099L5 c9099l5;
        C6491A c6491a;
        String str;
        C6433e it3;
        int size;
        int i8;
        Object obj3;
        C9099L5 c9099l52;
        try {
            if (f38295e != null) {
                return;
            }
            SharedPreferences sharedPreferences = miruroApp.getApplicationContext().getSharedPreferences("frog_movie_tv_sources", 0);
            f38295e = sharedPreferences;
            Context applicationContext = miruroApp.getApplicationContext();
            AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
            f38298h = new C6491A(applicationContext, "frog_stremio_addons_v1");
            try {
                c6491a = f38298h;
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (c6491a != null) {
                str = c6491a.m11275I();
                if (str == null) {
                }
                JSONArray jSONArray = new JSONArray(str);
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                it3 = m6345m0.iterator();
                while (it3.f25940o) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(it3.mo2221a());
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("manifest");
                        C3208b c3208b = EnumC9062H4.f37936A;
                        c3208b.getClass();
                        C1134c c1134c = new C1134c(0, c3208b);
                        while (true) {
                            if (c1134c.hasNext()) {
                                obj3 = c1134c.next();
                                if (((EnumC9062H4) obj3).f37946m == optJSONObject.optInt("mode")) {
                                    break;
                                }
                            } else {
                                obj3 = null;
                                break;
                            }
                        }
                        EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj3;
                        String optString2 = optJSONObject.optString("name");
                        AbstractC5444k.m9027g(optString2, "optString(...)");
                        String m12332D1 = AbstractC7049p.m12332D1(100, AbstractC7049p.m12333E1(optString2).toString());
                        AbstractC5444k.m9025e(optString);
                        if (AbstractC9326j8.m15538c(optString) != null && AbstractC1147p.m2294F0(AbstractC1130L.m2244W(EnumC9062H4.f37939t, EnumC9062H4.f37940u), enumC9062H4) && !AbstractC7049p.m12354c1(m12332D1)) {
                            AbstractC5444k.m9025e(enumC9062H4);
                            c9099l52 = new C9099L5(AbstractC9326j8.m15539d(optString, enumC9062H4), m12332D1, "stremio", optString, enumC9062H4, null, optJSONObject.optBoolean("streams", true), optJSONObject.optBoolean("subtitles"), 64);
                            if (c9099l52 == null) {
                                arrayList.add(c9099l52);
                            }
                        }
                    }
                    c9099l52 = null;
                    if (c9099l52 == null) {
                    }
                }
                HashSet hashSet = new HashSet();
                m7903z = new ArrayList();
                size = arrayList.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj4 = arrayList.get(i8);
                    i8++;
                    if (hashSet.add(((C9099L5) obj4).f38183a)) {
                        m7903z.add(obj4);
                    }
                }
                C1157z c1157z = C1157z.f3959m;
                z8 = m7903z instanceof C0913l;
                C1157z c1157z2 = m7903z;
                if (z8) {
                    c1157z2 = c1157z;
                }
                f38297g = c1157z2;
                f38292b = sharedPreferences.getBoolean("1tube-hosted", false);
                set = C1120B.f3914m;
                stringSet = sharedPreferences.getStringSet("disabled", set);
                if (stringSet == null) {
                    set = stringSet;
                }
                m2240S = AbstractC1130L.m2240S(set, "vidy");
                if (!m2240S.contains("vidnest")) {
                    LinkedHashSet m2240S2 = AbstractC1130L.m2240S(m2240S, "vidnest");
                    List list = f38293c;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj5 : list) {
                        if (AbstractC7056w.m12391I0(((C9099L5) obj5).f38185c, "vidnest:", false)) {
                            arrayList2.add(obj5);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    int size2 = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj6 = arrayList2.get(i9);
                        i9++;
                        arrayList3.add(((C9099L5) obj6).f38183a);
                    }
                    m2240S = AbstractC1130L.m2242U(m2240S2, arrayList3);
                }
                f38299i = m2240S;
                JSONArray jSONArray2 = new JSONArray(sharedPreferences.getString("custom", "[]"));
                C6434f m6345m02 = AbstractC3487a.m6345m0(0, jSONArray2.length());
                ArrayList arrayList4 = new ArrayList();
                it2 = m6345m02.iterator();
                while (it2.f25940o) {
                    JSONObject optJSONObject2 = jSONArray2.optJSONObject(it2.mo2221a());
                    if (optJSONObject2 == null) {
                        c9099l5 = null;
                        c6 = 1;
                    } else {
                        String optString3 = optJSONObject2.optString("id");
                        String optString4 = optJSONObject2.optString("name");
                        String optString5 = optJSONObject2.optString("template");
                        C3208b c3208b2 = EnumC9062H4.f37936A;
                        c3208b2.getClass();
                        C1134c c1134c2 = new C1134c(0, c3208b2);
                        while (true) {
                            if (c1134c2.hasNext()) {
                                obj2 = c1134c2.next();
                                c6 = 1;
                                if (((EnumC9062H4) obj2).f37946m == optJSONObject2.optInt("mode")) {
                                    break;
                                }
                            } else {
                                c6 = 1;
                                obj2 = null;
                                break;
                            }
                        }
                        EnumC9062H4 enumC9062H42 = (EnumC9062H4) obj2;
                        AbstractC5444k.m9025e(optString3);
                        if (!AbstractC7049p.m12354c1(optString3)) {
                            AbstractC5444k.m9025e(optString4);
                            if (!AbstractC7049p.m12354c1(optString4)) {
                                AbstractC5444k.m9025e(optString5);
                                if (!AbstractC7049p.m12354c1(optString5)) {
                                    EnumC9062H4[] enumC9062H4Arr = new EnumC9062H4[2];
                                    enumC9062H4Arr[0] = EnumC9062H4.f37939t;
                                    enumC9062H4Arr[c6] = EnumC9062H4.f37940u;
                                    if (AbstractC1147p.m2294F0(AbstractC1130L.m2244W(enumC9062H4Arr), enumC9062H42)) {
                                        c9099l5 = new C9099L5(optString3, optString4, "template", optString5, enumC9062H42, null, false, false, 448);
                                    }
                                }
                            }
                        }
                        c9099l5 = null;
                    }
                    if (c9099l5 != null) {
                        try {
                            arrayList4.add(c9099l5);
                        } catch (Throwable th2) {
                            th = th2;
                            obj = AbstractC4759u.m7903z(th);
                            Object obj7 = C1157z.f3959m;
                            z9 = obj instanceof C0913l;
                            Object obj8 = obj;
                            if (z9) {
                            }
                            f38296f = (List) obj8;
                            EnumC9062H4[] enumC9062H4Arr2 = new EnumC9062H4[2];
                            enumC9062H4Arr2[0] = EnumC9062H4.f37939t;
                            enumC9062H4Arr2[c6] = EnumC9062H4.f37940u;
                            m2345h0 = AbstractC1148q.m2345h0(enumC9062H4Arr2);
                            if (m2345h0 instanceof Collection) {
                            }
                            it = m2345h0.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                }
                            }
                            if (!AbstractC5444k.m9023c(f38299i, set)) {
                            }
                            C5130d0 c5130d0 = f38300j;
                            c5130d0.m8390g(c5130d0.m8389f() + 1);
                        }
                    }
                }
                c6 = 1;
                obj = arrayList4;
                Object obj72 = C1157z.f3959m;
                z9 = obj instanceof C0913l;
                Object obj82 = obj;
                if (z9) {
                    obj82 = obj72;
                }
                f38296f = (List) obj82;
                EnumC9062H4[] enumC9062H4Arr22 = new EnumC9062H4[2];
                enumC9062H4Arr22[0] = EnumC9062H4.f37939t;
                enumC9062H4Arr22[c6] = EnumC9062H4.f37940u;
                m2345h0 = AbstractC1148q.m2345h0(enumC9062H4Arr22);
                if ((m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                    it = m2345h0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (m15260d((EnumC9062H4) it.next()).isEmpty()) {
                                f38299i = AbstractC1130L.m2240S(f38299i, "vidrock");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (!AbstractC5444k.m9023c(f38299i, set)) {
                    sharedPreferences.edit().putStringSet("disabled", f38299i).apply();
                }
                C5130d0 c5130d02 = f38300j;
                c5130d02.m8390g(c5130d02.m8389f() + 1);
            }
            str = "[]";
            JSONArray jSONArray3 = new JSONArray(str);
            C6434f m6345m03 = AbstractC3487a.m6345m0(0, jSONArray3.length());
            ArrayList arrayList5 = new ArrayList();
            it3 = m6345m03.iterator();
            while (it3.f25940o) {
            }
            HashSet hashSet2 = new HashSet();
            m7903z = new ArrayList();
            size = arrayList5.size();
            i8 = 0;
            while (i8 < size) {
            }
            C1157z c1157z3 = C1157z.f3959m;
            z8 = m7903z instanceof C0913l;
            C1157z c1157z22 = m7903z;
            if (z8) {
            }
            f38297g = c1157z22;
            f38292b = sharedPreferences.getBoolean("1tube-hosted", false);
            set = C1120B.f3914m;
            stringSet = sharedPreferences.getStringSet("disabled", set);
            if (stringSet == null) {
            }
            m2240S = AbstractC1130L.m2240S(set, "vidy");
            if (!m2240S.contains("vidnest")) {
            }
            f38299i = m2240S;
            JSONArray jSONArray22 = new JSONArray(sharedPreferences.getString("custom", "[]"));
            C6434f m6345m022 = AbstractC3487a.m6345m0(0, jSONArray22.length());
            ArrayList arrayList42 = new ArrayList();
            it2 = m6345m022.iterator();
            while (it2.f25940o) {
            }
            c6 = 1;
            obj = arrayList42;
            Object obj722 = C1157z.f3959m;
            z9 = obj instanceof C0913l;
            Object obj822 = obj;
            if (z9) {
            }
            f38296f = (List) obj822;
            EnumC9062H4[] enumC9062H4Arr222 = new EnumC9062H4[2];
            enumC9062H4Arr222[0] = EnumC9062H4.f37939t;
            enumC9062H4Arr222[c6] = EnumC9062H4.f37940u;
            m2345h0 = AbstractC1148q.m2345h0(enumC9062H4Arr222);
            if (m2345h0 instanceof Collection) {
            }
            it = m2345h0.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            if (!AbstractC5444k.m9023c(f38299i, set)) {
            }
            C5130d0 c5130d022 = f38300j;
            c5130d022.m8390g(c5130d022.m8389f() + 1);
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
