package p384s;

import java.util.NoSuchElementException;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: s.p */
/* loaded from: classes.dex */
public final class C10836p {

    /* renamed from: a */
    public long[] f46068a = AbstractC10815F.f46021a;

    /* renamed from: b */
    public int[] f46069b;

    /* renamed from: c */
    public int[] f46070c;

    /* renamed from: d */
    public int f46071d;

    /* renamed from: e */
    public int f46072e;

    /* renamed from: f */
    public int f46073f;

    public C10836p() {
        int[] iArr = AbstractC10831k.f46054a;
        this.f46069b = iArr;
        this.f46070c = iArr;
        m17411f(AbstractC10815F.m17367f(6));
    }

    /* renamed from: a */
    public final void m17406a() {
        this.f46072e = 0;
        long[] jArr = this.f46068a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46068a;
            int i8 = this.f46071d;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        this.f46073f = AbstractC10815F.m17364c(this.f46071d) - this.f46072e;
    }

    /* renamed from: b */
    public final int m17407b(int i8) {
        int i9 = this.f46071d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46068a;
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

    /* renamed from: c */
    public final int m17408c(int i8) {
        int i9 = (-862048943) * i8;
        int i10 = i9 ^ (i9 << 16);
        int i11 = i10 & 127;
        int i12 = this.f46071d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f46068a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j8 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j9 = (i11 * 72340172838076673L) ^ j8;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i13) & i12;
                if (this.f46069b[numberOfTrailingZeros] == i8) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
    }

    /* renamed from: d */
    public final int m17409d(int i8) {
        int m17408c = m17408c(i8);
        if (m17408c >= 0) {
            return this.f46070c[m17408c];
        }
        throw new NoSuchElementException(AbstractC10303E.m16467u(i8, "Cannot find value for key "));
    }

    /* renamed from: e */
    public final int m17410e(int i8) {
        int m17408c = m17408c(i8);
        if (m17408c >= 0) {
            return this.f46070c[m17408c];
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10836p)) {
            return false;
        }
        C10836p c10836p = (C10836p) obj;
        if (c10836p.f46072e != this.f46072e) {
            return false;
        }
        int[] iArr = this.f46069b;
        int[] iArr2 = this.f46070c;
        long[] jArr = this.f46068a;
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
                            if (iArr2[i11] != c10836p.m17409d(iArr[i11])) {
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
    public final void m17411f(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46071d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46068a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46073f = AbstractC10815F.m17364c(this.f46071d) - this.f46072e;
        this.f46069b = new int[max];
        this.f46070c = new int[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007b, code lost:
    
        if (((((~r7) << 6) & r7) & r11) == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        r2 = m17407b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
    
        if (r40.f46073f != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0099, code lost:
    
        if (((r40.f46068a[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        r2 = r40.f46071d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a7, code lost:
    
        if (r2 <= 8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a9, code lost:
    
        r16 = 128;
        r2 = java.lang.Long.compare((r40.f46072e * 32) ^ Long.MIN_VALUE, (r2 * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bb, code lost:
    
        if (r2 > 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bd, code lost:
    
        r2 = r40.f46068a;
        r3 = r40.f46071d;
        r5 = r40.f46069b;
        r6 = r40.f46070c;
        p384s.AbstractC10815F.m17362a(r2, r3);
        r21 = 255;
        r7 = 0;
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ce, code lost:
    
        if (r7 == r3) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d0, code lost:
    
        r12 = r7 >> 3;
        r25 = (r7 & 7) << 3;
        r23 = (r2[r12] >> r25) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00de, code lost:
    
        if (r23 != 128) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ea, code lost:
    
        if (r23 == 254) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ef, code lost:
    
        r23 = r5[r7] * r13;
        r13 = (r23 ^ (r23 << 16)) >>> 7;
        r26 = m17407b(r13);
        r13 = r13 & r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0115, code lost:
    
        if ((((r26 - r13) & r3) / 8) != (((r7 - r13) & r3) / 8)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0117, code lost:
    
        r2[r12] = (r2[r12] & (~(255 << r25))) | ((r23 & 127) << r25);
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r7 = r7 + 1;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0137, code lost:
    
        r13 = -862048943;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x013c, code lost:
    
        r33 = r9;
        r8 = r26 >> 3;
        r13 = r2[r8];
        r9 = (r26 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x014c, code lost:
    
        if (((r13 >> r9) & 255) != 128) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x014e, code lost:
    
        r35 = r5;
        r36 = r6;
        r2[r8] = ((~(255 << r9)) & r13) | ((r23 & 127) << r9);
        r2[r12] = (r2[r12] & (~(255 << r25))) | (128 << r25);
        r35[r26] = r35[r7];
        r35[r7] = 0;
        r36[r26] = r36[r7];
        r36[r7] = 0;
        r11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01ad, code lost:
    
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r7 = r7 + 1;
        r9 = r33;
        r5 = r35;
        r6 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0178, code lost:
    
        r35 = r5;
        r36 = r6;
        r2[r8] = ((~(255 << r9)) & r13) | ((r23 & 127) << r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018b, code lost:
    
        if (r11 != (-1)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018d, code lost:
    
        r11 = p384s.AbstractC10815F.m17363b(r2, r7 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0193, code lost:
    
        r35[r11] = r35[r26];
        r35[r26] = r35[r7];
        r35[r7] = r35[r11];
        r36[r11] = r36[r26];
        r36[r26] = r36[r7];
        r36[r7] = r36[r11];
        r7 = r7 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ec, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e0, code lost:
    
        r11 = r7;
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01c2, code lost:
    
        r33 = r9;
        r40.f46073f = p384s.AbstractC10815F.m17364c(r40.f46071d) - r40.f46072e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x024d, code lost:
    
        r2 = m17407b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0251, code lost:
    
        r40.f46072e++;
        r1 = r40.f46073f;
        r3 = r40.f46068a;
        r4 = r2 >> 3;
        r5 = r3[r4];
        r7 = (r2 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0269, code lost:
    
        if (((r5 >> r7) & r21) != r16) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x026b, code lost:
    
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x026c, code lost:
    
        r40.f46073f = r1 - r15;
        r1 = r40.f46071d;
        r5 = (r5 & (~(r21 << r7))) | (r33 << r7);
        r3[r4] = r5;
        r3[(((r2 - 7) & r1) + (r1 & 7)) >> 3] = r5;
        r1 = ~r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01d3, code lost:
    
        r33 = r9;
        r21 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01e0, code lost:
    
        r2 = p384s.AbstractC10815F.m17365d(r40.f46071d);
        r3 = r40.f46068a;
        r5 = r40.f46069b;
        r6 = r40.f46070c;
        r7 = r40.f46071d;
        m17411f(r2);
        r2 = r40.f46068a;
        r8 = r40.f46069b;
        r9 = r40.f46070c;
        r10 = r40.f46071d;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fa, code lost:
    
        if (r11 >= r7) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0209, code lost:
    
        if (((r3[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= r16) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x020b, code lost:
    
        r12 = r5[r11];
        r13 = r12 * (-862048943);
        r13 = r13 ^ (r13 << 16);
        r14 = m17407b(r13 >>> 7);
        r18 = r2;
        r1 = r13 & 127;
        r13 = r14 >> 3;
        r19 = (r14 & 7) << 3;
        r1 = (r18[r13] & (~(255 << r19))) | (r1 << r19);
        r18[r13] = r1;
        r18[(((r14 - 7) & r10) + (r10 & 7)) >> 3] = r1;
        r8[r14] = r12;
        r9[r14] = r6[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0246, code lost:
    
        r11 = r11 + 1;
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0244, code lost:
    
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01dd, code lost:
    
        r16 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x009b, code lost:
    
        r33 = r9;
        r21 = 255;
        r16 = 128;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17412g(int i8, int i9) {
        int i10;
        int i11 = i8;
        int i12 = i11 * (-862048943);
        int i13 = i12 ^ (i12 << 16);
        int i14 = i13 >>> 7;
        int i15 = i13 & 127;
        int i16 = this.f46071d;
        int i17 = i14 & i16;
        int i18 = 0;
        loop0: while (true) {
            long[] jArr = this.f46068a;
            int i19 = i17 >> 3;
            int i20 = (i17 & 7) << 3;
            int i21 = i18;
            int i22 = 0;
            long j8 = (((-i20) >> 63) & (jArr[i19 + 1] << (64 - i20))) | (jArr[i19] >>> i20);
            long j9 = i15;
            int i23 = i15;
            int i24 = -862048943;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            long j11 = -9187201950435737472L;
            long j12 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                int numberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j12) >> 3)) & i16;
                long j13 = j11;
                if (this.f46069b[numberOfTrailingZeros] == i11) {
                    i10 = numberOfTrailingZeros;
                    break loop0;
                } else {
                    j12 &= j12 - 1;
                    j11 = j13;
                }
            }
            i18 = i21 + 8;
            i17 = (i17 + i18) & i16;
            i11 = i8;
            i15 = i23;
        }
        if (i10 < 0) {
            i10 = ~i10;
        }
        this.f46069b[i10] = i8;
        this.f46070c[i10] = i9;
    }

    public final int hashCode() {
        int[] iArr = this.f46069b;
        int[] iArr2 = this.f46070c;
        long[] jArr = this.f46068a;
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
                        i9 += iArr2[i12] ^ iArr[i12];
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
        if (this.f46072e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.f46069b;
        int[] iArr2 = this.f46070c;
        long[] jArr = this.f46068a;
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
                            int i14 = iArr2[i12];
                            sb.append(i13);
                            sb.append("=");
                            sb.append(i14);
                            i9++;
                            if (i9 < this.f46072e) {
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
}
