package p196W7;

import java.io.IOException;
import java.io.StringReader;
import java.p314io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.Supplier;
import p003A2.C0061c;
import p178U7.AbstractC4814i;
import p178U7.C4807b;
import p403u3.C11272S;

/* renamed from: W7.a */
/* loaded from: classes3.dex */
public final class C5511a implements AutoCloseable {

    /* renamed from: m */
    public String[] f22245m;

    /* renamed from: n */
    public StringReader f22246n;

    /* renamed from: o */
    public char[] f22247o;

    /* renamed from: p */
    public int f22248p;

    /* renamed from: q */
    public int f22249q;

    /* renamed from: r */
    public int f22250r;

    /* renamed from: s */
    public int f22251s;

    /* renamed from: t */
    public int f22252t;

    /* renamed from: u */
    public boolean f22253u;

    /* renamed from: v */
    public ArrayList f22254v;

    /* renamed from: w */
    public int f22255w;

    /* renamed from: x */
    public String f22256x;

    /* renamed from: y */
    public int f22257y;

    /* renamed from: z */
    public static final C11272S f22244z = new C11272S((Supplier) new C4807b(3));

    /* renamed from: A */
    public static final C11272S f22243A = new C11272S((Supplier) new C4807b(4));

    public C5511a(StringReader stringReader) {
        this.f22250r = 0;
        this.f22252t = -1;
        this.f22254v = null;
        this.f22255w = 1;
        this.f22246n = stringReader;
        this.f22247o = (char[]) f22243A.m18496A();
        this.f22245m = (String[]) f22244z.m18496A();
        m9132c();
    }

    /* renamed from: e */
    public static String m9116e(char[] cArr, String[] strArr, int i8, int i9) {
        if (i9 > 12) {
            return new String(cArr, i8, i9);
        }
        if (i9 < 1) {
            return "";
        }
        int i10 = i9 + i8;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i8; i13 < i10; i13++) {
            i12 = (i12 * 31) + cArr[i13];
        }
        int i14 = i12 & 511;
        String str = strArr[i14];
        if (str != null && i9 == str.length()) {
            int i15 = i8;
            int i16 = i9;
            while (true) {
                int i17 = i16 - 1;
                if (i16 == 0) {
                    return str;
                }
                int i18 = i15 + 1;
                int i19 = i11 + 1;
                if (cArr[i15] != str.charAt(i11)) {
                    break;
                }
                i15 = i18;
                i16 = i17;
                i11 = i19;
            }
        }
        String str2 = new String(cArr, i8, i9);
        strArr[i14] = str2;
        return str2;
    }

    /* renamed from: A */
    public final char m9117A() {
        m9132c();
        int i8 = this.f22248p;
        if (i8 >= this.f22249q) {
            return (char) 65535;
        }
        return this.f22247o[i8];
    }

    /* renamed from: B */
    public final boolean m9118B() {
        m9132c();
        return this.f22248p >= this.f22249q;
    }

    /* renamed from: E */
    public final int m9119E(int i8) {
        ArrayList arrayList = this.f22254v;
        if (arrayList == null) {
            return 0;
        }
        int binarySearch = Collections.binarySearch(arrayList, Integer.valueOf(i8));
        return binarySearch < -1 ? Math.abs(binarySearch) - 2 : binarySearch;
    }

    /* renamed from: F */
    public final boolean m9120F(String str) {
        m9132c();
        m9132c();
        int length = str.length();
        if (length <= this.f22249q - this.f22248p) {
            for (int i8 = 0; i8 < length; i8++) {
                if (str.charAt(i8) == this.f22247o[this.f22248p + i8]) {
                }
            }
            this.f22248p = str.length() + this.f22248p;
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public final boolean m9121H(String str) {
        if (!m9125Q(str)) {
            return false;
        }
        this.f22248p = str.length() + this.f22248p;
        return true;
    }

    /* renamed from: J */
    public final boolean m9122J(char c6) {
        return !m9118B() && this.f22247o[this.f22248p] == c6;
    }

    /* renamed from: M */
    public final boolean m9123M(char... cArr) {
        if (!m9118B()) {
            m9132c();
            char c6 = this.f22247o[this.f22248p];
            for (char c8 : cArr) {
                if (c8 == c6) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: O */
    public final boolean m9124O() {
        if (m9118B()) {
            return false;
        }
        return AbstractC4814i.m7973f(this.f22247o[this.f22248p]);
    }

    /* renamed from: Q */
    public final boolean m9125Q(String str) {
        m9132c();
        int length = str.length();
        if (length > this.f22249q - this.f22248p) {
            return false;
        }
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            char c6 = this.f22247o[this.f22248p + i8];
            if (charAt != c6 && Character.toUpperCase(charAt) != Character.toUpperCase(c6)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: R */
    public final int m9126R(String str) {
        m9132c();
        char charAt = str.charAt(0);
        int i8 = this.f22248p;
        while (i8 < this.f22249q) {
            if (charAt != this.f22247o[i8]) {
                do {
                    i8++;
                    if (i8 >= this.f22249q) {
                        break;
                    }
                } while (charAt != this.f22247o[i8]);
            }
            int i9 = i8 + 1;
            int length = (str.length() + i9) - 1;
            int i10 = this.f22249q;
            if (i8 < i10 && length <= i10) {
                int i11 = i9;
                for (int i12 = 1; i11 < length && str.charAt(i12) == this.f22247o[i11]; i12++) {
                    i11++;
                }
                if (i11 == length) {
                    return i8 - this.f22248p;
                }
            }
            i8 = i9;
        }
        return -1;
    }

    /* renamed from: S */
    public final int m9127S() {
        return this.f22251s + this.f22248p;
    }

    /* renamed from: T */
    public final String m9128T() {
        int m9119E;
        StringBuilder sb = new StringBuilder();
        int m9127S = m9127S();
        int i8 = 1;
        if (this.f22254v != null) {
            int m9119E2 = m9119E(m9127S);
            i8 = m9119E2 == -1 ? this.f22255w : 1 + m9119E2 + this.f22255w;
        }
        sb.append(i8);
        sb.append(":");
        int m9127S2 = m9127S();
        if ((this.f22254v != null) && (m9119E = m9119E(m9127S2)) != -1) {
            m9127S2 -= ((Integer) this.f22254v.get(m9119E)).intValue();
        }
        sb.append(m9127S2 + 1);
        return sb.toString();
    }

    /* renamed from: U */
    public final void m9129U() {
        int i8 = this.f22252t;
        if (i8 == -1) {
            throw new UncheckedIOException(new IOException("Mark invalid"));
        }
        this.f22248p = i8;
        this.f22252t = -1;
    }

    /* renamed from: V */
    public final void m9130V() {
        int i8 = this.f22248p;
        if (i8 < 1) {
            throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
        }
        this.f22248p = i8 - 1;
    }

    /* renamed from: b */
    public final void m9131b() {
        this.f22248p++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0037, code lost:
    
        r5.f22253u = true;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9132c() {
        int i8;
        if (this.f22253u || (i8 = this.f22248p) < this.f22250r || this.f22252t != -1) {
            return;
        }
        this.f22251s += i8;
        int i9 = this.f22249q - i8;
        this.f22249q = i9;
        if (i9 > 0) {
            char[] cArr = this.f22247o;
            System.arraycopy(cArr, i8, cArr, 0, i9);
        }
        this.f22248p = 0;
        while (true) {
            int i10 = this.f22249q;
            if (i10 >= 2048) {
                break;
            }
            try {
                StringReader stringReader = this.f22246n;
                char[] cArr2 = this.f22247o;
                int read = stringReader.read(cArr2, i10, cArr2.length - i10);
                if (read == -1) {
                    break;
                } else if (read == 0) {
                    break;
                } else {
                    this.f22249q += read;
                }
            } catch (IOException e3) {
                throw new UncheckedIOException(e3);
            }
        }
        this.f22250r = Math.min(this.f22249q, 1024);
        ArrayList arrayList = this.f22254v;
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                int m9119E = m9119E(this.f22251s);
                if (m9119E == -1) {
                    m9119E = 0;
                }
                Integer num = (Integer) this.f22254v.get(m9119E);
                num.getClass();
                this.f22255w += m9119E;
                this.f22254v.clear();
                this.f22254v.add(num);
            }
            for (int i11 = this.f22248p; i11 < this.f22249q; i11++) {
                if (this.f22247o[i11] == '\n') {
                    this.f22254v.add(Integer.valueOf(this.f22251s + 1 + i11));
                }
            }
        }
        this.f22256x = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.AutoCloseable
    public final void close() {
        C11272S c11272s = f22244z;
        C11272S c11272s2 = f22243A;
        StringReader stringReader = this.f22246n;
        if (stringReader == null) {
            return;
        }
        try {
            stringReader.close();
        } catch (IOException unused) {
        } finally {
            this.f22246n = null;
            Arrays.fill(this.f22247o, (char) 0);
            c11272s2.m18508O(this.f22247o);
            this.f22247o = null;
            c11272s.m18508O(this.f22245m);
            this.f22245m = null;
        }
    }

    /* renamed from: i */
    public final char m9133i() {
        m9132c();
        int i8 = this.f22248p;
        char c6 = i8 >= this.f22249q ? (char) 65535 : this.f22247o[i8];
        this.f22248p = i8 + 1;
        return c6;
    }

    /* renamed from: l */
    public final String m9134l() {
        m9132c();
        int i8 = this.f22248p;
        int i9 = this.f22249q;
        char[] cArr = this.f22247o;
        int i10 = i8;
        while (i10 < i9) {
            char c6 = cArr[i10];
            if (!((c6 == '&' || c6 == '<' || c6 == 0) ? false : true)) {
                break;
            }
            i10++;
        }
        this.f22248p = i10;
        return i10 > i8 ? m9116e(this.f22247o, this.f22245m, i8, i10 - i8) : "";
    }

    /* renamed from: m */
    public final String m9135m() {
        m9132c();
        int i8 = this.f22248p;
        int i9 = this.f22249q;
        char[] cArr = this.f22247o;
        int i10 = i8;
        while (i10 < i9 && Character.isLetter(cArr[i10])) {
            i10++;
        }
        this.f22248p = i10;
        return i10 > i8 ? m9116e(this.f22247o, this.f22245m, i8, i10 - i8) : "";
    }

    /* renamed from: q */
    public final String m9136q(C0061c c0061c) {
        m9132c();
        int i8 = this.f22248p;
        int i9 = this.f22249q;
        char[] cArr = this.f22247o;
        int i10 = i8;
        while (i10 < i9) {
            char c6 = cArr[i10];
            c0061c.getClass();
            if (!((c6 == '\t' || c6 == '\n' || c6 == '\f' || c6 == '\r' || c6 == ' ' || c6 == '/' || c6 == '>') ? false : true)) {
                break;
            }
            i10++;
        }
        this.f22248p = i10;
        return i10 > i8 ? m9116e(this.f22247o, this.f22245m, i8, i10 - i8) : "";
    }

    /* renamed from: t */
    public final String m9137t(char c6) {
        int i8;
        m9132c();
        int i9 = this.f22248p;
        while (true) {
            if (i9 >= this.f22249q) {
                i8 = -1;
                break;
            }
            if (c6 == this.f22247o[i9]) {
                i8 = i9 - this.f22248p;
                break;
            }
            i9++;
        }
        if (i8 == -1) {
            return m9139z();
        }
        String m9116e = m9116e(this.f22247o, this.f22245m, this.f22248p, i8);
        this.f22248p += i8;
        return m9116e;
    }

    public final String toString() {
        int i8 = this.f22249q;
        int i9 = this.f22248p;
        return i8 - i9 < 0 ? "" : new String(this.f22247o, i9, i8 - i9);
    }

    /* renamed from: u */
    public final String m9138u(char... cArr) {
        m9132c();
        int i8 = this.f22248p;
        int i9 = this.f22249q;
        char[] cArr2 = this.f22247o;
        int i10 = i8;
        while (i10 < i9 && Arrays.binarySearch(cArr, cArr2[i10]) < 0) {
            i10++;
        }
        this.f22248p = i10;
        return i10 > i8 ? m9116e(this.f22247o, this.f22245m, i8, i10 - i8) : "";
    }

    /* renamed from: z */
    public final String m9139z() {
        m9132c();
        char[] cArr = this.f22247o;
        String[] strArr = this.f22245m;
        int i8 = this.f22248p;
        String m9116e = m9116e(cArr, strArr, i8, this.f22249q - i8);
        this.f22248p = this.f22249q;
        return m9116e;
    }

    public C5511a(String str) {
        this(new StringReader(str));
    }
}
