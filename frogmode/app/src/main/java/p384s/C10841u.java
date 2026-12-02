package p384s;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: s.u */
/* loaded from: classes.dex */
public final class C10841u {

    /* renamed from: a */
    public long[] f46093a = AbstractC10815F.f46021a;

    /* renamed from: b */
    public long[] f46094b = AbstractC10832l.f46055a;

    /* renamed from: c */
    public int f46095c;

    /* renamed from: d */
    public int f46096d;

    /* renamed from: e */
    public int f46097e;

    public C10841u(int i8) {
        if (i8 >= 0) {
            m17440c(AbstractC10815F.m17367f(i8));
        } else {
            AbstractC6577C.m11699L("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006b, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        r10 = -1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17438a(long j8) {
        int i8;
        int i9 = ((int) (j8 ^ (j8 >>> 32))) * (-862048943);
        int i10 = (i9 << 16) ^ i9;
        int i11 = i10 & 127;
        int i12 = this.f46095c;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f46093a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j9 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = (i11 * 72340172838076673L) ^ j9;
            long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j11 == 0) {
                    break;
                }
                i8 = ((Long.numberOfTrailingZeros(j11) >> 3) + i13) & i12;
                if (this.f46094b[i8] == j8) {
                    break loop0;
                }
                j11 &= j11 - 1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        return i8 >= 0;
    }

    /* renamed from: b */
    public final int m17439b(int i8) {
        int i9 = this.f46095c;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f46093a;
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
    public final void m17440c(int i8) {
        long[] jArr;
        int max = i8 > 0 ? Math.max(7, AbstractC10815F.m17366e(i8)) : 0;
        this.f46095c = max;
        if (max == 0) {
            jArr = AbstractC10815F.f46021a;
        } else {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        this.f46093a = jArr;
        int i9 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i9] = (jArr[i9] & (~j8)) | j8;
        this.f46097e = AbstractC10815F.m17364c(this.f46095c) - this.f46096d;
        this.f46094b = new long[max];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10841u)) {
            return false;
        }
        C10841u c10841u = (C10841u) obj;
        if (c10841u.f46096d != this.f46096d) {
            return false;
        }
        long[] jArr = this.f46094b;
        long[] jArr2 = this.f46093a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr2[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i10 = 0; i10 < i9; i10++) {
                        if ((255 & j8) < 128 && !c10841u.m17438a(jArr[(i8 << 3) + i10])) {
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

    public final int hashCode() {
        long[] jArr = this.f46094b;
        long[] jArr2 = this.f46093a;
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
                        i9 = AbstractC7166j.m12518l(jArr[(i8 << 3) + i11]) + i9;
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
        long[] jArr = this.f46094b;
        long[] jArr2 = this.f46093a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i8 = 0;
            int i9 = 0;
            loop0: while (true) {
                long j8 = jArr2[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i8 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j8) < 128) {
                            long j9 = jArr[(i8 << 3) + i11];
                            if (i9 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i9 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append(j9);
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
}
