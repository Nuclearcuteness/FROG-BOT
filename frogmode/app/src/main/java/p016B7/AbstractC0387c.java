package p016B7;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1153v;
import p050F6.C1134c;
import p051F7.C1165h;
import p068H7.C1492b;
import p100L4.C2792A;
import p136P7.AbstractC3580b;
import p136P7.C3569E;
import p136P7.C3588j;
import p136P7.C3591m;
import p136P7.C3604z;
import p136P7.InterfaceC3575K;
import p136P7.InterfaceC3590l;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p304j$.util.DesugarTimeZone;
import p449z7.AbstractC12474H;
import p449z7.C12470D;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: B7.c */
/* loaded from: classes.dex */
public abstract class AbstractC0387c {

    /* renamed from: a */
    public static final byte[] f1313a;

    /* renamed from: b */
    public static final C12503x f1314b = AbstractC12474H.m19730j(new String[0]);

    /* renamed from: c */
    public static final C1165h f1315c;

    /* renamed from: d */
    public static final C12473G f1316d;

    /* renamed from: e */
    public static final C3604z f1317e;

    /* renamed from: f */
    public static final TimeZone f1318f;

    /* renamed from: g */
    public static final C7047n f1319g;

    /* renamed from: h */
    public static final String f1320h;

    /* JADX WARN: Code restructure failed: missing block: B:34:0x010b, code lost:
    
        continue;
     */
    static {
        byte[] bArr = new byte[0];
        f1313a = bArr;
        C3588j c3588j = new C3588j();
        c3588j.m6655X(bArr);
        long j8 = 0;
        f1315c = new C1165h(null, j8, c3588j, 1);
        m933c(j8, j8, j8);
        f1316d = new C12473G(null, 0, bArr);
        C3591m c3591m = C3591m.f12992p;
        C3591m[] c3591mArr = {C2792A.m5106k("efbbbf"), C2792A.m5106k("feff"), C2792A.m5106k("fffe"), C2792A.m5106k("0000ffff"), C2792A.m5106k("ffff0000")};
        ArrayList m2289w0 = AbstractC1145n.m2289w0(c3591mArr);
        AbstractC1153v.m2356s0(m2289w0);
        int size = m2289w0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i8 = 0; i8 < size; i8++) {
            arrayList.add(-1);
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < 5) {
            arrayList.set(AbstractC1148q.m2342e0(m2289w0, c3591mArr[i9]), Integer.valueOf(i10));
            i9++;
            i10++;
        }
        if (((C3591m) m2289w0.get(0)).mo6594e() <= 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i11 = 0;
        while (i11 < m2289w0.size()) {
            C3591m c3591m2 = (C3591m) m2289w0.get(i11);
            int i12 = i11 + 1;
            int i13 = i12;
            while (i13 < m2289w0.size()) {
                C3591m c3591m3 = (C3591m) m2289w0.get(i13);
                c3591m3.getClass();
                AbstractC5444k.m9028h(c3591m2, "prefix");
                if (c3591m3.mo6601n(0, c3591m2, c3591m2.mo6594e())) {
                    if (c3591m3.mo6594e() == c3591m2.mo6594e()) {
                        throw new IllegalArgumentException(("duplicate option: " + c3591m3).toString());
                    }
                    if (((Number) arrayList.get(i13)).intValue() > ((Number) arrayList.get(i11)).intValue()) {
                        m2289w0.remove(i13);
                        arrayList.remove(i13);
                    } else {
                        i13++;
                    }
                }
            }
            i11 = i12;
        }
        C3588j c3588j2 = new C3588j();
        AbstractC3580b.m6626d(0L, c3588j2, 0, m2289w0, 0, m2289w0.size(), arrayList);
        int i14 = (int) (c3588j2.f12991n / 4);
        int[] iArr = new int[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            iArr[i15] = c3588j2.m6645J();
        }
        Object[] copyOf = Arrays.copyOf(c3591mArr, 5);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        f1317e = new C3604z((C3591m[]) copyOf, iArr);
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        AbstractC5444k.m9025e(timeZone);
        f1318f = timeZone;
        f1319g = new C7047n("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        f1320h = AbstractC7049p.m12364m1(AbstractC7049p.m12363l1(C12470D.class.getName(), "okhttp3."), "Client");
    }

    /* renamed from: A */
    public static final String m930A(int i8, int i9, String str) {
        int m945o = m945o(i8, i9, str);
        String substring = str.substring(m945o, m946p(m945o, i9, str));
        AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: a */
    public static final boolean m931a(C12505z c12505z, C12505z c12505z2) {
        AbstractC5444k.m9028h(c12505z, "<this>");
        AbstractC5444k.m9028h(c12505z2, "other");
        return AbstractC5444k.m9023c(c12505z.f52735d, c12505z2.f52735d) && c12505z.f52736e == c12505z2.f52736e && AbstractC5444k.m9023c(c12505z.f52732a, c12505z2.f52732a);
    }

    /* renamed from: b */
    public static final int m932b(long j8, TimeUnit timeUnit) {
        if (j8 < 0) {
            throw new IllegalStateException("timeout".concat(" < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j8);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large.").toString());
        }
        if (millis != 0 || j8 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException("timeout".concat(" too small.").toString());
    }

    /* renamed from: c */
    public static final void m933c(long j8, long j9, long j10) {
        if ((j9 | j10) < 0 || j9 > j8 || j8 - j9 < j10) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    /* renamed from: d */
    public static final void m934d(Closeable closeable) {
        AbstractC5444k.m9028h(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e3) {
            throw e3;
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public static final void m935e(Socket socket) {
        AbstractC5444k.m9028h(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e3) {
            throw e3;
        } catch (RuntimeException e8) {
            if (!AbstractC5444k.m9023c(e8.getMessage(), "bio == null")) {
                throw e8;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static final int m936f(int i8, int i9, String str, String str2) {
        AbstractC5444k.m9028h(str, "<this>");
        while (i8 < i9) {
            if (AbstractC7049p.m12341P0(str2, str.charAt(i8))) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* renamed from: g */
    public static final int m937g(String str, char c6, int i8, int i9) {
        AbstractC5444k.m9028h(str, "<this>");
        while (i8 < i9) {
            if (str.charAt(i8) == c6) {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* renamed from: h */
    public static /* synthetic */ int m938h(String str, char c6, int i8, int i9, int i10) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = str.length();
        }
        return m937g(str, c6, i8, i9);
    }

    /* renamed from: i */
    public static final boolean m939i(InterfaceC3575K interfaceC3575K) {
        AbstractC5444k.m9028h(TimeUnit.MILLISECONDS, "timeUnit");
        try {
            return m952v(interfaceC3575K, 100);
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: j */
    public static final String m940j(String str, Object... objArr) {
        AbstractC5444k.m9028h(str, "format");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* renamed from: k */
    public static final boolean m941k(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC5444k.m9028h(strArr, "<this>");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            for (String str : strArr) {
                C1134c m9030j = AbstractC5444k.m9030j(strArr2);
                while (m9030j.hasNext()) {
                    if (comparator.compare(str, (String) m9030j.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: l */
    public static final long m942l(C12476J c12476j) {
        String m19768a = c12476j.f52605r.m19768a("Content-Length");
        if (m19768a == null) {
            return -1L;
        }
        try {
            return Long.parseLong(m19768a);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* renamed from: m */
    public static final List m943m(Object... objArr) {
        AbstractC5444k.m9028h(objArr, "elements");
        Object[] objArr2 = (Object[]) objArr.clone();
        List unmodifiableList = Collections.unmodifiableList(AbstractC1148q.m2345h0(Arrays.copyOf(objArr2, objArr2.length)));
        AbstractC5444k.m9027g(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    /* renamed from: n */
    public static final int m944n(String str) {
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if (AbstractC5444k.m9029i(charAt, 31) <= 0 || AbstractC5444k.m9029i(charAt, 127) >= 0) {
                return i8;
            }
        }
        return -1;
    }

    /* renamed from: o */
    public static final int m945o(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        while (i8 < i9) {
            char charAt = str.charAt(i8);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i8;
            }
            i8++;
        }
        return i9;
    }

    /* renamed from: p */
    public static final int m946p(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "<this>");
        int i10 = i9 - 1;
        if (i8 <= i10) {
            while (true) {
                char charAt = str.charAt(i10);
                if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                    return i10 + 1;
                }
                if (i10 == i8) {
                    break;
                }
                i10--;
            }
        }
        return i8;
    }

    /* renamed from: q */
    public static final String[] m947q(String[] strArr, String[] strArr2, Comparator comparator) {
        AbstractC5444k.m9028h(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i8 = 0;
            while (true) {
                if (i8 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i8]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i8++;
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: r */
    public static final boolean m948r(String str) {
        AbstractC5444k.m9028h(str, "name");
        return str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie");
    }

    /* renamed from: s */
    public static final int m949s(char c6) {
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

    /* renamed from: t */
    public static final Charset m950t(InterfaceC3590l interfaceC3590l, Charset charset) {
        AbstractC5444k.m9028h(interfaceC3590l, "<this>");
        AbstractC5444k.m9028h(charset, "default");
        int mo6578p = interfaceC3590l.mo6578p(f1317e);
        if (mo6578p == -1) {
            return charset;
        }
        if (mo6578p == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            AbstractC5444k.m9027g(charset2, "UTF_8");
            return charset2;
        }
        if (mo6578p == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            AbstractC5444k.m9027g(charset3, "UTF_16BE");
            return charset3;
        }
        if (mo6578p == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            AbstractC5444k.m9027g(charset4, "UTF_16LE");
            return charset4;
        }
        if (mo6578p == 3) {
            Charset charset5 = AbstractC7034a.f28352a;
            Charset charset6 = AbstractC7034a.f28356e;
            if (charset6 != null) {
                return charset6;
            }
            Charset forName = Charset.forName("UTF-32BE");
            AbstractC5444k.m9027g(forName, "forName(...)");
            AbstractC7034a.f28356e = forName;
            return forName;
        }
        if (mo6578p != 4) {
            throw new AssertionError();
        }
        Charset charset7 = AbstractC7034a.f28352a;
        Charset charset8 = AbstractC7034a.f28355d;
        if (charset8 != null) {
            return charset8;
        }
        Charset forName2 = Charset.forName("UTF-32LE");
        AbstractC5444k.m9027g(forName2, "forName(...)");
        AbstractC7034a.f28355d = forName2;
        return forName2;
    }

    /* renamed from: u */
    public static final int m951u(C3569E c3569e) {
        AbstractC5444k.m9028h(c3569e, "<this>");
        return (c3569e.m6571e() & 255) | ((c3569e.m6571e() & 255) << 16) | ((c3569e.m6571e() & 255) << 8);
    }

    /* renamed from: v */
    public static final boolean m952v(InterfaceC3575K interfaceC3575K, int i8) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        AbstractC5444k.m9028h(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        long mo6613c = interfaceC3575K.mo1176a().mo6614e() ? interfaceC3575K.mo1176a().mo6613c() - nanoTime : Long.MAX_VALUE;
        interfaceC3575K.mo1176a().mo6608d(Math.min(mo6613c, timeUnit.toNanos(i8)) + nanoTime);
        try {
            C3588j c3588j = new C3588j();
            while (interfaceC3575K.mo1177d(c3588j, 8192L) != -1) {
                c3588j.m6659b();
            }
            if (mo6613c == Long.MAX_VALUE) {
                interfaceC3575K.mo1176a().mo6611a();
                return true;
            }
            interfaceC3575K.mo1176a().mo6608d(nanoTime + mo6613c);
            return true;
        } catch (InterruptedIOException unused) {
            if (mo6613c == Long.MAX_VALUE) {
                interfaceC3575K.mo1176a().mo6611a();
                return false;
            }
            interfaceC3575K.mo1176a().mo6608d(nanoTime + mo6613c);
            return false;
        } catch (Throwable th) {
            if (mo6613c == Long.MAX_VALUE) {
                interfaceC3575K.mo1176a().mo6611a();
            } else {
                interfaceC3575K.mo1176a().mo6608d(nanoTime + mo6613c);
            }
            throw th;
        }
    }

    /* renamed from: w */
    public static final C12503x m953w(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1492b c1492b = (C1492b) it.next();
            String m6679s = c1492b.f5228a.m6679s();
            String m6679s2 = c1492b.f5229b.m6679s();
            arrayList.add(m6679s);
            arrayList.add(AbstractC7049p.m12333E1(m6679s2).toString());
        }
        return new C12503x((String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: x */
    public static final String m954x(C12505z c12505z, boolean z8) {
        AbstractC5444k.m9028h(c12505z, "<this>");
        String str = c12505z.f52735d;
        if (AbstractC7049p.m12340O0(str, ":", false)) {
            str = AbstractC0203L.m508i(']', "[", str);
        }
        int i8 = c12505z.f52736e;
        if (!z8) {
            String str2 = c12505z.f52732a;
            AbstractC5444k.m9028h(str2, "scheme");
            if (i8 == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i8;
    }

    /* renamed from: y */
    public static final List m955y(List list) {
        AbstractC5444k.m9028h(list, "<this>");
        List unmodifiableList = Collections.unmodifiableList(AbstractC1147p.m2334t1(list));
        AbstractC5444k.m9027g(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    /* renamed from: z */
    public static final int m956z(int i8, String str) {
        if (str != null) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong > 2147483647L) {
                    return Integer.MAX_VALUE;
                }
                if (parseLong < 0) {
                    return 0;
                }
                return (int) parseLong;
            } catch (NumberFormatException unused) {
            }
        }
        return i8;
    }
}
