package p304j$.time.format;

import org.chromium.net.UrlRequest;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.time.C8388b;
import p304j$.time.temporal.EnumC8476a;
import p304j$.util.Objects;
import p442z0.AbstractC12295c;

/* renamed from: j$.time.format.k */
/* loaded from: classes2.dex */
public final class C8446k implements InterfaceC8440e {

    /* renamed from: d */
    public static final String[] f36217d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* renamed from: e */
    public static final C8446k f36218e = new C8446k("+HH:MM:ss", "Z");

    /* renamed from: f */
    public static final C8446k f36219f = new C8446k("+HH:MM:ss", "0");

    /* renamed from: a */
    public final String f36220a;

    /* renamed from: b */
    public final int f36221b;

    /* renamed from: c */
    public final int f36222c;

    public C8446k(String str, String str2) {
        Objects.m14410a(str, "pattern");
        int i8 = 0;
        while (true) {
            String[] strArr = f36217d;
            if (i8 < 22) {
                if (strArr[i8].equals(str)) {
                    this.f36221b = i8;
                    this.f36222c = i8 % 11;
                    this.f36220a = str2;
                    return;
                }
                i8++;
            } else {
                throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
            }
        }
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        Long m14337a = c8461z.m14337a(EnumC8476a.OFFSET_SECONDS);
        boolean z8 = false;
        if (m14337a == null) {
            return false;
        }
        int m14028N = AbstractC8385a.m14028N(m14337a.longValue());
        String str = this.f36220a;
        if (m14028N == 0) {
            sb.append(str);
            return true;
        }
        int abs = Math.abs((m14028N / 3600) % 100);
        int abs2 = Math.abs((m14028N / 60) % 60);
        int abs3 = Math.abs(m14028N % 60);
        int length = sb.length();
        sb.append(m14028N < 0 ? "-" : "+");
        if (this.f36221b < 11 || abs >= 10) {
            m14298a(false, abs, sb);
        } else {
            sb.append((char) (abs + 48));
        }
        int i8 = this.f36222c;
        if ((i8 >= 3 && i8 <= 8) || ((i8 >= 9 && abs3 > 0) || (i8 >= 1 && abs2 > 0))) {
            m14298a(i8 > 0 && i8 % 2 == 0, abs2, sb);
            abs += abs2;
            if (i8 == 7 || i8 == 8 || (i8 >= 5 && abs3 > 0)) {
                if (i8 > 0 && i8 % 2 == 0) {
                    z8 = true;
                }
                m14298a(z8, abs3, sb);
                abs += abs3;
            }
        }
        if (abs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    /* renamed from: a */
    public static void m14298a(boolean z8, int i8, StringBuilder sb) {
        sb.append(z8 ? ":" : "");
        sb.append((char) ((i8 / 10) + 48));
        sb.append((char) ((i8 % 10) + 48));
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        CharSequence charSequence2;
        int i9;
        int i10;
        int i11;
        int i12;
        int length = charSequence.length();
        int length2 = this.f36220a.length();
        if (length2 == 0) {
            if (i8 == length) {
                return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, 0L, i8, i8);
            }
            charSequence2 = charSequence;
        } else {
            if (i8 == length) {
                return ~i8;
            }
            charSequence2 = charSequence;
            if (c8458w.m14336h(charSequence2, i8, this.f36220a, 0, length2)) {
                return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, 0L, i8, i8 + length2);
            }
        }
        char charAt = charSequence.charAt(i8);
        if (charAt == '+' || charAt == '-') {
            int i13 = charAt == '-' ? -1 : 1;
            int i14 = this.f36222c;
            boolean z8 = i14 > 0 && i14 % 2 == 0;
            int i15 = this.f36221b;
            boolean z9 = i15 < 11;
            int[] iArr = new int[4];
            iArr[0] = i8 + 1;
            if (!c8458w.f36265c) {
                if (z9) {
                    if (z8 || (i15 == 0 && length > (i12 = i8 + 3) && charSequence2.charAt(i12) == ':')) {
                        i15 = 10;
                        z8 = true;
                    } else {
                        i15 = 9;
                    }
                } else if (z8 || (i15 == 11 && length > (i11 = i8 + 3) && (charSequence2.charAt(i8 + 2) == ':' || charSequence2.charAt(i11) == ':'))) {
                    i15 = 21;
                    z8 = true;
                } else {
                    i15 = 20;
                }
            }
            switch (i15) {
                case 0:
                case 11:
                    m14300c(charSequence2, z9, iArr);
                    break;
                case 1:
                case 2:
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                    m14300c(charSequence2, z9, iArr);
                    m14301d(charSequence2, z8, false, iArr);
                    break;
                case 3:
                case 4:
                case AbstractC12295c.f51960e /* 15 */:
                    m14300c(charSequence2, z9, iArr);
                    m14301d(charSequence2, z8, true, iArr);
                    break;
                case 5:
                case 6:
                case 17:
                    m14300c(charSequence2, z9, iArr);
                    m14301d(charSequence2, z8, true, iArr);
                    m14299b(charSequence2, z8, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    m14300c(charSequence2, z9, iArr);
                    m14301d(charSequence2, z8, true, iArr);
                    if (!m14299b(charSequence2, z8, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                        break;
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    m14300c(charSequence2, z9, iArr);
                    if (m14299b(charSequence2, z8, 2, iArr)) {
                        m14299b(charSequence2, z8, 3, iArr);
                        break;
                    }
                    break;
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    m14302e(charSequence2, 1, 4, iArr);
                    break;
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                    m14302e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    m14302e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    m14302e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    m14302e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i16 = iArr[0];
            if (i16 > 0) {
                int i17 = iArr[1];
                if (i17 > 23 || (i9 = iArr[2]) > 59 || (i10 = iArr[3]) > 59) {
                    throw new C8388b("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                }
                return c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, ((i9 * 60) + (i17 * 3600) + i10) * i13, i8, i16);
            }
        }
        return length2 == 0 ? c8458w.m14335g(EnumC8476a.OFFSET_SECONDS, 0L, i8, i8) : ~i8;
    }

    /* renamed from: c */
    public static void m14300c(CharSequence charSequence, boolean z8, int[] iArr) {
        if (z8) {
            if (m14299b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
            return;
        }
        m14302e(charSequence, 1, 2, iArr);
    }

    /* renamed from: d */
    public static void m14301d(CharSequence charSequence, boolean z8, boolean z9, int[] iArr) {
        if (m14299b(charSequence, z8, 2, iArr) || !z9) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    /* renamed from: b */
    public static boolean m14299b(CharSequence charSequence, boolean z8, int i8, int[] iArr) {
        int i9 = iArr[0];
        if (i9 < 0) {
            return true;
        }
        if (z8 && i8 != 1) {
            int i10 = i9 + 1;
            if (i10 <= charSequence.length() && charSequence.charAt(i9) == ':') {
                i9 = i10;
            }
            return false;
        }
        int i11 = i9 + 2;
        if (i11 <= charSequence.length()) {
            int i12 = i9 + 1;
            char charAt = charSequence.charAt(i9);
            char charAt2 = charSequence.charAt(i12);
            if (charAt >= '0' && charAt <= '9' && charAt2 >= '0' && charAt2 <= '9') {
                int i13 = (charAt2 - '0') + ((charAt - '0') * 10);
                if (i13 >= 0 && i13 <= 59) {
                    iArr[i8] = i13;
                    iArr[0] = i11;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r12[0] = ~r12[0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        return;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m14302e(CharSequence charSequence, int i8, int i9, int[] iArr) {
        int i10;
        char charAt;
        int i11 = iArr[0];
        char[] cArr = new char[i9];
        int i12 = 0;
        int i13 = 0;
        while (i12 < i9 && (i10 = i11 + 1) <= charSequence.length() && (charAt = charSequence.charAt(i11)) >= '0' && charAt <= '9') {
            cArr[i12] = charAt;
            i13++;
            i12++;
            i11 = i10;
        }
        switch (i13) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i11;
    }

    public final String toString() {
        String replace = this.f36220a.replace("'", "''");
        return "Offset(" + f36217d[this.f36221b] + ",'" + replace + "')";
    }
}
