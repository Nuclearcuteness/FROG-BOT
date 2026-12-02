package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.i */
/* loaded from: classes.dex */
public final class C6144i extends AbstractC6148k {

    /* renamed from: c */
    public final byte[] f24701c;

    /* renamed from: d */
    public int f24702d;

    /* renamed from: e */
    public int f24703e;

    /* renamed from: f */
    public int f24704f;

    /* renamed from: g */
    public final int f24705g;

    /* renamed from: h */
    public int f24706h;

    /* renamed from: i */
    public int f24707i = Integer.MAX_VALUE;

    public C6144i(byte[] bArr, int i8, int i9, boolean z8) {
        this.f24701c = bArr;
        this.f24702d = i9 + i8;
        this.f24704f = i8;
        this.f24705g = i8;
    }

    /* renamed from: A */
    public final long m10429A() {
        int i8 = this.f24704f;
        if (this.f24702d - i8 < 8) {
            throw C6105C.m10317e();
        }
        this.f24704f = i8 + 8;
        byte[] bArr = this.f24701c;
        return ((bArr[i8 + 7] & 255) << 56) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16) | ((bArr[i8 + 3] & 255) << 24) | ((bArr[i8 + 4] & 255) << 32) | ((bArr[i8 + 5] & 255) << 40) | ((bArr[i8 + 6] & 255) << 48);
    }

    /* renamed from: B */
    public final int m10430B() {
        int i8;
        int i9 = this.f24704f;
        int i10 = this.f24702d;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f24701c;
            byte b8 = bArr[i9];
            if (b8 >= 0) {
                this.f24704f = i11;
                return b8;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b8;
                if (i13 < 0) {
                    i8 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        i8 = i15 ^ 16256;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            i8 = (-2080896) ^ i17;
                        } else {
                            i14 = i9 + 5;
                            byte b9 = bArr[i16];
                            int i18 = (i17 ^ (b9 << 28)) ^ 266354560;
                            if (b9 < 0) {
                                i16 = i9 + 6;
                                if (bArr[i14] < 0) {
                                    i14 = i9 + 7;
                                    if (bArr[i16] < 0) {
                                        i16 = i9 + 8;
                                        if (bArr[i14] < 0) {
                                            i14 = i9 + 9;
                                            if (bArr[i16] < 0) {
                                                int i19 = i9 + 10;
                                                if (bArr[i14] >= 0) {
                                                    i12 = i19;
                                                    i8 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                                i8 = i18;
                            }
                            i8 = i18;
                        }
                        i12 = i16;
                    }
                    i12 = i14;
                }
                this.f24704f = i12;
                return i8;
            }
        }
        return (int) m10432D();
    }

    /* renamed from: C */
    public final long m10431C() {
        long j8;
        long j9;
        long j10;
        long j11;
        int i8 = this.f24704f;
        int i9 = this.f24702d;
        if (i9 != i8) {
            int i10 = i8 + 1;
            byte[] bArr = this.f24701c;
            byte b8 = bArr[i8];
            if (b8 >= 0) {
                this.f24704f = i10;
                return b8;
            }
            if (i9 - i10 >= 9) {
                int i11 = i8 + 2;
                int i12 = (bArr[i10] << 7) ^ b8;
                if (i12 < 0) {
                    j8 = i12 ^ (-128);
                } else {
                    int i13 = i8 + 3;
                    int i14 = (bArr[i11] << 14) ^ i12;
                    if (i14 >= 0) {
                        j8 = i14 ^ 16256;
                        i11 = i13;
                    } else {
                        int i15 = i8 + 4;
                        int i16 = i14 ^ (bArr[i13] << 21);
                        if (i16 < 0) {
                            j11 = (-2080896) ^ i16;
                        } else {
                            long j12 = i16;
                            i11 = i8 + 5;
                            long j13 = j12 ^ (bArr[i15] << 28);
                            if (j13 >= 0) {
                                j10 = 266354560;
                            } else {
                                i15 = i8 + 6;
                                long j14 = j13 ^ (bArr[i11] << 35);
                                if (j14 < 0) {
                                    j9 = -34093383808L;
                                } else {
                                    i11 = i8 + 7;
                                    j13 = j14 ^ (bArr[i15] << 42);
                                    if (j13 >= 0) {
                                        j10 = 4363953127296L;
                                    } else {
                                        i15 = i8 + 8;
                                        j14 = j13 ^ (bArr[i11] << 49);
                                        if (j14 < 0) {
                                            j9 = -558586000294016L;
                                        } else {
                                            i11 = i8 + 9;
                                            long j15 = (j14 ^ (bArr[i15] << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                int i17 = i8 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i11 = i17;
                                                }
                                            }
                                            j8 = j15;
                                        }
                                    }
                                }
                                j11 = j9 ^ j14;
                            }
                            j8 = j10 ^ j13;
                        }
                        i11 = i15;
                        j8 = j11;
                    }
                }
                this.f24704f = i11;
                return j8;
            }
        }
        return m10432D();
    }

    /* renamed from: D */
    public final long m10432D() {
        long j8 = 0;
        for (int i8 = 0; i8 < 64; i8 += 7) {
            int i9 = this.f24704f;
            if (i9 == this.f24702d) {
                throw C6105C.m10317e();
            }
            this.f24704f = i9 + 1;
            j8 |= (r3 & Byte.MAX_VALUE) << i8;
            if ((this.f24701c[i9] & 128) == 0) {
                return j8;
            }
        }
        throw C6105C.m10315c();
    }

    /* renamed from: E */
    public final void m10433E() {
        int i8 = this.f24702d + this.f24703e;
        this.f24702d = i8;
        int i9 = i8 - this.f24705g;
        int i10 = this.f24707i;
        if (i9 <= i10) {
            this.f24703e = 0;
            return;
        }
        int i11 = i9 - i10;
        this.f24703e = i11;
        this.f24702d = i8 - i11;
    }

    /* renamed from: F */
    public final void m10434F(int i8) {
        if (i8 >= 0) {
            int i9 = this.f24702d;
            int i10 = this.f24704f;
            if (i8 <= i9 - i10) {
                this.f24704f = i10 + i8;
                return;
            }
        }
        if (i8 >= 0) {
            throw C6105C.m10317e();
        }
        throw C6105C.m10316d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: a */
    public final void mo10435a(int i8) {
        if (this.f24706h != i8) {
            throw new C6105C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: b */
    public final int mo10436b() {
        return this.f24704f - this.f24705g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: c */
    public final boolean mo10437c() {
        return this.f24704f == this.f24702d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: d */
    public final void mo10438d(int i8) {
        this.f24707i = i8;
        m10433E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: e */
    public final int mo10439e(int i8) {
        if (i8 < 0) {
            throw C6105C.m10316d();
        }
        int mo10436b = mo10436b() + i8;
        if (mo10436b < 0) {
            throw new C6105C("Failed to parse the message.");
        }
        int i9 = this.f24707i;
        if (mo10436b > i9) {
            throw C6105C.m10317e();
        }
        this.f24707i = mo10436b;
        m10433E();
        return i9;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: f */
    public final boolean mo10440f() {
        return m10431C() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: g */
    public final C6140g mo10441g() {
        byte[] bArr;
        int m10430B = m10430B();
        byte[] bArr2 = this.f24701c;
        if (m10430B > 0) {
            int i8 = this.f24702d;
            int i9 = this.f24704f;
            if (m10430B <= i8 - i9) {
                C6140g m10424h = C6140g.m10424h(bArr2, i9, m10430B);
                this.f24704f += m10430B;
                return m10424h;
            }
        }
        if (m10430B == 0) {
            return C6140g.f24691o;
        }
        if (m10430B > 0) {
            int i10 = this.f24702d;
            int i11 = this.f24704f;
            if (m10430B <= i10 - i11) {
                int i12 = m10430B + i11;
                this.f24704f = i12;
                bArr = Arrays.copyOfRange(bArr2, i11, i12);
                C6140g c6140g = C6140g.f24691o;
                return new C6140g(bArr);
            }
        }
        if (m10430B > 0) {
            throw C6105C.m10317e();
        }
        if (m10430B != 0) {
            throw C6105C.m10316d();
        }
        bArr = AbstractC6103A.f24614b;
        C6140g c6140g2 = C6140g.f24691o;
        return new C6140g(bArr);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: h */
    public final double mo10442h() {
        return Double.longBitsToDouble(m10429A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: i */
    public final int mo10443i() {
        return m10430B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: j */
    public final int mo10444j() {
        return m10459z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: k */
    public final long mo10445k() {
        return m10429A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: l */
    public final float mo10446l() {
        return Float.intBitsToFloat(m10459z());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: m */
    public final int mo10447m() {
        return m10430B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: n */
    public final long mo10448n() {
        return m10431C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: o */
    public final int mo10449o() {
        return m10459z();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: p */
    public final long mo10450p() {
        return m10429A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: q */
    public final int mo10451q() {
        int m10430B = m10430B();
        return (-(m10430B & 1)) ^ (m10430B >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: r */
    public final long mo10452r() {
        long m10431C = m10431C();
        return (-(m10431C & 1)) ^ (m10431C >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: s */
    public final String mo10453s() {
        int m10430B = m10430B();
        if (m10430B > 0) {
            int i8 = this.f24702d;
            int i9 = this.f24704f;
            if (m10430B <= i8 - i9) {
                String str = new String(this.f24701c, i9, m10430B, AbstractC6103A.f24613a);
                this.f24704f += m10430B;
                return str;
            }
        }
        if (m10430B == 0) {
            return "";
        }
        if (m10430B < 0) {
            throw C6105C.m10316d();
        }
        throw C6105C.m10317e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: t */
    public final String mo10454t() {
        int m10430B = m10430B();
        if (m10430B > 0) {
            int i8 = this.f24702d;
            int i9 = this.f24704f;
            if (m10430B <= i8 - i9) {
                String mo6419v = AbstractC6163r0.f24742a.mo6419v(this.f24701c, i9, m10430B);
                this.f24704f += m10430B;
                return mo6419v;
            }
        }
        if (m10430B == 0) {
            return "";
        }
        if (m10430B <= 0) {
            throw C6105C.m10316d();
        }
        throw C6105C.m10317e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: u */
    public final int mo10455u() {
        if (mo10437c()) {
            this.f24706h = 0;
            return 0;
        }
        int m10430B = m10430B();
        this.f24706h = m10430B;
        if ((m10430B >>> 3) != 0) {
            return m10430B;
        }
        throw new C6105C("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: v */
    public final int mo10456v() {
        return m10430B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: w */
    public final long mo10457w() {
        return m10431C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6148k
    /* renamed from: x */
    public final boolean mo10458x(int i8) {
        int i9 = i8 & 7;
        int i10 = 0;
        if (i9 != 0) {
            if (i9 == 1) {
                m10434F(8);
                return true;
            }
            if (i9 == 2) {
                m10434F(m10430B());
                return true;
            }
            if (i9 == 3) {
                m10475y();
                mo10435a(((i8 >>> 3) << 3) | 4);
                return true;
            }
            if (i9 == 4) {
                return false;
            }
            if (i9 != 5) {
                throw C6105C.m10314b();
            }
            m10434F(4);
            return true;
        }
        int i11 = this.f24702d - this.f24704f;
        byte[] bArr = this.f24701c;
        if (i11 >= 10) {
            while (i10 < 10) {
                int i12 = this.f24704f;
                this.f24704f = i12 + 1;
                if (bArr[i12] < 0) {
                    i10++;
                }
            }
            throw C6105C.m10315c();
        }
        while (i10 < 10) {
            int i13 = this.f24704f;
            if (i13 == this.f24702d) {
                throw C6105C.m10317e();
            }
            this.f24704f = i13 + 1;
            if (bArr[i13] < 0) {
                i10++;
            }
        }
        throw C6105C.m10315c();
        return true;
    }

    /* renamed from: z */
    public final int m10459z() {
        int i8 = this.f24704f;
        if (this.f24702d - i8 < 4) {
            throw C6105C.m10317e();
        }
        this.f24704f = i8 + 4;
        byte[] bArr = this.f24701c;
        return ((bArr[i8 + 3] & 255) << 24) | (bArr[i8] & 255) | ((bArr[i8 + 1] & 255) << 8) | ((bArr[i8 + 2] & 255) << 16);
    }
}
