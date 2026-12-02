package p141Q4;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Set;
import p003A2.RunnableC0045N;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1130L;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p091K4.C2294V9;
import p109M4.C3057n0;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;

/* renamed from: Q4.N */
/* loaded from: classes3.dex */
public abstract class AbstractC3673N {

    /* renamed from: a */
    public static final Set f13348a = AbstractC1130L.m2244W(23, 66, 160, 96, 109);

    /* JADX WARN: Code restructure failed: missing block: B:146:0x055e, code lost:
    
        if (r10 == r2) goto L299;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x04b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0599  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x053c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03be  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m6832a(final String str, final InterfaceC5042c interfaceC5042c, final String str2, InterfaceC7738q interfaceC7738q, EnumC3674O enumC3674O, int i8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3, InterfaceC5040a interfaceC5040a4, C3699w c3699w, boolean z8, boolean z9, Object obj, float f8, C1522f c1522f, C5155q c5155q, final int i9, final int i10, final int i11) {
        int i12;
        InterfaceC7738q interfaceC7738q2;
        int i13;
        int i14;
        int i15;
        int i16;
        InterfaceC5040a interfaceC5040a5;
        int i17;
        InterfaceC5040a interfaceC5040a6;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        InterfaceC5040a interfaceC5040a7;
        boolean z10;
        boolean z11;
        Object obj2;
        InterfaceC5040a interfaceC5040a8;
        EnumC3674O enumC3674O2;
        C3699w c3699w2;
        float f9;
        InterfaceC7738q interfaceC7738q3;
        InterfaceC5040a interfaceC5040a9;
        C1522f c1522f2;
        InterfaceC5122Z m8571Z;
        int i33;
        EnumC3674O enumC3674O3;
        int m16884E;
        int m16884E2;
        Object m8497O;
        C5112U c5112u;
        int i34;
        Object m507h;
        InterfaceC5122Z interfaceC5122Z;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        boolean m8520g;
        Object m8497O2;
        int i41;
        int i42;
        int i43;
        final int i44;
        C5112U c5112u2;
        int i45;
        final InterfaceC5122Z interfaceC5122Z2;
        int i46;
        Object obj3;
        final int i47;
        final InterfaceC5122Z interfaceC5122Z3;
        C5155q c5155q2;
        float f10;
        final EnumC3674O enumC3674O4;
        final int i48;
        final boolean z12;
        C3699w c3699w3;
        boolean m8516e;
        C5112U c5112u3;
        Object obj4;
        final Object obj5;
        final boolean z13;
        final float f11;
        final boolean z14;
        final C3699w c3699w4;
        final InterfaceC7738q interfaceC7738q4;
        final InterfaceC5040a interfaceC5040a10;
        final InterfaceC5040a interfaceC5040a11;
        final InterfaceC5040a interfaceC5040a12;
        final InterfaceC5040a interfaceC5040a13;
        final C1522f c1522f3;
        C5154p0 m8541v;
        AbstractC5444k.m9028h(str, "value");
        AbstractC5444k.m9028h(interfaceC5042c, "onValueChange");
        AbstractC5444k.m9028h(str2, "hint");
        c5155q.m8509a0(1648335358);
        if ((i9 & 6) == 0) {
            i12 = (c5155q.m8520g(str) ? 4 : 2) | i9;
        } else {
            i12 = i9;
        }
        if ((i9 & 48) == 0) {
            i12 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i12 |= c5155q.m8520g(str2) ? 256 : 128;
        }
        int i49 = i11 & 8;
        if (i49 != 0) {
            i12 |= 3072;
        } else if ((i9 & 3072) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i12 |= c5155q.m8520g(interfaceC7738q2) ? 2048 : 1024;
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else if ((i9 & 24576) == 0) {
                i12 |= c5155q.m8516e(enumC3674O == null ? -1 : enumC3674O.ordinal()) ? 16384 : 8192;
            }
            i14 = i11 & 32;
            int i50 = 65536;
            if (i14 == 0) {
                i12 |= 196608;
                i15 = i8;
            } else {
                i15 = i8;
                if ((i9 & 196608) == 0) {
                    i12 |= c5155q.m8516e(i15) ? 131072 : 65536;
                }
            }
            i16 = i11 & 64;
            if (i16 == 0) {
                i12 |= 1572864;
                interfaceC5040a5 = interfaceC5040a;
            } else {
                interfaceC5040a5 = interfaceC5040a;
                if ((i9 & 1572864) == 0) {
                    i12 |= c5155q.m8524i(interfaceC5040a5) ? 1048576 : 524288;
                }
            }
            i17 = i11 & 128;
            if (i17 == 0) {
                i12 |= 12582912;
                interfaceC5040a6 = interfaceC5040a2;
            } else {
                interfaceC5040a6 = interfaceC5040a2;
                if ((i9 & 12582912) == 0) {
                    i12 |= c5155q.m8524i(interfaceC5040a6) ? 8388608 : 4194304;
                }
            }
            i18 = i11 & 256;
            if (i18 == 0) {
                i12 |= 100663296;
            } else if ((i9 & 100663296) == 0) {
                i12 |= c5155q.m8524i(interfaceC5040a3) ? 67108864 : 33554432;
            }
            i19 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i19 == 0) {
                i12 |= 805306368;
            } else if ((i9 & 805306368) == 0) {
                i20 = i19;
                i12 |= c5155q.m8524i(interfaceC5040a4) ? 536870912 : 268435456;
                i21 = i11 & 1024;
                if (i21 != 0) {
                    i23 = i10 | 6;
                    i22 = i21;
                } else if ((i10 & 6) == 0) {
                    i22 = i21;
                    i23 = i10 | (c5155q.m8520g(c3699w) ? 4 : 2);
                } else {
                    i22 = i21;
                    i23 = i10;
                }
                i24 = i11 & 2048;
                if (i24 != 0) {
                    i23 |= 48;
                    i25 = i24;
                } else if ((i10 & 48) == 0) {
                    i25 = i24;
                    i23 |= c5155q.m8522h(z8) ? 32 : 16;
                } else {
                    i25 = i24;
                }
                int i51 = i23;
                i26 = i11 & 4096;
                if (i26 != 0) {
                    i27 = i51 | 384;
                } else {
                    int i52 = i51;
                    if ((i10 & 384) == 0) {
                        i52 |= c5155q.m8522h(z9) ? 256 : 128;
                    }
                    i27 = i52;
                }
                i28 = i11 & 8192;
                if (i28 != 0) {
                    i29 = i27 | 3072;
                } else {
                    int i53 = i27;
                    if ((i10 & 3072) == 0) {
                        i29 = i53 | (c5155q.m8524i(obj) ? 2048 : 1024);
                    } else {
                        i29 = i53;
                    }
                }
                i30 = i11 & 16384;
                if (i30 != 0) {
                    i31 = i29 | 24576;
                } else {
                    int i54 = i29;
                    if ((i10 & 24576) == 0) {
                        i31 = i54 | (c5155q.m8514d(f8) ? 16384 : 8192);
                    } else {
                        i31 = i54;
                    }
                }
                if ((i10 & 196608) == 0) {
                    if ((i11 & 32768) == 0 && c5155q.m8520g(c1522f)) {
                        i50 = 131072;
                    }
                    i31 |= i50;
                }
                if ((i12 & 306783379) != 306783378 && (i31 & 74899) == 74898 && c5155q.m8487E()) {
                    c5155q.m8500S();
                    enumC3674O4 = enumC3674O;
                    interfaceC5040a11 = interfaceC5040a3;
                    z13 = z8;
                    z14 = z9;
                    f11 = f8;
                    c1522f3 = c1522f;
                    interfaceC5040a12 = interfaceC5040a6;
                    interfaceC5040a10 = interfaceC5040a5;
                    interfaceC7738q4 = interfaceC7738q2;
                    i47 = i15;
                    interfaceC5040a13 = interfaceC5040a4;
                    c3699w4 = c3699w;
                    obj5 = obj;
                } else {
                    c5155q.m8502U();
                    if ((i9 & 1) != 0 || c5155q.m8485C()) {
                        InterfaceC7738q interfaceC7738q5 = i49 != 0 ? C7735n.f31624m : interfaceC7738q2;
                        EnumC3674O enumC3674O5 = i13 != 0 ? EnumC3674O.f13349m : enumC3674O;
                        i32 = i14 != 0 ? 6 : i15;
                        if (i16 != 0) {
                            c5155q.m8506Y(1849434622);
                            Object m8497O3 = c5155q.m8497O();
                            if (m8497O3 == C5145l.f20694a) {
                                m8497O3 = new C2294V9(23);
                                c5155q.m8525i0(m8497O3);
                            }
                            interfaceC5040a5 = (InterfaceC5040a) m8497O3;
                            c5155q.m8536q(false);
                        }
                        if (i17 != 0) {
                            interfaceC5040a6 = null;
                        }
                        interfaceC5040a7 = i18 != 0 ? null : interfaceC5040a3;
                        InterfaceC5040a interfaceC5040a14 = i20 != 0 ? null : interfaceC5040a4;
                        C3699w c3699w5 = i22 != 0 ? null : c3699w;
                        z10 = i25 != 0 ? true : z8;
                        z11 = i26 != 0 ? false : z9;
                        obj2 = i28 != 0 ? null : obj;
                        float f12 = i30 != 0 ? 56 : f8;
                        if ((i11 & 32768) != 0) {
                            i31 &= -458753;
                            enumC3674O2 = enumC3674O5;
                            f9 = f12;
                            interfaceC7738q3 = interfaceC7738q5;
                            interfaceC5040a9 = interfaceC5040a14;
                            c1522f2 = AbstractC1523g.m3266b(10);
                            interfaceC5040a8 = interfaceC5040a5;
                            c3699w2 = c3699w5;
                        } else {
                            interfaceC5040a8 = interfaceC5040a5;
                            enumC3674O2 = enumC3674O5;
                            c3699w2 = c3699w5;
                            f9 = f12;
                            interfaceC7738q3 = interfaceC7738q5;
                            interfaceC5040a9 = interfaceC5040a14;
                            c1522f2 = c1522f;
                        }
                    } else {
                        c5155q.m8500S();
                        if ((i11 & 32768) != 0) {
                            i31 &= -458753;
                        }
                        enumC3674O2 = enumC3674O;
                        interfaceC5040a7 = interfaceC5040a3;
                        interfaceC5040a9 = interfaceC5040a4;
                        z10 = z8;
                        z11 = z9;
                        obj2 = obj;
                        c1522f2 = c1522f;
                        interfaceC5040a8 = interfaceC5040a5;
                        interfaceC7738q3 = interfaceC7738q2;
                        i32 = i15;
                        c3699w2 = c3699w;
                        f9 = f8;
                    }
                    c5155q.m8537r();
                    m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
                    final InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5040a8, c5155q);
                    InterfaceC5040a interfaceC5040a15 = interfaceC5040a8;
                    final InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(interfaceC5040a6, c5155q);
                    i33 = i32;
                    final InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z(interfaceC5040a7, c5155q);
                    final InterfaceC5122Z m8571Z5 = AbstractC5157r.m8571Z(interfaceC5040a9, c5155q);
                    enumC3674O3 = enumC3674O2;
                    C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                    InterfaceC5040a interfaceC5040a16 = interfaceC5040a6;
                    InterfaceC5040a interfaceC5040a17 = interfaceC5040a7;
                    m16884E = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v0)).f16784q);
                    InterfaceC5040a interfaceC5040a18 = interfaceC5040a9;
                    m16884E2 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v0)).f16786s);
                    int m16884E3 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v0)).f16783p);
                    int m16884E4 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v0)).f16745A);
                    int m16884E5 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v0)).f16768a);
                    c5155q.m8506Y(1849434622);
                    m8497O = c5155q.m8497O();
                    c5112u = C5145l.f20694a;
                    if (m8497O == c5112u) {
                        i34 = m16884E4;
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q.m8525i0(m8497O);
                    } else {
                        i34 = m16884E4;
                    }
                    final InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O;
                    m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                    if (m507h == c5112u) {
                        m507h = AbstractC5157r.m8564S(null, C5112U.f20651r);
                        c5155q.m8525i0(m507h);
                    }
                    interfaceC5122Z = (InterfaceC5122Z) m507h;
                    c5155q.m8536q(false);
                    InterfaceC7738q interfaceC7738q6 = interfaceC7738q3;
                    InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q3, 1.0f), f9, 0.0f, 2), c1522f2), AbstractC10513V.m16893c(m16884E3), AbstractC10513V.f44630a), ((Boolean) interfaceC5122Z4.getValue()).booleanValue() ? 2 : 1, AbstractC10513V.m16893c(((Boolean) interfaceC5122Z4.getValue()).booleanValue() ? m16884E5 : i34), c1522f2);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    i35 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n = c5155q.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m16044K);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q.m8513c0();
                    C1522f c1522f4 = c1522f2;
                    if (c5155q.f20739O) {
                        c5155q.m8532m(c1388j);
                    } else {
                        c5155q.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i35))) {
                        AbstractC10303E.m16437A(i35, c5155q, i35, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                    InterfaceC7738q m11596c = AbstractC6567a.m11596c(AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), f9, 0.0f, 2), c3699w2);
                    c5155q.m8506Y(-1224400529);
                    i36 = i12 & 14;
                    i37 = i12 & 896;
                    i38 = 57344 & i12;
                    i39 = i12 & 458752;
                    i40 = i31 & 112;
                    m8520g = c5155q.m8520g(m8571Z) | (i36 == 4) | (i37 == 256) | c5155q.m8516e(m16884E) | c5155q.m8516e(m16884E2) | (i38 == 16384) | (i39 == 131072) | (i40 == 32) | c5155q.m8520g(m8571Z3) | c5155q.m8520g(m8571Z5) | c5155q.m8520g(m8571Z4) | c5155q.m8520g(m8571Z2);
                    m8497O2 = c5155q.m8497O();
                    if (!m8520g || m8497O2 == c5112u) {
                        i41 = i36;
                        i42 = i37;
                        i43 = i39;
                        i44 = m16884E2;
                        c5112u2 = c5112u;
                        i45 = i38;
                        interfaceC5122Z2 = m8571Z;
                        i46 = i40;
                        obj3 = obj2;
                        i47 = i33;
                        interfaceC5122Z3 = interfaceC5122Z;
                        c5155q2 = c5155q;
                        f10 = f9;
                        enumC3674O4 = enumC3674O3;
                        i48 = m16884E;
                        z12 = z10;
                        c3699w3 = c3699w2;
                        m8497O2 = new InterfaceC5042c() { // from class: Q4.D
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj6) {
                                Context context = (Context) obj6;
                                AbstractC5444k.m9028h(context, "context");
                                final C3698v c3698v = new C3698v(context, null);
                                interfaceC5122Z3.setValue(c3698v);
                                C3694r c3694r = new C3694r(c3698v, (InterfaceC5042c) interfaceC5122Z2.getValue());
                                c3698v.addTextChangedListener(c3694r);
                                c3698v.setTag(c3694r);
                                String str3 = str;
                                c3698v.setText(str3);
                                c3698v.setSelection(str3.length());
                                c3698v.setSingleLine(true);
                                c3698v.setHint(str2);
                                c3698v.setTextColor(i48);
                                c3698v.setHintTextColor(i44);
                                c3698v.setTextSize(18.0f);
                                c3698v.setBackground(new ColorDrawable(0));
                                int i55 = (int) (16 * c3698v.getResources().getDisplayMetrics().density);
                                c3698v.setPadding(i55, 0, i55, 0);
                                c3698v.setInputType(AbstractC3673N.m6834c(enumC3674O4));
                                final int i56 = i47;
                                c3698v.setImeOptions(i56);
                                boolean z15 = z12;
                                c3698v.setFocusable(z15);
                                c3698v.setFocusableInTouchMode(z15);
                                c3698v.setShowSoftInputOnFocus(false);
                                c3698v.setImportantForAccessibility(1);
                                c3698v.setLongClickable(false);
                                ActionModeCallbackC3672M actionModeCallbackC3672M = new ActionModeCallbackC3672M();
                                c3698v.setCustomSelectionActionModeCallback(actionModeCallbackC3672M);
                                int i57 = Build.VERSION.SDK_INT;
                                if (i57 >= 23) {
                                    c3698v.setCustomInsertionActionModeCallback(actionModeCallbackC3672M);
                                }
                                if (i57 >= 26) {
                                    c3698v.setTextClassifier(TextClassifier.NO_OP);
                                }
                                final InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z4;
                                c3698v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Q4.G
                                    @Override // android.view.View.OnFocusChangeListener
                                    public final void onFocusChange(View view, boolean z16) {
                                        interfaceC5122Z5.setValue(Boolean.valueOf(z16));
                                        if (z16) {
                                            return;
                                        }
                                        C3698v c3698v2 = C3698v.this;
                                        c3698v2.f13421u = false;
                                        c3698v2.setShowSoftInputOnFocus(false);
                                        RunnableC0045N runnableC0045N = c3698v2.f13420t;
                                        if (runnableC0045N != null) {
                                            c3698v2.removeCallbacks(runnableC0045N);
                                        }
                                        c3698v2.f13420t = null;
                                    }
                                });
                                c3698v.setOnClickListener(new ViewOnClickListenerC3667H(0, c3698v));
                                final InterfaceC5122Z interfaceC5122Z6 = m8571Z3;
                                final InterfaceC5122Z interfaceC5122Z7 = m8571Z5;
                                final InterfaceC5122Z interfaceC5122Z8 = m8571Z4;
                                c3698v.setOnKeyListener(new View.OnKeyListener() { // from class: Q4.I
                                    @Override // android.view.View.OnKeyListener
                                    public final boolean onKey(View view, int i58, KeyEvent keyEvent) {
                                        int action = keyEvent.getAction();
                                        C3698v c3698v2 = C3698v.this;
                                        if (action == 0) {
                                            if (AbstractC3673N.f13348a.contains(Integer.valueOf(i58))) {
                                                AbstractC3673N.m6833b(c3698v2);
                                                return true;
                                            }
                                        }
                                        int action2 = keyEvent.getAction();
                                        Object obj7 = C0900B.f3255a;
                                        if (action2 == 0 && i58 == 20) {
                                            InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z6;
                                            if (((InterfaceC5040a) interfaceC5122Z9.getValue()) != null) {
                                                AbstractC3673N.m6835d(c3698v2);
                                                try {
                                                    InterfaceC5040a interfaceC5040a19 = (InterfaceC5040a) interfaceC5122Z9.getValue();
                                                    if (interfaceC5040a19 != null) {
                                                        interfaceC5040a19.mo15a();
                                                    } else {
                                                        obj7 = null;
                                                    }
                                                } catch (Throwable th) {
                                                    obj7 = AbstractC4759u.m7903z(th);
                                                }
                                                Throwable m1988a = C0914m.m1988a(obj7);
                                                if (m1988a != null) {
                                                    C3057n0.f11008a.m5419t("TvNativeTextField Down focus target detached", m1988a);
                                                    AbstractC3673N.m6836e(c3698v2, 130);
                                                }
                                                return true;
                                            }
                                        }
                                        if (keyEvent.getAction() == 0 && i58 == 19) {
                                            InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z7;
                                            if (((InterfaceC5040a) interfaceC5122Z10.getValue()) != null) {
                                                AbstractC3673N.m6835d(c3698v2);
                                                try {
                                                    InterfaceC5040a interfaceC5040a20 = (InterfaceC5040a) interfaceC5122Z10.getValue();
                                                    if (interfaceC5040a20 != null) {
                                                        interfaceC5040a20.mo15a();
                                                    } else {
                                                        obj7 = null;
                                                    }
                                                } catch (Throwable th2) {
                                                    obj7 = AbstractC4759u.m7903z(th2);
                                                }
                                                Throwable m1988a2 = C0914m.m1988a(obj7);
                                                if (m1988a2 != null) {
                                                    C3057n0.f11008a.m5419t("TvNativeTextField Up focus target detached", m1988a2);
                                                    AbstractC3673N.m6836e(c3698v2, 33);
                                                }
                                                return true;
                                            }
                                        }
                                        if (keyEvent.getAction() == 0 && i58 == 22) {
                                            InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z8;
                                            if (((InterfaceC5040a) interfaceC5122Z11.getValue()) != null) {
                                                int selectionStart = c3698v2.getSelectionStart();
                                                Editable text = c3698v2.getText();
                                                if (selectionStart == (text != null ? text.length() : 0)) {
                                                    int selectionEnd = c3698v2.getSelectionEnd();
                                                    Editable text2 = c3698v2.getText();
                                                    if (selectionEnd == (text2 != null ? text2.length() : 0)) {
                                                        AbstractC3673N.m6835d(c3698v2);
                                                        try {
                                                            InterfaceC5040a interfaceC5040a21 = (InterfaceC5040a) interfaceC5122Z11.getValue();
                                                            if (interfaceC5040a21 != null) {
                                                                interfaceC5040a21.mo15a();
                                                            } else {
                                                                obj7 = null;
                                                            }
                                                        } catch (Throwable th3) {
                                                            obj7 = AbstractC4759u.m7903z(th3);
                                                        }
                                                        Throwable m1988a3 = C0914m.m1988a(obj7);
                                                        if (m1988a3 != null) {
                                                            C3057n0.f11008a.m5419t("TvNativeTextField Right focus target detached", m1988a3);
                                                            AbstractC3673N.m6836e(c3698v2, 66);
                                                        }
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                        return false;
                                    }
                                });
                                final InterfaceC5122Z interfaceC5122Z9 = m8571Z2;
                                c3698v.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Q4.J
                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView, int i58, KeyEvent keyEvent) {
                                        boolean z16;
                                        boolean z17 = i58 == i56 || i58 == 6 || i58 == 3 || i58 == 5;
                                        if (keyEvent != null && keyEvent.getAction() == 0) {
                                            if (AbstractC3673N.f13348a.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
                                                z16 = true;
                                                if (z17 && !z16) {
                                                    return false;
                                                }
                                                AbstractC3673N.m6835d(c3698v);
                                                ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                                                return true;
                                            }
                                        }
                                        z16 = false;
                                        if (z17) {
                                        }
                                        AbstractC3673N.m6835d(c3698v);
                                        ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                                        return true;
                                    }
                                });
                                return c3698v;
                            }
                        };
                        c5155q2.m8525i0(m8497O2);
                    } else {
                        enumC3674O4 = enumC3674O3;
                        i41 = i36;
                        i42 = i37;
                        i43 = i39;
                        i48 = m16884E;
                        i44 = m16884E2;
                        c5112u2 = c5112u;
                        i45 = i38;
                        interfaceC5122Z2 = m8571Z;
                        i46 = i40;
                        obj3 = obj2;
                        z12 = z10;
                        i47 = i33;
                        interfaceC5122Z3 = interfaceC5122Z;
                        c5155q2 = c5155q;
                        c3699w3 = c3699w2;
                        f10 = f9;
                    }
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1224400529);
                    m8516e = (i42 == 256) | c5155q2.m8516e(i48) | c5155q2.m8516e(i44) | (i45 == 16384) | (i43 == 131072) | (i46 == 32) | c5155q2.m8520g(interfaceC5122Z2) | (i41 == 4);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8516e) {
                        c5112u3 = c5112u2;
                    } else {
                        c5112u3 = c5112u2;
                    }
                    m8497O4 = new C3664E(str2, i48, i44, enumC3674O4, i47, z12, str, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O4);
                    c5155q2.m8536q(false);
                    AbstractC6102a.m10281b(interfaceC5042c2, m11596c, (InterfaceC5042c) m8497O4, c5155q2, 0, 0);
                    c5155q2.m8536q(true);
                    if (z11) {
                        c5155q2.m8506Y(5004770);
                        Object m8497O5 = c5155q2.m8497O();
                        if (m8497O5 == c5112u3) {
                            m8497O5 = new C3671L(interfaceC5122Z3, null);
                            c5155q2.m8525i0(m8497O5);
                        }
                        c5155q2.m8536q(false);
                        obj4 = obj3;
                        AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q2, obj4);
                    } else {
                        obj4 = obj3;
                    }
                    obj5 = obj4;
                    z13 = z12;
                    f11 = f10;
                    z14 = z11;
                    c3699w4 = c3699w3;
                    interfaceC7738q4 = interfaceC7738q6;
                    interfaceC5040a10 = interfaceC5040a15;
                    interfaceC5040a11 = interfaceC5040a17;
                    interfaceC5040a12 = interfaceC5040a16;
                    interfaceC5040a13 = interfaceC5040a18;
                    c1522f3 = c1522f4;
                }
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new InterfaceC5044e() { // from class: Q4.F
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj6, Object obj7) {
                            ((Integer) obj7).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            int m8587h02 = AbstractC5157r.m8587h0(i10);
                            C1522f c1522f5 = c1522f3;
                            int i55 = i11;
                            AbstractC3673N.m6832a(str, interfaceC5042c, str2, interfaceC7738q4, enumC3674O4, i47, interfaceC5040a10, interfaceC5040a12, interfaceC5040a11, interfaceC5040a13, c3699w4, z13, z14, obj5, f11, c1522f5, (C5155q) obj6, m8587h0, m8587h02, i55);
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            i20 = i19;
            i21 = i11 & 1024;
            if (i21 != 0) {
            }
            i24 = i11 & 2048;
            if (i24 != 0) {
            }
            int i512 = i23;
            i26 = i11 & 4096;
            if (i26 != 0) {
            }
            i28 = i11 & 8192;
            if (i28 != 0) {
            }
            i30 = i11 & 16384;
            if (i30 != 0) {
            }
            if ((i10 & 196608) == 0) {
            }
            if ((i12 & 306783379) != 306783378) {
            }
            c5155q.m8502U();
            if ((i9 & 1) != 0) {
            }
            if (i49 != 0) {
            }
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            if (i18 != 0) {
            }
            if (i20 != 0) {
            }
            if (i22 != 0) {
            }
            if (i25 != 0) {
            }
            if (i26 != 0) {
            }
            if (i28 != 0) {
            }
            if (i30 != 0) {
            }
            if ((i11 & 32768) != 0) {
            }
            c5155q.m8537r();
            m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            final InterfaceC5122Z m8571Z22 = AbstractC5157r.m8571Z(interfaceC5040a8, c5155q);
            InterfaceC5040a interfaceC5040a152 = interfaceC5040a8;
            final InterfaceC5122Z m8571Z32 = AbstractC5157r.m8571Z(interfaceC5040a6, c5155q);
            i33 = i32;
            final InterfaceC5122Z m8571Z42 = AbstractC5157r.m8571Z(interfaceC5040a7, c5155q);
            final InterfaceC5122Z m8571Z52 = AbstractC5157r.m8571Z(interfaceC5040a9, c5155q);
            enumC3674O3 = enumC3674O2;
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            InterfaceC5040a interfaceC5040a162 = interfaceC5040a6;
            InterfaceC5040a interfaceC5040a172 = interfaceC5040a7;
            m16884E = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v02)).f16784q);
            InterfaceC5040a interfaceC5040a182 = interfaceC5040a9;
            m16884E2 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v02)).f16786s);
            int m16884E32 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v02)).f16783p);
            int m16884E42 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v02)).f16745A);
            int m16884E52 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v02)).f16768a);
            c5155q.m8506Y(1849434622);
            m8497O = c5155q.m8497O();
            c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
            }
            final InterfaceC5122Z interfaceC5122Z42 = (InterfaceC5122Z) m8497O;
            m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
            }
            interfaceC5122Z = (InterfaceC5122Z) m507h;
            c5155q.m8536q(false);
            InterfaceC7738q interfaceC7738q62 = interfaceC7738q3;
            InterfaceC7738q m16044K2 = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q3, 1.0f), f9, 0.0f, 2), c1522f2), AbstractC10513V.m16893c(m16884E32), AbstractC10513V.f44630a), ((Boolean) interfaceC5122Z42.getValue()).booleanValue() ? 2 : 1, AbstractC10513V.m16893c(((Boolean) interfaceC5122Z42.getValue()).booleanValue() ? m16884E52 : i34), c1522f2);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
            i35 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m16044K2);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            C1522f c1522f42 = c1522f2;
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e2);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
            C1386i c1386i2 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i35, c5155q, i35, c1386i2);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
            InterfaceC7738q m11596c2 = AbstractC6567a.m11596c(AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), f9, 0.0f, 2), c3699w2);
            c5155q.m8506Y(-1224400529);
            i36 = i12 & 14;
            i37 = i12 & 896;
            i38 = 57344 & i12;
            i39 = i12 & 458752;
            i40 = i31 & 112;
            m8520g = c5155q.m8520g(m8571Z) | (i36 == 4) | (i37 == 256) | c5155q.m8516e(m16884E) | c5155q.m8516e(m16884E2) | (i38 == 16384) | (i39 == 131072) | (i40 == 32) | c5155q.m8520g(m8571Z32) | c5155q.m8520g(m8571Z52) | c5155q.m8520g(m8571Z42) | c5155q.m8520g(m8571Z22);
            m8497O2 = c5155q.m8497O();
            if (m8520g) {
            }
            i41 = i36;
            i42 = i37;
            i43 = i39;
            i44 = m16884E2;
            c5112u2 = c5112u;
            i45 = i38;
            interfaceC5122Z2 = m8571Z;
            i46 = i40;
            obj3 = obj2;
            i47 = i33;
            interfaceC5122Z3 = interfaceC5122Z;
            c5155q2 = c5155q;
            f10 = f9;
            enumC3674O4 = enumC3674O3;
            i48 = m16884E;
            z12 = z10;
            c3699w3 = c3699w2;
            m8497O2 = new InterfaceC5042c() { // from class: Q4.D
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj6) {
                    Context context = (Context) obj6;
                    AbstractC5444k.m9028h(context, "context");
                    final C3698v c3698v = new C3698v(context, null);
                    interfaceC5122Z3.setValue(c3698v);
                    C3694r c3694r = new C3694r(c3698v, (InterfaceC5042c) interfaceC5122Z2.getValue());
                    c3698v.addTextChangedListener(c3694r);
                    c3698v.setTag(c3694r);
                    String str3 = str;
                    c3698v.setText(str3);
                    c3698v.setSelection(str3.length());
                    c3698v.setSingleLine(true);
                    c3698v.setHint(str2);
                    c3698v.setTextColor(i48);
                    c3698v.setHintTextColor(i44);
                    c3698v.setTextSize(18.0f);
                    c3698v.setBackground(new ColorDrawable(0));
                    int i55 = (int) (16 * c3698v.getResources().getDisplayMetrics().density);
                    c3698v.setPadding(i55, 0, i55, 0);
                    c3698v.setInputType(AbstractC3673N.m6834c(enumC3674O4));
                    final int i56 = i47;
                    c3698v.setImeOptions(i56);
                    boolean z15 = z12;
                    c3698v.setFocusable(z15);
                    c3698v.setFocusableInTouchMode(z15);
                    c3698v.setShowSoftInputOnFocus(false);
                    c3698v.setImportantForAccessibility(1);
                    c3698v.setLongClickable(false);
                    ActionModeCallbackC3672M actionModeCallbackC3672M = new ActionModeCallbackC3672M();
                    c3698v.setCustomSelectionActionModeCallback(actionModeCallbackC3672M);
                    int i57 = Build.VERSION.SDK_INT;
                    if (i57 >= 23) {
                        c3698v.setCustomInsertionActionModeCallback(actionModeCallbackC3672M);
                    }
                    if (i57 >= 26) {
                        c3698v.setTextClassifier(TextClassifier.NO_OP);
                    }
                    final InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z42;
                    c3698v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Q4.G
                        @Override // android.view.View.OnFocusChangeListener
                        public final void onFocusChange(View view, boolean z16) {
                            interfaceC5122Z5.setValue(Boolean.valueOf(z16));
                            if (z16) {
                                return;
                            }
                            C3698v c3698v2 = C3698v.this;
                            c3698v2.f13421u = false;
                            c3698v2.setShowSoftInputOnFocus(false);
                            RunnableC0045N runnableC0045N = c3698v2.f13420t;
                            if (runnableC0045N != null) {
                                c3698v2.removeCallbacks(runnableC0045N);
                            }
                            c3698v2.f13420t = null;
                        }
                    });
                    c3698v.setOnClickListener(new ViewOnClickListenerC3667H(0, c3698v));
                    final InterfaceC5122Z interfaceC5122Z6 = m8571Z32;
                    final InterfaceC5122Z interfaceC5122Z7 = m8571Z52;
                    final InterfaceC5122Z interfaceC5122Z8 = m8571Z42;
                    c3698v.setOnKeyListener(new View.OnKeyListener() { // from class: Q4.I
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i58, KeyEvent keyEvent) {
                            int action = keyEvent.getAction();
                            C3698v c3698v2 = C3698v.this;
                            if (action == 0) {
                                if (AbstractC3673N.f13348a.contains(Integer.valueOf(i58))) {
                                    AbstractC3673N.m6833b(c3698v2);
                                    return true;
                                }
                            }
                            int action2 = keyEvent.getAction();
                            Object obj7 = C0900B.f3255a;
                            if (action2 == 0 && i58 == 20) {
                                InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z6;
                                if (((InterfaceC5040a) interfaceC5122Z9.getValue()) != null) {
                                    AbstractC3673N.m6835d(c3698v2);
                                    try {
                                        InterfaceC5040a interfaceC5040a19 = (InterfaceC5040a) interfaceC5122Z9.getValue();
                                        if (interfaceC5040a19 != null) {
                                            interfaceC5040a19.mo15a();
                                        } else {
                                            obj7 = null;
                                        }
                                    } catch (Throwable th) {
                                        obj7 = AbstractC4759u.m7903z(th);
                                    }
                                    Throwable m1988a = C0914m.m1988a(obj7);
                                    if (m1988a != null) {
                                        C3057n0.f11008a.m5419t("TvNativeTextField Down focus target detached", m1988a);
                                        AbstractC3673N.m6836e(c3698v2, 130);
                                    }
                                    return true;
                                }
                            }
                            if (keyEvent.getAction() == 0 && i58 == 19) {
                                InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z7;
                                if (((InterfaceC5040a) interfaceC5122Z10.getValue()) != null) {
                                    AbstractC3673N.m6835d(c3698v2);
                                    try {
                                        InterfaceC5040a interfaceC5040a20 = (InterfaceC5040a) interfaceC5122Z10.getValue();
                                        if (interfaceC5040a20 != null) {
                                            interfaceC5040a20.mo15a();
                                        } else {
                                            obj7 = null;
                                        }
                                    } catch (Throwable th2) {
                                        obj7 = AbstractC4759u.m7903z(th2);
                                    }
                                    Throwable m1988a2 = C0914m.m1988a(obj7);
                                    if (m1988a2 != null) {
                                        C3057n0.f11008a.m5419t("TvNativeTextField Up focus target detached", m1988a2);
                                        AbstractC3673N.m6836e(c3698v2, 33);
                                    }
                                    return true;
                                }
                            }
                            if (keyEvent.getAction() == 0 && i58 == 22) {
                                InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z8;
                                if (((InterfaceC5040a) interfaceC5122Z11.getValue()) != null) {
                                    int selectionStart = c3698v2.getSelectionStart();
                                    Editable text = c3698v2.getText();
                                    if (selectionStart == (text != null ? text.length() : 0)) {
                                        int selectionEnd = c3698v2.getSelectionEnd();
                                        Editable text2 = c3698v2.getText();
                                        if (selectionEnd == (text2 != null ? text2.length() : 0)) {
                                            AbstractC3673N.m6835d(c3698v2);
                                            try {
                                                InterfaceC5040a interfaceC5040a21 = (InterfaceC5040a) interfaceC5122Z11.getValue();
                                                if (interfaceC5040a21 != null) {
                                                    interfaceC5040a21.mo15a();
                                                } else {
                                                    obj7 = null;
                                                }
                                            } catch (Throwable th3) {
                                                obj7 = AbstractC4759u.m7903z(th3);
                                            }
                                            Throwable m1988a3 = C0914m.m1988a(obj7);
                                            if (m1988a3 != null) {
                                                C3057n0.f11008a.m5419t("TvNativeTextField Right focus target detached", m1988a3);
                                                AbstractC3673N.m6836e(c3698v2, 66);
                                            }
                                            return true;
                                        }
                                    }
                                }
                            }
                            return false;
                        }
                    });
                    final InterfaceC5122Z interfaceC5122Z9 = m8571Z22;
                    c3698v.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Q4.J
                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView, int i58, KeyEvent keyEvent) {
                            boolean z16;
                            boolean z17 = i58 == i56 || i58 == 6 || i58 == 3 || i58 == 5;
                            if (keyEvent != null && keyEvent.getAction() == 0) {
                                if (AbstractC3673N.f13348a.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
                                    z16 = true;
                                    if (z17 && !z16) {
                                        return false;
                                    }
                                    AbstractC3673N.m6835d(c3698v);
                                    ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                                    return true;
                                }
                            }
                            z16 = false;
                            if (z17) {
                            }
                            AbstractC3673N.m6835d(c3698v);
                            ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                            return true;
                        }
                    });
                    return c3698v;
                }
            };
            c5155q2.m8525i0(m8497O2);
            InterfaceC5042c interfaceC5042c22 = (InterfaceC5042c) m8497O2;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1224400529);
            m8516e = (i42 == 256) | c5155q2.m8516e(i48) | c5155q2.m8516e(i44) | (i45 == 16384) | (i43 == 131072) | (i46 == 32) | c5155q2.m8520g(interfaceC5122Z2) | (i41 == 4);
            Object m8497O42 = c5155q2.m8497O();
            if (m8516e) {
            }
            m8497O42 = new C3664E(str2, i48, i44, enumC3674O4, i47, z12, str, interfaceC5122Z2);
            c5155q2.m8525i0(m8497O42);
            c5155q2.m8536q(false);
            AbstractC6102a.m10281b(interfaceC5042c22, m11596c2, (InterfaceC5042c) m8497O42, c5155q2, 0, 0);
            c5155q2.m8536q(true);
            if (z11) {
            }
            obj5 = obj4;
            z13 = z12;
            f11 = f10;
            z14 = z11;
            c3699w4 = c3699w3;
            interfaceC7738q4 = interfaceC7738q62;
            interfaceC5040a10 = interfaceC5040a152;
            interfaceC5040a11 = interfaceC5040a172;
            interfaceC5040a12 = interfaceC5040a162;
            interfaceC5040a13 = interfaceC5040a182;
            c1522f3 = c1522f42;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        interfaceC7738q2 = interfaceC7738q;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        i14 = i11 & 32;
        int i502 = 65536;
        if (i14 == 0) {
        }
        i16 = i11 & 64;
        if (i16 == 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        i18 = i11 & 256;
        if (i18 == 0) {
        }
        i19 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i19 == 0) {
        }
        i20 = i19;
        i21 = i11 & 1024;
        if (i21 != 0) {
        }
        i24 = i11 & 2048;
        if (i24 != 0) {
        }
        int i5122 = i23;
        i26 = i11 & 4096;
        if (i26 != 0) {
        }
        i28 = i11 & 8192;
        if (i28 != 0) {
        }
        i30 = i11 & 16384;
        if (i30 != 0) {
        }
        if ((i10 & 196608) == 0) {
        }
        if ((i12 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        if ((i9 & 1) != 0) {
        }
        if (i49 != 0) {
        }
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        if (i18 != 0) {
        }
        if (i20 != 0) {
        }
        if (i22 != 0) {
        }
        if (i25 != 0) {
        }
        if (i26 != 0) {
        }
        if (i28 != 0) {
        }
        if (i30 != 0) {
        }
        if ((i11 & 32768) != 0) {
        }
        c5155q.m8537r();
        m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
        final InterfaceC5122Z m8571Z222 = AbstractC5157r.m8571Z(interfaceC5040a8, c5155q);
        InterfaceC5040a interfaceC5040a1522 = interfaceC5040a8;
        final InterfaceC5122Z m8571Z322 = AbstractC5157r.m8571Z(interfaceC5040a6, c5155q);
        i33 = i32;
        final InterfaceC5122Z m8571Z422 = AbstractC5157r.m8571Z(interfaceC5040a7, c5155q);
        final InterfaceC5122Z m8571Z522 = AbstractC5157r.m8571Z(interfaceC5040a9, c5155q);
        enumC3674O3 = enumC3674O2;
        C5115V0 c5115v022 = AbstractC4380k0.f16860a;
        InterfaceC5040a interfaceC5040a1622 = interfaceC5040a6;
        InterfaceC5040a interfaceC5040a1722 = interfaceC5040a7;
        m16884E = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v022)).f16784q);
        InterfaceC5040a interfaceC5040a1822 = interfaceC5040a9;
        m16884E2 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v022)).f16786s);
        int m16884E322 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v022)).f16783p);
        int m16884E422 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v022)).f16745A);
        int m16884E522 = AbstractC10513V.m16884E(((C4370i0) c5155q.m8530l(c5115v022)).f16768a);
        c5155q.m8506Y(1849434622);
        m8497O = c5155q.m8497O();
        c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
        }
        final InterfaceC5122Z interfaceC5122Z422 = (InterfaceC5122Z) m8497O;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == c5112u) {
        }
        interfaceC5122Z = (InterfaceC5122Z) m507h;
        c5155q.m8536q(false);
        InterfaceC7738q interfaceC7738q622 = interfaceC7738q3;
        InterfaceC7738q m16044K22 = AbstractC10102f.m16044K(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10218i(AbstractC6079e.m10214e(interfaceC7738q3, 1.0f), f9, 0.0f, 2), c1522f2), AbstractC10513V.m16893c(m16884E322), AbstractC10513V.f44630a), ((Boolean) interfaceC5122Z422.getValue()).booleanValue() ? 2 : 1, AbstractC10513V.m16893c(((Boolean) interfaceC5122Z422.getValue()).booleanValue() ? m16884E522 : i34), c1522f2);
        InterfaceC0997J m587e22 = AbstractC0254s.m587e(C7723b.f31599m, false);
        i35 = c5155q.f20740P;
        InterfaceC5142j0 m8533n22 = c5155q.m8533n();
        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m16044K22);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j22 = C1390k.f4891b;
        c5155q.m8513c0();
        C1522f c1522f422 = c1522f2;
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e22);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
        C1386i c1386i22 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i35, c5155q, i35, c1386i22);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
        InterfaceC7738q m11596c22 = AbstractC6567a.m11596c(AbstractC6079e.m10218i(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), f9, 0.0f, 2), c3699w2);
        c5155q.m8506Y(-1224400529);
        i36 = i12 & 14;
        i37 = i12 & 896;
        i38 = 57344 & i12;
        i39 = i12 & 458752;
        i40 = i31 & 112;
        m8520g = c5155q.m8520g(m8571Z) | (i36 == 4) | (i37 == 256) | c5155q.m8516e(m16884E) | c5155q.m8516e(m16884E2) | (i38 == 16384) | (i39 == 131072) | (i40 == 32) | c5155q.m8520g(m8571Z322) | c5155q.m8520g(m8571Z522) | c5155q.m8520g(m8571Z422) | c5155q.m8520g(m8571Z222);
        m8497O2 = c5155q.m8497O();
        if (m8520g) {
        }
        i41 = i36;
        i42 = i37;
        i43 = i39;
        i44 = m16884E2;
        c5112u2 = c5112u;
        i45 = i38;
        interfaceC5122Z2 = m8571Z;
        i46 = i40;
        obj3 = obj2;
        i47 = i33;
        interfaceC5122Z3 = interfaceC5122Z;
        c5155q2 = c5155q;
        f10 = f9;
        enumC3674O4 = enumC3674O3;
        i48 = m16884E;
        z12 = z10;
        c3699w3 = c3699w2;
        m8497O2 = new InterfaceC5042c() { // from class: Q4.D
            @Override // p186V6.InterfaceC5042c
            /* renamed from: c */
            public final Object mo350c(Object obj6) {
                Context context = (Context) obj6;
                AbstractC5444k.m9028h(context, "context");
                final C3698v c3698v = new C3698v(context, null);
                interfaceC5122Z3.setValue(c3698v);
                C3694r c3694r = new C3694r(c3698v, (InterfaceC5042c) interfaceC5122Z2.getValue());
                c3698v.addTextChangedListener(c3694r);
                c3698v.setTag(c3694r);
                String str3 = str;
                c3698v.setText(str3);
                c3698v.setSelection(str3.length());
                c3698v.setSingleLine(true);
                c3698v.setHint(str2);
                c3698v.setTextColor(i48);
                c3698v.setHintTextColor(i44);
                c3698v.setTextSize(18.0f);
                c3698v.setBackground(new ColorDrawable(0));
                int i55 = (int) (16 * c3698v.getResources().getDisplayMetrics().density);
                c3698v.setPadding(i55, 0, i55, 0);
                c3698v.setInputType(AbstractC3673N.m6834c(enumC3674O4));
                final int i56 = i47;
                c3698v.setImeOptions(i56);
                boolean z15 = z12;
                c3698v.setFocusable(z15);
                c3698v.setFocusableInTouchMode(z15);
                c3698v.setShowSoftInputOnFocus(false);
                c3698v.setImportantForAccessibility(1);
                c3698v.setLongClickable(false);
                ActionModeCallbackC3672M actionModeCallbackC3672M = new ActionModeCallbackC3672M();
                c3698v.setCustomSelectionActionModeCallback(actionModeCallbackC3672M);
                int i57 = Build.VERSION.SDK_INT;
                if (i57 >= 23) {
                    c3698v.setCustomInsertionActionModeCallback(actionModeCallbackC3672M);
                }
                if (i57 >= 26) {
                    c3698v.setTextClassifier(TextClassifier.NO_OP);
                }
                final InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z422;
                c3698v.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Q4.G
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z16) {
                        interfaceC5122Z5.setValue(Boolean.valueOf(z16));
                        if (z16) {
                            return;
                        }
                        C3698v c3698v2 = C3698v.this;
                        c3698v2.f13421u = false;
                        c3698v2.setShowSoftInputOnFocus(false);
                        RunnableC0045N runnableC0045N = c3698v2.f13420t;
                        if (runnableC0045N != null) {
                            c3698v2.removeCallbacks(runnableC0045N);
                        }
                        c3698v2.f13420t = null;
                    }
                });
                c3698v.setOnClickListener(new ViewOnClickListenerC3667H(0, c3698v));
                final InterfaceC5122Z interfaceC5122Z6 = m8571Z322;
                final InterfaceC5122Z interfaceC5122Z7 = m8571Z522;
                final InterfaceC5122Z interfaceC5122Z8 = m8571Z422;
                c3698v.setOnKeyListener(new View.OnKeyListener() { // from class: Q4.I
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i58, KeyEvent keyEvent) {
                        int action = keyEvent.getAction();
                        C3698v c3698v2 = C3698v.this;
                        if (action == 0) {
                            if (AbstractC3673N.f13348a.contains(Integer.valueOf(i58))) {
                                AbstractC3673N.m6833b(c3698v2);
                                return true;
                            }
                        }
                        int action2 = keyEvent.getAction();
                        Object obj7 = C0900B.f3255a;
                        if (action2 == 0 && i58 == 20) {
                            InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z6;
                            if (((InterfaceC5040a) interfaceC5122Z9.getValue()) != null) {
                                AbstractC3673N.m6835d(c3698v2);
                                try {
                                    InterfaceC5040a interfaceC5040a19 = (InterfaceC5040a) interfaceC5122Z9.getValue();
                                    if (interfaceC5040a19 != null) {
                                        interfaceC5040a19.mo15a();
                                    } else {
                                        obj7 = null;
                                    }
                                } catch (Throwable th) {
                                    obj7 = AbstractC4759u.m7903z(th);
                                }
                                Throwable m1988a = C0914m.m1988a(obj7);
                                if (m1988a != null) {
                                    C3057n0.f11008a.m5419t("TvNativeTextField Down focus target detached", m1988a);
                                    AbstractC3673N.m6836e(c3698v2, 130);
                                }
                                return true;
                            }
                        }
                        if (keyEvent.getAction() == 0 && i58 == 19) {
                            InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z7;
                            if (((InterfaceC5040a) interfaceC5122Z10.getValue()) != null) {
                                AbstractC3673N.m6835d(c3698v2);
                                try {
                                    InterfaceC5040a interfaceC5040a20 = (InterfaceC5040a) interfaceC5122Z10.getValue();
                                    if (interfaceC5040a20 != null) {
                                        interfaceC5040a20.mo15a();
                                    } else {
                                        obj7 = null;
                                    }
                                } catch (Throwable th2) {
                                    obj7 = AbstractC4759u.m7903z(th2);
                                }
                                Throwable m1988a2 = C0914m.m1988a(obj7);
                                if (m1988a2 != null) {
                                    C3057n0.f11008a.m5419t("TvNativeTextField Up focus target detached", m1988a2);
                                    AbstractC3673N.m6836e(c3698v2, 33);
                                }
                                return true;
                            }
                        }
                        if (keyEvent.getAction() == 0 && i58 == 22) {
                            InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z8;
                            if (((InterfaceC5040a) interfaceC5122Z11.getValue()) != null) {
                                int selectionStart = c3698v2.getSelectionStart();
                                Editable text = c3698v2.getText();
                                if (selectionStart == (text != null ? text.length() : 0)) {
                                    int selectionEnd = c3698v2.getSelectionEnd();
                                    Editable text2 = c3698v2.getText();
                                    if (selectionEnd == (text2 != null ? text2.length() : 0)) {
                                        AbstractC3673N.m6835d(c3698v2);
                                        try {
                                            InterfaceC5040a interfaceC5040a21 = (InterfaceC5040a) interfaceC5122Z11.getValue();
                                            if (interfaceC5040a21 != null) {
                                                interfaceC5040a21.mo15a();
                                            } else {
                                                obj7 = null;
                                            }
                                        } catch (Throwable th3) {
                                            obj7 = AbstractC4759u.m7903z(th3);
                                        }
                                        Throwable m1988a3 = C0914m.m1988a(obj7);
                                        if (m1988a3 != null) {
                                            C3057n0.f11008a.m5419t("TvNativeTextField Right focus target detached", m1988a3);
                                            AbstractC3673N.m6836e(c3698v2, 66);
                                        }
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                });
                final InterfaceC5122Z interfaceC5122Z9 = m8571Z222;
                c3698v.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: Q4.J
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i58, KeyEvent keyEvent) {
                        boolean z16;
                        boolean z17 = i58 == i56 || i58 == 6 || i58 == 3 || i58 == 5;
                        if (keyEvent != null && keyEvent.getAction() == 0) {
                            if (AbstractC3673N.f13348a.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
                                z16 = true;
                                if (z17 && !z16) {
                                    return false;
                                }
                                AbstractC3673N.m6835d(c3698v);
                                ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                                return true;
                            }
                        }
                        z16 = false;
                        if (z17) {
                        }
                        AbstractC3673N.m6835d(c3698v);
                        ((InterfaceC5040a) interfaceC5122Z9.getValue()).mo15a();
                        return true;
                    }
                });
                return c3698v;
            }
        };
        c5155q2.m8525i0(m8497O2);
        InterfaceC5042c interfaceC5042c222 = (InterfaceC5042c) m8497O2;
        c5155q2.m8536q(false);
        c5155q2.m8506Y(-1224400529);
        m8516e = (i42 == 256) | c5155q2.m8516e(i48) | c5155q2.m8516e(i44) | (i45 == 16384) | (i43 == 131072) | (i46 == 32) | c5155q2.m8520g(interfaceC5122Z2) | (i41 == 4);
        Object m8497O422 = c5155q2.m8497O();
        if (m8516e) {
        }
        m8497O422 = new C3664E(str2, i48, i44, enumC3674O4, i47, z12, str, interfaceC5122Z2);
        c5155q2.m8525i0(m8497O422);
        c5155q2.m8536q(false);
        AbstractC6102a.m10281b(interfaceC5042c222, m11596c22, (InterfaceC5042c) m8497O422, c5155q2, 0, 0);
        c5155q2.m8536q(true);
        if (z11) {
        }
        obj5 = obj4;
        z13 = z12;
        f11 = f10;
        z14 = z11;
        c3699w4 = c3699w3;
        interfaceC7738q4 = interfaceC7738q622;
        interfaceC5040a10 = interfaceC5040a1522;
        interfaceC5040a11 = interfaceC5040a1722;
        interfaceC5040a12 = interfaceC5040a1622;
        interfaceC5040a13 = interfaceC5040a1822;
        c1522f3 = c1522f422;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: b */
    public static final void m6833b(C3698v c3698v) {
        c3698v.f13421u = true;
        c3698v.setShowSoftInputOnFocus(true);
        c3698v.requestFocus();
        Editable text = c3698v.getText();
        c3698v.setSelection(text != null ? text.length() : 0);
        Object systemService = c3698v.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager == null) {
            C3057n0.f11008a.m5415e("TvNativeTextField no InputMethodManager");
        } else {
            c3698v.post(new RunnableC0045N(inputMethodManager, 13, c3698v));
        }
    }

    /* renamed from: c */
    public static final int m6834c(EnumC3674O enumC3674O) {
        int ordinal = enumC3674O.ordinal();
        if (ordinal == 0) {
            return 16385;
        }
        if (ordinal == 1) {
            return 33;
        }
        if (ordinal == 2) {
            return 129;
        }
        if (ordinal == 3) {
            return 2;
        }
        throw new C0907f();
    }

    /* renamed from: d */
    public static final void m6835d(C3698v c3698v) {
        c3698v.f13421u = false;
        c3698v.setShowSoftInputOnFocus(false);
        RunnableC0045N runnableC0045N = c3698v.f13420t;
        if (runnableC0045N != null) {
            c3698v.removeCallbacks(runnableC0045N);
        }
        c3698v.f13420t = null;
        Object systemService = c3698v.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(c3698v.getWindowToken(), 0);
        }
    }

    /* renamed from: e */
    public static final void m6836e(View view, int i8) {
        try {
            View focusSearch = view.focusSearch(i8);
            if (focusSearch != null) {
                View view2 = null;
                if (focusSearch == view) {
                    focusSearch = null;
                }
                if (focusSearch != null) {
                    if (focusSearch.isAttachedToWindow() && focusSearch.isFocusable()) {
                        view2 = focusSearch;
                    }
                    if (view2 != null) {
                        view2.requestFocus();
                    }
                }
            }
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
    }
}
