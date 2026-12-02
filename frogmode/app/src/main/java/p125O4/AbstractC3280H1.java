package p125O4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7045l;
import p266e7.C7047n;
import p311j5.AbstractC8939a;

/* renamed from: O4.H1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3280H1 {

    /* renamed from: a */
    public static final C7047n f11821a = AbstractC8939a.m14907a("^((?:\\d+:)?\\d{1,2}:\\d{2}[.,]\\d{1,3})\\s+-->\\s+((?:\\d+:)?\\d{1,2}:\\d{2}[.,]\\d{1,3})(.*)$");

    /* renamed from: a */
    public static final String m5851a(double d8) {
        if (d8 < 0.0d) {
            d8 = 0.0d;
        }
        long round = Math.round(d8 * 1000.0d);
        long j8 = 60;
        long j9 = 1000;
        return String.format("%02d:%02d:%02d.%03d", Arrays.copyOf(new Object[]{Long.valueOf(round / 3600000), Long.valueOf((round / 60000) % j8), Long.valueOf((round / j9) % j8), Long.valueOf(round % j9)}, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* renamed from: b */
    public static final String m5852b(ArrayList arrayList) {
        Object obj;
        char c6;
        String str;
        int i8;
        Double d8;
        int i9 = 1;
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        Double d9 = null;
        int i12 = 0;
        while (i12 < size) {
            Object obj2 = arrayList.get(i12);
            i12 += i9;
            String str2 = (String) obj2;
            Iterator it = AbstractC6904o.m12198A0(AbstractC7049p.m12358g1(str2), 8).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC7056w.m12391I0((String) obj, "X-TIMESTAMP-MAP", i9)) {
                    break;
                }
            }
            String str3 = (String) obj;
            if (str3 == null) {
                c6 = 0;
                str = null;
            } else {
                String m12373v1 = AbstractC7049p.m12373v1('=', str3, str3);
                char[] cArr = new char[i9];
                cArr[i10] = ',';
                Iterator it2 = AbstractC7049p.m12369r1(m12373v1, cArr, i10, 6).iterator();
                Double d10 = null;
                Double d11 = null;
                while (it2.hasNext()) {
                    String obj3 = AbstractC7049p.m12333E1((String) it2.next()).toString();
                    if (AbstractC7056w.m12391I0(obj3, "MPEGTS:", i9)) {
                        d10 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', obj3, obj3)).toString());
                    } else if (AbstractC7056w.m12391I0(obj3, "LOCAL:", i9)) {
                        d11 = m5853c(AbstractC7049p.m12333E1(AbstractC7049p.m12373v1(':', obj3, obj3)).toString());
                    }
                }
                c6 = 0;
                str = null;
                if (d10 != null) {
                    r12 = (d10.doubleValue() / 90000.0d) - (d11 != null ? d11.doubleValue() : 0.0d);
                }
            }
            if (d9 == null) {
                d9 = Double.valueOf(r12);
            }
            double doubleValue = r12 - d9.doubleValue();
            Iterator it3 = AbstractC7049p.m12358g1(str2).iterator();
            String str4 = str;
            boolean z8 = true;
            boolean z9 = false;
            int i13 = i9;
            while (true) {
                C7042i c7042i = (C7042i) it3;
                if (c7042i.hasNext()) {
                    String str5 = (String) c7042i.next();
                    char[] cArr2 = new char[i13];
                    cArr2[c6] = '\r';
                    String m12336H1 = AbstractC7049p.m12336H1(str5, cArr2);
                    if (z8) {
                        if (AbstractC7049p.m12354c1(m12336H1)) {
                            z8 = false;
                        }
                        i8 = size;
                    } else {
                        C7045l m12324d = f11821a.m12324d(m12336H1);
                        Double m5853c = m12324d != null ? m5853c((String) ((C1127I) m12324d.m12317a()).get(i13)) : str;
                        if (m12324d != null) {
                            i8 = size;
                            d8 = m5853c((String) ((C1127I) m12324d.m12317a()).get(2));
                        } else {
                            i8 = size;
                            d8 = str;
                        }
                        if (m5853c != 0 && d8 != 0) {
                            sb.append('\n');
                            if (str4 != null) {
                                sb.append(str4);
                                sb.append('\n');
                            }
                            sb.append(m5851a(m5853c.doubleValue() + doubleValue));
                            sb.append(" --> ");
                            sb.append(m5851a(d8.doubleValue() + doubleValue));
                            AbstractC5444k.m9025e(m12324d);
                            sb.append((String) ((C1127I) m12324d.m12317a()).get(3));
                            sb.append('\n');
                            i11++;
                            str4 = str;
                            z9 = true;
                        } else if (!z9) {
                            str4 = !AbstractC7049p.m12354c1(m12336H1) ? m12336H1 : str;
                        } else if (AbstractC7049p.m12354c1(m12336H1)) {
                            z9 = false;
                        } else {
                            sb.append(m12336H1);
                            sb.append('\n');
                        }
                    }
                    size = i8;
                    i13 = 1;
                }
            }
            i10 = 0;
            i9 = i13;
        }
        if (i11 == 0) {
            return null;
        }
        return "WEBVTT\n" + ((CharSequence) sb);
    }

    /* renamed from: c */
    public static final Double m5853c(String str) {
        Double m12381w0;
        AbstractC5444k.m9028h(str, "value");
        int i8 = 0;
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7056w.m12389G0(AbstractC7049p.m12333E1(str).toString(), ',', '.'), new char[]{':'}, 0, 6);
        int size = m12369r1.size();
        if (2 > size || size >= 4 || (m12381w0 = AbstractC7055v.m12381w0((String) AbstractC1147p.m2307S0(m12369r1))) == null) {
            return null;
        }
        double doubleValue = m12381w0.doubleValue();
        Integer m12394L0 = AbstractC7056w.m12394L0((String) m12369r1.get(m12369r1.size() - 2));
        if (m12394L0 == null) {
            return null;
        }
        int intValue = m12394L0.intValue();
        if (m12369r1.size() == 3) {
            Integer m12394L02 = AbstractC7056w.m12394L0((String) m12369r1.get(0));
            if (m12394L02 == null) {
                return null;
            }
            i8 = m12394L02.intValue();
        }
        return Double.valueOf((intValue * 60.0d) + (i8 * 3600.0d) + doubleValue);
    }
}
