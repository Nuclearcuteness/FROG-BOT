package p202X4;

import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p193W4.C5325a0;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6911v;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;

/* renamed from: X4.i */
/* loaded from: classes3.dex */
public abstract class AbstractC5663i {

    /* renamed from: a */
    public static final C7047n f22574a = new C7047n("[+-]?[0-9]+");

    /* renamed from: b */
    public static final C7047n f22575b = new C7047n("[+-]?([0-9]+\\.?[0-9]*|\\.[0-9]+)([eE][+-]?[0-9]+)?");

    /* renamed from: a */
    public static final Integer m9461a(String str) {
        Long m12395M0;
        if (!f22574a.m12325e(str)) {
            str = null;
        }
        if (str != null && (m12395M0 = AbstractC7056w.m12395M0(str)) != null) {
            long longValue = m12395M0.longValue();
            if (1 > longValue || longValue > 2147483647L) {
                m12395M0 = null;
            }
            if (m12395M0 != null) {
                return Integer.valueOf((int) m12395M0.longValue());
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final String m9462b(String str, String str2) {
        Object obj;
        C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(AbstractC7049p.m12369r1(str, new char[]{'&'}, 0, 6)), new C5325a0(22)), new C5325a0(23));
        Iterator it = m12210w0.f27721a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = m12210w0.f27722b.mo350c(it.next());
            if (AbstractC5444k.m9023c(((C0911j) obj).f3268m, str2)) {
                break;
            }
        }
        C0911j c0911j = (C0911j) obj;
        if (c0911j != null) {
            return (String) c0911j.f3269n;
        }
        return null;
    }

    /* renamed from: c */
    public static final String m9463c(String str) {
        byte[] bytes = AbstractC7056w.m12389G0(str, '+', ' ').getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length);
        int i8 = 0;
        while (i8 < bytes.length) {
            int m9464d = (bytes[i8] != 37 || i8 + 2 >= bytes.length) ? -1 : m9464d(bytes[i8 + 1]);
            int m9464d2 = m9464d >= 0 ? m9464d(bytes[i8 + 2]) : -1;
            if (m9464d2 >= 0) {
                byteArrayOutputStream.write((m9464d * 16) + m9464d2);
                i8 += 3;
            } else {
                byteArrayOutputStream.write(bytes[i8]);
                i8++;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
        return new String(byteArray, AbstractC7034a.f28352a);
    }

    /* renamed from: d */
    public static final int m9464d(byte b8) {
        char c6 = (char) b8;
        if ('0' <= c6 && c6 < ':') {
            return c6 - '0';
        }
        if ('a' <= c6 && c6 < 'g') {
            return c6 - 'W';
        }
        if ('A' > c6 || c6 >= 'G') {
            return -1;
        }
        return c6 - '7';
    }
}
