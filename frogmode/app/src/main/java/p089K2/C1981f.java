package p089K2;

import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p159S4.AbstractC4069E1;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: K2.f */
/* loaded from: classes3.dex */
public final class C1981f implements InterfaceC1976a {

    /* renamed from: a */
    public final C8354n0 f7166a;

    /* renamed from: b */
    public final int f7167b;

    public C1981f(int i8, C8354n0 c8354n0) {
        this.f7167b = i8;
        this.f7166a = c8354n0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x018f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1981f m4136b(int i8, C5642y c5642y) {
        InterfaceC1976a interfaceC1976a;
        String str;
        int i9 = 1;
        int i10 = 4;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i11 = c5642y.f22537c;
        int i12 = -2;
        int i13 = 0;
        while (c5642y.m9410a() > 8) {
            int m9422p = c5642y.m9422p();
            int m9422p2 = c5642y.f22536b + c5642y.m9422p();
            c5642y.m9407M(m9422p2);
            if (m9422p == 1414744396) {
                interfaceC1976a = m4136b(c5642y.m9422p(), c5642y);
            } else {
                C1979d c1979d = null;
                switch (m9422p) {
                    case 1718776947:
                        if (i12 != 2) {
                            if (i12 != i9) {
                                AbstractC5622e.m9364k("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + AbstractC5617G.m9266K(i12));
                                interfaceC1976a = null;
                                break;
                            } else {
                                int m9427u = c5642y.m9427u();
                                String str2 = m9427u != i9 ? m9427u != 85 ? m9427u != 255 ? m9427u != 8192 ? m9427u != 8193 ? null : "audio/vnd.dts" : "audio/ac3" : "audio/mp4a-latm" : "audio/mpeg" : "audio/raw";
                                if (str2 != null) {
                                    int m9427u2 = c5642y.m9427u();
                                    int m9422p3 = c5642y.m9422p();
                                    c5642y.m9409O(6);
                                    int m9427u3 = c5642y.m9427u();
                                    String str3 = AbstractC5617G.f22445a;
                                    int m9262G = AbstractC5617G.m9262G(m9427u3, ByteOrder.LITTLE_ENDIAN);
                                    int m9427u4 = c5642y.m9410a() > 0 ? c5642y.m9427u() : 0;
                                    C4709r c4709r = new C4709r();
                                    c4709r.f18480m = AbstractC4668T.m7742q(str2);
                                    c4709r.f18458E = m9427u2;
                                    c4709r.f18459F = m9422p3;
                                    if (str2.equals("audio/raw") && m9262G != 0) {
                                        c4709r.f18460G = m9262G;
                                    }
                                    if (str2.equals("audio/mp4a-latm") && m9427u4 > 0) {
                                        byte[] bArr = new byte[m9427u4];
                                        c5642y.m9418l(bArr, 0, m9427u4);
                                        c4709r.f18483p = AbstractC8318Q.m13924t(bArr);
                                    }
                                    interfaceC1976a = new C1982g(new C4711s(c4709r));
                                    break;
                                } else {
                                    AbstractC4069E1.m7235u("Ignoring track with unsupported format tag ", m9427u, "StreamFormatChunk");
                                }
                            }
                        } else {
                            c5642y.m9409O(i10);
                            int m9422p4 = c5642y.m9422p();
                            int m9422p5 = c5642y.m9422p();
                            c5642y.m9409O(i10);
                            int m9422p6 = c5642y.m9422p();
                            switch (m9422p6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str = "video/mp4v-es";
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str = "video/avc";
                                    break;
                                case 842289229:
                                    str = "video/mp42";
                                    break;
                                case 859066445:
                                    str = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str = "video/mjpeg";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                C4709r c4709r2 = new C4709r();
                                c4709r2.f18487t = m9422p4;
                                c4709r2.f18488u = m9422p5;
                                c4709r2.m7807d(str);
                                interfaceC1976a = new C1982g(new C4711s(c4709r2));
                                break;
                            } else {
                                AbstractC4069E1.m7235u("Ignoring track with unsupported compression ", m9422p6, "StreamFormatChunk");
                            }
                        }
                        interfaceC1976a = c1979d;
                        break;
                    case 1751742049:
                        int m9422p7 = c5642y.m9422p();
                        c5642y.m9409O(8);
                        int m9422p8 = c5642y.m9422p();
                        int m9422p9 = c5642y.m9422p();
                        c5642y.m9409O(i10);
                        c5642y.m9422p();
                        c5642y.m9409O(12);
                        interfaceC1976a = new C1978c(m9422p7, m9422p8, m9422p9);
                        break;
                    case 1752331379:
                        int m9422p10 = c5642y.m9422p();
                        c5642y.m9409O(12);
                        c5642y.m9422p();
                        int m9422p11 = c5642y.m9422p();
                        int m9422p12 = c5642y.m9422p();
                        c5642y.m9409O(i10);
                        int m9422p13 = c5642y.m9422p();
                        int m9422p14 = c5642y.m9422p();
                        c5642y.m9409O(i10);
                        c1979d = new C1979d(m9422p10, m9422p11, m9422p12, m9422p13, m9422p14, c5642y.m9422p());
                        interfaceC1976a = c1979d;
                        break;
                    case 1852994675:
                        interfaceC1976a = new C1983h(c5642y.m9432z(c5642y.m9410a(), StandardCharsets.UTF_8));
                        break;
                    default:
                        interfaceC1976a = c1979d;
                        break;
                }
                if (interfaceC1976a != null) {
                    if (interfaceC1976a.getType() == 1752331379) {
                        i12 = ((C1979d) interfaceC1976a).m4133a();
                    }
                    int i14 = i13 + 1;
                    int m13903g = AbstractC8312K.m13903g(objArr.length, i14);
                    if (m13903g > objArr.length) {
                        objArr = Arrays.copyOf(objArr, m13903g);
                    }
                    objArr[i13] = interfaceC1976a;
                    i13 = i14;
                }
                c5642y.m9408N(m9422p2);
                c5642y.m9407M(i11);
                i9 = 1;
                i10 = 4;
            }
            if (interfaceC1976a != null) {
            }
            c5642y.m9408N(m9422p2);
            c5642y.m9407M(i11);
            i9 = 1;
            i10 = 4;
        }
        return new C1981f(i8, AbstractC8318Q.m13920n(i13, objArr));
    }

    /* renamed from: a */
    public final InterfaceC1976a m4137a(Class cls) {
        C8316O listIterator = this.f7166a.listIterator(0);
        while (listIterator.hasNext()) {
            InterfaceC1976a interfaceC1976a = (InterfaceC1976a) listIterator.next();
            if (interfaceC1976a.getClass() == cls) {
                return interfaceC1976a;
            }
        }
        return null;
    }

    @Override // p089K2.InterfaceC1976a
    public final int getType() {
        return this.f7167b;
    }
}
