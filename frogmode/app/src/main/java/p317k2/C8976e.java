package p317k2;

import android.net.Uri;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.gms.internal.cast.AbstractC6581D;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;
import p003A2.C0047P;
import p037E2.InterfaceC0736r;
import p129P.AbstractC3489c;
import p165T2.C4484a;
import p172U1.AbstractC4668T;
import p172U1.AbstractC4687g;
import p172U1.C4652F;
import p172U1.C4670V;
import p172U1.C4699m;
import p172U1.C4701n;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4725z;
import p189W0.C5179E;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p225a2.C5887k;
import p246c3.AbstractC6486p;
import p246c3.C6483m;
import p292h6.C7616b;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: k2.e */
/* loaded from: classes3.dex */
public final class C8976e extends DefaultHandler implements InterfaceC0736r {

    /* renamed from: n */
    public static final Pattern f37586n = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* renamed from: o */
    public static final Pattern f37587o = Pattern.compile("CC([1-4])=.*");

    /* renamed from: p */
    public static final Pattern f37588p = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* renamed from: q */
    public static final int[] f37589q = {2, 1, 2, 2, 2, 2, 1, 2, 2, 1, 1, 1, 1, 2, 1, 1, 2, 2, 2};

    /* renamed from: r */
    public static final int[] f37590r = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* renamed from: m */
    public final XmlPullParserFactory f37591m;

    public C8976e() {
        try {
            this.f37591m = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e3) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e3);
        }
    }

    /* renamed from: a */
    public static long m15053a(ArrayList arrayList, long j8, long j9, int i8, long j10) {
        int i9;
        if (i8 >= 0) {
            i9 = i8 + 1;
        } else {
            String str = AbstractC5617G.f22445a;
            i9 = (int) ((((j10 - j8) + j9) - 1) / j9);
        }
        for (int i10 = 0; i10 < i9; i10++) {
            arrayList.add(new C8988q(j8, j9));
            j8 += j9;
        }
        return j8;
    }

    /* renamed from: b */
    public static void m15054b(XmlPullParser xmlPullParser) {
        if (xmlPullParser.getEventType() == 2) {
            int i8 = 1;
            while (i8 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i8++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i8--;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x008f, code lost:
    
        if (r14 == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0093, code lost:
    
        r6 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        if (r14.equals("fa01") == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x019c, code lost:
    
        if (r14 == 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01af, code lost:
    
        if (r14 < 33) goto L48;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m15055c(XmlPullParser xmlPullParser, String str) {
        char c6;
        int parseInt;
        int i8 = 5;
        char c8 = 4;
        int i9 = 0;
        int i10 = -1;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        switch (attributeValue.hashCode()) {
            case -2128649360:
                if (attributeValue.equals("urn:dts:dash:audio_channel_configuration:2012")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -2060825028:
                if (attributeValue.equals("tag:dolby.com,2015:dash:audio_channel_configuration:2015")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1352850286:
                if (attributeValue.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -1138141449:
                if (attributeValue.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case -986633423:
                if (attributeValue.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -79006963:
                if (attributeValue.equals("tag:dts.com,2014:dash:audio_channel_configuration:2012")) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case 312179081:
                if (attributeValue.equals("tag:dts.com,2018:uhd:audio_channel_configuration")) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 2036691300:
                if (attributeValue.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
                    c6 = 7;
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
            case 5:
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                parseInt = attributeValue2 == null ? -1 : Integer.parseInt(attributeValue2);
                if (parseInt > 0) {
                    break;
                }
                break;
            case 1:
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null && attributeValue3.length() == 6) {
                    int parseInt2 = Integer.parseInt(attributeValue3, 16);
                    if ((8388608 & parseInt2) == 0) {
                        parseInt = 0;
                        while (true) {
                            int[] iArr = f37589q;
                            if (i9 >= iArr.length) {
                                break;
                            } else {
                                parseInt += ((parseInt2 >> i9) & 1) * iArr[i9];
                                i9++;
                            }
                        }
                    } else {
                        String[] m9299i0 = AbstractC5617G.m9299i0(str);
                        if (m9299i0.length != 0) {
                            List m101H = new C0047P(new C5179E(13, new C7616b('.'))).m101H(AbstractC6581D.m11801z(m9299i0[0].trim()));
                            if (m101H.size() == 4 && ((String) m101H.get(0)).equals("ac-4")) {
                                String str2 = (String) m101H.get(3);
                                str2.getClass();
                                if (!str2.equals("03")) {
                                    if (str2.equals("04")) {
                                        i10 = 21;
                                        break;
                                    }
                                } else {
                                    i10 = 18;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue4 != null) {
                    i10 = Integer.parseInt(attributeValue4);
                    break;
                }
                break;
            case 3:
            case 7:
                String attributeValue5 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue5 != null) {
                    String m11801z = AbstractC6581D.m11801z(attributeValue5);
                    m11801z.getClass();
                    switch (m11801z.hashCode()) {
                        case 1596796:
                            if (m11801z.equals("4000")) {
                                c8 = 0;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 2937391:
                            if (m11801z.equals("a000")) {
                                c8 = 1;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 3094034:
                            if (m11801z.equals("f800")) {
                                c8 = 2;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 3094035:
                            if (m11801z.equals("f801")) {
                                c8 = 3;
                                break;
                            }
                            c8 = 65535;
                            break;
                        case 3133436:
                            break;
                        default:
                            c8 = 65535;
                            break;
                    }
                    switch (c8) {
                        case 0:
                            i8 = 1;
                            break;
                        case 1:
                            i8 = 2;
                            break;
                        case 3:
                            i8 = 6;
                            break;
                        case 4:
                            i8 = 8;
                            break;
                    }
                    i10 = i8;
                    break;
                }
                i8 = -1;
                i10 = i8;
            case 4:
                String attributeValue6 = xmlPullParser.getAttributeValue(null, "value");
                int parseInt3 = attributeValue6 == null ? -1 : Integer.parseInt(attributeValue6);
                if (parseInt3 >= 0) {
                    int[] iArr2 = f37590r;
                    if (parseInt3 < iArr2.length) {
                        i10 = iArr2[parseInt3];
                        break;
                    }
                }
                break;
            case 6:
                String attributeValue7 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue7 != null) {
                    parseInt = Integer.bitCount(Integer.parseInt(attributeValue7, 16));
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!AbstractC5619b.m9352y(xmlPullParser, "AudioChannelConfiguration"));
        return i10;
    }

    /* renamed from: d */
    public static long m15056d(XmlPullParser xmlPullParser, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j8;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    /* renamed from: e */
    public static ArrayList m15057e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int parseInt = attributeValue != null ? Integer.parseInt(attributeValue) : z8 ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int parseInt2 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String str = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                str = xmlPullParser.getText();
            } else {
                m15054b(xmlPullParser);
            }
        } while (!AbstractC5619b.m9352y(xmlPullParser, "BaseURL"));
        if (str != null && AbstractC5619b.m9350w(str)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = str;
            }
            return AbstractC8367u.m13994w(new C8973b(parseInt, parseInt2, str, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C8973b c8973b = (C8973b) arrayList.get(i8);
            String m9325E = AbstractC5619b.m9325E(c8973b.f37563a, str);
            String str2 = attributeValue3 == null ? m9325E : attributeValue3;
            if (z8) {
                parseInt = c8973b.f37565c;
                parseInt2 = c8973b.f37566d;
                str2 = c8973b.f37564b;
            }
            arrayList2.add(new C8973b(parseInt, parseInt2, m9325E, str2));
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016c  */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.UUID] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4, types: [byte[]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m15058f(XmlPullParser xmlPullParser) {
        String str;
        ?? r8;
        String str2;
        String str3;
        ?? r9;
        char c6;
        String str4;
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue != null) {
            String m11801z = AbstractC6581D.m11801z(attributeValue);
            m11801z.getClass();
            switch (m11801z.hashCode()) {
                case -1980789791:
                    if (m11801z.equals("urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 489446379:
                    if (m11801z.equals("urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 755418770:
                    if (m11801z.equals("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1812765994:
                    if (m11801z.equals("urn:mpeg:dash:mp4protection:2011")) {
                        c6 = 3;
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
                    r8 = AbstractC4687g.f18336c;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 1:
                    r8 = AbstractC4687g.f18338e;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 2:
                    r8 = AbstractC4687g.f18337d;
                    str = null;
                    str2 = null;
                    str3 = str2;
                    r9 = str2;
                    break;
                case 3:
                    str = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= attributeCount) {
                            str4 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i8);
                            int indexOf = attributeName.indexOf(58);
                            if (indexOf != -1) {
                                attributeName = attributeName.substring(indexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                str4 = xmlPullParser.getAttributeValue(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(str4) && !"00000000-0000-0000-0000-000000000000".equals(str4)) {
                        String[] split = str4.split("\\s+");
                        UUID[] uuidArr = new UUID[split.length];
                        for (int i9 = 0; i9 < split.length; i9++) {
                            uuidArr[i9] = UUID.fromString(split[i9]);
                        }
                        r8 = AbstractC4687g.f18335b;
                        str3 = null;
                        r9 = AbstractC6486p.m11242a(r8, uuidArr, null);
                        break;
                    } else {
                        AbstractC5622e.m9364k("MpdParser", "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute.");
                        r8 = null;
                        str2 = r8;
                        str3 = str2;
                        r9 = str2;
                        break;
                    }
                    break;
            }
            do {
                xmlPullParser.next();
                if ((!AbstractC5619b.m9321A(xmlPullParser, "clearkey:Laurl") || AbstractC5619b.m9321A(xmlPullParser, "dashif:Laurl")) && xmlPullParser.next() == 4) {
                    str3 = xmlPullParser.getText();
                    r9 = r9;
                } else if (AbstractC5619b.m9321A(xmlPullParser, "ms:laurl")) {
                    str3 = xmlPullParser.getAttributeValue(null, "licenseUrl");
                    r9 = r9;
                } else {
                    if (r9 == 0 && xmlPullParser.getEventType() == 2) {
                        String name = xmlPullParser.getName();
                        int indexOf2 = name.indexOf(58);
                        if (indexOf2 != -1) {
                            name = name.substring(indexOf2 + 1);
                        }
                        if (name.equals("pssh") && xmlPullParser.next() == 4) {
                            byte[] decode = Base64.decode(xmlPullParser.getText(), 0);
                            C6483m m11251j = AbstractC6486p.m11251j(decode);
                            UUID uuid = m11251j == null ? null : (UUID) m11251j.f26160o;
                            if (uuid == null) {
                                AbstractC5622e.m9364k("MpdParser", "Skipping malformed cenc:pssh data");
                                r8 = uuid;
                                r9 = 0;
                            } else {
                                UUID uuid2 = uuid;
                                r9 = decode;
                                r8 = uuid2;
                            }
                        }
                    }
                    if (r9 == 0) {
                        ?? r11 = AbstractC4687g.f18338e;
                        if (r11.equals(r8) && AbstractC5619b.m9321A(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                            r9 = AbstractC6486p.m11242a(r11, null, Base64.decode(xmlPullParser.getText(), 0));
                        }
                    }
                    m15054b(xmlPullParser);
                    r9 = r9;
                }
            } while (!AbstractC5619b.m9352y(xmlPullParser, "ContentProtection"));
            return Pair.create(str, r8 != null ? new C4699m(r8, str3, "video/mp4", r9) : null);
        }
        str = null;
        r8 = null;
        str2 = r8;
        str3 = str2;
        r9 = str2;
        do {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "clearkey:Laurl")) {
            }
            str3 = xmlPullParser.getText();
            r9 = r9;
        } while (!AbstractC5619b.m9352y(xmlPullParser, "ContentProtection"));
        return Pair.create(str, r8 != null ? new C4699m(r8, str3, "video/mp4", r9) : null);
    }

    /* renamed from: g */
    public static int m15059g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "contentType");
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if ("video".equals(attributeValue)) {
            return 2;
        }
        if ("text".equals(attributeValue)) {
            return 3;
        }
        return "image".equals(attributeValue) ? 4 : -1;
    }

    /* renamed from: h */
    public static C8977f m15060h(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!AbstractC5619b.m9352y(xmlPullParser, str));
        return new C8977f(attributeValue, attributeValue2, str2);
    }

    /* renamed from: i */
    public static long m15061i(XmlPullParser xmlPullParser, String str, long j8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j8;
        }
        Matcher matcher = AbstractC5617G.f22449e.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean isEmpty = TextUtils.isEmpty(matcher.group(1));
        String group = matcher.group(3);
        double parseDouble = group != null ? Double.parseDouble(group) * 3.1556908E7d : 0.0d;
        String group2 = matcher.group(5);
        double parseDouble2 = parseDouble + (group2 != null ? Double.parseDouble(group2) * 2629739.0d : 0.0d);
        String group3 = matcher.group(7);
        double parseDouble3 = parseDouble2 + (group3 != null ? Double.parseDouble(group3) * 86400.0d : 0.0d);
        String group4 = matcher.group(10);
        double parseDouble4 = parseDouble3 + (group4 != null ? Double.parseDouble(group4) * 3600.0d : 0.0d);
        String group5 = matcher.group(12);
        double parseDouble5 = parseDouble4 + (group5 != null ? Double.parseDouble(group5) * 60.0d : 0.0d);
        String group6 = matcher.group(14);
        long parseDouble6 = (long) ((parseDouble5 + (group6 != null ? Double.parseDouble(group6) : 0.0d)) * 1000.0d);
        return !isEmpty ? -parseDouble6 : parseDouble6;
    }

    /* renamed from: j */
    public static float m15062j(XmlPullParser xmlPullParser, float f8) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = f37586n.matcher(attributeValue);
            if (matcher.matches()) {
                int parseInt = Integer.parseInt(matcher.group(1));
                return !TextUtils.isEmpty(matcher.group(2)) ? parseInt / Integer.parseInt(r2) : parseInt;
            }
        }
        return f8;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0949, code lost:
    
        r4 = "audio/eac3-joc";
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0959, code lost:
    
        if ("audio/eac3-joc".equals(r4) != false) goto L325;
     */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0c60 A[LOOP:11: B:342:0x06be->B:350:0x0c60, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x08c5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x09c5  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x09eb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x135f A[LOOP:1: B:34:0x00d5->B:42:0x135f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x132d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0b09  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0b17  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x0c2e  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0c32  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0c19  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0b37  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0b20  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0ae3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0961  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8974c m15063k(XmlPullParser xmlPullParser, Uri uri) {
        boolean z8;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z9;
        long j8;
        ArrayList arrayList3;
        long j9;
        Uri uri2;
        C4652F c4652f;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String str;
        String str2;
        ArrayList arrayList6;
        String str3;
        String str4;
        long j10;
        long j11;
        long j12;
        ArrayList arrayList7;
        long j13;
        ByteArrayOutputStream byteArrayOutputStream;
        String str5;
        String str6;
        String str7;
        String str8;
        long j14;
        ByteArrayOutputStream byteArrayOutputStream2;
        ArrayList arrayList8;
        long j15;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        long j16;
        long j17;
        String str9;
        ArrayList arrayList13;
        ArrayList arrayList14;
        float f8;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        long j18;
        long j19;
        int i8;
        String str20;
        ArrayList arrayList17;
        long j20;
        String str21;
        ArrayList arrayList18;
        String str22;
        int parseInt;
        String str23;
        int parseInt2;
        float f9;
        String str24;
        String str25;
        String str26;
        long j21;
        int i9;
        String str27;
        long j22;
        long j23;
        ArrayList arrayList19;
        ArrayList arrayList20;
        String str28;
        int i10;
        String str29;
        String str30;
        ArrayList arrayList21;
        String str31;
        String str32;
        String str33;
        long j24;
        String str34;
        ArrayList arrayList22;
        ArrayList arrayList23;
        char c6;
        long j25;
        ArrayList arrayList24;
        ArrayList arrayList25;
        String str35;
        long j26;
        AbstractC8990s abstractC8990s;
        int i11;
        String str36;
        String str37;
        String str38;
        ArrayList arrayList26;
        String str39;
        String str40;
        int i12;
        ArrayList arrayList27;
        int i13;
        int i14;
        int i15;
        ArrayList arrayList28;
        Pair pair;
        int i16;
        String str41;
        int parseInt3;
        int i17;
        String str42;
        int i18;
        String str43;
        ArrayList arrayList29;
        char c8;
        int i19;
        String str44;
        long j27;
        int i20;
        ArrayList arrayList30;
        AbstractC8984m c8982k;
        String str45;
        ArrayList arrayList31;
        String str46;
        long j28;
        long j29;
        long j30;
        String[] strArr = new String[0];
        String str47 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArr = attributeValue.split(",");
        }
        int length = strArr.length;
        int i21 = 0;
        while (true) {
            if (i21 >= length) {
                z8 = false;
                break;
            }
            if (strArr[i21].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z8 = true;
                break;
            }
            i21++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long m9280Y = attributeValue2 == null ? -9223372036854775807L : AbstractC5617G.m9280Y(attributeValue2);
        long m15061i = m15061i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long m15061i2 = m15061i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean equals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long m15061i3 = equals ? m15061i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long m15061i4 = equals ? m15061i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long m15061i5 = equals ? m15061i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long m9280Y2 = attributeValue3 == null ? -9223372036854775807L : AbstractC5617G.m9280Y(attributeValue3);
        long j31 = equals ? 0L : -9223372036854775807L;
        ArrayList m13994w = AbstractC8367u.m13994w(new C8973b(z8 ? 1 : Integer.MIN_VALUE, 1, uri.toString(), uri.toString()));
        ArrayList arrayList32 = new ArrayList();
        ArrayList arrayList33 = new ArrayList();
        long j32 = -9223372036854775807L;
        long j33 = equals ? -9223372036854775807L : 0L;
        C8980i c8980i = null;
        C8991t c8991t = null;
        Uri uri3 = null;
        C4652F c4652f2 = null;
        boolean z10 = false;
        boolean z11 = false;
        while (true) {
            xmlPullParser.next();
            String str48 = "BaseURL";
            if (AbstractC5619b.m9321A(xmlPullParser, "BaseURL")) {
                if (!z10) {
                    j31 = m15056d(xmlPullParser, j31);
                    z10 = true;
                }
                arrayList33.addAll(m15057e(xmlPullParser, m13994w, z8));
                z9 = z8;
                arrayList2 = arrayList33;
                j8 = m15061i4;
                arrayList = m13994w;
                arrayList3 = arrayList32;
                j9 = j32;
                uri2 = uri3;
                c4652f = c4652f2;
            } else {
                String str49 = "lang";
                if (AbstractC5619b.m9321A(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str47, "moreInformationURL");
                    String str50 = attributeValue4 == null ? str47 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str47, "lang");
                    String str51 = attributeValue5 == null ? str47 : attributeValue5;
                    String str52 = str47;
                    String str53 = str52;
                    String str54 = str53;
                    while (true) {
                        xmlPullParser.next();
                        if (AbstractC5619b.m9321A(xmlPullParser, "Title")) {
                            str52 = xmlPullParser.nextText();
                        } else if (AbstractC5619b.m9321A(xmlPullParser, "Source")) {
                            str53 = xmlPullParser.nextText();
                        } else if (AbstractC5619b.m9321A(xmlPullParser, "Copyright")) {
                            str54 = xmlPullParser.nextText();
                        } else {
                            m15054b(xmlPullParser);
                        }
                        String str55 = str52;
                        String str56 = str53;
                        String str57 = str54;
                        if (AbstractC5619b.m9352y(xmlPullParser, "ProgramInformation")) {
                            z9 = z8;
                            arrayList2 = arrayList33;
                            j8 = m15061i4;
                            arrayList3 = arrayList32;
                            c8980i = new C8980i(str55, str56, str57, str50, str51);
                            arrayList = m13994w;
                            j9 = j32;
                            uri2 = uri3;
                            c4652f = c4652f2;
                        } else {
                            str52 = str55;
                            str53 = str56;
                            str54 = str57;
                        }
                    }
                } else {
                    String str58 = "value";
                    arrayList = m13994w;
                    if (AbstractC5619b.m9321A(xmlPullParser, "UTCTiming")) {
                        z9 = z8;
                        arrayList2 = arrayList33;
                        c8991t = new C8991t(xmlPullParser.getAttributeValue(str47, "schemeIdUri"), 0, xmlPullParser.getAttributeValue(str47, "value"));
                        arrayList3 = arrayList32;
                        j9 = j32;
                        uri2 = uri3;
                        c4652f = c4652f2;
                        j8 = m15061i4;
                    } else if (AbstractC5619b.m9321A(xmlPullParser, "Location")) {
                        z9 = z8;
                        arrayList2 = arrayList33;
                        j8 = m15061i4;
                        arrayList3 = arrayList32;
                        j9 = j32;
                        uri2 = AbstractC5619b.m9326F(uri.toString(), xmlPullParser.nextText());
                        c4652f = c4652f2;
                    } else if (AbstractC5619b.m9321A(xmlPullParser, "ServiceDescription")) {
                        long j34 = j32;
                        long j35 = j34;
                        long j36 = j35;
                        float f10 = -3.4028235E38f;
                        float f11 = -3.4028235E38f;
                        while (true) {
                            xmlPullParser.next();
                            arrayList2 = arrayList33;
                            if (AbstractC5619b.m9321A(xmlPullParser, "Latency")) {
                                String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                long parseLong = attributeValue6 == null ? j32 : Long.parseLong(attributeValue6);
                                String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                long parseLong2 = attributeValue7 == null ? j32 : Long.parseLong(attributeValue7);
                                String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                j28 = j31;
                                j34 = parseLong;
                                j30 = attributeValue8 == null ? j32 : Long.parseLong(attributeValue8);
                                j29 = parseLong2;
                            } else {
                                j28 = j31;
                                if (AbstractC5619b.m9321A(xmlPullParser, "PlaybackRate")) {
                                    String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                    f10 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                    String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                    f11 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                }
                                j29 = j35;
                                j30 = j36;
                            }
                            if (AbstractC5619b.m9352y(xmlPullParser, "ServiceDescription")) {
                                C4652F c4652f3 = new C4652F();
                                c4652f3.f18046a = j34;
                                c4652f3.f18047b = j29;
                                c4652f3.f18048c = j30;
                                c4652f3.f18049d = f10;
                                c4652f3.f18050e = f11;
                                z9 = z8;
                                j8 = m15061i4;
                                arrayList3 = arrayList32;
                                j9 = j32;
                                uri2 = uri3;
                                j31 = j28;
                                c4652f = c4652f3;
                            } else {
                                j35 = j29;
                                j36 = j30;
                                arrayList33 = arrayList2;
                                j31 = j28;
                            }
                        }
                    } else {
                        arrayList2 = arrayList33;
                        long j37 = j31;
                        String str59 = "Period";
                        if (!AbstractC5619b.m9321A(xmlPullParser, "Period") || z11) {
                            z9 = z8;
                            j8 = m15061i4;
                            arrayList3 = arrayList32;
                            j9 = j32;
                            m15054b(xmlPullParser);
                            uri2 = uri3;
                            c4652f = c4652f2;
                            j31 = j37;
                            j33 = j33;
                        } else {
                            ArrayList arrayList34 = !arrayList2.isEmpty() ? arrayList2 : arrayList;
                            String str60 = "id";
                            String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                            long m15061i6 = m15061i(xmlPullParser, "start", j33);
                            long j38 = m9280Y != j32 ? m9280Y + m15061i6 : j32;
                            ArrayList arrayList35 = arrayList32;
                            long j39 = j33;
                            long j40 = j32;
                            long m15061i7 = m15061i(xmlPullParser, "duration", j40);
                            String str61 = "duration";
                            ArrayList arrayList36 = new ArrayList();
                            String str62 = "schemeIdUri";
                            ArrayList arrayList37 = new ArrayList();
                            ArrayList arrayList38 = new ArrayList();
                            long j41 = j40;
                            long j42 = j37;
                            boolean z12 = false;
                            AbstractC8990s abstractC8990s2 = null;
                            while (true) {
                                xmlPullParser.next();
                                if (AbstractC5619b.m9321A(xmlPullParser, str48)) {
                                    if (!z12) {
                                        j42 = m15056d(xmlPullParser, j42);
                                        z12 = true;
                                    }
                                    arrayList38.addAll(m15057e(xmlPullParser, arrayList34, z8));
                                    z9 = z8;
                                    arrayList5 = arrayList34;
                                    str4 = str60;
                                    j11 = j38;
                                    str = str48;
                                    str2 = str58;
                                    arrayList4 = arrayList38;
                                    arrayList7 = arrayList36;
                                    str3 = str49;
                                    arrayList6 = arrayList37;
                                    str59 = str59;
                                    j9 = -9223372036854775807L;
                                    j10 = j42;
                                    j8 = m15061i4;
                                    j12 = m15061i7;
                                } else {
                                    String str63 = str59;
                                    arrayList4 = arrayList38;
                                    ArrayList arrayList39 = arrayList36;
                                    String str64 = str58;
                                    if (AbstractC5619b.m9321A(xmlPullParser, "AdaptationSet")) {
                                        String str65 = "SegmentTemplate";
                                        ArrayList arrayList40 = !arrayList4.isEmpty() ? arrayList4 : arrayList34;
                                        String str66 = "AdaptationSet";
                                        String attributeValue12 = xmlPullParser.getAttributeValue(null, str60);
                                        long parseLong3 = attributeValue12 == null ? -1L : Long.parseLong(attributeValue12);
                                        int m15059g = m15059g(xmlPullParser);
                                        arrayList5 = arrayList34;
                                        String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                        long j43 = j42;
                                        String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                        long j44 = j38;
                                        String attributeValue15 = xmlPullParser.getAttributeValue(null, "scte214:supplementalCodecs");
                                        xmlPullParser.getAttributeValue(null, "scte214:supplementalProfiles");
                                        long j45 = m15061i4;
                                        String attributeValue16 = xmlPullParser.getAttributeValue(null, "width");
                                        int parseInt4 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                        String attributeValue17 = xmlPullParser.getAttributeValue(null, "height");
                                        int parseInt5 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                        float m15062j = m15062j(xmlPullParser, -1.0f);
                                        String str67 = "SegmentList";
                                        String str68 = "SegmentBase";
                                        String attributeValue18 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                        int parseInt6 = attributeValue18 == null ? -1 : Integer.parseInt(attributeValue18);
                                        String attributeValue19 = xmlPullParser.getAttributeValue(null, str49);
                                        String str69 = "audioSamplingRate";
                                        String attributeValue20 = xmlPullParser.getAttributeValue(null, "label");
                                        ArrayList arrayList41 = new ArrayList();
                                        String str70 = attributeValue20;
                                        ArrayList arrayList42 = new ArrayList();
                                        ArrayList arrayList43 = arrayList41;
                                        ArrayList arrayList44 = new ArrayList();
                                        ArrayList arrayList45 = new ArrayList();
                                        float f12 = m15062j;
                                        ArrayList arrayList46 = new ArrayList();
                                        String str71 = "height";
                                        ArrayList arrayList47 = new ArrayList();
                                        String str72 = "width";
                                        ArrayList arrayList48 = new ArrayList();
                                        String str73 = "scte214:supplementalProfiles";
                                        ArrayList arrayList49 = new ArrayList();
                                        ArrayList arrayList50 = new ArrayList();
                                        String str74 = "mimeType";
                                        String str75 = str60;
                                        String str76 = "codecs";
                                        String str77 = "scte214:supplementalCodecs";
                                        AbstractC8990s abstractC8990s3 = abstractC8990s2;
                                        long j46 = j41;
                                        int i22 = m15059g;
                                        long j47 = j43;
                                        String str78 = attributeValue19;
                                        boolean z13 = false;
                                        String str79 = null;
                                        int i23 = -1;
                                        while (true) {
                                            xmlPullParser.next();
                                            if (AbstractC5619b.m9321A(xmlPullParser, str48)) {
                                                if (!z13) {
                                                    j47 = m15056d(xmlPullParser, j47);
                                                    z13 = true;
                                                }
                                                long j48 = j47;
                                                arrayList50.addAll(m15057e(xmlPullParser, arrayList40, z8));
                                                arrayList10 = arrayList46;
                                                arrayList11 = arrayList50;
                                                str = str48;
                                                arrayList12 = arrayList45;
                                                arrayList9 = arrayList42;
                                                str22 = str66;
                                                str2 = str64;
                                                j17 = j43;
                                                j18 = j44;
                                                str18 = str68;
                                                str9 = str69;
                                                arrayList18 = arrayList43;
                                                arrayList17 = arrayList44;
                                                f8 = f12;
                                                str10 = str71;
                                                str11 = str73;
                                                str12 = str77;
                                                str13 = str76;
                                                str4 = str75;
                                                str14 = str74;
                                                j15 = j48;
                                                str16 = attributeValue14;
                                                arrayList15 = arrayList48;
                                                arrayList16 = arrayList47;
                                                arrayList8 = arrayList40;
                                                str21 = str49;
                                                str20 = str65;
                                                str17 = str67;
                                                z9 = z8;
                                                str19 = str78;
                                                j19 = m15061i7;
                                            } else {
                                                arrayList8 = arrayList40;
                                                if (AbstractC5619b.m9321A(xmlPullParser, "ContentProtection")) {
                                                    Pair m15058f = m15058f(xmlPullParser);
                                                    j15 = j47;
                                                    Object obj = m15058f.first;
                                                    if (obj != null) {
                                                        str79 = (String) obj;
                                                    }
                                                    Object obj2 = m15058f.second;
                                                    if (obj2 != null) {
                                                        arrayList42.add((C4699m) obj2);
                                                    }
                                                } else {
                                                    j15 = j47;
                                                    if (AbstractC5619b.m9321A(xmlPullParser, "ContentComponent")) {
                                                        String attributeValue21 = xmlPullParser.getAttributeValue(null, str49);
                                                        if (str78 == null) {
                                                            str78 = attributeValue21;
                                                        } else if (attributeValue21 != null) {
                                                            AbstractC3489c.m6426F(str78.equals(attributeValue21));
                                                        }
                                                        int m15059g2 = m15059g(xmlPullParser);
                                                        if (i22 == -1) {
                                                            i22 = m15059g2;
                                                        } else if (m15059g2 != -1) {
                                                            AbstractC3489c.m6426F(i22 == m15059g2);
                                                        }
                                                    } else {
                                                        if (AbstractC5619b.m9321A(xmlPullParser, "Role")) {
                                                            arrayList46.add(m15060h(xmlPullParser, "Role"));
                                                        } else {
                                                            String str80 = "AudioChannelConfiguration";
                                                            if (AbstractC5619b.m9321A(xmlPullParser, "AudioChannelConfiguration")) {
                                                                i23 = m15055c(xmlPullParser, attributeValue14);
                                                            } else if (AbstractC5619b.m9321A(xmlPullParser, "Accessibility")) {
                                                                arrayList45.add(m15060h(xmlPullParser, "Accessibility"));
                                                            } else if (AbstractC5619b.m9321A(xmlPullParser, "EssentialProperty")) {
                                                                arrayList47.add(m15060h(xmlPullParser, "EssentialProperty"));
                                                            } else {
                                                                arrayList9 = arrayList42;
                                                                if (AbstractC5619b.m9321A(xmlPullParser, "SupplementalProperty")) {
                                                                    arrayList48.add(m15060h(xmlPullParser, "SupplementalProperty"));
                                                                    arrayList10 = arrayList46;
                                                                    i8 = i22;
                                                                    arrayList11 = arrayList50;
                                                                    str = str48;
                                                                    arrayList12 = arrayList45;
                                                                    str2 = str64;
                                                                    j17 = j43;
                                                                    j18 = j44;
                                                                    str17 = str67;
                                                                    str18 = str68;
                                                                    str9 = str69;
                                                                    arrayList18 = arrayList43;
                                                                    arrayList17 = arrayList44;
                                                                    f8 = f12;
                                                                    str10 = str71;
                                                                    str11 = str73;
                                                                    str12 = str77;
                                                                    str13 = str76;
                                                                    str4 = str75;
                                                                    str14 = str74;
                                                                    z9 = z8;
                                                                    arrayList15 = arrayList48;
                                                                    arrayList16 = arrayList47;
                                                                    str21 = str49;
                                                                    str15 = str66;
                                                                    str20 = str65;
                                                                    str19 = str78;
                                                                    str16 = attributeValue14;
                                                                    j19 = m15061i7;
                                                                    j20 = j46;
                                                                    j46 = j20;
                                                                    str22 = str15;
                                                                    i22 = i8;
                                                                } else {
                                                                    String str81 = str49;
                                                                    String str82 = "Representation";
                                                                    if (AbstractC5619b.m9321A(xmlPullParser, "Representation")) {
                                                                        String str83 = "EssentialProperty";
                                                                        String str84 = str75;
                                                                        String str85 = "SupplementalProperty";
                                                                        ArrayList arrayList51 = !arrayList50.isEmpty() ? arrayList50 : arrayList8;
                                                                        ArrayList arrayList52 = arrayList46;
                                                                        String str86 = "InbandEventStream";
                                                                        String attributeValue22 = xmlPullParser.getAttributeValue(null, str84);
                                                                        str4 = str84;
                                                                        String attributeValue23 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                        if (attributeValue23 == null) {
                                                                            str23 = str74;
                                                                            parseInt = -1;
                                                                        } else {
                                                                            String str87 = str74;
                                                                            parseInt = Integer.parseInt(attributeValue23);
                                                                            str23 = str87;
                                                                        }
                                                                        String attributeValue24 = xmlPullParser.getAttributeValue(null, str23);
                                                                        String str88 = str76;
                                                                        str14 = str23;
                                                                        String str89 = attributeValue24 == null ? attributeValue13 : attributeValue24;
                                                                        String attributeValue25 = xmlPullParser.getAttributeValue(null, str88);
                                                                        String str90 = str77;
                                                                        str13 = str88;
                                                                        String str91 = attributeValue25 == null ? attributeValue14 : attributeValue25;
                                                                        String attributeValue26 = xmlPullParser.getAttributeValue(null, str90);
                                                                        String str92 = str73;
                                                                        str12 = str90;
                                                                        String str93 = attributeValue26 == null ? attributeValue15 : attributeValue26;
                                                                        xmlPullParser.getAttributeValue(null, str92);
                                                                        str11 = str92;
                                                                        String str94 = str72;
                                                                        String attributeValue27 = xmlPullParser.getAttributeValue(null, str94);
                                                                        int parseInt7 = attributeValue27 == null ? parseInt4 : Integer.parseInt(attributeValue27);
                                                                        str72 = str94;
                                                                        String str95 = str71;
                                                                        String attributeValue28 = xmlPullParser.getAttributeValue(null, str95);
                                                                        if (attributeValue28 == null) {
                                                                            parseInt2 = parseInt5;
                                                                            str24 = "ContentProtection";
                                                                            f9 = f12;
                                                                        } else {
                                                                            parseInt2 = Integer.parseInt(attributeValue28);
                                                                            f9 = f12;
                                                                            str24 = "ContentProtection";
                                                                        }
                                                                        float m15062j2 = m15062j(xmlPullParser, f9);
                                                                        String str96 = str69;
                                                                        f8 = f9;
                                                                        String attributeValue29 = xmlPullParser.getAttributeValue(null, str96);
                                                                        int parseInt8 = attributeValue29 == null ? parseInt6 : Integer.parseInt(attributeValue29);
                                                                        str9 = str96;
                                                                        ArrayList arrayList53 = new ArrayList();
                                                                        ArrayList arrayList54 = new ArrayList();
                                                                        ArrayList arrayList55 = new ArrayList(arrayList47);
                                                                        ArrayList arrayList56 = new ArrayList(arrayList48);
                                                                        ArrayList arrayList57 = new ArrayList();
                                                                        String str97 = null;
                                                                        String str98 = attributeValue14;
                                                                        int i24 = i22;
                                                                        AbstractC8990s abstractC8990s4 = abstractC8990s3;
                                                                        long j49 = j46;
                                                                        int i25 = i23;
                                                                        long j50 = j15;
                                                                        boolean z14 = false;
                                                                        while (true) {
                                                                            xmlPullParser.next();
                                                                            if (AbstractC5619b.m9321A(xmlPullParser, str48)) {
                                                                                if (!z14) {
                                                                                    j50 = m15056d(xmlPullParser, j50);
                                                                                    z14 = true;
                                                                                }
                                                                                arrayList57.addAll(m15057e(xmlPullParser, arrayList51, z8));
                                                                            } else if (AbstractC5619b.m9321A(xmlPullParser, str80)) {
                                                                                i25 = m15055c(xmlPullParser, str91);
                                                                            } else {
                                                                                String str99 = str68;
                                                                                if (AbstractC5619b.m9321A(xmlPullParser, str99)) {
                                                                                    str68 = str99;
                                                                                    abstractC8990s4 = m15067o(xmlPullParser, (C8989r) abstractC8990s4);
                                                                                } else {
                                                                                    String str100 = str67;
                                                                                    if (AbstractC5619b.m9321A(xmlPullParser, str100)) {
                                                                                        str25 = str100;
                                                                                        z9 = z8;
                                                                                        long j51 = j49;
                                                                                        arrayList11 = arrayList50;
                                                                                        str = str48;
                                                                                        long m15056d = m15056d(xmlPullParser, j51);
                                                                                        j17 = j43;
                                                                                        str10 = str95;
                                                                                        arrayList15 = arrayList48;
                                                                                        long j52 = j45;
                                                                                        str26 = str80;
                                                                                        long j53 = j44;
                                                                                        i9 = i24;
                                                                                        arrayList16 = arrayList47;
                                                                                        str27 = str66;
                                                                                        str16 = str98;
                                                                                        String str101 = str91;
                                                                                        String str102 = str78;
                                                                                        long j54 = m15061i7;
                                                                                        arrayList19 = arrayList57;
                                                                                        arrayList20 = arrayList51;
                                                                                        str28 = str83;
                                                                                        i10 = parseInt;
                                                                                        str29 = str101;
                                                                                        AbstractC8990s m15068p = m15068p(xmlPullParser, (C8986o) abstractC8990s4, j53, j54, j50, m15056d, j52);
                                                                                        j22 = j50;
                                                                                        j23 = j54;
                                                                                        j21 = j53;
                                                                                        arrayList21 = arrayList45;
                                                                                        str2 = str64;
                                                                                        str30 = str65;
                                                                                        str32 = str99;
                                                                                        arrayList13 = arrayList43;
                                                                                        arrayList14 = arrayList44;
                                                                                        str33 = str24;
                                                                                        arrayList24 = arrayList55;
                                                                                        arrayList25 = arrayList56;
                                                                                        c6 = 1;
                                                                                        j25 = m15056d;
                                                                                        j24 = j52;
                                                                                        str31 = str102;
                                                                                        str34 = str86;
                                                                                        abstractC8990s = m15068p;
                                                                                        arrayList22 = arrayList53;
                                                                                        arrayList23 = arrayList54;
                                                                                    } else {
                                                                                        str25 = str100;
                                                                                        z9 = z8;
                                                                                        j17 = j43;
                                                                                        long j55 = j49;
                                                                                        str10 = str95;
                                                                                        arrayList11 = arrayList50;
                                                                                        str = str48;
                                                                                        arrayList15 = arrayList48;
                                                                                        long j56 = j45;
                                                                                        str26 = str80;
                                                                                        j21 = j44;
                                                                                        i9 = i24;
                                                                                        arrayList16 = arrayList47;
                                                                                        str27 = str66;
                                                                                        str16 = str98;
                                                                                        j22 = j50;
                                                                                        String str103 = str65;
                                                                                        String str104 = str91;
                                                                                        String str105 = str78;
                                                                                        j23 = m15061i7;
                                                                                        arrayList19 = arrayList57;
                                                                                        arrayList20 = arrayList51;
                                                                                        str28 = str83;
                                                                                        i10 = parseInt;
                                                                                        str29 = str104;
                                                                                        if (AbstractC5619b.m9321A(xmlPullParser, str103)) {
                                                                                            j24 = j56;
                                                                                            long m15056d2 = m15056d(xmlPullParser, j55);
                                                                                            str30 = str103;
                                                                                            arrayList21 = arrayList45;
                                                                                            str31 = str105;
                                                                                            str2 = str64;
                                                                                            str32 = str99;
                                                                                            arrayList13 = arrayList43;
                                                                                            arrayList14 = arrayList44;
                                                                                            j25 = m15056d2;
                                                                                            str33 = str24;
                                                                                            str34 = str86;
                                                                                            abstractC8990s = m15069q(xmlPullParser, (C8987p) abstractC8990s4, arrayList15, j21, j23, j22, m15056d2, j24);
                                                                                            arrayList22 = arrayList53;
                                                                                        } else {
                                                                                            str30 = str103;
                                                                                            arrayList21 = arrayList45;
                                                                                            str31 = str105;
                                                                                            str2 = str64;
                                                                                            str32 = str99;
                                                                                            arrayList13 = arrayList43;
                                                                                            arrayList14 = arrayList44;
                                                                                            str33 = str24;
                                                                                            j24 = j56;
                                                                                            if (AbstractC5619b.m9321A(xmlPullParser, str33)) {
                                                                                                Pair m15058f2 = m15058f(xmlPullParser);
                                                                                                Object obj3 = m15058f2.first;
                                                                                                if (obj3 != null) {
                                                                                                    str97 = (String) obj3;
                                                                                                }
                                                                                                Object obj4 = m15058f2.second;
                                                                                                if (obj4 != null) {
                                                                                                    arrayList22 = arrayList53;
                                                                                                    arrayList22.add((C4699m) obj4);
                                                                                                } else {
                                                                                                    arrayList22 = arrayList53;
                                                                                                }
                                                                                                j25 = j55;
                                                                                                str34 = str86;
                                                                                                abstractC8990s = abstractC8990s4;
                                                                                            } else {
                                                                                                str34 = str86;
                                                                                                arrayList22 = arrayList53;
                                                                                                if (AbstractC5619b.m9321A(xmlPullParser, str34)) {
                                                                                                    arrayList23 = arrayList54;
                                                                                                    c6 = 1;
                                                                                                    arrayList23.add(m15060h(xmlPullParser, str34));
                                                                                                    j25 = j55;
                                                                                                    arrayList24 = arrayList55;
                                                                                                } else {
                                                                                                    arrayList23 = arrayList54;
                                                                                                    c6 = 1;
                                                                                                    if (AbstractC5619b.m9321A(xmlPullParser, str28)) {
                                                                                                        j25 = j55;
                                                                                                        arrayList24 = arrayList55;
                                                                                                        arrayList24.add(m15060h(xmlPullParser, str28));
                                                                                                    } else {
                                                                                                        j25 = j55;
                                                                                                        String str106 = str85;
                                                                                                        arrayList24 = arrayList55;
                                                                                                        if (AbstractC5619b.m9321A(xmlPullParser, str106)) {
                                                                                                            C8977f m15060h = m15060h(xmlPullParser, str106);
                                                                                                            str85 = str106;
                                                                                                            arrayList25 = arrayList56;
                                                                                                            arrayList25.add(m15060h);
                                                                                                        } else {
                                                                                                            str85 = str106;
                                                                                                            arrayList25 = arrayList56;
                                                                                                            m15054b(xmlPullParser);
                                                                                                        }
                                                                                                        str35 = str82;
                                                                                                        j26 = j21;
                                                                                                        abstractC8990s = abstractC8990s4;
                                                                                                        i11 = i25;
                                                                                                        str36 = str97;
                                                                                                        if (AbstractC5619b.m9352y(xmlPullParser, str35)) {
                                                                                                            arrayList55 = arrayList24;
                                                                                                            arrayList56 = arrayList25;
                                                                                                            long j57 = j23;
                                                                                                            arrayList53 = arrayList22;
                                                                                                            i25 = i11;
                                                                                                            str24 = str33;
                                                                                                            parseInt = i10;
                                                                                                            arrayList54 = arrayList23;
                                                                                                            arrayList57 = arrayList19;
                                                                                                            str91 = str29;
                                                                                                            str78 = str31;
                                                                                                            str80 = str26;
                                                                                                            z8 = z9;
                                                                                                            j50 = j22;
                                                                                                            str97 = str36;
                                                                                                            str48 = str;
                                                                                                            str67 = str25;
                                                                                                            str64 = str2;
                                                                                                            str65 = str30;
                                                                                                            str68 = str32;
                                                                                                            abstractC8990s4 = abstractC8990s;
                                                                                                            str83 = str28;
                                                                                                            arrayList51 = arrayList20;
                                                                                                            str98 = str16;
                                                                                                            arrayList48 = arrayList15;
                                                                                                            str66 = str27;
                                                                                                            i24 = i9;
                                                                                                            m15061i7 = j57;
                                                                                                            j45 = j24;
                                                                                                            arrayList45 = arrayList21;
                                                                                                            arrayList47 = arrayList16;
                                                                                                            j44 = j26;
                                                                                                            str82 = str35;
                                                                                                            str86 = str34;
                                                                                                            str95 = str10;
                                                                                                            arrayList50 = arrayList11;
                                                                                                            j43 = j17;
                                                                                                            j49 = j25;
                                                                                                            arrayList43 = arrayList13;
                                                                                                            arrayList44 = arrayList14;
                                                                                                        } else {
                                                                                                            if (AbstractC4668T.m7737l(str89)) {
                                                                                                                str37 = AbstractC4668T.m7727b(str29);
                                                                                                            } else if (AbstractC4668T.m7741p(str89)) {
                                                                                                                str37 = AbstractC4668T.m7736k(str29);
                                                                                                            } else {
                                                                                                                if (AbstractC4668T.m7740o(str89) || AbstractC4668T.m7739n(str89)) {
                                                                                                                    str37 = str89;
                                                                                                                    str38 = str37;
                                                                                                                } else {
                                                                                                                    str38 = str89;
                                                                                                                    if ("application/mp4".equals(str38)) {
                                                                                                                        str37 = AbstractC4668T.m7730e(str29);
                                                                                                                        if ("text/vtt".equals(str37)) {
                                                                                                                            str37 = "application/x-mp4-vtt";
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        str37 = null;
                                                                                                                    }
                                                                                                                }
                                                                                                                if ("audio/eac3".equals(str37)) {
                                                                                                                    arrayList26 = arrayList25;
                                                                                                                    j16 = j23;
                                                                                                                } else {
                                                                                                                    int i26 = 0;
                                                                                                                    while (true) {
                                                                                                                        j16 = j23;
                                                                                                                        str39 = "ec+3";
                                                                                                                        if (i26 < arrayList25.size()) {
                                                                                                                            C8977f c8977f = (C8977f) arrayList25.get(i26);
                                                                                                                            arrayList26 = arrayList25;
                                                                                                                            String str107 = c8977f.f37592a;
                                                                                                                            int i27 = i26;
                                                                                                                            boolean equals2 = "tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str107);
                                                                                                                            String str108 = c8977f.f37593b;
                                                                                                                            if ((!equals2 || !"JOC".equals(str108)) && (!"tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str107) || !"ec+3".equals(str108))) {
                                                                                                                                i26 = i27 + 1;
                                                                                                                                arrayList25 = arrayList26;
                                                                                                                                j23 = j16;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            arrayList26 = arrayList25;
                                                                                                                            str37 = "audio/eac3";
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                                str39 = str29;
                                                                                                                str40 = str93;
                                                                                                                if (AbstractC4668T.m7738m(str39, str40)) {
                                                                                                                    str37 = "video/dolby-vision";
                                                                                                                    str39 = str40 != null ? str40 : str39;
                                                                                                                }
                                                                                                                i12 = 0;
                                                                                                                int i28 = 0;
                                                                                                                while (i12 < arrayList52.size()) {
                                                                                                                    ArrayList arrayList58 = arrayList52;
                                                                                                                    int i29 = i12;
                                                                                                                    C8977f c8977f2 = (C8977f) arrayList58.get(i12);
                                                                                                                    String str109 = str38;
                                                                                                                    if (AbstractC6581D.m11792q("urn:mpeg:dash:role:2011", c8977f2.f37592a)) {
                                                                                                                        String str110 = c8977f2.f37593b;
                                                                                                                        i28 = ((str110 != null && (str110.equals("forced_subtitle") || str110.equals("forced-subtitle"))) ? 2 : 0) | i28;
                                                                                                                    }
                                                                                                                    i12 = i29 + 1;
                                                                                                                    arrayList52 = arrayList58;
                                                                                                                    str38 = str109;
                                                                                                                }
                                                                                                                String str111 = str38;
                                                                                                                arrayList27 = arrayList52;
                                                                                                                i13 = 0;
                                                                                                                int i30 = 0;
                                                                                                                while (i13 < arrayList27.size()) {
                                                                                                                    C8977f c8977f3 = (C8977f) arrayList27.get(i13);
                                                                                                                    int i31 = i13;
                                                                                                                    if (AbstractC6581D.m11792q("urn:mpeg:dash:role:2011", c8977f3.f37592a)) {
                                                                                                                        i30 |= m15065m(c8977f3.f37593b);
                                                                                                                    }
                                                                                                                    i13 = i31 + 1;
                                                                                                                }
                                                                                                                i14 = 0;
                                                                                                                int i32 = 0;
                                                                                                                while (i14 < arrayList21.size()) {
                                                                                                                    ArrayList arrayList59 = arrayList21;
                                                                                                                    int i33 = i14;
                                                                                                                    C8977f c8977f4 = (C8977f) arrayList59.get(i14);
                                                                                                                    ArrayList arrayList60 = arrayList27;
                                                                                                                    boolean m11792q = AbstractC6581D.m11792q("urn:mpeg:dash:role:2011", c8977f4.f37592a);
                                                                                                                    String str112 = c8977f4.f37593b;
                                                                                                                    if (m11792q) {
                                                                                                                        i32 |= m15065m(str112);
                                                                                                                        arrayList29 = arrayList22;
                                                                                                                    } else {
                                                                                                                        arrayList29 = arrayList22;
                                                                                                                        if (AbstractC6581D.m11792q("urn:tva:metadata:cs:AudioPurposeCS:2007", c8977f4.f37592a)) {
                                                                                                                            if (str112 != null) {
                                                                                                                                switch (str112.hashCode()) {
                                                                                                                                    case 49:
                                                                                                                                        if (str112.equals("1")) {
                                                                                                                                            c8 = 0;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                    case 50:
                                                                                                                                        if (str112.equals("2")) {
                                                                                                                                            c8 = 1;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                    case 51:
                                                                                                                                        if (str112.equals("3")) {
                                                                                                                                            c8 = 2;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                    case 52:
                                                                                                                                        if (str112.equals("4")) {
                                                                                                                                            c8 = 3;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                    case 53:
                                                                                                                                    default:
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                    case 54:
                                                                                                                                        if (str112.equals("6")) {
                                                                                                                                            c8 = 4;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        c8 = 65535;
                                                                                                                                        break;
                                                                                                                                }
                                                                                                                                switch (c8) {
                                                                                                                                    case 0:
                                                                                                                                        i19 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                                                                                                                                        break;
                                                                                                                                    case 1:
                                                                                                                                        i19 = 2048;
                                                                                                                                        break;
                                                                                                                                    case 2:
                                                                                                                                        i19 = 4;
                                                                                                                                        break;
                                                                                                                                    case 3:
                                                                                                                                        i19 = 8;
                                                                                                                                        break;
                                                                                                                                    case 4:
                                                                                                                                        i19 = 1;
                                                                                                                                        break;
                                                                                                                                }
                                                                                                                                i32 |= i19;
                                                                                                                            }
                                                                                                                            i19 = 0;
                                                                                                                            i32 |= i19;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    i14 = i33 + 1;
                                                                                                                    arrayList21 = arrayList59;
                                                                                                                    arrayList27 = arrayList60;
                                                                                                                    arrayList22 = arrayList29;
                                                                                                                }
                                                                                                                arrayList10 = arrayList27;
                                                                                                                ArrayList arrayList61 = arrayList22;
                                                                                                                ArrayList arrayList62 = arrayList21;
                                                                                                                int m15066n = i30 | i32 | m15066n(arrayList24) | m15066n(arrayList26);
                                                                                                                i15 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i15 >= arrayList24.size()) {
                                                                                                                        C8977f c8977f5 = (C8977f) arrayList24.get(i15);
                                                                                                                        arrayList28 = arrayList24;
                                                                                                                        if ((AbstractC6581D.m11792q("http://dashif.org/thumbnail_tile", c8977f5.f37592a) || AbstractC6581D.m11792q("http://dashif.org/guidelines/thumbnail_tile", c8977f5.f37592a)) && (str43 = c8977f5.f37593b) != null) {
                                                                                                                            String str113 = AbstractC5617G.f22445a;
                                                                                                                            String[] split = str43.split("x", -1);
                                                                                                                            if (split.length != 2) {
                                                                                                                                continue;
                                                                                                                            } else {
                                                                                                                                try {
                                                                                                                                    pair = Pair.create(Integer.valueOf(Integer.parseInt(split[0])), Integer.valueOf(Integer.parseInt(split[c6])));
                                                                                                                                } catch (NumberFormatException unused) {
                                                                                                                                    continue;
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                        i15++;
                                                                                                                        arrayList24 = arrayList28;
                                                                                                                    } else {
                                                                                                                        arrayList28 = arrayList24;
                                                                                                                        pair = null;
                                                                                                                    }
                                                                                                                }
                                                                                                                C4709r c4709r = new C4709r();
                                                                                                                c4709r.f18468a = attributeValue22;
                                                                                                                c4709r.f18479l = AbstractC4668T.m7742q(str111);
                                                                                                                c4709r.f18480m = AbstractC4668T.m7742q(str37);
                                                                                                                c4709r.f18477j = str39;
                                                                                                                c4709r.f18476i = i10;
                                                                                                                c4709r.f18472e = i28;
                                                                                                                c4709r.f18473f = m15066n;
                                                                                                                String str114 = str31;
                                                                                                                c4709r.f18471d = str114;
                                                                                                                c4709r.f18465L = pair == null ? ((Integer) pair.first).intValue() : -1;
                                                                                                                c4709r.f18466M = pair == null ? ((Integer) pair.second).intValue() : -1;
                                                                                                                if (AbstractC4668T.m7741p(str37)) {
                                                                                                                    int i34 = parseInt7;
                                                                                                                    int i35 = parseInt2;
                                                                                                                    if (AbstractC4668T.m7737l(str37)) {
                                                                                                                        c4709r.f18458E = i11;
                                                                                                                        c4709r.f18459F = parseInt8;
                                                                                                                    } else if (AbstractC4668T.m7740o(str37)) {
                                                                                                                        if ("application/cea-608".equals(str37)) {
                                                                                                                            int i36 = 0;
                                                                                                                            while (i36 < arrayList62.size()) {
                                                                                                                                C8977f c8977f6 = (C8977f) arrayList62.get(i36);
                                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(c8977f6.f37592a) || (str42 = c8977f6.f37593b) == null) {
                                                                                                                                    i17 = 1;
                                                                                                                                } else {
                                                                                                                                    Matcher matcher = f37587o.matcher(str42);
                                                                                                                                    if (matcher.matches()) {
                                                                                                                                        parseInt3 = Integer.parseInt(matcher.group(1));
                                                                                                                                        c4709r.f18463J = parseInt3;
                                                                                                                                    } else {
                                                                                                                                        i17 = 1;
                                                                                                                                        AbstractC5622e.m9364k("MpdParser", "Unable to parse CEA-608 channel number from: ".concat(str42));
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                i36 += i17;
                                                                                                                            }
                                                                                                                            parseInt3 = -1;
                                                                                                                            c4709r.f18463J = parseInt3;
                                                                                                                        } else {
                                                                                                                            if ("application/cea-708".equals(str37)) {
                                                                                                                                int i37 = 0;
                                                                                                                                while (i37 < arrayList62.size()) {
                                                                                                                                    C8977f c8977f7 = (C8977f) arrayList62.get(i37);
                                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(c8977f7.f37592a) || (str41 = c8977f7.f37593b) == null) {
                                                                                                                                        i16 = 1;
                                                                                                                                    } else {
                                                                                                                                        Matcher matcher2 = f37588p.matcher(str41);
                                                                                                                                        if (matcher2.matches()) {
                                                                                                                                            parseInt3 = Integer.parseInt(matcher2.group(1));
                                                                                                                                            c4709r.f18463J = parseInt3;
                                                                                                                                        } else {
                                                                                                                                            i16 = 1;
                                                                                                                                            AbstractC5622e.m9364k("MpdParser", "Unable to parse CEA-708 service block number from: ".concat(str41));
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    i37 += i16;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            parseInt3 = -1;
                                                                                                                            c4709r.f18463J = parseInt3;
                                                                                                                        }
                                                                                                                    } else if (AbstractC4668T.m7739n(str37)) {
                                                                                                                        c4709r.f18487t = i34;
                                                                                                                        c4709r.f18488u = i35;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    c4709r.f18487t = parseInt7;
                                                                                                                    c4709r.f18488u = parseInt2;
                                                                                                                    c4709r.f18491x = m15062j2;
                                                                                                                }
                                                                                                                C4711s c4711s = new C4711s(c4709r);
                                                                                                                C8975d c8975d = new C8975d(c4711s, arrayList19.isEmpty() ? arrayList19 : arrayList20, abstractC8990s == null ? abstractC8990s : new C8989r(null, 1L, 0L, 0L, 0L), str36, arrayList61, arrayList23, arrayList28, arrayList26);
                                                                                                                int m7734i = AbstractC4668T.m7734i(c4711s.f18564n);
                                                                                                                i18 = i9;
                                                                                                                if (i18 != -1) {
                                                                                                                    i18 = m7734i;
                                                                                                                } else if (m7734i != -1) {
                                                                                                                    AbstractC3489c.m6426F(i18 == m7734i);
                                                                                                                }
                                                                                                                ArrayList arrayList63 = arrayList49;
                                                                                                                arrayList63.add(c8975d);
                                                                                                                arrayList49 = arrayList63;
                                                                                                                str19 = str114;
                                                                                                                arrayList12 = arrayList62;
                                                                                                                j45 = j24;
                                                                                                                i22 = i18;
                                                                                                                str22 = str27;
                                                                                                                str21 = str81;
                                                                                                                j18 = j26;
                                                                                                                str17 = str25;
                                                                                                                str20 = str30;
                                                                                                                str18 = str32;
                                                                                                            }
                                                                                                            str38 = str89;
                                                                                                            if ("audio/eac3".equals(str37)) {
                                                                                                            }
                                                                                                            str39 = str29;
                                                                                                            str40 = str93;
                                                                                                            if (AbstractC4668T.m7738m(str39, str40)) {
                                                                                                            }
                                                                                                            i12 = 0;
                                                                                                            int i282 = 0;
                                                                                                            while (i12 < arrayList52.size()) {
                                                                                                            }
                                                                                                            String str1112 = str38;
                                                                                                            arrayList27 = arrayList52;
                                                                                                            i13 = 0;
                                                                                                            int i302 = 0;
                                                                                                            while (i13 < arrayList27.size()) {
                                                                                                            }
                                                                                                            i14 = 0;
                                                                                                            int i322 = 0;
                                                                                                            while (i14 < arrayList21.size()) {
                                                                                                            }
                                                                                                            arrayList10 = arrayList27;
                                                                                                            ArrayList arrayList612 = arrayList22;
                                                                                                            ArrayList arrayList622 = arrayList21;
                                                                                                            int m15066n2 = i302 | i322 | m15066n(arrayList24) | m15066n(arrayList26);
                                                                                                            i15 = 0;
                                                                                                            while (true) {
                                                                                                                if (i15 >= arrayList24.size()) {
                                                                                                                }
                                                                                                                i15++;
                                                                                                                arrayList24 = arrayList28;
                                                                                                            }
                                                                                                            C4709r c4709r2 = new C4709r();
                                                                                                            c4709r2.f18468a = attributeValue22;
                                                                                                            c4709r2.f18479l = AbstractC4668T.m7742q(str1112);
                                                                                                            c4709r2.f18480m = AbstractC4668T.m7742q(str37);
                                                                                                            c4709r2.f18477j = str39;
                                                                                                            c4709r2.f18476i = i10;
                                                                                                            c4709r2.f18472e = i282;
                                                                                                            c4709r2.f18473f = m15066n2;
                                                                                                            String str1142 = str31;
                                                                                                            c4709r2.f18471d = str1142;
                                                                                                            c4709r2.f18465L = pair == null ? ((Integer) pair.first).intValue() : -1;
                                                                                                            c4709r2.f18466M = pair == null ? ((Integer) pair.second).intValue() : -1;
                                                                                                            if (AbstractC4668T.m7741p(str37)) {
                                                                                                            }
                                                                                                            C4711s c4711s2 = new C4711s(c4709r2);
                                                                                                            if (abstractC8990s == null) {
                                                                                                            }
                                                                                                            C8975d c8975d2 = new C8975d(c4711s2, arrayList19.isEmpty() ? arrayList19 : arrayList20, abstractC8990s == null ? abstractC8990s : new C8989r(null, 1L, 0L, 0L, 0L), str36, arrayList612, arrayList23, arrayList28, arrayList26);
                                                                                                            int m7734i2 = AbstractC4668T.m7734i(c4711s2.f18564n);
                                                                                                            i18 = i9;
                                                                                                            if (i18 != -1) {
                                                                                                            }
                                                                                                            ArrayList arrayList632 = arrayList49;
                                                                                                            arrayList632.add(c8975d2);
                                                                                                            arrayList49 = arrayList632;
                                                                                                            str19 = str1142;
                                                                                                            arrayList12 = arrayList622;
                                                                                                            j45 = j24;
                                                                                                            i22 = i18;
                                                                                                            str22 = str27;
                                                                                                            str21 = str81;
                                                                                                            j18 = j26;
                                                                                                            str17 = str25;
                                                                                                            str20 = str30;
                                                                                                            str18 = str32;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                arrayList25 = arrayList56;
                                                                                                str35 = str82;
                                                                                                j26 = j21;
                                                                                                abstractC8990s = abstractC8990s4;
                                                                                                i11 = i25;
                                                                                                str36 = str97;
                                                                                                if (AbstractC5619b.m9352y(xmlPullParser, str35)) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        arrayList23 = arrayList54;
                                                                                        arrayList24 = arrayList55;
                                                                                        arrayList25 = arrayList56;
                                                                                        c6 = 1;
                                                                                    }
                                                                                    str36 = str97;
                                                                                    str35 = str82;
                                                                                    j26 = j21;
                                                                                    i11 = i25;
                                                                                    if (AbstractC5619b.m9352y(xmlPullParser, str35)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            arrayList21 = arrayList45;
                                                                            str2 = str64;
                                                                            str30 = str65;
                                                                            j17 = j43;
                                                                            str25 = str67;
                                                                            str32 = str68;
                                                                            arrayList13 = arrayList43;
                                                                            arrayList14 = arrayList44;
                                                                            arrayList24 = arrayList55;
                                                                            j25 = j49;
                                                                            c6 = 1;
                                                                            z9 = z8;
                                                                            str10 = str95;
                                                                            str31 = str78;
                                                                            arrayList11 = arrayList50;
                                                                            str = str48;
                                                                            arrayList15 = arrayList48;
                                                                            str35 = str82;
                                                                            str34 = str86;
                                                                            abstractC8990s = abstractC8990s4;
                                                                            arrayList22 = arrayList53;
                                                                            arrayList25 = arrayList56;
                                                                            j26 = j44;
                                                                            str36 = str97;
                                                                            arrayList16 = arrayList47;
                                                                            str27 = str66;
                                                                            j24 = j45;
                                                                            str16 = str98;
                                                                            i9 = i24;
                                                                            str26 = str80;
                                                                            j22 = j50;
                                                                            j23 = m15061i7;
                                                                            str33 = str24;
                                                                            i11 = i25;
                                                                            arrayList19 = arrayList57;
                                                                            arrayList20 = arrayList51;
                                                                            str28 = str83;
                                                                            i10 = parseInt;
                                                                            str29 = str91;
                                                                            arrayList23 = arrayList54;
                                                                            if (AbstractC5619b.m9352y(xmlPullParser, str35)) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        arrayList10 = arrayList46;
                                                                        arrayList11 = arrayList50;
                                                                        str = str48;
                                                                        arrayList12 = arrayList45;
                                                                        j16 = m15061i7;
                                                                        str2 = str64;
                                                                        String str115 = str65;
                                                                        j17 = j43;
                                                                        long j58 = j44;
                                                                        String str116 = str67;
                                                                        String str117 = str68;
                                                                        str9 = str69;
                                                                        arrayList13 = arrayList43;
                                                                        arrayList14 = arrayList44;
                                                                        f8 = f12;
                                                                        str10 = str71;
                                                                        str11 = str73;
                                                                        str12 = str77;
                                                                        str13 = str76;
                                                                        str4 = str75;
                                                                        str14 = str74;
                                                                        z9 = z8;
                                                                        int i38 = i22;
                                                                        arrayList15 = arrayList48;
                                                                        arrayList16 = arrayList47;
                                                                        str15 = str66;
                                                                        long j59 = j45;
                                                                        str16 = attributeValue14;
                                                                        if (AbstractC5619b.m9321A(xmlPullParser, str117)) {
                                                                            abstractC8990s3 = m15067o(xmlPullParser, (C8989r) abstractC8990s3);
                                                                            str18 = str117;
                                                                            str19 = str78;
                                                                            j45 = j59;
                                                                            i22 = i38;
                                                                            str22 = str15;
                                                                            str21 = str81;
                                                                            j18 = j58;
                                                                            str17 = str116;
                                                                            str20 = str115;
                                                                        } else {
                                                                            str17 = str116;
                                                                            if (AbstractC5619b.m9321A(xmlPullParser, str17)) {
                                                                                long m15056d3 = m15056d(xmlPullParser, j46);
                                                                                str18 = str117;
                                                                                str19 = str78;
                                                                                abstractC8990s3 = m15068p(xmlPullParser, (C8986o) abstractC8990s3, j58, j16, j15, m15056d3, j59);
                                                                                j19 = j16;
                                                                                j18 = j58;
                                                                                j46 = m15056d3;
                                                                                j45 = j59;
                                                                                i22 = i38;
                                                                                str22 = str15;
                                                                                str21 = str81;
                                                                                str20 = str115;
                                                                            } else {
                                                                                str18 = str117;
                                                                                str19 = str78;
                                                                                long j60 = j46;
                                                                                j18 = j58;
                                                                                j19 = j16;
                                                                                if (AbstractC5619b.m9321A(xmlPullParser, str115)) {
                                                                                    long m15056d4 = m15056d(xmlPullParser, j60);
                                                                                    str20 = str115;
                                                                                    abstractC8990s3 = m15069q(xmlPullParser, (C8987p) abstractC8990s3, arrayList15, j18, j19, j15, m15056d4, j59);
                                                                                    j46 = m15056d4;
                                                                                    j45 = j59;
                                                                                    str22 = str15;
                                                                                    str21 = str81;
                                                                                    i22 = i38;
                                                                                } else {
                                                                                    i8 = i38;
                                                                                    str20 = str115;
                                                                                    if (AbstractC5619b.m9321A(xmlPullParser, "InbandEventStream")) {
                                                                                        arrayList17 = arrayList14;
                                                                                        arrayList17.add(m15060h(xmlPullParser, "InbandEventStream"));
                                                                                        j20 = j60;
                                                                                        j45 = j59;
                                                                                        str21 = str81;
                                                                                        arrayList18 = arrayList13;
                                                                                    } else {
                                                                                        arrayList17 = arrayList14;
                                                                                        if (AbstractC5619b.m9321A(xmlPullParser, "Label")) {
                                                                                            j20 = j60;
                                                                                            str21 = str81;
                                                                                            String attributeValue30 = xmlPullParser.getAttributeValue(null, str21);
                                                                                            String str118 = "";
                                                                                            while (true) {
                                                                                                xmlPullParser.next();
                                                                                                j45 = j59;
                                                                                                if (xmlPullParser.getEventType() == 4) {
                                                                                                    str118 = xmlPullParser.getText();
                                                                                                } else {
                                                                                                    m15054b(xmlPullParser);
                                                                                                }
                                                                                                if (AbstractC5619b.m9352y(xmlPullParser, "Label")) {
                                                                                                    arrayList18 = arrayList13;
                                                                                                    arrayList18.add(new C4725z(attributeValue30, str118));
                                                                                                } else {
                                                                                                    j59 = j45;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            j20 = j60;
                                                                                            j45 = j59;
                                                                                            str21 = str81;
                                                                                            arrayList18 = arrayList13;
                                                                                            if (xmlPullParser.getEventType() == 2) {
                                                                                                m15054b(xmlPullParser);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    j46 = j20;
                                                                                    str22 = str15;
                                                                                    i22 = i8;
                                                                                }
                                                                            }
                                                                            arrayList18 = arrayList13;
                                                                            arrayList17 = arrayList14;
                                                                        }
                                                                    }
                                                                    arrayList18 = arrayList13;
                                                                    arrayList17 = arrayList14;
                                                                    j19 = j16;
                                                                }
                                                            }
                                                        }
                                                        arrayList10 = arrayList46;
                                                        i8 = i22;
                                                        arrayList11 = arrayList50;
                                                        str = str48;
                                                        arrayList12 = arrayList45;
                                                        arrayList9 = arrayList42;
                                                        str2 = str64;
                                                        j17 = j43;
                                                        j18 = j44;
                                                        str17 = str67;
                                                        str18 = str68;
                                                        str9 = str69;
                                                        arrayList18 = arrayList43;
                                                        arrayList17 = arrayList44;
                                                        f8 = f12;
                                                        str10 = str71;
                                                        str11 = str73;
                                                        str12 = str77;
                                                        str13 = str76;
                                                        str4 = str75;
                                                        str14 = str74;
                                                        z9 = z8;
                                                        arrayList15 = arrayList48;
                                                        arrayList16 = arrayList47;
                                                        str21 = str49;
                                                        str15 = str66;
                                                        str20 = str65;
                                                        str19 = str78;
                                                        str16 = attributeValue14;
                                                        j19 = m15061i7;
                                                        j20 = j46;
                                                        j46 = j20;
                                                        str22 = str15;
                                                        i22 = i8;
                                                    }
                                                }
                                                arrayList10 = arrayList46;
                                                arrayList11 = arrayList50;
                                                str = str48;
                                                arrayList12 = arrayList45;
                                                arrayList9 = arrayList42;
                                                str22 = str66;
                                                str2 = str64;
                                                j17 = j43;
                                                j18 = j44;
                                                str17 = str67;
                                                str18 = str68;
                                                str9 = str69;
                                                arrayList18 = arrayList43;
                                                arrayList17 = arrayList44;
                                                f8 = f12;
                                                str10 = str71;
                                                str11 = str73;
                                                str12 = str77;
                                                str13 = str76;
                                                str4 = str75;
                                                str14 = str74;
                                                z9 = z8;
                                                str16 = attributeValue14;
                                                arrayList15 = arrayList48;
                                                arrayList16 = arrayList47;
                                                str21 = str49;
                                                str20 = str65;
                                                str19 = str78;
                                                j19 = m15061i7;
                                            }
                                            if (AbstractC5619b.m9352y(xmlPullParser, str22)) {
                                                ArrayList arrayList64 = new ArrayList(arrayList49.size());
                                                int i39 = 0;
                                                while (i39 < arrayList49.size()) {
                                                    ArrayList arrayList65 = arrayList49;
                                                    C8975d c8975d3 = (C8975d) arrayList65.get(i39);
                                                    C4709r m7810a = c8975d3.f37580a.m7810a();
                                                    if (str70 == null || !arrayList18.isEmpty()) {
                                                        str44 = str70;
                                                        m7810a.f18470c = AbstractC8318Q.m13922p(arrayList18);
                                                    } else {
                                                        str44 = str70;
                                                        m7810a.f18469b = str44;
                                                    }
                                                    String str119 = c8975d3.f37583d;
                                                    if (str119 == null) {
                                                        str119 = str79;
                                                    }
                                                    str70 = str44;
                                                    ArrayList arrayList66 = c8975d3.f37584e;
                                                    long j61 = j18;
                                                    arrayList66.addAll(arrayList9);
                                                    if (arrayList66.isEmpty()) {
                                                        j27 = j19;
                                                        i20 = i22;
                                                        arrayList30 = arrayList18;
                                                    } else {
                                                        int i40 = 0;
                                                        while (true) {
                                                            if (i40 < arrayList66.size()) {
                                                                C4699m c4699m = (C4699m) arrayList66.get(i40);
                                                                j27 = j19;
                                                                if (!AbstractC4687g.f18336c.equals(c4699m.f18386n) || (str46 = c4699m.f18387o) == null) {
                                                                    i40++;
                                                                    j19 = j27;
                                                                } else {
                                                                    arrayList66.remove(i40);
                                                                    str45 = str46;
                                                                }
                                                            } else {
                                                                j27 = j19;
                                                                str45 = null;
                                                            }
                                                        }
                                                        if (str45 != null) {
                                                            int i41 = 0;
                                                            while (i41 < arrayList66.size()) {
                                                                C4699m c4699m2 = (C4699m) arrayList66.get(i41);
                                                                int i42 = i22;
                                                                if (AbstractC4687g.f18335b.equals(c4699m2.f18386n) && c4699m2.f18387o == null) {
                                                                    arrayList31 = arrayList18;
                                                                    arrayList66.set(i41, new C4699m(AbstractC4687g.f18336c, str45, c4699m2.f18388p, c4699m2.f18389q));
                                                                } else {
                                                                    arrayList31 = arrayList18;
                                                                }
                                                                i41++;
                                                                i22 = i42;
                                                                arrayList18 = arrayList31;
                                                            }
                                                        }
                                                        i20 = i22;
                                                        arrayList30 = arrayList18;
                                                        for (int size = arrayList66.size() - 1; size >= 0; size--) {
                                                            C4699m c4699m3 = (C4699m) arrayList66.get(size);
                                                            if (c4699m3.f18389q == null) {
                                                                int i43 = 0;
                                                                while (true) {
                                                                    if (i43 < arrayList66.size()) {
                                                                        C4699m c4699m4 = (C4699m) arrayList66.get(i43);
                                                                        if (c4699m4.f18389q != null && c4699m3.f18389q == null && c4699m4.m7778a(c4699m3.f18386n)) {
                                                                            arrayList66.remove(size);
                                                                        } else {
                                                                            i43++;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        m7810a.f18484q = new C4701n(str119, arrayList66);
                                                    }
                                                    ArrayList arrayList67 = c8975d3.f37585f;
                                                    arrayList67.addAll(arrayList17);
                                                    C4711s c4711s3 = new C4711s(m7810a);
                                                    AbstractC8990s abstractC8990s5 = c8975d3.f37582c;
                                                    boolean z15 = abstractC8990s5 instanceof C8989r;
                                                    AbstractC8318Q abstractC8318Q = c8975d3.f37581b;
                                                    if (z15) {
                                                        c8982k = new C8983l(c4711s3, abstractC8318Q, (C8989r) abstractC8990s5, arrayList67);
                                                    } else {
                                                        if (!(abstractC8990s5 instanceof AbstractC8985n)) {
                                                            throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                        }
                                                        c8982k = new C8982k(c4711s3, abstractC8318Q, (AbstractC8985n) abstractC8990s5, arrayList67);
                                                    }
                                                    arrayList64.add(c8982k);
                                                    i39++;
                                                    arrayList49 = arrayList65;
                                                    i22 = i20;
                                                    arrayList18 = arrayList30;
                                                    j18 = j61;
                                                    j19 = j27;
                                                }
                                                arrayList39.add(new C8972a(parseLong3, i22, arrayList64, arrayList12, arrayList16, arrayList15));
                                                str3 = str21;
                                                arrayList7 = arrayList39;
                                                arrayList6 = arrayList37;
                                                j10 = j17;
                                                j8 = j45;
                                                j11 = j18;
                                                j12 = j19;
                                                j9 = -9223372036854775807L;
                                            } else {
                                                arrayList44 = arrayList17;
                                                arrayList43 = arrayList18;
                                                str68 = str18;
                                                arrayList45 = arrayList12;
                                                str71 = str10;
                                                arrayList47 = arrayList16;
                                                z8 = z9;
                                                str74 = str14;
                                                arrayList42 = arrayList9;
                                                str75 = str4;
                                                f12 = f8;
                                                str69 = str9;
                                                str48 = str;
                                                arrayList50 = arrayList11;
                                                str64 = str2;
                                                j44 = j18;
                                                m15061i7 = j19;
                                                str67 = str17;
                                                attributeValue14 = str16;
                                                str78 = str19;
                                                str76 = str13;
                                                arrayList40 = arrayList8;
                                                j47 = j15;
                                                str66 = str22;
                                                str65 = str20;
                                                str77 = str12;
                                                arrayList46 = arrayList10;
                                                str73 = str11;
                                                str49 = str21;
                                                arrayList48 = arrayList15;
                                                j43 = j17;
                                            }
                                        }
                                    } else {
                                        z9 = z8;
                                        arrayList5 = arrayList34;
                                        String str120 = str60;
                                        long j62 = j42;
                                        long j63 = j38;
                                        str = str48;
                                        long j64 = m15061i4;
                                        String str121 = str49;
                                        long j65 = m15061i7;
                                        str2 = str64;
                                        if (AbstractC5619b.m9321A(xmlPullParser, "EventStream")) {
                                            String str122 = str62;
                                            String attributeValue31 = xmlPullParser.getAttributeValue(null, str122);
                                            String str123 = attributeValue31 == null ? "" : attributeValue31;
                                            String str124 = str2;
                                            String attributeValue32 = xmlPullParser.getAttributeValue(null, str124);
                                            String str125 = attributeValue32 == null ? "" : attributeValue32;
                                            String attributeValue33 = xmlPullParser.getAttributeValue(null, "timescale");
                                            long parseLong4 = attributeValue33 == null ? 1L : Long.parseLong(attributeValue33);
                                            String attributeValue34 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
                                            long parseLong5 = attributeValue34 == null ? 0L : Long.parseLong(attributeValue34);
                                            ArrayList arrayList68 = new ArrayList();
                                            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
                                            while (true) {
                                                xmlPullParser.next();
                                                if (AbstractC5619b.m9321A(xmlPullParser, "Event")) {
                                                    str8 = str120;
                                                    String attributeValue35 = xmlPullParser.getAttributeValue(null, str8);
                                                    long parseLong6 = attributeValue35 == null ? 0L : Long.parseLong(attributeValue35);
                                                    str5 = str61;
                                                    String attributeValue36 = xmlPullParser.getAttributeValue(null, str5);
                                                    long parseLong7 = attributeValue36 == null ? -9223372036854775807L : Long.parseLong(attributeValue36);
                                                    String attributeValue37 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                    long parseLong8 = attributeValue37 == null ? 0L : Long.parseLong(attributeValue37);
                                                    String str126 = AbstractC5617G.f22445a;
                                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                                    long m9293f0 = AbstractC5617G.m9293f0(parseLong7, 1000L, parseLong4, roundingMode);
                                                    long m9293f02 = AbstractC5617G.m9293f0(parseLong8 - parseLong5, 1000000L, parseLong4, roundingMode);
                                                    str62 = str122;
                                                    String attributeValue38 = xmlPullParser.getAttributeValue(null, "messageData");
                                                    if (attributeValue38 == null) {
                                                        attributeValue38 = null;
                                                    }
                                                    byteArrayOutputStream3.reset();
                                                    XmlSerializer newSerializer = Xml.newSerializer();
                                                    str2 = str124;
                                                    newSerializer.setOutput(byteArrayOutputStream3, StandardCharsets.UTF_8.name());
                                                    xmlPullParser.nextToken();
                                                    while (!AbstractC5619b.m9352y(xmlPullParser, "Event")) {
                                                        switch (xmlPullParser.getEventType()) {
                                                            case 0:
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                newSerializer.startDocument(null, Boolean.FALSE);
                                                                break;
                                                            case 1:
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                newSerializer.endDocument();
                                                                break;
                                                            case 2:
                                                                j14 = parseLong5;
                                                                newSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                int i44 = 0;
                                                                while (i44 < xmlPullParser.getAttributeCount()) {
                                                                    newSerializer.attribute(xmlPullParser.getAttributeNamespace(i44), xmlPullParser.getAttributeName(i44), xmlPullParser.getAttributeValue(i44));
                                                                    i44++;
                                                                    byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                }
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 3:
                                                                j14 = parseLong5;
                                                                newSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 4:
                                                                newSerializer.text(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 5:
                                                                newSerializer.cdsect(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 6:
                                                                newSerializer.entityRef(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 7:
                                                                newSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 8:
                                                                newSerializer.processingInstruction(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 9:
                                                                newSerializer.comment(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            case 10:
                                                                newSerializer.docdecl(xmlPullParser.getText());
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                            default:
                                                                j14 = parseLong5;
                                                                byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                break;
                                                        }
                                                        xmlPullParser.nextToken();
                                                        parseLong5 = j14;
                                                        byteArrayOutputStream3 = byteArrayOutputStream2;
                                                    }
                                                    j13 = parseLong5;
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    newSerializer.flush();
                                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                    Long valueOf = Long.valueOf(m9293f02);
                                                    if (attributeValue38 != null) {
                                                        byteArray = attributeValue38.getBytes(StandardCharsets.UTF_8);
                                                    }
                                                    str6 = str123;
                                                    str7 = str125;
                                                    arrayList68.add(Pair.create(valueOf, new C4484a(str123, str125, m9293f0, parseLong6, byteArray)));
                                                } else {
                                                    str62 = str122;
                                                    str2 = str124;
                                                    j13 = parseLong5;
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    str5 = str61;
                                                    str6 = str123;
                                                    str7 = str125;
                                                    str8 = str120;
                                                    m15054b(xmlPullParser);
                                                }
                                                if (AbstractC5619b.m9352y(xmlPullParser, "EventStream")) {
                                                    long[] jArr = new long[arrayList68.size()];
                                                    C4484a[] c4484aArr = new C4484a[arrayList68.size()];
                                                    for (int i45 = 0; i45 < arrayList68.size(); i45++) {
                                                        Pair pair2 = (Pair) arrayList68.get(i45);
                                                        jArr[i45] = ((Long) pair2.first).longValue();
                                                        c4484aArr[i45] = (C4484a) pair2.second;
                                                    }
                                                    C8978g c8978g = new C8978g(str6, str7, jArr, c4484aArr);
                                                    ArrayList arrayList69 = arrayList37;
                                                    arrayList69.add(c8978g);
                                                    arrayList6 = arrayList69;
                                                    str3 = str121;
                                                    str4 = str8;
                                                    arrayList7 = arrayList39;
                                                    str61 = str5;
                                                    j10 = j62;
                                                    j8 = j64;
                                                    j11 = j63;
                                                    j12 = j65;
                                                    j9 = -9223372036854775807L;
                                                } else {
                                                    str123 = str6;
                                                    str125 = str7;
                                                    str120 = str8;
                                                    str61 = str5;
                                                    parseLong5 = j13;
                                                    byteArrayOutputStream3 = byteArrayOutputStream;
                                                    str122 = str62;
                                                    str124 = str2;
                                                }
                                            }
                                        } else {
                                            ArrayList arrayList70 = arrayList37;
                                            if (AbstractC5619b.m9321A(xmlPullParser, "SegmentBase")) {
                                                abstractC8990s2 = m15067o(xmlPullParser, null);
                                                arrayList6 = arrayList70;
                                                str3 = str121;
                                                str4 = str120;
                                                arrayList7 = arrayList39;
                                                j10 = j62;
                                                str59 = str63;
                                                j8 = j64;
                                                j11 = j63;
                                                j12 = j65;
                                                j9 = -9223372036854775807L;
                                            } else if (AbstractC5619b.m9321A(xmlPullParser, "SegmentList")) {
                                                j9 = -9223372036854775807L;
                                                long m15056d5 = m15056d(xmlPullParser, -9223372036854775807L);
                                                arrayList6 = arrayList70;
                                                str3 = str121;
                                                str4 = str120;
                                                j10 = j62;
                                                j12 = j65;
                                                j11 = j63;
                                                abstractC8990s2 = m15068p(xmlPullParser, null, j63, j65, j62, m15056d5, j64);
                                                arrayList7 = arrayList39;
                                                j41 = m15056d5;
                                                str59 = str63;
                                                j8 = j64;
                                            } else {
                                                arrayList6 = arrayList70;
                                                str3 = str121;
                                                str4 = str120;
                                                j10 = j62;
                                                j11 = j63;
                                                j12 = j65;
                                                j9 = -9223372036854775807L;
                                                if (AbstractC5619b.m9321A(xmlPullParser, "SegmentTemplate")) {
                                                    long m15056d6 = m15056d(xmlPullParser, -9223372036854775807L);
                                                    C8316O c8316o = AbstractC8318Q.f35904n;
                                                    arrayList7 = arrayList39;
                                                    j8 = j64;
                                                    abstractC8990s2 = m15069q(xmlPullParser, null, C8354n0.f35980q, j11, j12, j10, m15056d6, j8);
                                                    j41 = m15056d6;
                                                } else {
                                                    arrayList7 = arrayList39;
                                                    j8 = j64;
                                                    if (AbstractC5619b.m9321A(xmlPullParser, "AssetIdentifier")) {
                                                        m15060h(xmlPullParser, "AssetIdentifier");
                                                    } else {
                                                        m15054b(xmlPullParser);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    str59 = str63;
                                }
                                if (AbstractC5619b.m9352y(xmlPullParser, str59)) {
                                    Pair create = Pair.create(new C8979h(attributeValue11, m15061i6, arrayList7, arrayList6), Long.valueOf(j12));
                                    C8979h c8979h = (C8979h) create.first;
                                    if (c8979h.f37600b != j9) {
                                        long longValue = ((Long) create.second).longValue();
                                        j33 = longValue == j9 ? j9 : c8979h.f37600b + longValue;
                                        arrayList3 = arrayList35;
                                        arrayList3.add(c8979h);
                                    } else {
                                        if (!equals) {
                                            throw C4670V.m7744b("Unable to determine start of period " + arrayList35.size(), null);
                                        }
                                        arrayList3 = arrayList35;
                                        j33 = j39;
                                        z11 = true;
                                    }
                                    uri2 = uri3;
                                    c4652f = c4652f2;
                                    j31 = j37;
                                } else {
                                    m15061i7 = j12;
                                    j42 = j10;
                                    m15061i4 = j8;
                                    arrayList37 = arrayList6;
                                    arrayList38 = arrayList4;
                                    arrayList36 = arrayList7;
                                    z8 = z9;
                                    str49 = str3;
                                    str48 = str;
                                    str58 = str2;
                                    j38 = j11;
                                    arrayList34 = arrayList5;
                                    str60 = str4;
                                }
                            }
                        }
                    }
                }
                if (!AbstractC5619b.m9352y(xmlPullParser, "MPD")) {
                    if (m15061i == j9) {
                        if (j33 != j9) {
                            m15061i = j33;
                        } else if (!equals) {
                            throw C4670V.m7744b("Unable to determine duration of static manifest.", null);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        throw C4670V.m7744b("No periods found.", null);
                    }
                    return new C8974c(m9280Y, m15061i, m15061i2, equals, m15061i3, j8, m15061i5, m9280Y2, c8980i, c8991t, c4652f, uri2, arrayList3);
                }
                m15061i4 = j8;
                c4652f2 = c4652f;
                uri3 = uri2;
                arrayList33 = arrayList2;
                z8 = z9;
                str47 = null;
                j32 = j9;
                m13994w = arrayList;
                arrayList32 = arrayList3;
            }
            if (!AbstractC5619b.m9352y(xmlPullParser, "MPD")) {
            }
        }
    }

    /* renamed from: l */
    public static C8981j m15064l(XmlPullParser xmlPullParser, String str, String str2) {
        long j8;
        long j9;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        if (attributeValue2 != null) {
            String[] split = attributeValue2.split("-");
            j8 = Long.parseLong(split[0]);
            if (split.length == 2) {
                j9 = (Long.parseLong(split[1]) - j8) + 1;
                return new C8981j(j8, j9, attributeValue);
            }
        } else {
            j8 = 0;
        }
        j9 = -1;
        return new C8981j(j8, j9, attributeValue);
    }

    /* renamed from: m */
    public static int m15065m(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                case "enhanced-audio-intelligibility":
                    return 2048;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    /* renamed from: n */
    public static int m15066n(ArrayList arrayList) {
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            if (AbstractC6581D.m11792q("http://dashif.org/guidelines/trickmode", ((C8977f) arrayList.get(i9)).f37592a)) {
                i8 = 16384;
            }
        }
        return i8;
    }

    /* renamed from: o */
    public static C8989r m15067o(XmlPullParser xmlPullParser, C8989r c8989r) {
        long j8 = c8989r != null ? c8989r.f37635b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j8 = Long.parseLong(attributeValue);
        }
        long j9 = j8;
        long j10 = c8989r != null ? c8989r.f37636c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j10 = Long.parseLong(attributeValue2);
        }
        long j11 = j10;
        long j12 = c8989r != null ? c8989r.f37632d : 0L;
        long j13 = c8989r != null ? c8989r.f37633e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] split = attributeValue3.split("-");
            j12 = Long.parseLong(split[0]);
            j13 = (Long.parseLong(split[1]) - j12) + 1;
        }
        long j14 = j13;
        long j15 = j12;
        C8981j c8981j = c8989r != null ? c8989r.f37634a : null;
        while (true) {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "Initialization")) {
                c8981j = m15064l(xmlPullParser, "sourceURL", "range");
            } else {
                m15054b(xmlPullParser);
            }
            C8981j c8981j2 = c8981j;
            if (AbstractC5619b.m9352y(xmlPullParser, "SegmentBase")) {
                return new C8989r(c8981j2, j9, j11, j15, j14);
            }
            c8981j = c8981j2;
        }
    }

    /* renamed from: p */
    public static C8986o m15068p(XmlPullParser xmlPullParser, C8986o c8986o, long j8, long j9, long j10, long j11, long j12) {
        long j13 = c8986o != null ? c8986o.f37635b : 1L;
        List list = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j13 = Long.parseLong(attributeValue);
        }
        long j14 = j13;
        long j15 = c8986o != null ? c8986o.f37636c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j15 = Long.parseLong(attributeValue2);
        }
        long j16 = j15;
        long j17 = c8986o != null ? c8986o.f37621e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j17 = Long.parseLong(attributeValue3);
        }
        long j18 = j17;
        long j19 = c8986o != null ? c8986o.f37620d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j19 = Long.parseLong(attributeValue4);
        }
        long j20 = j19;
        long j21 = j11 == -9223372036854775807L ? j10 : j11;
        long j22 = j21 == Long.MAX_VALUE ? -9223372036854775807L : j21;
        C8981j c8981j = null;
        List list2 = null;
        do {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "Initialization")) {
                c8981j = m15064l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC5619b.m9321A(xmlPullParser, "SegmentTimeline")) {
                list2 = m15070r(xmlPullParser, j14, j9);
            } else if (AbstractC5619b.m9321A(xmlPullParser, "SegmentURL")) {
                if (list == null) {
                    list = new ArrayList();
                }
                list.add(m15064l(xmlPullParser, "media", "mediaRange"));
            } else {
                m15054b(xmlPullParser);
            }
        } while (!AbstractC5619b.m9352y(xmlPullParser, "SegmentList"));
        if (c8986o != null) {
            if (c8981j == null) {
                c8981j = c8986o.f37634a;
            }
            if (list2 == null) {
                list2 = c8986o.f37622f;
            }
            if (list == null) {
                list = c8986o.f37626j;
            }
        }
        return new C8986o(c8981j, j14, j16, j20, j18, list2, j22, list, AbstractC5617G.m9277V(j12), AbstractC5617G.m9277V(j8));
    }

    /* renamed from: q */
    public static C8987p m15069q(XmlPullParser xmlPullParser, C8987p c8987p, List list, long j8, long j9, long j10, long j11, long j12) {
        long j13;
        long j14 = c8987p != null ? c8987p.f37635b : 1L;
        C8981j c8981j = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j14 = Long.parseLong(attributeValue);
        }
        long j15 = j14;
        long j16 = c8987p != null ? c8987p.f37636c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j16 = Long.parseLong(attributeValue2);
        }
        long j17 = j16;
        long j18 = c8987p != null ? c8987p.f37621e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j18 = Long.parseLong(attributeValue3);
        }
        long j19 = j18;
        long j20 = c8987p != null ? c8987p.f37620d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j20 = Long.parseLong(attributeValue4);
        }
        long j21 = j20;
        int i8 = 0;
        while (true) {
            if (i8 >= list.size()) {
                j13 = -1;
                break;
            }
            C8977f c8977f = (C8977f) list.get(i8);
            if (AbstractC6581D.m11792q("http://dashif.org/guidelines/last-segment-number", c8977f.f37592a)) {
                j13 = Long.parseLong(c8977f.f37593b);
                break;
            }
            i8++;
        }
        long j22 = j13;
        long j23 = j11 == -9223372036854775807L ? j10 : j11;
        long j24 = j23 == Long.MAX_VALUE ? -9223372036854775807L : j23;
        C6062z m15071s = m15071s(xmlPullParser, "media", c8987p != null ? c8987p.f37628k : null);
        C6062z m15071s2 = m15071s(xmlPullParser, "initialization", c8987p != null ? c8987p.f37627j : null);
        List list2 = null;
        do {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "Initialization")) {
                c8981j = m15064l(xmlPullParser, "sourceURL", "range");
            } else if (AbstractC5619b.m9321A(xmlPullParser, "SegmentTimeline")) {
                list2 = m15070r(xmlPullParser, j15, j9);
            } else {
                m15054b(xmlPullParser);
            }
        } while (!AbstractC5619b.m9352y(xmlPullParser, "SegmentTemplate"));
        if (c8987p != null) {
            if (c8981j == null) {
                c8981j = c8987p.f37634a;
            }
            if (list2 == null) {
                list2 = c8987p.f37622f;
            }
        }
        return new C8987p(c8981j, j15, j17, j21, j22, j19, list2, j24, m15071s2, m15071s, AbstractC5617G.m9277V(j12), AbstractC5617G.m9277V(j8));
    }

    /* renamed from: r */
    public static ArrayList m15070r(XmlPullParser xmlPullParser, long j8, long j9) {
        long j10;
        ArrayList arrayList = new ArrayList();
        long j11 = 0;
        long j12 = -9223372036854775807L;
        boolean z8 = false;
        int i8 = 0;
        do {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long parseLong = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z8) {
                    int i9 = i8;
                    j10 = parseLong;
                    j11 = m15053a(arrayList, j11, j12, i9, j10);
                } else {
                    j10 = parseLong;
                }
                if (j10 != -9223372036854775807L) {
                    j11 = j10;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "d");
                j12 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i8 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z8 = true;
            } else {
                m15054b(xmlPullParser);
            }
        } while (!AbstractC5619b.m9352y(xmlPullParser, "SegmentTimeline"));
        if (z8) {
            String str = AbstractC5617G.f22445a;
            m15053a(arrayList, j11, j12, i8, AbstractC5617G.m9293f0(j9, j8, 1000L, RoundingMode.DOWN));
        }
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: s */
    public static C6062z m15071s(XmlPullParser xmlPullParser, String str, C6062z c6062z) {
        String str2;
        char c6;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return c6062z;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList.add("");
        int i8 = 0;
        while (i8 < attributeValue.length()) {
            int indexOf = attributeValue.indexOf("$", i8);
            if (indexOf == -1) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i8));
                i8 = attributeValue.length();
            } else if (indexOf != i8) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + attributeValue.substring(i8, indexOf));
                i8 = indexOf;
            } else if (attributeValue.startsWith("$$", i8)) {
                arrayList.set(arrayList2.size(), ((String) arrayList.get(arrayList2.size())) + "$");
                i8 += 2;
            } else {
                arrayList3.add("");
                int i9 = i8 + 1;
                int indexOf2 = attributeValue.indexOf("$", i9);
                String substring = attributeValue.substring(i9, indexOf2);
                if (substring.equals("RepresentationID")) {
                    arrayList2.add(1);
                } else {
                    int indexOf3 = substring.indexOf("%0");
                    if (indexOf3 != -1) {
                        str2 = substring.substring(indexOf3);
                        if (!str2.endsWith("d") && !str2.endsWith("x") && !str2.endsWith("X")) {
                            str2 = str2.concat("d");
                        }
                        substring = substring.substring(0, indexOf3);
                    } else {
                        str2 = "%01d";
                    }
                    substring.getClass();
                    switch (substring.hashCode()) {
                        case -1950496919:
                            if (substring.equals("Number")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case 2606829:
                            if (substring.equals("Time")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case 38199441:
                            if (substring.equals("Bandwidth")) {
                                c6 = 2;
                                break;
                            }
                            break;
                    }
                    c6 = 65535;
                    switch (c6) {
                        case 0:
                            arrayList2.add(2);
                            break;
                        case 1:
                            arrayList2.add(4);
                            break;
                        case 2:
                            arrayList2.add(3);
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid template: ".concat(attributeValue));
                    }
                    arrayList3.set(arrayList2.size() - 1, str2);
                }
                arrayList.add("");
                i8 = indexOf2 + 1;
            }
        }
        return new C6062z(arrayList, arrayList2, arrayList3);
    }

    @Override // p037E2.InterfaceC0736r
    /* renamed from: X */
    public final Object mo1600X(Uri uri, C5887k c5887k) {
        try {
            XmlPullParser newPullParser = this.f37591m.newPullParser();
            newPullParser.setInput(c5887k, null);
            if (newPullParser.next() == 2 && "MPD".equals(newPullParser.getName())) {
                return m15063k(newPullParser, uri);
            }
            throw C4670V.m7744b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e3) {
            throw C4670V.m7744b(null, e3);
        }
    }
}
