package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;

/* renamed from: androidx.datastore.preferences.protobuf.p0 */
/* loaded from: classes.dex */
public final class C6159p0 extends AbstractC3488b {

    /* renamed from: e */
    public final /* synthetic */ int f24736e;

    public /* synthetic */ C6159p0(int i8) {
        this.f24736e = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // p129P.AbstractC3488b
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String mo6419v(byte[] bArr, int i8, int i9) {
        int i10 = i8;
        switch (this.f24736e) {
            case 0:
                if ((i10 | i9 | ((bArr.length - i10) - i9)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i9)));
                }
                int i11 = i10 + i9;
                char[] cArr = new char[i9];
                int i12 = 0;
                while (i10 < i11) {
                    byte b8 = bArr[i10];
                    if (b8 < 0) {
                        while (i10 < i11) {
                            int i13 = i10 + 1;
                            byte b9 = bArr[i10];
                            if (b9 >= 0) {
                                int i14 = i12 + 1;
                                cArr[i12] = (char) b9;
                                while (i13 < i11) {
                                    byte b10 = bArr[i13];
                                    if (b10 >= 0) {
                                        i13++;
                                        cArr[i14] = (char) b10;
                                        i14++;
                                    } else {
                                        i12 = i14;
                                        i10 = i13;
                                    }
                                }
                                i12 = i14;
                                i10 = i13;
                            } else if (b9 < -32) {
                                if (i13 >= i11) {
                                    throw C6105C.m10313a();
                                }
                                i10 += 2;
                                byte b11 = bArr[i13];
                                int i15 = i12 + 1;
                                if (b9 < -62 || AbstractC3487a.m6314T(b11)) {
                                    throw C6105C.m10313a();
                                }
                                cArr[i12] = (char) ((b11 & 63) | ((b9 & 31) << 6));
                                i12 = i15;
                            } else if (b9 < -16) {
                                if (i13 >= i11 - 1) {
                                    throw C6105C.m10313a();
                                }
                                int i16 = i10 + 2;
                                byte b12 = bArr[i13];
                                i10 += 3;
                                byte b13 = bArr[i16];
                                int i17 = i12 + 1;
                                if (AbstractC3487a.m6314T(b12) || ((b9 == -32 && b12 < -96) || ((b9 == -19 && b12 >= -96) || AbstractC3487a.m6314T(b13)))) {
                                    throw C6105C.m10313a();
                                }
                                cArr[i12] = (char) (((b12 & 63) << 6) | ((b9 & 15) << 12) | (b13 & 63));
                                i12 = i17;
                            } else {
                                if (i13 >= i11 - 2) {
                                    throw C6105C.m10313a();
                                }
                                byte b14 = bArr[i13];
                                int i18 = i10 + 3;
                                byte b15 = bArr[i10 + 2];
                                i10 += 4;
                                byte b16 = bArr[i18];
                                int i19 = i12 + 1;
                                if (AbstractC3487a.m6314T(b14) || (((b14 + 112) + (b9 << 28)) >> 30) != 0 || AbstractC3487a.m6314T(b15) || AbstractC3487a.m6314T(b16)) {
                                    throw C6105C.m10313a();
                                }
                                int i20 = ((b14 & 63) << 12) | ((b9 & 7) << 18) | ((b15 & 63) << 6) | (b16 & 63);
                                cArr[i12] = (char) ((i20 >>> 10) + 55232);
                                cArr[i19] = (char) ((i20 & 1023) + 56320);
                                i12 += 2;
                            }
                        }
                        return new String(cArr, 0, i12);
                    }
                    i10++;
                    cArr[i12] = (char) b8;
                    i12++;
                }
                while (i10 < i11) {
                }
                return new String(cArr, 0, i12);
            default:
                Charset charset = AbstractC6103A.f24613a;
                String str = new String(bArr, i10, i9, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i9 + i10))) {
                    throw C6105C.m10313a();
                }
                return str;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:?, code lost:
    
        return r27 + r5;
     */
    @Override // p129P.AbstractC3488b
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo6420y(String str, byte[] bArr, int i8, int i9) {
        int i10;
        int i11;
        char charAt;
        long j8;
        long j9;
        long j10;
        int i12;
        char charAt2;
        switch (this.f24736e) {
            case 0:
                int length = str.length();
                int i13 = i9 + i8;
                int i14 = 0;
                while (i14 < length && (i11 = i14 + i8) < i13 && (charAt = str.charAt(i14)) < 128) {
                    bArr[i11] = (byte) charAt;
                    i14++;
                }
                int i15 = i8 + i14;
                while (i14 < length) {
                    char charAt3 = str.charAt(i14);
                    if (charAt3 < 128 && i15 < i13) {
                        bArr[i15] = (byte) charAt3;
                        i15++;
                    } else if (charAt3 < 2048 && i15 <= i13 - 2) {
                        int i16 = i15 + 1;
                        bArr[i15] = (byte) ((charAt3 >>> 6) | 960);
                        i15 += 2;
                        bArr[i16] = (byte) ((charAt3 & '?') | 128);
                    } else {
                        if ((charAt3 >= 55296 && 57343 >= charAt3) || i15 > i13 - 3) {
                            if (i15 > i13 - 4) {
                                if (55296 <= charAt3 && charAt3 <= 57343 && ((i10 = i14 + 1) == str.length() || !Character.isSurrogatePair(charAt3, str.charAt(i10)))) {
                                    throw new C6161q0(i14, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt3 + " at index " + i15);
                            }
                            int i17 = i14 + 1;
                            if (i17 != str.length()) {
                                char charAt4 = str.charAt(i17);
                                if (Character.isSurrogatePair(charAt3, charAt4)) {
                                    int codePoint = Character.toCodePoint(charAt3, charAt4);
                                    bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i18 = i15 + 3;
                                    bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i15 += 4;
                                    bArr[i18] = (byte) ((codePoint & 63) | 128);
                                    i14 = i17;
                                } else {
                                    i14 = i17;
                                }
                            }
                            throw new C6161q0(i14 - 1, length);
                        }
                        bArr[i15] = (byte) ((charAt3 >>> '\f') | 480);
                        int i19 = i15 + 2;
                        bArr[i15 + 1] = (byte) (((charAt3 >>> 6) & 63) | 128);
                        i15 += 3;
                        bArr[i19] = (byte) ((charAt3 & '?') | 128);
                    }
                    i14++;
                }
                return i15;
            default:
                long j11 = i8;
                long j12 = i9 + j11;
                int length2 = str.length();
                if (length2 > i9 || bArr.length - i9 < i8) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i8 + i9));
                }
                int i20 = 0;
                while (true) {
                    j8 = 1;
                    if (i20 < length2 && (charAt2 = str.charAt(i20)) < 128) {
                        AbstractC6157o0.m10536j(bArr, j11, (byte) charAt2);
                        i20++;
                        j11 = 1 + j11;
                    }
                }
                if (i20 != length2) {
                    while (i20 < length2) {
                        char charAt5 = str.charAt(i20);
                        if (charAt5 < 128 && j11 < j12) {
                            AbstractC6157o0.m10536j(bArr, j11, (byte) charAt5);
                            j10 = j12;
                            j9 = j8;
                            j11 += j8;
                        } else if (charAt5 >= 2048 || j11 > j12 - 2) {
                            j9 = j8;
                            if ((charAt5 >= 55296 && 57343 >= charAt5) || j11 > j12 - 3) {
                                j10 = j12;
                                if (j11 > j10 - 4) {
                                    if (55296 <= charAt5 && charAt5 <= 57343 && ((i12 = i20 + 1) == length2 || !Character.isSurrogatePair(charAt5, str.charAt(i12)))) {
                                        throw new C6161q0(i20, length2);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt5 + " at index " + j11);
                                }
                                int i21 = i20 + 1;
                                if (i21 != length2) {
                                    char charAt6 = str.charAt(i21);
                                    if (Character.isSurrogatePair(charAt5, charAt6)) {
                                        int codePoint2 = Character.toCodePoint(charAt5, charAt6);
                                        AbstractC6157o0.m10536j(bArr, j11, (byte) ((codePoint2 >>> 18) | 240));
                                        AbstractC6157o0.m10536j(bArr, j11 + j9, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                        long j13 = j11 + 3;
                                        AbstractC6157o0.m10536j(bArr, j11 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                        j11 += 4;
                                        AbstractC6157o0.m10536j(bArr, j13, (byte) ((codePoint2 & 63) | 128));
                                        i20 = i21;
                                    } else {
                                        i20 = i21;
                                    }
                                }
                                throw new C6161q0(i20 - 1, length2);
                            }
                            AbstractC6157o0.m10536j(bArr, j11, (byte) ((charAt5 >>> '\f') | 480));
                            j10 = j12;
                            long j14 = j11 + 2;
                            AbstractC6157o0.m10536j(bArr, j11 + j9, (byte) (((charAt5 >>> 6) & 63) | 128));
                            j11 += 3;
                            AbstractC6157o0.m10536j(bArr, j14, (byte) ((charAt5 & '?') | 128));
                        } else {
                            j9 = j8;
                            long j15 = j11 + j9;
                            AbstractC6157o0.m10536j(bArr, j11, (byte) ((charAt5 >>> 6) | 960));
                            j11 += 2;
                            AbstractC6157o0.m10536j(bArr, j15, (byte) ((charAt5 & '?') | 128));
                            j10 = j12;
                        }
                        i20++;
                        j8 = j9;
                        j12 = j10;
                    }
                }
                return (int) j11;
        }
    }
}
