package p169T7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Rect;
import android.graphics.Shader;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.Display;
import android.view.View;
import com.anilili.data.remote.SimklSyncWorker;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import org.xmlpull.v1.XmlPullParserException;
import p003A2.C0047P;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p009B0.AbstractC0277H;
import p009B0.C0286c;
import p009B0.C0305v;
import p018C0.C0430d;
import p038E3.AbstractC0747H;
import p038E3.C0758T;
import p038E3.C0794w;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p091K4.C2349a;
import p091K4.C2539n7;
import p091K4.C2567p7;
import p105M0.C2992a;
import p109M4.C3057n0;
import p146R0.AbstractC3738p;
import p153R7.AbstractC4002a;
import p166T3.C4486B;
import p166T3.C4503d;
import p166T3.C4522w;
import p166T3.C4523x;
import p174U3.C4757s;
import p180V0.C4870s;
import p180V0.C4871t;
import p180V0.C4876y;
import p180V0.InterfaceC4869r;
import p187V7.AbstractC5065q;
import p187V7.C5056h;
import p187V7.C5060l;
import p187V7.C5063o;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p196W7.C5514b;
import p196W7.EnumC5462B;
import p196W7.EnumC5549m1;
import p213Y6.AbstractC5779a;
import p222a.AbstractC5852a;
import p256d4.C6841h;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p304j$.time.LocalDate;
import p325l1.AbstractC9554b;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10524d;
import p359p0.C10525d0;
import p359p0.C10532h;
import p359p0.C10544t;
import p359p0.C10548x;
import p377r0.C10740b;
import p408v0.AbstractC11418H;
import p408v0.C11417G;
import p408v0.C11421K;
import p408v0.C11426e;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;
import p414v7.C11557A;
import p416w0.AbstractC11709b;
import p416w0.C11708a;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;
import p442z0.AbstractC12295c;

/* renamed from: T7.d */
/* loaded from: classes3.dex */
public abstract class AbstractC4587d {

    /* renamed from: a */
    public static C10532h f17794a;

    /* renamed from: b */
    public static C10524d f17795b;

    /* renamed from: c */
    public static C10740b f17796c;

    /* renamed from: d */
    public static C11428g f17797d;

    /* renamed from: e */
    public static C11428g f17798e;

    /* renamed from: f */
    public static C11428g f17799f;

    /* renamed from: g */
    public static C11428g f17800g;

    /* renamed from: h */
    public static C11428g f17801h;

    /* renamed from: i */
    public static C11428g f17802i;

    /* renamed from: j */
    public static C11428g f17803j;

    /* renamed from: k */
    public static C11428g f17804k;

    /* renamed from: l */
    public static C11428g f17805l;

    /* renamed from: m */
    public static C11428g f17806m;

    /* renamed from: n */
    public static C11428g f17807n;

    /* renamed from: o */
    public static Boolean f17808o;

    /* renamed from: p */
    public static Boolean f17809p;

    /* renamed from: q */
    public static Boolean f17810q;

    /* renamed from: r */
    public static Boolean f17811r;

    /* renamed from: s */
    public static Boolean f17812s;

    /* renamed from: t */
    public static Boolean f17813t;

    /* renamed from: u */
    public static Boolean f17814u;

    /* renamed from: A */
    public static final boolean m7623A(Throwable th) {
        AbstractC5444k.m9028h(th, "<this>");
        for (Throwable th2 : AbstractC4002a.m7164f(th)) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            if (((th2 instanceof SSLException) && AbstractC7049p.m12340O0(message, "Unable to parse TLS packet header", false)) || AbstractC7049p.m12340O0(message, "net::ERR_SSL_PROTOCOL_ERROR", false)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    public static void m7624B(String str, boolean z8) {
        if (!z8) {
            throw new C4588e(str);
        }
    }

    /* renamed from: C */
    public static void m7625C(boolean z8) {
        if (!z8) {
            throw new C4588e("Must be true");
        }
    }

    /* renamed from: D */
    public static boolean m7626D(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f17814u == null) {
            f17814u = Boolean.valueOf(packageManager.hasSystemFeature("com.google.android.tv") || packageManager.hasSystemFeature("android.hardware.type.television") || packageManager.hasSystemFeature("android.software.leanback"));
        }
        return f17814u.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02dc  */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C2992a m7627E(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i8) {
        long j8;
        int i9;
        C11427f c11427f;
        int i10;
        int eventType;
        int i11;
        XmlResourceParser xmlResourceParser2 = xmlResourceParser;
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser2);
        C11708a c11708a = new C11708a(xmlResourceParser2);
        TypedArray m15841g = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC11709b.f49548a);
        c11708a.m18920b(m15841g.getChangingConfigurations());
        boolean z8 = !AbstractC9554b.m15838d(xmlResourceParser2, "autoMirrored") ? false : m15841g.getBoolean(5, false);
        c11708a.m18920b(m15841g.getChangingConfigurations());
        float m18919a = c11708a.m18919a(m15841g, "viewportWidth", 7, 0.0f);
        float m18919a2 = c11708a.m18919a(m15841g, "viewportHeight", 8, 0.0f);
        if (m18919a <= 0.0f) {
            throw new XmlPullParserException(m15841g.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (m18919a2 <= 0.0f) {
            throw new XmlPullParserException(m15841g.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float dimension = m15841g.getDimension(3, 0.0f);
        c11708a.m18920b(m15841g.getChangingConfigurations());
        float dimension2 = m15841g.getDimension(2, 0.0f);
        c11708a.m18920b(m15841g.getChangingConfigurations());
        if (m15841g.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            m15841g.getValue(1, typedValue);
            if (typedValue.type == 2) {
                j8 = C10548x.f44721i;
            } else {
                ColorStateList m15835a = AbstractC9554b.m15835a(m15841g, xmlResourceParser2, theme);
                c11708a.m18920b(m15841g.getChangingConfigurations());
                j8 = m15835a != null ? AbstractC10513V.m16893c(m15835a.getDefaultColor()) : C10548x.f44721i;
            }
        } else {
            j8 = C10548x.f44721i;
        }
        int i12 = m15841g.getInt(6, -1);
        c11708a.m18920b(m15841g.getChangingConfigurations());
        if (i12 != -1) {
            if (i12 == 3) {
                i9 = 3;
            } else if (i12 != 5) {
                if (i12 != 9) {
                    switch (i12) {
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                            i9 = 13;
                            break;
                        case AbstractC12295c.f51960e /* 15 */:
                            i9 = 14;
                            break;
                        case 16:
                            i9 = 12;
                            break;
                    }
                } else {
                    i9 = 9;
                }
            }
            float f8 = dimension / resources.getDisplayMetrics().density;
            float f9 = dimension2 / resources.getDisplayMetrics().density;
            m15841g.recycle();
            i10 = 2;
            c11427f = new C11427f(null, f8, f9, m18919a, m18919a2, j8, i9, z8, 1);
            int i13 = 0;
            for (int i14 = 3; xmlResourceParser2.getEventType() != 1 && (xmlResourceParser2.getDepth() >= 1 || xmlResourceParser2.getEventType() != i14); i14 = 3) {
                XmlResourceParser xmlResourceParser3 = c11708a.f49545a;
                eventType = xmlResourceParser3.getEventType();
                ArrayList arrayList = c11427f.f48527i;
                if (eventType != i10) {
                    String name = xmlResourceParser3.getName();
                    if (name != null) {
                        int hashCode = name.hashCode();
                        List list = C1157z.f3959m;
                        C10375b c10375b = c11708a.f49547c;
                        if (hashCode == -1649314686) {
                            if (name.equals("clip-path")) {
                                TypedArray m15841g2 = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC11709b.f49551d);
                                c11708a.m18920b(m15841g2.getChangingConfigurations());
                                String string = m15841g2.getString(0);
                                c11708a.m18920b(m15841g2.getChangingConfigurations());
                                String str = string == null ? "" : string;
                                String string2 = m15841g2.getString(1);
                                c11708a.m18920b(m15841g2.getChangingConfigurations());
                                if (string2 == null) {
                                    int i15 = AbstractC11418H.f48460a;
                                } else {
                                    list = C10375b.m16609S(c10375b, string2);
                                }
                                List list2 = list;
                                m15841g2.recycle();
                                if (c11427f.f48529k) {
                                    AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    throw null;
                                }
                                arrayList.add(new C11426e(str, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, list2, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN));
                                i13++;
                            }
                            xmlResourceParser.next();
                            xmlResourceParser2 = xmlResourceParser;
                            i10 = 2;
                        } else if (hashCode != 3433509) {
                            if (hashCode == 98629247 && name.equals("group")) {
                                TypedArray m15841g3 = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC11709b.f49549b);
                                c11708a.m18920b(m15841g3.getChangingConfigurations());
                                float m18919a3 = c11708a.m18919a(m15841g3, "rotation", 5, 0.0f);
                                float f10 = m15841g3.getFloat(1, 0.0f);
                                c11708a.m18920b(m15841g3.getChangingConfigurations());
                                float f11 = m15841g3.getFloat(2, 0.0f);
                                c11708a.m18920b(m15841g3.getChangingConfigurations());
                                float m18919a4 = c11708a.m18919a(m15841g3, "scaleX", 3, 1.0f);
                                float m18919a5 = c11708a.m18919a(m15841g3, "scaleY", 4, 1.0f);
                                float m18919a6 = c11708a.m18919a(m15841g3, "translateX", 6, 0.0f);
                                float m18919a7 = c11708a.m18919a(m15841g3, "translateY", 7, 0.0f);
                                String string3 = m15841g3.getString(0);
                                c11708a.m18920b(m15841g3.getChangingConfigurations());
                                String str2 = string3 == null ? "" : string3;
                                m15841g3.recycle();
                                int i16 = AbstractC11418H.f48460a;
                                if (c11427f.f48529k) {
                                    AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    throw null;
                                }
                                arrayList.add(new C11426e(str2, m18919a3, f10, f11, m18919a4, m18919a5, m18919a6, m18919a7, list, Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN));
                            }
                        } else if (name.equals("path")) {
                            TypedArray m15841g4 = AbstractC9554b.m15841g(resources, theme, asAttributeSet, AbstractC11709b.f49550c);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            if (xmlResourceParser3.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") == null) {
                                throw new IllegalArgumentException("No path data available");
                            }
                            String string4 = m15841g4.getString(0);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            String str3 = string4 == null ? "" : string4;
                            String string5 = m15841g4.getString(2);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            if (string5 == null) {
                                int i17 = AbstractC11418H.f48460a;
                            } else {
                                list = C10375b.m16609S(c10375b, string5);
                            }
                            List list3 = list;
                            C0047P m15836b = AbstractC9554b.m15836b(m15841g4, xmlResourceParser3, theme, "fillColor", 1);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            float m18919a8 = c11708a.m18919a(m15841g4, "fillAlpha", 12, 1.0f);
                            int i18 = !AbstractC9554b.m15838d(xmlResourceParser3, "strokeLineCap") ? -1 : m15841g4.getInt(8, -1);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            if (i18 != 0) {
                                if (i18 == 1) {
                                    i11 = 1;
                                } else if (i18 == 2) {
                                    i11 = 2;
                                }
                                int i19 = AbstractC9554b.m15838d(xmlResourceParser3, "strokeLineJoin") ? -1 : m15841g4.getInt(9, -1);
                                c11708a.m18920b(m15841g4.getChangingConfigurations());
                                int i20 = i19 == 0 ? i19 != 1 ? 2 : 1 : 0;
                                float m18919a9 = c11708a.m18919a(m15841g4, "strokeMiterLimit", 10, 1.0f);
                                C0047P m15836b2 = AbstractC9554b.m15836b(m15841g4, xmlResourceParser3, theme, "strokeColor", 3);
                                c11708a.m18920b(m15841g4.getChangingConfigurations());
                                float m18919a10 = c11708a.m18919a(m15841g4, "strokeAlpha", 11, 1.0f);
                                float m18919a11 = c11708a.m18919a(m15841g4, "strokeWidth", 4, 1.0f);
                                float m18919a12 = c11708a.m18919a(m15841g4, "trimPathEnd", 6, 1.0f);
                                float m18919a13 = c11708a.m18919a(m15841g4, "trimPathOffset", 7, 0.0f);
                                float m18919a14 = c11708a.m18919a(m15841g4, "trimPathStart", 5, 0.0f);
                                int i21 = AbstractC9554b.m15838d(xmlResourceParser3, "fillType") ? 0 : m15841g4.getInt(13, 0);
                                c11708a.m18920b(m15841g4.getChangingConfigurations());
                                m15841g4.recycle();
                                Shader shader = (Shader) m15836b.f106o;
                                AbstractC10543s c10544t = (shader == null && m15836b.f105n == 0) ? null : shader == null ? new C10544t(shader) : new C10525d0(AbstractC10513V.m16893c(m15836b.f105n));
                                Shader shader2 = (Shader) m15836b2.f106o;
                                AbstractC10543s c10544t2 = (shader2 == null && m15836b2.f105n == 0) ? null : shader2 != null ? new C10544t(shader2) : new C10525d0(AbstractC10513V.m16893c(m15836b2.f105n));
                                int i22 = i21 != 0 ? 0 : 1;
                                if (!c11427f.f48529k) {
                                    AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                                    throw null;
                                }
                                ((C11426e) AbstractC5147m.m8441l(1, arrayList)).f48518j.add(new C11421K(str3, list3, i22, c10544t, m18919a8, c10544t2, m18919a10, m18919a11, i11, i20, m18919a9, m18919a14, m18919a12, m18919a13));
                                xmlResourceParser.next();
                                xmlResourceParser2 = xmlResourceParser;
                                i10 = 2;
                            }
                            i11 = 0;
                            if (AbstractC9554b.m15838d(xmlResourceParser3, "strokeLineJoin")) {
                            }
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            if (i19 == 0) {
                            }
                            float m18919a92 = c11708a.m18919a(m15841g4, "strokeMiterLimit", 10, 1.0f);
                            C0047P m15836b22 = AbstractC9554b.m15836b(m15841g4, xmlResourceParser3, theme, "strokeColor", 3);
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            float m18919a102 = c11708a.m18919a(m15841g4, "strokeAlpha", 11, 1.0f);
                            float m18919a112 = c11708a.m18919a(m15841g4, "strokeWidth", 4, 1.0f);
                            float m18919a122 = c11708a.m18919a(m15841g4, "trimPathEnd", 6, 1.0f);
                            float m18919a132 = c11708a.m18919a(m15841g4, "trimPathOffset", 7, 0.0f);
                            float m18919a142 = c11708a.m18919a(m15841g4, "trimPathStart", 5, 0.0f);
                            if (AbstractC9554b.m15838d(xmlResourceParser3, "fillType")) {
                            }
                            c11708a.m18920b(m15841g4.getChangingConfigurations());
                            m15841g4.recycle();
                            Shader shader3 = (Shader) m15836b.f106o;
                            if (shader3 == null) {
                                Shader shader22 = (Shader) m15836b22.f106o;
                                if (shader22 == null) {
                                    if (i21 != 0) {
                                    }
                                    if (!c11427f.f48529k) {
                                    }
                                }
                                if (i21 != 0) {
                                }
                                if (!c11427f.f48529k) {
                                }
                            }
                            Shader shader222 = (Shader) m15836b22.f106o;
                            if (shader222 == null) {
                            }
                            if (i21 != 0) {
                            }
                            if (!c11427f.f48529k) {
                            }
                        }
                    }
                } else if (eventType == i14 && "group".equals(xmlResourceParser3.getName())) {
                    int i23 = 1;
                    int i24 = i13 + 1;
                    int i25 = 0;
                    while (i25 < i24) {
                        if (c11427f.f48529k) {
                            AbstractC5779a.m9577U("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                            throw null;
                        }
                        C11426e c11426e = (C11426e) arrayList.remove(arrayList.size() - i23);
                        ((C11426e) AbstractC5147m.m8441l(i23, arrayList)).f48518j.add(new C11417G(c11426e.f48509a, c11426e.f48510b, c11426e.f48511c, c11426e.f48512d, c11426e.f48513e, c11426e.f48514f, c11426e.f48515g, c11426e.f48516h, c11426e.f48517i, c11426e.f48518j));
                        i25++;
                        i23 = 1;
                    }
                    i13 = 0;
                    xmlResourceParser.next();
                    xmlResourceParser2 = xmlResourceParser;
                    i10 = 2;
                }
                xmlResourceParser.next();
                xmlResourceParser2 = xmlResourceParser;
                i10 = 2;
            }
            return new C2992a(c11427f.m18651b(), i8);
        }
        i9 = 5;
        float f82 = dimension / resources.getDisplayMetrics().density;
        float f92 = dimension2 / resources.getDisplayMetrics().density;
        m15841g.recycle();
        i10 = 2;
        c11427f = new C11427f(null, f82, f92, m18919a, m18919a2, j8, i9, z8, 1);
        int i132 = 0;
        while (xmlResourceParser2.getEventType() != 1) {
            XmlResourceParser xmlResourceParser32 = c11708a.f49545a;
            eventType = xmlResourceParser32.getEventType();
            ArrayList arrayList2 = c11427f.f48527i;
            if (eventType != i10) {
            }
            xmlResourceParser.next();
            xmlResourceParser2 = xmlResourceParser;
            i10 = 2;
        }
        return new C2992a(c11427f.m18651b(), i8);
    }

    /* renamed from: F */
    public static final StringBuilder m7628F() {
        return new StringBuilder();
    }

    /* renamed from: G */
    public static void m7629G(String str) {
        if (str == null || str.length() == 0) {
            throw new C4588e("String must not be empty");
        }
    }

    /* renamed from: H */
    public static void m7630H(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new C4588e(str2);
        }
    }

    /* renamed from: I */
    public static void m7631I(Object obj) {
        if (obj == null) {
            throw new C4588e("Object must not be null");
        }
    }

    /* renamed from: J */
    public static void m7632J(Object obj, String str) {
        if (obj == null) {
            throw new C4588e(str);
        }
    }

    /* renamed from: K */
    public static C5056h m7633K(String str) {
        C5514b c5514b;
        List m8295m;
        List list;
        int i8 = 0;
        C5056h c5056h = new C5056h();
        C5060l m8258R = c5056h.m8258R("html");
        m8258R.m8258R("head");
        m8258R.m8258R("body");
        C5060l m8247d0 = c5056h.m8247d0();
        c5514b = new C5514b();
        c5514b.m9179u(new StringReader(str), "", new C5470F(c5514b));
        c5514b.f22283l = EnumC5462B.f22164m;
        c5514b.f22295x = true;
        String str2 = m8247d0.f20478p.f22193o;
        c5514b.f22288q = new C5060l(c5514b.f22280i.m9076s(str2, str2, "http://www.w3.org/1999/xhtml", c5514b.f22279h.f22184a), c5514b.f22277f, null);
        if (m8247d0.m8284E() != null) {
            c5514b.f22275d.f20472x = m8247d0.m8284E().f20472x;
        }
        switch (str2) {
            case "template":
                c5514b.f22274c.m9114o(EnumC5549m1.f22341m);
                c5514b.m9152M(EnumC5462B.f22156D);
                break;
            case "script":
                c5514b.f22274c.m9114o(EnumC5549m1.f22351r);
                break;
            case "plaintext":
                c5514b.f22274c.m9114o(EnumC5549m1.f22353s);
                break;
            default:
                EnumC5549m1 m9057l = c5514b.f22288q.f20478p.m9057l();
                if (m9057l == null) {
                    c5514b.f22274c.m9114o(EnumC5549m1.f22341m);
                    break;
                } else {
                    c5514b.f22274c.m9114o(m9057l);
                    break;
                }
        }
        c5514b.f22275d.m8257Q(c5514b.f22288q);
        c5514b.f22276e.add(c5514b.f22288q);
        c5514b.m9156Q();
        C5060l c5060l = m8247d0;
        while (true) {
            if (c5060l != null) {
                if (c5060l instanceof C5063o) {
                    c5514b.f22287p = (C5063o) c5060l;
                } else {
                    c5060l = c5060l.f20497m;
                }
            }
        }
        c5514b.m9157R();
        C5060l c5060l2 = c5514b.f22288q;
        if (c5060l2 != null) {
            C5060l c5060l3 = c5060l2.f20497m;
            if (c5060l3 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList = (ArrayList) c5060l3.mo8273q();
                ArrayList arrayList2 = new ArrayList(arrayList.size() - 1);
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    AbstractC5065q abstractC5065q = (AbstractC5065q) obj;
                    if (abstractC5065q != c5060l2) {
                        arrayList2.add(abstractC5065q);
                    }
                }
                list = arrayList2;
            }
            if (!list.isEmpty()) {
                c5514b.f22288q.m8264Z(list);
            }
            m8295m = c5514b.f22288q.m8295m();
        } else {
            m8295m = c5514b.f22275d.m8295m();
        }
        m8247d0.m8264Z(m8295m);
        return c5056h;
    }

    /* renamed from: L */
    public static final void m7634L(float[] fArr, float[] fArr2, int i8, float[] fArr3) {
        if (i8 == 0) {
            AbstractC5779a.m9576T("At least one point must be provided");
            throw null;
        }
        int i9 = 2 >= i8 ? i8 - 1 : 2;
        int i10 = i9 + 1;
        float[][] fArr4 = new float[i10][];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr4[i11] = new float[i8];
        }
        for (int i12 = 0; i12 < i8; i12++) {
            fArr4[0][i12] = 1.0f;
            for (int i13 = 1; i13 < i10; i13++) {
                fArr4[i13][i12] = fArr4[i13 - 1][i12] * fArr[i12];
            }
        }
        float[][] fArr5 = new float[i10][];
        for (int i14 = 0; i14 < i10; i14++) {
            fArr5[i14] = new float[i8];
        }
        float[][] fArr6 = new float[i10][];
        for (int i15 = 0; i15 < i10; i15++) {
            fArr6[i15] = new float[i10];
        }
        int i16 = 0;
        while (i16 < i10) {
            float[] fArr7 = fArr5[i16];
            float[] fArr8 = fArr4[i16];
            AbstractC5444k.m9028h(fArr8, "<this>");
            AbstractC5444k.m9028h(fArr7, "destination");
            System.arraycopy(fArr8, 0, fArr7, 0, i8);
            for (int i17 = 0; i17 < i16; i17++) {
                float[] fArr9 = fArr5[i17];
                float m7648j = m7648j(fArr7, fArr9);
                for (int i18 = 0; i18 < i8; i18++) {
                    fArr7[i18] = fArr7[i18] - (fArr9[i18] * m7648j);
                }
            }
            float sqrt = (float) Math.sqrt(m7648j(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f8 = 1.0f / sqrt;
            for (int i19 = 0; i19 < i8; i19++) {
                fArr7[i19] = fArr7[i19] * f8;
            }
            float[] fArr10 = fArr6[i16];
            int i20 = 0;
            while (i20 < i10) {
                fArr10[i20] = i20 < i16 ? 0.0f : m7648j(fArr7, fArr4[i20]);
                i20++;
            }
            i16++;
        }
        for (int i21 = i9; -1 < i21; i21--) {
            float m7648j2 = m7648j(fArr5[i21], fArr2);
            float[] fArr11 = fArr6[i21];
            int i22 = i21 + 1;
            if (i22 <= i9) {
                int i23 = i9;
                while (true) {
                    m7648j2 -= fArr11[i23] * fArr3[i23];
                    if (i23 != i22) {
                        i23--;
                    }
                }
            }
            fArr3[i21] = m7648j2 / fArr11[i21];
        }
    }

    /* renamed from: M */
    public static final Object m7635M(LinkedHashMap linkedHashMap) {
        List list = (List) linkedHashMap.get(null);
        if (list == null) {
            return null;
        }
        Object m2358A0 = AbstractC1154w.m2358A0(list);
        if (list.isEmpty()) {
            linkedHashMap.remove(null);
        }
        return m2358A0;
    }

    /* renamed from: N */
    public static List m7636N(AbstractC11857n abstractC11857n) {
        String m7638P;
        C2567p7 c2567p7;
        Double d8;
        AbstractC5444k.m9028h(abstractC11857n, "root");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("result") : null;
        C11849f c11849f = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        C1157z c1157z = C1157z.f3959m;
        if (c11849f == null) {
            return c1157z;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : c11849f.f50146m) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 == null || (m7638P = m7638P("slug", c11869z2)) == null) {
                c2567p7 = null;
            } else {
                String m7638P2 = m7638P("title_en", c11869z2);
                String str = (m7638P2 == null && (m7638P2 = m7638P("title", c11869z2)) == null) ? m7638P : m7638P2;
                Object obj = c11869z2.get("locales");
                Iterable<AbstractC11857n> iterable = obj instanceof C11849f ? (C11849f) obj : null;
                if (iterable == null) {
                    iterable = c1157z;
                }
                ArrayList arrayList2 = new ArrayList();
                for (AbstractC11857n abstractC11857n4 : iterable) {
                    AbstractC11841E abstractC11841E = abstractC11857n4 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n4 : null;
                    String m19048e = abstractC11841E != null ? AbstractC11858o.m19048e(abstractC11841E) : null;
                    if (m19048e != null) {
                        arrayList2.add(m19048e);
                    }
                }
                Set m2337w1 = AbstractC1147p.m2337w1(arrayList2);
                Object obj2 = c11869z2.get("year");
                AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
                if (abstractC11841E2 != null) {
                    C11557A c11557a = AbstractC11858o.f50173a;
                    d8 = AbstractC7055v.m12381w0(abstractC11841E2.mo19035a());
                } else {
                    d8 = null;
                }
                c2567p7 = new C2567p7(m7638P, str, m2337w1, d8 != null ? Integer.valueOf((int) d8.doubleValue()) : null, m7638P("type", c11869z2));
            }
            if (c2567p7 != null) {
                arrayList.add(c2567p7);
            }
        }
        return arrayList;
    }

    /* renamed from: O */
    public static final String m7637O(Object obj) {
        return (obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName()) + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    /* renamed from: P */
    public static String m7638P(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }

    /* renamed from: a */
    public static C4876y m7639a(int i8, C4871t c4871t) {
        return new C4876y(i8, c4871t, new C4870s(new InterfaceC4869r[0]));
    }

    /* renamed from: b */
    public static final void m7640b(C0430d c0430d, C0305v c0305v) {
        if (AbstractC0277H.m597b(c0305v)) {
            c0430d.m1030c();
        }
        boolean m599d = AbstractC0277H.m599d(c0305v);
        long j8 = c0305v.f974b;
        if (!m599d) {
            List m696c = c0305v.m696c();
            int size = m696c.size();
            for (int i8 = 0; i8 < size; i8++) {
                C0286c c0286c = (C0286c) m696c.get(i8);
                c0430d.m1028a(c0286c.f931a, c0286c.f933c);
            }
            c0430d.m1028a(j8, c0305v.f984l);
        }
        if (AbstractC0277H.m599d(c0305v) && j8 - c0430d.f1530a > 40) {
            c0430d.m1030c();
        }
        c0430d.f1530a = j8;
    }

    /* renamed from: c */
    public static final void m7641c(int i8, StringBuilder sb) {
        for (int i9 = 0; i9 < i8; i9++) {
            sb.append("?");
            if (i9 < i8 - 1) {
                sb.append(",");
            }
        }
    }

    /* renamed from: d */
    public static int m7642d(C0758T c0758t, C0794w c0794w, View view, View view2, AbstractC0747H abstractC0747H, boolean z8) {
        if (abstractC0747H.m1686u() == 0 || c0758t.m1706b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return Math.abs(AbstractC0747H.m1619C(view) - AbstractC0747H.m1619C(view2)) + 1;
        }
        return Math.min(c0794w.m1815k(), c0794w.m1806b(view2) - c0794w.m1809e(view));
    }

    /* renamed from: e */
    public static int m7643e(C0758T c0758t, C0794w c0794w, View view, View view2, AbstractC0747H abstractC0747H, boolean z8, boolean z9) {
        if (abstractC0747H.m1686u() == 0 || c0758t.m1706b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int max = z9 ? Math.max(0, (c0758t.m1706b() - Math.max(AbstractC0747H.m1619C(view), AbstractC0747H.m1619C(view2))) - 1) : Math.max(0, Math.min(AbstractC0747H.m1619C(view), AbstractC0747H.m1619C(view2)));
        if (z8) {
            return Math.round((max * (Math.abs(c0794w.m1806b(view2) - c0794w.m1809e(view)) / (Math.abs(AbstractC0747H.m1619C(view) - AbstractC0747H.m1619C(view2)) + 1))) + (c0794w.m1814j() - c0794w.m1809e(view)));
        }
        return max;
    }

    /* renamed from: f */
    public static int m7644f(C0758T c0758t, C0794w c0794w, View view, View view2, AbstractC0747H abstractC0747H, boolean z8) {
        if (abstractC0747H.m1686u() == 0 || c0758t.m1706b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z8) {
            return c0758t.m1706b();
        }
        return (int) (((c0794w.m1806b(view2) - c0794w.m1809e(view)) / (Math.abs(AbstractC0747H.m1619C(view) - AbstractC0747H.m1619C(view2)) + 1)) * c0758t.m1706b());
    }

    /* renamed from: g */
    public static StackTraceElement m7645g() {
        Exception exc = new Exception();
        String simpleName = AbstractC5852a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        return new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    /* renamed from: h */
    public static C2349a m7646h() {
        LocalDate now = LocalDate.now();
        AbstractC5444k.m9027g(now, "now(...)");
        int monthValue = now.getMonthValue();
        return new C2349a((1 > monthValue || monthValue >= 4) ? (4 > monthValue || monthValue >= 7) ? (7 > monthValue || monthValue >= 10) ? "FALL" : "SUMMER" : "SPRING" : "WINTER", now.getYear());
    }

    /* renamed from: i */
    public static boolean m7647i(Context context) {
        boolean isHdr;
        Display.HdrCapabilities hdrCapabilities;
        int[] supportedHdrTypes;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null) {
            isHdr = display.isHdr();
            if (isHdr) {
                hdrCapabilities = display.getHdrCapabilities();
                supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes();
                for (int i8 : supportedHdrTypes) {
                    if (i8 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: j */
    public static final float m7648j(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f8 = 0.0f;
        for (int i8 = 0; i8 < length; i8++) {
            f8 += fArr[i8] * fArr2[i8];
        }
        return f8;
    }

    /* renamed from: k */
    public static void m7649k(Context context, int i8, String str, String str2) {
        AbstractC5444k.m9028h(str2, "value");
        C4522w c4522w = new C4522w(SimklSyncWorker.class);
        C0911j[] c0911jArr = {new C0911j("anilist_id", Integer.valueOf(i8)), new C0911j("op", str), new C0911j("value", str2)};
        C4486B c4486b = new C4486B();
        for (int i9 = 0; i9 < 3; i9++) {
            C0911j c0911j = c0911jArr[i9];
            c4486b.m7543b(c0911j.f3269n, (String) c0911j.f3268m);
        }
        c4522w.f17410c.f26278e = c4486b.m7542a();
        C4523x c4523x = (C4523x) ((C4522w) ((C4522w) ((C4522w) c4522w.m7553f(new C4503d(new C6841h(null), 2, false, false, false, false, -1L, -1L, Build.VERSION.SDK_INT >= 24 ? AbstractC1147p.m2337w1(new LinkedHashSet()) : C1120B.f3914m))).m7552e(1, 30L, TimeUnit.SECONDS)).m7550a("simkl-sync")).m7551b();
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        C4757s.m7851g(applicationContext).m7549a("simkl:" + i8, 4, c4523x);
        C3057n0.m5402f(C3057n0.f11008a, "simkl", "simkl.queued", AbstractC1125G.m2226e0(new C0911j("op", str), new C0911j("id", Integer.valueOf(i8)), new C0911j("value", str2)), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0068 A[SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set m7650l(AbstractC11857n abstractC11857n) {
        Integer num;
        AbstractC5444k.m9028h(abstractC11857n, "root");
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        if (c11869z == null) {
            return C1120B.f3914m;
        }
        Object obj = c11869z.get("pages");
        List list = obj instanceof C11849f ? (C11849f) obj : null;
        List list2 = C1157z.f3959m;
        if (list == null) {
            list = list2;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n2 : list) {
            C11869z c11869z2 = abstractC11857n2 instanceof C11869z ? (C11869z) abstractC11857n2 : null;
            AbstractC11857n abstractC11857n3 = c11869z2 != null ? (AbstractC11857n) c11869z2.get("eps") : null;
            List list3 = abstractC11857n3 instanceof C11849f ? (C11849f) abstractC11857n3 : null;
            if (list3 == null) {
                list3 = list2;
            }
            ArrayList arrayList2 = new ArrayList();
            for (AbstractC11857n abstractC11857n4 : list3) {
                AbstractC11841E abstractC11841E = abstractC11857n4 instanceof AbstractC11841E ? (AbstractC11841E) abstractC11857n4 : null;
                if (abstractC11841E != null) {
                    C11557A c11557a = AbstractC11858o.f50173a;
                    Double m12381w0 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
                    if (m12381w0 != null) {
                        num = Integer.valueOf((int) m12381w0.doubleValue());
                        if (num == null) {
                            arrayList2.add(num);
                        }
                    }
                }
                num = null;
                if (num == null) {
                }
            }
            AbstractC1154w.m2361v0(arrayList, arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (((Number) obj2).intValue() > 0) {
                arrayList3.add(obj2);
            }
        }
        Set m2337w1 = AbstractC1147p.m2337w1(arrayList3);
        if (!m2337w1.isEmpty()) {
            return m2337w1;
        }
        ArrayList m7651m = m7651m(abstractC11857n);
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(m7651m, 10));
        int size2 = m7651m.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = m7651m.get(i10);
            i10++;
            arrayList4.add(Integer.valueOf(((C2539n7) obj3).f9154a));
        }
        ArrayList arrayList5 = new ArrayList();
        int size3 = arrayList4.size();
        while (i8 < size3) {
            Object obj4 = arrayList4.get(i8);
            i8++;
            if (((Number) obj4).intValue() > 0) {
                arrayList5.add(obj4);
            }
        }
        return AbstractC1147p.m2337w1(arrayList5);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x002c A[SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m7651m(AbstractC11857n abstractC11857n) {
        Double d8;
        C2539n7 c2539n7;
        C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
        AbstractC11857n abstractC11857n2 = c11869z != null ? (AbstractC11857n) c11869z.get("result") : null;
        Iterable<AbstractC11857n> iterable = abstractC11857n2 instanceof C11849f ? (C11849f) abstractC11857n2 : null;
        if (iterable == null) {
            iterable = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n3 : iterable) {
            C11869z c11869z2 = abstractC11857n3 instanceof C11869z ? (C11869z) abstractC11857n3 : null;
            if (c11869z2 != null) {
                Object obj = c11869z2.get("episode_number");
                AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
                if (abstractC11841E != null) {
                    C11557A c11557a = AbstractC11858o.f50173a;
                    d8 = AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
                } else {
                    d8 = null;
                }
                if (d8 != null) {
                    int doubleValue = (int) d8.doubleValue();
                    String m7638P = m7638P("slug", c11869z2);
                    if (m7638P != null) {
                        c2539n7 = new C2539n7(m7638P, doubleValue, m7638P("title", c11869z2));
                        if (c2539n7 == null) {
                            arrayList.add(c2539n7);
                        }
                    }
                }
            }
            c2539n7 = null;
            if (c2539n7 == null) {
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public static final C11428g m7652n() {
        C11428g c11428g = f17798e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(17.0f, 3.0f);
        c5144k0.m8409m(7.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        c5144k0.m8411o(5.0f, 21.0f);
        c5144k0.m8412p(7.0f, -3.0f);
        c5144k0.m8412p(7.0f, 3.0f);
        c5144k0.m8420x(5.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17798e = m18651b;
        return m18651b;
    }

    /* renamed from: o */
    public static final Rect m7653o(int i8, int i9, TextPaint textPaint, CharSequence charSequence) {
        int i10 = i8;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i10 - 1, i9, MetricAffectingSpan.class) != i9) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i10 < i9) {
                    int nextSpanTransition = spanned.nextSpanTransition(i10, i9, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i10, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        AbstractC3738p.m6961a(textPaint2, charSequence, i10, nextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i10, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i10 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC3738p.m6961a(textPaint, charSequence, i10, i9, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i10, i9, rect3);
        return rect3;
    }

    /* renamed from: p */
    public static final C11428g m7654p() {
        C11428g c11428g = f17800g;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(12.0f, 8.0f));
        arrayList.add(new C11443v(-6.0f, 6.0f));
        arrayList.add(new C11443v(1.41f, 1.41f));
        arrayList.add(new C11435n(12.0f, 10.83f));
        arrayList.add(new C11443v(4.59f, 4.58f));
        arrayList.add(new C11435n(18.0f, 14.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17800g = m18651b;
        return m18651b;
    }

    /* renamed from: q */
    public static final C11428g m7655q() {
        C11428g c11428g = f17806m;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(11.0f, 7.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 11.0f, 11.0f, 2.0f, 6.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 2.0f);
        c5144k0.m8406j(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        c5144k0.m8415s(4.48f, 10.0f, 10.0f, 10.0f);
        c5144k0.m8415s(10.0f, -4.48f, 10.0f, -10.0f);
        c5144k0.m8414r(17.52f, 2.0f, 12.0f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 20.0f);
        c5144k0.m8407k(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        c5144k0.m8415s(3.59f, -8.0f, 8.0f, -8.0f);
        c5144k0.m8415s(8.0f, 3.59f, 8.0f, 8.0f);
        c5144k0.m8415s(-3.59f, 8.0f, -8.0f, 8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17806m = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static final String m7656r(Locale locale) {
        return locale.toLanguageTag();
    }

    /* renamed from: s */
    public static final C11428g m7657s() {
        C11428g c11428g = f17803j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.PhoneAndroid", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(16.0f, 1.0f);
        c5144k0.m8411o(8.0f, 1.0f);
        c5144k0.m8406j(6.34f, 1.0f, 5.0f, 2.34f, 5.0f, 4.0f);
        c5144k0.m8421y(16.0f);
        c5144k0.m8407k(0.0f, 1.66f, 1.34f, 3.0f, 3.0f, 3.0f);
        c5144k0.m8410n(8.0f);
        c5144k0.m8407k(1.66f, 0.0f, 3.0f, -1.34f, 3.0f, -3.0f);
        c5144k0.m8411o(19.0f, 4.0f);
        c5144k0.m8407k(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 21.0f);
        c5144k0.m8410n(-4.0f);
        c5144k0.m8421y(-1.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8421y(1.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(17.25f, 18.0f);
        c5144k0.m8411o(6.75f, 18.0f);
        c5144k0.m8411o(6.75f, 4.0f);
        c5144k0.m8410n(10.5f);
        c5144k0.m8421y(14.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17803j = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static final C11428g m7658t() {
        C11428g c11428g = f17804k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.SkipNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(6.0f, 18.0f);
        c5144k0.m8412p(8.5f, -6.0f);
        AbstractC0165m.m380C(c5144k0, 6.0f, 6.0f, 12.0f);
        c5144k0.m8413q(16.0f, 6.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8420x(6.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17804k = m18651b;
        return m18651b;
    }

    /* renamed from: u */
    public static final C11428g m7659u() {
        C11428g c11428g = f17805l;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 4.5f);
        m504e.m8406j(7.0f, 4.5f, 2.73f, 7.61f, 1.0f, 12.0f);
        m504e.m8407k(1.73f, 4.39f, 6.0f, 7.5f, 11.0f, 7.5f);
        m504e.m8415s(9.27f, -3.11f, 11.0f, -7.5f);
        m504e.m8407k(-1.73f, -4.39f, -6.0f, -7.5f, -11.0f, -7.5f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 17.0f);
        m504e.m8407k(-2.76f, 0.0f, -5.0f, -2.24f, -5.0f, -5.0f);
        m504e.m8415s(2.24f, -5.0f, 5.0f, -5.0f);
        m504e.m8415s(5.0f, 2.24f, 5.0f, 5.0f);
        m504e.m8415s(-2.24f, 5.0f, -5.0f, 5.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 9.0f);
        m504e.m8407k(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        m504e.m8415s(1.34f, 3.0f, 3.0f, 3.0f);
        m504e.m8415s(3.0f, -1.34f, 3.0f, -3.0f);
        m504e.m8415s(-1.34f, -3.0f, -3.0f, -3.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17805l = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static final C11428g m7660v() {
        C11428g c11428g = f17807n;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.VisibilityOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 6.0f);
        m504e.m8407k(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        m504e.m8407k(-0.59f, 1.22f, -1.42f, 2.27f, -2.41f, 3.12f);
        m504e.m8412p(1.41f, 1.41f);
        m504e.m8407k(1.39f, -1.23f, 2.49f, -2.77f, 3.18f, -4.53f);
        m504e.m8406j(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        m504e.m8407k(-1.27f, 0.0f, -2.49f, 0.2f, -3.64f, 0.57f);
        m504e.m8412p(1.65f, 1.65f);
        m504e.m8406j(10.66f, 6.09f, 11.32f, 6.0f, 12.0f, 6.0f);
        m504e.m8405i();
        m504e.m8413q(10.93f, 7.14f);
        m504e.m8411o(13.0f, 9.21f);
        m504e.m8407k(0.57f, 0.25f, 1.03f, 0.71f, 1.28f, 1.28f);
        m504e.m8412p(2.07f, 2.07f);
        m504e.m8407k(0.08f, -0.34f, 0.14f, -0.7f, 0.14f, -1.07f);
        m504e.m8406j(16.5f, 9.01f, 14.48f, 7.0f, 12.0f, 7.0f);
        m504e.m8407k(-0.37f, 0.0f, -0.72f, 0.05f, -1.07f, 0.14f);
        m504e.m8405i();
        m504e.m8413q(2.01f, 3.87f);
        m504e.m8412p(2.68f, 2.68f);
        m504e.m8406j(3.06f, 7.83f, 1.77f, 9.53f, 1.0f, 11.5f);
        m504e.m8406j(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        m504e.m8407k(1.52f, 0.0f, 2.98f, -0.29f, 4.32f, -0.82f);
        m504e.m8412p(3.42f, 3.42f);
        m504e.m8412p(1.41f, -1.41f);
        m504e.m8411o(3.42f, 2.45f);
        m504e.m8411o(2.01f, 3.87f);
        m504e.m8405i();
        m504e.m8413q(9.51f, 11.37f);
        m504e.m8412p(2.61f, 2.61f);
        m504e.m8407k(-0.04f, 0.01f, -0.08f, 0.02f, -0.12f, 0.02f);
        m504e.m8407k(-1.38f, 0.0f, -2.5f, -1.12f, -2.5f, -2.5f);
        m504e.m8407k(0.0f, -0.05f, 0.01f, -0.08f, 0.01f, -0.13f);
        m504e.m8405i();
        m504e.m8413q(6.11f, 7.97f);
        m504e.m8412p(1.75f, 1.75f);
        m504e.m8407k(-0.23f, 0.55f, -0.36f, 1.15f, -0.36f, 1.78f);
        m504e.m8407k(0.0f, 2.48f, 2.02f, 4.5f, 4.5f, 4.5f);
        m504e.m8407k(0.63f, 0.0f, 1.23f, -0.13f, 1.77f, -0.36f);
        m504e.m8412p(0.98f, 0.98f);
        m504e.m8407k(-0.88f, 0.24f, -1.8f, 0.38f, -2.75f, 0.38f);
        m504e.m8407k(-3.79f, 0.0f, -7.17f, -2.13f, -8.82f, -5.5f);
        m504e.m8407k(0.7f, -1.43f, 1.72f, -2.61f, 2.93f, -3.53f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17807n = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static final C11428g m7661w() {
        C11428g c11428g = f17797d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(3.0f, 9.0f);
        c5144k0.m8421y(6.0f);
        c5144k0.m8410n(4.0f);
        c5144k0.m8412p(5.0f, 5.0f);
        c5144k0.m8411o(12.0f, 4.0f);
        c5144k0.m8411o(7.0f, 9.0f);
        c5144k0.m8411o(3.0f, 9.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(16.5f, 12.0f);
        c5144k0.m8407k(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        c5144k0.m8421y(8.05f);
        c5144k0.m8407k(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        c5144k0.m8405i();
        c5144k0.m8413q(14.0f, 3.23f);
        c5144k0.m8421y(2.06f);
        c5144k0.m8407k(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        c5144k0.m8415s(-2.11f, 5.85f, -5.0f, 6.71f);
        c5144k0.m8421y(2.06f);
        c5144k0.m8407k(4.01f, -0.91f, 7.0f, -4.49f, 7.0f, -8.77f);
        c5144k0.m8415s(-2.99f, -7.86f, -7.0f, -8.77f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f17797d = m18651b;
        return m18651b;
    }

    /* renamed from: x */
    public static boolean m7662x(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f17813t == null) {
            f17813t = Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        return f17813t.booleanValue();
    }

    /* renamed from: y */
    public static boolean m7663y(Resources resources) {
        boolean z8 = false;
        if (resources == null) {
            return false;
        }
        if (f17811r == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z8 = true;
            }
            f17811r = Boolean.valueOf(z8);
        }
        return f17811r.booleanValue();
    }

    /* renamed from: z */
    public static boolean m7664z(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return false;
        }
        if (f17809p == null) {
            f17809p = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || m7663y(resources));
        }
        return f17809p.booleanValue();
    }
}
