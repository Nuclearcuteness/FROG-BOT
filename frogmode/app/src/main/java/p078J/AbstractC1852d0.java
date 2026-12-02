package p078J;

import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.text.handwriting.AbstractC6088a;
import androidx.compose.foundation.text.input.internal.AbstractC6089a;
import androidx.compose.p231ui.draw.AbstractC6092a;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.layout.AbstractC6100a;
import java.text.BreakIterator;
import java.util.concurrent.atomic.AtomicReference;
import p000A.C0013n;
import p004A3.C0139m;
import p004A3.C0150x;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p008B.C0236j;
import p009B0.AbstractC0276G;
import p009B0.AbstractC0277H;
import p009B0.C0284a;
import p009B0.C0293j;
import p017C.C0399L;
import p017C.C0414n;
import p020C2.C0445e;
import p026D.C0513u;
import p028D1.C0523C;
import p028D1.C0539k;
import p028D1.C0547s;
import p041E6.C0900B;
import p044F0.C1043t;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC1041r;
import p050F6.C1157z;
import p052G.C1168c;
import p058G5.AbstractC1302e;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p070I0.C1638r1;
import p070I0.InterfaceC1599e1;
import p070I0.InterfaceC1602f1;
import p070I0.InterfaceC1635q1;
import p070I0.InterfaceC1640s0;
import p095L.AbstractC2742B;
import p095L.C2741A;
import p095L.C2754g;
import p095L.C2770w;
import p112N.AbstractC3126X;
import p112N.C3115L;
import p112N.C3117N;
import p112N.C3125W;
import p112N.C3148v;
import p112N.C3151y;
import p112N.InterfaceC3138l;
import p121O0.AbstractC3225m;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p137Q0.C3608D;
import p137Q0.C3613I;
import p137Q0.C3616L;
import p137Q0.C3617M;
import p137Q0.C3622c;
import p137Q0.C3625f;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5176B;
import p189W0.C5177C;
import p189W0.C5183I;
import p189W0.C5184J;
import p189W0.C5197k;
import p189W0.C5200n;
import p189W0.C5208v;
import p189W0.InterfaceC5186L;
import p189W0.InterfaceC5207u;
import p189W0.InterfaceC5209w;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p235b1.C6308j;
import p235b1.EnumC6306h;
import p244c1.InterfaceC6447b;
import p247c4.C6491A;
import p247c4.C6505n;
import p248c5.AbstractC6537b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p277g0.AbstractC7354g;
import p277g0.AbstractC7366s;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7733l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.C10525d0;
import p415w.AbstractC11675j0;
import p424x.C11881l;
import p425x0.InterfaceC11884a;
import p432y.EnumC11999d0;
import p442z0.AbstractC12295c;

/* renamed from: J.d0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1852d0 {

    /* renamed from: a */
    public static final C1846a0 f6615a = new C1846a0(1);

    /* renamed from: b */
    public static final C0284a f6616b = new C0284a(1008);

    /* renamed from: a */
    public static final void m3898a(C3117N c3117n, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        C6928a c6928a2;
        C5155q c5155q2;
        c5155q.m8509a0(-1985516685);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c3117n) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c6928a2 = c6928a;
            c5155q2 = c5155q;
        } else {
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C11881l();
                c5155q.m8525i0(m8497O);
            }
            C11881l c11881l = (C11881l) m8497O;
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C0399L(5, c11881l);
                c5155q.m8525i0(m8497O2);
            }
            c6928a2 = c6928a;
            c5155q2 = c5155q;
            AbstractC6537b.m11497b(c11881l, (InterfaceC5040a) m8497O2, new C0513u(c3117n, 13, c11881l), null, c3117n.m5518h(), c6928a2, c5155q2, ((i9 << 12) & 458752) | 54);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(c3117n, c6928a2, i8, 4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:0x046c, code lost:
    
        if (r17 > ((r1 != null ? r1.longValue() : 0) + 5000)) goto L236;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0575 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x060c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0640 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0694 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0739 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x082d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0869 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x093a  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x095b  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0889  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0405  */
    /* JADX WARN: Type inference failed for: r0v93, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r11v15, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r15v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r35v6, types: [i0.q] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m3899b(C5176B c5176b, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, C3617M c3617m, InterfaceC5186L interfaceC5186L, InterfaceC5042c interfaceC5042c2, C0013n c0013n, C10525d0 c10525d0, boolean z8, int i8, int i9, C5200n c5200n, C1856f0 c1856f0, boolean z9, C6928a c6928a, C5155q c5155q, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        Object[] objArr;
        C10257p c10257p;
        C3616L c3616l;
        int i15;
        C5184J c5184j;
        Object obj;
        C3616L c3616l2;
        C5112U c5112u;
        Object c1860h0;
        int i16;
        InterfaceC1635q1 interfaceC1635q1;
        boolean z10;
        C3617M c3617m2;
        C5177C c5177c;
        C3625f c3625f;
        InterfaceC6447b interfaceC6447b;
        InterfaceC4859h interfaceC4859h;
        InterfaceC6447b interfaceC6447b2;
        boolean z11;
        boolean z12;
        boolean z13;
        C5176B m8653a;
        Object m8497O;
        C5112U c5112u2;
        C1840X0 c1840x0;
        Object m8497O2;
        C5155q c5155q2;
        Object m8497O3;
        Object m8497O4;
        C7735n c7735n;
        int i17;
        C5200n c5200n2;
        int i18;
        boolean z14;
        boolean m8524i;
        Object c1802e;
        C5155q c5155q3;
        C10257p c10257p2;
        InterfaceC10248g interfaceC10248g;
        C1860h0 c1860h02;
        C5200n c5200n3;
        C1821N0 c1821n0;
        C5177C c5177c2;
        C5184J c5184j2;
        C2754g c2754g;
        int i19;
        C0013n c0013n2;
        C5176B c5176b2;
        boolean z15;
        C1168c c1168c;
        InterfaceC5207u interfaceC5207u;
        C1860h0 c1860h03;
        boolean z16;
        boolean z17;
        Object c1881s;
        C0900B c0900b;
        C10257p c10257p3;
        InterfaceC7738q interfaceC7738q2;
        C1860h0 c1860h04;
        InterfaceC5122Z interfaceC5122Z;
        C5177C c5177c3;
        boolean m8524i2;
        Object m8497O5;
        boolean m8524i3;
        Object m8497O6;
        int i20;
        InterfaceC5207u interfaceC5207u2;
        int i21;
        InterfaceC7738q m605j;
        int i22;
        boolean m8524i4;
        Object m8497O7;
        InterfaceC1635q1 interfaceC1635q12;
        boolean m8524i5;
        Object c1804f;
        InterfaceC5207u interfaceC5207u3;
        InterfaceC7738q interfaceC7738q3;
        InterfaceC7738q interfaceC7738q4;
        C5200n c5200n4;
        int i23;
        InterfaceC1635q1 interfaceC1635q13;
        boolean m8524i6;
        Object m8497O8;
        C5200n c5200n5;
        boolean z18;
        C5176B c5176b3;
        C3117N c3117n;
        int i24;
        boolean z19;
        boolean m8524i7;
        Object m8497O9;
        boolean z20;
        Object m8497O10;
        C1860h0 c1860h05;
        C5200n c5200n6;
        C1860h0 c1860h06;
        boolean m8524i8;
        Object m8497O11;
        int i25;
        C7735n c7735n2;
        C5155q c5155q4;
        C5155q c5155q5 = c5155q;
        c5155q5.m8509a0(-958708118);
        if ((i10 & 6) == 0) {
            i12 = (c5155q5.m8520g(c5176b) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i26 = i12;
        if ((i10 & 48) == 0) {
            i13 = i26 | (c5155q5.m8524i(interfaceC5042c) ? 32 : 16);
        } else {
            i13 = i26;
        }
        if ((i10 & 384) == 0) {
            i13 |= c5155q5.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c5155q5.m8520g(c3617m) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= c5155q5.m8520g(interfaceC5186L) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c5155q5.m8524i(interfaceC5042c2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c5155q5.m8520g(c0013n) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c5155q5.m8520g(c10525d0) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= c5155q5.m8522h(z8) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= c5155q5.m8516e(i8) ? 536870912 : 268435456;
        }
        int i27 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (c5155q5.m8516e(i9) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= c5155q5.m8520g(c5200n) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i14 |= c5155q5.m8520g(c1856f0) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= c5155q5.m8522h(z9) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= c5155q5.m8522h(false) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i14 |= c5155q5.m8524i(c6928a) ? 131072 : 65536;
        }
        int i28 = i14;
        if ((i27 & 306783379) == 306783378 && (74899 & i28) == 74898 && c5155q5.m8487E()) {
            c5155q5.m8500S();
            c5155q4 = c5155q5;
        } else {
            c5155q5.m8502U();
            if ((i10 & 1) != 0 && !c5155q5.m8485C()) {
                c5155q5.m8500S();
            }
            c5155q5.m8537r();
            Object m8497O12 = c5155q5.m8497O();
            C5112U c5112u3 = C5145l.f20694a;
            if (m8497O12 == c5112u3) {
                m8497O12 = AbstractC0203L.m520u(c5155q5);
            }
            C10257p c10257p4 = (C10257p) m8497O12;
            Object m8497O13 = c5155q5.m8497O();
            if (m8497O13 == c5112u3) {
                C2741A c2741a = AbstractC2742B.f9728a;
                m8497O13 = new C2754g();
                c5155q5.m8525i0(m8497O13);
            }
            C2754g c2754g2 = (C2754g) m8497O13;
            Object m8497O14 = c5155q5.m8497O();
            if (m8497O14 == c5112u3) {
                m8497O14 = new C5177C(c2754g2);
                c5155q5.m8525i0(m8497O14);
            }
            C5177C c5177c4 = (C5177C) m8497O14;
            InterfaceC6447b interfaceC6447b3 = (InterfaceC6447b) c5155q5.m8530l(AbstractC1652w0.f5726f);
            InterfaceC4859h interfaceC4859h2 = (InterfaceC4859h) c5155q5.m8530l(AbstractC1652w0.f5729i);
            long j8 = ((C3125W) c5155q5.m8530l(AbstractC3126X.f11199a)).f11198b;
            InterfaceC10248g interfaceC10248g2 = (InterfaceC10248g) c5155q5.m8530l(AbstractC1652w0.f5727g);
            InterfaceC1635q1 interfaceC1635q14 = (InterfaceC1635q1) c5155q5.m8530l(AbstractC1652w0.f5738r);
            InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) c5155q5.m8530l(AbstractC1652w0.f5734n);
            EnumC11999d0 enumC11999d0 = (i8 == 1 && !z8 && c5200n.f20941a) ? EnumC11999d0.f50657n : EnumC11999d0.f50656m;
            Object[] objArr2 = {enumC11999d0};
            C6505n c6505n = C1821N0.f6523f;
            boolean m8520g = c5155q5.m8520g(enumC11999d0);
            Object m8497O15 = c5155q5.m8497O();
            if (m8520g || m8497O15 == c5112u3) {
                objArr = objArr2;
                m8497O15 = new C0399L(7, enumC11999d0);
                c5155q5.m8525i0(m8497O15);
            } else {
                objArr = objArr2;
            }
            C1821N0 c1821n02 = (C1821N0) AbstractC3489c.m6472m0(objArr, c6505n, (InterfaceC5040a) m8497O15, c5155q5, 0, 4);
            int i29 = i27 & 14;
            boolean z21 = (i29 == 4) | ((i27 & 57344) == 16384);
            Object m8497O16 = c5155q5.m8497O();
            C3616L c3616l3 = c5176b.f20869c;
            C3625f c3625f2 = c5176b.f20867a;
            if (z21 || m8497O16 == c5112u3) {
                C5184J m3894a = AbstractC1842Y0.m3894a(interfaceC5186L, c3625f2);
                if (c3616l3 != null) {
                    i15 = i29;
                    InterfaceC5207u interfaceC5207u4 = m3894a.f20899b;
                    int i30 = C3616L.f13120c;
                    c10257p = c10257p4;
                    long j9 = c3616l3.f13121a;
                    int mo3886e = interfaceC5207u4.mo3886e((int) (j9 >> 32));
                    c3616l = c3616l3;
                    int mo3886e2 = interfaceC5207u4.mo3886e((int) (j9 & 4294967295L));
                    int min = Math.min(mo3886e, mo3886e2);
                    int max = Math.max(mo3886e, mo3886e2);
                    C3622c c3622c = new C3622c(m3894a.f20898a);
                    c3622c.m6738a(new C3608D(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, C6308j.f25492c, null, 61439), min, max);
                    c5184j = new C5184J(c3622c.m6743f(), interfaceC5207u4);
                } else {
                    c10257p = c10257p4;
                    c3616l = c3616l3;
                    i15 = i29;
                    c5184j = m3894a;
                }
                c5155q5.m8525i0(c5184j);
                obj = c5184j;
            } else {
                c10257p = c10257p4;
                c3616l = c3616l3;
                i15 = i29;
                obj = m8497O16;
            }
            C5184J c5184j3 = (C5184J) obj;
            C3625f c3625f3 = c5184j3.f20898a;
            C5154p0 m8484B = c5155q5.m8484B();
            if (m8484B == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            m8484B.f20718a |= 1;
            boolean m8520g2 = c5155q5.m8520g(interfaceC1599e1);
            Object m8497O17 = c5155q5.m8497O();
            if (m8520g2 || m8497O17 == c5112u3) {
                c3616l2 = c3616l;
                c5112u = c5112u3;
                i16 = i15;
                interfaceC1635q1 = interfaceC1635q14;
                z10 = z8;
                c3617m2 = c3617m;
                c5177c = c5177c4;
                c3625f = c3625f3;
                interfaceC6447b = interfaceC6447b3;
                interfaceC4859h = interfaceC4859h2;
                c1860h0 = new C1860h0(new C1884t0(c3625f3, c3617m2, z10, interfaceC6447b3, interfaceC4859h2, 0), m8484B, interfaceC1599e1);
                c5155q5.m8525i0(c1860h0);
            } else {
                c3617m2 = c3617m;
                c3616l2 = c3616l;
                c3625f = c3625f3;
                c5177c = c5177c4;
                c5112u = c5112u3;
                c1860h0 = m8497O17;
                i16 = i15;
                interfaceC6447b = interfaceC6447b3;
                interfaceC4859h = interfaceC4859h2;
                interfaceC1635q1 = interfaceC1635q14;
                z10 = z8;
            }
            C1860h0 c1860h07 = (C1860h0) c1860h0;
            c1860h07.f6660s = interfaceC5042c;
            c1860h07.f6664w = j8;
            C1854e0 c1854e0 = c1860h07.f6659r;
            c1854e0.f6620b = c1856f0;
            c1854e0.f6621c = interfaceC10248g2;
            c1860h07.f6651j = c3625f2;
            C1884t0 c1884t0 = c1860h07.f6642a;
            C1157z c1157z = C1157z.f3959m;
            if (AbstractC5444k.m9023c(c1884t0.f6786a, c3625f) && AbstractC5444k.m9023c(c1884t0.f6787b, c3617m2) && c1884t0.f6790e == z10 && c1884t0.f6791f == 1 && c1884t0.f6788c == Integer.MAX_VALUE && c1884t0.f6789d == 1 && AbstractC5444k.m9023c(c1884t0.f6792g, interfaceC6447b) && AbstractC5444k.m9023c(c1884t0.f6794i, c1157z) && c1884t0.f6793h == interfaceC4859h) {
                interfaceC6447b2 = interfaceC6447b;
            } else {
                interfaceC6447b2 = interfaceC6447b;
                c1884t0 = new C1884t0(c3625f, c3617m2, z10, interfaceC6447b2, interfaceC4859h, 0);
            }
            if (c1860h07.f6642a != c1884t0) {
                c1860h07.f6657p = true;
            }
            c1860h07.f6642a = c1884t0;
            C5183I c5183i = c1860h07.f6646e;
            C2770w c2770w = c1860h07.f6645d;
            C3616L c3616l4 = c3616l2;
            boolean m9023c = AbstractC5444k.m9023c(c3616l4, ((C5197k) c2770w.f9799o).m8680h());
            boolean m9023c2 = AbstractC5444k.m9023c(((C5176B) c2770w.f9798n).f20867a, c3625f2);
            long j10 = c5176b.f20868b;
            if (!m9023c2) {
                c2770w.f9799o = new C5197k(c3625f2, j10);
                z11 = true;
            } else if (C3616L.m6716a(((C5176B) c2770w.f9798n).f20868b, j10)) {
                z11 = false;
            } else {
                ((C5197k) c2770w.f9799o).m8684l(C3616L.m6720e(j10), C3616L.m6719d(j10));
                z11 = false;
                z12 = true;
                if (c3616l4 != null) {
                    C5197k c5197k = (C5197k) c2770w.f9799o;
                    c5197k.f20936d = -1;
                    c5197k.f20937e = -1;
                    z13 = z11;
                } else {
                    z13 = z11;
                    long j11 = c3616l4.f13121a;
                    if (!C3616L.m6717b(j11)) {
                        ((C5197k) c2770w.f9799o).m8683k(C3616L.m6720e(j11), C3616L.m6719d(j11));
                    }
                }
                if (z13 && (z12 || m9023c)) {
                    m8653a = c5176b;
                } else {
                    C5197k c5197k2 = (C5197k) c2770w.f9799o;
                    c5197k2.f20936d = -1;
                    c5197k2.f20937e = -1;
                    m8653a = C5176B.m8653a(c5176b, null, 0L, 3);
                }
                C5176B c5176b4 = (C5176B) c2770w.f9798n;
                c2770w.f9798n = m8653a;
                if (c5183i != null) {
                    c5183i.m8672a(c5176b4, m8653a);
                }
                m8497O = c5155q5.m8497O();
                c5112u2 = c5112u;
                if (m8497O == c5112u2) {
                    m8497O = new C1840X0();
                    c5155q5.m8525i0(m8497O);
                }
                c1840x0 = (C1840X0) m8497O;
                long currentTimeMillis = System.currentTimeMillis();
                if (!c1840x0.f6585e) {
                    Long l8 = c1840x0.f6584d;
                }
                c1840x0.f6584d = Long.valueOf(currentTimeMillis);
                c1840x0.m3893a(c5176b);
                m8497O2 = c5155q.m8497O();
                if (m8497O2 != c5112u2) {
                    m8497O2 = new C3117N(c1840x0);
                    c5155q2 = c5155q;
                    c5155q2.m8525i0(m8497O2);
                } else {
                    c5155q2 = c5155q;
                }
                C3117N c3117n2 = (C3117N) m8497O2;
                InterfaceC5207u interfaceC5207u5 = c5184j3.f20899b;
                c3117n2.f11161b = interfaceC5207u5;
                c3117n2.f11165f = interfaceC5186L;
                c3117n2.f11162c = c1860h07.f6661t;
                c3117n2.f11163d = c1860h07;
                c3117n2.f11164e.setValue(c5176b);
                c3117n2.f11166g = (InterfaceC1640s0) c5155q2.m8530l(AbstractC1652w0.f5724d);
                c3117n2.f11167h = (InterfaceC1602f1) c5155q2.m8530l(AbstractC1652w0.f5735o);
                c3117n2.f11168i = (InterfaceC11884a) c5155q2.m8530l(AbstractC1652w0.f5730j);
                C10257p c10257p5 = c10257p;
                c3117n2.f11169j = c10257p5;
                c3117n2.f11170k.setValue(true);
                c3117n2.f11171l.setValue(Boolean.valueOf(z9));
                m8497O3 = c5155q2.m8497O();
                if (m8497O3 == c5112u2) {
                    m8497O3 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
                }
                C10207e c10207e = ((C5171y) m8497O3).f20858m;
                m8497O4 = c5155q2.m8497O();
                if (m8497O4 == c5112u2) {
                    m8497O4 = new C1168c();
                    c5155q2.m8525i0(m8497O4);
                }
                C1168c c1168c2 = (C1168c) m8497O4;
                c7735n = C7735n.f31624m;
                int i31 = i28 & 7168;
                int i32 = i28 & 57344;
                int i33 = i16;
                boolean m8524i9 = c5155q2.m8524i(c1860h07) | (i31 != 2048) | (i32 != 16384) | c5155q2.m8524i(c5177c) | (i33 != 4);
                i17 = (i28 & 112) ^ 48;
                if (i17 <= 32) {
                    c5200n2 = c5200n;
                    if (c5155q2.m8520g(c5200n2)) {
                        i18 = i33;
                        z14 = true;
                        m8524i = m8524i9 | z14 | c5155q2.m8524i(interfaceC5207u5) | c5155q2.m8524i(c10207e) | c5155q2.m8524i(c1168c2) | c5155q2.m8524i(c3117n2);
                        Object m8497O18 = c5155q2.m8497O();
                        if (!m8524i || m8497O18 == c5112u2) {
                            c5155q3 = c5155q2;
                            c10257p2 = c10257p5;
                            interfaceC10248g = interfaceC10248g2;
                            c1860h02 = c1860h07;
                            c5200n3 = c5200n2;
                            c1821n0 = c1821n02;
                            c5177c2 = c5177c;
                            c5184j2 = c5184j3;
                            c2754g = c2754g2;
                            i19 = i18;
                            c0013n2 = c0013n;
                            c1802e = new C1802E(c1860h02, z9, c5177c2, c5176b, c5200n3, interfaceC5207u5, c3117n2, c10207e, c1168c2);
                            c5176b2 = c5176b;
                            c3117n2 = c3117n2;
                            z15 = z9;
                            c1168c = c1168c2;
                            interfaceC5207u = interfaceC5207u5;
                            c5155q3.m8525i0(c1802e);
                        } else {
                            c1802e = m8497O18;
                            interfaceC10248g = interfaceC10248g2;
                            c1860h02 = c1860h07;
                            c10257p2 = c10257p5;
                            c5200n3 = c5200n2;
                            c1168c = c1168c2;
                            c1821n0 = c1821n02;
                            c5177c2 = c5177c;
                            c5184j2 = c5184j3;
                            c2754g = c2754g2;
                            i19 = i18;
                            c0013n2 = c0013n;
                            interfaceC5207u = interfaceC5207u5;
                            c5155q3 = c5155q2;
                            c5176b2 = c5176b;
                            z15 = z9;
                        }
                        InterfaceC7738q m10183b = AbstractC6070f.m10183b(AbstractC6093a.m10258c(AbstractC6093a.m10257b(c7735n, c10257p2), (InterfaceC5042c) c1802e), z15, c0013n2);
                        InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(Boolean.valueOf(z15), c5155q3);
                        C0900B c0900b2 = C0900B.f3255a;
                        boolean m8520g3 = c5155q3.m8520g(m8571Z) | c5155q3.m8524i(c1860h02) | c5155q3.m8524i(c5177c2) | c5155q3.m8524i(c3117n2);
                        if (i17 > 32 || !c5155q3.m8520g(c5200n3)) {
                            c1860h03 = c1860h02;
                            if ((i28 & 48) != 32) {
                                z16 = false;
                                z17 = m8520g3 | z16;
                                Object m8497O19 = c5155q3.m8497O();
                                if (!z17 || m8497O19 == c5112u2) {
                                    c0900b = c0900b2;
                                    c10257p3 = c10257p2;
                                    interfaceC7738q2 = m10183b;
                                    c1860h04 = c1860h03;
                                    c1881s = new C1881s(c1860h04, m8571Z, c5177c2, c3117n2, c5200n3, null);
                                    interfaceC5122Z = m8571Z;
                                    c5177c3 = c5177c2;
                                    c5155q3.m8525i0(c1881s);
                                } else {
                                    c1881s = m8497O19;
                                    c0900b = c0900b2;
                                    c10257p3 = c10257p2;
                                    interfaceC7738q2 = m10183b;
                                    c1860h04 = c1860h03;
                                    interfaceC5122Z = m8571Z;
                                    c5177c3 = c5177c2;
                                }
                                AbstractC5157r.m8584g((InterfaceC5044e) c1881s, c5155q3, c0900b);
                                m8524i2 = c5155q3.m8524i(c1860h04);
                                m8497O5 = c5155q3.m8497O();
                                if (!m8524i2 || m8497O5 == c5112u2) {
                                    m8497O5 = new C1798C(c1860h04, 1);
                                    c5155q3.m8525i0(m8497O5);
                                }
                                SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement(8675309, null, null, new C3151y((InterfaceC5042c) m8497O5, null), 6);
                                m8524i3 = c5155q3.m8524i(c1860h04) | (i32 == 16384) | (i31 == 2048) | c5155q3.m8524i(interfaceC5207u) | c5155q3.m8524i(c3117n2);
                                m8497O6 = c5155q3.m8497O();
                                if (!m8524i3 || m8497O6 == c5112u2) {
                                    InterfaceC5207u interfaceC5207u6 = interfaceC5207u;
                                    i20 = i31;
                                    interfaceC5207u2 = interfaceC5207u6;
                                    i21 = i32;
                                    C1806G c1806g = new C1806G(c1860h04, c10257p3, z9, c3117n2, interfaceC5207u2);
                                    c5155q3.m8525i0(c1806g);
                                    m8497O6 = c1806g;
                                } else {
                                    InterfaceC5207u interfaceC5207u7 = interfaceC5207u;
                                    i20 = i31;
                                    interfaceC5207u2 = interfaceC5207u7;
                                    i21 = i32;
                                }
                                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O6;
                                if (z9) {
                                    suspendPointerInputElement = AbstractC7739r.m13358a(suspendPointerInputElement, new C1811I0(interfaceC5042c3, 0, c0013n2));
                                }
                                C0445e c0445e = c3117n2.f11181v;
                                C3115L c3115l = c3117n2.f11180u;
                                C3148v c3148v = new C3148v(c0445e, c3115l, null);
                                C0293j c0293j = AbstractC0276G.f900a;
                                m605j = AbstractC0277H.m605j(suspendPointerInputElement.mo483j(new SuspendPointerInputElement(c0445e, c3115l, null, c3148v, 4)), f6616b);
                                i22 = i19;
                                m8524i4 = c5155q3.m8524i(c1860h04) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                                m8497O7 = c5155q3.m8497O();
                                if (!m8524i4 || m8497O7 == c5112u2) {
                                    m8497O7 = new C0139m(c1860h04, c5176b2, interfaceC5207u2, 4);
                                    c5155q3.m8525i0(m8497O7);
                                }
                                InterfaceC7738q m10252a = AbstractC6092a.m10252a(c7735n, (InterfaceC5042c) m8497O7);
                                interfaceC1635q12 = interfaceC1635q1;
                                m8524i5 = c5155q3.m8524i(c1860h04) | (i20 == 2048) | c5155q3.m8520g(interfaceC1635q12) | c5155q3.m8524i(c3117n2) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                                Object m8497O20 = c5155q3.m8497O();
                                if (!m8524i5 || m8497O20 == c5112u2) {
                                    interfaceC5207u3 = interfaceC5207u2;
                                    C5176B c5176b5 = c5176b2;
                                    interfaceC7738q3 = interfaceC7738q2;
                                    interfaceC7738q4 = m605j;
                                    c5200n4 = c5200n;
                                    i23 = i22;
                                    c1804f = new C1804F(c1860h04, z9, interfaceC1635q12, c3117n2, c5176b5, interfaceC5207u3);
                                    interfaceC1635q13 = interfaceC1635q12;
                                    c5155q3.m8525i0(c1804f);
                                } else {
                                    c5200n4 = c5200n;
                                    interfaceC1635q13 = interfaceC1635q12;
                                    c1804f = m8497O20;
                                    interfaceC7738q3 = interfaceC7738q2;
                                    interfaceC7738q4 = m605j;
                                    i23 = i22;
                                    interfaceC5207u3 = interfaceC5207u2;
                                }
                                InterfaceC7738q m10275d = AbstractC6100a.m10275d(c7735n, (InterfaceC5042c) c1804f);
                                boolean z22 = interfaceC5186L instanceof C5208v;
                                C5184J c5184j4 = c5184j2;
                                m8524i6 = c5155q3.m8524i(c5184j4) | (i23 == 4) | (i20 == 2048) | c5155q3.m8522h(z22) | (i21 == 16384) | c5155q3.m8524i(c1860h04) | c5155q3.m8524i(interfaceC5207u3) | c5155q3.m8524i(c3117n2) | ((i17 <= 32 && c5155q3.m8520g(c5200n4)) || (i28 & 48) == 32);
                                m8497O8 = c5155q3.m8497O();
                                if (!m8524i6 || m8497O8 == c5112u2) {
                                    C3117N c3117n3 = c3117n2;
                                    c5200n5 = c5200n4;
                                    z18 = true;
                                    InterfaceC5207u interfaceC5207u8 = interfaceC5207u3;
                                    C1860h0 c1860h08 = c1860h04;
                                    C1812J c1812j = new C1812J(c5184j4, c5176b, z9, z22, c5200n5, c1860h08, interfaceC5207u8, c3117n3, c10257p3);
                                    c5176b3 = c5176b;
                                    c1860h04 = c1860h08;
                                    interfaceC5207u3 = interfaceC5207u8;
                                    c3117n = c3117n3;
                                    c5155q3.m8525i0(c1812j);
                                    m8497O8 = c1812j;
                                } else {
                                    c5176b3 = c5176b;
                                    c5200n5 = c5200n4;
                                    z18 = true;
                                    c3117n = c3117n2;
                                }
                                InterfaceC7738q m5612a = AbstractC3225m.m5612a(c7735n, z18, (InterfaceC5042c) m8497O8);
                                if (z9 || !((C1638r1) interfaceC1635q13).m3560a()) {
                                    i24 = i17;
                                } else {
                                    i24 = i17;
                                    if (C3616L.m6717b(((C3616L) c1860h04.f6665x.getValue()).f13121a) && C3616L.m6717b(((C3616L) c1860h04.f6666y.getValue()).f13121a)) {
                                        z19 = true;
                                        float f8 = AbstractC1894y0.f6831a;
                                        C7735n m13358a = !z19 ? AbstractC7739r.m13358a(c7735n, new C1892x0(c10525d0, c1860h04, c5176b3, interfaceC5207u3)) : c7735n;
                                        m8524i7 = c5155q3.m8524i(c3117n);
                                        m8497O9 = c5155q3.m8497O();
                                        if (!m8524i7 || m8497O9 == c5112u2) {
                                            m8497O9 = new C1885u(c3117n, 0);
                                            c5155q3.m8525i0(m8497O9);
                                        }
                                        AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
                                        C5177C c5177c5 = c5177c3;
                                        boolean m8524i10 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c5) | (i23 != 4);
                                        int i34 = i24;
                                        z20 = m8524i10 | ((i34 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
                                        m8497O10 = c5155q3.m8497O();
                                        if (!z20 || m8497O10 == c5112u2) {
                                            C1889w c1889w = new C1889w(c1860h04, c5177c5, c5176b3, c5200n, 0);
                                            c1860h05 = c1860h04;
                                            c5200n6 = c5200n;
                                            c5155q3.m8525i0(c1889w);
                                            m8497O10 = c1889w;
                                        } else {
                                            c1860h05 = c1860h04;
                                            c5200n6 = c5200n5;
                                        }
                                        AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
                                        boolean z23 = i8 != 1;
                                        C1798C c1798c = c1860h05.f6661t;
                                        int i35 = c5200n6.f20945e;
                                        C5200n c5200n7 = c5200n6;
                                        c1860h06 = c1860h05;
                                        C3117N c3117n4 = c3117n;
                                        C7735n c7735n3 = m13358a;
                                        C7733l c7733l = new C7733l(new C1801D0(c1860h06, c3117n4, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c, i35));
                                        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                                        C2754g c2754g3 = c2754g;
                                        m8524i8 = c5155q3.m8524i(c1860h06) | ((i34 <= 32 && c5155q3.m8520g(c5200n7)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g3);
                                        m8497O11 = c5155q3.m8497O();
                                        if (!m8524i8 || m8497O11 == c5112u2) {
                                            C1814K c1814k = new C1814K(c1860h06, c10257p3, c5200n7, c2754g3, 0);
                                            c5155q3.m8525i0(c1814k);
                                            m8497O11 = c1814k;
                                        }
                                        InterfaceC7738q mo483j = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g3, c1860h06, c3117n4).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n4)).mo483j(c7733l);
                                        C1821N0 c1821n03 = c1821n0;
                                        i25 = 0;
                                        InterfaceC7738q m10275d2 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j, new C1817L0(c1821n03, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a), new C1798C(c1860h06, i25));
                                        if (z9 && c1860h06.m3919b() && ((Boolean) c1860h06.f6658q.getValue()).booleanValue() && ((C1638r1) interfaceC1635q13).m3560a()) {
                                            i25 = 1;
                                        }
                                        if (i25 == 0) {
                                            c7735n2 = !AbstractC11675j0.m18891a() ? c7735n : AbstractC7739r.m13358a(c7735n, new C1043t(3, c3117n4));
                                        } else {
                                            c7735n2 = c7735n;
                                        }
                                        C5155q c5155q6 = c5155q;
                                        m3900c(m10275d2, c3117n4, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n03, c5176b, interfaceC5186L, c7735n3, m10252a, m10275d, c7735n2, c1168c, c3117n4, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q6), c5155q6, 384);
                                        c5155q4 = c5155q6;
                                    }
                                }
                                z19 = false;
                                float f82 = AbstractC1894y0.f6831a;
                                if (!z19) {
                                }
                                m8524i7 = c5155q3.m8524i(c3117n);
                                m8497O9 = c5155q3.m8497O();
                                if (!m8524i7) {
                                }
                                m8497O9 = new C1885u(c3117n, 0);
                                c5155q3.m8525i0(m8497O9);
                                AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
                                C5177C c5177c52 = c5177c3;
                                boolean m8524i102 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c52) | (i23 != 4);
                                int i342 = i24;
                                z20 = m8524i102 | ((i342 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
                                m8497O10 = c5155q3.m8497O();
                                if (z20) {
                                }
                                C1889w c1889w2 = new C1889w(c1860h04, c5177c52, c5176b3, c5200n, 0);
                                c1860h05 = c1860h04;
                                c5200n6 = c5200n;
                                c5155q3.m8525i0(c1889w2);
                                m8497O10 = c1889w2;
                                AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
                                if (i8 != 1) {
                                }
                                C1798C c1798c2 = c1860h05.f6661t;
                                int i352 = c5200n6.f20945e;
                                C5200n c5200n72 = c5200n6;
                                c1860h06 = c1860h05;
                                C3117N c3117n42 = c3117n;
                                C7735n c7735n32 = m13358a;
                                C7733l c7733l2 = new C7733l(new C1801D0(c1860h06, c3117n42, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c2, i352));
                                boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                                C2754g c2754g32 = c2754g;
                                m8524i8 = c5155q3.m8524i(c1860h06) | ((i342 <= 32 && c5155q3.m8520g(c5200n72)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g32);
                                m8497O11 = c5155q3.m8497O();
                                if (!m8524i8) {
                                }
                                C1814K c1814k2 = new C1814K(c1860h06, c10257p3, c5200n72, c2754g32, 0);
                                c5155q3.m8525i0(c1814k2);
                                m8497O11 = c1814k2;
                                InterfaceC7738q mo483j2 = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g32, c1860h06, c3117n42).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue2)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n42)).mo483j(c7733l2);
                                C1821N0 c1821n032 = c1821n0;
                                i25 = 0;
                                InterfaceC7738q m10275d22 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j2, new C1817L0(c1821n032, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a), new C1798C(c1860h06, i25));
                                if (z9) {
                                    i25 = 1;
                                }
                                if (i25 == 0) {
                                }
                                C5155q c5155q62 = c5155q;
                                m3900c(m10275d22, c3117n42, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n032, c5176b, interfaceC5186L, c7735n32, m10252a, m10275d, c7735n2, c1168c, c3117n42, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q62), c5155q62, 384);
                                c5155q4 = c5155q62;
                            }
                        } else {
                            c1860h03 = c1860h02;
                        }
                        z16 = true;
                        z17 = m8520g3 | z16;
                        Object m8497O192 = c5155q3.m8497O();
                        if (z17) {
                        }
                        c0900b = c0900b2;
                        c10257p3 = c10257p2;
                        interfaceC7738q2 = m10183b;
                        c1860h04 = c1860h03;
                        c1881s = new C1881s(c1860h04, m8571Z, c5177c2, c3117n2, c5200n3, null);
                        interfaceC5122Z = m8571Z;
                        c5177c3 = c5177c2;
                        c5155q3.m8525i0(c1881s);
                        AbstractC5157r.m8584g((InterfaceC5044e) c1881s, c5155q3, c0900b);
                        m8524i2 = c5155q3.m8524i(c1860h04);
                        m8497O5 = c5155q3.m8497O();
                        if (!m8524i2) {
                        }
                        m8497O5 = new C1798C(c1860h04, 1);
                        c5155q3.m8525i0(m8497O5);
                        SuspendPointerInputElement suspendPointerInputElement2 = new SuspendPointerInputElement(8675309, null, null, new C3151y((InterfaceC5042c) m8497O5, null), 6);
                        m8524i3 = c5155q3.m8524i(c1860h04) | (i32 == 16384) | (i31 == 2048) | c5155q3.m8524i(interfaceC5207u) | c5155q3.m8524i(c3117n2);
                        m8497O6 = c5155q3.m8497O();
                        if (m8524i3) {
                        }
                        InterfaceC5207u interfaceC5207u62 = interfaceC5207u;
                        i20 = i31;
                        interfaceC5207u2 = interfaceC5207u62;
                        i21 = i32;
                        C1806G c1806g2 = new C1806G(c1860h04, c10257p3, z9, c3117n2, interfaceC5207u2);
                        c5155q3.m8525i0(c1806g2);
                        m8497O6 = c1806g2;
                        InterfaceC5042c interfaceC5042c32 = (InterfaceC5042c) m8497O6;
                        if (z9) {
                        }
                        C0445e c0445e2 = c3117n2.f11181v;
                        C3115L c3115l2 = c3117n2.f11180u;
                        C3148v c3148v2 = new C3148v(c0445e2, c3115l2, null);
                        C0293j c0293j2 = AbstractC0276G.f900a;
                        m605j = AbstractC0277H.m605j(suspendPointerInputElement2.mo483j(new SuspendPointerInputElement(c0445e2, c3115l2, null, c3148v2, 4)), f6616b);
                        i22 = i19;
                        m8524i4 = c5155q3.m8524i(c1860h04) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                        m8497O7 = c5155q3.m8497O();
                        if (!m8524i4) {
                        }
                        m8497O7 = new C0139m(c1860h04, c5176b2, interfaceC5207u2, 4);
                        c5155q3.m8525i0(m8497O7);
                        InterfaceC7738q m10252a2 = AbstractC6092a.m10252a(c7735n, (InterfaceC5042c) m8497O7);
                        interfaceC1635q12 = interfaceC1635q1;
                        m8524i5 = c5155q3.m8524i(c1860h04) | (i20 == 2048) | c5155q3.m8520g(interfaceC1635q12) | c5155q3.m8524i(c3117n2) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                        Object m8497O202 = c5155q3.m8497O();
                        if (m8524i5) {
                        }
                        interfaceC5207u3 = interfaceC5207u2;
                        C5176B c5176b52 = c5176b2;
                        interfaceC7738q3 = interfaceC7738q2;
                        interfaceC7738q4 = m605j;
                        c5200n4 = c5200n;
                        i23 = i22;
                        c1804f = new C1804F(c1860h04, z9, interfaceC1635q12, c3117n2, c5176b52, interfaceC5207u3);
                        interfaceC1635q13 = interfaceC1635q12;
                        c5155q3.m8525i0(c1804f);
                        InterfaceC7738q m10275d3 = AbstractC6100a.m10275d(c7735n, (InterfaceC5042c) c1804f);
                        boolean z222 = interfaceC5186L instanceof C5208v;
                        C5184J c5184j42 = c5184j2;
                        m8524i6 = c5155q3.m8524i(c5184j42) | (i23 == 4) | (i20 == 2048) | c5155q3.m8522h(z222) | (i21 == 16384) | c5155q3.m8524i(c1860h04) | c5155q3.m8524i(interfaceC5207u3) | c5155q3.m8524i(c3117n2) | ((i17 <= 32 && c5155q3.m8520g(c5200n4)) || (i28 & 48) == 32);
                        m8497O8 = c5155q3.m8497O();
                        if (m8524i6) {
                        }
                        C3117N c3117n32 = c3117n2;
                        c5200n5 = c5200n4;
                        z18 = true;
                        InterfaceC5207u interfaceC5207u82 = interfaceC5207u3;
                        C1860h0 c1860h082 = c1860h04;
                        C1812J c1812j2 = new C1812J(c5184j42, c5176b, z9, z222, c5200n5, c1860h082, interfaceC5207u82, c3117n32, c10257p3);
                        c5176b3 = c5176b;
                        c1860h04 = c1860h082;
                        interfaceC5207u3 = interfaceC5207u82;
                        c3117n = c3117n32;
                        c5155q3.m8525i0(c1812j2);
                        m8497O8 = c1812j2;
                        InterfaceC7738q m5612a2 = AbstractC3225m.m5612a(c7735n, z18, (InterfaceC5042c) m8497O8);
                        if (z9) {
                        }
                        i24 = i17;
                        z19 = false;
                        float f822 = AbstractC1894y0.f6831a;
                        if (!z19) {
                        }
                        m8524i7 = c5155q3.m8524i(c3117n);
                        m8497O9 = c5155q3.m8497O();
                        if (!m8524i7) {
                        }
                        m8497O9 = new C1885u(c3117n, 0);
                        c5155q3.m8525i0(m8497O9);
                        AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
                        C5177C c5177c522 = c5177c3;
                        boolean m8524i1022 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c522) | (i23 != 4);
                        int i3422 = i24;
                        z20 = m8524i1022 | ((i3422 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
                        m8497O10 = c5155q3.m8497O();
                        if (z20) {
                        }
                        C1889w c1889w22 = new C1889w(c1860h04, c5177c522, c5176b3, c5200n, 0);
                        c1860h05 = c1860h04;
                        c5200n6 = c5200n;
                        c5155q3.m8525i0(c1889w22);
                        m8497O10 = c1889w22;
                        AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
                        if (i8 != 1) {
                        }
                        C1798C c1798c22 = c1860h05.f6661t;
                        int i3522 = c5200n6.f20945e;
                        C5200n c5200n722 = c5200n6;
                        c1860h06 = c1860h05;
                        C3117N c3117n422 = c3117n;
                        C7735n c7735n322 = m13358a;
                        C7733l c7733l22 = new C7733l(new C1801D0(c1860h06, c3117n422, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c22, i3522));
                        boolean booleanValue22 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                        C2754g c2754g322 = c2754g;
                        m8524i8 = c5155q3.m8524i(c1860h06) | ((i3422 <= 32 && c5155q3.m8520g(c5200n722)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g322);
                        m8497O11 = c5155q3.m8497O();
                        if (!m8524i8) {
                        }
                        C1814K c1814k22 = new C1814K(c1860h06, c10257p3, c5200n722, c2754g322, 0);
                        c5155q3.m8525i0(c1814k22);
                        m8497O11 = c1814k22;
                        InterfaceC7738q mo483j22 = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g322, c1860h06, c3117n422).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue22)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n422)).mo483j(c7733l22);
                        C1821N0 c1821n0322 = c1821n0;
                        i25 = 0;
                        InterfaceC7738q m10275d222 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j22, new C1817L0(c1821n0322, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a2), new C1798C(c1860h06, i25));
                        if (z9) {
                        }
                        if (i25 == 0) {
                        }
                        C5155q c5155q622 = c5155q;
                        m3900c(m10275d222, c3117n422, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n0322, c5176b, interfaceC5186L, c7735n322, m10252a2, m10275d3, c7735n2, c1168c, c3117n422, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q622), c5155q622, 384);
                        c5155q4 = c5155q622;
                    }
                } else {
                    c5200n2 = c5200n;
                }
                i18 = i33;
                if ((i28 & 48) != 32) {
                    z14 = false;
                    m8524i = m8524i9 | z14 | c5155q2.m8524i(interfaceC5207u5) | c5155q2.m8524i(c10207e) | c5155q2.m8524i(c1168c2) | c5155q2.m8524i(c3117n2);
                    Object m8497O182 = c5155q2.m8497O();
                    if (m8524i) {
                    }
                    c5155q3 = c5155q2;
                    c10257p2 = c10257p5;
                    interfaceC10248g = interfaceC10248g2;
                    c1860h02 = c1860h07;
                    c5200n3 = c5200n2;
                    c1821n0 = c1821n02;
                    c5177c2 = c5177c;
                    c5184j2 = c5184j3;
                    c2754g = c2754g2;
                    i19 = i18;
                    c0013n2 = c0013n;
                    c1802e = new C1802E(c1860h02, z9, c5177c2, c5176b, c5200n3, interfaceC5207u5, c3117n2, c10207e, c1168c2);
                    c5176b2 = c5176b;
                    c3117n2 = c3117n2;
                    z15 = z9;
                    c1168c = c1168c2;
                    interfaceC5207u = interfaceC5207u5;
                    c5155q3.m8525i0(c1802e);
                    InterfaceC7738q m10183b2 = AbstractC6070f.m10183b(AbstractC6093a.m10258c(AbstractC6093a.m10257b(c7735n, c10257p2), (InterfaceC5042c) c1802e), z15, c0013n2);
                    InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(Boolean.valueOf(z15), c5155q3);
                    C0900B c0900b22 = C0900B.f3255a;
                    boolean m8520g32 = c5155q3.m8520g(m8571Z2) | c5155q3.m8524i(c1860h02) | c5155q3.m8524i(c5177c2) | c5155q3.m8524i(c3117n2);
                    if (i17 > 32) {
                    }
                    c1860h03 = c1860h02;
                    if ((i28 & 48) != 32) {
                    }
                    z16 = true;
                    z17 = m8520g32 | z16;
                    Object m8497O1922 = c5155q3.m8497O();
                    if (z17) {
                    }
                    c0900b = c0900b22;
                    c10257p3 = c10257p2;
                    interfaceC7738q2 = m10183b2;
                    c1860h04 = c1860h03;
                    c1881s = new C1881s(c1860h04, m8571Z2, c5177c2, c3117n2, c5200n3, null);
                    interfaceC5122Z = m8571Z2;
                    c5177c3 = c5177c2;
                    c5155q3.m8525i0(c1881s);
                    AbstractC5157r.m8584g((InterfaceC5044e) c1881s, c5155q3, c0900b);
                    m8524i2 = c5155q3.m8524i(c1860h04);
                    m8497O5 = c5155q3.m8497O();
                    if (!m8524i2) {
                    }
                    m8497O5 = new C1798C(c1860h04, 1);
                    c5155q3.m8525i0(m8497O5);
                    SuspendPointerInputElement suspendPointerInputElement22 = new SuspendPointerInputElement(8675309, null, null, new C3151y((InterfaceC5042c) m8497O5, null), 6);
                    m8524i3 = c5155q3.m8524i(c1860h04) | (i32 == 16384) | (i31 == 2048) | c5155q3.m8524i(interfaceC5207u) | c5155q3.m8524i(c3117n2);
                    m8497O6 = c5155q3.m8497O();
                    if (m8524i3) {
                    }
                    InterfaceC5207u interfaceC5207u622 = interfaceC5207u;
                    i20 = i31;
                    interfaceC5207u2 = interfaceC5207u622;
                    i21 = i32;
                    C1806G c1806g22 = new C1806G(c1860h04, c10257p3, z9, c3117n2, interfaceC5207u2);
                    c5155q3.m8525i0(c1806g22);
                    m8497O6 = c1806g22;
                    InterfaceC5042c interfaceC5042c322 = (InterfaceC5042c) m8497O6;
                    if (z9) {
                    }
                    C0445e c0445e22 = c3117n2.f11181v;
                    C3115L c3115l22 = c3117n2.f11180u;
                    C3148v c3148v22 = new C3148v(c0445e22, c3115l22, null);
                    C0293j c0293j22 = AbstractC0276G.f900a;
                    m605j = AbstractC0277H.m605j(suspendPointerInputElement22.mo483j(new SuspendPointerInputElement(c0445e22, c3115l22, null, c3148v22, 4)), f6616b);
                    i22 = i19;
                    m8524i4 = c5155q3.m8524i(c1860h04) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                    m8497O7 = c5155q3.m8497O();
                    if (!m8524i4) {
                    }
                    m8497O7 = new C0139m(c1860h04, c5176b2, interfaceC5207u2, 4);
                    c5155q3.m8525i0(m8497O7);
                    InterfaceC7738q m10252a22 = AbstractC6092a.m10252a(c7735n, (InterfaceC5042c) m8497O7);
                    interfaceC1635q12 = interfaceC1635q1;
                    m8524i5 = c5155q3.m8524i(c1860h04) | (i20 == 2048) | c5155q3.m8520g(interfaceC1635q12) | c5155q3.m8524i(c3117n2) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                    Object m8497O2022 = c5155q3.m8497O();
                    if (m8524i5) {
                    }
                    interfaceC5207u3 = interfaceC5207u2;
                    C5176B c5176b522 = c5176b2;
                    interfaceC7738q3 = interfaceC7738q2;
                    interfaceC7738q4 = m605j;
                    c5200n4 = c5200n;
                    i23 = i22;
                    c1804f = new C1804F(c1860h04, z9, interfaceC1635q12, c3117n2, c5176b522, interfaceC5207u3);
                    interfaceC1635q13 = interfaceC1635q12;
                    c5155q3.m8525i0(c1804f);
                    InterfaceC7738q m10275d32 = AbstractC6100a.m10275d(c7735n, (InterfaceC5042c) c1804f);
                    boolean z2222 = interfaceC5186L instanceof C5208v;
                    C5184J c5184j422 = c5184j2;
                    m8524i6 = c5155q3.m8524i(c5184j422) | (i23 == 4) | (i20 == 2048) | c5155q3.m8522h(z2222) | (i21 == 16384) | c5155q3.m8524i(c1860h04) | c5155q3.m8524i(interfaceC5207u3) | c5155q3.m8524i(c3117n2) | ((i17 <= 32 && c5155q3.m8520g(c5200n4)) || (i28 & 48) == 32);
                    m8497O8 = c5155q3.m8497O();
                    if (m8524i6) {
                    }
                    C3117N c3117n322 = c3117n2;
                    c5200n5 = c5200n4;
                    z18 = true;
                    InterfaceC5207u interfaceC5207u822 = interfaceC5207u3;
                    C1860h0 c1860h0822 = c1860h04;
                    C1812J c1812j22 = new C1812J(c5184j422, c5176b, z9, z2222, c5200n5, c1860h0822, interfaceC5207u822, c3117n322, c10257p3);
                    c5176b3 = c5176b;
                    c1860h04 = c1860h0822;
                    interfaceC5207u3 = interfaceC5207u822;
                    c3117n = c3117n322;
                    c5155q3.m8525i0(c1812j22);
                    m8497O8 = c1812j22;
                    InterfaceC7738q m5612a22 = AbstractC3225m.m5612a(c7735n, z18, (InterfaceC5042c) m8497O8);
                    if (z9) {
                    }
                    i24 = i17;
                    z19 = false;
                    float f8222 = AbstractC1894y0.f6831a;
                    if (!z19) {
                    }
                    m8524i7 = c5155q3.m8524i(c3117n);
                    m8497O9 = c5155q3.m8497O();
                    if (!m8524i7) {
                    }
                    m8497O9 = new C1885u(c3117n, 0);
                    c5155q3.m8525i0(m8497O9);
                    AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
                    C5177C c5177c5222 = c5177c3;
                    boolean m8524i10222 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c5222) | (i23 != 4);
                    int i34222 = i24;
                    z20 = m8524i10222 | ((i34222 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
                    m8497O10 = c5155q3.m8497O();
                    if (z20) {
                    }
                    C1889w c1889w222 = new C1889w(c1860h04, c5177c5222, c5176b3, c5200n, 0);
                    c1860h05 = c1860h04;
                    c5200n6 = c5200n;
                    c5155q3.m8525i0(c1889w222);
                    m8497O10 = c1889w222;
                    AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
                    if (i8 != 1) {
                    }
                    C1798C c1798c222 = c1860h05.f6661t;
                    int i35222 = c5200n6.f20945e;
                    C5200n c5200n7222 = c5200n6;
                    c1860h06 = c1860h05;
                    C3117N c3117n4222 = c3117n;
                    C7735n c7735n3222 = m13358a;
                    C7733l c7733l222 = new C7733l(new C1801D0(c1860h06, c3117n4222, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c222, i35222));
                    boolean booleanValue222 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2754g c2754g3222 = c2754g;
                    m8524i8 = c5155q3.m8524i(c1860h06) | ((i34222 <= 32 && c5155q3.m8520g(c5200n7222)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g3222);
                    m8497O11 = c5155q3.m8497O();
                    if (!m8524i8) {
                    }
                    C1814K c1814k222 = new C1814K(c1860h06, c10257p3, c5200n7222, c2754g3222, 0);
                    c5155q3.m8525i0(c1814k222);
                    m8497O11 = c1814k222;
                    InterfaceC7738q mo483j222 = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g3222, c1860h06, c3117n4222).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue222)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n4222)).mo483j(c7733l222);
                    C1821N0 c1821n03222 = c1821n0;
                    i25 = 0;
                    InterfaceC7738q m10275d2222 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j222, new C1817L0(c1821n03222, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a22), new C1798C(c1860h06, i25));
                    if (z9) {
                    }
                    if (i25 == 0) {
                    }
                    C5155q c5155q6222 = c5155q;
                    m3900c(m10275d2222, c3117n4222, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n03222, c5176b, interfaceC5186L, c7735n3222, m10252a22, m10275d32, c7735n2, c1168c, c3117n4222, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q6222), c5155q6222, 384);
                    c5155q4 = c5155q6222;
                }
                z14 = true;
                m8524i = m8524i9 | z14 | c5155q2.m8524i(interfaceC5207u5) | c5155q2.m8524i(c10207e) | c5155q2.m8524i(c1168c2) | c5155q2.m8524i(c3117n2);
                Object m8497O1822 = c5155q2.m8497O();
                if (m8524i) {
                }
                c5155q3 = c5155q2;
                c10257p2 = c10257p5;
                interfaceC10248g = interfaceC10248g2;
                c1860h02 = c1860h07;
                c5200n3 = c5200n2;
                c1821n0 = c1821n02;
                c5177c2 = c5177c;
                c5184j2 = c5184j3;
                c2754g = c2754g2;
                i19 = i18;
                c0013n2 = c0013n;
                c1802e = new C1802E(c1860h02, z9, c5177c2, c5176b, c5200n3, interfaceC5207u5, c3117n2, c10207e, c1168c2);
                c5176b2 = c5176b;
                c3117n2 = c3117n2;
                z15 = z9;
                c1168c = c1168c2;
                interfaceC5207u = interfaceC5207u5;
                c5155q3.m8525i0(c1802e);
                InterfaceC7738q m10183b22 = AbstractC6070f.m10183b(AbstractC6093a.m10258c(AbstractC6093a.m10257b(c7735n, c10257p2), (InterfaceC5042c) c1802e), z15, c0013n2);
                InterfaceC5122Z m8571Z22 = AbstractC5157r.m8571Z(Boolean.valueOf(z15), c5155q3);
                C0900B c0900b222 = C0900B.f3255a;
                boolean m8520g322 = c5155q3.m8520g(m8571Z22) | c5155q3.m8524i(c1860h02) | c5155q3.m8524i(c5177c2) | c5155q3.m8524i(c3117n2);
                if (i17 > 32) {
                }
                c1860h03 = c1860h02;
                if ((i28 & 48) != 32) {
                }
                z16 = true;
                z17 = m8520g322 | z16;
                Object m8497O19222 = c5155q3.m8497O();
                if (z17) {
                }
                c0900b = c0900b222;
                c10257p3 = c10257p2;
                interfaceC7738q2 = m10183b22;
                c1860h04 = c1860h03;
                c1881s = new C1881s(c1860h04, m8571Z22, c5177c2, c3117n2, c5200n3, null);
                interfaceC5122Z = m8571Z22;
                c5177c3 = c5177c2;
                c5155q3.m8525i0(c1881s);
                AbstractC5157r.m8584g((InterfaceC5044e) c1881s, c5155q3, c0900b);
                m8524i2 = c5155q3.m8524i(c1860h04);
                m8497O5 = c5155q3.m8497O();
                if (!m8524i2) {
                }
                m8497O5 = new C1798C(c1860h04, 1);
                c5155q3.m8525i0(m8497O5);
                SuspendPointerInputElement suspendPointerInputElement222 = new SuspendPointerInputElement(8675309, null, null, new C3151y((InterfaceC5042c) m8497O5, null), 6);
                m8524i3 = c5155q3.m8524i(c1860h04) | (i32 == 16384) | (i31 == 2048) | c5155q3.m8524i(interfaceC5207u) | c5155q3.m8524i(c3117n2);
                m8497O6 = c5155q3.m8497O();
                if (m8524i3) {
                }
                InterfaceC5207u interfaceC5207u6222 = interfaceC5207u;
                i20 = i31;
                interfaceC5207u2 = interfaceC5207u6222;
                i21 = i32;
                C1806G c1806g222 = new C1806G(c1860h04, c10257p3, z9, c3117n2, interfaceC5207u2);
                c5155q3.m8525i0(c1806g222);
                m8497O6 = c1806g222;
                InterfaceC5042c interfaceC5042c3222 = (InterfaceC5042c) m8497O6;
                if (z9) {
                }
                C0445e c0445e222 = c3117n2.f11181v;
                C3115L c3115l222 = c3117n2.f11180u;
                C3148v c3148v222 = new C3148v(c0445e222, c3115l222, null);
                C0293j c0293j222 = AbstractC0276G.f900a;
                m605j = AbstractC0277H.m605j(suspendPointerInputElement222.mo483j(new SuspendPointerInputElement(c0445e222, c3115l222, null, c3148v222, 4)), f6616b);
                i22 = i19;
                m8524i4 = c5155q3.m8524i(c1860h04) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                m8497O7 = c5155q3.m8497O();
                if (!m8524i4) {
                }
                m8497O7 = new C0139m(c1860h04, c5176b2, interfaceC5207u2, 4);
                c5155q3.m8525i0(m8497O7);
                InterfaceC7738q m10252a222 = AbstractC6092a.m10252a(c7735n, (InterfaceC5042c) m8497O7);
                interfaceC1635q12 = interfaceC1635q1;
                m8524i5 = c5155q3.m8524i(c1860h04) | (i20 == 2048) | c5155q3.m8520g(interfaceC1635q12) | c5155q3.m8524i(c3117n2) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
                Object m8497O20222 = c5155q3.m8497O();
                if (m8524i5) {
                }
                interfaceC5207u3 = interfaceC5207u2;
                C5176B c5176b5222 = c5176b2;
                interfaceC7738q3 = interfaceC7738q2;
                interfaceC7738q4 = m605j;
                c5200n4 = c5200n;
                i23 = i22;
                c1804f = new C1804F(c1860h04, z9, interfaceC1635q12, c3117n2, c5176b5222, interfaceC5207u3);
                interfaceC1635q13 = interfaceC1635q12;
                c5155q3.m8525i0(c1804f);
                InterfaceC7738q m10275d322 = AbstractC6100a.m10275d(c7735n, (InterfaceC5042c) c1804f);
                boolean z22222 = interfaceC5186L instanceof C5208v;
                C5184J c5184j4222 = c5184j2;
                m8524i6 = c5155q3.m8524i(c5184j4222) | (i23 == 4) | (i20 == 2048) | c5155q3.m8522h(z22222) | (i21 == 16384) | c5155q3.m8524i(c1860h04) | c5155q3.m8524i(interfaceC5207u3) | c5155q3.m8524i(c3117n2) | ((i17 <= 32 && c5155q3.m8520g(c5200n4)) || (i28 & 48) == 32);
                m8497O8 = c5155q3.m8497O();
                if (m8524i6) {
                }
                C3117N c3117n3222 = c3117n2;
                c5200n5 = c5200n4;
                z18 = true;
                InterfaceC5207u interfaceC5207u8222 = interfaceC5207u3;
                C1860h0 c1860h08222 = c1860h04;
                C1812J c1812j222 = new C1812J(c5184j4222, c5176b, z9, z22222, c5200n5, c1860h08222, interfaceC5207u8222, c3117n3222, c10257p3);
                c5176b3 = c5176b;
                c1860h04 = c1860h08222;
                interfaceC5207u3 = interfaceC5207u8222;
                c3117n = c3117n3222;
                c5155q3.m8525i0(c1812j222);
                m8497O8 = c1812j222;
                InterfaceC7738q m5612a222 = AbstractC3225m.m5612a(c7735n, z18, (InterfaceC5042c) m8497O8);
                if (z9) {
                }
                i24 = i17;
                z19 = false;
                float f82222 = AbstractC1894y0.f6831a;
                if (!z19) {
                }
                m8524i7 = c5155q3.m8524i(c3117n);
                m8497O9 = c5155q3.m8497O();
                if (!m8524i7) {
                }
                m8497O9 = new C1885u(c3117n, 0);
                c5155q3.m8525i0(m8497O9);
                AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
                C5177C c5177c52222 = c5177c3;
                boolean m8524i102222 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c52222) | (i23 != 4);
                int i342222 = i24;
                z20 = m8524i102222 | ((i342222 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
                m8497O10 = c5155q3.m8497O();
                if (z20) {
                }
                C1889w c1889w2222 = new C1889w(c1860h04, c5177c52222, c5176b3, c5200n, 0);
                c1860h05 = c1860h04;
                c5200n6 = c5200n;
                c5155q3.m8525i0(c1889w2222);
                m8497O10 = c1889w2222;
                AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
                if (i8 != 1) {
                }
                C1798C c1798c2222 = c1860h05.f6661t;
                int i352222 = c5200n6.f20945e;
                C5200n c5200n72222 = c5200n6;
                c1860h06 = c1860h05;
                C3117N c3117n42222 = c3117n;
                C7735n c7735n32222 = m13358a;
                C7733l c7733l2222 = new C7733l(new C1801D0(c1860h06, c3117n42222, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c2222, i352222));
                boolean booleanValue2222 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                C2754g c2754g32222 = c2754g;
                m8524i8 = c5155q3.m8524i(c1860h06) | ((i342222 <= 32 && c5155q3.m8520g(c5200n72222)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g32222);
                m8497O11 = c5155q3.m8497O();
                if (!m8524i8) {
                }
                C1814K c1814k2222 = new C1814K(c1860h06, c10257p3, c5200n72222, c2754g32222, 0);
                c5155q3.m8525i0(c1814k2222);
                m8497O11 = c1814k2222;
                InterfaceC7738q mo483j2222 = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g32222, c1860h06, c3117n42222).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue2222)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n42222)).mo483j(c7733l2222);
                C1821N0 c1821n032222 = c1821n0;
                i25 = 0;
                InterfaceC7738q m10275d22222 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j2222, new C1817L0(c1821n032222, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a222), new C1798C(c1860h06, i25));
                if (z9) {
                }
                if (i25 == 0) {
                }
                C5155q c5155q62222 = c5155q;
                m3900c(m10275d22222, c3117n42222, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n032222, c5176b, interfaceC5186L, c7735n32222, m10252a222, m10275d322, c7735n2, c1168c, c3117n42222, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q62222), c5155q62222, 384);
                c5155q4 = c5155q62222;
            }
            z12 = false;
            if (c3616l4 != null) {
            }
            if (z13) {
            }
            C5197k c5197k22 = (C5197k) c2770w.f9799o;
            c5197k22.f20936d = -1;
            c5197k22.f20937e = -1;
            m8653a = C5176B.m8653a(c5176b, null, 0L, 3);
            C5176B c5176b42 = (C5176B) c2770w.f9798n;
            c2770w.f9798n = m8653a;
            if (c5183i != null) {
            }
            m8497O = c5155q5.m8497O();
            c5112u2 = c5112u;
            if (m8497O == c5112u2) {
            }
            c1840x0 = (C1840X0) m8497O;
            long currentTimeMillis2 = System.currentTimeMillis();
            if (!c1840x0.f6585e) {
            }
            c1840x0.f6584d = Long.valueOf(currentTimeMillis2);
            c1840x0.m3893a(c5176b);
            m8497O2 = c5155q.m8497O();
            if (m8497O2 != c5112u2) {
            }
            C3117N c3117n22 = (C3117N) m8497O2;
            InterfaceC5207u interfaceC5207u52 = c5184j3.f20899b;
            c3117n22.f11161b = interfaceC5207u52;
            c3117n22.f11165f = interfaceC5186L;
            c3117n22.f11162c = c1860h07.f6661t;
            c3117n22.f11163d = c1860h07;
            c3117n22.f11164e.setValue(c5176b);
            c3117n22.f11166g = (InterfaceC1640s0) c5155q2.m8530l(AbstractC1652w0.f5724d);
            c3117n22.f11167h = (InterfaceC1602f1) c5155q2.m8530l(AbstractC1652w0.f5735o);
            c3117n22.f11168i = (InterfaceC11884a) c5155q2.m8530l(AbstractC1652w0.f5730j);
            C10257p c10257p52 = c10257p;
            c3117n22.f11169j = c10257p52;
            c3117n22.f11170k.setValue(true);
            c3117n22.f11171l.setValue(Boolean.valueOf(z9));
            m8497O3 = c5155q2.m8497O();
            if (m8497O3 == c5112u2) {
            }
            C10207e c10207e2 = ((C5171y) m8497O3).f20858m;
            m8497O4 = c5155q2.m8497O();
            if (m8497O4 == c5112u2) {
            }
            C1168c c1168c22 = (C1168c) m8497O4;
            c7735n = C7735n.f31624m;
            int i312 = i28 & 7168;
            int i322 = i28 & 57344;
            int i332 = i16;
            boolean m8524i92 = c5155q2.m8524i(c1860h07) | (i312 != 2048) | (i322 != 16384) | c5155q2.m8524i(c5177c) | (i332 != 4);
            i17 = (i28 & 112) ^ 48;
            if (i17 <= 32) {
            }
            i18 = i332;
            if ((i28 & 48) != 32) {
            }
            z14 = true;
            m8524i = m8524i92 | z14 | c5155q2.m8524i(interfaceC5207u52) | c5155q2.m8524i(c10207e2) | c5155q2.m8524i(c1168c22) | c5155q2.m8524i(c3117n22);
            Object m8497O18222 = c5155q2.m8497O();
            if (m8524i) {
            }
            c5155q3 = c5155q2;
            c10257p2 = c10257p52;
            interfaceC10248g = interfaceC10248g2;
            c1860h02 = c1860h07;
            c5200n3 = c5200n2;
            c1821n0 = c1821n02;
            c5177c2 = c5177c;
            c5184j2 = c5184j3;
            c2754g = c2754g2;
            i19 = i18;
            c0013n2 = c0013n;
            c1802e = new C1802E(c1860h02, z9, c5177c2, c5176b, c5200n3, interfaceC5207u52, c3117n22, c10207e2, c1168c22);
            c5176b2 = c5176b;
            c3117n22 = c3117n22;
            z15 = z9;
            c1168c = c1168c22;
            interfaceC5207u = interfaceC5207u52;
            c5155q3.m8525i0(c1802e);
            InterfaceC7738q m10183b222 = AbstractC6070f.m10183b(AbstractC6093a.m10258c(AbstractC6093a.m10257b(c7735n, c10257p2), (InterfaceC5042c) c1802e), z15, c0013n2);
            InterfaceC5122Z m8571Z222 = AbstractC5157r.m8571Z(Boolean.valueOf(z15), c5155q3);
            C0900B c0900b2222 = C0900B.f3255a;
            boolean m8520g3222 = c5155q3.m8520g(m8571Z222) | c5155q3.m8524i(c1860h02) | c5155q3.m8524i(c5177c2) | c5155q3.m8524i(c3117n22);
            if (i17 > 32) {
            }
            c1860h03 = c1860h02;
            if ((i28 & 48) != 32) {
            }
            z16 = true;
            z17 = m8520g3222 | z16;
            Object m8497O192222 = c5155q3.m8497O();
            if (z17) {
            }
            c0900b = c0900b2222;
            c10257p3 = c10257p2;
            interfaceC7738q2 = m10183b222;
            c1860h04 = c1860h03;
            c1881s = new C1881s(c1860h04, m8571Z222, c5177c2, c3117n22, c5200n3, null);
            interfaceC5122Z = m8571Z222;
            c5177c3 = c5177c2;
            c5155q3.m8525i0(c1881s);
            AbstractC5157r.m8584g((InterfaceC5044e) c1881s, c5155q3, c0900b);
            m8524i2 = c5155q3.m8524i(c1860h04);
            m8497O5 = c5155q3.m8497O();
            if (!m8524i2) {
            }
            m8497O5 = new C1798C(c1860h04, 1);
            c5155q3.m8525i0(m8497O5);
            SuspendPointerInputElement suspendPointerInputElement2222 = new SuspendPointerInputElement(8675309, null, null, new C3151y((InterfaceC5042c) m8497O5, null), 6);
            m8524i3 = c5155q3.m8524i(c1860h04) | (i322 == 16384) | (i312 == 2048) | c5155q3.m8524i(interfaceC5207u) | c5155q3.m8524i(c3117n22);
            m8497O6 = c5155q3.m8497O();
            if (m8524i3) {
            }
            InterfaceC5207u interfaceC5207u62222 = interfaceC5207u;
            i20 = i312;
            interfaceC5207u2 = interfaceC5207u62222;
            i21 = i322;
            C1806G c1806g2222 = new C1806G(c1860h04, c10257p3, z9, c3117n22, interfaceC5207u2);
            c5155q3.m8525i0(c1806g2222);
            m8497O6 = c1806g2222;
            InterfaceC5042c interfaceC5042c32222 = (InterfaceC5042c) m8497O6;
            if (z9) {
            }
            C0445e c0445e2222 = c3117n22.f11181v;
            C3115L c3115l2222 = c3117n22.f11180u;
            C3148v c3148v2222 = new C3148v(c0445e2222, c3115l2222, null);
            C0293j c0293j2222 = AbstractC0276G.f900a;
            m605j = AbstractC0277H.m605j(suspendPointerInputElement2222.mo483j(new SuspendPointerInputElement(c0445e2222, c3115l2222, null, c3148v2222, 4)), f6616b);
            i22 = i19;
            m8524i4 = c5155q3.m8524i(c1860h04) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
            m8497O7 = c5155q3.m8497O();
            if (!m8524i4) {
            }
            m8497O7 = new C0139m(c1860h04, c5176b2, interfaceC5207u2, 4);
            c5155q3.m8525i0(m8497O7);
            InterfaceC7738q m10252a2222 = AbstractC6092a.m10252a(c7735n, (InterfaceC5042c) m8497O7);
            interfaceC1635q12 = interfaceC1635q1;
            m8524i5 = c5155q3.m8524i(c1860h04) | (i20 == 2048) | c5155q3.m8520g(interfaceC1635q12) | c5155q3.m8524i(c3117n22) | (i22 == 4) | c5155q3.m8524i(interfaceC5207u2);
            Object m8497O202222 = c5155q3.m8497O();
            if (m8524i5) {
            }
            interfaceC5207u3 = interfaceC5207u2;
            C5176B c5176b52222 = c5176b2;
            interfaceC7738q3 = interfaceC7738q2;
            interfaceC7738q4 = m605j;
            c5200n4 = c5200n;
            i23 = i22;
            c1804f = new C1804F(c1860h04, z9, interfaceC1635q12, c3117n22, c5176b52222, interfaceC5207u3);
            interfaceC1635q13 = interfaceC1635q12;
            c5155q3.m8525i0(c1804f);
            InterfaceC7738q m10275d3222 = AbstractC6100a.m10275d(c7735n, (InterfaceC5042c) c1804f);
            boolean z222222 = interfaceC5186L instanceof C5208v;
            C5184J c5184j42222 = c5184j2;
            m8524i6 = c5155q3.m8524i(c5184j42222) | (i23 == 4) | (i20 == 2048) | c5155q3.m8522h(z222222) | (i21 == 16384) | c5155q3.m8524i(c1860h04) | c5155q3.m8524i(interfaceC5207u3) | c5155q3.m8524i(c3117n22) | ((i17 <= 32 && c5155q3.m8520g(c5200n4)) || (i28 & 48) == 32);
            m8497O8 = c5155q3.m8497O();
            if (m8524i6) {
            }
            C3117N c3117n32222 = c3117n22;
            c5200n5 = c5200n4;
            z18 = true;
            InterfaceC5207u interfaceC5207u82222 = interfaceC5207u3;
            C1860h0 c1860h082222 = c1860h04;
            C1812J c1812j2222 = new C1812J(c5184j42222, c5176b, z9, z222222, c5200n5, c1860h082222, interfaceC5207u82222, c3117n32222, c10257p3);
            c5176b3 = c5176b;
            c1860h04 = c1860h082222;
            interfaceC5207u3 = interfaceC5207u82222;
            c3117n = c3117n32222;
            c5155q3.m8525i0(c1812j2222);
            m8497O8 = c1812j2222;
            InterfaceC7738q m5612a2222 = AbstractC3225m.m5612a(c7735n, z18, (InterfaceC5042c) m8497O8);
            if (z9) {
            }
            i24 = i17;
            z19 = false;
            float f822222 = AbstractC1894y0.f6831a;
            if (!z19) {
            }
            m8524i7 = c5155q3.m8524i(c3117n);
            m8497O9 = c5155q3.m8497O();
            if (!m8524i7) {
            }
            m8497O9 = new C1885u(c3117n, 0);
            c5155q3.m8525i0(m8497O9);
            AbstractC5157r.m8576c(c3117n, (InterfaceC5042c) m8497O9, c5155q3);
            C5177C c5177c522222 = c5177c3;
            boolean m8524i1022222 = c5155q3.m8524i(c1860h04) | c5155q3.m8524i(c5177c522222) | (i23 != 4);
            int i3422222 = i24;
            z20 = m8524i1022222 | ((i3422222 <= 32 && c5155q3.m8520g(c5200n5)) || (i28 & 48) == 32);
            m8497O10 = c5155q3.m8497O();
            if (z20) {
            }
            C1889w c1889w22222 = new C1889w(c1860h04, c5177c522222, c5176b3, c5200n, 0);
            c1860h05 = c1860h04;
            c5200n6 = c5200n;
            c5155q3.m8525i0(c1889w22222);
            m8497O10 = c1889w22222;
            AbstractC5157r.m8576c(c5200n6, (InterfaceC5042c) m8497O10, c5155q3);
            if (i8 != 1) {
            }
            C1798C c1798c22222 = c1860h05.f6661t;
            int i3522222 = c5200n6.f20945e;
            C5200n c5200n722222 = c5200n6;
            c1860h06 = c1860h05;
            C3117N c3117n422222 = c3117n;
            C7735n c7735n322222 = m13358a;
            C7733l c7733l22222 = new C7733l(new C1801D0(c1860h06, c3117n422222, c5176b, true, z23, interfaceC5207u3, c1840x0, c1798c22222, i3522222));
            boolean booleanValue22222 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C2754g c2754g322222 = c2754g;
            m8524i8 = c5155q3.m8524i(c1860h06) | ((i3422222 <= 32 && c5155q3.m8520g(c5200n722222)) || (i28 & 48) == 32) | c5155q3.m8524i(c2754g322222);
            m8497O11 = c5155q3.m8497O();
            if (!m8524i8) {
            }
            C1814K c1814k22222 = new C1814K(c1860h06, c10257p3, c5200n722222, c2754g322222, 0);
            c5155q3.m8525i0(c1814k22222);
            m8497O11 = c1814k22222;
            InterfaceC7738q mo483j22222 = AbstractC6097a.m10269b(AbstractC6097a.m10269b(AbstractC6089a.m10246a(interfaceC7738q, c2754g322222, c1860h06, c3117n422222).mo483j(AbstractC6088a.m10245a((InterfaceC5040a) m8497O11, booleanValue22222)).mo483j(interfaceC7738q3), new C0513u(interfaceC10248g, 7, c1860h06)), new C0513u(c1860h06, 5, c3117n422222)).mo483j(c7733l22222);
            C1821N0 c1821n0322222 = c1821n0;
            i25 = 0;
            InterfaceC7738q m10275d222222 = AbstractC6100a.m10275d(AbstractC7739r.m13358a(mo483j22222, new C1817L0(c1821n0322222, z9, c0013n)).mo483j(interfaceC7738q4).mo483j(m5612a2222), new C1798C(c1860h06, i25));
            if (z9) {
            }
            if (i25 == 0) {
            }
            C5155q c5155q622222 = c5155q;
            m3900c(m10275d222222, c3117n422222, AbstractC6929b.m12224b(-374338080, new C1794A(c6928a, c1860h06, c3617m, i9, i8, c1821n0322222, c5176b, interfaceC5186L, c7735n322222, m10252a2222, m10275d3222, c7735n2, c1168c, c3117n422222, i25, interfaceC5042c2, interfaceC5207u3, interfaceC6447b2), c5155q622222), c5155q622222, 384);
            c5155q4 = c5155q622222;
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1796B(c5176b, interfaceC5042c, interfaceC7738q, c3617m, interfaceC5186L, interfaceC5042c2, c0013n, c10525d0, z8, i8, i9, c5200n, c1856f0, z9, c6928a, i10, i11);
        }
    }

    /* renamed from: c */
    public static final void m3900c(InterfaceC7738q interfaceC7738q, C3117N c3117n, C6928a c6928a, C5155q c5155q, int i8) {
        c5155q.m8509a0(-20551815);
        int i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8 | (c5155q.m8524i(c3117n) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, true);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            m3898a(c3117n, c6928a, c5155q, (i9 >> 3) & 126);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0150x(interfaceC7738q, c3117n, c6928a, i8, 2);
        }
    }

    /* renamed from: d */
    public static final void m3901d(C3117N c3117n, C5155q c5155q, int i8) {
        int i9 = 1;
        int i10 = 0;
        int i11 = 3;
        c5155q.m8509a0(-1436003720);
        if ((((c5155q.m8524i(c3117n) ? 4 : 2) | i8) & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C1860h0 c1860h0 = c3117n.f11163d;
            if (c1860h0 != null && ((Boolean) c1860h0.f6656o.getValue()).booleanValue()) {
                C1860h0 c1860h02 = c3117n.f11163d;
                C3625f c3625f = c1860h02 != null ? c1860h02.f6642a.f6786a : null;
                if (c3625f != null && c3625f.f13147m.length() > 0) {
                    c5155q.m8506Y(-285446808);
                    boolean m8520g = c5155q.m8520g(c3117n);
                    Object m8497O = c5155q.m8497O();
                    Object obj = C5145l.f20694a;
                    if (m8520g || m8497O == obj) {
                        m8497O = new C3115L(c3117n, i10);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC1886u0 interfaceC1886u0 = (InterfaceC1886u0) m8497O;
                    InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f);
                    InterfaceC5207u interfaceC5207u = c3117n.f11161b;
                    long j8 = c3117n.m5520j().f20868b;
                    int i12 = C3616L.f13120c;
                    int mo3886e = interfaceC5207u.mo3886e((int) (j8 >> 32));
                    C1860h0 c1860h03 = c3117n.f11163d;
                    C1825P0 m3921d = c1860h03 != null ? c1860h03.m3921d() : null;
                    AbstractC5444k.m9025e(m3921d);
                    C3613I c3613i = m3921d.f6542a;
                    C10334d m6700c = c3613i.m6700c(AbstractC3487a.m6301E(mo3886e, 0, c3613i.f13105a.f13095a.f13147m.length()));
                    long m16042I = AbstractC10102f.m16042I((interfaceC6447b.mo627y(AbstractC1894y0.f6831a) / 2) + m6700c.f44135a, m6700c.f44138d);
                    boolean m8518f = c5155q.m8518f(m16042I);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8518f || m8497O2 == obj) {
                        m8497O2 = new C1818M(m16042I);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC3138l interfaceC3138l = (InterfaceC3138l) m8497O2;
                    boolean m8524i = c5155q.m8524i(interfaceC1886u0) | c5155q.m8524i(c3117n);
                    Object m8497O3 = c5155q.m8497O();
                    if (m8524i || m8497O3 == obj) {
                        m8497O3 = new C1826Q(interfaceC1886u0, c3117n, null);
                        c5155q.m8525i0(m8497O3);
                    }
                    SuspendPointerInputElement suspendPointerInputElement = new SuspendPointerInputElement(interfaceC1886u0, null, null, (InterfaceC5044e) m8497O3, 6);
                    boolean m8518f2 = c5155q.m8518f(m16042I);
                    Object m8497O4 = c5155q.m8497O();
                    if (m8518f2 || m8497O4 == obj) {
                        m8497O4 = new C1849c(i9, m16042I);
                        c5155q.m8525i0(m8497O4);
                    }
                    AbstractC1853e.m3913a(interfaceC3138l, AbstractC3225m.m5612a(suspendPointerInputElement, false, (InterfaceC5042c) m8497O4), 0L, c5155q, 0);
                    c5155q.m8536q(false);
                }
            }
            c5155q.m8506Y(-284257090);
            c5155q.m8536q(false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0236j(c3117n, i8, i11);
        }
    }

    /* renamed from: e */
    public static final void m3902e(C3117N c3117n, boolean z8, C5155q c5155q, int i8) {
        int i9;
        C1825P0 m3921d;
        c5155q.m8509a0(626339208);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c3117n) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else if (z8) {
            c5155q.m8506Y(-1286242594);
            C1860h0 c1860h0 = c3117n.f11163d;
            C3613I c3613i = null;
            if (c1860h0 != null && (m3921d = c1860h0.m3921d()) != null) {
                C3613I c3613i2 = m3921d.f6542a;
                C1860h0 c1860h02 = c3117n.f11163d;
                if (!(c1860h02 != null ? c1860h02.f6657p : true)) {
                    c3613i = c3613i2;
                }
            }
            if (c3613i == null) {
                c5155q.m8506Y(-1285984396);
            } else {
                c5155q.m8506Y(-1285984395);
                if (C3616L.m6717b(c3117n.m5520j().f20868b)) {
                    c5155q.m8506Y(-1679637798);
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(-1680616096);
                    int mo3886e = c3117n.f11161b.mo3886e((int) (c3117n.m5520j().f20868b >> 32));
                    int mo3886e2 = c3117n.f11161b.mo3886e((int) (c3117n.m5520j().f20868b & 4294967295L));
                    EnumC6306h m6698a = c3613i.m6698a(mo3886e);
                    EnumC6306h m6698a2 = c3613i.m6698a(Math.max(mo3886e2 - 1, 0));
                    C1860h0 c1860h03 = c3117n.f11163d;
                    if (c1860h03 == null || !((Boolean) c1860h03.f6654m.getValue()).booleanValue()) {
                        c5155q.m8506Y(-1679975078);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1680216289);
                        AbstractC1302e.m2722d(true, m6698a, c3117n, c5155q, ((i9 << 6) & 896) | 6);
                        c5155q.m8536q(false);
                    }
                    C1860h0 c1860h04 = c3117n.f11163d;
                    if (c1860h04 == null || !((Boolean) c1860h04.f6655n.getValue()).booleanValue()) {
                        c5155q.m8506Y(-1679655654);
                        c5155q.m8536q(false);
                    } else {
                        c5155q.m8506Y(-1679895904);
                        AbstractC1302e.m2722d(false, m6698a2, c3117n, c5155q, ((i9 << 6) & 896) | 6);
                        c5155q.m8536q(false);
                    }
                    c5155q.m8536q(false);
                }
                C1860h0 c1860h05 = c3117n.f11163d;
                if (c1860h05 != null) {
                    boolean m9023c = AbstractC5444k.m9023c(c3117n.f11178s.f20867a.f13147m, c3117n.m5520j().f20867a.f13147m);
                    C5136g0 c5136g0 = c1860h05.f6653l;
                    if (!m9023c) {
                        c5136g0.setValue(Boolean.FALSE);
                    }
                    if (c1860h05.m3919b()) {
                        if (((Boolean) c5136g0.getValue()).booleanValue()) {
                            c3117n.m5525o();
                        } else {
                            c3117n.m5521k();
                        }
                    }
                }
            }
            c5155q.m8536q(false);
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(651305535);
            c5155q.m8536q(false);
            c3117n.m5521k();
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1816L(c3117n, z8, i8);
        }
    }

    /* renamed from: f */
    public static final void m3903f(C1860h0 c1860h0) {
        C5183I c5183i = c1860h0.f6646e;
        if (c5183i != null) {
            c1860h0.f6661t.mo350c(C5176B.m8653a((C5176B) c1860h0.f6645d.f9798n, null, 0L, 3));
            C5177C c5177c = c5183i.f20896a;
            AtomicReference atomicReference = c5177c.f20871b;
            while (true) {
                if (atomicReference.compareAndSet(c5183i, null)) {
                    c5177c.f20870a.mo4936h();
                    break;
                } else if (atomicReference.get() != c5183i) {
                    break;
                }
            }
        }
        c1860h0.f6646e = null;
    }

    /* renamed from: g */
    public static final C10334d m3904g(InterfaceC6447b interfaceC6447b, int i8, C5184J c5184j, C3613I c3613i, boolean z8, int i9) {
        C10334d m6700c = c3613i != null ? c3613i.m6700c(c5184j.f20899b.mo3886e(i8)) : C10334d.f44134e;
        int mo611N = interfaceC6447b.mo611N(AbstractC1894y0.f6831a);
        float f8 = m6700c.f44135a;
        return new C10334d(z8 ? (i9 - f8) - mo611N : f8, m6700c.f44136b, z8 ? i9 - f8 : mo611N + f8, m6700c.f44138d);
    }

    /* renamed from: h */
    public static final boolean m3905h(int i8, KeyEvent keyEvent) {
        return ((int) (AbstractC12295c.m19544u(keyEvent) >> 32)) == i8;
    }

    /* renamed from: i */
    public static final void m3906i(C5177C c5177c, C1860h0 c1860h0, C5176B c5176b, C5200n c5200n, InterfaceC5207u interfaceC5207u) {
        C5457x c5457x = new C5457x();
        C0139m c0139m = new C0139m(c1860h0.f6645d, c1860h0.f6661t, c5457x, 5);
        InterfaceC5209w interfaceC5209w = c5177c.f20870a;
        interfaceC5209w.mo4934f(c5176b, c5200n, c0139m, c1860h0.f6662u);
        C5183I c5183i = new C5183I(c5177c, interfaceC5209w);
        c5177c.f20871b.set(c5183i);
        c5457x.f22113m = c5183i;
        c1860h0.f6646e = c5183i;
        m3911n(c1860h0, c5176b, interfaceC5207u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.m1337b() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m3907j(int i8, String str) {
        C0539k c0539k;
        String str2;
        int i9;
        Integer num = null;
        if (C0539k.m1336c()) {
            c0539k = C0539k.m1335a();
        }
        c0539k = null;
        if (c0539k != null) {
            C6491A c6491a = c0539k.f1899e.f1889b;
            c6491a.getClass();
            if (i8 < 0 || i8 >= str.length()) {
                str2 = str;
                i9 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    C0523C[] c0523cArr = (C0523C[]) spanned.getSpans(i8, i8 + 1, C0523C.class);
                    if (c0523cArr.length > 0) {
                        i9 = spanned.getSpanEnd(c0523cArr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i9 = ((C0547s) c6491a.m11280N(str2, Math.max(0, i8 - 16), Math.min(str.length(), i8 + 16), Integer.MAX_VALUE, true, new C0547s(i8))).f1917o;
            }
            Integer valueOf = Integer.valueOf(i9);
            if (i9 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i8);
    }

    /* renamed from: k */
    public static final int m3908k(CharSequence charSequence, int i8) {
        int length = charSequence.length();
        while (i8 < length) {
            if (charSequence.charAt(i8) == '\n') {
                return i8;
            }
            i8++;
        }
        return charSequence.length();
    }

    /* renamed from: l */
    public static final int m3909l(CharSequence charSequence, int i8) {
        while (i8 > 0) {
            if (charSequence.charAt(i8 - 1) == '\n') {
                return i8;
            }
            i8--;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if (r0.m1337b() == 1) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m3910m(int i8, String str) {
        C0539k c0539k;
        String str2;
        int i9;
        Integer num = null;
        if (C0539k.m1336c()) {
            c0539k = C0539k.m1335a();
        }
        c0539k = null;
        if (c0539k != null) {
            int max = Math.max(0, i8 - 1);
            C6491A c6491a = c0539k.f1899e.f1889b;
            c6491a.getClass();
            if (max < 0 || max >= str.length()) {
                str2 = str;
                i9 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    C0523C[] c0523cArr = (C0523C[]) spanned.getSpans(max, max + 1, C0523C.class);
                    if (c0523cArr.length > 0) {
                        i9 = spanned.getSpanStart(c0523cArr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i9 = ((C0547s) c6491a.m11280N(str2, Math.max(0, max - 16), Math.min(str.length(), max + 16), Integer.MAX_VALUE, true, new C0547s(max))).f1916n;
            }
            Integer valueOf = Integer.valueOf(i9);
            if (i9 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.preceding(i8);
    }

    /* renamed from: n */
    public static final void m3911n(C1860h0 c1860h0, C5176B c5176b, InterfaceC5207u interfaceC5207u) {
        AbstractC7354g m12742c = AbstractC7366s.m12742c();
        InterfaceC5042c mo12681f = m12742c != null ? m12742c.mo12681f() : null;
        AbstractC7354g m12743d = AbstractC7366s.m12743d(m12742c);
        try {
            C1825P0 m3921d = c1860h0.m3921d();
            if (m3921d == null) {
                return;
            }
            C5183I c5183i = c1860h0.f6646e;
            if (c5183i == null) {
                return;
            }
            InterfaceC1041r m3920c = c1860h0.m3920c();
            if (m3920c == null) {
                return;
            }
            m3912o(c5176b, c1860h0.f6642a, m3921d.f6542a, m3920c, c5183i, c1860h0.m3919b(), interfaceC5207u);
        } finally {
            AbstractC7366s.m12746g(m12742c, m12743d, mo12681f);
        }
    }

    /* renamed from: o */
    public static void m3912o(C5176B c5176b, C1884t0 c1884t0, C3613I c3613i, InterfaceC1041r interfaceC1041r, C5183I c5183i, boolean z8, InterfaceC5207u interfaceC5207u) {
        long m3932a;
        C10334d c10334d;
        if (z8) {
            int mo3886e = interfaceC5207u.mo3886e(C3616L.m6719d(c5176b.f20868b));
            if (mo3886e < c3613i.f13105a.f13095a.f13147m.length()) {
                c10334d = c3613i.m6699b(mo3886e);
            } else if (mo3886e != 0) {
                c10334d = c3613i.m6699b(mo3886e - 1);
            } else {
                m3932a = AbstractC1896z0.m3932a(c1884t0.f6787b, c1884t0.f6792g, c1884t0.f6793h, AbstractC1896z0.f6849a, 1);
                c10334d = new C10334d(0.0f, 0.0f, 1.0f, (int) (m3932a & 4294967295L));
            }
            long mo2085L = interfaceC1041r.mo2085L(AbstractC10102f.m16042I(c10334d.f44135a, c10334d.f44136b));
            C10334d m16111N = AbstractC10108l.m16111N(AbstractC10102f.m16042I(C10333c.m16533f(mo2085L), C10333c.m16534g(mo2085L)), AbstractC10102f.m16043J(c10334d.m16543d(), c10334d.m16542c()));
            if (AbstractC5444k.m9023c((C5183I) c5183i.f20896a.f20871b.get(), c5183i)) {
                c5183i.f20897b.mo4930b(m16111N);
            }
        }
    }
}
