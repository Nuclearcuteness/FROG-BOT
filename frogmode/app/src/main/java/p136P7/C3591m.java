package p136P7;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;
import p008B.AbstractC0203L;
import p050F6.AbstractC1145n;
import p144Q7.AbstractC3706b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7056w;

/* renamed from: P7.m */
/* loaded from: classes.dex */
public class C3591m implements Serializable, Comparable {

    /* renamed from: p */
    public static final C3591m f12992p = new C3591m(new byte[0]);

    /* renamed from: m */
    public final byte[] f12993m;

    /* renamed from: n */
    public transient int f12994n;

    /* renamed from: o */
    public transient String f12995o;

    public C3591m(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "data");
        this.f12993m = bArr;
    }

    /* renamed from: h */
    public static int m6675h(C3591m c3591m, C3591m c3591m2) {
        c3591m.getClass();
        AbstractC5444k.m9028h(c3591m2, "other");
        return c3591m.mo6596g(0, c3591m2.f12993m);
    }

    /* renamed from: l */
    public static int m6676l(C3591m c3591m, C3591m c3591m2) {
        c3591m.getClass();
        AbstractC5444k.m9028h(c3591m2, "other");
        return c3591m.mo6599k(c3591m2.f12993m);
    }

    /* renamed from: p */
    public static /* synthetic */ C3591m m6677p(C3591m c3591m, int i8, int i9, int i10) {
        if ((i10 & 1) != 0) {
            i8 = 0;
        }
        if ((i10 & 2) != 0) {
            i9 = -1234567890;
        }
        return c3591m.mo6602o(i8, i9);
    }

    /* renamed from: a */
    public String mo6591a() {
        return AbstractC3579a.m6622a(this.f12993m, AbstractC3579a.f12965a);
    }

    /* renamed from: b */
    public String mo6592b() {
        return AbstractC3579a.m6622a(this.f12993m, AbstractC3579a.f12966b);
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C3591m c3591m) {
        AbstractC5444k.m9028h(c3591m, "other");
        int mo6594e = mo6594e();
        int mo6594e2 = c3591m.mo6594e();
        int min = Math.min(mo6594e, mo6594e2);
        for (int i8 = 0; i8 < min; i8++) {
            int mo6598j = mo6598j(i8) & 255;
            int mo6598j2 = c3591m.mo6598j(i8) & 255;
            if (mo6598j != mo6598j2) {
                return mo6598j < mo6598j2 ? -1 : 1;
            }
        }
        if (mo6594e == mo6594e2) {
            return 0;
        }
        return mo6594e < mo6594e2 ? -1 : 1;
    }

    /* renamed from: d */
    public C3591m mo6593d(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f12993m, 0, mo6594e());
        byte[] digest = messageDigest.digest();
        AbstractC5444k.m9025e(digest);
        return new C3591m(digest);
    }

    /* renamed from: e */
    public int mo6594e() {
        return this.f12993m.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C3591m) {
            C3591m c3591m = (C3591m) obj;
            int mo6594e = c3591m.mo6594e();
            byte[] bArr = this.f12993m;
            if (mo6594e == bArr.length && c3591m.mo6600m(0, 0, bArr.length, bArr)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public String mo6595f() {
        byte[] bArr = this.f12993m;
        char[] cArr = new char[bArr.length * 2];
        int i8 = 0;
        for (byte b8 : bArr) {
            int i9 = i8 + 1;
            char[] cArr2 = AbstractC3706b.f13432a;
            cArr[i8] = cArr2[(b8 >> 4) & 15];
            i8 += 2;
            cArr[i9] = cArr2[b8 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: g */
    public int mo6596g(int i8, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        byte[] bArr2 = this.f12993m;
        int length = bArr2.length - bArr.length;
        int max = Math.max(i8, 0);
        if (max > length) {
            return -1;
        }
        while (!AbstractC3580b.m6623a(max, 0, bArr.length, bArr2, bArr)) {
            if (max == length) {
                return -1;
            }
            max++;
        }
        return max;
    }

    public int hashCode() {
        int i8 = this.f12994n;
        if (i8 != 0) {
            return i8;
        }
        int hashCode = Arrays.hashCode(this.f12993m);
        this.f12994n = hashCode;
        return hashCode;
    }

    /* renamed from: i */
    public byte[] mo6597i() {
        return this.f12993m;
    }

    /* renamed from: j */
    public byte mo6598j(int i8) {
        return this.f12993m[i8];
    }

    /* renamed from: k */
    public int mo6599k(byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        int mo6594e = mo6594e();
        byte[] bArr2 = this.f12993m;
        for (int min = Math.min(mo6594e, bArr2.length - bArr.length); -1 < min; min--) {
            if (AbstractC3580b.m6623a(min, 0, bArr.length, bArr2, bArr)) {
                return min;
            }
        }
        return -1;
    }

    /* renamed from: m */
    public boolean mo6600m(int i8, int i9, int i10, byte[] bArr) {
        AbstractC5444k.m9028h(bArr, "other");
        if (i8 < 0) {
            return false;
        }
        byte[] bArr2 = this.f12993m;
        return i8 <= bArr2.length - i10 && i9 >= 0 && i9 <= bArr.length - i10 && AbstractC3580b.m6623a(i8, i9, i10, bArr2, bArr);
    }

    /* renamed from: n */
    public boolean mo6601n(int i8, C3591m c3591m, int i9) {
        AbstractC5444k.m9028h(c3591m, "other");
        return c3591m.mo6600m(0, i8, i9, this.f12993m);
    }

    /* renamed from: o */
    public C3591m mo6602o(int i8, int i9) {
        if (i9 == -1234567890) {
            i9 = mo6594e();
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f12993m;
        if (i9 > bArr.length) {
            throw new IllegalArgumentException(AbstractC5147m.m8446q(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        if (i9 - i8 >= 0) {
            return (i8 == 0 && i9 == bArr.length) ? this : new C3591m(AbstractC1145n.m2271e0(bArr, i8, i9));
        }
        throw new IllegalArgumentException("endIndex < beginIndex");
    }

    /* renamed from: q */
    public C3591m mo6603q() {
        int i8 = 0;
        while (true) {
            byte[] bArr = this.f12993m;
            if (i8 >= bArr.length) {
                return this;
            }
            byte b8 = bArr[i8];
            if (b8 >= 65 && b8 <= 90) {
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                copyOf[i8] = (byte) (b8 + 32);
                for (int i9 = i8 + 1; i9 < copyOf.length; i9++) {
                    byte b9 = copyOf[i9];
                    if (b9 >= 65 && b9 <= 90) {
                        copyOf[i9] = (byte) (b9 + 32);
                    }
                }
                return new C3591m(copyOf);
            }
            i8++;
        }
    }

    /* renamed from: r */
    public byte[] mo6604r() {
        byte[] bArr = this.f12993m;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
        return copyOf;
    }

    /* renamed from: s */
    public final String m6679s() {
        String str = this.f12995o;
        if (str != null) {
            return str;
        }
        byte[] mo6597i = mo6597i();
        AbstractC5444k.m9028h(mo6597i, "<this>");
        String str2 = new String(mo6597i, AbstractC7034a.f28352a);
        this.f12995o = str2;
        return str2;
    }

    /* renamed from: t */
    public void mo6605t(C3588j c3588j, int i8) {
        AbstractC5444k.m9028h(c3588j, "buffer");
        c3588j.m6653V(i8, this.f12993m);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x00ee, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0128, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x012c, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00ce, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x016b, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0172, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0164, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01a2, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01a5, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01a8, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0138, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x01ab, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008e, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00bc, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x007d, code lost:
    
        if (r6 == 64) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f6, code lost:
    
        if (r6 == 64) goto L183;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        byte b8;
        int i8;
        byte[] bArr = this.f12993m;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        loop0: while (true) {
            if (i9 >= length) {
                break;
            }
            byte b9 = bArr[i9];
            if (b9 >= 0) {
                int i12 = i11 + 1;
                if (i11 == 64) {
                    break;
                }
                if ((b9 != 10 && b9 != 13 && ((b9 >= 0 && b9 < 32) || (Byte.MAX_VALUE <= b9 && b9 < 160))) || b9 == 65533) {
                    break;
                }
                i10 += b9 < 65536 ? 1 : 2;
                i9++;
                while (true) {
                    i11 = i12;
                    if (i9 < length && (b8 = bArr[i9]) >= 0) {
                        i9++;
                        i12 = i11 + 1;
                        if (i11 == 64) {
                            break loop0;
                        }
                        if ((b8 != 10 && b8 != 13 && ((b8 >= 0 && b8 < 32) || (Byte.MAX_VALUE <= b8 && b8 < 160))) || b8 == 65533) {
                            break loop0;
                        }
                        i10 += b8 < 65536 ? 1 : 2;
                    }
                }
            } else if ((b9 >> 5) == -2) {
                int i13 = i9 + 1;
                if (length > i13) {
                    byte b10 = bArr[i13];
                    if ((b10 & 192) == 128) {
                        int i14 = (b10 ^ 3968) ^ (b9 << 6);
                        if (i14 >= 128) {
                            i8 = i11 + 1;
                            if (i11 == 64) {
                                break;
                            }
                            if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && i14 < 32) || (127 <= i14 && i14 < 160))) || i14 == 65533) {
                                break;
                            }
                            i10 += i14 < 65536 ? 1 : 2;
                            i9 += 2;
                            i11 = i8;
                        }
                    }
                }
            } else if ((b9 >> 4) == -2) {
                int i15 = i9 + 2;
                if (length > i15) {
                    byte b11 = bArr[i9 + 1];
                    if ((b11 & 192) == 128) {
                        byte b12 = bArr[i15];
                        if ((b12 & 192) == 128) {
                            int i16 = ((b12 ^ (-123008)) ^ (b11 << 6)) ^ (b9 << 12);
                            if (i16 >= 2048) {
                                if (55296 > i16 || i16 >= 57344) {
                                    i8 = i11 + 1;
                                    if (i11 == 64) {
                                        break;
                                    }
                                    if ((i16 != 10 && i16 != 13 && ((i16 >= 0 && i16 < 32) || (127 <= i16 && i16 < 160))) || i16 == 65533) {
                                        break;
                                    }
                                    i10 += i16 < 65536 ? 1 : 2;
                                    i9 += 3;
                                    i11 = i8;
                                }
                            }
                        }
                    }
                }
            } else if ((b9 >> 3) == -2) {
                int i17 = i9 + 3;
                if (length > i17) {
                    byte b13 = bArr[i9 + 1];
                    if ((b13 & 192) == 128) {
                        byte b14 = bArr[i9 + 2];
                        if ((b14 & 192) == 128) {
                            byte b15 = bArr[i17];
                            if ((b15 & 192) == 128) {
                                int i18 = (((b15 ^ 3678080) ^ (b14 << 6)) ^ (b13 << 12)) ^ (b9 << 18);
                                if (i18 <= 1114111) {
                                    if (55296 > i18 || i18 >= 57344) {
                                        if (i18 >= 65536) {
                                            i8 = i11 + 1;
                                            if (i11 == 64) {
                                                break;
                                            }
                                            if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                                                break;
                                            }
                                            i10 += i18 < 65536 ? 1 : 2;
                                            i9 += 4;
                                            i11 = i8;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (i10 != -1) {
            String m6679s = m6679s();
            String substring = m6679s.substring(0, i10);
            AbstractC5444k.m9027g(substring, "substring(...)");
            String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(substring, "\\", "\\\\", false), "\n", "\\n", false), "\r", "\\r", false);
            if (i10 >= m6679s.length()) {
                return AbstractC0203L.m508i(']', "[text=", m12388F0);
            }
            return "[size=" + bArr.length + " text=" + m12388F0 + "…]";
        }
        if (bArr.length <= 64) {
            return "[hex=" + mo6595f() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(AbstractC5147m.m8446q(new StringBuilder("endIndex > length("), bArr.length, ')').toString());
        }
        sb.append((64 == bArr.length ? this : new C3591m(AbstractC1145n.m2271e0(bArr, 0, 64))).mo6595f());
        sb.append("…]");
        return sb.toString();
    }
}
