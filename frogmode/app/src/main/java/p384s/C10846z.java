package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.z */
/* loaded from: classes.dex */
public final class C10846z {

    /* renamed from: a */
    public long[] f46118a;

    /* renamed from: b */
    public Object[] f46119b;

    /* renamed from: c */
    public Object[] f46120c;

    /* renamed from: d */
    public int f46121d;

    /* renamed from: e */
    public int f46122e;

    /* renamed from: f */
    public int f46123f;

    public C10846z(int i8) {
        this.f46118a = AbstractC10815F.f46021a;
        Object[] objArr = AbstractC10901a.f46492c;
        this.f46119b = objArr;
        this.f46120c = objArr;
        if (i8 >= 0) {
            m17467f(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final void m17462a() {
        this.f46122e = 0;
        long[] jArr = this.f46118a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46118a;
            int i8 = this.f46121d;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        AbstractC1145n.m2273g0(this.f46120c, null, 0, this.f46121d);
        AbstractC1145n.m2273g0(this.f46119b, null, 0, this.f46121d);
        this.f46123f = AbstractC10815F.m17364c(this.f46121d) - this.f46122e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        r11 = -1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17463b(Object obj) {
        int i8;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46121d;
        int i12 = (i9 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f46118a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = (i10 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j10) >> 3) + i12) & i11;
                if (AbstractC5444k.m9023c(this.f46119b[i8], obj)) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        return i8 >= 0;
    }

    /* renamed from: c */
    public final int m17464c(int i8) {
        int i9 = this.f46121d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46118a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j8 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j9 = j8 & ((~j8) << 7) & (-9187201950435737472L);
            if (j9 != 0) {
                return (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x026f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m17465d(Object obj) {
        long j8;
        long j9;
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        Object[] objArr2;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i8 = hashCode ^ (hashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f46121d;
        int i12 = i9 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr3 = this.f46118a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr3[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr3[i14] >>> i15);
            long j11 = i10;
            int i16 = i10;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int numberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j13) >> 3)) & i11;
                if (AbstractC5444k.m9023c(this.f46119b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int m17464c = m17464c(i9);
                long j14 = 255;
                if (this.f46123f == 0) {
                    long j15 = 254;
                    if (((this.f46118a[m17464c >> 3] >> ((m17464c & 7) << 3)) & 255) != 254) {
                        int i17 = this.f46121d;
                        if (i17 > 8) {
                            j9 = 128;
                            if (Long.compare((this.f46122e * 32) ^ Long.MIN_VALUE, (i17 * 25) ^ Long.MIN_VALUE) <= 0) {
                                long[] jArr4 = this.f46118a;
                                int i18 = this.f46121d;
                                Object[] objArr3 = this.f46119b;
                                Object[] objArr4 = this.f46120c;
                                AbstractC10815F.m17362a(jArr4, i18);
                                int i19 = -1;
                                int i20 = 0;
                                while (i20 != i18) {
                                    int i21 = i20 >> 3;
                                    int i22 = (i20 & 7) << 3;
                                    long j16 = (jArr4[i21] >> i22) & j14;
                                    if (j16 == 128) {
                                        int i23 = i20;
                                        i20++;
                                        i19 = i23;
                                    } else if (j16 != j15) {
                                        i20++;
                                    } else {
                                        Object obj2 = objArr3[i20];
                                        int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                        long j17 = j14;
                                        int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int m17464c2 = m17464c(i24);
                                        int i25 = i24 & i18;
                                        if (((m17464c2 - i25) & i18) / 8 == ((i20 - i25) & i18) / 8) {
                                            jArr4[i21] = ((~(j17 << i22)) & jArr4[i21]) | ((r22 & 127) << i22);
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i20++;
                                        } else {
                                            int i26 = m17464c2 >> 3;
                                            long j18 = jArr4[i26];
                                            int i27 = (m17464c2 & 7) << 3;
                                            if (((j18 >> i27) & j17) == 128) {
                                                objArr = objArr3;
                                                jArr4[i26] = ((~(j17 << i27)) & j18) | ((r22 & 127) << i27);
                                                jArr4[i21] = (jArr4[i21] & (~(j17 << i22))) | (128 << i22);
                                                objArr[m17464c2] = objArr[i20];
                                                objArr[i20] = null;
                                                objArr4[m17464c2] = objArr4[i20];
                                                objArr4[i20] = null;
                                                objArr2 = objArr4;
                                                i19 = i20;
                                            } else {
                                                objArr = objArr3;
                                                objArr2 = objArr4;
                                                jArr4[i26] = ((~(j17 << i27)) & j18) | ((r22 & 127) << i27);
                                                if (i19 == -1) {
                                                    i19 = AbstractC10815F.m17363b(jArr4, i20 + 1, i18);
                                                }
                                                objArr[i19] = objArr[m17464c2];
                                                objArr[m17464c2] = objArr[i20];
                                                objArr[i20] = objArr[i19];
                                                objArr2[i19] = objArr2[m17464c2];
                                                objArr2[m17464c2] = objArr2[i20];
                                                objArr2[i20] = objArr2[i19];
                                                i20--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i20++;
                                            objArr4 = objArr2;
                                            objArr3 = objArr;
                                        }
                                        j14 = j17;
                                        j15 = 254;
                                    }
                                }
                                j8 = j14;
                                this.f46123f = AbstractC10815F.m17364c(this.f46121d) - this.f46122e;
                                m17464c = m17464c(i9);
                                this.f46122e++;
                                int i28 = this.f46123f;
                                long[] jArr5 = this.f46118a;
                                int i29 = m17464c >> 3;
                                long j19 = jArr5[i29];
                                int i30 = (m17464c & 7) << 3;
                                this.f46123f = i28 - (((j19 >> i30) & j8) != j9 ? 0 : 1);
                                int i31 = this.f46121d;
                                long j20 = (j19 & (~(j8 << i30))) | (j11 << i30);
                                jArr5[i29] = j20;
                                jArr5[(((m17464c - 7) & i31) + (i31 & 7)) >> 3] = j20;
                                return ~m17464c;
                            }
                        } else {
                            j9 = 128;
                        }
                        j8 = 255;
                        int m17365d = AbstractC10815F.m17365d(this.f46121d);
                        long[] jArr6 = this.f46118a;
                        Object[] objArr5 = this.f46119b;
                        Object[] objArr6 = this.f46120c;
                        int i32 = this.f46121d;
                        m17467f(m17365d);
                        long[] jArr7 = this.f46118a;
                        Object[] objArr7 = this.f46119b;
                        Object[] objArr8 = this.f46120c;
                        int i33 = this.f46121d;
                        int i34 = 0;
                        while (i34 < i32) {
                            if (((jArr6[i34 >> 3] >> ((i34 & 7) << 3)) & 255) < j9) {
                                Object obj3 = objArr5[i34];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                int i35 = hashCode3 ^ (hashCode3 << 16);
                                int m17464c3 = m17464c(i35 >>> 7);
                                jArr = jArr7;
                                jArr2 = jArr6;
                                long j21 = i35 & 127;
                                int i36 = m17464c3 >> 3;
                                int i37 = (m17464c3 & 7) << 3;
                                long j22 = (jArr[i36] & (~(255 << i37))) | (j21 << i37);
                                jArr[i36] = j22;
                                jArr[(((m17464c3 - 7) & i33) + (i33 & 7)) >> 3] = j22;
                                objArr7[m17464c3] = obj3;
                                objArr8[m17464c3] = objArr6[i34];
                            } else {
                                jArr = jArr7;
                                jArr2 = jArr6;
                            }
                            i34++;
                            jArr6 = jArr2;
                            jArr7 = jArr;
                        }
                        m17464c = m17464c(i9);
                        this.f46122e++;
                        int i282 = this.f46123f;
                        long[] jArr52 = this.f46118a;
                        int i292 = m17464c >> 3;
                        long j192 = jArr52[i292];
                        int i302 = (m17464c & 7) << 3;
                        this.f46123f = i282 - (((j192 >> i302) & j8) != j9 ? 0 : 1);
                        int i312 = this.f46121d;
                        long j202 = (j192 & (~(j8 << i302))) | (j11 << i302);
                        jArr52[i292] = j202;
                        jArr52[(((m17464c - 7) & i312) + (i312 & 7)) >> 3] = j202;
                        return ~m17464c;
                    }
                }
                j8 = 255;
                j9 = 128;
                this.f46122e++;
                int i2822 = this.f46123f;
                long[] jArr522 = this.f46118a;
                int i2922 = m17464c >> 3;
                long j1922 = jArr522[i2922];
                int i3022 = (m17464c & 7) << 3;
                this.f46123f = i2822 - (((j1922 >> i3022) & j8) != j9 ? 0 : 1);
                int i3122 = this.f46121d;
                long j2022 = (j1922 & (~(j8 << i3022))) | (j11 << i3022);
                jArr522[i2922] = j2022;
                jArr522[(((m17464c - 7) & i3122) + (i3122 & 7)) >> 3] = j2022;
                return ~m17464c;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
            i10 = i16;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        r10 = -1;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17466e(Object obj) {
        int i8;
        int i9 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = hashCode ^ (hashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f46121d;
        int i13 = i10 >>> 7;
        loop0: while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f46118a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j8 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j9 = (i11 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i12;
                if (AbstractC5444k.m9023c(this.f46119b[i8], obj)) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i9 += 8;
            i13 = i14 + i9;
        }
        if (i8 >= 0) {
            return this.f46120c[i8];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10846z)) {
            return false;
        }
        C10846z c10846z = (C10846z) obj;
        if (c10846z.f46122e != this.f46122e) {
            return false;
        }
        Object[] objArr = this.f46119b;
        Object[] objArr2 = this.f46120c;
        long[] jArr = this.f46118a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            loop0: while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            int i11 = (i8 << 3) + i10;
                            Object obj2 = objArr[i11];
                            Object obj3 = objArr2[i11];
                            if (obj3 == null) {
                                if (c10846z.m17466e(obj2) != null || !c10846z.m17463b(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(c10846z.m17466e(obj2))) {
                                return false;
                            }
                        }
                        j8 >>= 8;
                    }
                    if (i9 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                }
                i8++;
            }
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public final void m17467f(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46121d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46118a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46123f = AbstractC10815F.m17364c(this.f46121d) - this.f46122e;
        this.f46119b = new Object[max];
        this.f46120c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        r10 = -1;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17468g(Object obj) {
        int i8;
        int i9 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = hashCode ^ (hashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f46121d;
        int i13 = i10 >>> 7;
        loop0: while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f46118a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j8 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j9 = (i11 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i12;
                if (AbstractC5444k.m9023c(this.f46119b[i8], obj)) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i9 += 8;
            i13 = i14 + i9;
        }
        if (i8 >= 0) {
            return m17469h(i8);
        }
        return null;
    }

    /* renamed from: h */
    public final Object m17469h(int i8) {
        this.f46122e--;
        long[] jArr = this.f46118a;
        int i9 = this.f46121d;
        int i10 = i8 >> 3;
        int i11 = (i8 & 7) << 3;
        long j8 = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        jArr[i10] = j8;
        jArr[(((i8 - 7) & i9) + (i9 & 7)) >> 3] = j8;
        this.f46119b[i8] = null;
        Object[] objArr = this.f46120c;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f46119b;
        Object[] objArr2 = this.f46120c;
        long[] jArr = this.f46118a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j8) < 128) {
                        int i12 = (i8 << 3) + i11;
                        Object obj = objArr[i12];
                        Object obj2 = objArr2[i12];
                        i9 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
                    }
                    j8 >>= 8;
                }
                if (i10 != 8) {
                    return i9;
                }
            }
            if (i8 == length) {
                return i9;
            }
            i8++;
        }
    }

    /* renamed from: i */
    public final void m17470i(Object obj, Object obj2) {
        int m17465d = m17465d(obj);
        if (m17465d < 0) {
            m17465d = ~m17465d;
        }
        this.f46119b[m17465d] = obj;
        this.f46120c[m17465d] = obj2;
    }

    public final String toString() {
        if (this.f46122e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f46119b;
        Object[] objArr2 = this.f46120c;
        long[] jArr = this.f46118a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j8) < 128) {
                            int i12 = (i8 << 3) + i11;
                            Object obj = objArr[i12];
                            Object obj2 = objArr2[i12];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i9++;
                            if (i9 < this.f46122e) {
                                sb.append(", ");
                            }
                        }
                        j8 >>= 8;
                    }
                    if (i10 != 8) {
                        break;
                    }
                }
                if (i8 == length) {
                    break;
                }
                i8++;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "s.append('}').toString()");
        return sb2;
    }

    public /* synthetic */ C10846z() {
        this(6);
    }
}
