package p391s6;

import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: s6.i */
/* loaded from: classes3.dex */
public final class C10898i {

    /* renamed from: j */
    public static final C10898i[] f46335j = new C10898i[0];

    /* renamed from: a */
    public int f46336a;

    /* renamed from: b */
    public int f46337b;

    /* renamed from: c */
    public C10898i[] f46338c;

    /* renamed from: d */
    public int[] f46339d;

    /* renamed from: e */
    public int f46340e;

    /* renamed from: f */
    public int f46341f;

    /* renamed from: g */
    public int f46342g;

    /* renamed from: h */
    public String f46343h;

    /* renamed from: i */
    public Map f46344i = Collections.EMPTY_MAP;

    public C10898i(int i8) {
        this.f46336a = i8;
    }

    /* renamed from: a */
    public final void m17595a(StringBuilder sb) {
        String str;
        int i8 = 0;
        switch (AbstractC11375i.m18602c(this.f46336a)) {
            case 0:
                sb.append("[^\\x00-\\x{10FFFF}]");
                return;
            case 1:
                sb.append("(?:)");
                return;
            case 2:
                if ((this.f46337b & 1) != 0) {
                    sb.append("(?i:");
                }
                int[] iArr = this.f46339d;
                int length = iArr.length;
                while (i8 < length) {
                    AbstractC10900k.m17726b(iArr[i8], sb);
                    i8++;
                }
                if ((this.f46337b & 1) != 0) {
                    sb.append(')');
                    return;
                }
                return;
            case 3:
                if (this.f46339d.length % 2 != 0) {
                    sb.append("[invalid char class]");
                    return;
                }
                sb.append('[');
                int[] iArr2 = this.f46339d;
                if (iArr2.length == 0) {
                    sb.append("^\\x00-\\x{10FFFF}");
                } else if (iArr2[0] == 0 && iArr2[iArr2.length - 1] == 1114111) {
                    sb.append('^');
                    int i9 = 1;
                    while (true) {
                        int[] iArr3 = this.f46339d;
                        if (i9 < iArr3.length - 1) {
                            int i10 = iArr3[i9] + 1;
                            int i11 = iArr3[i9 + 1] - 1;
                            if (i10 == 45) {
                                sb.append('\\');
                            }
                            AbstractC10900k.m17726b(i10, sb);
                            if (i10 != i11) {
                                sb.append('-');
                                if (i11 == 45) {
                                    sb.append('\\');
                                }
                                AbstractC10900k.m17726b(i11, sb);
                            }
                            i9 += 2;
                        }
                    }
                } else {
                    while (true) {
                        int[] iArr4 = this.f46339d;
                        if (i8 < iArr4.length) {
                            int i12 = iArr4[i8];
                            int i13 = iArr4[i8 + 1];
                            if (i12 == 45) {
                                sb.append('\\');
                            }
                            AbstractC10900k.m17726b(i12, sb);
                            if (i12 != i13) {
                                sb.append('-');
                                if (i13 == 45) {
                                    sb.append('\\');
                                }
                                AbstractC10900k.m17726b(i13, sb);
                            }
                            i8 += 2;
                        }
                    }
                }
                sb.append(']');
                return;
            case 4:
                sb.append("(?-s:.)");
                return;
            case 5:
                sb.append("(?s:.)");
                return;
            case 6:
                sb.append('^');
                return;
            case 7:
                sb.append('$');
                return;
            case 8:
                sb.append("\\A");
                return;
            case 9:
                if ((this.f46337b & 256) != 0) {
                    sb.append("(?-m:$)");
                    return;
                } else {
                    sb.append("\\z");
                    return;
                }
            case 10:
                sb.append("\\b");
                return;
            case 11:
                sb.append("\\B");
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                String str2 = this.f46343h;
                if (str2 == null || str2.isEmpty()) {
                    sb.append('(');
                } else {
                    sb.append("(?P<");
                    sb.append(this.f46343h);
                    sb.append(">");
                }
                C10898i c10898i = this.f46338c[0];
                if (c10898i.f46336a != 2) {
                    c10898i.m17595a(sb);
                }
                sb.append(')');
                return;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
            case 16:
                C10898i c10898i2 = this.f46338c[0];
                if (AbstractC11375i.m18602c(c10898i2.f46336a) > 12 || (c10898i2.f46336a == 3 && c10898i2.f46339d.length > 1)) {
                    sb.append("(?:");
                    c10898i2.m17595a(sb);
                    sb.append(')');
                } else {
                    c10898i2.m17595a(sb);
                }
                switch (AbstractC11375i.m18602c(this.f46336a)) {
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        sb.append('*');
                        break;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        sb.append('+');
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        sb.append('?');
                        break;
                    case 16:
                        sb.append('{');
                        sb.append(this.f46340e);
                        if (this.f46340e != this.f46341f) {
                            sb.append(',');
                            int i14 = this.f46341f;
                            if (i14 >= 0) {
                                sb.append(i14);
                            }
                        }
                        sb.append('}');
                        break;
                }
                if ((this.f46337b & 32) != 0) {
                    sb.append('?');
                    return;
                }
                return;
            case 17:
                C10898i[] c10898iArr = this.f46338c;
                int length2 = c10898iArr.length;
                while (i8 < length2) {
                    C10898i c10898i3 = c10898iArr[i8];
                    if (c10898i3.f46336a == 19) {
                        sb.append("(?:");
                        c10898i3.m17595a(sb);
                        sb.append(')');
                    } else {
                        c10898i3.m17595a(sb);
                    }
                    i8++;
                }
                return;
            case 18:
                C10898i[] c10898iArr2 = this.f46338c;
                int length3 = c10898iArr2.length;
                String str3 = "";
                while (i8 < length3) {
                    C10898i c10898i4 = c10898iArr2[i8];
                    sb.append(str3);
                    c10898i4.m17595a(sb);
                    i8++;
                    str3 = "|";
                }
                return;
            default:
                switch (this.f46336a) {
                    case 1:
                        str = "NO_MATCH";
                        break;
                    case 2:
                        str = "EMPTY_MATCH";
                        break;
                    case 3:
                        str = "LITERAL";
                        break;
                    case 4:
                        str = "CHAR_CLASS";
                        break;
                    case 5:
                        str = "ANY_CHAR_NOT_NL";
                        break;
                    case 6:
                        str = "ANY_CHAR";
                        break;
                    case 7:
                        str = "BEGIN_LINE";
                        break;
                    case 8:
                        str = "END_LINE";
                        break;
                    case 9:
                        str = "BEGIN_TEXT";
                        break;
                    case 10:
                        str = "END_TEXT";
                        break;
                    case 11:
                        str = "WORD_BOUNDARY";
                        break;
                    case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                        str = "NO_WORD_BOUNDARY";
                        break;
                    case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        str = "CAPTURE";
                        break;
                    case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        str = "STAR";
                        break;
                    case AbstractC12295c.f51960e /* 15 */:
                        str = "PLUS";
                        break;
                    case 16:
                        str = "QUEST";
                        break;
                    case 17:
                        str = "REPEAT";
                        break;
                    case 18:
                        str = "CONCAT";
                        break;
                    case 19:
                        str = "ALTERNATE";
                        break;
                    case 20:
                        str = "LEFT_PAREN";
                        break;
                    case 21:
                        str = "VERTICAL_BAR";
                        break;
                    default:
                        str = "null";
                        break;
                }
                sb.append(str);
                return;
        }
    }

    /* renamed from: b */
    public final int m17596b() {
        int i8 = this.f46336a == 13 ? this.f46342g : 0;
        C10898i[] c10898iArr = this.f46338c;
        if (c10898iArr != null) {
            for (C10898i c10898i : c10898iArr) {
                int m17596b = c10898i.m17596b();
                if (i8 < m17596b) {
                    i8 = m17596b;
                }
            }
        }
        return i8;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj instanceof C10898i) {
            C10898i c10898i = (C10898i) obj;
            int i8 = this.f46336a;
            if (i8 == c10898i.f46336a) {
                int m18602c = AbstractC11375i.m18602c(i8);
                if (m18602c == 2 || m18602c == 3) {
                    if (Arrays.equals(this.f46339d, c10898i.f46339d)) {
                        return true;
                    }
                } else if (m18602c != 9) {
                    switch (m18602c) {
                        case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                            if (this.f46342g == c10898i.f46342g && ((str = this.f46343h) != null ? str.equals(c10898i.f46343h) : c10898i.f46343h == null) && this.f46338c[0].equals(c10898i.f46338c[0])) {
                                return true;
                            }
                            break;
                        case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                        case UrlRequest.Status.READING_RESPONSE /* 14 */:
                        case AbstractC12295c.f51960e /* 15 */:
                            if ((this.f46337b & 32) == (c10898i.f46337b & 32) && this.f46338c[0].equals(c10898i.f46338c[0])) {
                                return true;
                            }
                            break;
                        case 16:
                            if ((this.f46337b & 32) == (c10898i.f46337b & 32) && this.f46340e == c10898i.f46340e && this.f46341f == c10898i.f46341f && this.f46338c[0].equals(c10898i.f46338c[0])) {
                                return true;
                            }
                            break;
                        case 17:
                        case 18:
                            if (this.f46338c.length == c10898i.f46338c.length) {
                                int i9 = 0;
                                while (true) {
                                    C10898i[] c10898iArr = this.f46338c;
                                    if (i9 >= c10898iArr.length) {
                                        return true;
                                    }
                                    if (!c10898iArr[i9].equals(c10898i.f46338c[i9])) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                            break;
                        default:
                            return true;
                    }
                } else if ((this.f46337b & 256) == (c10898i.f46337b & 256)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i8;
        int hashCode2;
        int hashCode3;
        int m18602c = AbstractC11375i.m18602c(this.f46336a);
        int m18602c2 = AbstractC11375i.m18602c(this.f46336a);
        if (m18602c2 == 2 || m18602c2 == 3) {
            hashCode = Arrays.hashCode(this.f46339d);
        } else if (m18602c2 != 9) {
            switch (m18602c2) {
                case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                    int i9 = this.f46342g * 31;
                    String str = this.f46343h;
                    hashCode2 = ((str != null ? str.hashCode() : 0) * 31) + i9;
                    hashCode3 = this.f46338c[0].hashCode();
                    i8 = (hashCode3 * 31) + hashCode2;
                    return i8 + m18602c;
                case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                case UrlRequest.Status.READING_RESPONSE /* 14 */:
                case AbstractC12295c.f51960e /* 15 */:
                    return (this.f46338c[0].hashCode() * 31) + ((this.f46337b & 32) * 31) + m18602c;
                case 16:
                    hashCode2 = (this.f46341f * 31) + (this.f46340e * 31);
                    hashCode3 = this.f46338c[0].hashCode();
                    i8 = (hashCode3 * 31) + hashCode2;
                    return i8 + m18602c;
                case 17:
                case 18:
                    hashCode = Arrays.deepHashCode(this.f46338c);
                    break;
                default:
                    return m18602c;
            }
        } else {
            hashCode = this.f46337b & 256;
        }
        i8 = hashCode * 31;
        return i8 + m18602c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        m17595a(sb);
        return sb.toString();
    }
}
