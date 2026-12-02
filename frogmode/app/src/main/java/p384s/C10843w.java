package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.NoSuchElementException;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.w */
/* loaded from: classes.dex */
public final class C10843w {

    /* renamed from: a */
    public long[] f46104a;

    /* renamed from: b */
    public Object[] f46105b;

    /* renamed from: c */
    public int[] f46106c;

    /* renamed from: d */
    public int f46107d;

    /* renamed from: e */
    public int f46108e;

    /* renamed from: f */
    public int f46109f;

    public C10843w(int i8) {
        this.f46104a = AbstractC10815F.f46021a;
        this.f46105b = AbstractC10901a.f46492c;
        this.f46106c = AbstractC10831k.f46054a;
        if (i8 >= 0) {
            m17451e(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final int m17447a(int i8) {
        int i9 = this.f46107d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46104a;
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

    /* JADX WARN: Removed duplicated region for block: B:64:0x027c  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m17448b(Object obj) {
        long j8;
        long j9;
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        int[] iArr;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i8 = hashCode ^ (hashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f46107d;
        int i12 = i9 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr3 = this.f46104a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr3[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr3[i14] >>> i15);
            long j11 = i10;
            int i16 = i10;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int numberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j13) >> 3)) & i11;
                if (AbstractC5444k.m9023c(this.f46105b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int m17447a = m17447a(i9);
                long j14 = 255;
                if (this.f46109f == 0) {
                    long j15 = 254;
                    if (((this.f46104a[m17447a >> 3] >> ((m17447a & 7) << 3)) & 255) != 254) {
                        int i17 = this.f46107d;
                        if (i17 > 8) {
                            j9 = 128;
                            if (Long.compare((this.f46108e * 32) ^ Long.MIN_VALUE, (i17 * 25) ^ Long.MIN_VALUE) <= 0) {
                                long[] jArr4 = this.f46104a;
                                int i18 = this.f46107d;
                                Object[] objArr2 = this.f46105b;
                                int[] iArr2 = this.f46106c;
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
                                        Object obj2 = objArr2[i20];
                                        int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                        long j17 = j14;
                                        int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int m17447a2 = m17447a(i24);
                                        int i25 = i24 & i18;
                                        if (((m17447a2 - i25) & i18) / 8 == ((i20 - i25) & i18) / 8) {
                                            jArr4[i21] = ((~(j17 << i22)) & jArr4[i21]) | ((r24 & 127) << i22);
                                            jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i20++;
                                        } else {
                                            int i26 = m17447a2 >> 3;
                                            long j18 = jArr4[i26];
                                            int i27 = (m17447a2 & 7) << 3;
                                            if (((j18 >> i27) & j17) == 128) {
                                                objArr = objArr2;
                                                jArr4[i26] = ((~(j17 << i27)) & j18) | ((r24 & 127) << i27);
                                                jArr4[i21] = (jArr4[i21] & (~(j17 << i22))) | (128 << i22);
                                                objArr[m17447a2] = objArr[i20];
                                                objArr[i20] = null;
                                                iArr2[m17447a2] = iArr2[i20];
                                                iArr2[i20] = 0;
                                                iArr = iArr2;
                                                i19 = i20;
                                            } else {
                                                objArr = objArr2;
                                                iArr = iArr2;
                                                jArr4[i26] = ((~(j17 << i27)) & j18) | ((r24 & 127) << i27);
                                                if (i19 == -1) {
                                                    i19 = AbstractC10815F.m17363b(jArr4, i20 + 1, i18);
                                                }
                                                objArr[i19] = objArr[m17447a2];
                                                objArr[m17447a2] = objArr[i20];
                                                objArr[i20] = objArr[i19];
                                                iArr[i19] = iArr[m17447a2];
                                                iArr[m17447a2] = iArr[i20];
                                                iArr[i20] = iArr[i19];
                                                i20--;
                                            }
                                            jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i20++;
                                            iArr2 = iArr;
                                            objArr2 = objArr;
                                        }
                                        j14 = j17;
                                        j15 = 254;
                                    }
                                }
                                j8 = j14;
                                this.f46109f = AbstractC10815F.m17364c(this.f46107d) - this.f46108e;
                                m17447a = m17447a(i9);
                                this.f46108e++;
                                int i28 = this.f46109f;
                                long[] jArr5 = this.f46104a;
                                int i29 = m17447a >> 3;
                                long j19 = jArr5[i29];
                                int i30 = (m17447a & 7) << 3;
                                this.f46109f = i28 - (((j19 >> i30) & j8) != j9 ? 0 : 1);
                                int i31 = this.f46107d;
                                long j20 = (j19 & (~(j8 << i30))) | (j11 << i30);
                                jArr5[i29] = j20;
                                jArr5[(((m17447a - 7) & i31) + (i31 & 7)) >> 3] = j20;
                                return ~m17447a;
                            }
                        } else {
                            j9 = 128;
                        }
                        j8 = 255;
                        int m17365d = AbstractC10815F.m17365d(this.f46107d);
                        long[] jArr6 = this.f46104a;
                        Object[] objArr3 = this.f46105b;
                        int[] iArr3 = this.f46106c;
                        int i32 = this.f46107d;
                        m17451e(m17365d);
                        long[] jArr7 = this.f46104a;
                        Object[] objArr4 = this.f46105b;
                        int[] iArr4 = this.f46106c;
                        int i33 = this.f46107d;
                        int i34 = 0;
                        while (i34 < i32) {
                            if (((jArr6[i34 >> 3] >> ((i34 & 7) << 3)) & 255) < j9) {
                                Object obj3 = objArr3[i34];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                int i35 = hashCode3 ^ (hashCode3 << 16);
                                int m17447a3 = m17447a(i35 >>> 7);
                                jArr = jArr7;
                                jArr2 = jArr6;
                                long j21 = i35 & 127;
                                int i36 = m17447a3 >> 3;
                                int i37 = (m17447a3 & 7) << 3;
                                long j22 = (jArr[i36] & (~(255 << i37))) | (j21 << i37);
                                jArr[i36] = j22;
                                jArr[(((m17447a3 - 7) & i33) + (i33 & 7)) >> 3] = j22;
                                objArr4[m17447a3] = obj3;
                                iArr4[m17447a3] = iArr3[i34];
                            } else {
                                jArr = jArr7;
                                jArr2 = jArr6;
                            }
                            i34++;
                            jArr6 = jArr2;
                            jArr7 = jArr;
                        }
                        m17447a = m17447a(i9);
                        this.f46108e++;
                        int i282 = this.f46109f;
                        long[] jArr52 = this.f46104a;
                        int i292 = m17447a >> 3;
                        long j192 = jArr52[i292];
                        int i302 = (m17447a & 7) << 3;
                        this.f46109f = i282 - (((j192 >> i302) & j8) != j9 ? 0 : 1);
                        int i312 = this.f46107d;
                        long j202 = (j192 & (~(j8 << i302))) | (j11 << i302);
                        jArr52[i292] = j202;
                        jArr52[(((m17447a - 7) & i312) + (i312 & 7)) >> 3] = j202;
                        return ~m17447a;
                    }
                }
                j8 = 255;
                j9 = 128;
                this.f46108e++;
                int i2822 = this.f46109f;
                long[] jArr522 = this.f46104a;
                int i2922 = m17447a >> 3;
                long j1922 = jArr522[i2922];
                int i3022 = (m17447a & 7) << 3;
                this.f46109f = i2822 - (((j1922 >> i3022) & j8) != j9 ? 0 : 1);
                int i3122 = this.f46107d;
                long j2022 = (j1922 & (~(j8 << i3022))) | (j11 << i3022);
                jArr522[i2922] = j2022;
                jArr522[(((m17447a - 7) & i3122) + (i3122 & 7)) >> 3] = j2022;
                return ~m17447a;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
            i10 = i16;
        }
    }

    /* renamed from: c */
    public final int m17449c(Object obj) {
        int i8 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46107d;
        int i12 = i9 >>> 7;
        while (true) {
            int i13 = i12 & i11;
            long[] jArr = this.f46104a;
            int i14 = i13 >> 3;
            int i15 = (i13 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = (i10 * 72340172838076673L) ^ j8;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i13) & i11;
                if (AbstractC5444k.m9023c(this.f46105b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i8 += 8;
            i12 = i13 + i8;
        }
    }

    /* renamed from: d */
    public final int m17450d(Object obj) {
        int m17449c = m17449c(obj);
        if (m17449c >= 0) {
            return this.f46106c[m17449c];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    /* renamed from: e */
    public final void m17451e(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46107d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46104a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46109f = AbstractC10815F.m17364c(this.f46107d) - this.f46108e;
        this.f46105b = new Object[max];
        this.f46106c = new int[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10843w)) {
            return false;
        }
        C10843w c10843w = (C10843w) obj;
        if (c10843w.f46108e != this.f46108e) {
            return false;
        }
        Object[] objArr = this.f46105b;
        int[] iArr = this.f46106c;
        long[] jArr = this.f46104a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            int i11 = (i8 << 3) + i10;
                            if (iArr[i11] != c10843w.m17450d(objArr[i11])) {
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
        }
        return true;
    }

    /* renamed from: f */
    public final void m17452f(int i8) {
        this.f46108e--;
        long[] jArr = this.f46104a;
        int i9 = this.f46107d;
        int i10 = i8 >> 3;
        int i11 = (i8 & 7) << 3;
        long j8 = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        jArr[i10] = j8;
        jArr[(((i8 - 7) & i9) + (i9 & 7)) >> 3] = j8;
        this.f46105b[i8] = null;
    }

    /* renamed from: g */
    public final void m17453g(int i8, Object obj) {
        int m17448b = m17448b(obj);
        if (m17448b < 0) {
            m17448b = ~m17448b;
        }
        this.f46105b[m17448b] = obj;
        this.f46106c[m17448b] = i8;
    }

    public final int hashCode() {
        Object[] objArr = this.f46105b;
        int[] iArr = this.f46106c;
        long[] jArr = this.f46104a;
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
                        i9 += iArr[i12] ^ (obj != null ? obj.hashCode() : 0);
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

    public final String toString() {
        if (this.f46108e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f46105b;
        int[] iArr = this.f46106c;
        long[] jArr = this.f46104a;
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
                            int i13 = iArr[i12];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i13);
                            i9++;
                            if (i9 < this.f46108e) {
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

    public /* synthetic */ C10843w() {
        this(6);
    }
}
