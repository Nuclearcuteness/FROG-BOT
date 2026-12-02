package p391s6;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import p026D.C0482E;
import p041E6.C0899A;
import p091K4.C2343Z6;
import p112N.C3139m;
import p191W2.C5228g;
import p196W7.C5466D;

/* renamed from: s6.g */
/* loaded from: classes3.dex */
public final class C10896g implements Serializable {

    /* renamed from: m */
    public final String f46325m;

    /* renamed from: n */
    public final transient C10897h f46326n;

    public C10896g(String str, C10897h c10897h) {
        this.f46325m = str;
        this.f46326n = c10897h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x017b, code lost:
    
        throw new p041E6.C0899A("invalid or unsupported Perl syntax", r15.m4483b(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ee, code lost:
    
        throw new p041E6.C0899A("invalid named capture", r3.substring(0, r5 + 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x029f, code lost:
    
        throw new p041E6.C0899A("invalid repeat count", r15.m4483b(r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x026b, code lost:
    
        if (r2 == (-1)) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x048a, code lost:
    
        r15.f8442c = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0495, code lost:
    
        throw new p041E6.C0899A("invalid character class range", r15.m4489h());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0533  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10896g m17594a(String str) {
        int i8;
        C10898i c10898i;
        int i9;
        short s7;
        int i10;
        short s8;
        int i11;
        char c6;
        boolean z8;
        int i12;
        int i13;
        String m4489h;
        int i14;
        int i15;
        int m17576m;
        int i16 = 2;
        int i17 = 1;
        C10895f c10895f = new C10895f(str, 212);
        int i18 = c10895f.f46320b;
        int i19 = i18 & 2;
        String str2 = c10895f.f46319a;
        if (i19 != 0) {
            c10898i = new C10898i(3);
            c10898i.f46337b = i18;
            int length = str2.length();
            int[] iArr = new int[str2.codePointCount(0, length)];
            int i20 = 0;
            int i21 = 0;
            while (i20 < length) {
                int codePointAt = str2.codePointAt(i20);
                iArr[i21] = codePointAt;
                i20 = Character.charCount(codePointAt) + i20;
                i21++;
            }
            c10898i.f46339d = iArr;
            i8 = 11;
        } else {
            C2343Z6 c2343z6 = new C2343Z6(str2);
            int i22 = -1;
            int i23 = -1;
            short s9 = -1;
            while (true) {
                boolean m4486e = c2343z6.m4486e();
                HashMap hashMap = c10895f.f46324f;
                C5466D c5466d = c10895f.f46321c;
                if (m4486e) {
                    int m4487f = c2343z6.m4487f();
                    if (m4487f == 36) {
                        i9 = i23;
                        s7 = s9;
                        if ((c10895f.f46320b & 16) != 0) {
                            c10895f.m17584j(10).f46337b |= 256;
                        } else {
                            c10895f.m17584j(8);
                        }
                        c2343z6.m4490i(1);
                    } else if (m4487f != 46) {
                        if (m4487f != 63) {
                            if (m4487f == 94) {
                                if ((c10895f.f46320b & 16) != 0) {
                                    c10895f.m17584j(9);
                                } else {
                                    c10895f.m17584j(7);
                                }
                                c2343z6.m4490i(1);
                                i9 = i23;
                                s7 = s9;
                            } else if (m4487f == 91) {
                                int i24 = c2343z6.f8442c;
                                c2343z6.m4490i(1);
                                C10898i m17583i = c10895f.m17583i(4);
                                m17583i.f46337b = c10895f.f46320b;
                                C0482E c0482e = new C0482E(10, (byte) 0);
                                if (c2343z6.m4486e() && c2343z6.m4484c('^')) {
                                    c2343z6.m4490i(1);
                                    if ((c10895f.f46320b & 4) == 0) {
                                        c0482e.m1244n(10, 10);
                                    }
                                    c6 = 65535;
                                    z8 = true;
                                    while (true) {
                                        if (c2343z6.m4486e() || c2343z6.m4487f() != 93 || z8) {
                                            if (c2343z6.m4486e() && c2343z6.m4484c('-') && (c10895f.f46320b & 64) == 0 && !z8) {
                                                m4489h = c2343z6.m4489h();
                                                if (!m4489h.equals("-") || !m4489h.startsWith("-]")) {
                                                }
                                            }
                                            i12 = c2343z6.f8442c;
                                            if (c2343z6.m4485d("[:")) {
                                                String m4489h2 = c2343z6.m4489h();
                                                int indexOf = m4489h2.indexOf(":]");
                                                if (indexOf < 0) {
                                                    c2343z6.f8442c = i12;
                                                } else {
                                                    String substring = m4489h2.substring(0, indexOf + 2);
                                                    c2343z6.f8442c = substring.length() + c2343z6.f8442c;
                                                    C10890a c10890a = (C10890a) C10890a.f46296d.get(substring);
                                                    if (c10890a == null) {
                                                        throw new C0899A("invalid character class range", substring);
                                                    }
                                                    c0482e.m1243m(c10890a, (c10895f.f46320b & 1) != 0);
                                                    z8 = false;
                                                }
                                            }
                                            if (!c10895f.m17586o(c2343z6, c0482e) && !c10895f.m17585n(c2343z6, c0482e)) {
                                                c2343z6.f8442c = i12;
                                                int m17574k = C10895f.m17574k(c2343z6, i24);
                                                if (!c2343z6.m4486e() && c2343z6.m4484c('-')) {
                                                    c2343z6.m4490i(1);
                                                    if (c2343z6.m4486e() && c2343z6.m4484c(']')) {
                                                        c2343z6.m4490i(-1);
                                                    } else {
                                                        i13 = C10895f.m17574k(c2343z6, i24);
                                                        if (i13 < m17574k) {
                                                            throw new C0899A("invalid character class range", c2343z6.m4483b(i12));
                                                        }
                                                        if ((c10895f.f46320b & 1) == 0) {
                                                            c0482e.m1244n(m17574k, i13);
                                                        } else {
                                                            c0482e.m1240j(m17574k, i13);
                                                        }
                                                        z8 = false;
                                                    }
                                                }
                                                i13 = m17574k;
                                                if ((c10895f.f46320b & 1) == 0) {
                                                }
                                                z8 = false;
                                            }
                                            z8 = false;
                                        } else {
                                            int i25 = 1;
                                            c2343z6.m4490i(1);
                                            c0482e.m1246p();
                                            if (c6 < 0) {
                                                int i26 = 0;
                                                int i27 = 0;
                                                int i28 = 0;
                                                while (i26 < c0482e.f1710n) {
                                                    int[] iArr2 = (int[]) c0482e.f1711o;
                                                    int i29 = iArr2[i26];
                                                    int i30 = iArr2[i26 + 1];
                                                    int i31 = i29 - i25;
                                                    if (i28 <= i31) {
                                                        iArr2[i27] = i28;
                                                        iArr2[i27 + 1] = i31;
                                                        i27 += 2;
                                                    }
                                                    i28 = i30 + 1;
                                                    i26 += 2;
                                                    i25 = 1;
                                                }
                                                c0482e.f1710n = i27;
                                                if (i28 <= 1114111) {
                                                    int i32 = i27 + 2;
                                                    int[] iArr3 = (int[]) c0482e.f1711o;
                                                    if (iArr3.length < i32) {
                                                        int i33 = i27 * 2;
                                                        if (i32 < i33) {
                                                            i32 = i33;
                                                        }
                                                        int[] iArr4 = new int[i32];
                                                        System.arraycopy(iArr3, 0, iArr4, 0, i27);
                                                        c0482e.f1711o = iArr4;
                                                    }
                                                    int[] iArr5 = (int[]) c0482e.f1711o;
                                                    int i34 = c0482e.f1710n;
                                                    int i35 = i34 + 1;
                                                    c0482e.f1710n = i35;
                                                    iArr5[i34] = i28;
                                                    c0482e.f1710n = i34 + 2;
                                                    iArr5[i35] = 1114111;
                                                }
                                            }
                                            m17583i.f46339d = c0482e.m1233N();
                                            c10895f.m17589r(m17583i);
                                            i9 = i23;
                                            s7 = s9;
                                        }
                                    }
                                }
                                c6 = 1;
                                z8 = true;
                                while (true) {
                                    if (c2343z6.m4486e()) {
                                    }
                                    if (c2343z6.m4486e()) {
                                        m4489h = c2343z6.m4489h();
                                        if (!m4489h.equals("-")) {
                                        }
                                    }
                                    i12 = c2343z6.f8442c;
                                    if (c2343z6.m4485d("[:")) {
                                    }
                                    if (!c10895f.m17586o(c2343z6, c0482e)) {
                                        c2343z6.f8442c = i12;
                                        int m17574k2 = C10895f.m17574k(c2343z6, i24);
                                        if (!c2343z6.m4486e()) {
                                        }
                                        i13 = m17574k2;
                                        if ((c10895f.f46320b & 1) == 0) {
                                        }
                                        z8 = false;
                                    }
                                    z8 = false;
                                }
                            } else if (m4487f == 92) {
                                int i36 = c2343z6.f8442c;
                                c2343z6.m4490i(1);
                                if ((c10895f.f46320b & 64) != 0 && c2343z6.m4486e()) {
                                    int m4488g = c2343z6.m4488g();
                                    if (m4488g == 81) {
                                        String m4489h3 = c2343z6.m4489h();
                                        int indexOf2 = m4489h3.indexOf("\\E");
                                        if (indexOf2 >= 0) {
                                            m4489h3 = m4489h3.substring(0, indexOf2);
                                        }
                                        c2343z6.f8442c = m4489h3.length() + c2343z6.f8442c + i16;
                                        int i37 = 0;
                                        while (i37 < m4489h3.length()) {
                                            int codePointAt2 = m4489h3.codePointAt(i37);
                                            c10895f.m17581f(codePointAt2);
                                            i37 += Character.charCount(codePointAt2);
                                        }
                                    } else if (m4488g == 98) {
                                        c10895f.m17584j(11);
                                    } else if (m4488g != 122) {
                                        switch (m4488g) {
                                            case 65:
                                                c10895f.m17584j(9);
                                                break;
                                            case 66:
                                                c10895f.m17584j(12);
                                                break;
                                            case 67:
                                                throw new C0899A("invalid escape sequence", "\\C");
                                            default:
                                                c2343z6.f8442c = i36;
                                                break;
                                        }
                                    } else {
                                        c10895f.m17584j(10);
                                    }
                                    i9 = i23;
                                    s7 = s9;
                                }
                                C10898i m17583i2 = c10895f.m17583i(4);
                                m17583i2.f46337b = c10895f.f46320b;
                                if (c2343z6.m4485d("\\p") || c2343z6.m4485d("\\P")) {
                                    i14 = 10;
                                    C0482E c0482e2 = new C0482E(10, (byte) 0);
                                    if (c10895f.m17586o(c2343z6, c0482e2)) {
                                        m17583i2.f46339d = c0482e2.m1233N();
                                        c10895f.m17589r(m17583i2);
                                        i9 = i23;
                                        s7 = s9;
                                    }
                                } else {
                                    i14 = 10;
                                }
                                C0482E c0482e3 = new C0482E(i14, (byte) 0);
                                if (c10895f.m17585n(c2343z6, c0482e3)) {
                                    m17583i2.f46339d = c0482e3.m1233N();
                                    c10895f.m17589r(m17583i2);
                                } else {
                                    c2343z6.f8442c = i36;
                                    c10895f.m17592u(m17583i2);
                                    c10895f.m17581f(C10895f.m17575l(c2343z6));
                                }
                                i9 = i23;
                                s7 = s9;
                            } else if (m4487f != 123) {
                                if (m4487f != 124) {
                                    switch (m4487f) {
                                        case 40:
                                            if ((c10895f.f46320b & 64) == 0 || !c2343z6.m4485d("(?")) {
                                                C10898i m17584j = c10895f.m17584j(20);
                                                int i38 = c10895f.f46323e + 1;
                                                c10895f.f46323e = i38;
                                                m17584j.f46342g = i38;
                                                c2343z6.m4490i(1);
                                                break;
                                            } else {
                                                int i39 = c2343z6.f8442c;
                                                String m4489h4 = c2343z6.m4489h();
                                                if (!m4489h4.startsWith("(?P<") && !m4489h4.startsWith("(?<")) {
                                                    c2343z6.m4490i(i16);
                                                    int i40 = c10895f.f46320b;
                                                    char c8 = 1;
                                                    boolean z9 = false;
                                                    while (c2343z6.m4486e()) {
                                                        int m4488g2 = c2343z6.m4488g();
                                                        if (m4488g2 != 41) {
                                                            if (m4488g2 == 45) {
                                                                if (c8 < 0) {
                                                                    break;
                                                                } else {
                                                                    i40 = ~i40;
                                                                    c8 = 65535;
                                                                    z9 = false;
                                                                }
                                                            } else if (m4488g2 != 58) {
                                                                if (m4488g2 == 85) {
                                                                    i40 |= 32;
                                                                } else if (m4488g2 == 105) {
                                                                    i40 |= 1;
                                                                } else if (m4488g2 == 109) {
                                                                    i40 &= -17;
                                                                } else if (m4488g2 != 115) {
                                                                    break;
                                                                } else {
                                                                    i40 |= 8;
                                                                }
                                                                z9 = true;
                                                            }
                                                        }
                                                        if (c8 < 0) {
                                                            if (!z9) {
                                                                break;
                                                            } else {
                                                                i40 = ~i40;
                                                            }
                                                        }
                                                        if (m4488g2 == 58) {
                                                            c10895f.m17584j(20);
                                                        }
                                                        c10895f.f46320b = i40;
                                                        break;
                                                    }
                                                    break;
                                                } else {
                                                    int i41 = m4489h4.charAt(i16) == 'P' ? 4 : 3;
                                                    int indexOf3 = m4489h4.indexOf(62, i41);
                                                    if (indexOf3 < 0) {
                                                        throw new C0899A("invalid named capture", m4489h4);
                                                    }
                                                    String substring2 = m4489h4.substring(i41, indexOf3);
                                                    c2343z6.f8442c = substring2.length() + c2343z6.f8442c;
                                                    c2343z6.m4490i(i41 + 1);
                                                    if (!substring2.isEmpty()) {
                                                        for (int i42 = 0; i42 < substring2.length(); i42++) {
                                                            char charAt = substring2.charAt(i42);
                                                            if (charAt != '_' && !AbstractC10900k.m17729e(charAt)) {
                                                                break;
                                                            }
                                                        }
                                                        C10898i m17584j2 = c10895f.m17584j(20);
                                                        int i43 = c10895f.f46323e + 1;
                                                        c10895f.f46323e = i43;
                                                        m17584j2.f46342g = i43;
                                                        if (hashMap.put(substring2, Integer.valueOf(i43)) != null) {
                                                            throw new C0899A("duplicate capture group name", substring2);
                                                        }
                                                        m17584j2.f46343h = substring2;
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            }
                                            break;
                                        case 41:
                                            c10895f.m17580d();
                                            if (c10895f.m17593w()) {
                                                c10895f.m17587p();
                                            }
                                            c10895f.m17578a();
                                            if (c5466d.size() < i16) {
                                                throw new C0899A("regexp/syntax: internal error", "stack underflow");
                                            }
                                            C10898i m17587p = c10895f.m17587p();
                                            C10898i m17587p2 = c10895f.m17587p();
                                            if (m17587p2.f46336a != 20) {
                                                throw new C0899A("missing closing )", str2);
                                            }
                                            c10895f.f46320b = m17587p2.f46337b;
                                            if (m17587p2.f46342g == 0) {
                                                c10895f.m17589r(m17587p);
                                            } else {
                                                m17587p2.f46336a = 13;
                                                C10898i[] c10898iArr = new C10898i[i17];
                                                c10898iArr[0] = m17587p;
                                                m17587p2.f46338c = c10898iArr;
                                                c10895f.m17589r(m17587p2);
                                            }
                                            c2343z6.m4490i(i17);
                                            break;
                                        case 42:
                                        case 43:
                                            break;
                                        default:
                                            c10895f.m17581f(c2343z6.m4488g());
                                            break;
                                    }
                                } else {
                                    c10895f.m17580d();
                                    if (!c10895f.m17593w()) {
                                        c10895f.m17584j(21);
                                    }
                                    c2343z6.m4490i(1);
                                }
                                i9 = i23;
                                s7 = s9;
                            } else {
                                int i44 = c2343z6.f8442c;
                                if (c2343z6.m4486e() && c2343z6.m4484c('{')) {
                                    c2343z6.m4490i(1);
                                    int m17576m2 = C10895f.m17576m(c2343z6);
                                    if (m17576m2 != -1 && c2343z6.m4486e()) {
                                        if (c2343z6.m4484c(',')) {
                                            c2343z6.m4490i(1);
                                            if (c2343z6.m4486e()) {
                                                if (c2343z6.m4484c('}')) {
                                                    m17576m = -1;
                                                } else {
                                                    m17576m = C10895f.m17576m(c2343z6);
                                                }
                                            }
                                        } else {
                                            m17576m = m17576m2;
                                        }
                                        if (c2343z6.m4486e() && c2343z6.m4484c('}')) {
                                            c2343z6.m4490i(1);
                                            if (m17576m2 >= 0 && m17576m2 <= 1000 && m17576m != -2 && m17576m <= 1000 && (m17576m < 0 || m17576m2 <= m17576m)) {
                                                i15 = (m17576m & 65535) | (m17576m2 << 16);
                                                if (i15 < 0) {
                                                    c2343z6.f8442c = i44;
                                                    c10895f.m17581f(c2343z6.m4488g());
                                                    i22 = i44;
                                                } else {
                                                    int i45 = i15 >> 16;
                                                    short s10 = (short) (i15 & 65535);
                                                    c10895f.m17591t(17, i45, s10, i44, c2343z6, i22);
                                                    i23 = i45;
                                                    s9 = s10;
                                                    i22 = i44;
                                                }
                                                i16 = 2;
                                                i17 = 1;
                                            }
                                        }
                                    }
                                    i15 = -1;
                                    if (i15 < 0) {
                                    }
                                    i16 = 2;
                                    i17 = 1;
                                }
                                i15 = -1;
                                if (i15 < 0) {
                                }
                                i16 = 2;
                                i17 = 1;
                            }
                        }
                        int i46 = c2343z6.f8442c;
                        int m4488g3 = c2343z6.m4488g();
                        if (m4488g3 == 42) {
                            i10 = i23;
                            s8 = s9;
                            i11 = 14;
                        } else if (m4488g3 == 43) {
                            i10 = i23;
                            s8 = s9;
                            i11 = 15;
                        } else if (m4488g3 != 63) {
                            i10 = i23;
                            s8 = s9;
                            i11 = 0;
                        } else {
                            i10 = i23;
                            s8 = s9;
                            i11 = 16;
                        }
                        c10895f.m17591t(i11, i10, s8, i46, c2343z6, i22);
                        i23 = i10;
                        s9 = s8;
                        i22 = i46;
                        continue;
                        i16 = 2;
                        i17 = 1;
                    } else {
                        i9 = i23;
                        s7 = s9;
                        if ((c10895f.f46320b & 8) != 0) {
                            c10895f.m17584j(6);
                        } else {
                            c10895f.m17584j(5);
                        }
                        c2343z6.m4490i(1);
                    }
                    i23 = i9;
                    s9 = s7;
                    i22 = -1;
                    i16 = 2;
                    i17 = 1;
                } else {
                    i8 = 11;
                    c10895f.m17580d();
                    if (c10895f.m17593w()) {
                        c10895f.m17587p();
                    }
                    c10895f.m17578a();
                    if (c5466d.size() != 1) {
                        throw new C0899A("missing closing )", str2);
                    }
                    ((C10898i) c5466d.get(0)).f46344i = hashMap;
                    c10898i = (C10898i) c5466d.get(0);
                }
            }
        }
        int m17596b = c10898i.m17596b();
        C10898i m17731g = AbstractC10900k.m17731g(c10898i);
        C10891b c10891b = new C10891b();
        C3139m c3139m = new C3139m(3, (byte) 0);
        c3139m.f11244e = new C10892c[10];
        c3139m.f11241b = 0;
        c3139m.f11243d = 2;
        c10891b.f46301a = c3139m;
        c10891b.m17564f(5);
        C5228g m17561c = c10891b.m17561c(m17731g);
        int i47 = m17561c.f21066b;
        C5228g m17564f = c10891b.m17564f(6);
        C3139m c3139m2 = (C3139m) c10891b.f46301a;
        c3139m2.m5533e(i47, m17564f.f21065a);
        c3139m2.f11242c = m17561c.f21065a;
        C10897h c10897h = new C10897h(str, c3139m2, m17596b, false);
        StringBuilder sb = new StringBuilder();
        int i48 = c3139m2.f11242c;
        C10892c c10892c = ((C10892c[]) c3139m2.f11244e)[i48];
        while (true) {
            int i49 = c10892c.f46302a;
            if (i49 != 7 && i49 != 3) {
                if (8 <= i49 && i49 <= i8 && c10892c.f46305d.length == 1) {
                    while (true) {
                        int i50 = c10892c.f46302a;
                        if (8 <= i50 && i50 <= i8) {
                            int[] iArr6 = c10892c.f46305d;
                            if (iArr6.length == 1 && (c10892c.f46304c & 1) == 0) {
                                sb.appendCodePoint(iArr6[0]);
                                int i51 = c10892c.f46303b;
                                c10892c = ((C10892c[]) c3139m2.f11244e)[i51];
                                while (true) {
                                    int i52 = c10892c.f46302a;
                                    if (i52 == 7 || i52 == 3) {
                                        c10892c = ((C10892c[]) c3139m2.f11244e)[i51];
                                        i51 = c10892c.f46303b;
                                    }
                                }
                            }
                        }
                    }
                }
                String sb2 = sb.toString();
                c10897h.f46332f = sb2;
                try {
                    sb2.getBytes("UTF-8");
                    if (!c10897h.f46332f.isEmpty()) {
                        c10897h.f46333g = c10897h.f46332f.codePointAt(0);
                    }
                    return new C10896g(str, c10897h);
                } catch (UnsupportedEncodingException unused) {
                    throw new IllegalStateException("can't happen");
                }
            }
            c10892c = ((C10892c[]) c3139m2.f11244e)[i48];
            i48 = c10892c.f46303b;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C10896g.class == obj.getClass() && this.f46325m.equals(((C10896g) obj).f46325m);
    }

    public final int hashCode() {
        return this.f46325m.hashCode() * 31;
    }

    public final String toString() {
        return this.f46325m;
    }
}
