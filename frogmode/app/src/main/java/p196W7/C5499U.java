package p196W7;

import p169T7.C4588e;
import p178U7.AbstractC4814i;

/* renamed from: W7.U */
/* loaded from: classes3.dex */
public final class C5499U implements AutoCloseable {

    /* renamed from: n */
    public static final char[] f22219n = {'*', '|', '_', '-'};

    /* renamed from: m */
    public final C5511a f22220m;

    public C5499U(String str) {
        this.f22220m = new C5511a(str);
    }

    /* renamed from: l */
    public static boolean m9093l(char c6) {
        return c6 == '-' || AbstractC4814i.m7975h(c6) || c6 == '_' || AbstractC4814i.m7973f(c6) || c6 >= 128;
    }

    /* renamed from: q */
    public static String m9094q(String str) {
        if (str.indexOf(92) == -1) {
            return str;
        }
        StringBuilder m7970c = AbstractC4814i.m7970c();
        char c6 = 0;
        for (char c8 : str.toCharArray()) {
            if (c8 != '\\') {
                m7970c.append(c8);
            } else if (c6 == '\\') {
                m7970c.append(c8);
                c6 = 0;
            }
            c6 = c8;
        }
        return AbstractC4814i.m7980m(m7970c);
    }

    /* renamed from: b */
    public final void m9095b() {
        C5511a c5511a = this.f22220m;
        if (c5511a.m9118B()) {
            return;
        }
        c5511a.m9131b();
    }

    /* renamed from: c */
    public final String m9096c(char c6, char c8) {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        C5511a c5511a = this.f22220m;
        if (c5511a.f22249q - c5511a.f22248p < 1024) {
            c5511a.f22250r = 0;
        }
        c5511a.m9132c();
        c5511a.f22252t = c5511a.f22248p;
        char c9 = 0;
        boolean z8 = false;
        boolean z9 = false;
        int i8 = 0;
        boolean z10 = false;
        while (!c5511a.m9118B()) {
            char m9133i = c5511a.m9133i();
            if (c9 == '\\') {
                if (m9133i == 'Q') {
                    z10 = true;
                } else if (m9133i == 'E') {
                    z10 = false;
                }
                m7970c.append(m9133i);
            } else {
                if (m9133i == '\'' && m9133i != c6 && !z8) {
                    z9 = !z9;
                } else if (m9133i == '\"' && m9133i != c6 && !z9) {
                    z8 = !z8;
                }
                if (z9 || z8 || z10) {
                    m7970c.append(m9133i);
                } else if (m9133i == c6) {
                    i8++;
                    if (i8 > 1) {
                        m7970c.append(m9133i);
                    }
                } else if (m9133i == c8) {
                    i8--;
                    if (i8 > 0) {
                        m7970c.append(m9133i);
                    }
                } else {
                    m7970c.append(m9133i);
                }
            }
            if (i8 <= 0) {
                break;
            }
            c9 = m9133i;
        }
        String m7980m = AbstractC4814i.m7980m(m7970c);
        if (i8 <= 0) {
            return m7980m;
        }
        c5511a.m9129U();
        throw new C4588e("Did not find balanced marker at '" + m7980m + "'");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f22220m.close();
    }

    /* renamed from: e */
    public final String m9097e() {
        char m9117A;
        C5511a c5511a = this.f22220m;
        if (c5511a.m9118B()) {
            throw new IllegalArgumentException("CSS identifier expected, but end of input found");
        }
        c5511a.m9132c();
        int i8 = c5511a.f22248p;
        int i9 = c5511a.f22249q;
        char[] cArr = c5511a.f22247o;
        int i10 = i8;
        while (i10 < i9 && m9093l(cArr[i10])) {
            i10++;
        }
        c5511a.f22248p = i10;
        String m9116e = i10 > i8 ? C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i8, i10 - i8) : "";
        char m9117A2 = c5511a.m9117A();
        if (m9117A2 != '\\' && m9117A2 != 0) {
            return m9116e;
        }
        StringBuilder m7970c = AbstractC4814i.m7970c();
        if (!m9116e.isEmpty()) {
            m7970c.append(m9116e);
        }
        while (!c5511a.m9118B()) {
            char m9117A3 = c5511a.m9117A();
            if (!m9093l(m9117A3)) {
                if (m9117A3 != 0) {
                    if (m9117A3 != '\\') {
                        break;
                    }
                    m9095b();
                    if (!c5511a.m9118B() && ((m9117A = c5511a.m9117A()) == '\n' || m9117A == '\r' || m9117A == '\f')) {
                        c5511a.m9130V();
                        break;
                    }
                    if (c5511a.m9118B()) {
                        m7970c.append((char) 65533);
                    } else {
                        char m9133i = c5511a.m9133i();
                        if (AbstractC4814i.m7976i(m9133i)) {
                            c5511a.m9130V();
                            c5511a.m9132c();
                            int i11 = c5511a.f22248p;
                            int i12 = c5511a.f22249q;
                            char[] cArr2 = c5511a.f22247o;
                            int i13 = i11;
                            while (i13 < i12 && i13 - i11 < 6 && AbstractC4814i.m7976i(cArr2[i13])) {
                                i13++;
                            }
                            c5511a.f22248p = i13;
                            String m9116e2 = i13 > i11 ? C5511a.m9116e(c5511a.f22247o, c5511a.f22245m, i11, i13 - i11) : "";
                            try {
                                int parseInt = Integer.parseInt(m9116e2, 16);
                                if (parseInt == 0 || !Character.isValidCodePoint(parseInt) || Character.isSurrogate((char) parseInt)) {
                                    m7970c.append((char) 65533);
                                } else {
                                    m7970c.appendCodePoint(parseInt);
                                }
                                if (!c5511a.m9118B()) {
                                    char m9117A4 = c5511a.m9117A();
                                    if (m9117A4 == '\r') {
                                        m9095b();
                                        if (!c5511a.m9118B() && c5511a.m9117A() == '\n') {
                                            m9095b();
                                        }
                                    } else if (m9117A4 == ' ' || m9117A4 == '\t' || m9117A4 == '\n' || m9117A4 == '\r' || m9117A4 == '\f') {
                                        m9095b();
                                    }
                                }
                            } catch (NumberFormatException e3) {
                                throw new IllegalArgumentException("Invalid escape sequence: ".concat(m9116e2), e3);
                            }
                        } else {
                            m7970c.append(m9133i);
                        }
                    }
                } else {
                    m9095b();
                    m7970c.append((char) 65533);
                }
            } else {
                m7970c.append(c5511a.m9133i());
            }
        }
        return AbstractC4814i.m7980m(m7970c);
    }

    /* renamed from: i */
    public final boolean m9098i() {
        boolean z8 = false;
        while (AbstractC4814i.m7977j(this.f22220m.m9117A())) {
            m9095b();
            z8 = true;
        }
        return z8;
    }

    /* renamed from: m */
    public final boolean m9099m(char c6) {
        C5511a c5511a = this.f22220m;
        if (!c5511a.m9122J(c6)) {
            return false;
        }
        c5511a.m9133i();
        return true;
    }

    public final String toString() {
        return this.f22220m.toString();
    }
}
