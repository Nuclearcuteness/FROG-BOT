package p431x7;

import p008B.AbstractC0203L;
import p035E.C0698o0;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: x7.a */
/* loaded from: classes.dex */
public abstract class AbstractC11912a {

    /* renamed from: a */
    public int f50355a;

    /* renamed from: b */
    public final C0698o0 f50356b;

    /* renamed from: c */
    public String f50357c;

    /* renamed from: d */
    public final StringBuilder f50358d;

    public AbstractC11912a() {
        C0698o0 c0698o0 = new C0698o0(5, (byte) 0);
        c0698o0.f2458o = new Object[8];
        int[] iArr = new int[8];
        for (int i8 = 0; i8 < 8; i8++) {
            iArr[i8] = -1;
        }
        c0698o0.f2459p = iArr;
        c0698o0.f2457n = -1;
        this.f50356b = c0698o0;
        this.f50358d = new StringBuilder();
    }

    /* renamed from: r */
    public static /* synthetic */ void m19094r(AbstractC11912a abstractC11912a, String str, int i8, String str2, int i9) {
        if ((i9 & 2) != 0) {
            i8 = abstractC11912a.f50355a;
        }
        if ((i9 & 4) != 0) {
            str2 = "";
        }
        abstractC11912a.m19109q(str, i8, str2);
        throw null;
    }

    /* renamed from: v */
    public static boolean m19095v(char c6) {
        return (c6 == ',' || c6 == ':' || c6 == ']' || c6 == '}') ? false : true;
    }

    /* renamed from: A */
    public abstract int mo19078A();

    /* renamed from: B */
    public String mo19079B(int i8, int i9) {
        return mo19087u().subSequence(i8, i9).toString();
    }

    /* renamed from: C */
    public final boolean m19096C() {
        int mo19078A = mo19078A();
        CharSequence mo19087u = mo19087u();
        if (mo19078A >= mo19087u.length() || mo19078A == -1 || mo19087u.charAt(mo19078A) != ',') {
            return false;
        }
        this.f50355a++;
        return true;
    }

    /* renamed from: D */
    public final boolean m19097D(boolean z8) {
        int mo19089z = mo19089z(mo19078A());
        int length = mo19087u().length() - mo19089z;
        if (length >= 4 && mo19089z != -1) {
            int i8 = 0;
            while (true) {
                if (i8 < 4) {
                    if ("null".charAt(i8) != mo19087u().charAt(mo19089z + i8)) {
                        break;
                    }
                    i8++;
                } else if (length <= 4 || AbstractC11931t.m19154g(mo19087u().charAt(mo19089z + 4)) != 0) {
                    if (!z8) {
                        return true;
                    }
                    this.f50355a = mo19089z + 4;
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: E */
    public final void m19098E(char c6) {
        int i8 = this.f50355a;
        if (i8 > 0 && c6 == '\"') {
            try {
                this.f50355a = i8 - 1;
                String m19105l = m19105l();
                this.f50355a = i8;
                if (AbstractC5444k.m9023c(m19105l, "null")) {
                    m19109q("Expected string literal but 'null' literal was found", this.f50355a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f50355a = i8;
                throw th;
            }
        }
        m19110s(AbstractC11931t.m19154g(c6), true);
        throw null;
    }

    /* renamed from: a */
    public final int m19099a(CharSequence charSequence, int i8) {
        int i9 = i8 + 4;
        if (i9 < charSequence.length()) {
            this.f50358d.append((char) (m19111t(charSequence, i8 + 3) + (m19111t(charSequence, i8) << 12) + (m19111t(charSequence, i8 + 1) << 8) + (m19111t(charSequence, i8 + 2) << 4)));
            return i9;
        }
        this.f50355a = i8;
        mo19086o();
        if (this.f50355a + 4 < charSequence.length()) {
            return m19099a(charSequence, this.f50355a);
        }
        m19094r(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* renamed from: b */
    public void mo19081b(int i8, int i9) {
        this.f50358d.append(mo19087u(), i8, i9);
    }

    /* renamed from: c */
    public abstract boolean mo19082c();

    /* renamed from: d */
    public final void m19100d(int i8, String str) {
        if (mo19087u().length() - i8 < str.length()) {
            m19094r(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i9 = 0; i9 < length; i9++) {
            if (str.charAt(i9) != (mo19087u().charAt(i8 + i9) | ' ')) {
                m19094r(this, "Expected valid boolean literal prefix, but had '" + m19105l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f50355a = str.length() + i8;
    }

    /* renamed from: e */
    public abstract String mo19083e();

    /* renamed from: f */
    public abstract byte mo19084f();

    /* renamed from: g */
    public final byte m19101g(byte b8) {
        byte mo19084f = mo19084f();
        if (mo19084f == b8) {
            return mo19084f;
        }
        m19110s(b8, true);
        throw null;
    }

    /* renamed from: h */
    public abstract void mo19085h(char c6);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b7, code lost:
    
        m19094r(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01bd, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x017e, code lost:
    
        if (r20 != true) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0180, code lost:
    
        r5 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01c3, code lost:
    
        throw new p041E6.C0907f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01c4, code lost:
    
        if (r13 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01c6, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01cb, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ce, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01cf, code lost:
    
        m19094r(r22, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d5, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01d6, code lost:
    
        m19094r(r22, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0139, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0113, code lost:
    
        r12 = r6;
        m19094r(r22, "Unexpected symbol '" + r8 + "' in numeric literal", 0, r12, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012c, code lost:
    
        throw r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012d, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0135, code lost:
    
        if (r11 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0137, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013a, code lost:
    
        if (r1 == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013c, code lost:
    
        if (r13 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:
    
        if (r1 == (r11 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0148, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014a, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0156, code lost:
    
        if (mo19087u().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0158, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015b, code lost:
    
        m19094r(r22, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0163, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0164, code lost:
    
        m19094r(r22, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x016a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016b, code lost:
    
        r22.f50355a = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016d, code lost:
    
        if (r21 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016f, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0172, code lost:
    
        if (r20 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0174, code lost:
    
        r5 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0185, code lost:
    
        r1 = r1 * r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x018b, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0191, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0199, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x019b, code lost:
    
        r14 = (long) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x019d, code lost:
    
        m19094r(r22, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b6, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v12, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m19102i() {
        boolean z8;
        boolean z9;
        boolean z10;
        int mo19089z = mo19089z(mo19078A());
        ?? r62 = 0;
        if (mo19089z < mo19087u().length() && mo19089z != -1) {
            if (mo19087u().charAt(mo19089z) == '\"') {
                mo19089z++;
                if (mo19089z == mo19087u().length()) {
                    m19094r(this, "EOF", 0, null, 6);
                    throw null;
                }
                z8 = true;
            } else {
                z8 = false;
            }
            int i8 = mo19089z;
            boolean z11 = false;
            long j8 = 0;
            boolean z12 = false;
            boolean z13 = false;
            long j9 = 0;
            while (true) {
                if (i8 == mo19087u().length()) {
                    z9 = z8;
                    z10 = z12;
                    break;
                }
                char charAt = mo19087u().charAt(i8);
                if ((charAt != 'e' && charAt != 'E') || z12) {
                    z9 = z8;
                    if (charAt == '-' && z12) {
                        if (i8 == mo19089z) {
                            m19094r(this, "Unexpected symbol '-' in numeric literal", 0, r62, 6);
                            throw r62;
                        }
                        i8++;
                        z8 = z9;
                        z11 = false;
                        r62 = r62;
                    } else if (charAt != '+' || !z12) {
                        z10 = z12;
                        if (charAt != '-') {
                            if (AbstractC11931t.m19154g(charAt) != 0) {
                                break;
                            }
                            i8++;
                            int i9 = charAt - '0';
                            if (i9 < 0 || i9 >= 10) {
                                break;
                            }
                            if (z10) {
                                j8 = (j8 * 10) + i9;
                                z8 = z9;
                                z12 = z10;
                                r62 = r62;
                            } else {
                                boolean z14 = z11;
                                j9 = (j9 * 10) - i9;
                                if (j9 > 0) {
                                    m19094r(this, "Numeric value overflow", 0, null, 6);
                                    throw null;
                                }
                                z8 = z9;
                                z11 = z14;
                                z12 = z10;
                                r62 = 0;
                            }
                        } else {
                            if (i8 != mo19089z) {
                                m19094r(this, "Unexpected symbol '-' in numeric literal", 0, r62, 6);
                                throw r62;
                            }
                            i8++;
                            z8 = z9;
                            z12 = z10;
                            z13 = true;
                        }
                    } else {
                        if (i8 == mo19089z) {
                            m19094r(this, "Unexpected symbol '+' in numeric literal", 0, r62, 6);
                            throw r62;
                        }
                        i8++;
                        z8 = z9;
                        z11 = true;
                        r62 = r62;
                    }
                } else {
                    if (i8 == mo19089z) {
                        m19094r(this, "Unexpected symbol " + charAt + " in numeric literal", 0, r62, 6);
                        throw r62;
                    }
                    i8++;
                    z11 = true;
                    z12 = true;
                }
            }
        } else {
            m19094r(this, "EOF", 0, null, 6);
            throw null;
        }
    }

    /* renamed from: j */
    public final String m19103j() {
        String str = this.f50357c;
        if (str == null) {
            return mo19083e();
        }
        AbstractC5444k.m9025e(str);
        this.f50357c = null;
        return str;
    }

    /* renamed from: k */
    public final String m19104k(CharSequence charSequence, int i8, int i9) {
        AbstractC5444k.m9028h(charSequence, "source");
        char charAt = charSequence.charAt(i9);
        boolean z8 = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                mo19081b(i8, i9);
                int mo19089z = mo19089z(i9 + 1);
                if (mo19089z == -1) {
                    m19094r(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int i10 = mo19089z + 1;
                char charAt2 = mo19087u().charAt(mo19089z);
                if (charAt2 == 'u') {
                    i10 = m19099a(mo19087u(), i10);
                } else {
                    char c6 = charAt2 < 'u' ? C11920i.f50375a[charAt2] : (char) 0;
                    if (c6 == 0) {
                        m19094r(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    this.f50358d.append(c6);
                }
                i8 = mo19089z(i10);
                if (i8 == -1) {
                    m19094r(this, "Unexpected EOF", i8, null, 4);
                    throw null;
                }
            } else {
                i9++;
                if (i9 >= charSequence.length()) {
                    mo19081b(i8, i9);
                    i8 = mo19089z(i9);
                    if (i8 == -1) {
                        m19094r(this, "Unexpected EOF", i8, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                    charAt = charSequence.charAt(i9);
                }
            }
            i9 = i8;
            z8 = true;
            charAt = charSequence.charAt(i9);
        }
        String mo19079B = !z8 ? mo19079B(i8, i9) : m19107n(i8, i9);
        this.f50355a = i9 + 1;
        return mo19079B;
    }

    /* renamed from: l */
    public final String m19105l() {
        String str = this.f50357c;
        if (str != null) {
            AbstractC5444k.m9025e(str);
            this.f50357c = null;
            return str;
        }
        int mo19078A = mo19078A();
        if (mo19078A >= mo19087u().length() || mo19078A == -1) {
            m19094r(this, "EOF", mo19078A, null, 4);
            throw null;
        }
        byte m19154g = AbstractC11931t.m19154g(mo19087u().charAt(mo19078A));
        if (m19154g == 1) {
            return m19103j();
        }
        if (m19154g != 0) {
            m19094r(this, "Expected beginning of the string, but got " + mo19087u().charAt(mo19078A), 0, null, 6);
            throw null;
        }
        boolean z8 = false;
        while (AbstractC11931t.m19154g(mo19087u().charAt(mo19078A)) == 0) {
            mo19078A++;
            if (mo19078A >= mo19087u().length()) {
                mo19081b(this.f50355a, mo19078A);
                int mo19089z = mo19089z(mo19078A);
                if (mo19089z == -1) {
                    this.f50355a = mo19078A;
                    return m19107n(0, 0);
                }
                mo19078A = mo19089z;
                z8 = true;
            }
        }
        String mo19079B = !z8 ? mo19079B(this.f50355a, mo19078A) : m19107n(this.f50355a, mo19078A);
        this.f50355a = mo19078A;
        return mo19079B;
    }

    /* renamed from: m */
    public final String m19106m() {
        String m19105l = m19105l();
        if (!AbstractC5444k.m9023c(m19105l, "null") || mo19087u().charAt(this.f50355a - 1) == '\"') {
            return m19105l;
        }
        m19094r(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
        throw null;
    }

    /* renamed from: n */
    public final String m19107n(int i8, int i9) {
        mo19081b(i8, i9);
        StringBuilder sb = this.f50358d;
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        sb.setLength(0);
        return sb2;
    }

    /* renamed from: p */
    public final void m19108p() {
        if (mo19084f() == 10) {
            return;
        }
        m19094r(this, "Expected EOF after parsing, but had " + mo19087u().charAt(this.f50355a - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* renamed from: q */
    public final void m19109q(String str, int i8, String str2) {
        AbstractC5444k.m9028h(str, "message");
        AbstractC5444k.m9028h(str2, "hint");
        String concat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder m518s = AbstractC0203L.m518s(str, " at path: ");
        m518s.append(this.f50356b.m1563g());
        m518s.append(concat);
        throw AbstractC11931t.m19151d(m518s.toString(), mo19087u(), i8);
    }

    /* renamed from: s */
    public final void m19110s(byte b8, boolean z8) {
        String m19167t = AbstractC11931t.m19167t(b8);
        int i8 = z8 ? this.f50355a - 1 : this.f50355a;
        m19094r(this, AbstractC5147m.m8445p("Expected ", m19167t, ", but had '", (this.f50355a == mo19087u().length() || i8 < 0) ? "EOF" : String.valueOf(mo19087u().charAt(i8)), "' instead"), i8, null, 4);
        throw null;
    }

    /* renamed from: t */
    public final int m19111t(CharSequence charSequence, int i8) {
        char charAt = charSequence.charAt(i8);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        m19094r(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonReader(source='");
        sb.append((Object) mo19087u());
        sb.append("', currentPosition=");
        return AbstractC5147m.m8446q(sb, this.f50355a, ')');
    }

    /* renamed from: u */
    public abstract CharSequence mo19087u();

    /* renamed from: w */
    public abstract String mo19088w(String str, boolean z8);

    /* renamed from: x */
    public byte m19112x() {
        CharSequence mo19087u = mo19087u();
        int i8 = this.f50355a;
        while (true) {
            int mo19089z = mo19089z(i8);
            if (mo19089z == -1) {
                this.f50355a = mo19089z;
                return (byte) 10;
            }
            char charAt = mo19087u.charAt(mo19089z);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.f50355a = mo19089z;
                return AbstractC11931t.m19154g(charAt);
            }
            i8 = mo19089z + 1;
        }
    }

    /* renamed from: y */
    public final String m19113y(boolean z8) {
        String m19103j;
        byte m19112x = m19112x();
        if (z8) {
            if (m19112x != 1 && m19112x != 0) {
                return null;
            }
            m19103j = m19105l();
        } else {
            if (m19112x != 1) {
                return null;
            }
            m19103j = m19103j();
        }
        this.f50357c = m19103j;
        return m19103j;
    }

    /* renamed from: z */
    public abstract int mo19089z(int i8);

    /* renamed from: o */
    public void mo19086o() {
    }
}
