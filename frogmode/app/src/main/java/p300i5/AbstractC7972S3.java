package p300i5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.StrictMode;
import android.view.View;
import android.view.WindowInsets;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.layout.AbstractC6100a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import com.anilili.data.model.SubtitleItem;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p004A3.C0140n;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0254s;
import p008B.C0183B;
import p008B.C0213V;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1041r;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.C1591c;
import p070I0.InterfaceC1614j1;
import p071I1.C1715z;
import p078J.C1825P0;
import p078J.C1860h0;
import p091K4.AbstractC2017B9;
import p091K4.AbstractC2049E;
import p091K4.C2133K;
import p091K4.C2191O1;
import p091K4.C2205P1;
import p091K4.C2219Q1;
import p091K4.C2601s;
import p091K4.C2709z9;
import p093K6.C2715b;
import p100L4.C2792A;
import p100L4.C2880c2;
import p109M4.AbstractC3080z;
import p109M4.C3002A;
import p112N.C3112I;
import p121O0.AbstractC3225m;
import p125O4.AbstractC3265D2;
import p125O4.AbstractC3305N2;
import p125O4.C3285I2;
import p125O4.C3289J2;
import p125O4.C3293K2;
import p125O4.InterfaceC3297L2;
import p127O6.AbstractC3475a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3518i;
import p135P6.AbstractC3564a;
import p137Q0.C3611G;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3634o;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p141Q4.C3695s;
import p141Q4.C3699w;
import p150R4.C3857a;
import p150R4.C3872d;
import p162T.AbstractC4237E3;
import p162T.AbstractC4277M3;
import p162T.C4272L3;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p174U3.AbstractC4759u;
import p175U4.C4787l;
import p180V0.C4871t;
import p184V4.C4977g;
import p184V4.C5004p;
import p184V4.EnumC5007q;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5176B;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p212Y5.CallableC5778b;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p228a5.C5968Y0;
import p228a5.C5970Z0;
import p228a5.C5973a1;
import p239b5.C6365P;
import p241b7.C6434f;
import p244c1.AbstractC6463r;
import p244c1.C6446a;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p278g1.C7388o;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.util.stream.IntStream;
import p311j5.AbstractC8939a;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: i5.S3 */
/* loaded from: classes3.dex */
public abstract class AbstractC7972S3 {

    /* renamed from: a */
    public static C11428g f33313a;

    /* renamed from: b */
    public static C11428g f33314b;

    /* renamed from: c */
    public static C11428g f33315c;

    /* renamed from: d */
    public static C11428g f33316d;

    /* renamed from: e */
    public static C11428g f33317e;

    /* renamed from: f */
    public static C11428g f33318f;

    /* renamed from: g */
    public static C11428g f33319g;

    /* renamed from: h */
    public static C11428g f33320h;

    /* renamed from: i */
    public static C11428g f33321i;

    /* renamed from: j */
    public static C11428g f33322j;

    /* renamed from: k */
    public static SharedPreferences f33323k;

    /* renamed from: A */
    public static final boolean m13570A(int i8) {
        int type = Character.getType(i8);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* renamed from: B */
    public static final boolean m13571B(int i8) {
        return Character.isWhitespace(i8) || i8 == 160;
    }

    /* renamed from: C */
    public static final boolean m13572C(int i8) {
        int type;
        return (!m13571B(i8) || (type = Character.getType(i8)) == 14 || type == 13 || i8 == 10) ? false : true;
    }

    /* renamed from: D */
    public static String m13573D(String str) {
        return AbstractC7049p.m12340O0(str, "english", true) ? "en" : AbstractC7049p.m12340O0(str, "spanish", true) ? "es" : AbstractC7049p.m12340O0(str, "french", true) ? "fr" : AbstractC7049p.m12340O0(str, "german", true) ? "de" : AbstractC7049p.m12340O0(str, "portuguese", true) ? "pt" : "und";
    }

    /* renamed from: E */
    public static Integer m13574E(String str) {
        String str2;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        C7045l m12323b = AbstractC8939a.m14909c("myanimelist\\.net/anime/(\\d+)").m12323b(str, 0);
        if (m12323b == null || (str2 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
            C7045l m12323b2 = AbstractC8939a.m14909c("data-mal(?:-id)?=[\"'](\\d+)[\"']").m12323b(str, 0);
            str2 = m12323b2 != null ? (String) ((C1127I) m12323b2.m12317a()).get(1) : null;
        }
        if (str2 != null) {
            return AbstractC7056w.m12394L0(str2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165  */
    /* JADX WARN: Type inference failed for: r10v15, types: [E6.l] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2709z9 m13575F(String str, String str2, C11862s c11862s) {
        String str3;
        String str4;
        String str5;
        String m4224b;
        String str6;
        Object m7903z;
        C0911j c0911j;
        String m19048e;
        AbstractC5444k.m9028h(str, "embedUrl");
        AbstractC5444k.m9028h(str2, "html");
        boolean m4223a = AbstractC2049E.m4223a(str2);
        Map map = C1119A.f3913m;
        String str7 = null;
        if (m4223a && (m4224b = AbstractC2049E.m4224b(str2)) != null) {
            Pattern compile = Pattern.compile("\\blinks\\s*=\\s*(\\{[^{}]*\\})");
            AbstractC5444k.m9027g(compile, "compile(...)");
            Matcher matcher = compile.matcher(m4224b);
            AbstractC5444k.m9027g(matcher, "matcher(...)");
            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, m4224b);
            if (m6403k != null && (str6 = (String) ((C1127I) m6403k.m12317a()).get(1)) != null) {
                try {
                    Object m19040d = c11862s.m19040d(str6);
                    m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                C11869z c11869z = (C11869z) m7903z;
                if (c11869z != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : c11869z.f50184m.entrySet()) {
                        String str8 = (String) entry.getKey();
                        AbstractC11857n abstractC11857n = (AbstractC11857n) entry.getValue();
                        AbstractC11841E abstractC11841E = abstractC11857n instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n : null;
                        if (abstractC11841E != null && (m19048e = AbstractC11858o.m19048e(abstractC11841E)) != null) {
                            if (!AbstractC7056w.m12391I0(m19048e, "http", true)) {
                                m19048e = null;
                            }
                            if (m19048e != null) {
                                c0911j = new C0911j(str8, m19048e);
                                if (c0911j == null) {
                                    arrayList.add(c0911j);
                                }
                            }
                        }
                        c0911j = null;
                        if (c0911j == null) {
                        }
                    }
                    map = AbstractC1125G.m2232k0(arrayList);
                }
            }
        }
        Map.Entry entry2 = (Map.Entry) AbstractC1147p.m2301M0(AbstractC1147p.m2324j1(map.entrySet(), new C2133K(25)));
        String str9 = entry2 != null ? (String) entry2.getValue() : null;
        if (str9 == null) {
            C7045l m12323b = AbstractC8939a.m14907a("[\"'](https?://[^\"'\\s]+\\.m3u8[^\"'\\s]*)[\"']").m12323b(str2, 0);
            str9 = m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
            if (str9 == null) {
                return null;
            }
        }
        Pattern compile2 = Pattern.compile("[?&]sub=([^&]+)");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        Matcher matcher2 = compile2.matcher(str);
        AbstractC5444k.m9027g(matcher2, "matcher(...)");
        C7045l m6403k2 = AbstractC3488b.m6403k(matcher2, 0, str);
        if (m6403k2 == null || (str3 = (String) ((C1127I) m6403k2.m12317a()).get(1)) == null) {
            C7045l m12323b2 = AbstractC8939a.m14907a("subtitle\\s*=\\s*[\"']([^\"']+)[\"']").m12323b(str2, 0);
            str3 = m12323b2 != null ? (String) ((C1127I) m12323b2.m12317a()).get(1) : null;
        }
        if (str3 != null) {
            if (AbstractC7049p.m12354c1(str3)) {
                str3 = null;
            }
            if (str3 != null) {
                if (AbstractC7049p.m12341P0(str3, '%')) {
                    try {
                        str5 = URLDecoder.decode(str3, "UTF-8");
                    } catch (Throwable th2) {
                        str5 = AbstractC4759u.m7903z(th2);
                    }
                    if (!(str5 instanceof C0913l)) {
                        str3 = str5;
                    }
                    str3 = str3;
                }
                if (str3 != null) {
                    EnumC7048o enumC7048o = EnumC7048o.f28389n;
                    C7047n m14909c = AbstractC8939a.m14909c("_(?:sub|dub)_([a-z]{2,3})(?:[-_.]|$)");
                    String m12376y1 = AbstractC7049p.m12376y1('?', str3, str3);
                    C7045l m12323b3 = m14909c.m12323b(AbstractC7049p.m12375x1('/', m12376y1, m12376y1), 0);
                    if (m12323b3 != null && (str4 = (String) ((C1127I) m12323b3.m12317a()).get(1)) != null) {
                        str7 = str4.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(str7, "toLowerCase(...)");
                    }
                }
                return new C2709z9(str9, str3, str7);
            }
        }
        str3 = null;
        if (str3 != null) {
        }
        return new C2709z9(str9, str3, str7);
    }

    /* renamed from: G */
    public static WindowInsets m13576G(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, C1715z c1715z, WindowInsets windowInsets) {
        AbstractC5444k.m9028h(onApplyWindowInsetsListener, "onApplyWindowInsetsListener");
        WindowInsets onApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(c1715z, windowInsets);
        AbstractC5444k.m9027g(onApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
        return onApplyWindowInsets;
    }

    /* renamed from: H */
    public static List m13577H(String str) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12210w0(C7047n.m12321c(AbstractC8939a.m14909c("file\\s*:\\s*[\"']([^\"']+\\.vtt[^\"']*)[\"'][\\s\\S]{0,100}?label\\s*:\\s*[\"']([^\"']*)[\"']"), str), new C2601s(26)), C2219Q1.f8071t));
    }

    /* renamed from: I */
    public static ArrayList m13578I(String str) {
        int i8;
        C2191O1 c2191o1;
        Object obj;
        int i9;
        String str2;
        C7045l m12323b;
        String str3;
        String str4;
        String str5;
        C6434f m12318b;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        List m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(AbstractC8939a.m14909c("<div\\b[^>]*class=[\"'][^\"']*\\baitem\\b[^\"']*[\"'][^>]*>"), str));
        ArrayList arrayList = new ArrayList();
        Iterator it = m12199B0.iterator();
        while (true) {
            i8 = 0;
            if (!it.hasNext()) {
                break;
            }
            C7045l c7045l = (C7045l) it.next();
            Iterator it2 = m12199B0.iterator();
            while (true) {
                c2191o1 = null;
                str4 = null;
                str4 = null;
                c2191o1 = null;
                c2191o1 = null;
                c2191o1 = null;
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((C7045l) obj).m12318b().f25935m > c7045l.m12318b().f25935m) {
                    break;
                }
            }
            C7045l c7045l2 = (C7045l) obj;
            if (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) {
                i9 = c7045l.m12318b().f25935m + 5000;
                int length = str.length();
                if (i9 > length) {
                    i9 = length;
                }
            } else {
                i9 = m12318b.f25935m;
            }
            String substring = str.substring(c7045l.m12318b().f25935m, i9);
            AbstractC5444k.m9027g(substring, "substring(...)");
            EnumC7048o enumC7048o2 = EnumC7048o.f28389n;
            C7045l m12323b2 = AbstractC8939a.m14909c("href=[\"'](/watch/[^\"']+)[\"']").m12323b(substring, 0);
            if (m12323b2 != null && (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) != null && (m12323b = AbstractC8939a.m14909c("/watch/([a-z0-9][a-z0-9-]*)").m12323b(str2, 0)) != null && (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                C7045l m12323b3 = AbstractC8939a.m14909c("<a\\b[^>]*class=[\"'][^\"']*\\btitle\\b[^\"']*[\"'][^>]*>").m12323b(substring, 0);
                String m12319c = m12323b3 != null ? m12323b3.m12319c() : null;
                if (m12319c == null) {
                    m12319c = "";
                }
                String m4164d = AbstractC2017B9.m4164d(m12319c, "data-en");
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = AbstractC2017B9.m4164d(m12319c, "title");
                }
                if (AbstractC7049p.m12354c1(m4164d)) {
                    C7045l m12323b4 = AbstractC8939a.m14909c("<a\\b[^>]*class=[\"'][^\"']*\\btitle\\b[^\"']*[\"'][^>]*>([\\s\\S]*?)</a>").m12323b(substring, 0);
                    if (m12323b4 != null && (str5 = (String) ((C1127I) m12323b4.m12317a()).get(1)) != null) {
                        str4 = AbstractC2017B9.m4174n(str5);
                    }
                    m4164d = str4 != null ? str4 : "";
                }
                if (AbstractC7049p.m12354c1(m4164d)) {
                    m4164d = AbstractC7056w.m12389G0(str3, '-', ' ');
                }
                c2191o1 = new C2191O1(str3, m4164d);
            }
            if (c2191o1 != null) {
                arrayList.add(c2191o1);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (hashSet.add(((C2191O1) obj2).f7982a)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: J */
    public static ArrayList m13579J(String str) {
        C6434f m12318b;
        int i8 = 0;
        AbstractC5444k.m9028h(str, "html");
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(C7047n.m12321c(AbstractC8939a.m14909c("<[a-z0-9]+\\b[^>]*>"), str), new C2601s(25)));
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        for (Object obj : m12199B0) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C7045l c7045l = (C7045l) obj;
            C7047n c7047n = AbstractC2017B9.f7277a;
            String lowerCase = AbstractC2017B9.m4164d(c7045l.m12319c(), "data-id").toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            C7045l c7045l2 = (C7045l) AbstractC1147p.m2302N0(i10, m12199B0);
            String substring = str.substring(c7045l.m12318b().f25936n + 1, (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) ? str.length() : m12318b.f25935m);
            AbstractC5444k.m9027g(substring, "substring(...)");
            C6901l c6901l = new C6901l(C7047n.m12321c(AbstractC8939a.m14908b("<(?:span|div|li|a)\\b[^>]*\\bdata-video\\s*=\\s*([\"']).*?\\1[^>]*>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p)), substring));
            while (c6901l.hasNext()) {
                C7045l c7045l3 = (C7045l) c6901l.next();
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d(c7045l3.m12319c(), "data-video");
                if (!AbstractC7049p.m12354c1(m4164d) && AbstractC7049p.m12340O0(AbstractC2017B9.m4164d(c7045l3.m12319c(), "class"), "server", true)) {
                    String m4164d2 = AbstractC2017B9.m4164d(c7045l3.m12319c(), "data-name");
                    if (AbstractC7049p.m12354c1(m4164d2)) {
                        m4164d2 = AbstractC2017B9.m4164d(c7045l3.m12319c(), "title");
                    }
                    if (AbstractC7049p.m12354c1(m4164d2)) {
                        m4164d2 = "Server";
                    }
                    arrayList.add(new C2205P1(lowerCase, m4164d2, m4164d));
                }
            }
            i9 = i10;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C2205P1 c2205p1 = (C2205P1) obj2;
            StringBuilder m518s = AbstractC0203L.m518s(c2205p1.f8016a, ":");
            m518s.append(c2205p1.f8018c);
            if (hashSet.add(m518s.toString())) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: K */
    public static final void m13580K(ZipOutputStream zipOutputStream, String str, C3002A c3002a) {
        String str2;
        AbstractC5444k.m9028h(str, "description");
        String m12332D1 = AbstractC7049p.m12332D1(2000, AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC3080z.m5458b(str), WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "", false)).toString());
        if (!AbstractC7049p.m12354c1(m12332D1)) {
            zipOutputStream.putNextEntry(new ZipEntry("user-description.txt"));
            byte[] bytes = m12332D1.getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            zipOutputStream.write(bytes);
            zipOutputStream.closeEntry();
        }
        if (c3002a != null) {
            File file = c3002a.f10834a;
            if (file.isFile()) {
                long length = file.length();
                if (1 <= length && length < 5000001) {
                    String str3 = c3002a.f10835b;
                    int hashCode = str3.hashCode();
                    if (hashCode == -1487394660) {
                        if (str3.equals("image/jpeg")) {
                            str2 = "jpg";
                            zipOutputStream.putNextEntry(new ZipEntry("user-screenshot.".concat(str2)));
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 8192);
                            AbstractC5852a.m9683v(bufferedInputStream, zipOutputStream);
                            bufferedInputStream.close();
                            zipOutputStream.closeEntry();
                            return;
                        }
                        throw new IllegalStateException("Unsupported diagnostic screenshot");
                    }
                    if (hashCode == -1487018032) {
                        if (str3.equals("image/webp")) {
                            str2 = "webp";
                            zipOutputStream.putNextEntry(new ZipEntry("user-screenshot.".concat(str2)));
                            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file), 8192);
                            AbstractC5852a.m9683v(bufferedInputStream2, zipOutputStream);
                            bufferedInputStream2.close();
                            zipOutputStream.closeEntry();
                            return;
                        }
                        throw new IllegalStateException("Unsupported diagnostic screenshot");
                    }
                    if (hashCode == -879258763 && str3.equals("image/png")) {
                        str2 = "png";
                        zipOutputStream.putNextEntry(new ZipEntry("user-screenshot.".concat(str2)));
                        BufferedInputStream bufferedInputStream22 = new BufferedInputStream(new FileInputStream(file), 8192);
                        try {
                            AbstractC5852a.m9683v(bufferedInputStream22, zipOutputStream);
                            bufferedInputStream22.close();
                            zipOutputStream.closeEntry();
                            return;
                        } finally {
                        }
                    }
                    throw new IllegalStateException("Unsupported diagnostic screenshot");
                }
            }
            throw new IllegalArgumentException("Diagnostic screenshot exceeds the share limit");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        r4 = p174U3.AbstractC4759u.m7903z(r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [E6.l] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m13581L(String str, List list) {
        String str2;
        Iterator it = list.iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                return null;
            }
            String str3 = (String) it.next();
            AbstractC5444k.m9028h(str3, "literal");
            String quote = Pattern.quote(str3);
            AbstractC5444k.m9027g(quote, "quote(...)");
            String m8443n = AbstractC5147m.m8443n("[?&]", quote, "=([^&]+)");
            EnumC7048o enumC7048o = EnumC7048o.f28389n;
            AbstractC5444k.m9028h(m8443n, "pattern");
            Pattern compile = Pattern.compile(m8443n, C2792A.m5099a(2));
            AbstractC5444k.m9027g(compile, "compile(...)");
            AbstractC5444k.m9028h(str, "input");
            Matcher matcher = compile.matcher(str);
            AbstractC5444k.m9027g(matcher, "matcher(...)");
            C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, str);
            if (m6403k != null) {
                str2 = (String) ((C1127I) m6403k.m12317a()).get(1);
            }
        } while (str2 == null);
        String str4 = URLDecoder.decode(str2, StandardCharsets.UTF_8.name());
        if (!(str4 instanceof C0913l)) {
            str2 = str4;
        }
        return str2;
    }

    /* renamed from: M */
    public static final Long m13582M(InterfaceC3297L2 interfaceC3297L2, C5155q c5155q) {
        c5155q.m8506Y(-636594402);
        Long m5863d = AbstractC3305N2.m5863d(interfaceC3297L2);
        c5155q.m8506Y(5004770);
        boolean m8524i = c5155q.m8524i(interfaceC3297L2);
        Object m8497O = c5155q.m8497O();
        if (m8524i || m8497O == C5145l.f20694a) {
            m8497O = new C7963R3(interfaceC3297L2, null);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        Long l8 = interfaceC3297L2 instanceof C3285I2 ? (Long) AbstractC5157r.m8567V(m5863d, interfaceC3297L2, (InterfaceC5044e) m8497O, c5155q, 0).getValue() : null;
        c5155q.m8536q(false);
        return l8;
    }

    /* renamed from: N */
    public static final InterfaceC7738q m13583N(InterfaceC7738q interfaceC7738q, boolean z8) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        return z8 ? AbstractC6075a.m10201l(interfaceC7738q, 0.0f, 16, 0.0f, 0.0f, 13) : AbstractC6075a.m10201l(AbstractC7739r.m13358a(AbstractC0220b.m551m(interfaceC7738q), new C0213V(3, 3)), 0.0f, 8, 0.0f, 0.0f, 13);
    }

    /* renamed from: O */
    public static SharedPreferences m13584O(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (f33323k == null) {
                    f33323k = (SharedPreferences) m13585P(new CallableC5778b(0, context));
                }
                sharedPreferences = f33323k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }

    /* renamed from: P */
    public static Object m13585P(Callable callable) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* renamed from: a */
    public static final void m13586a(C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1921243965);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            final float intValue = AbstractC3682f.m6853f(c5155q) ? ((Number) AbstractC5157r.m8606z(C2880c2.f10206Z0, c5155q).getValue()).intValue() / 100.0f : 0.0f;
            InterfaceC7738q m10273b = AbstractC6100a.m10273b(AbstractC6079e.f24408c, new InterfaceC5045f() { // from class: Q4.t
                @Override // p186V6.InterfaceC5045f
                /* renamed from: e */
                public final Object mo360e(Object obj, Object obj2, Object obj3) {
                    InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj;
                    InterfaceC0996I interfaceC0996I = (InterfaceC0996I) obj2;
                    C6446a c6446a = (C6446a) obj3;
                    AbstractC5444k.m9028h(interfaceC0999L, "$this$layout");
                    AbstractC5444k.m9028h(interfaceC0996I, "measurable");
                    boolean m11057d = C6446a.m11057d(c6446a.f25979a);
                    float f8 = intValue;
                    long j8 = c6446a.f25979a;
                    int m9570M = m11057d ? AbstractC5779a.m9570M(C6446a.m11061h(j8) * f8) : 0;
                    int m9570M2 = C6446a.m11056c(j8) ? AbstractC5779a.m9570M(C6446a.m11060g(j8) * f8) : 0;
                    AbstractC1007U mo2100d = interfaceC0996I.mo2100d(AbstractC3489c.m6462h0(m9570M * (-2), j8, m9570M2 * (-2)));
                    return interfaceC0999L.mo1534l0((m9570M * 2) + mo2100d.f3638m, (m9570M2 * 2) + mo2100d.f3639n, C1119A.f3913m, new C3697u(mo2100d, m9570M, m9570M2, 0));
                }
            });
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10273b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3695s(c6928a, i8, 0);
        }
    }

    /* renamed from: b */
    public static final void m13587b(int i8, C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8509a0(-1745649343);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            Configuration configuration = (Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m16048O = AbstractC10102f.m16048O(AbstractC6079e.m10221l(c7735n, 1));
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m16048O);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            InterfaceC7738q m10219j = AbstractC6079e.m10219j(c7735n, configuration.screenWidthDp, configuration.screenHeightDp);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3518i(5);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C3518i(6);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            AbstractC6102a.m10280a(interfaceC5042c, m10219j, (InterfaceC5042c) m507h, null, c5155q2, 3078, 20);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 6);
        }
    }

    /* renamed from: c */
    public static final void m13588c(InterfaceC7738q interfaceC7738q, C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-2105228848);
        if ((((c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3112I c3112i = C3112I.f11142a;
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c3112i);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0203L.m521v(6, c5155q, c6928a, true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0140n(interfaceC7738q, c6928a, i8, 2);
        }
    }

    /* renamed from: d */
    public static final void m13589d(C0183B c0183b, C5155q c5155q, int i8) {
        Integer num;
        AbstractC5444k.m9028h(c0183b, "<this>");
        c5155q.m8509a0(346258682);
        if ((i8 & 1) == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(AbstractC3305N2.f11886e, c5155q);
            Long m13582M = m13582M((InterfaceC3297L2) m8606z.getValue(), c5155q);
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Sleep timer");
            ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(0), AbstractC3305N2.f11882a);
            InterfaceC3297L2 interfaceC3297L2 = (InterfaceC3297L2) m8606z.getValue();
            AbstractC5444k.m9028h(interfaceC3297L2, "state");
            boolean equals = interfaceC3297L2.equals(C3293K2.f11843a);
            C3289J2 c3289j2 = C3289J2.f11838a;
            if (equals) {
                num = 0;
            } else if (interfaceC3297L2 instanceof C3285I2) {
                num = Integer.valueOf(((C3285I2) interfaceC3297L2).f11830a);
            } else {
                if (!interfaceC3297L2.equals(c3289j2)) {
                    throw new C0907f();
                }
                num = null;
            }
            Integer valueOf = Integer.valueOf(num != null ? num.intValue() : -1);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C8103g2(21);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = C7955Q3.f33235u;
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            AbstractC4537L.m7590h(m2317c1, valueOf, interfaceC5042c, (InterfaceC5042c) ((AbstractC5442i) m507h), null, false, c5155q, 200064, 16);
            boolean m9023c = AbstractC5444k.m9023c((InterfaceC3297L2) m8606z.getValue(), c3289j2);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C8103g2(22);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7599e("Pause at the end of this episode", m9023c, (InterfaceC5042c) m8497O2, null, null, false, c5155q, 390, 56);
            if (m13582M != null) {
                c5155q.m8506Y(2042144026);
                AbstractC4537L.m7584b(0, 2, c5155q, null, "Pauses in ".concat(AbstractC3265D2.m5773D(m13582M.longValue())));
                c5155q.m8536q(false);
            } else if (AbstractC5444k.m9023c((InterfaceC3297L2) m8606z.getValue(), c3289j2)) {
                c5155q.m8506Y(2042148103);
                AbstractC4537L.m7584b(6, 2, c5155q, null, "Pauses when this episode ends, and the next one won't start");
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1117838296);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3872d(c0183b, i8, 5);
        }
    }

    /* renamed from: e */
    public static final void m13590e(InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        boolean z8;
        C3617M c3617m;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-441509814);
        if ((((c5155q2.m8520g(interfaceC7738q) ? 4 : 2) | i8) & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
            Long m13582M = m13582M((InterfaceC3297L2) AbstractC5157r.m8606z(AbstractC3305N2.f11886e, c5155q2).getValue(), c5155q2);
            if (m13582M == null) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C3857a(interfaceC7738q, i8, 6);
                    return;
                }
                return;
            }
            long longValue = m13582M.longValue();
            if (longValue > 60000) {
                C5154p0 m8541v2 = c5155q2.m8541v();
                if (m8541v2 != null) {
                    m8541v2.f20721d = new C3857a(interfaceC7738q, i8, 7);
                    return;
                }
                return;
            }
            boolean m6847i = ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6847i();
            C1522f m3266b = AbstractC1523g.m3266b(m6847i ? 12 : 10);
            String m8443n = AbstractC5147m.m8443n("Sleep timer pauses in ", AbstractC3265D2.m5773D(longValue), m6847i ? "" : " · Tap for 15 more min");
            long j8 = C10548x.f44717e;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(interfaceC7738q, m3266b), C10548x.m17061c(0.62f, C10548x.f44714b), AbstractC10513V.f44630a), 1, C10548x.m17061c(0.18f, j8), m3266b);
            c5155q2.m8506Y(910852910);
            C5112U c5112u = C5145l.f20694a;
            if (m6847i) {
                z8 = false;
            } else {
                c5155q2.m8506Y(1849434622);
                Object m8497O = c5155q2.m8497O();
                if (m8497O == c5112u) {
                    m8497O = new C6365P(16);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                z8 = false;
                interfaceC7738q2 = AbstractC6065a.m10179e(interfaceC7738q2, false, null, null, (InterfaceC5040a) m8497O, 7);
            }
            c5155q2.m8536q(z8);
            InterfaceC7738q mo483j = m16044K.mo483j(interfaceC7738q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C8103g2(20);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(z8);
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC3225m.m5612a(mo483j, z8, (InterfaceC5042c) m8497O2), m6847i ? 14 : 11, m6847i ? 6 : 5);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, z8);
            int i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            if (m6847i) {
                c5155q2.m8506Y(-502251430);
                c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16152m;
            } else {
                c5155q2.m8506Y(-502250117);
                c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
            }
            c5155q2.m8536q(z8);
            AbstractC4237E3.m7395b(m8443n, null, C10548x.m17061c(0.92f, j8), 0L, C4871t.f19473t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 196992, 0, 65498);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v3 = c5155q2.m8541v();
        if (m8541v3 != null) {
            m8541v3.f20721d = new C3857a(interfaceC7738q, i8, 8);
        }
    }

    /* renamed from: f */
    public static final void m13591f(C5973a1 c5973a1, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5042c, "onValueChange");
        AbstractC5444k.m9028h(interfaceC5040a, "onNext");
        AbstractC5444k.m9028h(interfaceC5040a2, "onDone");
        AbstractC5444k.m9028h(interfaceC5040a3, "onCancel");
        c5155q.m8509a0(1454568241);
        int i9 = i8 | (c5155q.m8520g(c5973a1) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a3) ? 16384 : 8192);
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3699w m11594a = AbstractC6567a.m11594a(c5155q);
            c5155q.m8506Y(5004770);
            Object obj = c5973a1.f23694a;
            boolean m8520g = c5155q.m8520g(obj);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8520g || m8497O == obj2) {
                m8497O = AbstractC0203L.m520u(c5155q);
            }
            c5155q.m8536q(false);
            AbstractC6463r.m11186f(interfaceC5040a3, new C7388o(3), AbstractC6929b.m12224b(767091450, new C5968Y0(c5973a1, interfaceC5042c, interfaceC5040a, interfaceC5040a2, (C10257p) m8497O, m11594a, 1), c5155q), c5155q, ((i9 >> 12) & 14) | 432, 0);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(m11594a);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj2) {
                m8497O2 = new C5970Z0(m11594a, null);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q, obj);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4787l(c5973a1, interfaceC5042c, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, i8, 4);
        }
    }

    /* renamed from: g */
    public static final long m13592g(float f8, boolean z8) {
        return ((z8 ? 1L : 0L) & 4294967295L) | (Float.floatToIntBits(f8) << 32);
    }

    /* renamed from: h */
    public static final String m13593h(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        sb.append(": ".concat(str));
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: i */
    public static final long m13594i(C1860h0 c1860h0, C10334d c10334d, C10334d c10334d2, int i8) {
        long m13607v = m13607v(c1860h0, c10334d, i8);
        if (C3616L.m6717b(m13607v)) {
            return C3616L.f13119b;
        }
        long m13607v2 = m13607v(c1860h0, c10334d2, i8);
        if (C3616L.m6717b(m13607v2)) {
            return C3616L.f13119b;
        }
        int i9 = (int) (m13607v >> 32);
        int i10 = (int) (m13607v2 & 4294967295L);
        return AbstractC3489c.m6471m(Math.min(i9, i9), Math.max(i10, i10));
    }

    /* renamed from: j */
    public static final boolean m13595j(C3613I c3613i, int i8) {
        int m6703f = c3613i.m6703f(i8);
        return i8 == c3613i.m6706i(m6703f) || i8 == c3613i.m6702e(m6703f, false) ? c3613i.m6707j(i8) != c3613i.m6698a(i8) : c3613i.m6698a(i8) != c3613i.m6698a(i8 - 1);
    }

    /* renamed from: k */
    public static final int m13596k(String str) {
        return (AbstractC7049p.m12373v1('?', str, "").length() > 0 ? 2 : 0) + (AbstractC7056w.m12383A0(AbstractC7049p.m12376y1('?', str, str), ".m3u8", true) ? 1 : 0);
    }

    /* renamed from: l */
    public static void m13597l(Throwable th, Throwable th2) {
        AbstractC5444k.m9028h(th, "<this>");
        AbstractC5444k.m9028h(th2, "exception");
        if (th != th2) {
            Integer num = AbstractC3564a.f12928a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = AbstractC3475a.f12589a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    /* renamed from: m */
    public static IntStream m13598m(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    /* renamed from: n */
    public static IntStream m13599n(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    /* renamed from: o */
    public static C4977g m13600o(String str, boolean z8) {
        Object obj;
        List list = z8 ? C4977g.f20052d : C4977g.f20051c;
        new C4977g(list);
        if (str == null || AbstractC7049p.m12354c1(str)) {
            return new C4977g(list);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{','}, 0, 6);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m12369r1, 10));
        Iterator it = m12369r1.iterator();
        while (it.hasNext()) {
            AbstractC0165m.m382E((String) it.next(), arrayList2);
        }
        int size = arrayList2.size();
        int i8 = 0;
        while (true) {
            Object obj2 = null;
            if (i8 >= size) {
                break;
            }
            Object obj3 = arrayList2.get(i8);
            i8++;
            String str2 = (String) obj3;
            boolean m12391I0 = AbstractC7056w.m12391I0(str2, "-", false);
            C5004p c5004p = EnumC5007q.f20255p;
            String m12363l1 = AbstractC7049p.m12363l1(str2, "-");
            c5004p.getClass();
            Iterator it2 = EnumC5007q.f20254A.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (AbstractC5444k.m9023c(((EnumC5007q) next).f20266m, m12363l1)) {
                    obj2 = next;
                    break;
                }
            }
            EnumC5007q enumC5007q = (EnumC5007q) obj2;
            if (enumC5007q != null && !arrayList.contains(enumC5007q)) {
                arrayList.add(enumC5007q);
                if (m12391I0) {
                    linkedHashSet.add(enumC5007q);
                }
            }
        }
        int i9 = 0;
        for (Object obj4 : list) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            EnumC5007q enumC5007q2 = (EnumC5007q) obj4;
            if (!arrayList.contains(enumC5007q2)) {
                List subList = list.subList(0, i9);
                ListIterator listIterator = subList.listIterator(subList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (arrayList.contains((EnumC5007q) obj)) {
                        break;
                    }
                }
                EnumC5007q enumC5007q3 = (EnumC5007q) obj;
                arrayList.add(enumC5007q3 == null ? 0 : arrayList.indexOf(enumC5007q3) + 1, enumC5007q2);
            }
            i9 = i10;
        }
        return new C4977g(arrayList, linkedHashSet);
    }

    /* renamed from: p */
    public static List m13601p(String str) {
        AbstractC5444k.m9028h(str, "embed");
        String m13581L = m13581L(str, AbstractC1148q.m2345h0("sub", "caption_1", "c1_file", "sub_file", "subtitle"));
        C1157z c1157z = C1157z.f3959m;
        if (m13581L == null || (!AbstractC7056w.m12391I0(m13581L, "http://", false) && !AbstractC7056w.m12391I0(m13581L, "https://", false))) {
            return c1157z;
        }
        String m13581L2 = m13581L(str, AbstractC1148q.m2345h0("sub_1", "c1_label", "caption_label"));
        if (m13581L2 == null) {
            m13581L2 = "English";
        }
        String str2 = m13581L2;
        return AbstractC4759u.m7871M(new SubtitleItem(m13581L, str2, m13573D(str2), (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
    }

    /* renamed from: q */
    public static String m13602q(String str) {
        String str2;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        Iterator it = AbstractC1148q.m2345h0(AbstractC8939a.m14909c("const\\s+src\\s*=\\s*[\"']([^\"']+\\.m3u8[^\"']*)[\"']"), AbstractC8939a.m14909c("(?:[\"']file[\"']|file)\\s*:\\s*[\"']([^\"']+\\.m3u8[^\"']*)[\"']")).iterator();
        do {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            C7045l m12323b = ((C7047n) it.next()).m12323b(str, 0);
            if (m12323b != null) {
                str2 = (String) ((C1127I) m12323b.m12317a()).get(1);
            }
        } while (str2 == null);
        return str2 != null ? AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC2017B9.m4166f(str2), "\\u0026", "&", true), "\\/", "/", false) : (String) AbstractC1147p.m2301M0(AbstractC2017B9.m4168h(str));
    }

    /* renamed from: r */
    public static C1591c m13603r(Locale locale) {
        if (C1591c.f5611e == null) {
            C1591c c1591c = new C1591c(0);
            c1591c.f5615d = BreakIterator.getCharacterInstance(locale);
            C1591c.f5611e = c1591c;
        }
        C1591c c1591c2 = C1591c.f5611e;
        AbstractC5444k.m9026f(c1591c2, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
        return c1591c2;
    }

    /* renamed from: s */
    public static final C11428g m13604s() {
        C11428g c11428g = f33318f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(7.41f, 15.41f));
        arrayList.add(new C11435n(12.0f, 10.83f));
        arrayList.add(new C11443v(4.59f, 4.58f));
        arrayList.add(new C11435n(18.0f, 14.0f));
        arrayList.add(new C11443v(-6.0f, -6.0f));
        arrayList.add(new C11443v(-6.0f, 6.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f33318f = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static final int m13605t(C3634o c3634o, long j8, InterfaceC1614j1 interfaceC1614j1) {
        float mo2835f = interfaceC1614j1 != null ? interfaceC1614j1.mo2835f() : 0.0f;
        int m6756c = c3634o.m6756c(C10333c.m16534g(j8));
        if (C10333c.m16534g(j8) < c3634o.m6757d(m6756c) - mo2835f || C10333c.m16534g(j8) > c3634o.m6755b(m6756c) + mo2835f || C10333c.m16533f(j8) < (-mo2835f) || C10333c.m16533f(j8) > c3634o.f13173d + mo2835f) {
            return -1;
        }
        return m6756c;
    }

    /* renamed from: u */
    public static final C11428g m13606u() {
        C11428g c11428g = f33313a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 19.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8410n(7.0f);
        c5144k0.m8420x(3.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8407k(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8421y(-7.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(7.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 3.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(3.59f);
        c5144k0.m8412p(-9.83f, 9.83f);
        c5144k0.m8412p(1.41f, 1.41f);
        c5144k0.m8411o(19.0f, 6.41f);
        c5144k0.m8420x(10.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8420x(3.0f);
        c5144k0.m8410n(-7.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f33313a = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static final long m13607v(C1860h0 c1860h0, C10334d c10334d, int i8) {
        C1825P0 m3921d = c1860h0.m3921d();
        C3634o c3634o = m3921d != null ? m3921d.f6542a.f13106b : null;
        InterfaceC1041r m3920c = c1860h0.m3920c();
        return (c3634o == null || m3920c == null) ? C3616L.f13119b : c3634o.m6759f(c10334d.m16548i(m3920c.mo2094s(0L)), i8, C3611G.f13094b);
    }

    /* renamed from: w */
    public static final C3625f m13608w(C5176B c5176b) {
        C3625f c3625f = c5176b.f20867a;
        c3625f.getClass();
        long j8 = c5176b.f20868b;
        return c3625f.subSequence(C3616L.m6720e(j8), C3616L.m6719d(j8));
    }

    /* renamed from: x */
    public static final C3625f m13609x(C5176B c5176b, int i8) {
        C3625f c3625f = c5176b.f20867a;
        long j8 = c5176b.f20868b;
        return c3625f.subSequence(C3616L.m6719d(j8), Math.min(C3616L.m6719d(j8) + i8, c5176b.f20867a.f13147m.length()));
    }

    /* renamed from: y */
    public static final C3625f m13610y(C5176B c5176b, int i8) {
        C3625f c3625f = c5176b.f20867a;
        long j8 = c5176b.f20868b;
        return c3625f.subSequence(Math.max(0, C3616L.m6720e(j8) - i8), C3616L.m6720e(j8));
    }

    /* renamed from: z */
    public static boolean m13611z() {
        return Build.VERSION.SDK_INT >= 26;
    }
}
