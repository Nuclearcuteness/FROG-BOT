package p246c3;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import p072I2.InterfaceC1722G;
import p072I2.InterfaceC1744p;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4667S;
import p172U1.C4709r;
import p172U1.InterfaceC4666Q;
import p191W2.AbstractC5230i;
import p191W2.C5222a;
import p191W2.C5226e;
import p191W2.C5235n;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p208Y1.AbstractC5724e;
import p208Y1.C5720a;
import p301i6.AbstractC8318Q;
import p304j$.util.Objects;
import p330l6.C10059a;
import p349o.AbstractC10303E;

/* renamed from: c3.p */
/* loaded from: classes3.dex */
public abstract class AbstractC6486p {

    /* renamed from: a */
    public static final int[] f26170a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    /* renamed from: a */
    public static byte[] m11242a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    /* renamed from: b */
    public static C5720a m11243b(C4667S c4667s, String str) {
        int i8 = 0;
        while (true) {
            InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
            if (i8 >= interfaceC4666QArr.length) {
                return null;
            }
            InterfaceC4666Q interfaceC4666Q = interfaceC4666QArr[i8];
            if (interfaceC4666Q instanceof C5720a) {
                C5720a c5720a = (C5720a) interfaceC4666Q;
                if (c5720a.f22672a.equals(str)) {
                    return c5720a;
                }
            }
            i8++;
        }
    }

    /* renamed from: c */
    public static String m11244c(ArrayList arrayList) {
        int size = arrayList.size();
        boolean z8 = false;
        String str = null;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            String str2 = ((C6490t) obj).f26205a.f26177g.f18564n;
            if (AbstractC4668T.m7741p(str2)) {
                return "video/mp4";
            }
            if (AbstractC4668T.m7737l(str2)) {
                z8 = true;
            } else if (AbstractC4668T.m7739n(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z8 ? "audio/mp4" : str != null ? str : "application/mp4";
    }

    /* renamed from: d */
    public static boolean m11245d(int i8, boolean z8) {
        if ((i8 >>> 8) == 3368816) {
            return true;
        }
        if (i8 == 1751476579 && z8) {
            return true;
        }
        int[] iArr = f26170a;
        for (int i9 = 0; i9 < 29; i9++) {
            if (iArr[i9] == i8) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static C5226e m11246e(int i8, C5642y c5642y) {
        int m9420n = c5642y.m9420n();
        if (c5642y.m9420n() == 1684108385) {
            c5642y.m9409O(8);
            String m9430x = c5642y.m9430x(m9420n - 16);
            return new C5226e("und", m9430x, m9430x);
        }
        AbstractC5622e.m9364k("MetadataUtil", "Failed to parse comment attribute: " + AbstractC5724e.m9530c(i8));
        return null;
    }

    /* renamed from: f */
    public static C5222a m11247f(C5642y c5642y) {
        int m9420n = c5642y.m9420n();
        if (c5642y.m9420n() != 1684108385) {
            AbstractC5622e.m9364k("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int m9420n2 = c5642y.m9420n();
        byte[] bArr = AbstractC6474d.f26053a;
        int i8 = m9420n2 & 16777215;
        String str = i8 == 13 ? "image/jpeg" : i8 == 14 ? "image/png" : null;
        if (str == null) {
            AbstractC4069E1.m7235u("Unrecognized cover art flags: ", i8, "MetadataUtil");
            return null;
        }
        c5642y.m9409O(4);
        int i9 = m9420n - 16;
        byte[] bArr2 = new byte[i9];
        c5642y.m9418l(bArr2, 0, i9);
        return new C5222a(str, null, 3, bArr2);
    }

    /* renamed from: g */
    public static C5235n m11248g(int i8, C5642y c5642y, String str) {
        int m9420n = c5642y.m9420n();
        if (c5642y.m9420n() == 1684108385 && m9420n >= 22) {
            c5642y.m9409O(10);
            int m9402H = c5642y.m9402H();
            if (m9402H > 0) {
                String m16467u = AbstractC10303E.m16467u(m9402H, "");
                int m9402H2 = c5642y.m9402H();
                if (m9402H2 > 0) {
                    m16467u = AbstractC4069E1.m7231q(m16467u, m9402H2, "/");
                }
                return new C5235n(str, null, AbstractC8318Q.m13924t(m16467u));
            }
        }
        AbstractC5622e.m9364k("MetadataUtil", "Failed to parse index/count attribute: " + AbstractC5724e.m9530c(i8));
        return null;
    }

    /* renamed from: h */
    public static int m11249h(C5642y c5642y) {
        int m9420n = c5642y.m9420n();
        if (c5642y.m9420n() == 1684108385) {
            c5642y.m9409O(8);
            int i8 = m9420n - 16;
            if (i8 == 1) {
                return c5642y.m9396B();
            }
            if (i8 == 2) {
                return c5642y.m9402H();
            }
            if (i8 == 3) {
                return c5642y.m9399E();
            }
            if (i8 == 4 && (c5642y.m9417k() & 128) == 0) {
                return c5642y.m9400F();
            }
        }
        AbstractC5622e.m9364k("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* renamed from: i */
    public static AbstractC5230i m11250i(int i8, String str, C5642y c5642y, boolean z8, boolean z9) {
        int m11249h = m11249h(c5642y);
        if (z9) {
            m11249h = Math.min(1, m11249h);
        }
        if (m11249h >= 0) {
            return z8 ? new C5235n(str, null, AbstractC8318Q.m13924t(Integer.toString(m11249h))) : new C5226e("und", str, Integer.toString(m11249h));
        }
        AbstractC5622e.m9364k("MetadataUtil", "Failed to parse uint8 attribute: " + AbstractC5724e.m9530c(i8));
        return null;
    }

    /* renamed from: j */
    public static C6483m m11251j(byte[] bArr) {
        UUID[] uuidArr;
        C5642y c5642y = new C5642y(bArr);
        if (c5642y.f22537c < 32) {
            return null;
        }
        c5642y.m9408N(0);
        int m9410a = c5642y.m9410a();
        int m9420n = c5642y.m9420n();
        if (m9420n != m9410a) {
            AbstractC5622e.m9364k("PsshAtomUtil", "Advertised atom size (" + m9420n + ") does not match buffer size: " + m9410a);
            return null;
        }
        int m9420n2 = c5642y.m9420n();
        if (m9420n2 != 1886614376) {
            AbstractC4069E1.m7235u("Atom type is not pssh: ", m9420n2, "PsshAtomUtil");
            return null;
        }
        int m11219e = AbstractC6474d.m11219e(c5642y.m9420n());
        if (m11219e > 1) {
            AbstractC4069E1.m7235u("Unsupported pssh version: ", m11219e, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(c5642y.m9428v(), c5642y.m9428v());
        if (m11219e == 1) {
            int m9400F = c5642y.m9400F();
            uuidArr = new UUID[m9400F];
            for (int i8 = 0; i8 < m9400F; i8++) {
                uuidArr[i8] = new UUID(c5642y.m9428v(), c5642y.m9428v());
            }
        } else {
            uuidArr = null;
        }
        int m9400F2 = c5642y.m9400F();
        int m9410a2 = c5642y.m9410a();
        if (m9400F2 == m9410a2) {
            byte[] bArr2 = new byte[m9400F2];
            c5642y.m9418l(bArr2, 0, m9400F2);
            return new C6483m(uuid, m11219e, bArr2, uuidArr);
        }
        AbstractC5622e.m9364k("PsshAtomUtil", "Atom data size (" + m9400F2 + ") does not match the bytes left: " + m9410a2);
        return null;
    }

    /* renamed from: k */
    public static byte[] m11252k(UUID uuid, byte[] bArr) {
        C6483m m11251j = m11251j(bArr);
        if (m11251j == null) {
            return null;
        }
        UUID uuid2 = (UUID) m11251j.f26160o;
        if (uuid.equals(uuid2)) {
            return (byte[]) m11251j.f26161p;
        }
        AbstractC5622e.m9364k("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    /* renamed from: l */
    public static C5235n m11253l(int i8, C5642y c5642y, String str) {
        int m9420n = c5642y.m9420n();
        if (c5642y.m9420n() == 1684108385) {
            c5642y.m9409O(8);
            return new C5235n(str, null, AbstractC8318Q.m13924t(c5642y.m9430x(m9420n - 16)));
        }
        AbstractC5622e.m9364k("MetadataUtil", "Failed to parse text attribute: " + AbstractC5724e.m9530c(i8));
        return null;
    }

    /* renamed from: m */
    public static void m11254m(int i8, C4667S c4667s, C4709r c4709r, C4667S c4667s2, C4667S... c4667sArr) {
        if (c4667s2 == null) {
            c4667s2 = new C4667S(new InterfaceC4666Q[0]);
        }
        if (c4667s != null) {
            int i9 = 0;
            while (true) {
                InterfaceC4666Q[] interfaceC4666QArr = c4667s.f18235a;
                if (i9 >= interfaceC4666QArr.length) {
                    break;
                }
                InterfaceC4666Q interfaceC4666Q = interfaceC4666QArr[i9];
                if (interfaceC4666Q instanceof C5720a) {
                    C5720a c5720a = (C5720a) interfaceC4666Q;
                    if (!c5720a.f22672a.equals("com.android.capture.fps")) {
                        c4667s2 = c4667s2.m7724a(c5720a);
                    } else if (i8 == 2) {
                        c4667s2 = c4667s2.m7724a(c5720a);
                    }
                }
                i9++;
            }
        }
        for (C4667S c4667s3 : c4667sArr) {
            c4667s2 = c4667s2.m7725b(c4667s3);
        }
        if (c4667s2.f18235a.length > 0) {
            c4709r.f18478k = c4667s2;
        }
    }

    /* renamed from: n */
    public static InterfaceC1722G m11255n(InterfaceC1744p interfaceC1744p, boolean z8, boolean z9) {
        InterfaceC1722G interfaceC1722G;
        boolean z10;
        int i8;
        long j8;
        int i9;
        int[] iArr;
        boolean z11 = true;
        long mo1760o = interfaceC1744p.mo1760o();
        long j9 = 4096;
        long j10 = -1;
        if (mo1760o != -1 && mo1760o <= 4096) {
            j9 = mo1760o;
        }
        int i10 = (int) j9;
        C5642y c5642y = new C5642y(64);
        int i11 = 0;
        int i12 = 0;
        boolean z12 = false;
        while (i12 < i10) {
            c5642y.m9405K(8);
            if (!interfaceC1744p.mo1735F(c5642y.f22535a, i11, 8, z11)) {
                break;
            }
            long m9398D = c5642y.m9398D();
            int m9420n = c5642y.m9420n();
            if (m9398D == 1) {
                interfaceC1744p.mo1739L(c5642y.f22535a, 8, 8);
                i9 = 16;
                c5642y.m9407M(16);
                j8 = c5642y.m9428v();
                i8 = i12;
            } else {
                if (m9398D == 0) {
                    long mo1760o2 = interfaceC1744p.mo1760o();
                    if (mo1760o2 != j10) {
                        m9398D = (mo1760o2 - interfaceC1744p.mo1737H()) + 8;
                    }
                }
                i8 = i12;
                j8 = m9398D;
                i9 = 8;
            }
            long j11 = i9;
            if (j8 < j11) {
                return new C6480j();
            }
            int i13 = i8 + i9;
            interfaceC1722G = null;
            if (m9420n == 1836019574) {
                i10 += (int) j8;
                if (mo1760o != -1 && i10 > mo1760o) {
                    i10 = (int) mo1760o;
                }
                i12 = i13;
            } else {
                if (m9420n == 1836019558 || m9420n == 1836475768) {
                    z10 = true;
                    break;
                }
                if (m9420n == 1835295092) {
                    z12 = true;
                }
                long j12 = mo1760o;
                if ((i13 + j8) - j11 >= i10) {
                    break;
                }
                int i14 = (int) (j8 - j11);
                i12 = i13 + i14;
                if (m9420n == 1718909296) {
                    if (i14 < 8) {
                        return new C6480j();
                    }
                    c5642y.m9405K(i14);
                    interfaceC1744p.mo1739L(c5642y.f22535a, 0, i14);
                    if (m11245d(c5642y.m9420n(), z9)) {
                        z12 = true;
                    }
                    c5642y.m9409O(4);
                    int m9410a = c5642y.m9410a() / 4;
                    if (!z12 && m9410a > 0) {
                        iArr = new int[m9410a];
                        int i15 = 0;
                        while (true) {
                            if (i15 >= m9410a) {
                                break;
                            }
                            int m9420n2 = c5642y.m9420n();
                            iArr[i15] = m9420n2;
                            if (m11245d(m9420n2, z9)) {
                                z12 = true;
                                break;
                            }
                            i15++;
                        }
                    } else {
                        iArr = null;
                    }
                    if (!z12) {
                        C6480j c6480j = new C6480j();
                        if (iArr == null) {
                            C10059a c10059a = C10059a.f43170o;
                            return c6480j;
                        }
                        C10059a c10059a2 = C10059a.f43170o;
                        if (iArr.length == 0) {
                            C10059a c10059a3 = C10059a.f43170o;
                            return c6480j;
                        }
                        new C10059a(Arrays.copyOf(iArr, iArr.length));
                        return c6480j;
                    }
                } else if (i14 != 0) {
                    interfaceC1744p.mo1740M(i14);
                }
                mo1760o = j12;
            }
            z11 = true;
            j10 = -1;
            i11 = 0;
        }
        interfaceC1722G = null;
        z10 = false;
        return !z12 ? C6480j.f26120c : z8 != z10 ? z10 ? C6480j.f26118a : C6480j.f26119b : interfaceC1722G;
    }
}
