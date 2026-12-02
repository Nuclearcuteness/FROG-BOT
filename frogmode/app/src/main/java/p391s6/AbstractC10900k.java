package p391s6;

import java.util.ArrayList;
import java.util.Collections;
import org.chromium.net.UrlRequest;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: s6.k */
/* loaded from: classes3.dex */
public abstract class AbstractC10900k {

    /* renamed from: a */
    public static final int[] f46489a = new int[0];

    /* renamed from: a */
    public static int m17725a(int i8, int i9) {
        int i10 = i8 < 0 ? 5 : 0;
        if (i8 == 10) {
            i10 |= 1;
        }
        if (i9 < 0) {
            i10 |= 10;
        }
        if (i9 == 10) {
            i10 |= 2;
        }
        return m17728d(i8) != m17728d(i9) ? i10 | 16 : i10 | 32;
    }

    /* renamed from: b */
    public static void m17726b(int i8, StringBuilder sb) {
        if (i8 > 255 ? m17727c(AbstractC10899j.f46369I, i8) || m17727c(AbstractC10899j.f46372J, i8) || m17727c(AbstractC10899j.f46375K, i8) || m17727c(AbstractC10899j.f46357E, i8) || m17727c(AbstractC10899j.f46360F, i8) : (i8 >= 32 && i8 < 127) || (i8 >= 161 && i8 != 173)) {
            if ("\\.+*?()|[]{}^$".indexOf((char) i8) >= 0) {
                sb.append('\\');
            }
            sb.appendCodePoint(i8);
            return;
        }
        if (i8 == 12) {
            sb.append("\\f");
            return;
        }
        if (i8 == 13) {
            sb.append("\\r");
            return;
        }
        if (i8 == 34) {
            sb.append("\\\"");
            return;
        }
        if (i8 == 92) {
            sb.append("\\\\");
            return;
        }
        switch (i8) {
            case 8:
                sb.append("\\b");
                break;
            case 9:
                sb.append("\\t");
                break;
            case 10:
                sb.append("\\n");
                break;
            default:
                String hexString = Integer.toHexString(i8);
                if (i8 >= 256) {
                    sb.append("\\x{");
                    sb.append(hexString);
                    sb.append('}');
                    break;
                } else {
                    sb.append("\\x");
                    if (hexString.length() == 1) {
                        sb.append('0');
                    }
                    sb.append(hexString);
                    break;
                }
        }
    }

    /* renamed from: c */
    public static boolean m17727c(int[][] iArr, int i8) {
        if (i8 <= 255) {
            int length = iArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                int[] iArr2 = iArr[i9];
                if (i8 > iArr2[1]) {
                    i9++;
                } else {
                    int i10 = iArr2[0];
                    if (i8 >= i10 && (i8 - i10) % iArr2[2] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (iArr.length > 0 && i8 >= iArr[0][0]) {
            int length2 = iArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    break;
                }
                int i12 = ((length2 - i11) / 2) + i11;
                int[] iArr3 = iArr[i12];
                int i13 = iArr3[0];
                if (i13 > i8 || i8 > iArr3[1]) {
                    if (i8 < i13) {
                        length2 = i12;
                    } else {
                        i11 = i12 + 1;
                    }
                } else if ((i8 - i13) % iArr3[2] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m17728d(int i8) {
        if (65 <= i8 && i8 <= 90) {
            return true;
        }
        if (97 > i8 || i8 > 122) {
            return (48 <= i8 && i8 <= 57) || i8 == 95;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m17729e(int i8) {
        if (48 <= i8 && i8 <= 57) {
            return true;
        }
        if (65 > i8 || i8 > 90) {
            return 97 <= i8 && i8 <= 122;
        }
        return true;
    }

    /* renamed from: f */
    public static int m17730f(int i8) {
        char c6;
        char[] cArr = AbstractC10899j.f46411a;
        if (i8 < cArr.length && (c6 = cArr[i8]) != 0) {
            return c6;
        }
        int lowerCase = Character.toLowerCase(i8);
        return lowerCase != i8 ? lowerCase : Character.toUpperCase(i8);
    }

    /* renamed from: g */
    public static C10898i m17731g(C10898i c10898i) {
        ArrayList arrayList;
        if (c10898i == null) {
            return null;
        }
        switch (AbstractC11375i.m18602c(c10898i.f46336a)) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case 17:
            case 18:
                C10898i c10898i2 = c10898i;
                int i8 = 0;
                while (true) {
                    C10898i[] c10898iArr = c10898i.f46338c;
                    if (i8 >= c10898iArr.length) {
                        return c10898i2;
                    }
                    C10898i c10898i3 = c10898iArr[i8];
                    C10898i m17731g = m17731g(c10898i3);
                    if (c10898i2 == c10898i && m17731g != c10898i3) {
                        c10898i2 = new C10898i();
                        c10898i2.f46344i = Collections.EMPTY_MAP;
                        c10898i2.f46336a = c10898i.f46336a;
                        c10898i2.f46337b = c10898i.f46337b;
                        c10898i2.f46338c = c10898i.f46338c;
                        c10898i2.f46340e = c10898i.f46340e;
                        c10898i2.f46341f = c10898i.f46341f;
                        c10898i2.f46342g = c10898i.f46342g;
                        c10898i2.f46343h = c10898i.f46343h;
                        c10898i2.f46344i = c10898i.f46344i;
                        c10898i2.f46339d = null;
                        C10898i[] c10898iArr2 = c10898i.f46338c;
                        c10898i2.f46338c = C10895f.m17577v(c10898iArr2, 0, c10898iArr2.length);
                    }
                    if (c10898i2 != c10898i) {
                        c10898i2.f46338c[i8] = m17731g;
                    }
                    i8++;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
                return m17732h(c10898i.f46336a, c10898i.f46337b, m17731g(c10898i.f46338c[0]), c10898i);
            case 16:
                if (c10898i.f46340e == 0 && c10898i.f46341f == 0) {
                    return new C10898i(2);
                }
                C10898i m17731g2 = m17731g(c10898i.f46338c[0]);
                int i9 = c10898i.f46341f;
                if (i9 == -1) {
                    int i10 = c10898i.f46340e;
                    if (i10 == 0) {
                        return m17732h(14, c10898i.f46337b, m17731g2, null);
                    }
                    if (i10 == 1) {
                        return m17732h(15, c10898i.f46337b, m17731g2, null);
                    }
                    C10898i c10898i4 = new C10898i(18);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i11 = 0; i11 < c10898i.f46340e - 1; i11++) {
                        arrayList2.add(m17731g2);
                    }
                    arrayList2.add(m17732h(15, c10898i.f46337b, m17731g2, null));
                    c10898i4.f46338c = (C10898i[]) arrayList2.toArray(new C10898i[arrayList2.size()]);
                    return c10898i4;
                }
                int i12 = c10898i.f46340e;
                if (i12 == 1 && i9 == 1) {
                    return m17731g2;
                }
                if (i12 > 0) {
                    arrayList = new ArrayList();
                    for (int i13 = 0; i13 < c10898i.f46340e; i13++) {
                        arrayList.add(m17731g2);
                    }
                } else {
                    arrayList = null;
                }
                if (c10898i.f46341f > c10898i.f46340e) {
                    C10898i m17732h = m17732h(16, c10898i.f46337b, m17731g2, null);
                    int i14 = c10898i.f46340e;
                    while (true) {
                        i14++;
                        if (i14 < c10898i.f46341f) {
                            C10898i c10898i5 = new C10898i(18);
                            c10898i5.f46338c = new C10898i[]{m17731g2, m17732h};
                            m17732h = m17732h(16, c10898i.f46337b, c10898i5, null);
                        } else {
                            if (arrayList == null) {
                                return m17732h;
                            }
                            arrayList.add(m17732h);
                        }
                    }
                }
                if (arrayList == null) {
                    return new C10898i(1);
                }
                C10898i c10898i6 = new C10898i(18);
                c10898i6.f46338c = (C10898i[]) arrayList.toArray(new C10898i[arrayList.size()]);
                return c10898i6;
            default:
                return c10898i;
        }
    }

    /* renamed from: h */
    public static C10898i m17732h(int i8, int i9, C10898i c10898i, C10898i c10898i2) {
        int i10 = c10898i.f46336a;
        if (i10 == 2 || (i8 == i10 && (i9 & 32) == (c10898i.f46337b & 32))) {
            return c10898i;
        }
        if (c10898i2 != null && c10898i2.f46336a == i8 && (c10898i2.f46337b & 32) == (i9 & 32) && c10898i == c10898i2.f46338c[0]) {
            return c10898i2;
        }
        C10898i c10898i3 = new C10898i(i8);
        c10898i3.f46337b = i9;
        c10898i3.f46338c = new C10898i[]{c10898i};
        return c10898i3;
    }

    /* renamed from: i */
    public static int m17733i(int i8) {
        if (48 <= i8 && i8 <= 57) {
            return i8 - 48;
        }
        if (97 <= i8 && i8 <= 102) {
            return i8 - 87;
        }
        if (65 > i8 || i8 > 70) {
            return -1;
        }
        return i8 - 55;
    }
}
