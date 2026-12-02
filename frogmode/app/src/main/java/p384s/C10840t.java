package p384s;

import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: s.t */
/* loaded from: classes.dex */
public final class C10840t {

    /* renamed from: a */
    public long[] f46087a;

    /* renamed from: b */
    public long[] f46088b;

    /* renamed from: c */
    public Object[] f46089c;

    /* renamed from: d */
    public int f46090d;

    /* renamed from: e */
    public int f46091e;

    /* renamed from: f */
    public int f46092f;

    /* renamed from: a */
    public final int m17434a(int i8) {
        int i9 = this.f46090d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46087a;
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0065, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        r10 = -1;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m17435b(long j8) {
        int i8;
        int m12518l = AbstractC7166j.m12518l(j8) * (-862048943);
        int i9 = m12518l ^ (m12518l << 16);
        int i10 = i9 & 127;
        int i11 = this.f46090d;
        int i12 = (i9 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f46087a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j9 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j10 = (i10 * 72340172838076673L) ^ j9;
            long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j11 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j11) >> 3) + i12) & i11;
                if (this.f46088b[i8] == j8) {
                    break loop0;
                }
                j11 &= j11 - 1;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        if (i8 >= 0) {
            return this.f46089c[i8];
        }
        return null;
    }

    /* renamed from: c */
    public final void m17436c(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46090d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46087a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46092f = AbstractC10815F.m17364c(this.f46090d) - this.f46091e;
        this.f46088b = new long[max];
        this.f46089c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007b, code lost:
    
        if (((((~r8) << 6) & r8) & (-9187201950435737472L)) == 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
    
        r1 = m17434a(r3);
        r7 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0085, code lost:
    
        if (r40.f46092f != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
    
        if (((r40.f46087a[r1 >> 3] >> ((r1 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a5, code lost:
    
        r1 = r40.f46090d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a7, code lost:
    
        if (r1 <= 8) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        r22 = 128;
        r1 = java.lang.Long.compare((r40.f46091e * 32) ^ Long.MIN_VALUE, (r1 * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bb, code lost:
    
        if (r1 > 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00bd, code lost:
    
        r1 = r40.f46087a;
        r4 = r40.f46090d;
        r5 = r40.f46088b;
        r6 = r40.f46089c;
        p384s.AbstractC10815F.m17362a(r1, r4);
        r14 = 0;
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ca, code lost:
    
        if (r14 == r4) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
    
        r18 = r14 >> 3;
        r26 = (r14 & 7) << 3;
        r24 = (r1[r18] >> r26) & r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00da, code lost:
    
        if (r24 != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e6, code lost:
    
        if (r24 == 254) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00eb, code lost:
    
        r24 = p271f3.AbstractC7166j.m12518l(r5[r14]) * (-862048943);
        r2 = (r24 ^ (r24 << 16)) >>> 7;
        r27 = m17434a(r2);
        r2 = r2 & r4;
        r29 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0114, code lost:
    
        if ((((r27 - r2) & r4) / 8) != (((r14 - r2) & r4) / 8)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0116, code lost:
    
        r1[r18] = ((r24 & 127) << r26) | (r1[r18] & (~(r29 << r26)));
        r1[r1.length - 1] = (r1[0] & 72057594037927935L) | Long.MIN_VALUE;
        r14 = r14 + 1;
        r7 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x013b, code lost:
    
        r7 = r27 >> 3;
        r12 = r1[r7];
        r8 = (r27 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014c, code lost:
    
        if (((r12 >> r8) & r29) != 128) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014e, code lost:
    
        r28 = r3;
        r37 = r10;
        r1[r7] = ((r24 & 127) << r8) | ((~(r29 << r8)) & r12);
        r1[r18] = (r1[r18] & (~(r29 << r26))) | (128 << r26);
        r5[r27] = r5[r14];
        r5[r14] = 0;
        r6[r27] = r6[r14];
        r6[r14] = null;
        r15 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01ae, code lost:
    
        r1[r1.length - 1] = (r1[0] & 72057594037927935L) | Long.MIN_VALUE;
        r14 = r14 + 1;
        r3 = r28;
        r7 = r29;
        r10 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x017a, code lost:
    
        r28 = r3;
        r37 = r10;
        r1[r7] = ((r24 & 127) << r8) | ((~(r29 << r8)) & r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x018c, code lost:
    
        if (r15 != (-1)) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x018e, code lost:
    
        r15 = p384s.AbstractC10815F.m17363b(r1, r14 + 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0194, code lost:
    
        r5[r15] = r5[r27];
        r5[r27] = r5[r14];
        r5[r14] = r5[r15];
        r6[r15] = r6[r27];
        r6[r27] = r6[r14];
        r6[r14] = r6[r15];
        r14 = r14 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e8, code lost:
    
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dc, code lost:
    
        r15 = r14;
        r14 = r14 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c3, code lost:
    
        r28 = r3;
        r29 = r7;
        r37 = r10;
        r35 = 0;
        r40.f46092f = p384s.AbstractC10815F.m17364c(r40.f46090d) - r40.f46091e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x025b, code lost:
    
        r1 = m17434a(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x025f, code lost:
    
        r16 = r1;
        r40.f46091e++;
        r1 = r40.f46092f;
        r2 = r40.f46087a;
        r3 = r16 >> 3;
        r4 = r2[r3];
        r6 = (r16 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0279, code lost:
    
        if (((r4 >> r6) & r29) != r22) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x027b, code lost:
    
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x027d, code lost:
    
        r40.f46092f = r1 - r35;
        r1 = r40.f46090d;
        r4 = (r4 & (~(r29 << r6))) | (r37 << r6);
        r2[r3] = r4;
        r2[(((r16 - 7) & r1) + (r1 & 7)) >> 3] = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01dc, code lost:
    
        r28 = r3;
        r29 = 255;
        r37 = r10;
        r35 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ea, code lost:
    
        r1 = p384s.AbstractC10815F.m17365d(r40.f46090d);
        r2 = r40.f46087a;
        r3 = r40.f46088b;
        r4 = r40.f46089c;
        r5 = r40.f46090d;
        m17436c(r1);
        r1 = r40.f46087a;
        r6 = r40.f46088b;
        r7 = r40.f46089c;
        r8 = r40.f46090d;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0204, code lost:
    
        if (r9 >= r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0213, code lost:
    
        if (((r2[r9 >> 3] >> ((r9 & 7) << 3)) & 255) >= r22) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0215, code lost:
    
        r10 = r3[r9];
        r12 = p271f3.AbstractC7166j.m12518l(r10) * (-862048943);
        r12 = r12 ^ (r12 << 16);
        r13 = m17434a(r12 >>> 7);
        r14 = r12 & 127;
        r12 = r13 >> 3;
        r16 = (r13 & 7) << 3;
        r21 = r1;
        r20 = r2;
        r1 = (r1[r12] & (~(255 << r16))) | (r14 << r16);
        r21[r12] = r1;
        r21[(((r13 - 7) & r8) + (r8 & 7)) >> 3] = r1;
        r6[r13] = r10;
        r7[r13] = r4[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0254, code lost:
    
        r9 = r9 + 1;
        r2 = r20;
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0250, code lost:
    
        r21 = r1;
        r20 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01e7, code lost:
    
        r22 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0099, code lost:
    
        r29 = 255;
        r37 = r10;
        r22 = 128;
        r35 = 0;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17437d(long j8, C10844x c10844x) {
        int i8;
        int m12518l = AbstractC7166j.m12518l(j8) * (-862048943);
        int i9 = m12518l ^ (m12518l << 16);
        int i10 = i9 >>> 7;
        int i11 = i9 & 127;
        int i12 = this.f46090d;
        int i13 = i10 & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f46087a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j9 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = i11;
            int i17 = i14;
            long j11 = j9 ^ (j10 * 72340172838076673L);
            long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                i8 = (i13 + (Long.numberOfTrailingZeros(j12) >> 3)) & i12;
                if (this.f46088b[i8] == j8) {
                    break loop0;
                } else {
                    j12 &= j12 - 1;
                }
            }
            i14 = i17 + 8;
            i13 = (i13 + i14) & i12;
        }
        this.f46088b[i8] = j8;
        this.f46089c[i8] = c10844x;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00db, code lost:
    
        if (((r2 & ((~r2) << 6)) & r20) == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
    
        r0 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        long[] jArr;
        Object[] objArr;
        boolean z8;
        int i8;
        long[] jArr2;
        Object[] objArr2;
        long j8;
        long j9;
        char c6;
        int i9;
        if (obj != this) {
            if (obj instanceof C10840t) {
                C10840t c10840t = (C10840t) obj;
                if (c10840t.f46091e == this.f46091e) {
                    long[] jArr3 = this.f46088b;
                    Object[] objArr3 = this.f46089c;
                    long[] jArr4 = this.f46087a;
                    int length = jArr4.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr4[i10];
                            long j11 = -9187201950435737472L;
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                int i12 = 0;
                                z8 = true;
                                while (i12 < i11) {
                                    if ((j10 & 255) < 128) {
                                        int i13 = (i10 << 3) + i12;
                                        objArr2 = objArr3;
                                        long j12 = jArr3[i13];
                                        Object obj2 = objArr2[i13];
                                        if (obj2 != null) {
                                            i8 = i12;
                                            jArr2 = jArr3;
                                            j8 = j10;
                                            j9 = j11;
                                            c6 = '\b';
                                            if (!obj2.equals(c10840t.m17435b(j12))) {
                                                return false;
                                            }
                                        } else {
                                            if (c10840t.m17435b(j12) != null) {
                                                return false;
                                            }
                                            int m12518l = AbstractC7166j.m12518l(j12) * (-862048943);
                                            int i14 = m12518l ^ (m12518l << 16);
                                            j9 = j11;
                                            int i15 = i14 & 127;
                                            int i16 = c10840t.f46090d;
                                            int i17 = (i14 >>> 7) & i16;
                                            int i18 = 0;
                                            c6 = '\b';
                                            while (true) {
                                                long[] jArr5 = c10840t.f46087a;
                                                int i19 = i17 >> 3;
                                                int i20 = (i17 & 7) << 3;
                                                long j13 = jArr5[i19] >>> i20;
                                                long j14 = jArr5[i19 + 1] << (64 - i20);
                                                i8 = i12;
                                                jArr2 = jArr3;
                                                long j15 = j13 | (j14 & ((-i20) >> 63));
                                                j8 = j10;
                                                long j16 = (i15 * 72340172838076673L) ^ j15;
                                                long j17 = (j16 - 72340172838076673L) & (~j16) & j9;
                                                while (true) {
                                                    if (j17 == 0) {
                                                        break;
                                                    }
                                                    int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j17) >> 3) + i17) & i16;
                                                    if (c10840t.f46088b[numberOfTrailingZeros] == j12) {
                                                        i9 = numberOfTrailingZeros;
                                                        break;
                                                    }
                                                    j17 &= j17 - 1;
                                                }
                                                i18 += 8;
                                                i17 = (i17 + i18) & i16;
                                                jArr3 = jArr2;
                                                i12 = i8;
                                                j10 = j8;
                                            }
                                            if (!(i9 >= 0)) {
                                                return false;
                                            }
                                        }
                                    } else {
                                        i8 = i12;
                                        jArr2 = jArr3;
                                        objArr2 = objArr3;
                                        j8 = j10;
                                        j9 = j11;
                                        c6 = '\b';
                                    }
                                    j10 = j8 >> c6;
                                    i12 = i8 + 1;
                                    jArr3 = jArr2;
                                    objArr3 = objArr2;
                                    j11 = j9;
                                }
                                jArr = jArr3;
                                objArr = objArr3;
                                if (i11 != 8) {
                                    return true;
                                }
                            } else {
                                jArr = jArr3;
                                objArr = objArr3;
                                z8 = true;
                            }
                            if (i10 == length) {
                                return z8;
                            }
                            i10++;
                            jArr3 = jArr;
                            objArr3 = objArr;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f46088b;
        Object[] objArr = this.f46089c;
        long[] jArr2 = this.f46087a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            long j8 = jArr2[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j8) < 128) {
                        int i12 = (i8 << 3) + i11;
                        long j9 = jArr[i12];
                        Object obj = objArr[i12];
                        i9 += (obj != null ? obj.hashCode() : 0) ^ AbstractC7166j.m12518l(j9);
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
        int i8;
        int i9;
        if (this.f46091e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f46088b;
        Object[] objArr = this.f46089c;
        long[] jArr2 = this.f46087a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                long j8 = jArr2[i10];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((255 & j8) < 128) {
                            int i14 = (i10 << 3) + i13;
                            i9 = i10;
                            long j9 = jArr[i14];
                            Object obj = objArr[i14];
                            sb.append(j9);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i11++;
                            if (i11 < this.f46091e) {
                                sb.append(", ");
                            }
                        } else {
                            i9 = i10;
                        }
                        j8 >>= 8;
                        i13++;
                        i10 = i9;
                    }
                    int i15 = i10;
                    if (i12 != 8) {
                        break;
                    }
                    i8 = i15;
                } else {
                    i8 = i10;
                }
                if (i8 == length) {
                    break;
                }
                i10 = i8 + 1;
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "s.append('}').toString()");
        return sb2;
    }
}
