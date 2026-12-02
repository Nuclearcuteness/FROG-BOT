package p125O4;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.UriPermission;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.anilili.playback.PlaybackService;
import com.google.android.gms.cast.CastDevice;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p003A2.C0031B0;
import p003A2.C0061c;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p026D.C0482E;
import p040E5.C0872H;
import p040E5.C0876d;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p049F5.C1094b;
import p049F5.C1096d;
import p049F5.C1100h;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1127I;
import p050F6.C1157z;
import p058G5.C1300c;
import p058G5.C1305h;
import p059G6.C1325c;
import p059G6.C1326d;
import p059G6.C1329g;
import p059G6.C1332j;
import p085J7.AbstractC1965l;
import p091K4.C1995A1;
import p100L4.EnumC2916l2;
import p100L4.EnumC2935s;
import p100L4.EnumC2953y;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p117N4.C3172c;
import p117N4.C3173d;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p134P5.AbstractC3556s;
import p140Q3.AbstractC3656a;
import p164T1.C4481k;
import p172U1.AbstractC4668T;
import p172U1.C4656H;
import p172U1.C4660K;
import p172U1.C4661L;
import p172U1.C4662M;
import p172U1.C4708q0;
import p172U1.C4710r0;
import p172U1.C4711s;
import p172U1.C4716u0;
import p172U1.C4718v0;
import p172U1.C4720w0;
import p172U1.C4722x0;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p225a2.C5885i;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p279g2.C7402D;
import p279g2.C7452o;
import p288h2.C7556q;
import p300i5.AbstractC7913L8;
import p300i5.AbstractC8276x5;
import p300i5.C8170n;
import p300i5.InterfaceC8180o;
import p301i6.AbstractC8318Q;
import p311j5.AbstractC8939a;
import p317k2.C8991t;
import p333m0.AbstractC10102f;
import p395t2.C10983f;
import p437y4.C12120B1;
import p437y4.C12130F;
import p437y4.C12133G;
import p437y4.C12221l1;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: O4.D2 */
/* loaded from: classes3.dex */
public abstract class AbstractC3265D2 {

    /* renamed from: a */
    public static final String[] f11785a = {"_id", "_display_name"};

    /* renamed from: b */
    public static final String[] f11786b = {"document_id", "_display_name"};

    /* renamed from: c */
    public static final byte[] f11787c = {-99, 42, -15, 71, -77, -114, 92, 112, -90, 25, -28, 59, -40, 98, 15, -59};

    /* renamed from: A */
    public static Uri m5770A(Context context, Uri uri, Uri uri2, String str) {
        Uri m5834z = m5834z(context, uri, uri2, str);
        if (m5834z != null) {
            return m5834z;
        }
        Uri createDocument = DocumentsContract.createDocument(context.getContentResolver(), uri2, "vnd.android.document/directory", str);
        if (createDocument != null) {
            return createDocument;
        }
        throw new IllegalStateException((str + " could not be created in the chosen folder.").toString());
    }

    /* renamed from: B */
    public static final boolean m5771B(List list, EnumC2935s enumC2935s) {
        AbstractC5444k.m9028h(list, "offered");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        Integer num = enumC2935s.f10607o;
        if (num != null) {
            int intValue = num.intValue();
            Integer m5823o = m5823o(list, enumC2935s);
            if (m5823o != null) {
                int intValue2 = m5823o.intValue();
                return intValue2 <= intValue && ((double) intValue2) >= ((double) intValue) * 0.85d;
            }
        }
        return true;
    }

    /* renamed from: C */
    public static final String m5772C(long j8) {
        return j8 >= 1073741824 ? String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(j8 / 1.073741824E9d)}, 1)) : j8 >= 1048576 ? String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j8 / 1048576.0d)}, 1)) : String.format(Locale.US, "%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(j8 / 1024.0d)}, 1));
    }

    /* renamed from: D */
    public static final String m5773D(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = (j8 + 999) / 1000;
        long j10 = 3600;
        long j11 = j9 / j10;
        long j12 = 60;
        long j13 = (j9 % j10) / j12;
        long j14 = j9 % j12;
        return j11 > 0 ? String.format(Locale.ROOT, "%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j13), Long.valueOf(j14)}, 3)) : String.format(Locale.ROOT, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
    }

    /* renamed from: E */
    public static final boolean m5774E(byte[] bArr) {
        return bArr.length >= 8 && Arrays.equals(AbstractC1145n.m2271e0(bArr, 0, 8), new byte[]{-119, 80, 78, 71, 13, 10, 26, 10});
    }

    /* renamed from: F */
    public static final boolean m5775F(Throwable th) {
        Iterator it = AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C3173d(13)), 8).iterator();
        while (it.hasNext()) {
            if (((Throwable) it.next()) instanceof LinkageError) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public static final boolean m5776G(Context context, C3420n1 c3420n1, String str, C3440r1 c3440r1) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        LinkedHashMap linkedHashMap = c3420n1.f12360e;
        String str2 = c3420n1.f12358c;
        String str3 = str;
        AbstractC5444k.m9028h(str3, "preferredPackage");
        try {
            Intent m5832x = m5832x(context, c3420n1, c3440r1 != null);
            if (AbstractC7049p.m12354c1(str3)) {
                str3 = null;
            }
            if (str3 == null || !AbstractC3448t1.m6240a(context, str3, m5832x)) {
                str3 = null;
            }
            if (str3 != null) {
                m5832x.setPackage(str3);
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            int size = linkedHashMap.size();
            int size2 = c3420n1.f12361f.size();
            long j8 = c3420n1.f12359d;
            if (str3 == null) {
                str3 = "chooser";
            }
            c3057n0.m5415e("External player handoff type=" + str2 + " headers=" + size + " subtitles=" + size2 + " resumeMs=" + j8 + " target=" + str3);
            if (c3440r1 == null || !AbstractC3425o1.m6108a(m5832x, c3440r1)) {
                context.startActivity(m5832x.addFlags(268435456));
            }
            m7903z = Boolean.TRUE;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            Toast.makeText(context, (m1988a instanceof ActivityNotFoundException ? AbstractC3656a.m6791P(EnumC3170a.f11390Q, new Object[0], null, m1988a, null, 10) : AbstractC3656a.m6789N(EnumC3170a.f11392R, new Object[0], "The other player refused the hand-off. The copy in your library is untouched.", m1988a, AbstractC1125G.m2226e0(new C0911j("streamType", str2), new C0911j("headers", Integer.valueOf(linkedHashMap.size()))))).m5556e(null), 1).show();
            m7903z = Boolean.FALSE;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e0, code lost:
    
        r0 = r0.m19742b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e4, code lost:
    
        r1 = p125O4.AbstractC3452u1.m6245d(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e8, code lost:
    
        r0.close();
        r9 = p125O4.AbstractC3452u1.m6242a(r9.getLanguage(), r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f3, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f6, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f7, code lost:
    
        r9 = move-exception;
     */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m5777H(Context context, SubtitleItem subtitleItem) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(subtitleItem, "subtitle");
        String obj = AbstractC7049p.m12333E1(subtitleItem.getUrl()).toString();
        Long l8 = null;
        if (obj.length() == 0) {
            return null;
        }
        if (AbstractC7056w.m12391I0(obj, "http://", true) || AbstractC7056w.m12391I0(obj, "https://", true)) {
            C12472F c12472f = new C12472F();
            c12472f.m19719i(obj);
            c12472f.m19714d();
            for (Map.Entry entry : m5781L(subtitleItem.getReferer(), "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36", subtitleItem.getHeaders(), 8).entrySet()) {
                c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
            }
            C12470D c12470d = AbstractC10102f.f43270b;
            if (c12470d == null) {
                AbstractC5444k.m9032l("httpClient");
                throw null;
            }
            C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
            try {
                if (!m2010f.m19739e()) {
                    throw new IOException("Subtitle HTTP " + m2010f.f52603p);
                }
                AbstractC12477K abstractC12477K = m2010f.f52606s;
                if (abstractC12477K != null) {
                    long mo2382e = abstractC12477K.mo2382e();
                    Long valueOf = Long.valueOf(mo2382e);
                    if (mo2382e >= 0) {
                        l8 = valueOf;
                    }
                }
                if (l8 != null && l8.longValue() > 8388608) {
                    throw new IOException("That subtitle file is larger than 8 MB.");
                }
                throw new IOException("The server returned an empty subtitle file.");
            } finally {
            }
        } else {
            InputStream openInputStream = context.getContentResolver().openInputStream(Uri.parse(obj));
            if (openInputStream == null) {
                throw new IOException("That subtitle file could not be opened.");
            }
            try {
                byte[] m6245d = AbstractC3452u1.m6245d(openInputStream);
                openInputStream.close();
                return AbstractC3452u1.m6242a(subtitleItem.getLanguage(), m6245d);
            } finally {
            }
        }
    }

    /* renamed from: I */
    public static ArrayList m5778I(ArrayList arrayList) {
        Uri uri;
        String uri2;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C4662M c4662m = (C4662M) obj;
            AbstractC5444k.m9028h(c4662m, "item");
            C4656H c4656h = c4662m.f18121b;
            if (c4656h != null && (uri = c4656h.f18070a) != null && (uri2 = uri.toString()) != null && AbstractC3313P2.m5886c(uri2)) {
                String str = c4662m.f18120a;
                AbstractC5444k.m9025e(str);
                if (!AbstractC7056w.m12391I0(str, "http://", false) && !AbstractC7056w.m12391I0(str, "https://", false)) {
                    str = null;
                }
                if (str != null) {
                    C1300c m7714a = c4662m.m7714a();
                    m7714a.m2686g(str);
                    c4662m = m7714a.m2680a();
                }
            }
            arrayList2.add(c4662m);
        }
        return arrayList2;
    }

    /* renamed from: J */
    public static final boolean m5779J(byte[] bArr, byte[] bArr2, int i8) {
        if (i8 >= 0 && bArr.length - i8 >= bArr2.length) {
            Iterable c6434f = new C6434f(0, bArr2.length - 1, 1);
            if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
                C6433e it = c6434f.iterator();
                while (it.f25940o) {
                    int mo2221a = it.mo2221a();
                    if (bArr[i8 + mo2221a] == bArr2[mo2221a]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: K */
    public static boolean m5780K(String str) {
        AbstractC5444k.m9028h(str, "provider");
        C12263z1 c12263z1 = C12263z1.f51811a;
        List m19483k = C12263z1.m19483k(str, Category.SUB);
        if ((m19483k instanceof Collection) && m19483k.isEmpty()) {
            return false;
        }
        Iterator it = m19483k.iterator();
        while (it.hasNext()) {
            if (((SourceVariant) it.next()) != SourceVariant.SOFT_SUB) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: L */
    public static Map m5781L(String str, String str2, Map map, int i8) {
        Object m7903z;
        String str3;
        if ((i8 & 4) != 0) {
            map = C1119A.f3913m;
        }
        AbstractC5444k.m9028h(str2, "userAgent");
        AbstractC5444k.m9028h(map, "extraHeaders");
        if (str != null) {
            if (AbstractC7049p.m12354c1(str)) {
                str = null;
            }
            if (str != null) {
                try {
                    m7903z = new URI(str);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                URI uri = (URI) m7903z;
                String m8428G = ((uri != null ? uri.getScheme() : null) == null || uri.getHost() == null) ? str : AbstractC5147m.m8428G(uri.getScheme(), "://", uri.getHost());
                C1329g c1329g = new C1329g();
                c1329g.put("Referer", str);
                c1329g.put("Origin", m8428G);
                String host = uri != null ? uri.getHost() : null;
                if (host == null) {
                    host = "";
                }
                if (AbstractC7056w.m12383A0(host, "flixcloud.cc", true)) {
                    C7045l m12323b = AbstractC8939a.m14907a("(?:Chrome|Chromium)/(\\d+)").m12323b(str2, 0);
                    if (m12323b == null || (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                        str3 = "137";
                    }
                    c1329g.put("Accept", "*/*");
                    c1329g.put("Accept-Language", "en-US,en;q=0.9");
                    c1329g.put("Sec-CH-UA", AbstractC5147m.m8445p("\"Not;A=Brand\";v=\"8\", \"Chromium\";v=\"", str3, "\", \"Android WebView\";v=\"", str3, "\""));
                    c1329g.put("Sec-CH-UA-Mobile", "?1");
                    c1329g.put("Sec-CH-UA-Platform", "\"Android\"");
                    c1329g.put("Sec-Fetch-Dest", "empty");
                    c1329g.put("Sec-Fetch-Mode", "cors");
                    c1329g.put("Sec-Fetch-Site", "same-site");
                    c1329g.put("X-Requested-With", "com.miruronative");
                }
                c1329g.putAll(map);
                return c1329g.m2804c();
            }
        }
        return map;
    }

    /* renamed from: M */
    public static final InterfaceC3294L m5782M(String str) {
        String str2;
        String obj = str != null ? AbstractC7049p.m12333E1(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        int length = obj.length();
        C3290K c3290k = C3290K.f11839a;
        if (length != 0 && !obj.equals("primary")) {
            if (AbstractC7056w.m12391I0(obj, "volume:", false)) {
                String m12363l1 = AbstractC7049p.m12363l1(obj, "volume:");
                str2 = AbstractC7049p.m12354c1(m12363l1) ? null : m12363l1;
                if (str2 != null) {
                    return new C3286J(str2);
                }
            } else if (AbstractC7056w.m12391I0(obj, "tree:", false)) {
                String m12363l12 = AbstractC7049p.m12363l1(obj, "tree:");
                str2 = AbstractC7049p.m12354c1(m12363l12) ? null : m12363l12;
                if (str2 != null) {
                    return new C3282I(str2);
                }
            } else if (AbstractC7056w.m12391I0(obj, "dir:", false)) {
                String m12363l13 = AbstractC7049p.m12363l1(obj, "dir:");
                str2 = AbstractC7049p.m12354c1(m12363l13) ? null : m12363l13;
                if (str2 != null) {
                    return new C3278H(str2);
                }
            }
        }
        return c3290k;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long m5783N(String str) {
        List m12369r1;
        int size;
        String substring;
        long longValue;
        Long m12395M0;
        long j8;
        AbstractC5444k.m9028h(str, "raw");
        String m12389G0 = AbstractC7056w.m12389G0(AbstractC7049p.m12333E1(str).toString(), ',', '.');
        if (m12389G0.length() == 0 || 2 > (size = (m12369r1 = AbstractC7049p.m12369r1(m12389G0, new char[]{':'}, 0, 6)).size()) || size >= 4) {
            return null;
        }
        String str2 = (String) AbstractC1147p.m2307S0(m12369r1);
        int m12351Z0 = AbstractC7049p.m12351Z0(str2, '.', 0, 6);
        if (m12351Z0 < 0) {
            substring = str2;
        } else {
            substring = str2.substring(0, m12351Z0);
            AbstractC5444k.m9027g(substring, "substring(...)");
        }
        Long m12395M02 = AbstractC7056w.m12395M0(substring);
        if (m12395M02 == null) {
            return null;
        }
        long longValue2 = m12395M02.longValue();
        if (m12351Z0 >= 0) {
            String substring2 = str2.substring(m12351Z0 + 1);
            AbstractC5444k.m9027g(substring2, "substring(...)");
            int length = substring2.length();
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if (!Character.isDigit(substring2.charAt(i8))) {
                    substring2 = substring2.substring(0, i8);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    break;
                }
                i8++;
            }
            if (substring2.length() != 0) {
                Long m12395M03 = AbstractC7056w.m12395M0(AbstractC7049p.m12360i1(AbstractC7049p.m12332D1(3, substring2)));
                if (m12395M03 == null) {
                    return null;
                }
                longValue = m12395M03.longValue();
                m12395M0 = AbstractC7056w.m12395M0(AbstractC7049p.m12333E1((String) m12369r1.get(m12369r1.size() - 2)).toString());
                if (m12395M0 != null) {
                    return null;
                }
                long longValue3 = m12395M0.longValue();
                if (m12369r1.size() == 3) {
                    Long m12395M04 = AbstractC7056w.m12395M0(AbstractC7049p.m12333E1((String) m12369r1.get(0)).toString());
                    if (m12395M04 == null) {
                        return null;
                    }
                    j8 = m12395M04.longValue();
                } else {
                    j8 = 0;
                }
                if (longValue3 < 0 || longValue2 < 0 || j8 < 0) {
                    return null;
                }
                return Long.valueOf((((longValue3 * 60) + (j8 * 3600) + longValue2) * 1000) + longValue);
            }
        }
        longValue = 0;
        m12395M0 = AbstractC7056w.m12395M0(AbstractC7049p.m12333E1((String) m12369r1.get(m12369r1.size() - 2)).toString());
        if (m12395M0 != null) {
        }
    }

    /* renamed from: O */
    public static final StreamItem m5784O(ArrayList arrayList, EnumC2935s enumC2935s) {
        Object next;
        Object next2;
        Object next3;
        StreamItem streamItem;
        Integer num = enumC2935s.f10607o;
        if (num != null) {
            int intValue = num.intValue();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                if (((Number) ((C0911j) obj).f3269n).intValue() <= intValue) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    int intValue2 = ((Number) ((C0911j) next2).f3269n).intValue();
                    do {
                        Object next4 = it.next();
                        int intValue3 = ((Number) ((C0911j) next4).f3269n).intValue();
                        if (intValue2 < intValue3) {
                            next2 = next4;
                            intValue2 = intValue3;
                        }
                    } while (it.hasNext());
                }
            } else {
                next2 = null;
            }
            C0911j c0911j = (C0911j) next2;
            if (c0911j != null && (streamItem = (StreamItem) c0911j.f3268m) != null) {
                return streamItem;
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                next3 = it2.next();
                if (it2.hasNext()) {
                    int intValue4 = ((Number) ((C0911j) next3).f3269n).intValue();
                    do {
                        Object next5 = it2.next();
                        int intValue5 = ((Number) ((C0911j) next5).f3269n).intValue();
                        if (intValue4 > intValue5) {
                            next3 = next5;
                            intValue4 = intValue5;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next3 = null;
            }
            C0911j c0911j2 = (C0911j) next3;
            if (c0911j2 != null) {
                return (StreamItem) c0911j2.f3268m;
            }
        } else {
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    int intValue6 = ((Number) ((C0911j) next).f3269n).intValue();
                    do {
                        Object next6 = it3.next();
                        int intValue7 = ((Number) ((C0911j) next6).f3269n).intValue();
                        if (intValue6 < intValue7) {
                            next = next6;
                            intValue6 = intValue7;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            C0911j c0911j3 = (C0911j) next;
            if (c0911j3 != null) {
                return (StreamItem) c0911j3.f3268m;
            }
        }
        return null;
    }

    /* renamed from: P */
    public static EnumC3298M m5785P(Context context, Uri uri) {
        Object m7903z;
        String str;
        if (uri == null) {
            return EnumC3298M.f11849m;
        }
        if (AbstractC5444k.m9023c(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            return m5821m0(path) == null ? EnumC3298M.f11849m : EnumC3298M.f11850n;
        }
        try {
            m7903z = Boolean.valueOf(DocumentsContract.isDocumentUri(context, uri));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Object obj = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj;
        }
        if (((Boolean) m7903z).booleanValue()) {
            return EnumC3298M.f11851o;
        }
        List<String> pathSegments = uri.getPathSegments();
        AbstractC5444k.m9027g(pathSegments, "getPathSegments(...)");
        String str2 = (String) AbstractC1147p.m2301M0(pathSegments);
        if (str2 != null) {
            str = str2.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(str, "toLowerCase(...)");
        } else {
            str = null;
        }
        return (str == null || str.equals("external") || str.equals("external_primary")) ? EnumC3298M.f11849m : EnumC3298M.f11850n;
    }

    /* renamed from: Q */
    public static final C3376e2 m5786Q(EnumC2953y enumC2953y, boolean z8, boolean z9, int i8, boolean z10, boolean z11) {
        C3376e2 c3376e2;
        AbstractC5444k.m9028h(enumC2953y, "size");
        int m6301E = AbstractC3487a.m6301E(i8 / 4, 16, 192) * 1048576;
        int ordinal = enumC2953y.ordinal();
        if (ordinal == 0) {
            c3376e2 = (z8 || z9 || i8 <= 256) ? z10 ? new C3376e2(30000, 90000, 500, 3000, Integer.valueOf(m6301E)) : new C3376e2(10000, 30000, 3000) : new C3376e2(50000, 50000, 2000);
        } else if (ordinal == 1) {
            c3376e2 = new C3376e2(5000, 15000, 1000, 2000, Integer.valueOf(m6301E));
        } else if (ordinal == 2) {
            c3376e2 = new C3376e2(15000, 40000, 2000, 4000, Integer.valueOf(m6301E));
        } else if (ordinal == 3) {
            c3376e2 = new C3376e2(30000, 90000, 2500, 6000, Integer.valueOf(m6301E));
        } else {
            if (ordinal != 4) {
                throw new C0907f();
            }
            c3376e2 = new C3376e2(60000, 240000, 3000, 10000, Integer.valueOf(m6301E));
        }
        if (z11 && z10 && enumC2953y == EnumC2953y.f10670q) {
            return new C3376e2(c3376e2.f12192a, c3376e2.f12193b, 4500, 7000, c3376e2.f12196e);
        }
        return c3376e2;
    }

    /* renamed from: S */
    public static final C1329g m5788S(String str, String str2, Map map, boolean z8) {
        Object obj;
        String str3;
        AbstractC5444k.m9028h(str2, "userAgent");
        AbstractC5444k.m9028h(map, "extraHeaders");
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "User-Agent", true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null && (str3 = (String) entry.getValue()) != null) {
            str2 = str3;
        }
        Map m5781L = m5781L(str, str2, map, 8);
        C1329g c1329g = new C1329g();
        c1329g.put("User-Agent", str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry2 : m5781L.entrySet()) {
            String str4 = (String) entry2.getKey();
            if (!AbstractC7056w.m12384B0(str4, "User-Agent", true) && (!z8 || (!AbstractC7056w.m12384B0(str4, "Cache-Control", true) && !AbstractC7056w.m12384B0(str4, "Pragma", true)))) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            c1329g.put((String) entry3.getKey(), (String) entry3.getValue());
        }
        if (z8) {
            c1329g.put("Cache-Control", "no-cache, no-store");
            c1329g.put("Pragma", "no-cache");
        }
        return c1329g.m2804c();
    }

    /* renamed from: T */
    public static final int m5789T(int i8, byte[] bArr) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    /* renamed from: U */
    public static C3469y2 m5790U(Context context, File file, File file2, String str, String str2) {
        Object m7903z;
        if (!file2.isDirectory() && !file2.mkdirs()) {
            throw new IllegalStateException(AbstractC5147m.m8442m(file2.getName(), " could not be created.").toString());
        }
        File file3 = new File(file2, str);
        if (file3.exists()) {
            throw new IllegalStateException((str + " already exists in " + file2.getName() + ".").toString());
        }
        File file4 = new File(file2, AbstractC5147m.m8443n(".", str, ".part"));
        if (file4.exists() && !file4.delete()) {
            throw new IllegalStateException("An old partial export could not be removed.");
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file4);
                try {
                    AbstractC5852a.m9683v(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!file4.renameTo(file3)) {
            throw new IllegalStateException("The completed file could not be published.");
        }
        m7903z = C0900B.f3255a;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            file4.delete();
            throw m1988a;
        }
        MediaScannerConnection.scanFile(context, new String[]{file3.getAbsolutePath()}, new String[]{str2}, null);
        Uri fromFile = Uri.fromFile(file3);
        AbstractC5444k.m9027g(fromFile, "fromFile(...)");
        return new C3469y2(fromFile, str);
    }

    /* renamed from: V */
    public static C3469y2 m5791V(Context context, File file, InterfaceC3294L interfaceC3294L, String str, String str2, String str3) {
        Uri uri;
        Object m7903z;
        OutputStream openOutputStream;
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", str3);
        C3467y0 c3467y0 = C3467y0.f12539a;
        contentValues.put("relative_path", C3467y0.m6260h(str));
        contentValues.put("is_pending", (Integer) 1);
        if (interfaceC3294L instanceof C3286J) {
            uri = MediaStore.Downloads.getContentUri(((C3286J) interfaceC3294L).f11832a);
            AbstractC5444k.m9027g(uri, "getContentUri(...)");
        } else {
            uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            AbstractC5444k.m9027g(uri, "EXTERNAL_CONTENT_URI");
        }
        Uri insert = contentResolver.insert(uri, contentValues);
        if (insert == null) {
            throw new IllegalStateException("The download folder rejected the file");
        }
        try {
            openOutputStream = contentResolver.openOutputStream(insert);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (openOutputStream == null) {
            throw new IllegalStateException("The download folder could not be opened for writing");
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                long m9683v = AbstractC5852a.m9683v(fileInputStream, openOutputStream);
                fileInputStream.close();
                openOutputStream.close();
                m7903z = Long.valueOf(m9683v);
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    contentResolver.delete(insert, null, null);
                    throw m1988a;
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("is_pending", (Integer) 0);
                contentResolver.update(insert, contentValues2, null, null);
                String m5825q = m5825q(context, insert, f11785a);
                if (m5825q != null) {
                    str2 = m5825q;
                }
                return new C3469y2(insert, str2);
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: W */
    public static Boolean m5792W(Context context, Uri uri, String[] strArr) {
        Object m7903z;
        try {
            Cursor query = context.getContentResolver().query(uri, strArr, null, null, null);
            boolean z8 = false;
            if (query != null) {
                try {
                    boolean moveToFirst = query.moveToFirst();
                    query.close();
                    if (moveToFirst) {
                        z8 = true;
                    }
                } finally {
                }
            }
            m7903z = Boolean.valueOf(z8);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (C0914m.m1988a(m7903z) == null) {
            return (Boolean) m7903z;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [E6.l] */
    /* renamed from: X */
    public static final long m5793X(String str, long j8, int i8) {
        String obj;
        Long l8;
        if (str != null && (obj = AbstractC7049p.m12333E1(str).toString()) != null) {
            Long m12395M0 = AbstractC7056w.m12395M0(obj);
            if (m12395M0 != null) {
                r1 = Long.valueOf(m12395M0.longValue() * 1000);
            } else {
                try {
                    Date parse = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", Locale.US).parse(obj);
                    AbstractC5444k.m9025e(parse);
                    l8 = Long.valueOf(parse.getTime() - j8);
                } catch (Throwable th) {
                    l8 = AbstractC4759u.m7903z(th);
                }
                r1 = l8 instanceof C0913l ? null : l8;
            }
        }
        return AbstractC3487a.m6303G(r1 != null ? r1.longValue() : 5000 << AbstractC3487a.m6301E(i8, 0, 10), 1000L, 120000L);
    }

    /* renamed from: Y */
    public static final ArrayList m5794Y(StreamItem streamItem, List list) {
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(streamItem), list);
        ArrayList arrayList = new ArrayList();
        int size = m2317c1.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2317c1.get(i9);
            i9++;
            StreamItem streamItem2 = (StreamItem) obj;
            if (!streamItem.isHls() || streamItem2.isHls()) {
                arrayList.add(obj);
            }
        }
        C3467y0 c3467y0 = C3467y0.f12539a;
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (C3467y0.m6258f((StreamItem) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayList2.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList2.get(i11);
            i11++;
            StreamItem streamItem3 = (StreamItem) obj3;
            if (streamItem.getAudio() == null || streamItem3.getAudio() == null || AbstractC5444k.m9023c(streamItem3.getAudio(), streamItem.getAudio())) {
                arrayList3.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj4 = arrayList3.get(i12);
            i12++;
            if (hashSet.add(((StreamItem) obj4).getUrl())) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList4.size();
        while (i8 < size5) {
            Object obj5 = arrayList4.get(i8);
            i8++;
            StreamItem streamItem4 = (StreamItem) obj5;
            Integer height = streamItem4.getHeight();
            if (height == null) {
                height = AbstractC8276x5.m13817Y(streamItem4.getQuality());
            }
            C0911j c0911j = height != null ? new C0911j(streamItem4, Integer.valueOf(height.intValue())) : null;
            if (c0911j != null) {
                arrayList5.add(c0911j);
            }
        }
        return arrayList5;
    }

    /* renamed from: Z */
    public static final List m5795Z(String str, String str2) {
        return !AbstractC7056w.m12391I0(str, "#EXTM3U", false) ? C1157z.f3959m : AbstractC6904o.m12199B0(AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC7049p.m12358g1(str), C3445s2.f12441u), new C3173d(22)), new C1995A1(str2, 9)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r3 == null) goto L18;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m5796a(C1096d c1096d) {
        Object m7903z;
        String str;
        Object m7903z2;
        C0876d c0876d;
        String str2;
        try {
            c1096d.getClass();
            AbstractC3556s.m6541b();
            m7903z = c1096d.f3897k;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        CastDevice castDevice = (CastDevice) m7903z;
        String str3 = "unknown";
        if (castDevice != null && (str = castDevice.f26628q) != null) {
            if (AbstractC7049p.m12354c1(str)) {
                str = null;
            }
        }
        str = "unknown";
        if (castDevice != null && (str2 = castDevice.f26629r) != null) {
            if (AbstractC7049p.m12354c1(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                str3 = str2;
            }
        }
        try {
            c1096d.getClass();
            AbstractC3556s.m6541b();
            C0872H c0872h = c1096d.f3895i;
            if (c0872h == null || !c0872h.m1960j()) {
                c0876d = null;
            } else {
                c0872h.m1957g();
                c0876d = c0872h.f3093s;
            }
            m7903z2 = c0876d != null ? c0876d.f3127m : null;
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        String str4 = (String) (m7903z2 instanceof C0913l ? null : m7903z2);
        if (str4 == null) {
            str4 = "none";
        }
        return str + "/" + str3 + " app=" + str4;
    }

    /* renamed from: a0 */
    public static final StreamItem m5797a0(StreamItem streamItem, List list, EnumC2935s enumC2935s) {
        StreamItem m5784O;
        StreamItem m5784O2;
        AbstractC5444k.m9028h(streamItem, "current");
        AbstractC5444k.m9028h(list, "available");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        if (streamItem.isHls()) {
            ArrayList m5794Y = m5794Y(streamItem, list);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            int size = m5794Y.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = m5794Y.get(i8);
                i8++;
                if (hashSet.add(Integer.valueOf(((Number) ((C0911j) obj).f3269n).intValue()))) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() >= 2 && (m5784O2 = m5784O(m5794Y, enumC2935s)) != null) {
                return m5784O2;
            }
        } else {
            ArrayList m5794Y2 = m5794Y(streamItem, list);
            if (!m5794Y2.isEmpty() && (m5784O = m5784O(m5794Y2, enumC2935s)) != null) {
                return m5784O;
            }
        }
        return streamItem;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: b */
    public static final boolean m5798b(File file) {
        Object m7903z;
        ByteBuffer byteBuffer;
        try {
            MediaExtractor mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(file.getAbsolutePath());
                boolean z8 = false;
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, mediaExtractor.getTrackCount());
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    arrayList.add(mediaExtractor.getTrackFormat(it.mo2221a()));
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i8);
                        i8++;
                        MediaFormat mediaFormat = (MediaFormat) obj;
                        String string = mediaFormat.getString("mime");
                        if (string != null && AbstractC7056w.m12391I0(string, "video/", false) && mediaFormat.getInteger("width") > 0 && mediaFormat.getInteger("height") > 0 && (byteBuffer = mediaFormat.getByteBuffer("csd-0")) != null && byteBuffer.hasRemaining()) {
                            z8 = true;
                            break;
                        }
                    }
                }
                mediaExtractor.release();
                m7903z = Boolean.valueOf(z8);
            } catch (Throwable th) {
                mediaExtractor.release();
                throw th;
            }
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj2;
        }
        return ((Boolean) m7903z).booleanValue();
    }

    /* renamed from: b0 */
    public static final boolean m5799b0(int i8, boolean z8, boolean z9) {
        return z8 && i8 == 1 && z9;
    }

    /* renamed from: c */
    public static final C1305h m5800c(C1096d c1096d) {
        Object m7903z;
        try {
            c1096d.getClass();
            AbstractC3556s.m6541b();
            m7903z = c1096d.f3896j;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (C1305h) m7903z;
    }

    /* renamed from: c0 */
    public static final boolean m5801c0(int i8, Throwable th) {
        if (m5775F(th)) {
            return false;
        }
        C3172c m4112f = AbstractC1965l.m4112f(th);
        return (m4112f != null ? m4112f.f11449a : null) != EnumC3170a.f11421n0 && i8 < 3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x014e, code lost:
    
        if (r2 == false) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0105 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.anilili.data.model.Category, com.anilili.data.model.EpisodeItem, com.anilili.data.model.EpisodesResult, com.anilili.data.model.SourceVariant, java.lang.String, java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f8 -> B:17:0x00ff). Please report as a decompilation issue!!! */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m5802d(Context context, int i8, EpisodeItem episodeItem, EpisodesResult episodesResult, Category category, SourceVariant sourceVariant, String str, Set set, boolean z8, AbstractC3097c abstractC3097c) {
        C3341X c3341x;
        int i9;
        EpisodesResult episodesResult2;
        Set set2;
        int i10;
        SourceVariant sourceVariant2;
        String str2;
        Set set3;
        Category category2;
        C3341X c3341x2;
        Set set4;
        Context context2;
        boolean z9;
        EpisodeItem episodeItem2;
        C12221l1 c12221l1;
        boolean z10;
        C12130F c12130f;
        boolean z11;
        if (abstractC3097c instanceof C3341X) {
            c3341x = (C3341X) abstractC3097c;
            int i11 = c3341x.f12015A;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3341x.f12015A = i11 - Integer.MIN_VALUE;
                Object obj = c3341x.f12026z;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c3341x.f12015A;
                int i12 = 1;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    AbstractC5444k.m9028h(category, "category");
                    boolean z12 = z8 && category == Category.SUB;
                    if (z12) {
                        episodesResult2 = episodesResult;
                        AbstractC5444k.m9028h(episodesResult2, "catalog");
                        List<String> providerNames = episodesResult2.getProviderNames();
                        set2 = new LinkedHashSet();
                        Iterator<T> it = providerNames.iterator();
                        while (it.hasNext()) {
                            set2.add(new C12120B1((String) it.next(), SourceVariant.SOFT_SUB));
                        }
                    } else {
                        episodesResult2 = episodesResult;
                        set2 = C1120B.f3914m;
                    }
                    i10 = i8;
                    sourceVariant2 = sourceVariant;
                    str2 = str;
                    set3 = set;
                    category2 = category;
                    c3341x2 = c3341x;
                    set4 = set2;
                    context2 = context;
                    z9 = z12;
                    episodeItem2 = episodeItem;
                    c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 != null) {
                    }
                } else {
                    if (i9 != 1) {
                        if (i9 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c12130f = (C12130F) c3341x.f12016p;
                        AbstractC4759u.m7881Y(obj);
                        return new C0911j(c12130f.f51170b, (List) obj);
                    }
                    boolean z13 = c3341x.f12025y;
                    int i13 = c3341x.f12024x;
                    Set set5 = c3341x.f12023w;
                    Set set6 = c3341x.f12022v;
                    String str3 = c3341x.f12021u;
                    SourceVariant sourceVariant3 = c3341x.f12020t;
                    Category category3 = c3341x.f12019s;
                    EpisodesResult episodesResult3 = c3341x.f12018r;
                    EpisodeItem episodeItem3 = c3341x.f12017q;
                    Context context3 = (Context) c3341x.f12016p;
                    AbstractC4759u.m7881Y(obj);
                    set4 = set5;
                    set3 = set6;
                    Serializable serializable = null;
                    i10 = i13;
                    c3341x2 = c3341x;
                    z9 = z13;
                    context2 = context3;
                    episodesResult2 = episodesResult3;
                    category2 = category3;
                    str2 = str3;
                    C12130F c12130f2 = ((C12133G) obj).f51187a;
                    if (c12130f2 == null) {
                        String str4 = c12130f2.f51170b;
                        SourcesResult sourcesResult = c12130f2.f51169a;
                        StreamItem m5826r = m5826r(sourcesResult, str4);
                        if (m5826r != null) {
                            C12263z1 c12263z1 = C12263z1.f51811a;
                            if (C12263z1.m19484l(str4)) {
                                if (z9) {
                                    List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
                                    z10 = z9;
                                    SourceVariant sourceVariant4 = c12130f2.f51171c;
                                    AbstractC5444k.m9028h(sourceVariant4, "variant");
                                    AbstractC5444k.m9028h(subtitles, "subtitles");
                                    int i14 = AbstractC3264D1.f11784a[sourceVariant4.ordinal()];
                                    if (i14 == 1) {
                                        z11 = true;
                                    } else if (i14 == 2 || i14 == 3) {
                                        z11 = false;
                                    } else {
                                        if (i14 != 4) {
                                            throw new C0907f();
                                        }
                                        z11 = subtitles.isEmpty();
                                    }
                                }
                                C3333V c3333v = C3333V.f11981a;
                                List<StreamItem> streams = sourcesResult.getStreams();
                                c3341x2.f12016p = c12130f2;
                                ?? r62 = serializable;
                                c3341x2.f12017q = r62;
                                c3341x2.f12018r = r62;
                                c3341x2.f12019s = r62;
                                c3341x2.f12020t = r62;
                                c3341x2.f12021u = r62;
                                c3341x2.f12022v = r62;
                                c3341x2.f12023w = r62;
                                c3341x2.f12015A = 2;
                                Object m5903c = c3333v.m5903c(context2, m5826r, streams, c3341x2);
                                if (m5903c != enumC2975a) {
                                    obj = m5903c;
                                    c12130f = c12130f2;
                                    return new C0911j(c12130f.f51170b, (List) obj);
                                }
                                return enumC2975a;
                            }
                        }
                        z10 = z9;
                        set3.add(str4);
                        z9 = z10;
                        episodeItem2 = episodeItem3;
                        i12 = 1;
                        sourceVariant2 = sourceVariant3;
                        c12221l1 = AbstractC10102f.f43269a;
                        if (c12221l1 != null) {
                            AbstractC5444k.m9032l("repository");
                            throw null;
                        }
                        double number = episodeItem2.getNumber();
                        c3341x2.f12016p = context2;
                        c3341x2.f12017q = episodeItem2;
                        c3341x2.f12018r = episodesResult2;
                        c3341x2.f12019s = category2;
                        c3341x2.f12020t = sourceVariant2;
                        c3341x2.f12021u = str2;
                        serializable = null;
                        c3341x2.f12022v = set3;
                        c3341x2.f12023w = set4;
                        c3341x2.f12024x = i10;
                        c3341x2.f12025y = z9;
                        c3341x2.f12015A = i12;
                        C3341X c3341x3 = c3341x2;
                        EpisodesResult episodesResult4 = episodesResult2;
                        Object m19390P = C12221l1.m19390P(c12221l1, i10, number, str2, category2, sourceVariant2, episodesResult4, set3, set4, 0, false, null, c3341x3, 7424);
                        if (m19390P != enumC2975a) {
                            sourceVariant3 = sourceVariant2;
                            episodesResult2 = episodesResult4;
                            episodeItem3 = episodeItem2;
                            obj = m19390P;
                            c3341x2 = c3341x3;
                            C12130F c12130f22 = ((C12133G) obj).f51187a;
                            if (c12130f22 == null) {
                                return serializable;
                            }
                        }
                        return enumC2975a;
                    }
                }
            }
        }
        c3341x = new C3341X(abstractC3097c);
        Object obj2 = c3341x.f12026z;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c3341x.f12015A;
        int i122 = 1;
        if (i9 != 0) {
        }
    }

    /* renamed from: d0 */
    public static final String m5803d0(String str) {
        return AbstractC7049p.m12333E1(AbstractC8939a.m14907a("\\s+").m12327g(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC8939a.m14907a("<[^>]*>").m12327g(AbstractC8939a.m14907a("\\{[^}]*\\}").m12327g(str, ""), ""), "\\N", " ", true), "\\n", " ", true), " ")).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* renamed from: e */
    public static final int m5804e(C10983f c10983f, C4718v0 c4718v0) {
        ?? r14;
        AbstractC5444k.m9028h(c10983f, "helper");
        int m17946e = c10983f.m17946e();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < m17946e) {
            AbstractC8318Q abstractC8318Q = c10983f.m17947f(i9).f18708a;
            AbstractC5444k.m9027g(abstractC8318Q, "getGroups(...)");
            ArrayList arrayList = new ArrayList();
            int size = abstractC8318Q.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = abstractC8318Q.get(i11);
                i11++;
                if (((C4720w0) obj).f18698b.f18451c == 3) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList.get(i12);
                i12++;
                C4720w0 c4720w0 = (C4720w0) obj2;
                C6434f m6345m0 = AbstractC3487a.m6345m0(i8, c4720w0.f18697a);
                ArrayList arrayList3 = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (true) {
                    r14 = 1;
                    if (!it.f25940o) {
                        break;
                    }
                    Object next = it.next();
                    if (c4720w0.m7821d(((Number) next).intValue(), true)) {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
                int size3 = arrayList3.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj3 = arrayList3.get(i13);
                    i13++;
                    int intValue = ((Number) obj3).intValue();
                    C4716u0 mo1404a = c4718v0.mo1404a();
                    mo1404a.mo1403p(2, r14);
                    mo1404a.mo1403p(r14, r14);
                    mo1404a.mo1403p(3, false);
                    mo1404a.mo1398k(new C4710r0(c4720w0.f18698b, intValue));
                    arrayList4.add(mo1404a.mo1391b());
                    m17946e = m17946e;
                    r14 = 1;
                }
                AbstractC1154w.m2361v0(arrayList2, arrayList4);
                i8 = 0;
            }
            int i14 = m17946e;
            int size4 = arrayList2.size();
            int i15 = 0;
            while (i15 < size4) {
                Object obj4 = arrayList2.get(i15);
                i15++;
                C4718v0 c4718v02 = (C4718v0) obj4;
                try {
                    c10983f.m17944c();
                    c10983f.m17943b(i9, c4718v02);
                    i10++;
                } catch (C7452o e3) {
                    throw new IllegalStateException(e3);
                }
            }
            i9++;
            m17946e = i14;
            i8 = 0;
        }
        return i10;
    }

    /* renamed from: e0 */
    public static final byte[] m5805e0(byte[] bArr) {
        return (bArr.length > 4 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 1) ? AbstractC1145n.m2271e0(bArr, 4, bArr.length) : (bArr.length > 3 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 1) ? AbstractC1145n.m2271e0(bArr, 3, bArr.length) : bArr;
    }

    /* renamed from: f */
    public static boolean m5806f(Category category, boolean z8) {
        AbstractC5444k.m9028h(category, "category");
        return z8 && category == Category.SUB;
    }

    /* renamed from: f0 */
    public static final List m5807f0(C3389h0 c3389h0, C3414m0 c3414m0, String str) {
        AbstractC5444k.m9028h(str, "userAgent");
        Map map = c3389h0.f12244m;
        Map map2 = c3414m0.f12327f;
        LinkedHashMap m2229h0 = AbstractC1125G.m2229h0(map, map2);
        String str2 = c3414m0.f12326e;
        if (str2 == null) {
            str2 = c3389h0.f12243l;
        }
        Map m2230i0 = AbstractC1125G.m2230i0(m5781L(str2, str, m2229h0, 8), new C0911j("User-Agent", str));
        C1329g c1329g = new C1329g();
        c1329g.put("User-Agent", str);
        c1329g.putAll(map2);
        return AbstractC1147p.m2295G0(AbstractC1148q.m2345h0(m2230i0, c1329g.m2804c()));
    }

    /* renamed from: g */
    public static void m5808g(C7402D c7402d) {
        AbstractC5444k.m9028h(c7402d, "player");
        c7402d.m12789Z0(new C7556q(new C0061c(16)));
        c7402d.m12789Z0(new C3381f2());
        C3057n0.m5402f(C3057n0.f11008a, "playback", "analytics.attached", null, 12);
    }

    /* renamed from: g0 */
    public static String m5809g0(File file, String str) {
        int i8 = 1;
        while (i8 <= 999) {
            String m8428G = AbstractC5147m.m8428G(str, i8 == 1 ? "" : AbstractC0203L.m513n(" (", i8, ")"), ".mp4");
            if (!new File(file, m8428G).exists()) {
                return m8428G;
            }
            i8++;
        }
        return str + "-" + System.currentTimeMillis() + ".mp4";
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c5  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m5810h(ArrayList arrayList, String str, boolean z8) {
        Uri uri;
        String uri2;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C4662M c4662m = (C4662M) obj;
            C4656H c4656h = c4662m.f18121b;
            if (c4656h != null && (uri = c4656h.f18070a) != null && (uri2 = uri.toString()) != null) {
                String str3 = c4662m.f18120a;
                AbstractC5444k.m9025e(str3);
                if (AbstractC7049p.m12354c1(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = uri2;
                }
                C4656H c4656h2 = c4662m.f18121b;
                Iterable<C4661L> iterable = c4656h2 != null ? c4656h2.f18076g : null;
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                if (str != null) {
                    String str4 = (AbstractC7049p.m12354c1(str) || !z8) ? null : str;
                    if (str4 != null) {
                        str2 = AbstractC3313P2.m5884a("pl.m3u8", uri2, str4, str3);
                        arrayList2 = new ArrayList();
                        for (C4661L c4661l : iterable) {
                            String str5 = c4661l.f18107b;
                            if (str5 != null && str5.equalsIgnoreCase("text/vtt")) {
                                if (z8) {
                                    List list = AbstractC3313P2.f11919a;
                                    String uri3 = c4661l.f18106a.toString();
                                    AbstractC5444k.m9027g(uri3, "toString(...)");
                                    String m5884a = AbstractC3313P2.m5884a("sub.vtt", uri3, str, str3);
                                    if (m5884a != null) {
                                        C4660K m7712a = c4661l.m7712a();
                                        m7712a.f18092a = Uri.parse(m5884a);
                                        c4661l = new C4661L(m7712a);
                                    }
                                } else {
                                    c4661l = null;
                                }
                            }
                            if (c4661l != null) {
                                arrayList2.add(c4661l);
                            }
                        }
                        if (str2 == null || !arrayList2.equals(iterable)) {
                            C1300c m7714a = c4662m.m7714a();
                            if (str2 != null) {
                                m7714a.m2686g(str2);
                            }
                            m7714a.f4452i = AbstractC8318Q.m13922p(arrayList2);
                            c4662m = m7714a.m2680a();
                        }
                    }
                }
                str2 = null;
                arrayList2 = new ArrayList();
                while (r11.hasNext()) {
                }
                if (str2 == null) {
                }
                C1300c m7714a2 = c4662m.m7714a();
                if (str2 != null) {
                }
                m7714a2.f4452i = AbstractC8318Q.m13922p(arrayList2);
                c4662m = m7714a2.m2680a();
            }
            arrayList3.add(c4662m);
        }
        return arrayList3;
    }

    /* renamed from: h0 */
    public static String m5811h0(Context context, InterfaceC3294L interfaceC3294L, String str, String str2) {
        Object m7903z;
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        AbstractC5444k.m9028h(str, "seriesFolder");
        AbstractC5444k.m9028h(str2, "stem");
        if (interfaceC3294L instanceof C3290K) {
            return Build.VERSION.SDK_INT >= 29 ? m5813i0(context, interfaceC3294L, str, str2) : m5809g0(new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Frog Anime"), str), str2);
        }
        if (interfaceC3294L instanceof C3286J) {
            if (Build.VERSION.SDK_INT >= 29) {
                return m5813i0(context, interfaceC3294L, str, str2);
            }
            throw new IllegalStateException("Removable MediaStore destinations require Android 10 or later.");
        }
        if (interfaceC3294L instanceof C3278H) {
            return m5809g0(new File(new File(((C3278H) interfaceC3294L).f11817a, "Frog Anime"), str), str2);
        }
        if (!(interfaceC3294L instanceof C3282I)) {
            throw new C0907f();
        }
        String str3 = ((C3282I) interfaceC3294L).f11824a;
        Object obj = C1120B.f3914m;
        try {
            Uri parse = Uri.parse(str3);
            Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(parse, DocumentsContract.getTreeDocumentId(parse));
            AbstractC5444k.m9025e(parse);
            AbstractC5444k.m9025e(buildDocumentUriUsingTree);
            Uri m5834z = m5834z(context, parse, buildDocumentUriUsingTree, "Frog Anime");
            m7903z = null;
            Uri m5834z2 = m5834z == null ? null : m5834z(context, parse, m5834z, str);
            if (m5834z2 != null) {
                Uri parse2 = Uri.parse(str3);
                AbstractC5444k.m9027g(parse2, "parse(...)");
                m7903z = m5814j(context, parse2, m5834z2);
            }
            if (m7903z == null) {
                m7903z = obj;
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            obj = m7903z;
        }
        Set set = (Set) obj;
        int i8 = 1;
        while (i8 <= 999) {
            String m8428G = AbstractC5147m.m8428G(str2, i8 == 1 ? "" : AbstractC0203L.m513n(" (", i8, ")"), ".mp4");
            if (!set.contains(m8428G)) {
                return m8428G;
            }
            i8++;
        }
        return str2 + "-" + System.currentTimeMillis() + ".mp4";
    }

    /* renamed from: i */
    public static final C4718v0 m5812i(C4718v0 c4718v0, C4722x0 c4722x0, String str) {
        C3270F c3270f;
        AbstractC5444k.m9028h(str, "category");
        AbstractC8318Q abstractC8318Q = c4722x0.f18708a;
        AbstractC5444k.m9027g(abstractC8318Q, "getGroups(...)");
        ArrayList arrayList = new ArrayList();
        int size = abstractC8318Q.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = abstractC8318Q.get(i9);
            i9++;
            C4720w0 c4720w0 = (C4720w0) obj;
            if (c4720w0.f18698b.f18451c == 1 && c4720w0.m7820c()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            C4720w0 c4720w02 = (C4720w0) obj2;
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, c4720w02.f18697a);
            ArrayList arrayList3 = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                Object next = it.next();
                if (c4720w02.m7821d(((Number) next).intValue(), false)) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
            int size3 = arrayList3.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList3.get(i11);
                i11++;
                int intValue = ((Number) obj3).intValue();
                C4711s m7818a = c4720w02.m7818a(intValue);
                AbstractC5444k.m9027g(m7818a, "getTrackFormat(...)");
                C4708q0 c4708q0 = c4720w02.f18698b;
                AbstractC5444k.m9027g(c4708q0, "getMediaTrackGroup(...)");
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m7818a.f18552b, m7818a.f18554d}), " ", null, null, 0, null, null, 62);
                if (AbstractC7049p.m12354c1(m2306R0)) {
                    m2306R0 = "Audio";
                }
                arrayList4.add(new C3270F(c4708q0, intValue, m2306R0));
            }
            AbstractC1154w.m2361v0(arrayList2, arrayList4);
        }
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size4 = arrayList2.size();
        while (i8 < size4) {
            Object obj4 = arrayList2.get(i8);
            i8++;
            arrayList5.add(((C3270F) obj4).f11798c);
        }
        boolean equalsIgnoreCase = str.equalsIgnoreCase("dub");
        List list = AbstractC8276x5.f35673a;
        InterfaceC8180o m13814V = AbstractC8276x5.m13814V(arrayList5, null, equalsIgnoreCase, C1157z.f3959m);
        C8170n c8170n = m13814V instanceof C8170n ? (C8170n) m13814V : null;
        if (c8170n == null || (c3270f = (C3270F) arrayList2.get(c8170n.f34844a)) == null) {
            return c4718v0;
        }
        AbstractC0165m.m381D("Episode download audio selected category=", str, " name=", AbstractC7049p.m12332D1(80, c3270f.f11798c), C3057n0.f11008a);
        C4716u0 mo1404a = c4718v0.mo1404a();
        mo1404a.mo1398k(new C4710r0(c3270f.f11796a, c3270f.f11797b));
        return mo1404a.mo1391b();
    }

    /* renamed from: i0 */
    public static String m5813i0(Context context, InterfaceC3294L interfaceC3294L, String str, String str2) {
        Uri uri;
        Object m7903z;
        C3467y0 c3467y0 = C3467y0.f12539a;
        String m6260h = C3467y0.m6260h(str);
        if (interfaceC3294L instanceof C3286J) {
            uri = MediaStore.Downloads.getContentUri(((C3286J) interfaceC3294L).f11832a);
            AbstractC5444k.m9027g(uri, "getContentUri(...)");
        } else {
            uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
            AbstractC5444k.m9027g(uri, "EXTERNAL_CONTENT_URI");
        }
        Uri uri2 = uri;
        int i8 = 1;
        while (i8 <= 999) {
            String m8428G = AbstractC5147m.m8428G(str2, i8 == 1 ? "" : AbstractC0203L.m513n(" (", i8, ")"), ".mp4");
            try {
                Cursor query = context.getContentResolver().query(uri2, f11785a, "_display_name = ? AND relative_path = ?", new String[]{m8428G, m6260h}, null);
                boolean z8 = false;
                if (query != null) {
                    try {
                        boolean moveToFirst = query.moveToFirst();
                        query.close();
                        if (moveToFirst) {
                            z8 = true;
                        }
                    } finally {
                    }
                }
                m7903z = Boolean.valueOf(z8);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Object obj = Boolean.FALSE;
            if (m7903z instanceof C0913l) {
                m7903z = obj;
            }
            if (!((Boolean) m7903z).booleanValue()) {
                return m8428G;
            }
            i8++;
        }
        return str2 + "-" + System.currentTimeMillis() + ".mp4";
    }

    /* renamed from: j */
    public static Set m5814j(Context context, Uri uri, Uri uri2) {
        C1332j m19531h;
        Cursor query = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri2)), new String[]{"_display_name"}, null, null, null);
        if (query != null) {
            try {
                C1332j c1332j = new C1332j();
                while (query.moveToNext()) {
                    String string = query.getString(0);
                    if (string != null) {
                        c1332j.add(string);
                    }
                }
                m19531h = AbstractC12295c.m19531h(c1332j);
                query.close();
            } finally {
            }
        } else {
            m19531h = null;
        }
        return m19531h == null ? C1120B.f3914m : m19531h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0098, code lost:
    
        if (m5779J(r13, new byte[]{-119, 80, 78, 71, 13, 10, 26, 10}, 0) != false) goto L28;
     */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer m5815j0(byte[] bArr) {
        byte[] bArr2;
        Integer num;
        int i8;
        Charset charset = AbstractC7034a.f28352a;
        byte[] bytes = "RIFF".getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int i9 = 8;
        if (m5779J(bArr, bytes, 0)) {
            byte[] bytes2 = "WEBP".getBytes(charset);
            AbstractC5444k.m9027g(bytes2, "getBytes(...)");
            if (m5779J(bArr, bytes2, 8)) {
                int i10 = 12;
                while (true) {
                    int i11 = i10 + 8;
                    if (i11 > bArr.length || (i8 = (bArr[i10 + 4] & 255) | ((bArr[i10 + 5] & 255) << 8) | ((bArr[i10 + 6] & 255) << 16) | ((bArr[i10 + 7] & 255) << 24)) < 0) {
                        break;
                    }
                    long j8 = i11 + i8;
                    if (j8 > bArr.length) {
                        break;
                    }
                    byte[] bytes3 = "EXIF".getBytes(AbstractC7034a.f28352a);
                    AbstractC5444k.m9027g(bytes3, "getBytes(...)");
                    if (m5779J(bArr, bytes3, i10) && i8 >= 188 && (bArr[i11] & 255) == 71) {
                        num = Integer.valueOf(i11);
                        break;
                    }
                    i10 = (int) (j8 + (i8 & 1));
                }
                num = null;
                i9 = num != null ? num.intValue() : 12;
                if (bArr.length == i9) {
                    return Integer.valueOf(i9);
                }
                if ((bArr[i9] & 255) == 71) {
                    return Integer.valueOf(i9);
                }
                int length = bArr.length;
                int i12 = i9;
                while (true) {
                    bArr2 = f11787c;
                    if (i12 >= length) {
                        break;
                    }
                    bArr[i12] = (byte) (bArr2[(i12 - i9) & 15] ^ bArr[i12]);
                    i12++;
                }
                if ((bArr[i9] & 255) == 71) {
                    return Integer.valueOf(i9);
                }
                int length2 = bArr.length;
                for (int i13 = i9; i13 < length2; i13++) {
                    bArr[i13] = (byte) (bArr[i13] ^ bArr2[(i13 - i9) & 15]);
                }
                return null;
            }
        }
    }

    /* renamed from: k */
    public static C3260C1 m5816k(PlaybackService playbackService) {
        Object m7903z;
        Object m7903z2;
        C1305h m5800c;
        try {
            C1094b m2205b = C1094b.m2205b(playbackService);
            AbstractC5444k.m9027g(m2205b, "getSharedInstance(...)");
            m7903z = new C3260C1(m2205b, new C4481k(m2205b, new C3343X1()));
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("PlaybackService cast unavailable", m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C3260C1 c3260c1 = (C3260C1) m7903z;
        if (c3260c1 == null) {
            return null;
        }
        C1100h c1100h = c3260c1.f11766b;
        try {
            c1100h.m2215a(c3260c1.f11768d);
            m7903z2 = C0900B.f3255a;
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        Throwable m1988a2 = C0914m.m1988a(m7903z2);
        if (m1988a2 != null) {
            C3057n0.f11008a.m5419t("PlaybackService cast session logging unavailable", m1988a2);
        }
        C1096d m2217c = c1100h.m2217c();
        if (m2217c != null && (m5800c = m5800c(m2217c)) != null) {
            m5800c.m2768o(c3260c1.f11767c);
        }
        return c3260c1;
    }

    /* renamed from: k0 */
    public static final long m5817k0(EnumC2916l2 enumC2916l2, C3254B c3254b) {
        AbstractC5444k.m9028h(enumC2916l2, "size");
        long j8 = c3254b.f11752c + c3254b.f11753d;
        if (j8 < 0) {
            j8 = 0;
        }
        int ordinal = enumC2916l2.ordinal();
        if (ordinal == 0) {
            return AbstractC3487a.m6303G(j8 / 10, 67108864L, (c3254b.f11750a || c3254b.f11751b) ? 268435456L : 1073741824L);
        }
        if (ordinal == 1) {
            return 0L;
        }
        Long l8 = enumC2916l2.f10523o;
        long longValue = l8 != null ? l8.longValue() : 67108864L;
        long j9 = j8 / 2;
        if (longValue > j9) {
            longValue = j9;
        }
        if (longValue < 67108864) {
            return 67108864L;
        }
        return longValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0199, code lost:
    
        r2[r15] = (byte) (r2[r15] + r1);
        r15 = r15 + 1;
        r1 = r27;
        r6 = r24;
        r5 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0154, code lost:
    
        r1 = (r13 + r22) - r17;
        r1 = java.lang.Math.abs(r1 - r13);
        r25 = r5;
        r5 = java.lang.Math.abs(r1 - r22);
        r24 = r6;
        r6 = java.lang.Math.abs(r1 - r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0170, code lost:
    
        if (r1 > r5) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0172, code lost:
    
        if (r1 > r6) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0174, code lost:
    
        r17 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x017b, code lost:
    
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0177, code lost:
    
        if (r5 > r6) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0179, code lost:
    
        r17 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x017e, code lost:
    
        r25 = r5;
        r24 = r6;
        r1 = (r13 + r22) / 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0189, code lost:
    
        r25 = r5;
        r24 = r6;
        r1 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0192, code lost:
    
        r25 = r5;
        r24 = r6;
        r1 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x013c, code lost:
    
        r22 = r1;
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0128, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01aa, code lost:
    
        r27 = r1;
        r1 = r2.length;
        r6 = r6;
        r5 = r5;
        r12 = 0;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01b8, code lost:
    
        if (r12 >= r1) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01bb, code lost:
    
        if (r10 != 4) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01c0, code lost:
    
        if ((r12 % 4) == 3) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c5, code lost:
    
        r22 = r1;
        r17 = r2;
        r2 = r12;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x028d, code lost:
    
        r12 = r2 + 1;
        r2 = r17;
        r1 = r22;
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01d1, code lost:
    
        if (r5 >= 8) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01d3, code lost:
    
        r14 = r5 + 1;
        r3[r5] = r2[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01d9, code lost:
    
        if (r14 != 8) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01db, code lost:
    
        r11 = p050F6.AbstractC1145n.m2271e0(r3, 0, 4);
        r5 = "KWP1".getBytes(p266e7.AbstractC7034a.f28352a);
        p195W6.AbstractC5444k.m9027g(r5, "getBytes(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01f2, code lost:
    
        if (java.util.Arrays.equals(r11, r5) != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01fa, code lost:
    
        r5 = m5789T(4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0200, code lost:
    
        if (r5 < 564) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0204, code lost:
    
        if ((r5 % 188) != 0) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0206, code lost:
    
        r22 = r1;
        r17 = r2;
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0222, code lost:
    
        if (r5 <= ((3 * (r9 * r8)) - 8)) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x022b, code lost:
    
        r11 = new byte[java.lang.Math.min(r5, r26)];
        r5 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x022e, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01f4, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0233, code lost:
    
        r22 = r1;
        r17 = r2;
        r2 = r12;
        r5 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0240, code lost:
    
        r22 = r1;
        r17 = r2;
        r2 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0249, code lost:
    
        if (r11 == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x024b, code lost:
    
        r12 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x024d, code lost:
    
        r11[r6] = r17[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0252, code lost:
    
        if (r12 != r11.length) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x028b, code lost:
    
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0254, code lost:
    
        r0 = p129P.AbstractC3487a.m6331f0(188, p129P.AbstractC3487a.m6345m0(0, r11.length));
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0262, code lost:
    
        if ((r0 instanceof java.util.Collection) == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x026b, code lost:
    
        if (((java.util.Collection) r0).isEmpty() == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0287, code lost:
    
        r4.close();
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x026e, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0274, code lost:
    
        if (r0.f25940o == false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0280, code lost:
    
        if ((r11[r0.mo2221a()] & 255) == 71) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0282, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x029c, code lost:
    
        throw new java.lang.IllegalStateException("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x029d, code lost:
    
        r17 = r2;
        r7 = r7 + 1;
        r2 = r27;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02ad, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0124, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02b2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02b3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02b4, code lost:
    
        p129P.AbstractC3488b.m6408s(r4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02b7, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02b8, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x00d8, code lost:
    
        r7 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d9, code lost:
    
        if (r8 == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00df, code lost:
    
        if (r7.isEmpty() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e3, code lost:
    
        r1 = r8 * r10;
        r2 = new byte[r1];
        r1 = new byte[r1];
        r3 = new byte[8];
        r4 = new java.io.DataInputStream(new java.util.zip.InflaterInputStream(new java.io.SequenceInputStream(java.util.Collections.enumeration(r7))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0100, code lost:
    
        r2 = r1;
        r1 = r2;
        r5 = 0;
        r6 = 0;
        r7 = 0;
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0107, code lost:
    
        if (r7 >= r9) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0109, code lost:
    
        r12 = r4.readUnsignedByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x010d, code lost:
    
        if (r12 < 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0110, code lost:
    
        if (r12 >= 5) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0112, code lost:
    
        r4.readFully(r2);
        r14 = r2.length;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0117, code lost:
    
        if (r15 >= r14) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0119, code lost:
    
        if (r15 < r10) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x011b, code lost:
    
        r13 = r2[r15 - r10] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0121, code lost:
    
        r27 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012a, code lost:
    
        r1 = r27[r15] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012e, code lost:
    
        if (r15 < r10) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0130, code lost:
    
        r22 = r1;
        r17 = r27[r15 - r10] & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0141, code lost:
    
        if (r12 == 1) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0144, code lost:
    
        if (r12 == 2) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0147, code lost:
    
        if (r12 == 3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x014a, code lost:
    
        if (r12 == 4) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x014c, code lost:
    
        r25 = r5;
        r24 = r6;
        r1 = 0;
     */
    /* JADX WARN: Finally extract failed */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] m5818l(int i8, byte[] bArr) {
        Object obj;
        try {
            if (m5774E(bArr) && i8 > 0) {
                ArrayList arrayList = new ArrayList();
                int i9 = 8;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (true) {
                    int i14 = i9 + 8;
                    if (i14 > bArr.length) {
                        break;
                    }
                    int i15 = i10 + 1;
                    if (i10 >= 16384) {
                        break;
                    }
                    int m5789T = m5789T(i9, bArr);
                    if (m5789T < 0) {
                        break;
                    }
                    ArrayList arrayList2 = arrayList;
                    long j8 = m5789T;
                    long j9 = i14 + j8;
                    int min = (int) Math.min(j8, bArr.length - i14);
                    String str = new String(bArr, i9 + 4, 4, AbstractC7034a.f28353b);
                    if (str.equals("IHDR")) {
                        if (i11 != 0 || m5789T != 13 || min < 13) {
                            break;
                        }
                        i11 = m5789T(i14, bArr);
                        i12 = m5789T(i9 + 12, bArr);
                        byte b8 = bArr[i9 + 17];
                        if (b8 == 2) {
                            i13 = 3;
                        } else {
                            if (b8 != 6) {
                                break;
                            }
                            i13 = 4;
                        }
                        if (1 > i11 || i11 >= 8193 || 1 > i12 || i12 >= 8193) {
                            break;
                        }
                        if (3 * i11 * i12 <= 67108864) {
                            if (bArr[i9 + 16] == 8) {
                                if (bArr[i9 + 18] == 0) {
                                    if (bArr[i9 + 19] == 0) {
                                        if (bArr[i9 + 20] != 0) {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (str.equals("IDAT") && min > 0) {
                        arrayList2.add(new ByteArrayInputStream(bArr, i14, min));
                    }
                    long j10 = j9 + 4;
                    if (j10 <= bArr.length) {
                        i9 = (int) j10;
                        if (str.equals("IEND")) {
                            break;
                        }
                        arrayList = arrayList2;
                        i10 = i15;
                    } else if (i8 == Integer.MAX_VALUE) {
                    }
                }
            }
            obj = null;
        } catch (Throwable th) {
            obj = AbstractC4759u.m7903z(th);
        }
        return (byte[]) (obj instanceof C0913l ? null : obj);
    }

    /* renamed from: l0 */
    public static final C4711s m5819l0(C0031B0 c0031b0) {
        Object obj;
        int i8 = 0;
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, c0031b0.f58a);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m6345m0, 10));
        C6433e it = m6345m0.iterator();
        while (it.f25940o) {
            arrayList.add(c0031b0.m43a(it.mo2221a()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C4708q0 c4708q0 = (C4708q0) obj2;
            C6434f m6345m02 = AbstractC3487a.m6345m0(0, c4708q0.f18449a);
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m6345m02, 10));
            C6433e it2 = m6345m02.iterator();
            while (it2.f25940o) {
                arrayList3.add(c4708q0.f18452d[it2.mo2221a()]);
            }
            AbstractC1154w.m2361v0(arrayList2, arrayList3);
        }
        int size2 = arrayList2.size();
        while (true) {
            if (i8 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i8);
            i8++;
            if (AbstractC4668T.m7741p(((C4711s) obj).f18564n)) {
                break;
            }
        }
        return (C4711s) obj;
    }

    /* renamed from: m */
    public static C0482E m5820m(PlaybackService playbackService) {
        Object m7903z;
        Integer num;
        int i8;
        C8991t c8991t = new C8991t(new C5885i(playbackService));
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android");
        if (identifier != 0) {
            try {
                m7903z = Integer.valueOf(system.getDimensionPixelSize(identifier));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            num = (Integer) m7903z;
        } else {
            num = null;
        }
        if (num != null) {
            Integer num2 = num.intValue() > 0 ? num : null;
            if (num2 != null) {
                i8 = num2.intValue();
                return new C0482E(c8991t, i8, 4);
            }
        }
        i8 = (int) (320 * playbackService.getResources().getDisplayMetrics().density);
        return new C0482E(c8991t, i8, 4);
    }

    /* renamed from: m0 */
    public static final String m5821m0(String str) {
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7049p.m12363l1(str, "/"), new char[]{'/'}, 0, 6);
        String str2 = (String) AbstractC1147p.m2302N0(1, m12369r1);
        if (str2 == null || !AbstractC5444k.m9023c(AbstractC1147p.m2301M0(m12369r1), "storage")) {
            str2 = null;
        }
        if (str2 != null) {
            if (AbstractC7049p.m12354c1(str2) || str2.equalsIgnoreCase("emulated") || str2.equals("self")) {
                str2 = null;
            }
            if (str2 != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                return lowerCase;
            }
        }
        return null;
    }

    /* renamed from: n */
    public static void m5822n(Context context, Uri uri) {
        AbstractC5444k.m9028h(context, "context");
        if (!AbstractC5444k.m9023c(uri.getScheme(), "file")) {
            if (!DocumentsContract.isDocumentUri(context, uri)) {
                context.getContentResolver().delete(uri, null, null);
                return;
            } else {
                if (!DocumentsContract.deleteDocument(context.getContentResolver(), uri)) {
                    throw new IllegalStateException("The file could not be deleted from the chosen folder.");
                }
                return;
            }
        }
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalStateException("Downloaded file path is invalid.");
        }
        File file = new File(path);
        if (file.exists() && !file.delete()) {
            throw new IllegalStateException(AbstractC5147m.m8442m(file.getName(), " could not be deleted.").toString());
        }
    }

    /* renamed from: o */
    public static final Integer m5823o(List list, EnumC2935s enumC2935s) {
        AbstractC5444k.m9028h(list, "offered");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        if (list.isEmpty()) {
            return null;
        }
        Integer num = enumC2935s.f10607o;
        if (num == null) {
            return (Integer) AbstractC1147p.m2311W0(list);
        }
        int intValue = num.intValue();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((Number) obj).intValue() <= intValue) {
                arrayList.add(obj);
            }
        }
        Integer num2 = (Integer) AbstractC1147p.m2309U0(arrayList);
        return Integer.valueOf(num2 != null ? num2.intValue() : ((Number) AbstractC1147p.m2314Z0(list2)).intValue());
    }

    /* renamed from: p */
    public static boolean m5824p(SourceVariant sourceVariant, List list) {
        AbstractC5444k.m9028h(sourceVariant, "variant");
        AbstractC5444k.m9028h(list, "subtitles");
        int i8 = AbstractC3264D1.f11784a[sourceVariant.ordinal()];
        if (i8 == 1) {
            return true;
        }
        if (i8 == 2 || i8 == 3) {
            return false;
        }
        if (i8 == 4) {
            return list.isEmpty();
        }
        throw new C0907f();
    }

    /* renamed from: q */
    public static String m5825q(Context context, Uri uri, String[] strArr) {
        Object m7903z;
        try {
            Cursor query = context.getContentResolver().query(uri, strArr, null, null, null);
            if (query != null) {
                try {
                    int columnIndex = query.getColumnIndex("_display_name");
                    m7903z = (!query.moveToFirst() || columnIndex < 0) ? null : query.getString(columnIndex);
                    query.close();
                } finally {
                }
            } else {
                m7903z = null;
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str = (String) m7903z;
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return null;
        }
        return str;
    }

    /* renamed from: r */
    public static final StreamItem m5826r(SourcesResult sourcesResult, String str) {
        Object obj;
        Object obj2;
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourcesResult, "sources");
        C1326d m13541m = AbstractC7913L8.m13541m(sourcesResult, str);
        C3467y0 c3467y0 = C3467y0.f12539a;
        ListIterator listIterator = m13541m.listIterator(0);
        while (true) {
            C1325c c1325c = (C1325c) listIterator;
            obj = null;
            if (!c1325c.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = c1325c.next();
            if (C3467y0.m6258f((StreamItem) obj2)) {
                break;
            }
        }
        StreamItem streamItem = (StreamItem) obj2;
        if (streamItem != null) {
            return streamItem;
        }
        List<StreamItem> streams = sourcesResult.getStreams();
        C3467y0 c3467y02 = C3467y0.f12539a;
        Iterator<T> it = streams.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (C3467y0.m6258f((StreamItem) next)) {
                obj = next;
                break;
            }
        }
        return (StreamItem) obj;
    }

    /* renamed from: s */
    public static final String m5827s(long j8, Long l8) {
        if (j8 <= 0) {
            return null;
        }
        String m5772C = m5772C(j8);
        return (l8 == null || l8.longValue() < j8) ? m5772C : AbstractC5147m.m8428G(m5772C, " / ", m5772C(l8.longValue()));
    }

    /* renamed from: t */
    public static final StreamItem m5828t(String str, SourcesResult sourcesResult, EnumC2935s enumC2935s) {
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(sourcesResult, "sources");
        AbstractC5444k.m9028h(enumC2935s, "quality");
        StreamItem m5826r = m5826r(sourcesResult, str);
        if (m5826r == null) {
            return null;
        }
        return m5797a0(m5826r, sourcesResult.getStreams(), enumC2935s);
    }

    /* renamed from: u */
    public static LinkedHashSet m5829u(EpisodesResult episodesResult) {
        AbstractC5444k.m9028h(episodesResult, "catalog");
        List<String> providerNames = episodesResult.getProviderNames();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = providerNames.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(new C12120B1((String) it.next(), SourceVariant.SOFT_SUB));
        }
        return linkedHashSet;
    }

    /* renamed from: v */
    public static Boolean m5830v(Context context, Uri uri) {
        Object m7903z;
        Object m7903z2;
        Object m7903z3;
        Set externalVolumeNames;
        Object m7903z4;
        AbstractC5444k.m9028h(context, "context");
        boolean z8 = true;
        if (AbstractC5444k.m9023c(uri.getScheme(), "file")) {
            String path = uri.getPath();
            File file = path != null ? new File(path) : null;
            if (file == null) {
                return Boolean.FALSE;
            }
            try {
                String absolutePath = file.getAbsolutePath();
                AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
                if (m5821m0(absolutePath) != null && !AbstractC5444k.m9023c(Environment.getExternalStorageState(file), "mounted")) {
                    z8 = false;
                }
                m7903z4 = Boolean.valueOf(z8);
            } catch (Throwable th) {
                m7903z4 = AbstractC4759u.m7903z(th);
            }
            Object obj = Boolean.TRUE;
            if (m7903z4 instanceof C0913l) {
                m7903z4 = obj;
            }
            if (!((Boolean) m7903z4).booleanValue()) {
                return null;
            }
            if (!C3266E.f11788a.m5836a(context)) {
                String absolutePath2 = file.getAbsolutePath();
                AbstractC5444k.m9027g(absolutePath2, "getAbsolutePath(...)");
                if (!AbstractC7049p.m12340O0(absolutePath2, "/Android/data/" + context.getPackageName() + "/", false)) {
                    return null;
                }
            }
            return Boolean.valueOf(file.isFile());
        }
        if (!DocumentsContract.isDocumentUri(context, uri)) {
            if (Build.VERSION.SDK_INT >= 29) {
                List<String> pathSegments = uri.getPathSegments();
                AbstractC5444k.m9027g(pathSegments, "getPathSegments(...)");
                String str = (String) AbstractC1147p.m2301M0(pathSegments);
                if (str != null) {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                    if (!lowerCase.equals("external") && !lowerCase.equals("external_primary")) {
                        try {
                            externalVolumeNames = MediaStore.getExternalVolumeNames(context);
                            AbstractC5444k.m9027g(externalVolumeNames, "getExternalVolumeNames(...)");
                            Set set = externalVolumeNames;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it = set.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC7056w.m12384B0((String) it.next(), lowerCase, true)) {
                                        break;
                                    }
                                }
                            }
                            z8 = false;
                            m7903z3 = Boolean.valueOf(z8);
                        } catch (Throwable th2) {
                            m7903z3 = AbstractC4759u.m7903z(th2);
                        }
                        Object obj2 = Boolean.TRUE;
                        if (m7903z3 instanceof C0913l) {
                            m7903z3 = obj2;
                        }
                        z8 = ((Boolean) m7903z3).booleanValue();
                    }
                }
            }
            if (z8) {
                return m5792W(context, uri, f11785a);
            }
            return null;
        }
        try {
            String documentId = DocumentsContract.getDocumentId(uri);
            List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
            AbstractC5444k.m9027g(persistedUriPermissions, "getPersistedUriPermissions(...)");
            List<UriPermission> list = persistedUriPermissions;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (UriPermission uriPermission : list) {
                    if (uriPermission.isReadPermission() && AbstractC5444k.m9023c(uriPermission.getUri().getAuthority(), uri.getAuthority())) {
                        try {
                            AbstractC5444k.m9025e(documentId);
                            String treeDocumentId = DocumentsContract.getTreeDocumentId(uriPermission.getUri());
                            AbstractC5444k.m9027g(treeDocumentId, "getTreeDocumentId(...)");
                            m7903z2 = Boolean.valueOf(AbstractC7056w.m12391I0(documentId, treeDocumentId, false));
                        } catch (Throwable th3) {
                            m7903z2 = AbstractC4759u.m7903z(th3);
                        }
                        Object obj3 = Boolean.FALSE;
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = obj3;
                        }
                        if (((Boolean) m7903z2).booleanValue()) {
                            break;
                        }
                    }
                }
            }
            z8 = false;
            m7903z = Boolean.valueOf(z8);
        } catch (Throwable th4) {
            m7903z = AbstractC4759u.m7903z(th4);
        }
        Object obj4 = Boolean.FALSE;
        if (m7903z instanceof C0913l) {
            m7903z = obj4;
        }
        if (((Boolean) m7903z).booleanValue()) {
            return m5792W(context, uri, f11786b);
        }
        return null;
    }

    /* renamed from: w */
    public static C3420n1 m5831w(StreamItem streamItem, String str, String str2, long j8, List list) {
        AbstractC5444k.m9028h(streamItem, "stream");
        AbstractC5444k.m9028h(str, "seriesTitle");
        AbstractC5444k.m9028h(str2, "episodeTitle");
        AbstractC5444k.m9028h(list, "subtitles");
        String url = streamItem.getUrl();
        List m2345h0 = AbstractC1148q.m2345h0(str, str2);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            AbstractC0165m.m382E((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return new C3420n1(url, AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList2), " · ", null, null, 0, null, null, 62), streamItem.getType(), j8, AbstractC1125G.m2229h0(m5781L(streamItem.getReferer(), "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36", streamItem.getHeaders(), 8), AbstractC1125G.m2225d0(new C0911j("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36"))), list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: x */
    public static final Intent m5832x(Context context, C3420n1 c3420n1, boolean z8) {
        String str;
        Object obj;
        Object obj2;
        AbstractC5444k.m9028h(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW");
        C3323S1 c3323s1 = C3323S1.f11947a;
        LinkedHashMap linkedHashMap = c3420n1.f12360e;
        String str2 = c3420n1.f12356a;
        Uri m5833y = m5833y(context, c3323s1.m5895c(context, str2, linkedHashMap));
        String str3 = c3420n1.f12358c;
        AbstractC5444k.m9028h(str3, "streamType");
        String m12376y1 = AbstractC7049p.m12376y1('?', str2, str2);
        String lowerCase = AbstractC7049p.m12376y1('#', m12376y1, m12376y1).toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String str4 = "video/*";
        if (!str3.equalsIgnoreCase("hls") && !AbstractC7056w.m12383A0(lowerCase, ".m3u8", false) && !str3.equalsIgnoreCase("dash") && !str3.equalsIgnoreCase("mpd") && !AbstractC7056w.m12383A0(lowerCase, ".mpd", false)) {
            if (AbstractC7056w.m12383A0(lowerCase, ".mkv", false)) {
                str4 = "video/x-matroska";
            } else if (AbstractC7056w.m12383A0(lowerCase, ".webm", false)) {
                str4 = "video/webm";
            }
        }
        intent.setDataAndType(m5833y, str4);
        intent.addCategory("android.intent.category.DEFAULT");
        if (!z8) {
            intent.addFlags(268435456);
        }
        if (AbstractC5444k.m9023c(m5833y.getScheme(), "content")) {
            intent.addFlags(1);
        }
        String str5 = c3420n1.f12357b;
        intent.putExtra("android.intent.extra.TITLE", str5);
        intent.putExtra("title", str5);
        intent.putExtra("forcename", str5);
        long j8 = c3420n1.f12359d;
        if (j8 > 0) {
            if (j8 > 2147483647L) {
                j8 = 2147483647L;
            }
            int i8 = (int) j8;
            intent.putExtra("position", i8);
            intent.putExtra("startfrom", i8);
            intent.putExtra("forceresume", true);
            intent.putExtra("from_start", false);
        }
        intent.putExtra("return_result", true);
        Set entrySet = linkedHashMap.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : entrySet) {
            Map.Entry entry = (Map.Entry) obj3;
            String str6 = (String) entry.getKey();
            String str7 = (String) entry.getValue();
            if (!AbstractC7049p.m12354c1(str6) && !AbstractC7049p.m12354c1(str7)) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj4 = arrayList.get(i9);
            i9++;
            Map.Entry entry2 = (Map.Entry) obj4;
            AbstractC1154w.m2361v0(arrayList2, AbstractC1148q.m2345h0((String) entry2.getKey(), (String) entry2.getValue()));
        }
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        Object obj5 = null;
        if (!(strArr.length == 0)) {
            intent.putExtra("headers", strArr);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj).getKey(), "Referer", true)) {
                    break;
                }
            }
            Map.Entry entry3 = (Map.Entry) obj;
            if (entry3 != null) {
                intent.putExtra("http-referrer", (String) entry3.getValue());
            }
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (AbstractC7056w.m12384B0((String) ((Map.Entry) obj2).getKey(), "User-Agent", true)) {
                    break;
                }
            }
            Map.Entry entry4 = (Map.Entry) obj2;
            if (entry4 != null) {
                intent.putExtra("http-user-agent", (String) entry4.getValue());
            }
        }
        Iterator it3 = linkedHashMap.entrySet().iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            if (AbstractC7056w.m12384B0((String) ((Map.Entry) next).getKey(), "User-Agent", true)) {
                obj5 = next;
                break;
            }
        }
        Map.Entry entry5 = (Map.Entry) obj5;
        if (entry5 == null || (str = (String) entry5.getValue()) == null) {
            str = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36";
        }
        List<SubtitleItem> list = c3420n1.f12361f;
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        for (SubtitleItem subtitleItem : list) {
            arrayList3.add(m5833y(context, C3323S1.f11947a.m5895c(context, subtitleItem.getUrl(), AbstractC1125G.m2229h0(m5781L(subtitleItem.getReferer(), str, subtitleItem.getHeaders(), 8), AbstractC1125G.m2225d0(new C0911j("User-Agent", str))))));
        }
        if (!arrayList3.isEmpty()) {
            intent.addFlags(1);
            ClipData clipData = new ClipData("subtitles", new String[]{"application/x-subrip", "text/vtt"}, new ClipData.Item((Uri) AbstractC1147p.m2299K0(arrayList3)));
            Iterator it4 = AbstractC1147p.m2296H0(arrayList3, 1).iterator();
            while (it4.hasNext()) {
                clipData.addItem(new ClipData.Item((Uri) it4.next()));
            }
            intent.setClipData(clipData);
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((SubtitleItem) it5.next()).getLabel());
            }
            String[] strArr2 = (String[]) arrayList4.toArray(new String[0]);
            intent.putExtra("subs", (Parcelable[]) arrayList3.toArray(new Uri[0]));
            intent.putExtra("subs.name", strArr2);
            intent.putExtra("subs.enable", new Uri[]{AbstractC1147p.m2299K0(arrayList3)});
            intent.putExtra("subtitle_uri", (Parcelable[]) arrayList3.toArray(new Uri[0]));
            intent.putExtra("subtitle_name", strArr2);
            intent.putExtra("subtitles_location", ((Uri) AbstractC1147p.m2299K0(arrayList3)).toString());
            intent.putExtra("forcedsrt", ((Uri) AbstractC1147p.m2299K0(arrayList3)).toString());
        }
        return intent;
    }

    /* renamed from: y */
    public static final Uri m5833y(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "url");
        Uri parse = Uri.parse(str);
        if (!AbstractC7056w.m12384B0(parse.getScheme(), "file", true)) {
            return parse;
        }
        String authority = parse.getAuthority();
        if (authority != null && authority.length() != 0) {
            throw new IllegalArgumentException("Cannot share a file with a remote authority.");
        }
        String path = parse.getPath();
        if (path == null) {
            throw new IllegalArgumentException("The shared file has no path.");
        }
        File canonicalFile = new File(path).getCanonicalFile();
        if (!canonicalFile.isFile()) {
            throw new IllegalArgumentException("The shared file is no longer available.");
        }
        Uri m10285d = FileProvider.m10285d(context, canonicalFile, context.getPackageName() + ".fileprovider");
        AbstractC5444k.m9027g(m10285d, "getUriForFile(...)");
        return m10285d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        r8 = android.provider.DocumentsContract.buildDocumentUriUsingTree(r7, r6.getString(0));
     */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m5834z(Context context, Uri uri, Uri uri2, String str) {
        Cursor query = context.getContentResolver().query(DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri2)), new String[]{"document_id", "_display_name"}, null, null, null);
        Uri uri3 = null;
        if (query == null) {
            return null;
        }
        while (true) {
            try {
                if (!query.moveToNext()) {
                    break;
                }
                if (AbstractC5444k.m9023c(query.getString(1), str)) {
                    break;
                }
            } finally {
            }
        }
        query.close();
        return uri3;
    }
}
