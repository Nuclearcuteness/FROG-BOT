package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p008B.C0208P;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.C */
/* loaded from: classes.dex */
public final class C10812C {

    /* renamed from: a */
    public long[] f46014a;

    /* renamed from: b */
    public Object[] f46015b;

    /* renamed from: c */
    public int f46016c;

    /* renamed from: d */
    public int f46017d;

    /* renamed from: e */
    public int f46018e;

    public C10812C(int i8) {
        this.f46014a = AbstractC10815F.f46021a;
        this.f46015b = AbstractC10901a.f46492c;
        if (i8 >= 0) {
            m17356f(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final boolean m17351a(Object obj) {
        int i8 = this.f46017d;
        this.f46015b[m17354d(obj)] = obj;
        return this.f46017d != i8;
    }

    /* renamed from: b */
    public final void m17352b() {
        this.f46017d = 0;
        long[] jArr = this.f46014a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46014a;
            int i8 = this.f46016c;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        AbstractC1145n.m2273g0(this.f46015b, null, 0, this.f46016c);
        this.f46018e = AbstractC10815F.m17364c(this.f46016c) - this.f46017d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0070, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        r11 = -1;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17353c(Object obj) {
        int i8;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46016c;
        int i12 = (i9 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f46014a;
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
                if (AbstractC5444k.m9023c(this.f46015b[i8], obj)) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        return i8 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0252  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m17354d(Object obj) {
        long j8;
        long j9;
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        int i8;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 >>> 7;
        int i11 = i9 & 127;
        int i12 = this.f46016c;
        int i13 = i10 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr3 = this.f46014a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j10 = ((jArr3[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr3[i15] >>> i16);
            long j11 = i11;
            int i17 = i11;
            long j12 = j10 ^ (j11 * 72340172838076673L);
            for (long j13 = (~j12) & (j12 - 72340172838076673L) & (-9187201950435737472L); j13 != 0; j13 &= j13 - 1) {
                int numberOfTrailingZeros = (i13 + (Long.numberOfTrailingZeros(j13) >> 3)) & i12;
                if (AbstractC5444k.m9023c(this.f46015b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j10) << 6) & j10 & (-9187201950435737472L)) != 0) {
                int m17355e = m17355e(i10);
                long j14 = 255;
                if (this.f46018e == 0) {
                    long j15 = 254;
                    if (((this.f46014a[m17355e >> 3] >> ((m17355e & 7) << 3)) & 255) != 254) {
                        int i18 = this.f46016c;
                        if (i18 > 8) {
                            j9 = 128;
                            if (Long.compare((this.f46017d * 32) ^ Long.MIN_VALUE, (i18 * 25) ^ Long.MIN_VALUE) <= 0) {
                                long[] jArr4 = this.f46014a;
                                int i19 = this.f46016c;
                                Object[] objArr2 = this.f46015b;
                                AbstractC10815F.m17362a(jArr4, i19);
                                int i20 = 0;
                                int i21 = -1;
                                while (i20 != i19) {
                                    int i22 = i20 >> 3;
                                    int i23 = (i20 & 7) << 3;
                                    long j16 = (jArr4[i22] >> i23) & j14;
                                    if (j16 == 128) {
                                        i21 = i20;
                                        i20++;
                                    } else if (j16 != j15) {
                                        i20++;
                                    } else {
                                        Object obj2 = objArr2[i20];
                                        int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                        int i24 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int m17355e2 = m17355e(i24);
                                        int i25 = i24 & i19;
                                        long j17 = j14;
                                        if (((m17355e2 - i25) & i19) / 8 == ((i20 - i25) & i19) / 8) {
                                            jArr4[i22] = ((r23 & 127) << i23) | (jArr4[i22] & (~(j17 << i23)));
                                            jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i20++;
                                        } else {
                                            int i26 = m17355e2 >> 3;
                                            long j18 = jArr4[i26];
                                            int i27 = (m17355e2 & 7) << 3;
                                            if (((j18 >> i27) & j17) == 128) {
                                                int i28 = i20;
                                                objArr = objArr2;
                                                jArr4[i26] = ((~(j17 << i27)) & j18) | ((r23 & 127) << i27);
                                                jArr4[i22] = (jArr4[i22] & (~(j17 << i23))) | (128 << i23);
                                                objArr[m17355e2] = objArr[i28];
                                                objArr[i28] = null;
                                                i8 = i28;
                                                i21 = i8;
                                            } else {
                                                objArr = objArr2;
                                                int i29 = i20;
                                                jArr4[i26] = ((r23 & 127) << i27) | ((~(j17 << i27)) & j18);
                                                if (i21 == -1) {
                                                    i21 = AbstractC10815F.m17363b(jArr4, i29 + 1, i19);
                                                }
                                                objArr[i21] = objArr[m17355e2];
                                                objArr[m17355e2] = objArr[i29];
                                                objArr[i29] = objArr[i21];
                                                i8 = i29 - 1;
                                            }
                                            jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i20 = i8 + 1;
                                            objArr2 = objArr;
                                        }
                                        j14 = j17;
                                        j15 = 254;
                                    }
                                }
                                j8 = j14;
                                this.f46018e = AbstractC10815F.m17364c(this.f46016c) - this.f46017d;
                                m17355e = m17355e(i10);
                                this.f46017d++;
                                int i30 = this.f46018e;
                                long[] jArr5 = this.f46014a;
                                int i31 = m17355e >> 3;
                                long j19 = jArr5[i31];
                                int i32 = (m17355e & 7) << 3;
                                this.f46018e = i30 - (((j19 >> i32) & j8) == j9 ? 1 : 0);
                                int i33 = this.f46016c;
                                long j20 = (j19 & (~(j8 << i32))) | (j11 << i32);
                                jArr5[i31] = j20;
                                jArr5[(((m17355e - 7) & i33) + (i33 & 7)) >> 3] = j20;
                                return m17355e;
                            }
                        } else {
                            j9 = 128;
                        }
                        j8 = 255;
                        int m17365d = AbstractC10815F.m17365d(this.f46016c);
                        long[] jArr6 = this.f46014a;
                        Object[] objArr3 = this.f46015b;
                        int i34 = this.f46016c;
                        m17356f(m17365d);
                        long[] jArr7 = this.f46014a;
                        Object[] objArr4 = this.f46015b;
                        int i35 = this.f46016c;
                        int i36 = 0;
                        while (i36 < i34) {
                            if (((jArr6[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j9) {
                                Object obj3 = objArr3[i36];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                int i37 = hashCode3 ^ (hashCode3 << 16);
                                int m17355e3 = m17355e(i37 >>> 7);
                                jArr = jArr7;
                                jArr2 = jArr6;
                                long j21 = i37 & 127;
                                int i38 = m17355e3 >> 3;
                                int i39 = (m17355e3 & 7) << 3;
                                long j22 = (jArr[i38] & (~(255 << i39))) | (j21 << i39);
                                jArr[i38] = j22;
                                jArr[(((m17355e3 - 7) & i35) + (i35 & 7)) >> 3] = j22;
                                objArr4[m17355e3] = obj3;
                            } else {
                                jArr = jArr7;
                                jArr2 = jArr6;
                            }
                            i36++;
                            jArr6 = jArr2;
                            jArr7 = jArr;
                        }
                        m17355e = m17355e(i10);
                        this.f46017d++;
                        int i302 = this.f46018e;
                        long[] jArr52 = this.f46014a;
                        int i312 = m17355e >> 3;
                        long j192 = jArr52[i312];
                        int i322 = (m17355e & 7) << 3;
                        this.f46018e = i302 - (((j192 >> i322) & j8) == j9 ? 1 : 0);
                        int i332 = this.f46016c;
                        long j202 = (j192 & (~(j8 << i322))) | (j11 << i322);
                        jArr52[i312] = j202;
                        jArr52[(((m17355e - 7) & i332) + (i332 & 7)) >> 3] = j202;
                        return m17355e;
                    }
                }
                j8 = 255;
                j9 = 128;
                this.f46017d++;
                int i3022 = this.f46018e;
                long[] jArr522 = this.f46014a;
                int i3122 = m17355e >> 3;
                long j1922 = jArr522[i3122];
                int i3222 = (m17355e & 7) << 3;
                this.f46018e = i3022 - (((j1922 >> i3222) & j8) == j9 ? 1 : 0);
                int i3322 = this.f46016c;
                long j2022 = (j1922 & (~(j8 << i3222))) | (j11 << i3222);
                jArr522[i3122] = j2022;
                jArr522[(((m17355e - 7) & i3322) + (i3322 & 7)) >> 3] = j2022;
                return m17355e;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
            i11 = i17;
        }
    }

    /* renamed from: e */
    public final int m17355e(int i8) {
        int i9 = this.f46016c;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46014a;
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
        if (!(obj instanceof C10812C)) {
            return false;
        }
        C10812C c10812c = (C10812C) obj;
        if (c10812c.f46017d != this.f46017d) {
            return false;
        }
        Object[] objArr = this.f46015b;
        long[] jArr = this.f46014a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128 && !c10812c.m17353c(objArr[(i8 << 3) + i10])) {
                            return false;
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
    public final void m17356f(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46016c = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46014a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46018e = AbstractC10815F.m17364c(this.f46016c) - this.f46017d;
        this.f46015b = new Object[max];
    }

    /* renamed from: g */
    public final boolean m17357g() {
        return this.f46017d == 0;
    }

    /* renamed from: h */
    public final boolean m17358h() {
        return this.f46017d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.f46015b;
        long[] jArr = this.f46014a;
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
                        Object obj = objArr[(i8 << 3) + i11];
                        i9 += obj != null ? obj.hashCode() : 0;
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
    public final void m17359i(C10812C c10812c) {
        AbstractC5444k.m9028h(c10812c, "elements");
        Object[] objArr = c10812c.f46015b;
        long[] jArr = c10812c.f46014a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j8) < 128) {
                        Object obj = objArr[(i8 << 3) + i10];
                        this.f46015b[m17354d(obj)] = obj;
                    }
                    j8 >>= 8;
                }
                if (i9 != 8) {
                    return;
                }
            }
            if (i8 == length) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        r11 = -1;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17360j(Object obj) {
        int i8;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46016c;
        int i12 = (i9 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f46014a;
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
                if (AbstractC5444k.m9023c(this.f46015b[i8], obj)) {
                    break loop0;
                }
                j10 &= j10 - 1;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        boolean z8 = i8 >= 0;
        if (z8) {
            m17361k(i8);
        }
        return z8;
    }

    /* renamed from: k */
    public final void m17361k(int i8) {
        this.f46017d--;
        long[] jArr = this.f46014a;
        int i9 = this.f46016c;
        int i10 = i8 >> 3;
        int i11 = (i8 & 7) << 3;
        long j8 = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        jArr[i10] = j8;
        jArr[(((i8 - 7) & i9) + (i9 & 7)) >> 3] = j8;
        this.f46015b[i8] = null;
    }

    public final String toString() {
        C0208P c0208p = new C0208P(24, this);
        StringBuilder sb = new StringBuilder("[");
        Object[] objArr = this.f46015b;
        long[] jArr = this.f46014a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            int i9 = 0;
            loop0: while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j8) < 128) {
                            Object obj = objArr[(i8 << 3) + i11];
                            if (i9 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i9 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append((CharSequence) c0208p.mo350c(obj));
                            i9++;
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
            String sb2 = sb.toString();
            AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
        sb.append((CharSequence) "]");
        String sb22 = sb.toString();
        AbstractC5444k.m9027g(sb22, "StringBuilder().apply(builderAction).toString()");
        return sb22;
    }

    public /* synthetic */ C10812C() {
        this(6);
    }
}
