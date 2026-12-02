package p139Q2;

import java.io.StringReader;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;
import p038E3.C0767b;
import p172U1.C4670V;
import p199X1.AbstractC5619b;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: Q2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC3655d {

    /* renamed from: a */
    public static final String[] f13257a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    public static final String[] f13258b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    public static final String[] f13259c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
    
        if (r8 == (-1)) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c6, code lost:
    
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0767b m6774a(String str) {
        long j8;
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (!AbstractC5619b.m9321A(newPullParser, "x:xmpmeta")) {
            throw C4670V.m7743a(null, "Couldn't find xmp metadata");
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        long j9 = -9223372036854775807L;
        loop0: while (true) {
            newPullParser.next();
            if (AbstractC5619b.m9321A(newPullParser, "rdf:Description")) {
                String[] strArr = f13257a;
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    if (i9 >= 4) {
                        break loop0;
                    }
                    String m9345r = AbstractC5619b.m9345r(newPullParser, strArr[i9]);
                    if (m9345r == null) {
                        i9++;
                    } else {
                        if (Integer.parseInt(m9345r) != 1) {
                            break;
                        }
                        String[] strArr2 = f13258b;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= 4) {
                                break;
                            }
                            String m9345r2 = AbstractC5619b.m9345r(newPullParser, strArr2[i10]);
                            if (m9345r2 != null) {
                                j8 = Long.parseLong(m9345r2);
                            } else {
                                i10++;
                            }
                        }
                        j8 = -9223372036854775807L;
                        String[] strArr3 = f13259c;
                        while (true) {
                            if (i8 >= 2) {
                                C8316O c8316o2 = AbstractC8318Q.f35904n;
                                c8354n0 = C8354n0.f35980q;
                                break;
                            }
                            String m9345r3 = AbstractC5619b.m9345r(newPullParser, strArr3[i8]);
                            if (m9345r3 != null) {
                                c8354n0 = AbstractC8318Q.m13925u(new C3653b(0L, 0L, "image/jpeg"), new C3653b(Long.parseLong(m9345r3), 0L, "video/mp4"));
                                break;
                            }
                            i8++;
                        }
                        j9 = j8;
                    }
                }
            } else if (AbstractC5619b.m9321A(newPullParser, "Container:Directory")) {
                c8354n0 = m6775b(newPullParser, "Container", "Item");
            } else if (AbstractC5619b.m9321A(newPullParser, "GContainer:Directory")) {
                c8354n0 = m6775b(newPullParser, "GContainer", "GContainerItem");
            }
            if (AbstractC5619b.m9352y(newPullParser, "x:xmpmeta")) {
                if (!c8354n0.isEmpty()) {
                    return new C0767b(j9, c8354n0, 3);
                }
            }
        }
    }

    /* renamed from: b */
    public static C8354n0 m6775b(XmlPullParser xmlPullParser, String str, String str2) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        int i8 = 0;
        do {
            xmlPullParser.next();
            if (AbstractC5619b.m9321A(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String m9345r = AbstractC5619b.m9345r(xmlPullParser, concat3);
                String m9345r2 = AbstractC5619b.m9345r(xmlPullParser, concat4);
                String m9345r3 = AbstractC5619b.m9345r(xmlPullParser, concat5);
                String m9345r4 = AbstractC5619b.m9345r(xmlPullParser, concat6);
                if (m9345r == null || m9345r2 == null) {
                    return C8354n0.f35980q;
                }
                C3653b c3653b = new C3653b(m9345r3 != null ? Long.parseLong(m9345r3) : 0L, m9345r4 != null ? Long.parseLong(m9345r4) : 0L, m9345r);
                int i9 = i8 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i9);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i8] = c3653b;
                i8 = i9;
            }
        } while (!AbstractC5619b.m9352y(xmlPullParser, concat2));
        return AbstractC8318Q.m13920n(i8, objArr);
    }
}
