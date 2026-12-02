package p280g3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p190W1.C5214b;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p228a5.C5986h;
import p271f3.C7159c;

/* renamed from: g3.c */
/* loaded from: classes3.dex */
public final class C7478c extends AbstractC7483h {

    /* renamed from: i */
    public final int f30808i;

    /* renamed from: j */
    public final int f30809j;

    /* renamed from: k */
    public final int f30810k;

    /* renamed from: o */
    public List f30814o;

    /* renamed from: p */
    public List f30815p;

    /* renamed from: q */
    public int f30816q;

    /* renamed from: r */
    public int f30817r;

    /* renamed from: s */
    public boolean f30818s;

    /* renamed from: t */
    public boolean f30819t;

    /* renamed from: u */
    public byte f30820u;

    /* renamed from: v */
    public byte f30821v;

    /* renamed from: x */
    public boolean f30823x;

    /* renamed from: y */
    public long f30824y;

    /* renamed from: z */
    public static final int[] f30806z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: A */
    public static final int[] f30799A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: B */
    public static final int[] f30800B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: C */
    public static final int[] f30801C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};

    /* renamed from: D */
    public static final int[] f30802D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* renamed from: E */
    public static final int[] f30803E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: F */
    public static final int[] f30804F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: G */
    public static final boolean[] f30805G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: h */
    public final C5642y f30807h = new C5642y();

    /* renamed from: m */
    public final ArrayList f30812m = new ArrayList();

    /* renamed from: n */
    public C7477b f30813n = new C7477b(0, 4);

    /* renamed from: w */
    public int f30822w = 0;

    /* renamed from: l */
    public final long f30811l = 16000000;

    public C7478c(String str, int i8) {
        this.f30808i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i8 == 1) {
            this.f30810k = 0;
            this.f30809j = 0;
        } else if (i8 == 2) {
            this.f30810k = 1;
            this.f30809j = 0;
        } else if (i8 == 3) {
            this.f30810k = 0;
            this.f30809j = 1;
        } else if (i8 != 4) {
            AbstractC5622e.m9364k("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f30810k = 0;
            this.f30809j = 0;
        } else {
            this.f30810k = 1;
            this.f30809j = 1;
        }
        m12997m(0);
        m12996l();
        this.f30823x = true;
        this.f30824y = -9223372036854775807L;
    }

    @Override // p280g3.AbstractC7483h, p262e2.InterfaceC6936c
    public final void flush() {
        super.flush();
        this.f30814o = null;
        this.f30815p = null;
        m12997m(0);
        this.f30817r = 4;
        this.f30813n.f30798h = 4;
        m12996l();
        this.f30818s = false;
        this.f30819t = false;
        this.f30820u = (byte) 0;
        this.f30821v = (byte) 0;
        this.f30822w = 0;
        this.f30823x = true;
        this.f30824y = -9223372036854775807L;
    }

    @Override // p280g3.AbstractC7483h
    /* renamed from: g */
    public final C5986h mo12991g() {
        List list = this.f30814o;
        this.f30815p = list;
        list.getClass();
        return new C5986h(1, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085 A[SYNTHETIC] */
    @Override // p280g3.AbstractC7483h
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo12992h(C7482g c7482g) {
        boolean z8;
        ByteBuffer byteBuffer = c7482g.f27786q;
        byteBuffer.getClass();
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        C5642y c5642y = this.f30807h;
        c5642y.m9406L(limit, array);
        boolean z9 = false;
        while (true) {
            int m9410a = c5642y.m9410a();
            int i8 = this.f30808i;
            if (m9410a < i8) {
                if (z9) {
                    int i9 = this.f30816q;
                    if (i9 == 1 || i9 == 3) {
                        this.f30814o = m12995k();
                        this.f30824y = this.f30874e;
                        return;
                    }
                    return;
                }
                return;
            }
            int m9396B = i8 == 2 ? -4 : c5642y.m9396B();
            int m9396B2 = c5642y.m9396B();
            int m9396B3 = c5642y.m9396B();
            if ((m9396B & 2) == 0 && (m9396B & 1) == this.f30809j) {
                byte b8 = (byte) (m9396B2 & 127);
                byte b9 = (byte) (m9396B3 & 127);
                if (b8 != 0 || b9 != 0) {
                    boolean z10 = this.f30818s;
                    if ((m9396B & 4) == 4) {
                        boolean[] zArr = f30805G;
                        if (zArr[m9396B2] && zArr[m9396B3]) {
                            z8 = true;
                            this.f30818s = z8;
                            if (z8 || (b8 & 240) != 16) {
                                this.f30819t = false;
                            } else if (this.f30819t && this.f30820u == b8 && this.f30821v == b9) {
                                this.f30819t = false;
                            } else {
                                this.f30819t = true;
                                this.f30820u = b8;
                                this.f30821v = b9;
                            }
                            if (!z8) {
                                if (1 <= b8 && b8 <= 15) {
                                    this.f30823x = false;
                                } else if ((b8 & 246) == 20) {
                                    if (b9 != 32 && b9 != 47) {
                                        switch (b9) {
                                            default:
                                                switch (b9) {
                                                    case 42:
                                                    case 43:
                                                        this.f30823x = false;
                                                        break;
                                                }
                                            case 37:
                                            case 38:
                                            case 39:
                                                this.f30823x = true;
                                                break;
                                        }
                                    }
                                    this.f30823x = true;
                                }
                                if (this.f30823x) {
                                    int i10 = b8 & 224;
                                    if (i10 == 0) {
                                        this.f30822w = (b8 >> 3) & 1;
                                    }
                                    if (this.f30822w == this.f30810k) {
                                        if (i10 == 0) {
                                            int i11 = b8 & 247;
                                            if (i11 == 17 && (b9 & 240) == 48) {
                                                this.f30813n.m12986a((char) f30802D[b9 & 15]);
                                            } else {
                                                int i12 = b8 & 246;
                                                if (i12 == 18 && (b9 & 224) == 32) {
                                                    this.f30813n.m12987b();
                                                    this.f30813n.m12986a((char) ((b8 & 1) == 0 ? f30803E[b9 & 31] : f30804F[b9 & 31]));
                                                } else if (i11 == 17 && (b9 & 240) == 32) {
                                                    this.f30813n.m12986a(' ');
                                                    boolean z11 = (b9 & 1) == 1;
                                                    C7477b c7477b = this.f30813n;
                                                    c7477b.f30791a.add(new C7476a((b9 >> 1) & 7, z11, c7477b.f30793c.length()));
                                                } else if ((b8 & 240) == 16 && (b9 & 192) == 64) {
                                                    int i13 = f30806z[b8 & 7];
                                                    if ((b9 & 32) != 0) {
                                                        i13++;
                                                    }
                                                    C7477b c7477b2 = this.f30813n;
                                                    if (i13 != c7477b2.f30794d) {
                                                        if (this.f30816q != 1 && !c7477b2.m12990e()) {
                                                            C7477b c7477b3 = new C7477b(this.f30816q, this.f30817r);
                                                            this.f30813n = c7477b3;
                                                            this.f30812m.add(c7477b3);
                                                        }
                                                        this.f30813n.f30794d = i13;
                                                    }
                                                    boolean z12 = (b9 & 16) == 16;
                                                    boolean z13 = (b9 & 1) == 1;
                                                    int i14 = (b9 >> 1) & 7;
                                                    C7477b c7477b4 = this.f30813n;
                                                    c7477b4.f30791a.add(new C7476a(z12 ? 8 : i14, z13, c7477b4.f30793c.length()));
                                                    if (z12) {
                                                        this.f30813n.f30795e = f30799A[i14];
                                                    }
                                                } else if (i11 == 23 && b9 >= 33 && b9 <= 35) {
                                                    this.f30813n.f30796f = b9 - 32;
                                                } else if (i12 == 20 && (b9 & 240) == 32) {
                                                    if (b9 == 32) {
                                                        m12997m(2);
                                                    } else if (b9 != 41) {
                                                        switch (b9) {
                                                            case 37:
                                                                m12997m(1);
                                                                this.f30817r = 2;
                                                                this.f30813n.f30798h = 2;
                                                                break;
                                                            case 38:
                                                                m12997m(1);
                                                                this.f30817r = 3;
                                                                this.f30813n.f30798h = 3;
                                                                break;
                                                            case 39:
                                                                m12997m(1);
                                                                this.f30817r = 4;
                                                                this.f30813n.f30798h = 4;
                                                                break;
                                                            default:
                                                                int i15 = this.f30816q;
                                                                if (i15 != 0) {
                                                                    if (b9 == 33) {
                                                                        this.f30813n.m12987b();
                                                                        break;
                                                                    } else {
                                                                        switch (b9) {
                                                                            case 44:
                                                                                this.f30814o = Collections.EMPTY_LIST;
                                                                                if (i15 == 1 || i15 == 3) {
                                                                                    m12996l();
                                                                                    break;
                                                                                }
                                                                            case 45:
                                                                                if (i15 == 1 && !this.f30813n.m12990e()) {
                                                                                    C7477b c7477b5 = this.f30813n;
                                                                                    ArrayList arrayList = c7477b5.f30792b;
                                                                                    arrayList.add(c7477b5.m12989d());
                                                                                    c7477b5.f30793c.setLength(0);
                                                                                    c7477b5.f30791a.clear();
                                                                                    int min = Math.min(c7477b5.f30798h, c7477b5.f30794d);
                                                                                    while (arrayList.size() >= min) {
                                                                                        arrayList.remove(0);
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 46:
                                                                                m12996l();
                                                                                break;
                                                                            case 47:
                                                                                this.f30814o = m12995k();
                                                                                m12996l();
                                                                                break;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        m12997m(3);
                                                    }
                                                }
                                            }
                                        } else {
                                            C7477b c7477b6 = this.f30813n;
                                            int[] iArr = f30801C;
                                            c7477b6.m12986a((char) iArr[(b8 & Byte.MAX_VALUE) - 32]);
                                            if ((b9 & 224) != 0) {
                                                this.f30813n.m12986a((char) iArr[(b9 & Byte.MAX_VALUE) - 32]);
                                            }
                                        }
                                        z9 = true;
                                    }
                                }
                            } else if (z10) {
                                m12996l();
                                z9 = true;
                            }
                        }
                    }
                    z8 = false;
                    this.f30818s = z8;
                    if (z8) {
                    }
                    this.f30819t = false;
                    if (!z8) {
                    }
                }
            }
        }
    }

    @Override // p280g3.AbstractC7483h, p262e2.InterfaceC6936c
    /* renamed from: i */
    public final C7159c mo12232e() {
        C7159c c7159c;
        C7159c mo12232e = super.mo12232e();
        if (mo12232e != null) {
            return mo12232e;
        }
        long j8 = this.f30811l;
        if (j8 == -9223372036854775807L) {
            return null;
        }
        long j9 = this.f30824y;
        if (j9 == -9223372036854775807L || this.f30874e - j9 < j8 || (c7159c = (C7159c) this.f30871b.pollFirst()) == null) {
            return null;
        }
        this.f30814o = Collections.EMPTY_LIST;
        this.f30824y = -9223372036854775807L;
        C5986h mo12991g = mo12991g();
        long j10 = this.f30874e;
        c7159c.f27791o = j10;
        c7159c.f28827q = mo12991g;
        c7159c.f28828r = j10;
        return c7159c;
    }

    @Override // p280g3.AbstractC7483h
    /* renamed from: j */
    public final boolean mo12994j() {
        return this.f30814o != this.f30815p;
    }

    /* renamed from: k */
    public final ArrayList m12995k() {
        ArrayList arrayList = this.f30812m;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i8 = 2;
        for (int i9 = 0; i9 < size; i9++) {
            C5214b m12988c = ((C7477b) arrayList.get(i9)).m12988c(Integer.MIN_VALUE);
            arrayList2.add(m12988c);
            if (m12988c != null) {
                i8 = Math.min(i8, m12988c.f21009i);
            }
        }
        ArrayList arrayList3 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            C5214b c5214b = (C5214b) arrayList2.get(i10);
            if (c5214b != null) {
                if (c5214b.f21009i != i8) {
                    c5214b = ((C7477b) arrayList.get(i10)).m12988c(i8);
                    c5214b.getClass();
                }
                arrayList3.add(c5214b);
            }
        }
        return arrayList3;
    }

    /* renamed from: l */
    public final void m12996l() {
        C7477b c7477b = this.f30813n;
        c7477b.f30797g = this.f30816q;
        c7477b.f30791a.clear();
        c7477b.f30792b.clear();
        c7477b.f30793c.setLength(0);
        c7477b.f30794d = 15;
        c7477b.f30795e = 0;
        c7477b.f30796f = 0;
        ArrayList arrayList = this.f30812m;
        arrayList.clear();
        arrayList.add(this.f30813n);
    }

    /* renamed from: m */
    public final void m12997m(int i8) {
        int i9 = this.f30816q;
        if (i9 == i8) {
            return;
        }
        this.f30816q = i8;
        if (i8 != 3) {
            m12996l();
            if (i9 == 3 || i8 == 1 || i8 == 0) {
                this.f30814o = Collections.EMPTY_LIST;
                return;
            }
            return;
        }
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f30812m;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((C7477b) arrayList.get(i10)).f30797g = i8;
            i10++;
        }
    }

    @Override // p280g3.AbstractC7483h, p262e2.InterfaceC6936c
    /* renamed from: a */
    public final void mo12229a() {
    }
}
