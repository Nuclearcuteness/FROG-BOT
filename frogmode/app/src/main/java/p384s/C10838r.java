package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.r */
/* loaded from: classes.dex */
public final class C10838r {

    /* renamed from: a */
    public long[] f46076a;

    /* renamed from: b */
    public int[] f46077b;

    /* renamed from: c */
    public Object[] f46078c;

    /* renamed from: d */
    public int f46079d;

    /* renamed from: e */
    public int f46080e;

    /* renamed from: f */
    public int f46081f;

    public C10838r(int i8) {
        this.f46076a = AbstractC10815F.f46021a;
        this.f46077b = AbstractC10831k.f46054a;
        this.f46078c = AbstractC10901a.f46492c;
        if (i8 >= 0) {
            m17425g(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final void m17419a() {
        this.f46080e = 0;
        long[] jArr = this.f46076a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46076a;
            int i8 = this.f46079d;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        AbstractC1145n.m2273g0(this.f46078c, null, 0, this.f46079d);
        this.f46081f = AbstractC10815F.m17364c(this.f46079d) - this.f46080e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
    
        r11 = -1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17420b(int i8) {
        int i9;
        int i10 = (-862048943) * i8;
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 & 127;
        int i13 = this.f46079d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f46076a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j8 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j9 = (i12 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i9 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i13;
                if (this.f46077b[i9] == i8) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        return i9 >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
    
        r11 = -1;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17421c(int i8) {
        int i9;
        int i10 = (-862048943) * i8;
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 & 127;
        int i13 = this.f46079d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f46076a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j8 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j9 = (i12 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i9 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i13;
                if (this.f46077b[i9] == i8) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        return i9 >= 0;
    }

    /* renamed from: d */
    public final int m17422d(int i8) {
        long j8;
        long j9;
        int i9;
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        int i10 = i8 * (-862048943);
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f46079d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr3 = this.f46076a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            int i19 = i16;
            long j10 = (((-i18) >> 63) & (jArr3[i17 + 1] << (64 - i18))) | (jArr3[i17] >>> i18);
            long j11 = i13;
            int i20 = i13;
            int i21 = -862048943;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            long j13 = -9187201950435737472L;
            long j14 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L);
            while (j14 != 0) {
                int numberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j14) >> 3)) & i14;
                long j15 = j13;
                if (this.f46077b[numberOfTrailingZeros] == i8) {
                    return numberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                j13 = j15;
            }
            if ((((~j10) << 6) & j10 & j13) != 0) {
                int m17423e = m17423e(i12);
                long j16 = 255;
                if (this.f46081f != 0 || ((this.f46076a[m17423e >> 3] >> ((m17423e & 7) << 3)) & 255) == 254) {
                    j8 = 255;
                    j9 = 128;
                    i9 = 0;
                } else {
                    int i22 = this.f46079d;
                    if (i22 > 8) {
                        j9 = 128;
                        if (Long.compare((this.f46080e * 32) ^ Long.MIN_VALUE, (i22 * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.f46076a;
                            int i23 = this.f46079d;
                            int[] iArr = this.f46077b;
                            Object[] objArr2 = this.f46078c;
                            AbstractC10815F.m17362a(jArr4, i23);
                            int i24 = -1;
                            int i25 = 0;
                            while (i25 != i23) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j17 = (jArr4[i26] >> i27) & j16;
                                if (j17 == 128) {
                                    int i28 = i25;
                                    i25++;
                                    i24 = i28;
                                } else if (j17 != 254) {
                                    i25++;
                                } else {
                                    int i29 = iArr[i25] * i21;
                                    long j18 = j16;
                                    int i30 = (i29 ^ (i29 << 16)) >>> 7;
                                    int m17423e2 = m17423e(i30);
                                    int i31 = i30 & i23;
                                    if (((m17423e2 - i31) & i23) / 8 == ((i25 - i31) & i23) / 8) {
                                        jArr4[i26] = ((r24 & 127) << i27) | (jArr4[i26] & (~(j18 << i27)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                    } else {
                                        int i32 = m17423e2 >> 3;
                                        long j19 = jArr4[i32];
                                        int i33 = (m17423e2 & 7) << 3;
                                        if (((j19 >> i33) & j18) == 128) {
                                            jArr4[i32] = (j19 & (~(j18 << i33))) | ((r24 & 127) << i33);
                                            jArr4[i26] = (jArr4[i26] & (~(j18 << i27))) | (128 << i27);
                                            iArr[m17423e2] = iArr[i25];
                                            iArr[i25] = 0;
                                            objArr2[m17423e2] = objArr2[i25];
                                            objArr2[i25] = null;
                                            objArr = objArr2;
                                            i24 = i25;
                                        } else {
                                            objArr = objArr2;
                                            jArr4[i32] = (j19 & (~(j18 << i33))) | ((r24 & 127) << i33);
                                            if (i24 == -1) {
                                                i24 = AbstractC10815F.m17363b(jArr4, i25 + 1, i23);
                                            }
                                            iArr[i24] = iArr[m17423e2];
                                            iArr[m17423e2] = iArr[i25];
                                            iArr[i25] = iArr[i24];
                                            objArr[i24] = objArr[m17423e2];
                                            objArr[m17423e2] = objArr[i25];
                                            objArr[i25] = objArr[i24];
                                            i25--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i25++;
                                        objArr2 = objArr;
                                    }
                                    j16 = j18;
                                    i21 = -862048943;
                                }
                            }
                            j8 = j16;
                            i9 = 0;
                            this.f46081f = AbstractC10815F.m17364c(this.f46079d) - this.f46080e;
                            m17423e = m17423e(i12);
                        }
                    } else {
                        j9 = 128;
                    }
                    j8 = 255;
                    i9 = 0;
                    int m17365d = AbstractC10815F.m17365d(this.f46079d);
                    long[] jArr5 = this.f46076a;
                    int[] iArr2 = this.f46077b;
                    Object[] objArr3 = this.f46078c;
                    int i34 = this.f46079d;
                    m17425g(m17365d);
                    long[] jArr6 = this.f46076a;
                    int[] iArr3 = this.f46077b;
                    Object[] objArr4 = this.f46078c;
                    int i35 = this.f46079d;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr5[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j9) {
                            int i37 = iArr2[i36];
                            int i38 = i37 * (-862048943);
                            int i39 = i38 ^ (i38 << 16);
                            int m17423e3 = m17423e(i39 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j20 = i39 & 127;
                            int i40 = m17423e3 >> 3;
                            int i41 = (m17423e3 & 7) << 3;
                            long j21 = (jArr[i40] & (~(255 << i41))) | (j20 << i41);
                            jArr[i40] = j21;
                            jArr[(((m17423e3 - 7) & i35) + (i35 & 7)) >> 3] = j21;
                            iArr3[m17423e3] = i37;
                            objArr4[m17423e3] = objArr3[i36];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i36++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    m17423e = m17423e(i12);
                }
                this.f46080e++;
                int i42 = this.f46081f;
                long[] jArr7 = this.f46076a;
                int i43 = m17423e >> 3;
                long j22 = jArr7[i43];
                int i44 = (m17423e & 7) << 3;
                if (((j22 >> i44) & j8) == j9) {
                    i9 = 1;
                }
                this.f46081f = i42 - i9;
                int i45 = this.f46079d;
                long j23 = (j22 & (~(j8 << i44))) | (j11 << i44);
                jArr7[i43] = j23;
                jArr7[(((m17423e - 7) & i45) + (i45 & 7)) >> 3] = j23;
                return m17423e;
            }
            i16 = i19 + 8;
            i15 = (i15 + i16) & i14;
            i13 = i20;
        }
    }

    /* renamed from: e */
    public final int m17423e(int i8) {
        int i9 = this.f46079d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46076a;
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10838r)) {
            return false;
        }
        C10838r c10838r = (C10838r) obj;
        if (c10838r.f46080e != this.f46080e) {
            return false;
        }
        int[] iArr = this.f46077b;
        Object[] objArr = this.f46078c;
        long[] jArr = this.f46076a;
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
                            int i12 = iArr[i11];
                            Object obj2 = objArr[i11];
                            if (obj2 == null) {
                                if (c10838r.m17424f(i12) != null || !c10838r.m17421c(i12)) {
                                    break loop0;
                                }
                            } else if (!obj2.equals(c10838r.m17424f(i12))) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        r10 = -1;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17424f(int i8) {
        int i9;
        int i10 = (-862048943) * i8;
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 & 127;
        int i13 = this.f46079d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f46076a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j8 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j9 = (i12 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i9 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i13;
                if (this.f46077b[i9] == i8) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        if (i9 >= 0) {
            return this.f46078c[i9];
        }
        return null;
    }

    /* renamed from: g */
    public final void m17425g(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46079d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46076a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46081f = AbstractC10815F.m17364c(this.f46079d) - this.f46080e;
        this.f46077b = new int[max];
        this.f46078c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        r10 = -1;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17426h(int i8) {
        int i9;
        int i10 = (-862048943) * i8;
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 & 127;
        int i13 = this.f46079d;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f46076a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j8 = ((jArr[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr[i16] >>> i17);
            long j9 = (i12 * 72340172838076673L) ^ j8;
            long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j10 == 0) {
                    break;
                }
                i9 = ((Long.numberOfTrailingZeros(j10) >> 3) + i14) & i13;
                if (this.f46077b[i9] == i8) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
        }
        if (i9 < 0) {
            return null;
        }
        this.f46080e--;
        long[] jArr2 = this.f46076a;
        int i18 = this.f46079d;
        int i19 = i9 >> 3;
        int i20 = (i9 & 7) << 3;
        long j11 = (jArr2[i19] & (~(255 << i20))) | (254 << i20);
        jArr2[i19] = j11;
        jArr2[(((i9 - 7) & i18) + (i18 & 7)) >> 3] = j11;
        Object[] objArr = this.f46078c;
        Object obj = objArr[i9];
        objArr[i9] = null;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.f46077b;
        Object[] objArr = this.f46078c;
        long[] jArr = this.f46076a;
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
                        int i13 = iArr[i12];
                        Object obj = objArr[i12];
                        i9 += (obj != null ? obj.hashCode() : 0) ^ i13;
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
    public final void m17427i(int i8, Object obj) {
        int m17422d = m17422d(i8);
        this.f46077b[m17422d] = i8;
        this.f46078c[m17422d] = obj;
    }

    public final String toString() {
        if (this.f46080e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f46077b;
        Object[] objArr = this.f46078c;
        long[] jArr = this.f46076a;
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
                            int i13 = iArr[i12];
                            Object obj = objArr[i12];
                            sb.append(i13);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i9++;
                            if (i9 < this.f46080e) {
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

    public /* synthetic */ C10838r() {
        this(6);
    }
}
