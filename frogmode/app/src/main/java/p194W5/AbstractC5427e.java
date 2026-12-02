package p194W5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.lazy.layout.AbstractC6082c;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import com.anilili.data.model.AnimeStat;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaListGroup;
import com.anilili.data.model.Viewer;
import com.anilili.data.model.ViewerStatistics;
import com.google.android.gms.cast.framework.media.internal.ResourceProvider;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import p004A3.C0137k;
import p008B.AbstractC0203L;
import p008B.C0253r0;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0232h;
import p026D.C0488K;
import p026D.C0492O;
import p026D.C0499g;
import p026D.C0500h;
import p026D.C0501i;
import p026D.C0509q;
import p026D.C0510r;
import p026D.C0514v;
import p035E.AbstractC0653J;
import p039E4.C0818V;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1326d;
import p070I0.AbstractC1652w0;
import p071I1.AbstractC1687Z;
import p091K4.C2133K;
import p091K4.C2490k0;
import p091K4.C2504l0;
import p091K4.C2518m0;
import p091K4.C2532n0;
import p091K4.C2546o0;
import p091K4.C2601s;
import p091K4.EnumC2387c9;
import p093K6.C2715b;
import p100L4.EnumC2947w;
import p102L6.EnumC2975a;
import p109M4.C3004B;
import p109M4.C3006C;
import p109M4.C3008D;
import p109M4.InterfaceC3009E;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p133P4.C3518i;
import p137Q0.C3612H;
import p137Q0.C3613I;
import p137Q0.C3615K;
import p137Q0.C3616L;
import p150R4.AbstractC3923n0;
import p150R4.C3933p0;
import p153R7.AbstractC4002a;
import p158S3.AbstractC4044c;
import p158S3.AbstractC4051j;
import p158S3.C4043b;
import p158S3.InterfaceC4045d;
import p167T4.C4556c0;
import p167T4.C4562f0;
import p174U3.AbstractC4759u;
import p180V0.C4847B;
import p180V0.C4871t;
import p180V0.C4876y;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p205X7.AbstractC5693p;
import p205X7.C5683f;
import p228a5.C5946N;
import p228a5.C5947N0;
import p235b1.EnumC6306h;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p249c7.InterfaceC6564c;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p311j5.AbstractC8939a;
import p333m0.AbstractC10102f;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;
import p359p0.C10525d0;
import p359p0.C10548x;
import p359p0.InterfaceC10501I;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11431j;
import p408v0.C11436o;
import p408v0.C11440s;
import p408v0.C11444w;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;
import p432y.C12025m;
import p432y.EnumC11999d0;

/* renamed from: W5.e */
/* loaded from: classes3.dex */
public abstract class AbstractC5427e {

    /* renamed from: a */
    public static ClassLoader f22071a;

    /* renamed from: b */
    public static Thread f22072b;

    /* renamed from: c */
    public static C11428g f22073c;

    /* renamed from: d */
    public static C11428g f22074d;

    /* renamed from: e */
    public static C11428g f22075e;

    /* renamed from: f */
    public static C11428g f22076f;

    /* renamed from: g */
    public static C11428g f22077g;

    /* renamed from: h */
    public static C11428g f22078h;

    /* renamed from: i */
    public static C11428g f22079i;

    /* renamed from: j */
    public static C11428g f22080j;

    /* renamed from: k */
    public static C11428g f22081k;

    /* renamed from: l */
    public static C11428g f22082l;

    public AbstractC5427e(AbstractC1687Z abstractC1687Z) {
        AbstractC5444k.m9028h(abstractC1687Z, "operation");
    }

    /* renamed from: A */
    public static int m8889A(int i8, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            if (((Number) obj).intValue() > 0) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty() && i8 > 0) {
            int intValue = ((Number) AbstractC1147p.m2314Z0(arrayList2)).intValue();
            int intValue2 = ((Number) AbstractC1147p.m2311W0(arrayList2)).intValue();
            if (intValue > i8 || (intValue > 1 && (intValue2 - intValue) + 1 >= i8)) {
                return intValue - 1;
            }
        }
        return 0;
    }

    /* renamed from: B */
    public static Integer m8890B(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19051h(abstractC11841E);
        }
        return null;
    }

    /* renamed from: C */
    public static boolean m8891C(String str) {
        return AbstractC7049p.m12340O0(str, "cf_chl", true) || AbstractC7049p.m12340O0(str, "challenges.cloudflare.com", true) || AbstractC7049p.m12340O0(str, "Just a moment", true);
    }

    /* renamed from: D */
    public static boolean m8892D(String str) {
        C4043b c4043b = AbstractC4051j.f14829a;
        Set<InterfaceC4045d> unmodifiableSet = Collections.unmodifiableSet(AbstractC4044c.f14821c);
        HashSet hashSet = new HashSet();
        for (InterfaceC4045d interfaceC4045d : unmodifiableSet) {
            if (((AbstractC4044c) interfaceC4045d).f14822a.equals(str)) {
                hashSet.add(interfaceC4045d);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature ".concat(str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            AbstractC4044c abstractC4044c = (AbstractC4044c) ((InterfaceC4045d) it.next());
            if (abstractC4044c.mo7212a() || abstractC4044c.mo7213b()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: F */
    public static ArrayList m8893F(AbstractC11857n abstractC11857n) {
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("list") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null) {
                arrayList.add(c11869z2);
            }
        }
        return arrayList;
    }

    /* renamed from: G */
    public static final EnumC2387c9 m8894G(int i8, Integer num, String str) {
        return i8 < 1 ? EnumC2387c9.f8652m : AbstractC5444k.m9023c(str, "COMPLETED") ? EnumC2387c9.f8655p : (num == null || i8 > num.intValue()) ? EnumC2387c9.f8656q : EnumC2387c9.f8654o;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: H */
    public static Integer m8895H(String str) {
        char c6;
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1118317585:
                if (str.equals("REPEAT_ALL_AND_SHUFFLE")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -962896020:
                if (str.equals("REPEAT_SINGLE")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 1645938909:
                if (str.equals("REPEAT_ALL")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 1645952171:
                if (str.equals("REPEAT_OFF")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        if (c6 == 0) {
            return 0;
        }
        if (c6 == 1) {
            return 1;
        }
        if (c6 != 2) {
            return c6 != 3 ? null : 3;
        }
        return 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0199, code lost:
    
        if (r7.equals("watching") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01c3, code lost:
    
        r7 = "Watching";
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01a2, code lost:
    
        if (r7.equals("4") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ae, code lost:
    
        if (r7.equals("3") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d8, code lost:
    
        r7 = "On-Hold";
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b7, code lost:
    
        if (r7.equals("2") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e4, code lost:
    
        r7 = "Completed";
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c0, code lost:
    
        if (r7.equals("1") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01cc, code lost:
    
        if (r7.equals("onhold") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d5, code lost:
    
        if (r7.equals("on-hold") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01e1, code lost:
    
        if (r7.equals("completed") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0190, code lost:
    
        if (r7.equals("dropped") == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a5, code lost:
    
        r7 = "Dropped";
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1326d m8896I(byte[] bArr) {
        String m8908U;
        Integer m12394L0;
        int i8;
        String str;
        String obj;
        Integer m12394L02;
        if (bArr.length > 16777216) {
            throw new IllegalArgumentException("The MAL export is larger than the 16 MB safety limit.");
        }
        if (bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117) {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(8192, 33554432));
                byte[] bArr2 = new byte[8192];
                int i9 = 0;
                while (true) {
                    int read = gZIPInputStream.read(bArr2);
                    if (read < 0) {
                        bArr = byteArrayOutputStream.toByteArray();
                        AbstractC5444k.m9027g(bArr, "toByteArray(...)");
                        gZIPInputStream.close();
                        break;
                    }
                    i9 += read;
                    if (i9 > 33554432) {
                        throw new IllegalArgumentException("The expanded MAL export is larger than the 32 MB safety limit.");
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
            } finally {
            }
        }
        for (byte b8 : bArr) {
            if (b8 == 0) {
                throw new IllegalArgumentException("Unsupported MyAnimeList XML encoding");
            }
        }
        String str2 = new String(bArr, AbstractC7034a.f28354c);
        Locale locale = Locale.US;
        AbstractC5444k.m9027g(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
        if (AbstractC7049p.m12340O0(upperCase, "<!DOCTYPE", false) || AbstractC7049p.m12340O0(upperCase, "<!ENTITY", false)) {
            throw new IllegalArgumentException("MyAnimeList exports with document type or entity declarations are not supported");
        }
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        try {
            newInstance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        try {
            newInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        } catch (Throwable th2) {
            AbstractC4759u.m7903z(th2);
        }
        try {
            newInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (Throwable th3) {
            AbstractC4759u.m7903z(th3);
        }
        try {
            newInstance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        } catch (Throwable th4) {
            AbstractC4759u.m7903z(th4);
        }
        try {
            newInstance.setXIncludeAware(false);
        } catch (Throwable th5) {
            AbstractC4759u.m7903z(th5);
        }
        newInstance.setExpandEntityReferences(false);
        newInstance.setNamespaceAware(false);
        newInstance.setValidating(false);
        Document parse = newInstance.newDocumentBuilder().parse(new ByteArrayInputStream(bArr));
        Element documentElement = parse.getDocumentElement();
        if (!AbstractC5444k.m9023c(documentElement != null ? documentElement.getTagName() : null, "myanimelist")) {
            throw new IllegalArgumentException("Not a MyAnimeList export file");
        }
        NodeList elementsByTagName = parse.getElementsByTagName("anime");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C1326d m7859A = AbstractC4759u.m7859A();
        int length = elementsByTagName.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            Node item = elementsByTagName.item(i10);
            Element element = item instanceof Element ? (Element) item : null;
            if (element != null && (m8908U = m8908U(element, "series_animedb_id")) != null && (m12394L0 = AbstractC7056w.m12394L0(m8908U)) != null) {
                if (m12394L0.intValue() <= 0) {
                    m12394L0 = null;
                }
                if (m12394L0 != null) {
                    int intValue = m12394L0.intValue();
                    if (linkedHashSet.add(m12394L0)) {
                        String m8908U2 = m8908U(element, "series_title");
                        if (m8908U2 == null) {
                            m8908U2 = "";
                        }
                        String m8908U3 = m8908U(element, "my_watched_episodes");
                        if (m8908U3 == null || (m12394L02 = AbstractC7056w.m12394L0(m8908U3)) == null || (i8 = m12394L02.intValue()) < 0) {
                            i8 = 0;
                        }
                        String m8908U4 = m8908U(element, "my_status");
                        if (m8908U4 == null || (obj = AbstractC7049p.m12333E1(m8908U4).toString()) == null) {
                            str = null;
                        } else {
                            Locale locale2 = Locale.US;
                            str = AbstractC7056w.m12388F0(AbstractC0203L.m516q(locale2, "US", obj, locale2, "toLowerCase(...)"), " ", "", false);
                        }
                        if (str != null) {
                            switch (str.hashCode()) {
                                case -1402931637:
                                    break;
                                case -1372333075:
                                    break;
                                case -1012335842:
                                    break;
                                case 49:
                                    break;
                                case 50:
                                    break;
                                case 51:
                                    break;
                                case 52:
                                    break;
                                case 545156275:
                                    break;
                                case 1925736384:
                                    break;
                            }
                            m7859A.add(new C0818V(intValue, i8, m8908U2, r7));
                        }
                        String str3 = "Plan to Watch";
                        m7859A.add(new C0818V(intValue, i8, m8908U2, str3));
                    }
                }
            }
        }
        return AbstractC4759u.m7898t(m7859A);
    }

    /* renamed from: J */
    public static final InterfaceC7738q m8897J(InterfaceC7738q interfaceC7738q, C4556c0 c4556c0) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        return c4556c0 == null ? interfaceC7738q : AbstractC7739r.m13358a(interfaceC7738q, new C3933p0(4, c4556c0));
    }

    /* renamed from: K */
    public static final C4556c0 m8898K(C5155q c5155q) {
        c5155q.m8506Y(-2104883943);
        boolean m7114d = AbstractC3923n0.m7114d(EnumC2947w.f10648t, c5155q);
        Activity m6308M = AbstractC3487a.m6308M((Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b));
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        Object obj = C5145l.f20694a;
        if (m8497O == obj) {
            m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        c5155q.m8536q(false);
        Boolean valueOf = Boolean.valueOf(m7114d);
        c5155q.m8506Y(-1746271574);
        boolean m8522h = c5155q.m8522h(m7114d) | c5155q.m8524i(m6308M);
        Object m8497O2 = c5155q.m8497O();
        if (m8522h || m8497O2 == obj) {
            m8497O2 = new C4562f0(m7114d, m6308M, interfaceC5122Z, null);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        AbstractC5157r.m8586h(valueOf, m6308M, (InterfaceC5044e) m8497O2, c5155q);
        C4556c0 c4556c0 = (C4556c0) interfaceC5122Z.getValue();
        c5155q.m8536q(false);
        return c4556c0;
    }

    /* renamed from: L */
    public static final C3615K m8899L(C5155q c5155q) {
        InterfaceC4859h interfaceC4859h = (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i);
        InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
        EnumC6458m enumC6458m = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
        boolean m8520g = c5155q.m8520g(interfaceC4859h) | c5155q.m8520g(interfaceC6447b) | c5155q.m8520g(enumC6458m) | c5155q.m8516e(8);
        Object m8497O = c5155q.m8497O();
        if (m8520g || m8497O == C5145l.f20694a) {
            m8497O = new C3615K(interfaceC4859h, interfaceC6447b, enumC6458m);
            c5155q.m8525i0(m8497O);
        }
        return (C3615K) m8497O;
    }

    /* renamed from: M */
    public static boolean m8900M(String str, String str2) {
        if (str == null || AbstractC7049p.m12354c1(str) || str2 == null || AbstractC7049p.m12354c1(str2)) {
            return true;
        }
        return m8901N(str).equals(m8901N(str2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        if (r1.equals("TV") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        return "TV";
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r1.equals("TV_SHORT") == false) goto L25;
     */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String m8901N(String str) {
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
        String m12389G0 = AbstractC7056w.m12389G0(upperCase, ' ', '_');
        switch (m12389G0.hashCode()) {
            case -2113236897:
                break;
            case -1290482535:
                if (m12389G0.equals("SPECIAL")) {
                    return "SHORT";
                }
                String upperCase2 = str.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase2, "toUpperCase(...)");
                return upperCase2;
            case 2690:
                break;
            case 78402:
                if (m12389G0.equals("ONA")) {
                    return "SHORT";
                }
                String upperCase22 = str.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase22, "toUpperCase(...)");
                return upperCase22;
            case 78650:
                if (m12389G0.equals("OVA")) {
                    return "SHORT";
                }
                String upperCase222 = str.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase222, "toUpperCase(...)");
                return upperCase222;
            case 73549584:
                if (m12389G0.equals("MOVIE")) {
                    return "MOVIE";
                }
                String upperCase2222 = str.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase2222, "toUpperCase(...)");
                return upperCase2222;
            default:
                String upperCase22222 = str.toUpperCase(locale);
                AbstractC5444k.m9027g(upperCase22222, "toUpperCase(...)");
                return upperCase22222;
        }
    }

    /* renamed from: O */
    public static List m8902O(String str) {
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(AbstractC8939a.m14909c("<a\\b[^>]*\\bdata-search-item\\b[^>]*>[\\s\\S]*?</a>"), str), new C2601s(5)), C2504l0.f9049t));
    }

    /* renamed from: P */
    public static C2546o0 m8903P(String str, List list) {
        Object obj;
        Object obj2;
        List list2 = list;
        Iterator it = list2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((C2546o0) obj2).f9191a.equals(str)) {
                break;
            }
        }
        C2546o0 c2546o0 = (C2546o0) obj2;
        if (c2546o0 != null) {
            return c2546o0;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (AbstractC7056w.m12383A0(((C2546o0) next).f9192b, str.equals("dub") ? "/eng" : "/jpn", false)) {
                obj = next;
                break;
            }
        }
        return (C2546o0) obj;
    }

    /* renamed from: Q */
    public static ArrayList m8904Q(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "root");
        ArrayList m8893F = m8893F(abstractC11857n);
        ArrayList arrayList = new ArrayList();
        int size = m8893F.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m8893F.get(i9);
            i9++;
            C11869z c11869z = (C11869z) obj;
            String m8906S = m8906S("lang", c11869z);
            C2546o0 c2546o0 = null;
            if (m8906S != null) {
                String lowerCase = m8906S.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String m8906S2 = m8906S("id", c11869z);
                if (m8906S2 != null) {
                    c2546o0 = new C2546o0(lowerCase, m8906S2);
                }
            }
            if (c2546o0 != null) {
                arrayList.add(c2546o0);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (hashSet.add(((C2546o0) obj2).f9192b)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* renamed from: R */
    public static boolean m8905R(Context context) {
        ApplicationInfo applicationInfo;
        Intent putExtra = new Intent().addFlags(268435456).setAction("com.android.settings.panel.action.MEDIA_OUTPUT").putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName());
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(putExtra, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(putExtra);
                return true;
            }
        }
        return false;
    }

    /* renamed from: S */
    public static String m8906S(String str, C11869z c11869z) {
        String m19048e;
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null || (m19048e = AbstractC11858o.m19048e(abstractC11841E)) == null || AbstractC7049p.m12354c1(m19048e)) {
            return null;
        }
        return m19048e;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0038  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m8907T(int i8, Object obj, C4876y c4876y, C4871t c4871t, int i9) {
        boolean z8;
        boolean z9;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        int i10 = 2;
        boolean z10 = false;
        if ((i8 == 1 || i8 == 2) && !AbstractC5444k.m9023c(c4876y.f19483b, c4871t)) {
            C4871t c4871t2 = C4871t.f19469p;
            if (c4871t.compareTo(c4871t2) >= 0 && AbstractC5444k.m9029i(c4876y.f19483b.f19477m, c4871t2.f19477m) < 0) {
                z8 = true;
                if (i8 != 1 || i8 == 3) {
                    c4876y.getClass();
                    if (i9 != 0) {
                        z9 = true;
                        if (z9 && !z8) {
                            return obj;
                        }
                        if (Build.VERSION.SDK_INT >= 28) {
                            int i11 = z8 ? c4871t.f19477m : c4876y.f19483b.f19477m;
                            if (z9) {
                                z10 = i9 == 1;
                            } else {
                                c4876y.getClass();
                            }
                            return C4847B.f19422a.m8026a((Typeface) obj, i11, z10);
                        }
                        boolean z11 = z9 && i9 == 1;
                        if (z11 && z8) {
                            i10 = 3;
                        } else if (z8) {
                            i10 = 1;
                        } else if (!z11) {
                            i10 = 0;
                        }
                        return Typeface.create((Typeface) obj, i10);
                    }
                }
                z9 = false;
                if (z9) {
                }
                if (Build.VERSION.SDK_INT >= 28) {
                }
            }
        }
        z8 = false;
        if (i8 != 1) {
        }
        c4876y.getClass();
        if (i9 != 0) {
        }
        z9 = false;
        if (z9) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
        }
    }

    /* renamed from: U */
    public static String m8908U(Element element, String str) {
        String textContent;
        String obj;
        Node item = element.getElementsByTagName(str).item(0);
        if (item == null || (textContent = item.getTextContent()) == null || (obj = AbstractC7049p.m12333E1(textContent).toString()) == null || obj.length() <= 0) {
            return null;
        }
        return obj;
    }

    /* renamed from: V */
    public static final long m8909V(long j8, long j9) {
        int m6718c;
        int m6720e = C3616L.m6720e(j8);
        int m6719d = C3616L.m6719d(j8);
        if (C3616L.m6720e(j9) >= C3616L.m6719d(j8) || C3616L.m6720e(j8) >= C3616L.m6719d(j9)) {
            if (m6719d > C3616L.m6720e(j9)) {
                m6720e -= C3616L.m6718c(j9);
                m6718c = C3616L.m6718c(j9);
                m6719d -= m6718c;
            }
        } else if (C3616L.m6720e(j9) > C3616L.m6720e(j8) || C3616L.m6719d(j8) > C3616L.m6719d(j9)) {
            if (C3616L.m6720e(j8) > C3616L.m6720e(j9) || C3616L.m6719d(j9) > C3616L.m6719d(j8)) {
                int m6720e2 = C3616L.m6720e(j9);
                if (m6720e >= C3616L.m6719d(j9) || m6720e2 > m6720e) {
                    m6719d = C3616L.m6720e(j9);
                } else {
                    m6720e = C3616L.m6720e(j9);
                    m6718c = C3616L.m6718c(j9);
                }
            } else {
                m6718c = C3616L.m6718c(j9);
            }
            m6719d -= m6718c;
        } else {
            m6720e = C3616L.m6720e(j9);
            m6719d = m6720e;
        }
        return AbstractC3489c.m6471m(m6720e, m6719d);
    }

    /* renamed from: W */
    public static String m8910W(InterfaceC3009E interfaceC3009E) {
        String concat;
        if (interfaceC3009E instanceof C3008D) {
            String str = ((C3008D) interfaceC3009E).f10844a;
            return (str == null || (concat = "Diagnostic report ready to send. Also saved to ".concat(str)) == null) ? "Diagnostic report ready to send" : concat;
        }
        if (interfaceC3009E instanceof C3004B) {
            return "A diagnostic report is already being prepared";
        }
        if (interfaceC3009E instanceof C3006C) {
            return ((C3006C) interfaceC3009E).f10841a.m5556e(null);
        }
        throw new C0907f();
    }

    /* renamed from: X */
    public static final String m8911X(long j8) {
        if (j8 < 0) {
            j8 = 0;
        }
        long j9 = 60;
        long j10 = j8 / j9;
        long j11 = j8 % j9;
        if (j10 == 0) {
            return j11 + "m";
        }
        if (j11 == 0) {
            return j10 + "h";
        }
        return j10 + "h " + j11 + "m";
    }

    /* renamed from: Y */
    public static final Viewer m8912Y(Viewer viewer, List list) {
        double d8;
        AbstractC5444k.m9028h(viewer, "<this>");
        AbstractC5444k.m9028h(list, "entries");
        ViewerStatistics statistics = viewer.getStatistics();
        AnimeStat anime = statistics != null ? statistics.getAnime() : null;
        if ((anime != null && anime.getCount() > 0) || list.isEmpty()) {
            return viewer;
        }
        Iterator it = list.iterator();
        long j8 = 0;
        int i8 = 0;
        double d9 = 0.0d;
        int i9 = 0;
        while (it.hasNext()) {
            MediaListEntry mediaListEntry = (MediaListEntry) it.next();
            int progress = mediaListEntry.getProgress();
            if (progress < 0) {
                progress = 0;
            }
            i9 += progress;
            Media media = mediaListEntry.getMedia();
            Integer duration = media != null ? media.getDuration() : null;
            if (duration == null || duration.intValue() <= 0) {
                d8 = 0.0d;
            } else {
                d8 = 0.0d;
                j8 = (progress * duration.intValue()) + j8;
            }
            if (mediaListEntry.getScore() > d8) {
                d9 += mediaListEntry.getScore();
                i8++;
            }
        }
        return Viewer.copy$default(viewer, 0, null, null, null, null, new ViewerStatistics(new AnimeStat(list.size(), i9, j8, i8 == 0 ? 0.0d : d9 / i8)), 31, null);
    }

    /* renamed from: Z */
    public static int m8913Z(Integer num, Integer num2) {
        if (num == null || num2 == null) {
            return 0;
        }
        return Math.abs(num.intValue() - num2.intValue());
    }

    /* renamed from: a */
    public static final void m8914a(int i8, C5155q c5155q) {
        C5155q c5155q2;
        c5155q.m8509a0(449490335);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(C7735n.f31624m, 1);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3518i(1);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = new C3518i(2);
                c5155q.m8525i0(m507h);
            }
            c5155q.m8536q(false);
            c5155q2 = c5155q;
            AbstractC6102a.m10280a(interfaceC5042c, m10221l, (InterfaceC5042c) m507h, null, c5155q2, 3126, 20);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 3);
        }
    }

    /* renamed from: a0 */
    public static int m8915a0(String str) {
        Integer num;
        try {
            Map map = ResourceProvider.f26679a;
            num = (Integer) ResourceProvider.class.getMethod("findResourceByName", String.class).invoke(null, str);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0248, code lost:
    
        if (r46.m8522h(false) != false) goto L165;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8916b(InterfaceC7738q interfaceC7738q, C0488K c0488k, C0499g c0499g, C0253r0 c0253r0, C12025m c12025m, boolean z8, InterfaceC0232h interfaceC0232h, InterfaceC0226e interfaceC0226e, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9) {
        int i10;
        int i11;
        boolean z9;
        boolean m8520g;
        Object c0514v;
        int i12;
        InterfaceC6564c interfaceC6564c;
        boolean z10;
        Object m8497O;
        C0488K c0488k2;
        c5155q.m8509a0(-649686062);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(c0488k) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 ? c5155q.m8520g(c0499g) : c5155q.m8524i(c0499g) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8520g(c0253r0) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q.m8522h(false) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i10 |= c5155q.m8522h(true) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q.m8520g(c12025m) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q.m8522h(z8) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q.m8520g(interfaceC0232h) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q.m8520g(interfaceC0226e) ? 536870912 : 268435456;
        }
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i10 & 306783379) == 306783378 && (i11 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            c0488k2 = c0488k;
        } else {
            c5155q.m8502U();
            int i13 = i8 & 1;
            Object obj = C5145l.f20694a;
            if (i13 != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            int i14 = i10 >> 3;
            int i15 = i14 & 14;
            int i16 = i15 | ((i11 << 3) & 112);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            int i17 = i10;
            boolean z11 = (((i16 & 14) ^ 6) > 4 && c5155q.m8520g(c0488k)) || (i16 & 6) == 4;
            Object m8497O2 = c5155q.m8497O();
            if (z11 || m8497O2 == obj) {
                C5112U c5112u = C5112U.f20649p;
                m8497O2 = new C0509q(0, 0, InterfaceC5113U0.class, AbstractC5157r.m8553H(new C0137k(AbstractC5157r.m8553H(new C0510r(0, m8571Z), c5112u), 1, c0488k), c5112u), "value", "getValue()Ljava/lang/Object;");
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC6564c interfaceC6564c2 = (InterfaceC6564c) m8497O2;
            int i18 = i17 >> 9;
            int i19 = i15 | (i18 & 112);
            boolean z12 = ((((i19 & 14) ^ 6) > 4 && c5155q.m8520g(c0488k)) || (i19 & 6) == 4) | ((((i19 & 112) ^ 48) > 32 && c5155q.m8522h(false)) || (i19 & 48) == 32);
            Object m8497O3 = c5155q.m8497O();
            if (z12 || m8497O3 == obj) {
                m8497O3 = new C0492O(c0488k);
                c5155q.m8525i0(m8497O3);
            }
            C0492O c0492o = (C0492O) m8497O3;
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O4).f20858m;
            InterfaceC10501I interfaceC10501I = (InterfaceC10501I) c5155q.m8530l(AbstractC1652w0.f5725e);
            int i20 = (i17 & 524272) | (i18 & 3670016) | (i14 & 29360128);
            boolean z13 = ((((i20 & 112) ^ 48) > 32 && c5155q.m8520g(c0488k)) || (i20 & 48) == 32) | ((((i20 & 896) ^ 384) > 256 && c5155q.m8520g(c0499g)) || (i20 & 384) == 256) | ((((i20 & 7168) ^ 3072) > 2048 && c5155q.m8520g(c0253r0)) || (i20 & 3072) == 2048);
            if (((57344 & i20) ^ 24576) <= 16384) {
            }
            if ((i20 & 24576) != 16384) {
                z9 = false;
                m8520g = z13 | z9 | ((((458752 & i20) ^ 196608) <= 131072 && c5155q.m8522h(true)) || (i20 & 196608) == 131072) | ((((i20 & 3670016) ^ 1572864) <= 1048576 && c5155q.m8520g(interfaceC0226e)) || (i20 & 1572864) == 1048576) | ((((i20 & 29360128) ^ 12582912) <= 8388608 && c5155q.m8520g(interfaceC0232h)) || (i20 & 12582912) == 8388608) | c5155q.m8520g(interfaceC10501I);
                Object m8497O5 = c5155q.m8497O();
                if (!m8520g || m8497O5 == obj) {
                    i12 = i14;
                    interfaceC6564c = interfaceC6564c2;
                    z10 = true;
                    c0514v = new C0514v(c0488k, c0253r0, interfaceC6564c, c0499g, interfaceC0232h, interfaceC0226e, c10207e, interfaceC10501I);
                    c5155q.m8525i0(c0514v);
                } else {
                    c0514v = m8497O5;
                    i12 = i14;
                    interfaceC6564c = interfaceC6564c2;
                    z10 = true;
                }
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) c0514v;
                EnumC11999d0 enumC11999d0 = EnumC11999d0.f50656m;
                InterfaceC6564c interfaceC6564c3 = interfaceC6564c;
                InterfaceC7738q m10239a = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0488k.f1742i).mo483j(c0488k.f1743j), interfaceC6564c3, c0492o, enumC11999d0, z8, false);
                if (((i15 ^ 6) > 4 || !c5155q.m8520g(c0488k)) && (i12 & 6) != 4) {
                    z10 = false;
                }
                m8497O = c5155q.m8497O();
                if (!z10 || m8497O == obj) {
                    m8497O = new C0500h(c0488k);
                    c5155q.m8525i0(m8497O);
                }
                c0488k2 = c0488k;
                AbstractC0653J.m1517d(interfaceC6564c3, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a, (C0500h) m8497O, c0488k.f1745l, false, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z8, c5155q, (i12 & 7168) | Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN | (i12 & 3670016)).mo483j(c0488k.f1744k.f24433k), c0488k, enumC11999d0, z8, false, c12025m, c0488k.f1737d, null, c5155q, 64), c0488k2.f1746m, interfaceC5044e, c5155q, 0);
            }
            z9 = true;
            m8520g = z13 | z9 | ((((458752 & i20) ^ 196608) <= 131072 && c5155q.m8522h(true)) || (i20 & 196608) == 131072) | ((((i20 & 3670016) ^ 1572864) <= 1048576 && c5155q.m8520g(interfaceC0226e)) || (i20 & 1572864) == 1048576) | ((((i20 & 29360128) ^ 12582912) <= 8388608 && c5155q.m8520g(interfaceC0232h)) || (i20 & 12582912) == 8388608) | c5155q.m8520g(interfaceC10501I);
            Object m8497O52 = c5155q.m8497O();
            if (m8520g) {
            }
            i12 = i14;
            interfaceC6564c = interfaceC6564c2;
            z10 = true;
            c0514v = new C0514v(c0488k, c0253r0, interfaceC6564c, c0499g, interfaceC0232h, interfaceC0226e, c10207e, interfaceC10501I);
            c5155q.m8525i0(c0514v);
            InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c0514v;
            EnumC11999d0 enumC11999d02 = EnumC11999d0.f50656m;
            InterfaceC6564c interfaceC6564c32 = interfaceC6564c;
            InterfaceC7738q m10239a2 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0488k.f1742i).mo483j(c0488k.f1743j), interfaceC6564c32, c0492o, enumC11999d02, z8, false);
            if ((i15 ^ 6) > 4) {
            }
            z10 = false;
            m8497O = c5155q.m8497O();
            if (!z10) {
            }
            m8497O = new C0500h(c0488k);
            c5155q.m8525i0(m8497O);
            c0488k2 = c0488k;
            AbstractC0653J.m1517d(interfaceC6564c32, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a2, (C0500h) m8497O, c0488k.f1745l, false, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d02, z8, c5155q, (i12 & 7168) | Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN | (i12 & 3670016)).mo483j(c0488k.f1744k.f24433k), c0488k, enumC11999d02, z8, false, c12025m, c0488k.f1737d, null, c5155q, 64), c0488k2.f1746m, interfaceC5044e2, c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0501i(interfaceC7738q, c0488k2, c0499g, c0253r0, c12025m, z8, interfaceC0232h, interfaceC0226e, interfaceC5042c, i8, i9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00a4, code lost:
    
        if (r1 == null) goto L61;
     */
    /* renamed from: b0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized ClassLoader m8917b0() {
        ClassLoader classLoader;
        SecurityException e3;
        Thread thread;
        ThreadGroup threadGroup;
        C5426d c5426d;
        synchronized (AbstractC5427e.class) {
            if (f22071a == null) {
                Thread thread2 = f22072b;
                ClassLoader classLoader2 = null;
                if (thread2 == null) {
                    ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                    if (threadGroup2 == null) {
                        thread2 = null;
                    } else {
                        synchronized (Void.class) {
                            try {
                                try {
                                    int activeGroupCount = threadGroup2.activeGroupCount();
                                    ThreadGroup[] threadGroupArr = new ThreadGroup[activeGroupCount];
                                    threadGroup2.enumerate(threadGroupArr);
                                    int i8 = 0;
                                    int i9 = 0;
                                    while (true) {
                                        if (i9 >= activeGroupCount) {
                                            threadGroup = null;
                                            break;
                                        }
                                        threadGroup = threadGroupArr[i9];
                                        if ("dynamiteLoader".equals(threadGroup.getName())) {
                                            break;
                                        }
                                        i9++;
                                    }
                                    if (threadGroup == null) {
                                        threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                    }
                                    int activeCount = threadGroup.activeCount();
                                    Thread[] threadArr = new Thread[activeCount];
                                    threadGroup.enumerate(threadArr);
                                    while (true) {
                                        if (i8 >= activeCount) {
                                            thread = null;
                                            break;
                                        }
                                        thread = threadArr[i8];
                                        if ("GmsDynamite".equals(thread.getName())) {
                                            break;
                                        }
                                        i8++;
                                    }
                                    if (thread == null) {
                                        try {
                                            c5426d = new C5426d(threadGroup, "GmsDynamite");
                                        } catch (SecurityException e8) {
                                            e3 = e8;
                                        }
                                        try {
                                            c5426d.setContextClassLoader(null);
                                            c5426d.start();
                                            thread = c5426d;
                                        } catch (SecurityException e9) {
                                            e3 = e9;
                                            thread = c5426d;
                                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e3.getMessage());
                                            thread2 = thread;
                                            f22072b = thread2;
                                        }
                                    }
                                } catch (SecurityException e10) {
                                    e3 = e10;
                                    thread = null;
                                }
                            } finally {
                            }
                        }
                        thread2 = thread;
                    }
                    f22072b = thread2;
                }
                synchronized (thread2) {
                    try {
                        classLoader2 = f22072b.getContextClassLoader();
                    } catch (SecurityException e11) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e11.getMessage());
                    }
                }
                f22071a = classLoader2;
            }
            classLoader = f22071a;
        }
        return classLoader;
    }

    /* renamed from: c */
    public static final Object m8918c(InterfaceC5042c interfaceC5042c, C5946N c5946n, AbstractC3103i abstractC3103i) {
        C10363e c10363e = AbstractC7655P.f31475a;
        Object m13216H = AbstractC7635F.m13216H(AbstractC10217o.f43607a.f36049r, new C5947N0(interfaceC5042c, c5946n, null), abstractC3103i);
        return m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a;
    }

    /* renamed from: c0 */
    public static String m8919c0(Integer num) {
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return "REPEAT_OFF";
        }
        if (intValue == 1) {
            return "REPEAT_ALL";
        }
        if (intValue == 2) {
            return "REPEAT_SINGLE";
        }
        if (intValue != 3) {
            return null;
        }
        return "REPEAT_ALL_AND_SHUFFLE";
    }

    /* renamed from: d */
    public static final ArrayList m8920d(MediaListCollection mediaListCollection) {
        List<MediaListGroup> lists = mediaListCollection != null ? mediaListCollection.getLists() : null;
        if (lists == null) {
            lists = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = lists.iterator();
        while (it.hasNext()) {
            AbstractC1154w.m2361v0(arrayList, ((MediaListGroup) it.next()).getEntries());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((MediaListEntry) obj).getId()))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* renamed from: e */
    public static final void m8921e(int[] iArr, int[] iArr2, int i8, int i9, int i10, boolean z8) {
        int i11 = z8 ? i9 : i8;
        int i12 = z8 ? i8 : i9;
        int i13 = (i10 * 2) + 1;
        for (int i14 = 0; i14 < i11; i14++) {
            int i15 = -i10;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            if (i15 <= i10) {
                while (true) {
                    int i20 = i15;
                    int m8922f = m8922f(i12, i14, i8, i20, z8, iArr);
                    i16 += m8922f >>> 24;
                    i17 += (m8922f >> 16) & 255;
                    i18 += (m8922f >> 8) & 255;
                    i19 += m8922f & 255;
                    if (i20 == i10) {
                        break;
                    } else {
                        i15 = i20 + 1;
                    }
                }
            }
            for (int i21 = 0; i21 < i12; i21++) {
                int i22 = ((i16 / i13) << 24) | ((i17 / i13) << 16) | ((i18 / i13) << 8) | (i19 / i13);
                if (z8) {
                    iArr2[(i14 * i8) + i21] = i22;
                } else {
                    iArr2[(i21 * i8) + i14] = i22;
                }
                int m8922f2 = m8922f(i12, i14, i8, i21 + i10 + 1, z8, iArr);
                int m8922f3 = m8922f(i12, i14, i8, i21 - i10, z8, iArr);
                i16 += (m8922f2 >>> 24) - (m8922f3 >>> 24);
                i17 += ((m8922f2 >> 16) & 255) - ((m8922f3 >> 16) & 255);
                i18 += ((m8922f2 >> 8) & 255) - ((m8922f3 >> 8) & 255);
                i19 += (m8922f2 & 255) - (m8922f3 & 255);
            }
        }
    }

    /* renamed from: f */
    public static final int m8922f(int i8, int i9, int i10, int i11, boolean z8, int[] iArr) {
        int m6301E = AbstractC3487a.m6301E(i11, 0, i8 - 1);
        return z8 ? iArr[(i9 * i10) + m6301E] : iArr[(m6301E * i10) + i9];
    }

    /* renamed from: g */
    public static final void m8923g(Bitmap bitmap, int i8) {
        AbstractC5444k.m9028h(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i9 = width * height;
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        int i10 = height;
        int i11 = width;
        bitmap.getPixels(iArr, 0, i11, 0, 0, i11, i10);
        int i12 = 0;
        while (i12 < 3) {
            int[] iArr3 = iArr;
            int i13 = i11;
            int i14 = i10;
            int[] iArr4 = iArr2;
            m8921e(iArr3, iArr4, i13, i14, i8, true);
            iArr = iArr3;
            i10 = i14;
            m8921e(iArr4, iArr, i13, i10, i8, false);
            i11 = i13;
            i12++;
            iArr2 = iArr4;
        }
        bitmap.setPixels(iArr, 0, i11, 0, 0, i11, i10);
    }

    /* renamed from: h */
    public static C2518m0 m8924h(AbstractC11857n abstractC11857n) {
        Integer m8890B;
        C7045l m12323b;
        String str;
        AbstractC5444k.m9028h(abstractC11857n, "root");
        Integer num = null;
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z != null && (m8890B = m8890B("id", c11869z)) != null) {
            int intValue = m8890B.intValue();
            String m8906S = m8906S("title", c11869z);
            if (m8906S != null) {
                String m8906S2 = m8906S("type", c11869z);
                String m8906S3 = m8906S("premiered", c11869z);
                if (m8906S3 != null && (m12323b = AbstractC8939a.m14907a("\\b(\\d{4})\\b").m12323b(m8906S3, 0)) != null && (str = (String) ((C1127I) m12323b.m12317a()).get(1)) != null) {
                    num = AbstractC7056w.m12394L0(str);
                }
                return new C2518m0(intValue, m8906S, m8906S2, num);
            }
        }
        return null;
    }

    /* renamed from: i */
    public static List m8925i(AbstractC11857n abstractC11857n) {
        AbstractC5444k.m9028h(abstractC11857n, "root");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("posts") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            Integer m8890B = c11869z2 != null ? m8890B("id", c11869z2) : null;
            if (m8890B != null) {
                arrayList.add(m8890B);
            }
        }
        return AbstractC1147p.m2295G0(arrayList);
    }

    /* renamed from: j */
    public static boolean m8926j(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    /* renamed from: k */
    public static boolean m8927k(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    /* renamed from: l */
    public static boolean m8928l(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    /* renamed from: m */
    public static boolean m8929m(long[] jArr, long[] jArr2) {
        return Arrays.equals(jArr, jArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [K4.n0] */
    /* renamed from: n */
    public static List m8930n(AbstractC11857n abstractC11857n) {
        Boolean m19047d;
        AbstractC5444k.m9028h(abstractC11857n, "root");
        ArrayList m8893F = m8893F(abstractC11857n);
        ArrayList arrayList = new ArrayList();
        int size = m8893F.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m8893F.get(i9);
            i9++;
            C11869z c11869z = (C11869z) obj;
            Integer m8890B = m8890B("id", c11869z);
            if (m8890B != null) {
                int intValue = m8890B.intValue();
                Integer m8890B2 = m8890B("number", c11869z);
                if (m8890B2 != null) {
                    int intValue2 = m8890B2.intValue();
                    if (intValue > 0 && intValue2 > 0) {
                        Object obj2 = c11869z.get("filler");
                        r6 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                        r6 = new C2532n0(intValue, intValue2, (r6 == null || (m19047d = AbstractC11858o.m19047d(r6)) == null) ? false : m19047d.booleanValue());
                    }
                }
            }
            if (r6 != null) {
                arrayList.add(r6);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i8 < size2) {
            Object obj3 = arrayList.get(i8);
            i8++;
            if (hashSet.add(Integer.valueOf(((C2532n0) obj3).f9133b))) {
                arrayList2.add(obj3);
            }
        }
        return AbstractC1147p.m2324j1(arrayList2, new C2133K(3));
    }

    /* renamed from: o */
    public static C2490k0 m8931o(String str) {
        String str2;
        String str3;
        EnumC7048o enumC7048o = EnumC7048o.f28389n;
        C7045l m12323b = AbstractC8939a.m14909c("https://anilist\\.co/anime/(\\d+)").m12323b(str, 0);
        Integer num = null;
        Integer m12394L0 = (m12323b == null || (str3 = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) ? null : AbstractC7056w.m12394L0(str3);
        C7045l m12323b2 = AbstractC8939a.m14909c("https://myanimelist\\.net/anime/(\\d+)").m12323b(str, 0);
        if (m12323b2 != null && (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) != null) {
            num = AbstractC7056w.m12394L0(str2);
        }
        return new C2490k0(m12394L0, num);
    }

    /* renamed from: p */
    public static C5060l m8932p(AbstractC5693p abstractC5693p, C5060l c5060l) {
        abstractC5693p.mo9470g();
        C5060l c5060l2 = (C5060l) AbstractC4002a.m7157H(c5060l, C5060l.class).filter(new C5683f(abstractC5693p, c5060l, 0)).findFirst().orElse(null);
        abstractC5693p.mo9470g();
        return c5060l2;
    }

    /* renamed from: q */
    public static final C11428g m8933q() {
        C11428g c11428g = f22074d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 13.0f);
        c5144k0.m8410n(-6.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(-6.0f);
        c5144k0.m8409m(5.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8410n(6.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(6.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22074d = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static final C11428g m8934r() {
        C11428g c11428g = f22075e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Casino", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 3.0f);
        c5144k0.m8411o(5.0f, 3.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(21.0f, 5.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.5f, 18.0f);
        c5144k0.m8407k(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8414r(6.67f, 15.0f, 7.5f, 15.0f);
        c5144k0.m8415s(1.5f, 0.67f, 1.5f, 1.5f);
        c5144k0.m8414r(8.33f, 18.0f, 7.5f, 18.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(7.5f, 9.0f);
        c5144k0.m8406j(6.67f, 9.0f, 6.0f, 8.33f, 6.0f, 7.5f);
        c5144k0.m8414r(6.67f, 6.0f, 7.5f, 6.0f);
        c5144k0.m8414r(9.0f, 6.67f, 9.0f, 7.5f);
        c5144k0.m8414r(8.33f, 9.0f, 7.5f, 9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 13.5f);
        c5144k0.m8407k(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8415s(0.67f, -1.5f, 1.5f, -1.5f);
        c5144k0.m8415s(1.5f, 0.67f, 1.5f, 1.5f);
        c5144k0.m8415s(-0.67f, 1.5f, -1.5f, 1.5f);
        c5144k0.m8405i();
        c5144k0.m8413q(16.5f, 18.0f);
        c5144k0.m8407k(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8415s(0.67f, -1.5f, 1.5f, -1.5f);
        c5144k0.m8415s(1.5f, 0.67f, 1.5f, 1.5f);
        c5144k0.m8415s(-0.67f, 1.5f, -1.5f, 1.5f);
        c5144k0.m8405i();
        c5144k0.m8413q(16.5f, 9.0f);
        c5144k0.m8407k(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        c5144k0.m8414r(15.67f, 6.0f, 16.5f, 6.0f);
        c5144k0.m8415s(1.5f, 0.67f, 1.5f, 1.5f);
        c5144k0.m8414r(17.33f, 9.0f, 16.5f, 9.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22075e = m18651b;
        return m18651b;
    }

    /* renamed from: s */
    public static final C11428g m8935s() {
        C11428g c11428g = f22076f;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(6.0f, 19.0f);
        m504e.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m504e.m8410n(8.0f);
        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m504e.m8420x(7.0f);
        m504e.m8409m(6.0f);
        m504e.m8421y(12.0f);
        m504e.m8405i();
        m504e.m8413q(19.0f, 4.0f);
        m504e.m8410n(-3.5f);
        m504e.m8412p(-1.0f, -1.0f);
        m504e.m8410n(-5.0f);
        m504e.m8412p(-1.0f, 1.0f);
        m504e.m8409m(5.0f);
        m504e.m8421y(2.0f);
        m504e.m8410n(14.0f);
        m504e.m8420x(4.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22076f = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static final C11428g m8936t() {
        C11428g c11428g = f22077g;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(12.0f, 21.35f);
        c5144k0.m8412p(-1.45f, -1.32f);
        c5144k0.m8406j(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
        c5144k0.m8406j(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
        c5144k0.m8407k(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
        c5144k0.m8406j(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
        c5144k0.m8406j(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
        c5144k0.m8407k(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
        c5144k0.m8411o(12.0f, 21.35f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22077g = m18651b;
        return m18651b;
    }

    /* renamed from: u */
    public static final C11428g m8937u() {
        C11428g c11428g = f22078h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 2.0f);
        m504e.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        m504e.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        m504e.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        m504e.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        m504e.m8405i();
        m504e.m8413q(13.0f, 17.0f);
        m504e.m8410n(-2.0f);
        m504e.m8421y(-6.0f);
        m504e.m8410n(2.0f);
        m504e.m8421y(6.0f);
        m504e.m8405i();
        m504e.m8413q(13.0f, 9.0f);
        m504e.m8410n(-2.0f);
        m504e.m8411o(11.0f, 7.0f);
        m504e.m8410n(2.0f);
        m504e.m8421y(2.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22078h = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static final C11428g m8938v() {
        C11428g c11428g = f22073c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.Logout", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(17.0f, 7.0f);
        c5144k0.m8412p(-1.41f, 1.41f);
        c5144k0.m8411o(18.17f, 11.0f);
        c5144k0.m8409m(8.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(10.17f);
        c5144k0.m8412p(-2.58f, 2.58f);
        c5144k0.m8411o(17.0f, 17.0f);
        c5144k0.m8412p(5.0f, -5.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(4.0f, 5.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8420x(3.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22073c = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static final C11428g m8939w() {
        C11428g c11428g = f22082l;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        long j8 = C10548x.f44714b;
        C10525d0 c10525d0 = new C10525d0(j8);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 22.0f);
        m504e.m8406j(6.49f, 22.0f, 2.0f, 17.51f, 2.0f, 12.0f);
        m504e.m8414r(6.49f, 2.0f, 12.0f, 2.0f);
        m504e.m8415s(10.0f, 4.04f, 10.0f, 9.0f);
        m504e.m8407k(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        m504e.m8410n(-1.77f);
        m504e.m8407k(-0.28f, 0.0f, -0.5f, 0.22f, -0.5f, 0.5f);
        m504e.m8407k(0.0f, 0.12f, 0.05f, 0.23f, 0.13f, 0.33f);
        m504e.m8407k(0.41f, 0.47f, 0.64f, 1.06f, 0.64f, 1.67f);
        m504e.m8406j(14.5f, 20.88f, 13.38f, 22.0f, 12.0f, 22.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 4.0f);
        m504e.m8407k(-4.41f, 0.0f, -8.0f, 3.59f, -8.0f, 8.0f);
        m504e.m8415s(3.59f, 8.0f, 8.0f, 8.0f);
        m504e.m8407k(0.28f, 0.0f, 0.5f, -0.22f, 0.5f, -0.5f);
        m504e.m8407k(0.0f, -0.16f, -0.08f, -0.28f, -0.14f, -0.35f);
        m504e.m8407k(-0.41f, -0.46f, -0.63f, -1.05f, -0.63f, -1.65f);
        m504e.m8407k(0.0f, -1.38f, 1.12f, -2.5f, 2.5f, -2.5f);
        m504e.m8409m(16.0f);
        m504e.m8407k(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        m504e.m8406j(20.0f, 7.14f, 16.41f, 4.0f, 12.0f, 4.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C10525d0 c10525d02 = new C10525d0(j8);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(6.5f, 11.5f));
        arrayList.add(new C11444w(-1.5f, 0.0f));
        arrayList.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        C11427f.m18650a(c11427f, arrayList, 0, c10525d02);
        C10525d0 c10525d03 = new C10525d0(j8);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new C11436o(9.5f, 7.5f));
        arrayList2.add(new C11444w(-1.5f, 0.0f));
        arrayList2.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList2.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        C11427f.m18650a(c11427f, arrayList2, 0, c10525d03);
        C10525d0 c10525d04 = new C10525d0(j8);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new C11436o(14.5f, 7.5f));
        arrayList3.add(new C11444w(-1.5f, 0.0f));
        arrayList3.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList3.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        C11427f.m18650a(c11427f, arrayList3, 0, c10525d04);
        C10525d0 c10525d05 = new C10525d0(j8);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new C11436o(17.5f, 11.5f));
        arrayList4.add(new C11444w(-1.5f, 0.0f));
        arrayList4.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, 3.0f, 0.0f));
        arrayList4.add(new C11440s(1.5f, 1.5f, 0.0f, true, true, -3.0f, 0.0f));
        C11427f.m18650a(c11427f, arrayList4, 0, c10525d05);
        C11428g m18651b = c11427f.m18651b();
        f22082l = m18651b;
        return m18651b;
    }

    /* renamed from: x */
    public static final C11428g m8940x() {
        C11428g c11428g = f22080j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(17.65f, 6.35f);
        m504e.m8406j(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
        m504e.m8407k(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
        m504e.m8415s(3.57f, 8.0f, 7.99f, 8.0f);
        m504e.m8407k(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
        m504e.m8410n(-2.08f);
        m504e.m8407k(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
        m504e.m8407k(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
        m504e.m8415s(2.69f, -6.0f, 6.0f, -6.0f);
        m504e.m8407k(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        m504e.m8411o(13.0f, 11.0f);
        m504e.m8410n(7.0f);
        m504e.m8420x(4.0f);
        m504e.m8412p(-2.35f, 2.35f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22080j = m18651b;
        return m18651b;
    }

    /* renamed from: y */
    public static final C11428g m8941y() {
        C11428g c11428g = f22081k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Speed", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(20.38f, 8.57f);
        c5144k0.m8412p(-1.23f, 1.85f);
        c5144k0.m8402f(8.0f, 8.0f, -0.22f, 7.58f, true);
        c5144k0.m8411o(5.07f, 18.0f);
        ArrayList arrayList = c5144k0.f20693a;
        arrayList.add(new C11431j(8.0f, 8.0f, 0.0f, false, true, 15.58f, 6.85f));
        c5144k0.m8412p(1.85f, -1.23f);
        arrayList.add(new C11431j(10.0f, 10.0f, 0.0f, false, false, 3.35f, 19.0f));
        c5144k0.m8402f(2.0f, 2.0f, 1.72f, 1.0f, false);
        c5144k0.m8410n(13.85f);
        c5144k0.m8402f(2.0f, 2.0f, 1.74f, -1.0f, false);
        c5144k0.m8402f(10.0f, 10.0f, -0.27f, -10.44f, false);
        c5144k0.m8405i();
        c5144k0.m8413q(10.59f, 15.41f);
        c5144k0.m8402f(2.0f, 2.0f, 2.83f, 0.0f, false);
        c5144k0.m8412p(5.66f, -8.49f);
        c5144k0.m8412p(-8.49f, 5.66f);
        c5144k0.m8402f(2.0f, 2.0f, 0.0f, 2.83f, false);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f22081k = m18651b;
        return m18651b;
    }

    /* renamed from: z */
    public static final EnumC6306h m8942z(C3613I c3613i, int i8) {
        C3612H c3612h = c3613i.f13105a;
        if (c3612h.f13095a.f13147m.length() != 0) {
            int m6703f = c3613i.m6703f(i8);
            if ((i8 != 0 && m6703f == c3613i.m6703f(i8 - 1)) || (i8 != c3612h.f13095a.f13147m.length() && m6703f == c3613i.m6703f(i8 + 1))) {
                return c3613i.m6698a(i8);
            }
        }
        return c3613i.m6707j(i8);
    }

    /* renamed from: E */
    public boolean m8943E() {
        throw null;
    }
}
