package p162T;

import android.content.res.Configuration;
import android.view.View;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.UUID;
import p008B.C0206N;
import p070I0.AbstractC1652w0;
import p078J.C1814K;
import p129P.AbstractC3489c;
import p179V.AbstractC4821b;
import p179V.AbstractC4824e;
import p179V.AbstractC4825f;
import p179V.AbstractC4828i;
import p179V.AbstractC4834o;
import p179V.AbstractC4843x;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5151o;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p278g1.C7388o;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p340m7.C10207e;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p359p0.InterfaceC10521b0;
import p407v.C11363c;

/* renamed from: T.O0 */
/* loaded from: classes3.dex */
public abstract class AbstractC4283O0 {

    /* renamed from: a */
    public static final C4421s1 f16232a = new C4421s1();

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7419a(InterfaceC5040a interfaceC5040a, C6928a c6928a, C7735n c7735n, C6928a c6928a2, InterfaceC5044e interfaceC5044e, C6928a c6928a3, InterfaceC10521b0 interfaceC10521b0, long j8, long j9, long j10, long j11, float f8, C7388o c7388o, C5155q c5155q, int i8, int i9) {
        int i10;
        C6928a c6928a4;
        int i11;
        C6928a c6928a5;
        InterfaceC10521b0 interfaceC10521b02;
        int i12;
        long j12;
        int i13;
        C7735n c7735n2;
        InterfaceC10521b0 interfaceC10521b03;
        int i14;
        long j13;
        long j14;
        C7388o c7388o2;
        long j15;
        float f9;
        C6928a c6928a6;
        long j16;
        C6928a c6928a7;
        C7388o c7388o3;
        C7735n c7735n3;
        float f10;
        long j17;
        long j18;
        long j19;
        long j20;
        C5154p0 m8541v;
        int i15;
        c5155q.m8509a0(-2081346864);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        int i16 = i10 | 384;
        int i17 = i9 & 8;
        if (i17 != 0) {
            i16 = i10 | 3456;
        } else if ((i8 & 3072) == 0) {
            c6928a4 = c6928a2;
            i16 |= c5155q.m8524i(c6928a4) ? 2048 : 1024;
            int i18 = i16 | 24576;
            if ((196608 & i8) == 0) {
                i18 |= c5155q.m8524i(interfaceC5044e) ? 131072 : 65536;
            }
            i11 = i9 & 64;
            if (i11 == 0) {
                i18 |= 1572864;
                c6928a5 = c6928a3;
            } else {
                c6928a5 = c6928a3;
                if ((i8 & 1572864) == 0) {
                    i18 |= c5155q.m8524i(c6928a5) ? 1048576 : 524288;
                }
            }
            if ((i8 & 12582912) != 0) {
                if ((i9 & 128) == 0) {
                    interfaceC10521b02 = interfaceC10521b0;
                    if (c5155q.m8520g(interfaceC10521b02)) {
                        i15 = 8388608;
                        i18 |= i15;
                    }
                } else {
                    interfaceC10521b02 = interfaceC10521b0;
                }
                i15 = 4194304;
                i18 |= i15;
            } else {
                interfaceC10521b02 = interfaceC10521b0;
            }
            if ((i8 & 100663296) != 0) {
                j12 = j8;
                i12 = i18 | (((i9 & 256) == 0 && c5155q.m8518f(j12)) ? 67108864 : 33554432);
            } else {
                i12 = i18;
                j12 = j8;
            }
            if ((i8 & 805306368) == 0) {
                i12 |= 268435456;
            }
            i13 = (((i9 & 1024) == 0 || !c5155q.m8518f(j10)) ? 2 : 4) | (((i9 & 2048) == 0 || !c5155q.m8518f(j11)) ? 16 : 32) | 3456;
            if ((i12 & 306783379) != 306783378 && (i13 & 1171) == 1170 && c5155q.m8487E()) {
                c5155q.m8500S();
                c7735n3 = c7735n;
                j17 = j11;
                f10 = f8;
                c7388o3 = c7388o;
                c6928a7 = c6928a4;
                j20 = j12;
                j19 = j9;
                j18 = j10;
            } else {
                c5155q.m8502U();
                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                    c7735n2 = C7735n.f31624m;
                    if (i17 != 0) {
                        c6928a4 = null;
                    }
                    C6928a c6928a8 = i11 == 0 ? c6928a5 : null;
                    if ((i9 & 128) == 0) {
                        float f11 = AbstractC4329a.f16471a;
                        interfaceC10521b03 = AbstractC4447x2.m7516a(AbstractC4824e.f19251a, c5155q);
                        i12 &= -29360129;
                    } else {
                        interfaceC10521b03 = interfaceC10521b02;
                    }
                    if ((i9 & 256) != 0) {
                        float f12 = AbstractC4329a.f16471a;
                        int i19 = AbstractC4824e.f19251a;
                        j12 = AbstractC4380k0.m7493d(38, c5155q);
                        i12 &= -234881025;
                    }
                    float f13 = AbstractC4329a.f16471a;
                    long m7493d = AbstractC4380k0.m7493d(AbstractC4824e.f19256f, c5155q);
                    i14 = i12 & (-1879048193);
                    if ((i9 & 1024) == 0) {
                        j13 = AbstractC4380k0.m7493d(AbstractC4824e.f19252b, c5155q);
                        i13 &= -15;
                    } else {
                        j13 = j10;
                    }
                    if ((i9 & 2048) == 0) {
                        j14 = AbstractC4380k0.m7493d(AbstractC4824e.f19254d, c5155q);
                        i13 &= -113;
                    } else {
                        j14 = j11;
                    }
                    float f14 = AbstractC4329a.f16471a;
                    c7388o2 = new C7388o(7);
                    j15 = m7493d;
                    f9 = f14;
                    c6928a6 = c6928a8;
                    j16 = j14;
                } else {
                    c5155q.m8500S();
                    if ((i9 & 128) != 0) {
                        i12 &= -29360129;
                    }
                    if ((i9 & 256) != 0) {
                        i12 &= -234881025;
                    }
                    int i20 = i12 & (-1879048193);
                    if ((i9 & 1024) != 0) {
                        i13 &= -15;
                    }
                    if ((i9 & 2048) != 0) {
                        i13 &= -113;
                    }
                    j15 = j9;
                    j13 = j10;
                    j16 = j11;
                    f9 = f8;
                    c7388o2 = c7388o;
                    i14 = i20;
                    c6928a6 = c6928a5;
                    interfaceC10521b03 = interfaceC10521b02;
                    c7735n2 = c7735n;
                }
                c5155q.m8537r();
                C7735n c7735n4 = c7735n2;
                C6928a c6928a9 = c6928a4;
                long j21 = j12;
                long j22 = j13;
                AbstractC4369i.m7484c(interfaceC5040a, c6928a, c7735n4, c6928a9, interfaceC5044e, c6928a6, interfaceC10521b03, j21, j15, j22, j16, f9, c7388o2, c5155q, i14 & 2147483646, i13 & 8190);
                c6928a7 = c6928a9;
                c7388o3 = c7388o2;
                c7735n3 = c7735n4;
                f10 = f9;
                j17 = j16;
                j18 = j22;
                j19 = j15;
                j20 = j21;
                interfaceC10521b02 = interfaceC10521b03;
                c6928a5 = c6928a6;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C4359g(interfaceC5040a, c6928a, c7735n3, c6928a7, interfaceC5044e, c6928a5, interfaceC10521b02, j20, j19, j18, j17, f10, c7388o3, i8, i9, 1);
                return;
            }
            return;
        }
        c6928a4 = c6928a2;
        int i182 = i16 | 24576;
        if ((196608 & i8) == 0) {
        }
        i11 = i9 & 64;
        if (i11 == 0) {
        }
        if ((i8 & 12582912) != 0) {
        }
        if ((i8 & 100663296) != 0) {
        }
        if ((i8 & 805306368) == 0) {
        }
        i13 = (((i9 & 1024) == 0 || !c5155q.m8518f(j10)) ? 2 : 4) | (((i9 & 2048) == 0 || !c5155q.m8518f(j11)) ? 16 : 32) | 3456;
        if ((i12 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        c7735n2 = C7735n.f31624m;
        if (i17 != 0) {
        }
        if (i11 == 0) {
        }
        if ((i9 & 128) == 0) {
        }
        if ((i9 & 256) != 0) {
        }
        float f132 = AbstractC4329a.f16471a;
        long m7493d2 = AbstractC4380k0.m7493d(AbstractC4824e.f19256f, c5155q);
        i14 = i12 & (-1879048193);
        if ((i9 & 1024) == 0) {
        }
        if ((i9 & 2048) == 0) {
        }
        float f142 = AbstractC4329a.f16471a;
        c7388o2 = new C7388o(7);
        j15 = m7493d2;
        f9 = f142;
        c6928a6 = c6928a8;
        j16 = j14;
        c5155q.m8537r();
        C7735n c7735n42 = c7735n2;
        C6928a c6928a92 = c6928a4;
        long j212 = j12;
        long j222 = j13;
        AbstractC4369i.m7484c(interfaceC5040a, c6928a, c7735n42, c6928a92, interfaceC5044e, c6928a6, interfaceC10521b03, j212, j15, j222, j16, f9, c7388o2, c5155q, i14 & 2147483646, i13 & 8190);
        c6928a7 = c6928a92;
        c7388o3 = c7388o2;
        c7735n3 = c7735n42;
        f10 = f9;
        j17 = j16;
        j18 = j222;
        j19 = j15;
        j20 = j212;
        interfaceC10521b02 = interfaceC10521b03;
        c6928a5 = c6928a6;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0038  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7420b(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, C4278N c4278n, C4282O c4282o, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        InterfaceC10521b0 interfaceC10521b02;
        int i10;
        C4278N c4278n2;
        int i11;
        int i12;
        int i13;
        C4282O c4282o2;
        C5112U c5112u;
        Object m8497O;
        C6928a c6928a2;
        InterfaceC10521b0 interfaceC10521b03;
        C4278N c4278n3;
        C4282O c4282o3;
        C5154p0 m8541v;
        c5155q.m8509a0(1179621553);
        int i14 = i8 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2);
        if ((i9 & 2) == 0) {
            interfaceC10521b02 = interfaceC10521b0;
            if (c5155q.m8520g(interfaceC10521b02)) {
                i10 = 32;
                int i15 = i14 | i10;
                if ((i9 & 4) != 0) {
                    c4278n2 = c4278n;
                    if (c5155q.m8520g(c4278n2)) {
                        i11 = 256;
                        i12 = i15 | i11 | 25600;
                        if ((74899 & i12) == 74898 || !c5155q.m8487E()) {
                            c5155q.m8502U();
                            if ((i8 & 1) != 0 || c5155q.m8485C()) {
                                if ((i9 & 2) != 0) {
                                    interfaceC10521b02 = AbstractC4447x2.m7516a(AbstractC4828i.f19273b, c5155q);
                                    i12 &= -113;
                                }
                                if ((i9 & 4) != 0) {
                                    c4278n2 = m7425g((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a));
                                    i12 &= -897;
                                }
                                i13 = i12 & (-7169);
                                c4282o2 = new C4282O(AbstractC4828i.f19272a, AbstractC4828i.f19280i, AbstractC4828i.f19278g, AbstractC4828i.f19279h, AbstractC4828i.f19277f, AbstractC4828i.f19275d);
                            } else {
                                c5155q.m8500S();
                                if ((i9 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i9 & 4) != 0) {
                                    i12 &= -897;
                                }
                                i13 = i12 & (-7169);
                                c4282o2 = c4282o;
                            }
                            InterfaceC10521b0 interfaceC10521b04 = interfaceC10521b02;
                            int i16 = i13;
                            C4278N c4278n4 = c4278n2;
                            c5155q.m8537r();
                            long j8 = c4278n4.f16206a;
                            c4282o2.getClass();
                            c5155q.m8506Y(-1763481333);
                            c5155q.m8506Y(-734838460);
                            c5112u = C5145l.f20694a;
                            m8497O = c5155q.m8497O();
                            if (m8497O == c5112u) {
                                m8497O = AbstractC5157r.m8564S(new C6450e(c4282o2.f16227a), C5112U.f20651r);
                                c5155q.m8525i0(m8497O);
                            }
                            c5155q.m8536q(false);
                            c5155q.m8536q(false);
                            c6928a2 = c6928a;
                            AbstractC4358f3.m7462a(interfaceC7738q, interfaceC10521b04, j8, c4278n4.f16207b, 0.0f, ((C6450e) ((InterfaceC5122Z) m8497O).getValue()).f25985m, null, AbstractC6929b.m12224b(664103990, new C0206N(c6928a2, 4, (byte) 0), c5155q), c5155q, (i16 & 112) | (i16 & 14) | 12582912 | 1572864, 16);
                            interfaceC10521b03 = interfaceC10521b04;
                            c4278n3 = c4278n4;
                            c4282o3 = c4282o2;
                        } else {
                            c5155q.m8500S();
                            c4282o3 = c4282o;
                            c6928a2 = c6928a;
                            c4278n3 = c4278n2;
                            interfaceC10521b03 = interfaceC10521b02;
                        }
                        m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new C4286P(interfaceC7738q, interfaceC10521b03, c4278n3, c4282o3, c6928a2, i8, i9);
                            return;
                        }
                        return;
                    }
                } else {
                    c4278n2 = c4278n;
                }
                i11 = 128;
                i12 = i15 | i11 | 25600;
                if ((74899 & i12) == 74898) {
                }
                c5155q.m8502U();
                if ((i8 & 1) != 0) {
                }
                if ((i9 & 2) != 0) {
                }
                if ((i9 & 4) != 0) {
                }
                i13 = i12 & (-7169);
                c4282o2 = new C4282O(AbstractC4828i.f19272a, AbstractC4828i.f19280i, AbstractC4828i.f19278g, AbstractC4828i.f19279h, AbstractC4828i.f19277f, AbstractC4828i.f19275d);
                InterfaceC10521b0 interfaceC10521b042 = interfaceC10521b02;
                int i162 = i13;
                C4278N c4278n42 = c4278n2;
                c5155q.m8537r();
                long j82 = c4278n42.f16206a;
                c4282o2.getClass();
                c5155q.m8506Y(-1763481333);
                c5155q.m8506Y(-734838460);
                c5112u = C5145l.f20694a;
                m8497O = c5155q.m8497O();
                if (m8497O == c5112u) {
                }
                c5155q.m8536q(false);
                c5155q.m8536q(false);
                c6928a2 = c6928a;
                AbstractC4358f3.m7462a(interfaceC7738q, interfaceC10521b042, j82, c4278n42.f16207b, 0.0f, ((C6450e) ((InterfaceC5122Z) m8497O).getValue()).f25985m, null, AbstractC6929b.m12224b(664103990, new C0206N(c6928a2, 4, (byte) 0), c5155q), c5155q, (i162 & 112) | (i162 & 14) | 12582912 | 1572864, 16);
                interfaceC10521b03 = interfaceC10521b042;
                c4278n3 = c4278n42;
                c4282o3 = c4282o2;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
        } else {
            interfaceC10521b02 = interfaceC10521b0;
        }
        i10 = 16;
        int i152 = i14 | i10;
        if ((i9 & 4) != 0) {
        }
        i11 = 128;
        i12 = i152 | i11 | 25600;
        if ((74899 & i12) == 74898) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if ((i9 & 2) != 0) {
        }
        if ((i9 & 4) != 0) {
        }
        i13 = i12 & (-7169);
        c4282o2 = new C4282O(AbstractC4828i.f19272a, AbstractC4828i.f19280i, AbstractC4828i.f19278g, AbstractC4828i.f19279h, AbstractC4828i.f19277f, AbstractC4828i.f19275d);
        InterfaceC10521b0 interfaceC10521b0422 = interfaceC10521b02;
        int i1622 = i13;
        C4278N c4278n422 = c4278n2;
        c5155q.m8537r();
        long j822 = c4278n422.f16206a;
        c4282o2.getClass();
        c5155q.m8506Y(-1763481333);
        c5155q.m8506Y(-734838460);
        c5112u = C5145l.f20694a;
        m8497O = c5155q.m8497O();
        if (m8497O == c5112u) {
        }
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        c6928a2 = c6928a;
        AbstractC4358f3.m7462a(interfaceC7738q, interfaceC10521b0422, j822, c4278n422.f16207b, 0.0f, ((C6450e) ((InterfaceC5122Z) m8497O).getValue()).f25985m, null, AbstractC6929b.m12224b(664103990, new C0206N(c6928a2, 4, (byte) 0), c5155q), c5155q, (i1622 & 112) | (i1622 & 14) | 12582912 | 1572864, 16);
        interfaceC10521b03 = interfaceC10521b0422;
        c4278n3 = c4278n422;
        c4282o3 = c4282o2;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: c */
    public static final void m7421c(C7735n c7735n, float f8, long j8, C5155q c5155q, int i8, int i9) {
        C7735n c7735n2;
        float f9;
        C7735n c7735n3;
        float f10;
        boolean z8 = true;
        c5155q.m8509a0(75144485);
        long j9 = j8;
        int i10 = i8 | 54 | (((i9 & 4) == 0 && c5155q.m8518f(j9)) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n3 = c7735n;
            f10 = f8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                c7735n2 = C7735n.f31624m;
                f9 = AbstractC4445x0.f17173a;
                if ((i9 & 4) != 0) {
                    float f11 = AbstractC4825f.f19257a;
                    j9 = AbstractC4380k0.m7493d(25, c5155q);
                    i10 &= -897;
                }
            } else {
                c5155q.m8500S();
                if ((i9 & 4) != 0) {
                    i10 &= -897;
                }
                c7735n2 = c7735n;
                f9 = f8;
            }
            c5155q.m8537r();
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n2, 1.0f), f9);
            if ((((i10 & 896) ^ 384) <= 256 || !c5155q.m8518f(j9)) && (i10 & 384) != 256) {
                z8 = false;
            }
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C4450y0(f9, j9);
                c5155q.m8525i0(m8497O);
            }
            AbstractC8970b.m15016a(0, (InterfaceC5042c) m8497O, c5155q, m10216g);
            c7735n3 = c7735n2;
            f10 = f9;
        }
        long j10 = j9;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4455z0(c7735n3, f10, j10, i8, i9);
        }
    }

    /* renamed from: d */
    public static final void m7422d(InterfaceC5040a interfaceC5040a, C4421s1 c4421s1, C11363c c11363c, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C4421s1 c4421s12;
        C5112U c5112u;
        EnumC6458m enumC6458m;
        C5155q c5155q2;
        Object obj;
        C5155q c5155q3;
        c5155q.m8509a0(1254951810);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            c4421s12 = c4421s1;
            i9 |= c5155q.m8520g(c4421s12) ? 32 : 16;
        } else {
            c4421s12 = c4421s1;
        }
        if ((i8 & 384) == 0) {
            i9 |= (i8 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 ? c5155q.m8520g(c11363c) : c5155q.m8524i(c11363c) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        int i10 = i9;
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q3 = c5155q;
        } else {
            View view = (View) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24552f);
            InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
            EnumC6458m enumC6458m2 = (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l);
            C5151o m8570Y = AbstractC5157r.m8570Y(c5155q);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(c6928a, c5155q);
            UUID uuid = (UUID) AbstractC3489c.m6472m0(new Object[0], null, C4426t1.f17069n, c5155q, 3072, 6);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8497O == c5112u2) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            boolean z8 = (((Configuration) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a)).uiMode & 48) == 32;
            boolean m8520g = c5155q.m8520g(view) | c5155q.m8520g(interfaceC6447b);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u2) {
                C5155q c5155q4 = c5155q;
                c5112u = c5112u2;
                enumC6458m = enumC6458m2;
                DialogC4326Z0 dialogC4326Z0 = new DialogC4326Z0(interfaceC5040a, c4421s12, view, enumC6458m, interfaceC6447b, uuid, c11363c, c10207e, z8);
                C6928a c6928a2 = new C6928a(new C4384l(1, m8571Z), true, -1560960657);
                C4314W0 c4314w0 = dialogC4326Z0.f16458s;
                c4314w0.setParentCompositionContext(m8570Y);
                c4314w0.f16384z.setValue(c6928a2);
                c4314w0.f16378B = true;
                c4314w0.m3501d();
                c5155q4.m8525i0(dialogC4326Z0);
                obj = dialogC4326Z0;
                c5155q2 = c5155q4;
            } else {
                obj = m8497O2;
                c5155q2 = c5155q;
                c5112u = c5112u2;
                enumC6458m = enumC6458m2;
            }
            DialogC4326Z0 dialogC4326Z02 = (DialogC4326Z0) obj;
            boolean m8524i = c5155q2.m8524i(dialogC4326Z02);
            Object m8497O3 = c5155q2.m8497O();
            if (m8524i || m8497O3 == c5112u) {
                m8497O3 = new C4322Y0(dialogC4326Z02, 1);
                c5155q2.m8525i0(m8497O3);
            }
            AbstractC5157r.m8576c(dialogC4326Z02, (InterfaceC5042c) m8497O3, c5155q2);
            boolean m8524i2 = c5155q2.m8524i(dialogC4326Z02) | ((i10 & 14) == 4) | ((i10 & 112) == 32) | c5155q2.m8520g(enumC6458m);
            Object m8497O4 = c5155q2.m8497O();
            if (m8524i2 || m8497O4 == c5112u) {
                m8497O4 = new C1814K(dialogC4326Z02, interfaceC5040a, c4421s1, enumC6458m, 2);
                c5155q2.m8525i0(m8497O4);
            }
            AbstractC5157r.m8591k((InterfaceC5040a) m8497O4, c5155q2);
            c5155q3 = c5155q2;
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4364h(interfaceC5040a, c4421s1, c11363c, c6928a, i8, 1);
        }
    }

    /* renamed from: e */
    public static C4363g3 m7423e(long j8, long j9, long j10, long j11, long j12, C5155q c5155q) {
        long j13 = C10548x.f44720h;
        float f8 = AbstractC4843x.f19412a;
        long m7493d = AbstractC4380k0.m7493d(11, c5155q);
        long m7493d2 = AbstractC4380k0.m7493d(39, c5155q);
        long m17061c = C10548x.m17061c(1.0f, AbstractC4380k0.m7493d(35, c5155q));
        C5115V0 c5115v0 = AbstractC4380k0.f16860a;
        return new C4363g3(j8, j9, j13, m7493d, j10, j11, j12, m7493d2, AbstractC10513V.m16905o(m17061c, ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), AbstractC10513V.m16905o(C10548x.m17061c(0.12f, AbstractC4380k0.m7493d(18, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), j13, AbstractC10513V.m16905o(C10548x.m17061c(0.38f, AbstractC4380k0.m7493d(18, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), AbstractC10513V.m16905o(C10548x.m17061c(0.38f, AbstractC4380k0.m7493d(18, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), AbstractC10513V.m16905o(C10548x.m17061c(0.12f, AbstractC4380k0.m7493d(39, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), AbstractC10513V.m16905o(C10548x.m17061c(0.12f, AbstractC4380k0.m7493d(18, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p), AbstractC10513V.m16905o(C10548x.m17061c(0.38f, AbstractC4380k0.m7493d(39, c5155q)), ((C4370i0) c5155q.m8530l(c5115v0)).f16783p));
    }

    /* renamed from: f */
    public static long m7424f(C5155q c5155q) {
        float f8 = AbstractC4821b.f19189a;
        return AbstractC4380k0.m7493d(2, c5155q);
    }

    /* renamed from: g */
    public static C4278N m7425g(C4370i0 c4370i0) {
        C4278N c4278n = c4370i0.f16759O;
        if (c4278n != null) {
            return c4278n;
        }
        float f8 = AbstractC4828i.f19272a;
        C4278N c4278n2 = new C4278N(AbstractC4380k0.m7492c(c4370i0, 39), AbstractC4380k0.m7490a(c4370i0, AbstractC4380k0.m7492c(c4370i0, 39)), AbstractC10513V.m16905o(C10548x.m17061c(AbstractC4828i.f19276e, AbstractC4380k0.m7492c(c4370i0, AbstractC4828i.f19274c)), AbstractC4380k0.m7492c(c4370i0, 39)), C10548x.m17061c(0.38f, AbstractC4380k0.m7490a(c4370i0, AbstractC4380k0.m7492c(c4370i0, 39))));
        c4370i0.f16759O = c4278n2;
        return c4278n2;
    }

    /* renamed from: h */
    public static C4431u1 m7426h(C4370i0 c4370i0) {
        C4431u1 c4431u1 = c4370i0.f16765U;
        if (c4431u1 != null) {
            return c4431u1;
        }
        float f8 = AbstractC4834o.f19325a;
        long m7492c = AbstractC4380k0.m7492c(c4370i0, 15);
        long m7492c2 = AbstractC4380k0.m7492c(c4370i0, 18);
        long m7492c3 = AbstractC4380k0.m7492c(c4370i0, 32);
        int i8 = AbstractC4834o.f19330f;
        long m7492c4 = AbstractC4380k0.m7492c(c4370i0, i8);
        int i9 = AbstractC4834o.f19331g;
        C4431u1 c4431u12 = new C4431u1(m7492c, m7492c2, m7492c3, m7492c4, AbstractC4380k0.m7492c(c4370i0, i9), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, i8)), C10548x.m17061c(0.38f, AbstractC4380k0.m7492c(c4370i0, i9)));
        c4370i0.f16765U = c4431u12;
        return c4431u12;
    }
}
