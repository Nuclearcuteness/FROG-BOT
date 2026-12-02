package p320k5;

import android.util.Base64;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.net.SocketTimeoutException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1127I;
import p059G6.C1325c;
import p059G6.C1326d;
import p059G6.C1329g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3252A1;
import p125O4.AbstractC3369d0;
import p125O4.EnumC3464x1;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p273f5.C7267i0;
import p293h7.AbstractC7635F;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12481b;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.Y5 */
/* loaded from: classes3.dex */
public final class C9215Y5 {

    /* renamed from: a */
    public static final C9215Y5 f38841a = new C9215Y5();

    /* renamed from: b */
    public static final C0916o f38842b = AbstractC12295c.m19507B(new C9405s3(3));

    /* renamed from: c */
    public static final C0916o f38843c = AbstractC12295c.m19507B(new C9405s3(4));

    /* renamed from: d */
    public static final Set f38844d = AbstractC1130L.m2244W("rpmvid", "klikxxi", "vidzee", "ophim", "flixhq", "rogflix", "hollymoviehd", "yflix");

    /* renamed from: e */
    public static final byte[] f38845e;

    static {
        ArrayList m12339N0 = AbstractC7049p.m12339N0(2, "7f3e9c2a8b5d1f4e6a9c3b7d2e5f8a1c4b6d9e2f5a8c1b4d7e9f2a5c8b1d4e7f");
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m12339N0, 10));
        int size = m12339N0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m12339N0.get(i8);
            i8++;
            AbstractC3487a.m6356w(16);
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj, 16)));
        }
        f38845e = AbstractC1147p.m2328n1(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15364a(EnumC9062H4 enumC9062H4, int i8, int i9, C9263d5 c9263d5, String str, AbstractC3097c abstractC3097c) {
        C9197W5 c9197w5;
        int i10;
        String str2;
        JSONObject jSONObject;
        ArrayList m15378p;
        if (abstractC3097c instanceof C9197W5) {
            c9197w5 = (C9197W5) abstractC3097c;
            int i11 = c9197w5.f38764r;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9197w5.f38764r = i11 - Integer.MIN_VALUE;
                Object obj = c9197w5.f38763q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c9197w5.f38764r;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9443w5 c9443w5 = C9443w5.f39873a;
                    int i12 = i8 % 10000000;
                    EnumC9062H4 enumC9062H42 = EnumC9062H4.f37939t;
                    if (enumC9062H4 == enumC9062H42) {
                        str2 = String.valueOf(i12);
                    } else {
                        C0911j m15665g = C9443w5.m15665g(i9);
                        str2 = i12 + "/" + ((Number) m15665g.f3268m).intValue() + "/" + ((Number) m15665g.f3269n).intValue();
                    }
                    if (!f38844d.contains(str)) {
                        throw new IllegalStateException("Unknown VidNest backend");
                    }
                    StringBuilder m519t = AbstractC0203L.m519t("https://new.vidnest.fun/", str, "/", enumC9062H4 == enumC9062H42 ? "movie" : "tv", "/");
                    m519t.append(str2);
                    String sb = m519t.toString();
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    String encodeToString = Base64.encodeToString(bArr, 11);
                    AbstractC5444k.m9027g(encodeToString, "encodeToString(...)");
                    String m8428G = AbstractC5147m.m8428G(sb, "?_n=", encodeToString);
                    c9197w5.f38762p = c9263d5;
                    c9197w5.f38764r = 1;
                    obj = m15369f(m8428G, "https://vidnest.fun/", "https://vidnest.fun", c9197w5);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9263d5 = c9197w5.f38762p;
                    AbstractC4759u.m7881Y(obj);
                }
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "body");
                jSONObject = new JSONObject(str3);
                if (jSONObject.optInt("v") == 2) {
                    String optString = jSONObject.optString("d");
                    AbstractC5444k.m9027g(optString, "optString(...)");
                    if (!AbstractC7049p.m12354c1(optString)) {
                        String string = jSONObject.getString("n");
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = AbstractC5147m.m8442m(string, "|K3p8vQ2mX9rL5wZ0fN7bG1sH4tJ6dC9_y8S3wM1nQ5pL2").getBytes(AbstractC7034a.f28352a);
                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                        byte[] digest = messageDigest.digest(bytes);
                        String string2 = jSONObject.getString("d");
                        AbstractC5444k.m9027g(string2, "getString(...)");
                        AbstractC5444k.m9025e(digest);
                        jSONObject = new JSONObject(m15367d(string2, digest));
                    }
                }
                m15378p = m15378p(jSONObject, "https://vidnest.fun", "https://vidnest.fun/");
                if (m15378p.isEmpty()) {
                    return new C9144Q5(c9263d5, m15378p, m15379q(jSONObject), 8);
                }
                throw new IllegalStateException("No native stream in VidNest response");
            }
        }
        c9197w5 = new C9197W5(abstractC3097c);
        Object obj2 = c9197w5.f38763q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c9197w5.f38764r;
        if (i10 != 0) {
        }
        String str32 = (String) obj2;
        AbstractC5444k.m9028h(str32, "body");
        jSONObject = new JSONObject(str32);
        if (jSONObject.optInt("v") == 2) {
        }
        m15378p = m15378p(jSONObject, "https://vidnest.fun", "https://vidnest.fun/");
        if (m15378p.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15365b(EnumC9062H4 enumC9062H4, int i8, int i9, C9263d5 c9263d5, AbstractC3097c abstractC3097c) {
        C9206X5 c9206x5;
        int i10;
        String sb;
        Iterator<String> keys;
        C1326d m7898t;
        Object m7903z;
        C9263d5 c9263d52 = c9263d5;
        if (abstractC3097c instanceof C9206X5) {
            c9206x5 = (C9206X5) abstractC3097c;
            int i11 = c9206x5.f38803r;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9206x5.f38803r = i11 - Integer.MIN_VALUE;
                Object obj = c9206x5.f38802q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c9206x5.f38803r;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9443w5 c9443w5 = C9443w5.f39873a;
                    int i12 = i8 % 10000000;
                    if (enumC9062H4 == EnumC9062H4.f37939t) {
                        sb = AbstractC10303E.m16467u(i12, "movie/");
                    } else {
                        C0911j m15665g = C9443w5.m15665g(i9);
                        int intValue = ((Number) m15665g.f3268m).intValue();
                        int intValue2 = ((Number) m15665g.f3269n).intValue();
                        StringBuilder m517r = AbstractC0203L.m517r(i12, intValue, "tv/", "/", "/");
                        m517r.append(intValue2);
                        sb = m517r.toString();
                    }
                    String m8427F = AbstractC5147m.m8427F("https://vidrock.net/api/", sb);
                    String str = c9263d52.f39044c;
                    c9206x5.f38801p = c9263d52;
                    c9206x5.f38803r = 1;
                    obj = m15369f(m8427F, str, "https://vidrock.net", c9206x5);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9263d52 = c9206x5.f38801p;
                    AbstractC4759u.m7881Y(obj);
                }
                Object obj2 = obj;
                C9263d5 c9263d53 = c9263d52;
                JSONObject jSONObject = new JSONObject((String) obj2);
                C1326d m7859A = AbstractC4759u.m7859A();
                keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject optJSONObject = jSONObject.optJSONObject(next);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("type");
                        AbstractC5444k.m9027g(optString, "optString(...)");
                        if (!m15380r(optString)) {
                            String optString2 = optJSONObject.optString("url");
                            AbstractC5444k.m9025e(optString2);
                            if (!AbstractC7049p.m12354c1(optString2)) {
                                try {
                                    m7903z = m15367d(optString2, f38845e);
                                } catch (Throwable th) {
                                    m7903z = AbstractC4759u.m7903z(th);
                                }
                                if (m7903z instanceof C0913l) {
                                    m7903z = null;
                                }
                                String str2 = (String) m7903z;
                                if (str2 != null) {
                                    if (!m15371h(str2)) {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                        String m15375m = m15375m(optJSONObject, null);
                                        String optString3 = optJSONObject.optString("type");
                                        AbstractC5444k.m9027g(optString3, "optString(...)");
                                        m7859A.add(new StreamItem(str2, m15373j(optString3, str2), next, m15375m, "https://vidrock.net/", m7859A.isEmpty(), null, null, null, m15366c("https://vidrock.net"), true, 0L, null, null, 14592, null));
                                    }
                                }
                            }
                        }
                    }
                }
                m7898t = AbstractC4759u.m7898t(m7859A);
                if (m7898t.isEmpty()) {
                    return new C9144Q5(c9263d53, m7898t, (ArrayList) null, 12);
                }
                throw new IllegalStateException("Vidrock has no playable stream for this title");
            }
        }
        c9206x5 = new C9206X5(abstractC3097c);
        Object obj3 = c9206x5.f38802q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c9206x5.f38803r;
        if (i10 != 0) {
        }
        Object obj22 = obj3;
        C9263d5 c9263d532 = c9263d52;
        JSONObject jSONObject2 = new JSONObject((String) obj22);
        C1326d m7859A2 = AbstractC4759u.m7859A();
        keys = jSONObject2.keys();
        while (keys.hasNext()) {
        }
        m7898t = AbstractC4759u.m7898t(m7859A2);
        if (m7898t.isEmpty()) {
        }
    }

    /* renamed from: c */
    public static Map m15366c(String str) {
        return AbstractC1125G.m2226e0(new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36"), new C0911j("Accept", "application/vnd.apple.mpegurl,application/x-mpegURL,video/*,*/*;q=0.8"), new C0911j("Origin", str));
    }

    /* renamed from: d */
    public static String m15367d(String str, byte[] bArr) {
        byte[] decode = Base64.decode(str, 11);
        if (decode.length <= 28) {
            throw new IllegalArgumentException("Encrypted stream is too short");
        }
        byte[] m2271e0 = AbstractC1145n.m2271e0(decode, 0, 12);
        byte[] m2271e02 = AbstractC1145n.m2271e0(decode, 12, decode.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, m2271e0));
        byte[] doFinal = cipher.doFinal(m2271e02);
        AbstractC5444k.m9027g(doFinal, "doFinal(...)");
        return new String(doFinal, AbstractC7034a.f28352a);
    }

    /* renamed from: e */
    public static StreamItem m15368e(String str, String str2, String str3, EnumC3464x1 enumC3464x1) {
        String str4;
        String m15373j;
        if (enumC3464x1 != null) {
            m15373j = enumC3464x1.f12528m;
            str4 = str;
        } else {
            str4 = str;
            m15373j = m15373j("", str4);
        }
        return new StreamItem(str4, m15373j, "Auto", null, str3, true, null, null, null, AbstractC1125G.m2230i0(m15366c(str2), new C0911j("Referer", str3)), true, 0L, null, null, 14592, null);
    }

    /* renamed from: f */
    public static Object m15369f(String str, String str2, String str3, AbstractC3097c abstractC3097c) {
        C12472F c12472f = new C12472F();
        c12472f.m19719i(str);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36");
        c12472f.m19715e("Accept", "application/json,text/html,application/xhtml+xml,*/*;q=0.8");
        c12472f.m19715e("Referer", str2);
        c12472f.m19715e("Origin", str3);
        return AbstractC9053G4.m15176g(m15370g(), c12472f.m19712b(), new C9124O3(12), abstractC3097c);
    }

    /* renamed from: g */
    public static C12470D m15370g() {
        return (C12470D) f38842b.getValue();
    }

    /* renamed from: h */
    public static boolean m15371h(String str) {
        AbstractC5444k.m9028h(str, "<this>");
        C12505z c12505z = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
        }
        return c12505z != null && AbstractC9053G4.m15183n(c12505z);
    }

    /* renamed from: i */
    public static C1329g m15372i(JSONObject jSONObject) {
        C1329g c1329g = new C1329g();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                AbstractC5444k.m9027g(next, "next(...)");
                String obj = AbstractC7049p.m12333E1(next).toString();
                String optString = jSONObject.optString(obj);
                AbstractC5444k.m9027g(optString, "optString(...)");
                String obj2 = AbstractC7049p.m12333E1(optString).toString();
                if (!AbstractC7049p.m12354c1(obj) && !AbstractC7049p.m12354c1(obj2)) {
                    c1329g.put(obj, obj2);
                }
            }
        }
        return c1329g.m2804c();
    }

    /* renamed from: j */
    public static String m15373j(String str, String str2) {
        AbstractC5444k.m9028h(str2, "url");
        EnumC3464x1 m5761a = AbstractC3252A1.m5761a(str, str2);
        if (m5761a != null) {
            String lowerCase = m5761a.name().toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        Locale locale = Locale.ROOT;
        String lowerCase2 = str.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        String lowerCase3 = AbstractC7049p.m12376y1('?', str2, str2).toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
        String str3 = "dash";
        if (!lowerCase2.equals("dash") && !lowerCase2.equals("application/dash+xml") && !AbstractC7056w.m12383A0(lowerCase3, ".mpd", false)) {
            str3 = "hls";
            if (!AbstractC7049p.m12340O0(lowerCase2, "hls", false) && !AbstractC7049p.m12340O0(lowerCase2, "mpegurl", false) && !AbstractC7056w.m12383A0(lowerCase3, ".m3u8", false) && !AbstractC7056w.m12383A0(lowerCase3, ".txt", false) && !AbstractC7049p.m12340O0(lowerCase3, "/hls/", false)) {
                if (AbstractC7056w.m12383A0(lowerCase3, ".mkv", false)) {
                    return "mkv";
                }
                if (AbstractC7056w.m12383A0(lowerCase3, ".webm", false)) {
                    return "webm";
                }
                if (AbstractC7056w.m12383A0(lowerCase3, ".mp4", false)) {
                    return "mp4";
                }
                if (AbstractC1130L.m2244W("mp4", "mkv", "webm").contains(lowerCase2)) {
                    return lowerCase2;
                }
            }
        }
        return str3;
    }

    /* renamed from: k */
    public static ArrayList m15374k(JSONArray jSONArray) {
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public static String m15375m(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        Iterator it = AbstractC6904o.m12213z0("audioLanguage", "audio_language", "audio", "language", "lang").iterator();
        while (true) {
            if (!it.hasNext()) {
                str = null;
                break;
            }
            str = m15376n(jSONObject, (String) it.next());
            if (str != null) {
                break;
            }
        }
        if (str != null) {
            return str;
        }
        String m15376n = jSONObject2 != null ? m15376n(jSONObject2, "audioLanguage") : null;
        if (m15376n != null) {
            return m15376n;
        }
        if (jSONObject2 != null) {
            return m15376n(jSONObject2, "audio_language");
        }
        return null;
    }

    /* renamed from: n */
    public static final String m15376n(JSONObject jSONObject, String str) {
        String obj;
        Object opt = jSONObject.opt(str);
        String str2 = opt instanceof String ? (String) opt : null;
        if (str2 == null || (obj = AbstractC7049p.m12333E1(str2).toString()) == null || obj.length() <= 0) {
            return null;
        }
        return obj;
    }

    /* renamed from: o */
    public static Object m15377o(C9263d5 c9263d5, C12470D c12470d, AbstractC3103i abstractC3103i) {
        C12505z c12505z;
        boolean m12391I0 = AbstractC7056w.m12391I0(c9263d5.f39044c, "rtsp://", true);
        String str = c9263d5.f39044c;
        if (m12391I0) {
            return new C9144Q5(c9263d5, AbstractC4759u.m7871M(m15368e(str, "", str, EnumC3464x1.f12519r)), (ArrayList) null, 12);
        }
        AbstractC5444k.m9028h(str, "<this>");
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z != null) {
            if (!AbstractC9053G4.m15183n(c12505z)) {
                c12505z = null;
            }
            if (c12505z != null) {
                C12504y m19791f = c12505z.m19791f();
                m19791f.f52724b = C12481b.m19747c(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
                m19791f.f52725c = C12481b.m19747c(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
                m19791f.m19779f("/");
                m19791f.f52729g = null;
                m19791f.f52730h = null;
                String m12336H1 = AbstractC7049p.m12336H1(m19791f.m19777d().f52740i, '/');
                C12472F c12472f = new C12472F();
                c12472f.f52579a = c12505z;
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36");
                c12472f.m19715e("Accept", "application/json,application/vnd.apple.mpegurl,video/*,audio/*,text/plain,*/*;q=0.5");
                c12472f.m19715e("Referer", str);
                c12472f.m19715e("Origin", m12336H1);
                return AbstractC9053G4.m15176g(c12470d, c12472f.m19712b(), new C7267i0(c9263d5, c12505z, m12336H1, 15), abstractC3103i);
            }
        }
        throw new IllegalStateException("Custom source URL is not valid HTTPS");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02c4 A[SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m15378p(JSONObject jSONObject, String str, String str2) {
        String str3;
        String str4;
        StreamItem copy;
        ListIterator listIterator;
        Object obj;
        String str5;
        String str6;
        LinkedHashMap linkedHashMap;
        StreamItem streamItem;
        Object obj2;
        Object obj3;
        String str7;
        String str8;
        String optString;
        String optString2;
        int i8 = 1;
        JSONObject optJSONObject = jSONObject.optJSONObject("data");
        String str9 = "headers";
        LinkedHashMap m2229h0 = AbstractC1125G.m2229h0(m15372i(jSONObject.optJSONObject("headers")), m15372i(optJSONObject != null ? optJSONObject.optJSONObject("headers") : null));
        C1326d m7859A = AbstractC4759u.m7859A();
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new JSONObject[]{jSONObject, optJSONObject});
        int size = m2276j0.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj4 = m2276j0.get(i9);
            i9 += i8;
            JSONObject jSONObject2 = (JSONObject) obj4;
            Iterator it = AbstractC1148q.m2345h0("streams", "sources", "qualities").iterator();
            while (it.hasNext()) {
                JSONArray optJSONArray = jSONObject2.optJSONArray((String) it.next());
                if (optJSONArray != null) {
                    m7859A.addAll(m15374k(optJSONArray));
                }
            }
            List m2345h0 = AbstractC1148q.m2345h0("url", "file", "src");
            if (!(m2345h0 instanceof Collection) || !m2345h0.isEmpty()) {
                Iterator it2 = m2345h0.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (jSONObject2.opt((String) it2.next()) instanceof String) {
                        m7859A.add(jSONObject2);
                        break;
                    }
                }
            }
            i8 = 1;
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("data");
        JSONObject optJSONObject3 = optJSONObject2 != null ? optJSONObject2.optJSONObject("stream") : null;
        String str10 = "playlist";
        if (optJSONObject3 != null && (optString2 = optJSONObject3.optString("playlist")) != null) {
            if (AbstractC7049p.m12354c1(optString2)) {
                optString2 = null;
            }
            if (optString2 != null) {
                m7859A.add(new JSONObject().put("url", optString2).put("quality", "Auto").put("type", "hls").put("audioLanguage", m15375m(optJSONObject3, null)));
            }
        }
        if (optJSONObject3 != null && (optString = optJSONObject3.optString("hls_streaming")) != null) {
            if (AbstractC7049p.m12354c1(optString)) {
                optString = null;
            }
            if (optString != null) {
                m7859A.add(new JSONObject().put("url", optString).put("quality", "Auto").put("type", "hls").put("audioLanguage", m15375m(optJSONObject3, null)));
            }
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator2 = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator2;
            if (!c1325c.hasNext()) {
                break;
            }
            JSONObject jSONObject3 = (JSONObject) c1325c.next();
            String optString3 = jSONObject3.optString("type");
            if (AbstractC7049p.m12354c1(optString3)) {
                optString3 = jSONObject3.optString("kind");
            }
            AbstractC5444k.m9025e(optString3);
            if (m15380r(optString3)) {
                listIterator = listIterator2;
            } else {
                listIterator = listIterator2;
                Iterator it3 = AbstractC6904o.m12213z0(jSONObject3.optString("url"), jSONObject3.optString("file"), jSONObject3.optString("src"), jSONObject3.optString(str10)).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it3.next();
                    if (!AbstractC7049p.m12354c1((String) obj)) {
                        break;
                    }
                }
                String str11 = (String) obj;
                if (str11 != null) {
                    if (!m15371h(str11)) {
                        str11 = null;
                    }
                    if (str11 != null) {
                        Map m15618b = AbstractC9391q7.m15618b(jSONObject3);
                        if (m15618b != null) {
                            LinkedHashMap m2229h02 = AbstractC1125G.m2229h0(AbstractC1125G.m2229h0(m2229h0, m15618b), m15372i(jSONObject3.optJSONObject(str9)));
                            Iterator it4 = m2229h02.entrySet().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    str5 = str10;
                                    str6 = str9;
                                    linkedHashMap = m2229h0;
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it4.next();
                                str5 = str10;
                                str6 = str9;
                                linkedHashMap = m2229h0;
                                if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj2).getKey(), "Referer", true)) {
                                    break;
                                }
                                str10 = str5;
                                str9 = str6;
                                m2229h0 = linkedHashMap;
                            }
                            Map.Entry entry = (Map.Entry) obj2;
                            String str12 = (entry == null || (str8 = (String) entry.getValue()) == null) ? str2 : str8;
                            String m15375m = m15375m(jSONObject3, jSONObject);
                            String m15373j = m15373j(optString3, str11);
                            Iterator it5 = AbstractC6904o.m12213z0(jSONObject3.optString("quality"), jSONObject3.optString("label"), m15375m == null ? "" : m15375m).iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = it5.next();
                                if (!AbstractC7049p.m12354c1((String) obj3)) {
                                    break;
                                }
                            }
                            String str13 = (String) obj3;
                            String str14 = str13 == null ? "Auto" : str13;
                            String optString4 = jSONObject3.optString("quality");
                            AbstractC5444k.m9027g(optString4, "optString(...)");
                            Pattern compile = Pattern.compile("(\\d{3,4})");
                            AbstractC5444k.m9027g(compile, "compile(...)");
                            Matcher matcher = compile.matcher(optString4);
                            AbstractC5444k.m9027g(matcher, "matcher(...)");
                            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, optString4);
                            streamItem = new StreamItem(str11, m15373j, str14, m15375m, str12, false, null, (m6403k == null || (str7 = (String) ((C1127I) m6403k.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12394L0(str7), null, AbstractC1125G.m2229h0(m15366c(str), m2229h02), true, 0L, null, null, 14592, null);
                            if (streamItem != null) {
                                arrayList.add(streamItem);
                            }
                            listIterator2 = listIterator;
                            str10 = str5;
                            str9 = str6;
                            m2229h0 = linkedHashMap;
                        }
                    }
                }
                str5 = str10;
                str6 = str9;
                linkedHashMap = m2229h0;
                streamItem = null;
                if (streamItem != null) {
                }
                listIterator2 = listIterator;
                str10 = str5;
                str9 = str6;
                m2229h0 = linkedHashMap;
            }
            str5 = str10;
            str6 = str9;
            linkedHashMap = m2229h0;
            streamItem = null;
            if (streamItem != null) {
            }
            listIterator2 = listIterator;
            str10 = str5;
            str9 = str6;
            m2229h0 = linkedHashMap;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj5 = arrayList.get(i10);
            i10++;
            String url = ((StreamItem) obj5).getUrl();
            Object obj6 = linkedHashMap2.get(url);
            if (obj6 == null) {
                obj6 = AbstractC5147m.m8453x(url, linkedHashMap2);
            }
            ((List) obj6).add(obj5);
        }
        Collection values = linkedHashMap2.values();
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(values, 10));
        int i11 = 0;
        for (Object obj7 : values) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            List list = (List) obj7;
            StreamItem streamItem2 = (StreamItem) AbstractC1147p.m2299K0(list);
            ArrayList arrayList3 = new ArrayList();
            Iterator it6 = list.iterator();
            while (it6.hasNext()) {
                String audio = ((StreamItem) it6.next()).getAudio();
                if (audio != null) {
                    arrayList3.add(audio);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList3);
            if (m2295G0.size() == 1) {
                str4 = (String) AbstractC1147p.m2321g1(m2295G0);
            } else {
                if (!m2295G0.isEmpty()) {
                    List list2 = m2295G0;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it7 = list2.iterator();
                        while (it7.hasNext()) {
                            if (!AbstractC3369d0.m6022e((String) it7.next())) {
                            }
                        }
                    }
                    str4 = "English";
                }
                str3 = null;
                copy = streamItem2.copy((r32 & 1) != 0 ? streamItem2.url : null, (r32 & 2) != 0 ? streamItem2.type : null, (r32 & 4) != 0 ? streamItem2.quality : null, (r32 & 8) != 0 ? streamItem2.audio : str3, (r32 & 16) != 0 ? streamItem2.referer : null, (r32 & 32) != 0 ? streamItem2.isActive : i11 != 0, (r32 & 64) != 0 ? streamItem2.width : null, (r32 & 128) != 0 ? streamItem2.height : null, (r32 & 256) != 0 ? streamItem2.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem2.headers : null, (r32 & 1024) != 0 ? streamItem2.avoidCronet : false, (r32 & 2048) != 0 ? streamItem2.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem2.clipEndMs : null, (r32 & 8192) != 0 ? streamItem2.verifiedFile : null);
                arrayList2.add(copy);
                i11 = i12;
            }
            str3 = str4;
            copy = streamItem2.copy((r32 & 1) != 0 ? streamItem2.url : null, (r32 & 2) != 0 ? streamItem2.type : null, (r32 & 4) != 0 ? streamItem2.quality : null, (r32 & 8) != 0 ? streamItem2.audio : str3, (r32 & 16) != 0 ? streamItem2.referer : null, (r32 & 32) != 0 ? streamItem2.isActive : i11 != 0, (r32 & 64) != 0 ? streamItem2.width : null, (r32 & 128) != 0 ? streamItem2.height : null, (r32 & 256) != 0 ? streamItem2.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem2.headers : null, (r32 & 1024) != 0 ? streamItem2.avoidCronet : false, (r32 & 2048) != 0 ? streamItem2.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem2.clipEndMs : null, (r32 & 8192) != 0 ? streamItem2.verifiedFile : null);
            arrayList2.add(copy);
            i11 = i12;
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.anilili.data.model.SubtitleItem] */
    /* renamed from: q */
    public static ArrayList m15379q(JSONObject jSONObject) {
        String str;
        Object obj;
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        C1326d m7859A = AbstractC4759u.m7859A();
        int i8 = 0;
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new JSONObject[]{jSONObject, jSONObject.optJSONObject("data")});
        int size = m2276j0.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = m2276j0.get(i9);
            i9++;
            JSONObject jSONObject2 = (JSONObject) obj2;
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("subtitles");
            if (optJSONArray2 != null) {
                m7859A.addAll(m15374k(optJSONArray2));
            }
            JSONArray optJSONArray3 = jSONObject2.optJSONArray("subtitle");
            if (optJSONArray3 != null) {
                m7859A.addAll(m15374k(optJSONArray3));
            }
            Iterator it = AbstractC1148q.m2345h0("streams", "sources").iterator();
            while (it.hasNext()) {
                JSONArray optJSONArray4 = jSONObject2.optJSONArray((String) it.next());
                if (optJSONArray4 != null) {
                    ArrayList m15374k = m15374k(optJSONArray4);
                    int size2 = m15374k.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj3 = m15374k.get(i10);
                        i10++;
                        JSONArray optJSONArray5 = ((JSONObject) obj3).optJSONArray("subtitles");
                        if (optJSONArray5 != null) {
                            m7859A.addAll(m15374k(optJSONArray5));
                        }
                    }
                }
            }
        }
        JSONObject optJSONObject2 = jSONObject.optJSONObject("data");
        if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("stream")) != null && (optJSONArray = optJSONObject.optJSONArray("captions")) != null) {
            m7859A.addAll(m15374k(optJSONArray));
        }
        C1326d m7898t = AbstractC4759u.m7898t(m7859A);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = m7898t.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            if (!c1325c.hasNext()) {
                break;
            }
            JSONObject jSONObject3 = (JSONObject) c1325c.next();
            Iterator it2 = AbstractC6904o.m12213z0(jSONObject3.optString("url"), jSONObject3.optString("file")).iterator();
            while (true) {
                str = null;
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (!AbstractC7049p.m12354c1((String) obj)) {
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                String str3 = m15371h(str2) ? str2 : null;
                if (str3 != null) {
                    Iterator it3 = AbstractC6904o.m12213z0(jSONObject3.optString("label"), jSONObject3.optString("language"), jSONObject3.optString("lang")).iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ?? next = it3.next();
                        if (!AbstractC7049p.m12354c1((String) next)) {
                            str = next;
                            break;
                        }
                    }
                    String str4 = str;
                    if (str4 == null) {
                        str4 = "Subtitle";
                    }
                    String str5 = str4;
                    String optString = jSONObject3.optString("lang");
                    if (AbstractC7049p.m12354c1(optString)) {
                        if (AbstractC7049p.m12340O0(str5, "English", true)) {
                            optString = "en";
                        } else if (AbstractC7049p.m12340O0(str5, "Spanish", true)) {
                            optString = "es";
                        } else if (AbstractC7049p.m12340O0(str5, "French", true)) {
                            optString = "fr";
                        } else if (AbstractC7049p.m12340O0(str5, "German", true)) {
                            optString = "de";
                        } else if (AbstractC7049p.m12340O0(str5, "Italian", true)) {
                            optString = "it";
                        } else if (AbstractC7049p.m12340O0(str5, "Portuguese", true)) {
                            optString = "pt";
                        } else {
                            optString = AbstractC7049p.m12332D1(3, str5).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(optString, "toLowerCase(...)");
                            if (AbstractC7049p.m12354c1(optString)) {
                                optString = "und";
                            }
                        }
                    }
                    str = new SubtitleItem(str3, str5, optString, AbstractC7056w.m12383A0(AbstractC7049p.m12376y1('?', str3, str3), ".srt", true) ? "application/x-subrip" : "text/vtt", (String) null, (Map) null, 48, (AbstractC5439f) null);
                }
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        while (i8 < size3) {
            Object obj4 = arrayList.get(i8);
            i8++;
            if (hashSet.add(((SubtitleItem) obj4).getUrl())) {
                arrayList2.add(obj4);
            }
        }
        return arrayList2;
    }

    /* renamed from: r */
    public static boolean m15380r(String str) {
        Set m2244W = AbstractC1130L.m2244W("embed", "iframe", "website", "html", "text/html", "application/xhtml+xml");
        String lowerCase = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', str, str)).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        return m2244W.contains(lowerCase);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15381l(C9263d5 c9263d5, C12470D c12470d, AbstractC3097c abstractC3097c) {
        C9152R5 c9152r5;
        int i8;
        C9144Q5 c9144q5;
        if (abstractC3097c instanceof C9152R5) {
            c9152r5 = (C9152R5) abstractC3097c;
            int i9 = c9152r5.f38482r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9152r5.f38482r = i9 - Integer.MIN_VALUE;
                Object obj = c9152r5.f38480p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9152r5.f38482r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9161S5 c9161s5 = new C9161S5(c9263d5, c12470d, null);
                    c9152r5.f38482r = 1;
                    obj = AbstractC7635F.m13218J(70000L, c9161s5, c9152r5);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                c9144q5 = (C9144Q5) obj;
                if (c9144q5 == null) {
                    return c9144q5;
                }
                throw new SocketTimeoutException("Hosted media is still preparing");
            }
        }
        c9152r5 = new C9152R5(this, abstractC3097c);
        Object obj2 = c9152r5.f38480p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9152r5.f38482r;
        if (i8 != 0) {
        }
        c9144q5 = (C9144Q5) obj2;
        if (c9144q5 == null) {
        }
    }
}
