package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.NoSuchElementException;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;
import p392t.AbstractC10901a;

/* renamed from: s.y */
/* loaded from: classes.dex */
public final class C10845y {

    /* renamed from: a */
    public long[] f46112a = AbstractC10815F.f46021a;

    /* renamed from: b */
    public Object[] f46113b = AbstractC10901a.f46492c;

    /* renamed from: c */
    public long[] f46114c = AbstractC10832l.f46055a;

    /* renamed from: d */
    public int f46115d;

    /* renamed from: e */
    public int f46116e;

    /* renamed from: f */
    public int f46117f;

    public C10845y(int i8) {
        if (i8 >= 0) {
            m17460d(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* renamed from: a */
    public final int m17457a(int i8) {
        int i9 = this.f46115d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46112a;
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

    /* renamed from: b */
    public final int m17458b(Object obj) {
        int i8 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46115d;
        int i12 = i9 >>> 7;
        while (true) {
            int i13 = i12 & i11;
            long[] jArr = this.f46112a;
            int i14 = i13 >> 3;
            int i15 = (i13 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = (i10 * 72340172838076673L) ^ j8;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i13) & i11;
                if (AbstractC5444k.m9023c(this.f46113b[numberOfTrailingZeros], obj)) {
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

    /* renamed from: c */
    public final long m17459c(Object obj) {
        int m17458b = m17458b(obj);
        if (m17458b >= 0) {
            return this.f46114c[m17458b];
        }
        throw new NoSuchElementException("There is no key " + obj + " in the map");
    }

    /* renamed from: d */
    public final void m17460d(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46115d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46112a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46117f = AbstractC10815F.m17364c(this.f46115d) - this.f46116e;
        this.f46113b = new Object[max];
        this.f46114c = new long[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        r2 = m17457a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008c, code lost:
    
        if (r41.f46117f != 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a0, code lost:
    
        if (((r41.f46112a[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        r2 = r41.f46115d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b0, code lost:
    
        if (r2 <= 8) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        r16 = 128;
        r24 = 255;
        r2 = java.lang.Long.compare((r41.f46116e * 32) ^ Long.MIN_VALUE, (r2 * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c6, code lost:
    
        if (r2 > 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c8, code lost:
    
        r2 = r41.f46112a;
        r5 = r41.f46115d;
        r6 = r41.f46113b;
        r7 = r41.f46114c;
        p384s.AbstractC10815F.m17362a(r2, r5);
        r11 = 0;
        r12 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d5, code lost:
    
        if (r11 == r5) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d7, code lost:
    
        r13 = r11 >> 3;
        r18 = (r11 & 7) << 3;
        r26 = (r2[r13] >> r18) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e5, code lost:
    
        if (r26 != 128) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f1, code lost:
    
        if (r26 == 254) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f6, code lost:
    
        r26 = r6[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00f8, code lost:
    
        if (r26 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fa, code lost:
    
        r26 = r26.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0101, code lost:
    
        r26 = r26 * (-862048943);
        r3 = (r26 ^ (r26 << 16)) >>> 7;
        r28 = m17457a(r3);
        r3 = r3 & r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0124, code lost:
    
        if ((((r28 - r3) & r5) / 8) != (((r11 - r3) & r5) / 8)) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014b, code lost:
    
        r35 = r9;
        r3 = r11;
        r8 = r28 >> 3;
        r9 = r2[r8];
        r11 = (r28 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x015c, code lost:
    
        if (((r9 >> r11) & 255) != 128) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x015e, code lost:
    
        r29 = 0;
        r38 = r6;
        r39 = r7;
        r2[r8] = ((~(255 << r11)) & r9) | ((r26 & 127) << r11);
        r2[r13] = (r2[r13] & (~(255 << r18))) | (128 << r18);
        r38[r28] = r38[r3];
        r38[r3] = null;
        r39[r28] = r39[r3];
        r39[r3] = 0;
        r11 = r3;
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01c0, code lost:
    
        r2[r2.length - 1] = (r2[r29] & 72057594037927935L) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r9 = r35;
        r6 = r38;
        r7 = r39;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018c, code lost:
    
        r38 = r6;
        r39 = r7;
        r29 = 0;
        r2[r8] = ((r26 & 127) << r11) | (r9 & (~(255 << r11)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x019e, code lost:
    
        if (r12 != (-1)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a0, code lost:
    
        r12 = p384s.AbstractC10815F.m17363b(r2, r3 + 1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a6, code lost:
    
        r38[r12] = r38[r28];
        r38[r28] = r38[r3];
        r38[r3] = r38[r12];
        r39[r12] = r39[r28];
        r39[r28] = r39[r3];
        r39[r3] = r39[r12];
        r11 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
    
        r2[r13] = ((r26 & 127) << r18) | (r2[r13] & (~(255 << r18)));
        r2[r2.length - 1] = (r2[r15] & 72057594037927935L) | Long.MIN_VALUE;
        r11 = r11 + 1;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ff, code lost:
    
        r26 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f3, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e7, code lost:
    
        r12 = r11;
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01d9, code lost:
    
        r35 = r9;
        r29 = 0;
        r41.f46117f = p384s.AbstractC10815F.m17364c(r41.f46115d) - r41.f46116e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x026a, code lost:
    
        r2 = m17457a(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x026e, code lost:
    
        r41.f46116e++;
        r1 = r41.f46117f;
        r3 = r41.f46112a;
        r4 = r2 >> 3;
        r5 = r3[r4];
        r7 = (r2 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0286, code lost:
    
        if (((r5 >> r7) & r24) != r16) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0288, code lost:
    
        r29 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x028a, code lost:
    
        r41.f46117f = r1 - r29;
        r1 = r41.f46115d;
        r5 = (r5 & (~(r24 << r7))) | (r35 << r7);
        r3[r4] = r5;
        r3[(((r2 - 7) & r1) + (r1 & 7)) >> 3] = r5;
        r13 = ~r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01ec, code lost:
    
        r35 = r9;
        r29 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01f8, code lost:
    
        r2 = p384s.AbstractC10815F.m17365d(r41.f46115d);
        r3 = r41.f46112a;
        r5 = r41.f46113b;
        r6 = r41.f46114c;
        r7 = r41.f46115d;
        m17460d(r2);
        r2 = r41.f46112a;
        r8 = r41.f46113b;
        r9 = r41.f46114c;
        r10 = r41.f46115d;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0212, code lost:
    
        if (r11 >= r7) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0221, code lost:
    
        if (((r3[r11 >> 3] >> ((r11 & 7) << 3)) & r24) >= r16) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0223, code lost:
    
        r12 = r5[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0225, code lost:
    
        if (r12 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0227, code lost:
    
        r13 = r12.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x022d, code lost:
    
        r13 = r13 * (-862048943);
        r13 = r13 ^ (r13 << 16);
        r14 = m17457a(r13 >>> 7);
        r15 = r2;
        r1 = r13 & 127;
        r13 = r14 >> 3;
        r18 = (r14 & 7) << 3;
        r1 = (r15[r13] & (~(r24 << r18))) | (r1 << r18);
        r15[r13] = r1;
        r15[(((r14 - 7) & r10) + (r10 & 7)) >> 3] = r1;
        r8[r14] = r12;
        r9[r14] = r6[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0264, code lost:
    
        r11 = r11 + 1;
        r2 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x022c, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0263, code lost:
    
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01f3, code lost:
    
        r24 = 255;
        r16 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r35 = r9;
        r24 = 255;
        r16 = 128;
        r29 = 0;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17461e(long j8, Object obj) {
        int i8;
        Object obj2 = obj;
        int hashCode = obj2.hashCode() * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 >>> 7;
        int i11 = i9 & 127;
        int i12 = this.f46115d;
        int i13 = i10 & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f46112a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            int i17 = i14;
            char c6 = 0;
            long j9 = (((-i16) >> 63) & (jArr[i15 + 1] << (64 - i16))) | (jArr[i15] >>> i16);
            long j10 = i11;
            long j11 = j9 ^ (j10 * 72340172838076673L);
            long j12 = (j11 - 72340172838076673L) & (~j11) & (-9187201950435737472L);
            while (true) {
                if (j12 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j12) >> 3) + i13) & i12;
                if (AbstractC5444k.m9023c(this.f46113b[i8], obj2)) {
                    break loop0;
                } else {
                    j12 &= j12 - 1;
                }
            }
            i14 = i17 + 8;
            i13 = (i13 + i14) & i12;
            obj2 = obj;
        }
        if (i8 < 0) {
            i8 = ~i8;
        }
        this.f46113b[i8] = obj;
        this.f46114c[i8] = j8;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10845y)) {
            return false;
        }
        C10845y c10845y = (C10845y) obj;
        if (c10845y.f46116e != this.f46116e) {
            return false;
        }
        Object[] objArr = this.f46113b;
        long[] jArr = this.f46114c;
        long[] jArr2 = this.f46112a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr2[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128) {
                            int i11 = (i8 << 3) + i10;
                            if (jArr[i11] != c10845y.m17459c(objArr[i11])) {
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

    public final int hashCode() {
        Object[] objArr = this.f46113b;
        long[] jArr = this.f46114c;
        long[] jArr2 = this.f46112a;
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
                        Object obj = objArr[i12];
                        i9 += (obj != null ? obj.hashCode() : 0) ^ AbstractC7166j.m12518l(jArr[i12]);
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
        if (this.f46116e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f46113b;
        long[] jArr = this.f46114c;
        long[] jArr2 = this.f46112a;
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
                            Object obj = objArr[i14];
                            i9 = i10;
                            long j9 = jArr[i14];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(j9);
                            i11++;
                            if (i11 < this.f46116e) {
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
