package p304j$.time.format;

import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.temporal.EnumC8476a;

/* renamed from: j$.time.format.h */
/* loaded from: classes2.dex */
public final class C8443h implements InterfaceC8440e {

    /* renamed from: a */
    public final /* synthetic */ int f36207a;

    /* renamed from: b */
    public final Object f36208b;

    public /* synthetic */ C8443h(Object obj, int i8) {
        this.f36207a = i8;
        this.f36208b = obj;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        switch (this.f36207a) {
            case 0:
                Long m14337a = c8461z.m14337a(EnumC8476a.OFFSET_SECONDS);
                if (m14337a != null) {
                    sb.append("GMT");
                    int m14028N = AbstractC8385a.m14028N(m14337a.longValue());
                    if (m14028N != 0) {
                        int abs = Math.abs((m14028N / 3600) % 100);
                        int abs2 = Math.abs((m14028N / 60) % 60);
                        int abs3 = Math.abs(m14028N % 60);
                        sb.append(m14028N < 0 ? "-" : "+");
                        if (((TextStyle) this.f36208b) == TextStyle.FULL) {
                            m14293a(sb, abs);
                            sb.append(':');
                            m14293a(sb, abs2);
                            if (abs3 != 0) {
                                sb.append(':');
                                m14293a(sb, abs3);
                                break;
                            }
                        } else {
                            if (abs >= 10) {
                                sb.append((char) ((abs / 10) + 48));
                            }
                            sb.append((char) ((abs % 10) + 48));
                            if (abs2 != 0 || abs3 != 0) {
                                sb.append(':');
                                m14293a(sb, abs2);
                                if (abs3 != 0) {
                                    sb.append(':');
                                    m14293a(sb, abs3);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            default:
                sb.append((String) this.f36208b);
                break;
        }
        return true;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        int i9;
        int m14294b;
        int i10;
        int i11;
        int i12;
        int i13;
        switch (this.f36207a) {
            case 0:
                int length = charSequence.length();
                if (c8458w.m14336h(charSequence, i8, "GMT", 0, 3)) {
                    int i14 = i8 + 3;
                    if (i14 == length) {
                        return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, 0L, i8, i14);
                    }
                    char charAt = charSequence.charAt(i14);
                    if (charAt == '+') {
                        i9 = 1;
                    } else {
                        if (charAt != '-') {
                            return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, 0L, i8, i14);
                        }
                        i9 = -1;
                    }
                    int i15 = i8 + 4;
                    int i16 = 0;
                    if (((TextStyle) this.f36208b) == TextStyle.FULL) {
                        int i17 = i8 + 5;
                        int m14294b2 = m14294b(charSequence, i15);
                        int i18 = i8 + 6;
                        int m14294b3 = m14294b(charSequence, i17);
                        if (m14294b2 >= 0 && m14294b3 >= 0) {
                            int i19 = i8 + 7;
                            if (charSequence.charAt(i18) == ':') {
                                m14294b = (m14294b2 * 10) + m14294b3;
                                int m14294b4 = m14294b(charSequence, i19);
                                i13 = i8 + 9;
                                int m14294b5 = m14294b(charSequence, i8 + 8);
                                if (m14294b4 >= 0 && m14294b5 >= 0) {
                                    i12 = (m14294b4 * 10) + m14294b5;
                                    int i20 = i8 + 11;
                                    if (i20 < length && charSequence.charAt(i13) == ':') {
                                        int m14294b6 = m14294b(charSequence, i8 + 10);
                                        int m14294b7 = m14294b(charSequence, i20);
                                        if (m14294b6 >= 0 && m14294b7 >= 0) {
                                            i16 = (m14294b6 * 10) + m14294b7;
                                            i13 = i8 + 12;
                                        }
                                    }
                                    i11 = i16;
                                    i10 = i13;
                                    i16 = i12;
                                }
                            }
                        }
                    } else {
                        int i21 = i8 + 5;
                        m14294b = m14294b(charSequence, i15);
                        if (m14294b >= 0) {
                            if (i21 < length) {
                                int m14294b8 = m14294b(charSequence, i21);
                                if (m14294b8 >= 0) {
                                    m14294b = (m14294b * 10) + m14294b8;
                                    i21 = i8 + 6;
                                }
                                int i22 = i21 + 2;
                                if (i22 < length && charSequence.charAt(i21) == ':' && i22 < length && charSequence.charAt(i21) == ':') {
                                    int m14294b9 = m14294b(charSequence, i21 + 1);
                                    int m14294b10 = m14294b(charSequence, i22);
                                    if (m14294b9 >= 0 && m14294b10 >= 0) {
                                        i12 = (m14294b9 * 10) + m14294b10;
                                        int i23 = i21 + 3;
                                        int i24 = i21 + 5;
                                        if (i24 < length && charSequence.charAt(i23) == ':') {
                                            int m14294b11 = m14294b(charSequence, i21 + 4);
                                            int m14294b12 = m14294b(charSequence, i24);
                                            if (m14294b11 >= 0 && m14294b12 >= 0) {
                                                i16 = (m14294b11 * 10) + m14294b12;
                                                i13 = i21 + 6;
                                                i11 = i16;
                                                i10 = i13;
                                                i16 = i12;
                                            }
                                        }
                                        i10 = i23;
                                        i16 = i12;
                                        i11 = 0;
                                    }
                                }
                            }
                            i10 = i21;
                            i11 = 0;
                        }
                    }
                    return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, ((i16 * 60) + (m14294b * 3600) + i11) * i9, i8, i10);
                }
                return ~i8;
            default:
                if (i8 > charSequence.length() || i8 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                String str = (String) this.f36208b;
                return !c8458w.m14336h(charSequence, i8, str, 0, str.length()) ? ~i8 : str.length() + i8;
        }
    }

    public final String toString() {
        switch (this.f36207a) {
            case 0:
                return "LocalizedOffset(" + ((TextStyle) this.f36208b) + ")";
            default:
                return "'" + ((String) this.f36208b).replace("'", "''") + "'";
        }
    }

    /* renamed from: a */
    public static void m14293a(StringBuilder sb, int i8) {
        sb.append((char) ((i8 / 10) + 48));
        sb.append((char) ((i8 % 10) + 48));
    }

    /* renamed from: b */
    public static int m14294b(CharSequence charSequence, int i8) {
        char charAt = charSequence.charAt(i8);
        if (charAt < '0' || charAt > '9') {
            return -1;
        }
        return charAt - '0';
    }
}
