package p327l3;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import p007A7.C0178b;
import p008B.AbstractC0203L;
import p038E3.C0743D;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.InterfaceC5627j;
import p244c1.AbstractC6463r;
import p271f3.C7162f;
import p271f3.C7168l;
import p271f3.InterfaceC7160d;
import p271f3.InterfaceC7169m;

/* renamed from: l3.e */
/* loaded from: classes3.dex */
public final class C9572e implements InterfaceC7169m {

    /* renamed from: n */
    public static final Pattern f40337n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* renamed from: o */
    public static final Pattern f40338o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* renamed from: p */
    public static final Pattern f40339p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* renamed from: q */
    public static final Pattern f40340q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: r */
    public static final Pattern f40341r = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* renamed from: s */
    public static final Pattern f40342s = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* renamed from: t */
    public static final Pattern f40343t = Pattern.compile("^(\\d+) (\\d+)$");

    /* renamed from: u */
    public static final C9571d f40344u = new C9571d(30.0f, 1, 1);

    /* renamed from: m */
    public final XmlPullParserFactory f40345m;

    public C9572e() {
        try {
            XmlPullParserFactory newInstance = XmlPullParserFactory.newInstance();
            this.f40345m = newInstance;
            newInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* renamed from: a */
    public static C9574g m15877a(C9574g c9574g) {
        return c9574g == null ? new C9574g() : c9574g;
    }

    /* renamed from: b */
    public static boolean m15878b(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    /* renamed from: d */
    public static int m15879d(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return 15;
        }
        Matcher matcher = f40343t.matcher(attributeValue);
        if (!matcher.matches()) {
            AbstractC5622e.m9364k("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
        boolean z8 = true;
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            int parseInt2 = Integer.parseInt(group2);
            if (parseInt == 0 || parseInt2 == 0) {
                z8 = false;
            }
            AbstractC3489c.m6488y("Invalid cell resolution " + parseInt + " " + parseInt2, z8);
            return parseInt2;
        } catch (NumberFormatException unused) {
            AbstractC5622e.m9364k("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return 15;
        }
    }

    /* renamed from: e */
    public static void m15880e(String str, C9574g c9574g) {
        Matcher matcher;
        String group;
        String str2 = AbstractC5617G.f22445a;
        String[] split = str.split("\\s+", -1);
        int length = split.length;
        Pattern pattern = f40339p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (split.length != 2) {
                throw new C7162f(AbstractC0203L.m514o(new StringBuilder("Invalid number of entries for fontSize: "), split.length, "."));
            }
            matcher = pattern.matcher(split[1]);
            AbstractC5622e.m9364k("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new C7162f(AbstractC5147m.m8443n("Invalid expression for fontSize: '", str, "'."));
        }
        group = matcher.group(3);
        group.getClass();
        switch (group) {
            case "%":
                c9574g.f40365j = 3;
                break;
            case "em":
                c9574g.f40365j = 2;
                break;
            case "px":
                c9574g.f40365j = 1;
                break;
            default:
                throw new C7162f(AbstractC5147m.m8443n("Invalid unit for fontSize: '", group, "'."));
        }
        String group2 = matcher.group(1);
        group2.getClass();
        c9574g.f40366k = Float.parseFloat(group2);
    }

    /* renamed from: f */
    public static C9571d m15881f(XmlPullParser xmlPullParser) {
        float f8;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            String str = AbstractC5617G.f22445a;
            AbstractC3489c.m6488y("frameRateMultiplier doesn't have 2 parts", attributeValue2.split(" ", -1).length == 2);
            f8 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f8 = 1.0f;
        }
        C9571d c9571d = f40344u;
        int i8 = c9571d.f40335b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i8 = Integer.parseInt(attributeValue3);
        }
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        return new C9571d(parseInt * f8, i8, attributeValue4 != null ? Integer.parseInt(attributeValue4) : c9571d.f40336c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0268 A[LOOP:0: B:2:0x000a->B:22:0x0268, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01dd  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m15882g(XmlPullParser xmlPullParser, HashMap hashMap, int i8, C0743D c0743d, HashMap hashMap2, HashMap hashMap3) {
        String m9345r;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        int i9;
        String m9345r2;
        int i10;
        C9573f c9573f;
        char c6;
        float parseFloat;
        float parseFloat2;
        String m9345r3;
        C9574g c9574g;
        String m9345r4;
        C9574g c9574g2;
        String[] split;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "style")) {
                String m9345r5 = AbstractC5619b.m9345r(xmlPullParser, "style");
                C9574g m15884i = m15884i(xmlPullParser, new C9574g());
                if (m9345r5 != null) {
                    String trim = m9345r5.trim();
                    if (trim.isEmpty()) {
                        split = new String[i12];
                    } else {
                        String str = AbstractC5617G.f22445a;
                        split = trim.split("\\s+", i11);
                    }
                    for (String str2 : split) {
                        m15884i.m15887a((C9574g) hashMap.get(str2));
                    }
                }
                String str3 = m15884i.f40367l;
                if (str3 != null) {
                    hashMap.put(str3, m15884i);
                }
            } else {
                if (AbstractC5619b.m9321A(xmlPullParser, "region")) {
                    String m9345r6 = AbstractC5619b.m9345r(xmlPullParser, "id");
                    if (m9345r6 != null) {
                        String m9345r7 = AbstractC5619b.m9345r(xmlPullParser, "origin");
                        if (m9345r7 == null && (m9345r4 = AbstractC5619b.m9345r(xmlPullParser, "style")) != null && (c9574g2 = (C9574g) hashMap.get(m9345r4)) != null) {
                            m9345r7 = c9574g2.f40375t;
                        }
                        Pattern pattern = f40342s;
                        Pattern pattern2 = f40341r;
                        if (m9345r7 != null) {
                            Matcher matcher = pattern2.matcher(m9345r7);
                            Matcher matcher2 = pattern.matcher(m9345r7);
                            if (matcher.matches()) {
                                try {
                                    String group = matcher.group(1);
                                    group.getClass();
                                    f10 = Float.parseFloat(group) / 100.0f;
                                    String group2 = matcher.group(2);
                                    group2.getClass();
                                    f9 = Float.parseFloat(group2) / 100.0f;
                                    f8 = 100.0f;
                                } catch (NumberFormatException unused) {
                                    AbstractC5622e.m9364k("TtmlParser", "Ignoring region with malformed origin: ".concat(m9345r7));
                                }
                            } else if (!matcher2.matches()) {
                                AbstractC5622e.m9364k("TtmlParser", "Ignoring region with unsupported origin: ".concat(m9345r7));
                            } else if (c0743d == null) {
                                AbstractC5622e.m9364k("TtmlParser", "Ignoring region with missing tts:extent: ".concat(m9345r7));
                            } else {
                                try {
                                    String group3 = matcher2.group(1);
                                    group3.getClass();
                                    int parseInt = Integer.parseInt(group3);
                                    String group4 = matcher2.group(2);
                                    group4.getClass();
                                    f8 = 100.0f;
                                    float f14 = parseInt / c0743d.f2589a;
                                    float parseInt2 = Integer.parseInt(group4) / c0743d.f2590b;
                                    f10 = f14;
                                    f9 = parseInt2;
                                } catch (NumberFormatException unused2) {
                                    AbstractC5622e.m9364k("TtmlParser", "Ignoring region with malformed origin: ".concat(m9345r7));
                                }
                            }
                        } else {
                            f8 = 100.0f;
                            f9 = 0.0f;
                            f10 = 0.0f;
                        }
                        String m9345r8 = AbstractC5619b.m9345r(xmlPullParser, "extent");
                        if (m9345r8 == null && (m9345r3 = AbstractC5619b.m9345r(xmlPullParser, "style")) != null && (c9574g = (C9574g) hashMap.get(m9345r3)) != null) {
                            m9345r8 = c9574g.f40376u;
                        }
                        if (m9345r8 != null) {
                            Matcher matcher3 = pattern2.matcher(m9345r8);
                            Matcher matcher4 = pattern.matcher(m9345r8);
                            if (matcher3.matches()) {
                                try {
                                    String group5 = matcher3.group(1);
                                    group5.getClass();
                                    parseFloat = Float.parseFloat(group5) / f8;
                                    String group6 = matcher3.group(2);
                                    group6.getClass();
                                    parseFloat2 = Float.parseFloat(group6) / f8;
                                } catch (NumberFormatException unused3) {
                                    AbstractC4069E1.m7236v("Ignoring region with malformed extent: ", m9345r7, "TtmlParser");
                                }
                            } else if (!matcher4.matches()) {
                                AbstractC4069E1.m7236v("Ignoring region with unsupported extent: ", m9345r7, "TtmlParser");
                            } else if (c0743d == null) {
                                AbstractC4069E1.m7236v("Ignoring region with missing tts:extent: ", m9345r7, "TtmlParser");
                            } else {
                                String group7 = matcher4.group(1);
                                group7.getClass();
                                int parseInt3 = Integer.parseInt(group7);
                                String group8 = matcher4.group(2);
                                group8.getClass();
                                float f15 = parseInt3 / c0743d.f2589a;
                                parseFloat2 = Integer.parseInt(group8) / c0743d.f2590b;
                                parseFloat = f15;
                            }
                            f11 = parseFloat;
                            f12 = parseFloat2;
                        } else {
                            f11 = 1.0f;
                            f12 = 1.0f;
                        }
                        String m9345r9 = AbstractC5619b.m9345r(xmlPullParser, "displayAlign");
                        if (m9345r9 != null) {
                            String m11801z = AbstractC6581D.m11801z(m9345r9);
                            m11801z.getClass();
                            if (m11801z.equals("center")) {
                                f13 = f9 + (f12 / 2.0f);
                                i9 = 1;
                            } else if (m11801z.equals("after")) {
                                f13 = f9 + f12;
                                i9 = 2;
                            }
                            float f16 = 1.0f / i8;
                            m9345r2 = AbstractC5619b.m9345r(xmlPullParser, "writingMode");
                            if (m9345r2 != null) {
                                String m11801z2 = AbstractC6581D.m11801z(m9345r2);
                                m11801z2.getClass();
                                switch (m11801z2.hashCode()) {
                                    case 3694:
                                        if (m11801z2.equals("tb")) {
                                            c6 = 0;
                                            break;
                                        }
                                        c6 = 65535;
                                        break;
                                    case 3553396:
                                        if (m11801z2.equals("tblr")) {
                                            c6 = 1;
                                            break;
                                        }
                                        c6 = 65535;
                                        break;
                                    case 3553576:
                                        if (m11801z2.equals("tbrl")) {
                                            c6 = 2;
                                            break;
                                        }
                                        c6 = 65535;
                                        break;
                                    default:
                                        c6 = 65535;
                                        break;
                                }
                                switch (c6) {
                                    case 0:
                                    case 1:
                                        i10 = 2;
                                        break;
                                    case 2:
                                        i10 = 1;
                                        break;
                                }
                                c9573f = new C9573f(m9345r6, f10, f13, 0, i9, f11, f12, 1, f16, i10);
                                if (c9573f != null) {
                                    hashMap2.put(c9573f.f40346a, c9573f);
                                }
                            }
                            i10 = Integer.MIN_VALUE;
                            c9573f = new C9573f(m9345r6, f10, f13, 0, i9, f11, f12, 1, f16, i10);
                            if (c9573f != null) {
                            }
                        }
                        f13 = f9;
                        i9 = 0;
                        float f162 = 1.0f / i8;
                        m9345r2 = AbstractC5619b.m9345r(xmlPullParser, "writingMode");
                        if (m9345r2 != null) {
                        }
                        i10 = Integer.MIN_VALUE;
                        c9573f = new C9573f(m9345r6, f10, f13, 0, i9, f11, f12, 1, f162, i10);
                        if (c9573f != null) {
                        }
                    }
                    c9573f = null;
                    if (c9573f != null) {
                    }
                } else if (AbstractC5619b.m9321A(xmlPullParser, "metadata")) {
                    do {
                        xmlPullParser.next();
                        if (AbstractC5619b.m9321A(xmlPullParser, "image") && (m9345r = AbstractC5619b.m9345r(xmlPullParser, "id")) != null) {
                            hashMap3.put(m9345r, xmlPullParser.nextText());
                        }
                    } while (!AbstractC5619b.m9352y(xmlPullParser, "metadata"));
                    if (AbstractC5619b.m9352y(xmlPullParser, "head")) {
                        return;
                    }
                    i11 = -1;
                    i12 = 0;
                }
                if (AbstractC5619b.m9352y(xmlPullParser, "head")) {
                }
            }
            if (AbstractC5619b.m9352y(xmlPullParser, "head")) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: h */
    public static C9570c m15883h(XmlPullParser xmlPullParser, C9570c c9570c, HashMap hashMap, C9571d c9571d) {
        char c6;
        String[] split;
        int attributeCount = xmlPullParser.getAttributeCount();
        String str = null;
        C9574g m15884i = m15884i(xmlPullParser, null);
        long j8 = -9223372036854775807L;
        long j9 = -9223372036854775807L;
        long j10 = -9223372036854775807L;
        long j11 = -9223372036854775807L;
        String[] strArr = null;
        String str2 = "";
        int i8 = 0;
        while (i8 < attributeCount) {
            long j12 = j8;
            String attributeName = xmlPullParser.getAttributeName(i8);
            String attributeValue = xmlPullParser.getAttributeValue(i8);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -934795532:
                    if (attributeName.equals("region")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 99841:
                    if (attributeName.equals("dur")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 100571:
                    if (attributeName.equals("end")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 93616297:
                    if (attributeName.equals("begin")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 109780401:
                    if (attributeName.equals("style")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1292595405:
                    if (attributeName.equals("backgroundImage")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    if (!hashMap.containsKey(attributeValue)) {
                        break;
                    } else {
                        str2 = attributeValue;
                        break;
                    }
                case 1:
                    j11 = m15885k(attributeValue, c9571d);
                    break;
                case 2:
                    j10 = m15885k(attributeValue, c9571d);
                    break;
                case 3:
                    j9 = m15885k(attributeValue, c9571d);
                    break;
                case 4:
                    String trim = attributeValue.trim();
                    if (trim.isEmpty()) {
                        split = new String[0];
                    } else {
                        String str3 = AbstractC5617G.f22445a;
                        split = trim.split("\\s+", -1);
                    }
                    if (split.length > 0) {
                        strArr = split;
                        break;
                    }
                    break;
                case 5:
                    if (attributeValue.startsWith("#")) {
                        str = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i8++;
            j8 = j12;
        }
        long j13 = j8;
        if (c9570c != null) {
            long j14 = c9570c.f40324d;
            if (j14 != j13) {
                if (j9 != j13) {
                    j9 += j14;
                }
                if (j10 != j13) {
                    j10 += j14;
                }
            }
        }
        long j15 = j9;
        if (j10 == j13) {
            if (j11 != j13) {
                j10 = j15 + j11;
            } else if (c9570c != null) {
                long j16 = c9570c.f40325e;
                if (j16 != j13) {
                    j10 = j16;
                }
            }
        }
        return new C9570c(xmlPullParser.getName(), null, j15, j10, m15884i, strArr, str2, str, c9570c);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:202)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: i */
    public static p327l3.C9574g m15884i(org.xmlpull.v1.XmlPullParser r21, p327l3.C9574g r22) {
        /*
            Method dump skipped, instructions count: 1656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p327l3.C9572e.m15884i(org.xmlpull.v1.XmlPullParser, l3.g):l3.g");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r13.equals("ms") == false) goto L21;
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m15885k(String str, C9571d c9571d) {
        double d8;
        double d9;
        char c6 = 4;
        Matcher matcher = f40337n.matcher(str);
        if (matcher.matches()) {
            String group = matcher.group(1);
            group.getClass();
            double parseLong = Long.parseLong(group) * 3600;
            matcher.group(2).getClass();
            double parseLong2 = parseLong + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double parseLong3 = parseLong2 + Long.parseLong(r13);
            String group2 = matcher.group(4);
            return (long) ((parseLong3 + (group2 != null ? Double.parseDouble(group2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / c9571d.f40334a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / c9571d.f40335b) / c9571d.f40334a : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f40338o.matcher(str);
        if (!matcher2.matches()) {
            throw new C7162f(AbstractC5147m.m8427F("Malformed time expression: ", str));
        }
        String group3 = matcher2.group(1);
        group3.getClass();
        double parseDouble = Double.parseDouble(group3);
        String group4 = matcher2.group(2);
        group4.getClass();
        switch (group4.hashCode()) {
            case 102:
                if (group4.equals("f")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 104:
                if (group4.equals("h")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 109:
                if (group4.equals("m")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case 116:
                if (group4.equals("t")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 3494:
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                d8 = c9571d.f40334a;
                parseDouble /= d8;
                break;
            case 1:
                d9 = 3600.0d;
                break;
            case 2:
                d9 = 60.0d;
                break;
            case 3:
                d8 = c9571d.f40336c;
                parseDouble /= d8;
                break;
            case 4:
                d8 = 1000.0d;
                parseDouble /= d8;
                break;
        }
        parseDouble *= d9;
        return (long) (parseDouble * 1000000.0d);
    }

    /* renamed from: m */
    public static C0743D m15886m(XmlPullParser xmlPullParser) {
        String m9345r = AbstractC5619b.m9345r(xmlPullParser, "extent");
        if (m9345r == null) {
            return null;
        }
        Matcher matcher = f40342s.matcher(m9345r);
        if (!matcher.matches()) {
            AbstractC5622e.m9364k("TtmlParser", "Ignoring non-pixel tts extent: ".concat(m9345r));
            return null;
        }
        try {
            String group = matcher.group(1);
            group.getClass();
            int parseInt = Integer.parseInt(group);
            String group2 = matcher.group(2);
            group2.getClass();
            return new C0743D(parseInt, Integer.parseInt(group2));
        } catch (NumberFormatException unused) {
            AbstractC5622e.m9364k("TtmlParser", "Ignoring malformed tts extent: ".concat(m9345r));
            return null;
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: c */
    public final /* synthetic */ void mo207c() {
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: j */
    public final InterfaceC7160d mo214j(byte[] bArr, int i8, int i9) {
        try {
            XmlPullParser newPullParser = this.f40345m.newPullParser();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            hashMap2.put("", new C9573f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            C0743D c0743d = null;
            newPullParser.setInput(new ByteArrayInputStream(bArr, i8, i9), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            C9571d c9571d = f40344u;
            C0178b c0178b = null;
            int i10 = 15;
            int i11 = 0;
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.getEventType()) {
                C9570c c9570c = (C9570c) arrayDeque.peek();
                if (i11 == 0) {
                    String name = newPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            c9571d = m15881f(newPullParser);
                            i10 = m15879d(newPullParser);
                            c0743d = m15886m(newPullParser);
                        }
                        C9571d c9571d2 = c9571d;
                        C0743D c0743d2 = c0743d;
                        int i12 = i10;
                        if (m15878b(name)) {
                            if ("head".equals(name)) {
                                m15882g(newPullParser, hashMap, i12, c0743d2, hashMap2, hashMap3);
                            } else {
                                try {
                                    C9570c m15883h = m15883h(newPullParser, c9570c, hashMap2, c9571d2);
                                    arrayDeque.push(m15883h);
                                    if (c9570c != null) {
                                        if (c9570c.f40333m == null) {
                                            c9570c.f40333m = new ArrayList();
                                        }
                                        c9570c.f40333m.add(m15883h);
                                    }
                                } catch (C7162f e3) {
                                    AbstractC5622e.m9365l("TtmlParser", "Suppressing parser error", e3);
                                }
                            }
                            i10 = i12;
                            c0743d = c0743d2;
                            c9571d = c9571d2;
                        } else {
                            AbstractC5622e.m9360g("TtmlParser", "Ignoring unsupported tag: " + newPullParser.getName());
                        }
                        i11++;
                        i10 = i12;
                        c0743d = c0743d2;
                        c9571d = c9571d2;
                    } else if (eventType == 4) {
                        c9570c.getClass();
                        C9570c m15868a = C9570c.m15868a(newPullParser.getText());
                        if (c9570c.f40333m == null) {
                            c9570c.f40333m = new ArrayList();
                        }
                        c9570c.f40333m.add(m15868a);
                    } else if (eventType == 3) {
                        if (newPullParser.getName().equals("tt")) {
                            C9570c c9570c2 = (C9570c) arrayDeque.peek();
                            c9570c2.getClass();
                            c0178b = new C0178b(c9570c2, hashMap, hashMap2, hashMap3);
                        }
                        arrayDeque.pop();
                    }
                } else if (eventType == 2) {
                    i11++;
                } else if (eventType == 3) {
                    i11--;
                }
                newPullParser.next();
            }
            c0178b.getClass();
            return c0178b;
        } catch (IOException e8) {
            throw new IllegalStateException("Unexpected error when reading input.", e8);
        } catch (XmlPullParserException e9) {
            throw new IllegalStateException("Unable to decode source", e9);
        }
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: l */
    public final void mo216l(byte[] bArr, int i8, int i9, C7168l c7168l, InterfaceC5627j interfaceC5627j) {
        AbstractC6463r.m11177K(mo214j(bArr, i8, i9), c7168l, interfaceC5627j);
    }

    @Override // p271f3.InterfaceC7169m
    /* renamed from: v */
    public final int mo226v() {
        return 1;
    }
}
