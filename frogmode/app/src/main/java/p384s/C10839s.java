package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;

/* renamed from: s.s */
/* loaded from: classes.dex */
public final class C10839s {

    /* renamed from: a */
    public long[] f46082a;

    /* renamed from: b */
    public int[] f46083b;

    /* renamed from: c */
    public int f46084c;

    /* renamed from: d */
    public int f46085d;

    /* renamed from: e */
    public int f46086e;

    public C10839s(int i8) {
        this.f46082a = AbstractC10815F.f46021a;
        this.f46083b = AbstractC10831k.f46054a;
        if (i8 >= 0) {
            m17432e(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        if (((((~r8) << 6) & r8) & r12) == 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
    
        r3 = m17431d(r5);
        r12 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (r39.f46086e != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
    
        if (((r39.f46082a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a6, code lost:
    
        r3 = r39.f46084c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (r3 <= 8) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00aa, code lost:
    
        r17 = 128;
        r3 = java.lang.Long.compare((r39.f46085d * 32) ^ Long.MIN_VALUE, (r3 * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00bc, code lost:
    
        if (r3 > 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00be, code lost:
    
        r3 = r39.f46082a;
        r4 = r39.f46084c;
        r6 = r39.f46083b;
        p384s.AbstractC10815F.m17362a(r3, r4);
        r8 = -1;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
    
        if (r9 == r4) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cd, code lost:
    
        r22 = r9 >> 3;
        r25 = (r9 & 7) << 3;
        r23 = (r3[r22] >> r25) & r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00db, code lost:
    
        if (r23 != 128) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
    
        if (r23 == 254) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        r23 = r6[r9] * r14;
        r26 = r12;
        r12 = (r23 ^ (r23 << 16)) >>> 7;
        r13 = m17431d(r12);
        r12 = r12 & r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0112, code lost:
    
        if ((((r13 - r12) & r4) / 8) != (((r9 - r12) & r4) / 8)) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0139, code lost:
    
        r33 = r8;
        r7 = r13 >> 3;
        r34 = r3[r7];
        r8 = (r13 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0149, code lost:
    
        if (((r34 >> r8) & r26) != 128) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014b, code lost:
    
        r12 = r6;
        r3[r7] = (r34 & (~(r26 << r8))) | ((r23 & 127) << r8);
        r3[r22] = (r3[r22] & (~(r26 << r25))) | (128 << r25);
        r12[r13] = r12[r9];
        r12[r9] = 0;
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x019c, code lost:
    
        r3[r3.length - 1] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r9 = r9 + 1;
        r6 = r12;
        r12 = r26;
        r14 = -862048943;
        r15 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0170, code lost:
    
        r12 = r6;
        r3[r7] = ((r23 & 127) << r8) | (r34 & (~(r26 << r8)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0184, code lost:
    
        if (r33 != (-1)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0186, code lost:
    
        r8 = p384s.AbstractC10815F.m17363b(r3, r9 + 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x018e, code lost:
    
        r12[r8] = r12[r13];
        r12[r13] = r12[r9];
        r12[r9] = r12[r8];
        r9 = r9 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x018d, code lost:
    
        r8 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0114, code lost:
    
        r3[r22] = (r3[r22] & (~(r26 << r25))) | ((r23 & 127) << r25);
        r3[r3.length - r15] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r9 = r9 + 1;
        r12 = r26;
        r8 = r8;
        r14 = -862048943;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e9, code lost:
    
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00dd, code lost:
    
        r38 = r9;
        r9 = r9 + 1;
        r8 = r38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b2, code lost:
    
        r26 = r12;
        r24 = true;
        r39.f46086e = p384s.AbstractC10815F.m17364c(r39.f46084c) - r39.f46085d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0237, code lost:
    
        r3 = m17431d(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x023b, code lost:
    
        r39.f46085d++;
        r4 = r39.f46086e;
        r5 = r39.f46082a;
        r6 = r3 >> 3;
        r7 = r5[r6];
        r9 = (r3 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0253, code lost:
    
        if (((r7 >> r9) & r26) != r17) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0255, code lost:
    
        r12 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0258, code lost:
    
        r39.f46086e = r4 - r12;
        r4 = r39.f46084c;
        r7 = (r7 & (~(r26 << r9))) | (r10 << r9);
        r5[r6] = r7;
        r5[(((r3 - 7) & r4) + (r4 & 7)) >> 3] = r7;
        r18 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0257, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01c3, code lost:
    
        r26 = 255;
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ce, code lost:
    
        r3 = p384s.AbstractC10815F.m17365d(r39.f46084c);
        r4 = r39.f46082a;
        r6 = r39.f46083b;
        r7 = r39.f46084c;
        m17432e(r3);
        r3 = r39.f46082a;
        r8 = r39.f46083b;
        r9 = r39.f46084c;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01e4, code lost:
    
        if (r12 >= r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01f3, code lost:
    
        if (((r4[r12 >> 3] >> ((r12 & 7) << 3)) & 255) >= r17) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01f5, code lost:
    
        r13 = r6[r12];
        r14 = r13 * (-862048943);
        r14 = r14 ^ (r14 << 16);
        r15 = m17431d(r14 >>> 7);
        r20 = r3;
        r19 = r4;
        r3 = r14 & 127;
        r14 = r15 >> 3;
        r21 = (r15 & 7) << 3;
        r3 = (r20[r14] & (~(255 << r21))) | (r3 << r21);
        r20[r14] = r3;
        r20[(((r15 - 7) & r9) + (r9 & 7)) >> 3] = r3;
        r8[r15] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0230, code lost:
    
        r12 = r12 + 1;
        r4 = r19;
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x022c, code lost:
    
        r20 = r3;
        r19 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01cb, code lost:
    
        r17 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x009e, code lost:
    
        r26 = 255;
        r17 = 128;
        r24 = true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17428a(int i8) {
        boolean z8;
        int i9;
        int i10 = this.f46085d;
        int i11 = i8 * (-862048943);
        int i12 = i11 ^ (i11 << 16);
        int i13 = i12 >>> 7;
        int i14 = i12 & 127;
        int i15 = this.f46084c;
        int i16 = i13 & i15;
        int i17 = 0;
        loop0: while (true) {
            long[] jArr = this.f46082a;
            int i18 = i16 >> 3;
            int i19 = (i16 & 7) << 3;
            int i20 = 1;
            int i21 = i17;
            long j8 = (((-i19) >> 63) & (jArr[i18 + 1] << (64 - i19))) | (jArr[i18] >>> i19);
            long j9 = i14;
            int i22 = i14;
            int i23 = -862048943;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            long j11 = -9187201950435737472L;
            long j12 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                i9 = (i16 + (Long.numberOfTrailingZeros(j12) >> 3)) & i15;
                long j13 = j11;
                if (this.f46083b[i9] == i8) {
                    z8 = true;
                    break loop0;
                }
                j12 &= j12 - 1;
                j11 = j13;
            }
            i17 = i21 + 8;
            i16 = (i16 + i17) & i15;
            i14 = i22;
        }
        this.f46083b[i9] = i8;
        if (this.f46085d != i10) {
            return z8;
        }
        return false;
    }

    /* renamed from: b */
    public final void m17429b() {
        this.f46085d = 0;
        long[] jArr = this.f46082a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46082a;
            int i8 = this.f46084c;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        this.f46086e = AbstractC10815F.m17364c(this.f46084c) - this.f46085d;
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
    public final boolean m17430c(int i8) {
        int i9;
        int i10 = (-862048943) * i8;
        int i11 = i10 ^ (i10 << 16);
        int i12 = i11 & 127;
        int i13 = this.f46084c;
        int i14 = (i11 >>> 7) & i13;
        int i15 = 0;
        loop0: while (true) {
            long[] jArr = this.f46082a;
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
                if (this.f46083b[i9] == i8) {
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
    public final int m17431d(int i8) {
        int i9 = this.f46084c;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46082a;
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

    /* renamed from: e */
    public final void m17432e(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46084c = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46082a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46086e = AbstractC10815F.m17364c(this.f46084c) - this.f46085d;
        this.f46083b = new int[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10839s)) {
            return false;
        }
        C10839s c10839s = (C10839s) obj;
        if (c10839s.f46085d != this.f46085d) {
            return false;
        }
        int[] iArr = this.f46083b;
        long[] jArr = this.f46082a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128 && !c10839s.m17430c(iArr[(i8 << 3) + i10])) {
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
    public final void m17433f(int i8) {
        this.f46085d--;
        long[] jArr = this.f46082a;
        int i9 = this.f46084c;
        int i10 = i8 >> 3;
        int i11 = (i8 & 7) << 3;
        long j8 = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        jArr[i10] = j8;
        jArr[(((i8 - 7) & i9) + (i9 & 7)) >> 3] = j8;
    }

    public final int hashCode() {
        int[] iArr = this.f46083b;
        long[] jArr = this.f46082a;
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
                        i9 += iArr[(i8 << 3) + i11];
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
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f46083b;
        long[] jArr = this.f46082a;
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
                            int i12 = iArr[(i8 << 3) + i11];
                            if (i9 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i9 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append(i12);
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
        }
        sb.append((CharSequence) "]");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public /* synthetic */ C10839s() {
        this(6);
    }
}
