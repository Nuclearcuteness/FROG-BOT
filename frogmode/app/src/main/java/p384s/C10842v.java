package p384s;

import java.util.NoSuchElementException;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p392t.AbstractC10901a;

/* renamed from: s.v */
/* loaded from: classes3.dex */
public final class C10842v {

    /* renamed from: a */
    public long[] f46098a = AbstractC10815F.f46021a;

    /* renamed from: b */
    public Object[] f46099b = AbstractC10901a.f46492c;

    /* renamed from: c */
    public float[] f46100c = AbstractC10827g.f46050a;

    /* renamed from: d */
    public int f46101d;

    /* renamed from: e */
    public int f46102e;

    /* renamed from: f */
    public int f46103f;

    public C10842v() {
        m17445e(AbstractC10815F.m17367f(6));
    }

    /* renamed from: a */
    public final void m17441a() {
        this.f46102e = 0;
        long[] jArr = this.f46098a;
        if (jArr != AbstractC10815F.f46021a) {
            AbstractC1145n.m2274h0(jArr);
            long[] jArr2 = this.f46098a;
            int i8 = this.f46101d;
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
        }
        AbstractC1145n.m2273g0(this.f46099b, null, 0, this.f46101d);
        this.f46103f = AbstractC10815F.m17364c(this.f46101d) - this.f46102e;
    }

    /* renamed from: b */
    public final boolean m17442b() {
        return m17444d(null) >= 0;
    }

    /* renamed from: c */
    public final int m17443c(int i8) {
        int i9 = this.f46101d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46098a;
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

    /* renamed from: d */
    public final int m17444d(Object obj) {
        int i8 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = hashCode ^ (hashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f46101d;
        int i12 = i9 >>> 7;
        while (true) {
            int i13 = i12 & i11;
            long[] jArr = this.f46098a;
            int i14 = i13 >> 3;
            int i15 = (i13 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = (i10 * 72340172838076673L) ^ j8;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i13) & i11;
                if (AbstractC5444k.m9023c(this.f46099b[numberOfTrailingZeros], obj)) {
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

    /* renamed from: e */
    public final void m17445e(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46101d = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46098a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46103f = AbstractC10815F.m17364c(this.f46101d) - this.f46102e;
        this.f46099b = new Object[max];
        this.f46100c = new float[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10842v)) {
            return false;
        }
        C10842v c10842v = (C10842v) obj;
        if (c10842v.f46102e != this.f46102e) {
            return false;
        }
        Object[] objArr = this.f46099b;
        float[] fArr = this.f46100c;
        long[] jArr = this.f46098a;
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
                            Object obj2 = objArr[i11];
                            float f8 = fArr[i11];
                            int m17444d = c10842v.m17444d(obj2);
                            if (m17444d < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (f8 != c10842v.f46100c[m17444d]) {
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

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00be, code lost:
    
        r34 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        if (((r1 & ((~r1) << 6)) & r23) == 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ca, code lost:
    
        r1 = m17443c(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d0, code lost:
    
        if (r51.f46103f != 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e4, code lost:
    
        if (((r51.f46098a[r1 >> 3] >> ((r1 & 7) << 3)) & 255) != 254) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e8, code lost:
    
        r1 = r51.f46101d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ec, code lost:
    
        if (r1 <= 8) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0104, code lost:
    
        if (java.lang.Long.compare((r51.f46102e * 32) ^ Long.MIN_VALUE, (r1 * 25) ^ Long.MIN_VALUE) > 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0106, code lost:
    
        r1 = r51.f46098a;
        r2 = r51.f46101d;
        r3 = r51.f46099b;
        r10 = r51.f46100c;
        p384s.AbstractC10815F.m17362a(r1, r2);
        r7 = -1;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0115, code lost:
    
        if (r13 == r2) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0117, code lost:
    
        r8 = r13 >> 3;
        r18 = (r13 & 7) << 3;
        r40 = (r1[r8] >> r18) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0125, code lost:
    
        if (r40 != 128) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0131, code lost:
    
        if (r40 == 254) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0136, code lost:
    
        r25 = r3[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0138, code lost:
    
        if (r25 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x013a, code lost:
    
        r25 = r25.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
    
        r25 = r25 * (-862048943);
        r12 = (r25 ^ (r25 << 16)) >>> 7;
        r40 = m17443c(r12);
        r12 = r12 & r2;
        r42 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0162, code lost:
    
        if ((((r40 - r12) & r2) / 8) != (((r13 - r12) & r2) / 8)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0164, code lost:
    
        r1[r8] = (r1[r8] & (~(255 << r18))) | ((r25 & 127) << r18);
        r1[r1.length - 1] = (r1[0] & 72057594037927935L) | Long.MIN_VALUE;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0185, code lost:
    
        r3 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0188, code lost:
    
        r41 = r13;
        r3 = r40 >> 3;
        r12 = r1[r3];
        r45 = (r40 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0198, code lost:
    
        if (((r12 >> r45) & 255) != 128) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x019a, code lost:
    
        r1[r3] = ((~(255 << r45)) & r12) | ((r25 & 127) << r45);
        r1[r8] = (r1[r8] & (~(255 << r18))) | (128 << r18);
        r42[r40] = r42[r41];
        r42[r41] = null;
        r10[r40] = r10[r41];
        r10[r41] = 0.0f;
        r7 = r41;
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01fd, code lost:
    
        r1[r1.length - 1] = (r1[0] & 72057594037927935L) | Long.MIN_VALUE;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c8, code lost:
    
        r1[r3] = (r12 & (~(255 << r45))) | ((r25 & 127) << r45);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01db, code lost:
    
        if (r7 != (-1)) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01dd, code lost:
    
        r7 = p384s.AbstractC10815F.m17363b(r1, r41 + 1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01e3, code lost:
    
        r42[r7] = r42[r40];
        r42[r40] = r42[r41];
        r42[r41] = r42[r7];
        r10[r7] = r10[r40];
        r10[r40] = r10[r41];
        r10[r41] = r10[r7];
        r13 = r41 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013f, code lost:
    
        r25 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0133, code lost:
    
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
    
        r50 = r13;
        r13 = r13 + 1;
        r7 = r50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x020c, code lost:
    
        r51.f46103f = p384s.AbstractC10815F.m17364c(r51.f46101d) - r51.f46102e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0298, code lost:
    
        r1 = m17443c(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0219, code lost:
    
        r1 = p384s.AbstractC10815F.m17365d(r51.f46101d);
        r2 = r51.f46098a;
        r3 = r51.f46099b;
        r7 = r51.f46100c;
        r8 = r51.f46101d;
        m17445e(r1);
        r1 = r51.f46098a;
        r10 = r51.f46099b;
        r12 = r51.f46100c;
        r13 = r51.f46101d;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0235, code lost:
    
        if (r1 >= r8) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0245, code lost:
    
        if (((r2[r1 >> 3] >> ((r1 & 7) << 3)) & 255) >= 128) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0247, code lost:
    
        r25 = r3[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0249, code lost:
    
        if (r25 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x024b, code lost:
    
        r30 = r25.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0252, code lost:
    
        r30 = r30 * (-862048943);
        r30 = r30 ^ (r30 << 16);
        r31 = r1;
        r1 = m17443c(r30 >>> 7);
        r1 = r30 & 127;
        r30 = r2;
        r38 = r1 >> 3;
        r39 = (r1 & 7) << 3;
        r1 = (r1[r38] & (~(255 << r39))) | (r1 << r39);
        r1[r38] = r1;
        r1[(((r1 - 7) & r13) + (r13 & 7)) >> 3] = r1;
        r10[r1] = r25;
        r12[r1] = r7[r31];
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0293, code lost:
    
        r1 = r31 + 1;
        r2 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0250, code lost:
    
        r30 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x028f, code lost:
    
        r31 = r1;
        r30 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x029c, code lost:
    
        r51.f46102e++;
        r2 = r51.f46103f;
        r3 = r51.f46098a;
        r7 = r1 >> 3;
        r10 = r3[r7];
        r8 = (r1 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02b4, code lost:
    
        if (((r10 >> r8) & 255) != 128) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02b7, code lost:
    
        r28 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02b9, code lost:
    
        r51.f46103f = r2 - r28;
        r2 = r51.f46101d;
        r10 = (r10 & (~(255 << r8))) | (r7 << r8);
        r3[r7] = r10;
        r3[(((r1 - 7) & r2) + (r2 & 7)) >> 3] = r10;
        r10 = ~r1;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17446f(C10842v c10842v) {
        long[] jArr;
        Object[] objArr;
        float[] fArr;
        long[] jArr2;
        Object[] objArr2;
        float[] fArr2;
        long j8;
        long j9;
        int i8;
        Object[] objArr3 = c10842v.f46099b;
        float[] fArr3 = c10842v.f46100c;
        long[] jArr3 = c10842v.f46098a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i9 = 0;
        while (true) {
            long j10 = jArr3[i9];
            long j11 = -9187201950435737472L;
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i9 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((j10 & 255) < 128) {
                        int i12 = (i9 << 3) + i11;
                        Object obj = objArr3[i12];
                        float f8 = fArr3[i12];
                        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                        int i13 = hashCode ^ (hashCode << 16);
                        int i14 = i13 >>> 7;
                        j9 = j11;
                        int i15 = i13 & 127;
                        int i16 = this.f46101d;
                        int i17 = i14 & i16;
                        int i18 = 0;
                        while (true) {
                            long[] jArr4 = this.f46098a;
                            int i19 = i17 >> 3;
                            int i20 = (i17 & 7) << 3;
                            int i21 = 1;
                            jArr2 = jArr3;
                            objArr2 = objArr3;
                            long j12 = (jArr4[i19] >>> i20) | (((-i20) >> 63) & (jArr4[i19 + 1] << (64 - i20)));
                            j8 = j10;
                            long j13 = i15;
                            long j14 = j12 ^ (j13 * 72340172838076673L);
                            long j15 = (j14 - 72340172838076673L) & (~j14) & j9;
                            while (true) {
                                if (j15 == 0) {
                                    break;
                                }
                                i8 = (i17 + (Long.numberOfTrailingZeros(j15) >> 3)) & i16;
                                fArr2 = fArr3;
                                if (AbstractC5444k.m9023c(this.f46099b[i8], obj)) {
                                    break;
                                }
                                j15 &= j15 - 1;
                                fArr3 = fArr2;
                            }
                            i18 += 8;
                            i17 = (i17 + i18) & i16;
                            j10 = j8;
                            objArr3 = objArr2;
                            jArr3 = jArr2;
                            fArr3 = fArr2;
                        }
                        if (i8 < 0) {
                            i8 = ~i8;
                        }
                        this.f46099b[i8] = obj;
                        this.f46100c[i8] = f8;
                    } else {
                        jArr2 = jArr3;
                        objArr2 = objArr3;
                        fArr2 = fArr3;
                        j8 = j10;
                        j9 = j11;
                    }
                    j10 = j8 >> 8;
                    i11++;
                    j11 = j9;
                    objArr3 = objArr2;
                    jArr3 = jArr2;
                    fArr3 = fArr2;
                }
                jArr = jArr3;
                objArr = objArr3;
                fArr = fArr3;
                if (i10 != 8) {
                    return;
                }
            } else {
                jArr = jArr3;
                objArr = objArr3;
                fArr = fArr3;
            }
            if (i9 == length) {
                return;
            }
            i9++;
            objArr3 = objArr;
            jArr3 = jArr;
            fArr3 = fArr;
        }
    }

    public final int hashCode() {
        Object[] objArr = this.f46099b;
        float[] fArr = this.f46100c;
        long[] jArr = this.f46098a;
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
                        i9 += Float.floatToIntBits(fArr[i12]) ^ (obj != null ? obj.hashCode() : 0);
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
        if (this.f46102e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.f46099b;
        float[] fArr = this.f46100c;
        long[] jArr = this.f46098a;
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
                            float f8 = fArr[i12];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(f8);
                            i9++;
                            if (i9 < this.f46102e) {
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
