package p300i5;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import com.google.android.gms.internal.cast.AbstractC6577C;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0213V;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0265x0;
import p009B0.AbstractC0276G;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1122D;
import p050F6.C1123E;
import p050F6.C1134c;
import p050F6.C1157z;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p070I0.C1554K;
import p071I1.C1670H;
import p085J7.AbstractC1965l;
import p091K4.C2409e3;
import p091K4.C2673x1;
import p091K4.C2689y3;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p100L4.EnumC2884d2;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p106M1.C2996a;
import p109M4.C3015K;
import p114N1.AbstractC3166b;
import p117N4.C3172c;
import p117N4.EnumC3170a;
import p121O0.AbstractC3225m;
import p125O4.AbstractC3265D2;
import p125O4.AbstractC3349Z;
import p125O4.AbstractC3369d0;
import p125O4.C3250A;
import p125O4.C3306O;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3374e0;
import p125O4.C3389h0;
import p125O4.C3395i1;
import p125O4.C3414m0;
import p125O4.C3419n0;
import p125O4.C3440r1;
import p125O4.C3466y;
import p125O4.C3467y0;
import p125O4.EnumC3399j0;
import p125O4.InterfaceC3294L;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3529t;
import p133P4.C3530u;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p150R4.AbstractC3774F;
import p150R4.AbstractC3780G1;
import p150R4.AbstractC3902j;
import p150R4.C3781G2;
import p150R4.C3846X0;
import p150R4.C3859a1;
import p150R4.C3869c1;
import p150R4.C3882f;
import p150R4.C3889g1;
import p150R4.C3933p0;
import p150R4.C3934p1;
import p150R4.C3939q1;
import p150R4.C3954t1;
import p150R4.C3968w0;
import p159S4.AbstractC4069E1;
import p159S4.C4104Q0;
import p159S4.C4134b0;
import p159S4.C4189t1;
import p159S4.C4198w1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4380k0;
import p162T.AbstractC4416r1;
import p162T.AbstractC4425t0;
import p162T.C4221B2;
import p162T.C4224C0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.C4564h;
import p174U3.AbstractC4759u;
import p175U4.C4771G;
import p180V0.C4871t;
import p184V4.C4982h1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5267G1;
import p193W4.C5370l1;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p222a.AbstractC5852a;
import p228a5.C6022z;
import p239b5.C6365P;
import p244c1.AbstractC6456k;
import p244c1.AbstractC6463r;
import p247c4.AbstractC6513v;
import p248c5.C6554s;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p264e5.C6971Q;
import p264e5.C6976W;
import p264e5.C6978Y;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p273f5.C7209J;
import p273f5.C7290q;
import p278g1.C7388o;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9300h2;
import p320k5.EnumC9062H4;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p395t2.AbstractC10980c;
import p408v0.C11428g;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: i5.T7 */
/* loaded from: classes3.dex */
public abstract class AbstractC7985T7 {

    /* renamed from: a */
    public static final float f33415a = 40;

    /* renamed from: a */
    public static final void m13647a(final C7851F6 c7851f6, final StreamItem streamItem, final String str, final C3440r1 c3440r1, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, C5155q c5155q, final int i8) {
        int i9;
        C3440r1 c3440r12;
        InterfaceC5040a interfaceC5040a3;
        int i10;
        boolean z8;
        c5155q.m8509a0(808778973);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(c7851f6) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= (i8 & 64) == 0 ? c5155q.m8520g(streamItem) : c5155q.m8524i(streamItem) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(str) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            c3440r12 = c3440r1;
            i9 |= c5155q.m8520g(c3440r12) ? 2048 : 1024;
        } else {
            c3440r12 = c3440r1;
        }
        if ((i8 & 24576) == 0) {
            interfaceC5040a3 = interfaceC5040a;
            i9 |= c5155q.m8524i(interfaceC5040a3) ? 16384 : 8192;
        } else {
            interfaceC5040a3 = interfaceC5040a;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            boolean m6374O = AbstractC3488b.m6374O(c7851f6.f32276n);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = ((i9 & 458752) == 131072) | ((i9 & 112) == 32 || ((i9 & 64) != 0 && c5155q.m8524i(streamItem))) | c5155q.m8524i(context) | c5155q.m8524i(c7851f6) | c5155q.m8522h(m6374O) | ((i9 & 7168) == 2048) | ((57344 & i9) == 16384);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                i10 = 1;
                z8 = false;
                Object c8020x6 = new C8020X6(context, streamItem, c7851f6, m6374O, c3440r12, interfaceC5040a3, interfaceC5040a2, null);
                c5155q.m8525i0(c8020x6);
                m8497O = c8020x6;
            } else {
                i10 = 1;
                z8 = false;
            }
            c5155q.m8536q(z8);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O, c5155q, str);
            AbstractC3488b.m6396g(48, i10, c5155q, null, "Opening in external video player…");
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.Q6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    AbstractC7985T7.m13647a(C7851F6.this, streamItem, str, c3440r1, interfaceC5040a, interfaceC5040a2, (C5155q) obj, AbstractC5157r.m8587h0(i8 | 1));
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: b */
    public static final void m13648b(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-116742873);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        int i10 = i9 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
            c5155q.m8506Y(-520747360);
            if (((C3679c) c5155q.m8530l(AbstractC3682f.f13371a)).m6847i()) {
                c5155q.m8506Y(1849434622);
                Object m8497O = c5155q.m8497O();
                if (m8497O == C5145l.f20694a) {
                    m8497O = new C8077d6(4);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                interfaceC7738q2 = AbstractC6093a.m10256a(interfaceC7738q2, (InterfaceC5042c) m8497O);
            }
            c5155q.m8536q(false);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            AbstractC4362g2.m7468c(interfaceC5040a, AbstractC3692p.m6856a(AbstractC6075a.m10197h(AbstractC0220b.m551m(interfaceC7738q.mo483j(interfaceC7738q2)), 4), m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q, 0, 4), false, m6858c.m6866h(AbstractC4362g2.m7474i(c5155q)), AbstractC6929b.m12224b(-837420988, new C3846X0(m6858c, 10), c5155q), c5155q, (i10 & 14) | 196608, 20);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(interfaceC5040a, (Object) interfaceC7738q, i8, 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0294  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13649c(final String str, final boolean z8, C10257p c10257p, boolean z9, boolean z10, boolean z11, final InterfaceC5040a interfaceC5040a, C5155q c5155q, final int i8, final int i9) {
        int i10;
        C10257p c10257p2;
        int i11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        boolean z14;
        int i14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object m8497O;
        long j8;
        long j9;
        int i15;
        C10257p c10257p3;
        C5155q c5155q2;
        long j10;
        final boolean z19;
        final boolean z20;
        final boolean z21;
        final C10257p c10257p4;
        long j11;
        C5154p0 m8541v;
        c5155q.m8509a0(-1459442372);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        int i16 = i9 & 4;
        if (i16 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            c10257p2 = c10257p;
            i10 |= c5155q.m8520g(c10257p2) ? 256 : 128;
            i11 = i9 & 8;
            if (i11 == 0) {
                i10 |= 3072;
            } else if ((i8 & 3072) == 0) {
                z12 = z9;
                i10 |= c5155q.m8522h(z12) ? 2048 : 1024;
                i12 = i9 & 16;
                if (i12 != 0) {
                    i10 |= 24576;
                } else if ((i8 & 24576) == 0) {
                    z13 = z10;
                    i10 |= c5155q.m8522h(z13) ? 16384 : 8192;
                    i13 = i9 & 32;
                    if (i13 == 0) {
                        i10 |= 196608;
                    } else if ((196608 & i8) == 0) {
                        z14 = z11;
                        i10 |= c5155q.m8522h(z14) ? 131072 : 65536;
                        if ((i8 & 1572864) == 0) {
                            i10 |= c5155q.m8524i(interfaceC5040a) ? 1048576 : 524288;
                        }
                        i14 = i10;
                        if ((i14 & 599187) == 599186 || !c5155q.m8487E()) {
                            C10257p c10257p5 = i16 != 0 ? null : c10257p2;
                            z15 = i11 != 0 ? false : z12;
                            z16 = i12 != 0 ? true : z13;
                            z17 = i13 != 0 ? false : z14;
                            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                            C7735n c7735n = C7735n.f31624m;
                            InterfaceC7738q m10257b = c10257p5 != null ? AbstractC6093a.m10257b(c7735n, c10257p5) : c7735n;
                            c5155q.m8506Y(-1633490746);
                            z18 = ((i14 & 112) == 32) | ((i14 & 3670016) == 1048576);
                            m8497O = c5155q.m8497O();
                            if (!z18 || m8497O == C5145l.f20694a) {
                                m8497O = new C8029Y6(interfaceC5040a, z8);
                                c5155q.m8525i0(m8497O);
                            }
                            c5155q.m8536q(false);
                            InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
                            float f8 = 10;
                            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f8));
                            if (z15) {
                                c5155q.m8506Y(1930223971);
                                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                                c5155q.m8536q(false);
                            } else {
                                c5155q.m8506Y(1930225731);
                                j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16783p;
                                c5155q.m8536q(false);
                            }
                            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m6858c.m6859a(j8), AbstractC10513V.f44630a);
                            float f9 = 1;
                            if (z15) {
                                c5155q.m8506Y(1930229603);
                                j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                            } else {
                                c5155q.m8506Y(1930230851);
                                j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16745A;
                            }
                            c5155q.m8536q(false);
                            float f10 = 12;
                            float f11 = 8;
                            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b, f9, j9, AbstractC1523g.m3266b(f8)), z8, null, null, interfaceC5040a, 6), f33415a, 0.0f, 2), f10, f11, z16 ? 6 : f10, f11);
                            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
                            i15 = c5155q.f20740P;
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10200k);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                            C1386i c1386i = C1390k.f4896g;
                            if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i15))) {
                                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i);
                            }
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                            c5155q.m8506Y(-2032036228);
                            if (z17) {
                                C11428g m6310O = AbstractC3487a.m6310O();
                                if (z15) {
                                    c5155q.m8506Y(1431565151);
                                    j11 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16769b;
                                    c5155q.m8536q(false);
                                } else {
                                    c5155q.m8506Y(1431645441);
                                    j11 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a;
                                    c5155q.m8536q(false);
                                }
                                c10257p3 = c10257p5;
                                c5155q2 = c5155q;
                                AbstractC4239F0.m7398b(m6310O, "Can be saved offline", AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 5, 0.0f, 11), 15), m6858c.m6864f(j11), c5155q2, 432, 0);
                            } else {
                                c10257p3 = c10257p5;
                                c5155q2 = c5155q;
                            }
                            c5155q2.m8536q(false);
                            C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
                            if (z15) {
                                c5155q2.m8506Y(-2032015839);
                                j10 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16769b;
                            } else {
                                c5155q2.m8506Y(-2032014527);
                                j10 = ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16784q;
                            }
                            c5155q2.m8536q(false);
                            AbstractC4237E3.m7395b(str, null, m6858c.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, i14 & 14, 0, 65530);
                            c5155q.m8506Y(-2032013344);
                            if (z16) {
                                AbstractC4239F0.m7398b(AbstractC5852a.m9686y(), null, null, m6858c.m6864f(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16786s), c5155q, 48, 4);
                            }
                            c5155q.m8536q(false);
                            c5155q.m8536q(true);
                            z19 = z15;
                            z20 = z16;
                            z21 = z17;
                            c10257p4 = c10257p3;
                        } else {
                            c5155q.m8500S();
                            c10257p4 = c10257p2;
                            z19 = z12;
                            z20 = z13;
                            z21 = z14;
                        }
                        m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.J6
                                @Override // p186V6.InterfaceC5044e
                                /* renamed from: i */
                                public final Object mo3i(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                                    InterfaceC5040a interfaceC5040a2 = interfaceC5040a;
                                    AbstractC7985T7.m13649c(str, z8, c10257p4, z19, z20, z21, interfaceC5040a2, (C5155q) obj, m8587h0, i9);
                                    return C0900B.f3255a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    z14 = z11;
                    if ((i8 & 1572864) == 0) {
                    }
                    i14 = i10;
                    if ((i14 & 599187) == 599186) {
                    }
                    if (i16 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
                    C7735n c7735n2 = C7735n.f31624m;
                    if (c10257p5 != null) {
                    }
                    c5155q.m8506Y(-1633490746);
                    z18 = ((i14 & 112) == 32) | ((i14 & 3670016) == 1048576);
                    m8497O = c5155q.m8497O();
                    if (!z18) {
                    }
                    m8497O = new C8029Y6(interfaceC5040a, z8);
                    c5155q.m8525i0(m8497O);
                    c5155q.m8536q(false);
                    InterfaceC7738q m10269b2 = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
                    float f82 = 10;
                    InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b2, m6858c2, AbstractC1523g.m3266b(f82), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f82));
                    if (z15) {
                    }
                    InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, m6858c2.m6859a(j8), AbstractC10513V.f44630a);
                    float f92 = 1;
                    if (z15) {
                    }
                    c5155q.m8536q(false);
                    float f102 = 12;
                    float f112 = 8;
                    InterfaceC7738q m10200k2 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b2, f92, j9, AbstractC1523g.m3266b(f82)), z8, null, null, interfaceC5040a, 6), f33415a, 0.0f, 2), f102, f112, z16 ? 6 : f102, f112);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
                    i15 = c5155q.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10200k2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q.m8513c0();
                    if (c5155q.f20739O) {
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (!c5155q.f20739O) {
                    }
                    AbstractC10303E.m16437A(i15, c5155q, i15, c1386i2);
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                    c5155q.m8506Y(-2032036228);
                    if (z17) {
                    }
                    c5155q2.m8536q(false);
                    C3617M c3617m2 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
                    if (z15) {
                    }
                    c5155q2.m8536q(false);
                    AbstractC4237E3.m7395b(str, null, m6858c2.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, i14 & 14, 0, 65530);
                    c5155q.m8506Y(-2032013344);
                    if (z16) {
                    }
                    c5155q.m8536q(false);
                    c5155q.m8536q(true);
                    z19 = z15;
                    z20 = z16;
                    z21 = z17;
                    c10257p4 = c10257p3;
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                    }
                }
                z13 = z10;
                i13 = i9 & 32;
                if (i13 == 0) {
                }
                z14 = z11;
                if ((i8 & 1572864) == 0) {
                }
                i14 = i10;
                if ((i14 & 599187) == 599186) {
                }
                if (i16 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                C3693q m6858c22 = AbstractC3692p.m6858c(c5155q);
                C7735n c7735n22 = C7735n.f31624m;
                if (c10257p5 != null) {
                }
                c5155q.m8506Y(-1633490746);
                z18 = ((i14 & 112) == 32) | ((i14 & 3670016) == 1048576);
                m8497O = c5155q.m8497O();
                if (!z18) {
                }
                m8497O = new C8029Y6(interfaceC5040a, z8);
                c5155q.m8525i0(m8497O);
                c5155q.m8536q(false);
                InterfaceC7738q m10269b22 = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
                float f822 = 10;
                InterfaceC7738q m16047N22 = AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b22, m6858c22, AbstractC1523g.m3266b(f822), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f822));
                if (z15) {
                }
                InterfaceC7738q m10176b22 = AbstractC6065a.m10176b(m16047N22, m6858c22.m6859a(j8), AbstractC10513V.f44630a);
                float f922 = 1;
                if (z15) {
                }
                c5155q.m8536q(false);
                float f1022 = 12;
                float f1122 = 8;
                InterfaceC7738q m10200k22 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b22, f922, j9, AbstractC1523g.m3266b(f822)), z8, null, null, interfaceC5040a, 6), f33415a, 0.0f, 2), f1022, f1122, z16 ? 6 : f1022, f1122);
                C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
                i15 = c5155q.f20740P;
                InterfaceC5142j0 m8533n22 = c5155q.m8533n();
                InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10200k22);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j22 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b22);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n22);
                C1386i c1386i22 = C1390k.f4896g;
                if (!c5155q.f20739O) {
                }
                AbstractC10303E.m16437A(i15, c5155q, i15, c1386i22);
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c22);
                c5155q.m8506Y(-2032036228);
                if (z17) {
                }
                c5155q2.m8536q(false);
                C3617M c3617m22 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
                if (z15) {
                }
                c5155q2.m8536q(false);
                AbstractC4237E3.m7395b(str, null, m6858c22.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m22, c5155q, i14 & 14, 0, 65530);
                c5155q.m8506Y(-2032013344);
                if (z16) {
                }
                c5155q.m8536q(false);
                c5155q.m8536q(true);
                z19 = z15;
                z20 = z16;
                z21 = z17;
                c10257p4 = c10257p3;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
            z12 = z9;
            i12 = i9 & 16;
            if (i12 != 0) {
            }
            z13 = z10;
            i13 = i9 & 32;
            if (i13 == 0) {
            }
            z14 = z11;
            if ((i8 & 1572864) == 0) {
            }
            i14 = i10;
            if ((i14 & 599187) == 599186) {
            }
            if (i16 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            C3693q m6858c222 = AbstractC3692p.m6858c(c5155q);
            C7735n c7735n222 = C7735n.f31624m;
            if (c10257p5 != null) {
            }
            c5155q.m8506Y(-1633490746);
            z18 = ((i14 & 112) == 32) | ((i14 & 3670016) == 1048576);
            m8497O = c5155q.m8497O();
            if (!z18) {
            }
            m8497O = new C8029Y6(interfaceC5040a, z8);
            c5155q.m8525i0(m8497O);
            c5155q.m8536q(false);
            InterfaceC7738q m10269b222 = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
            float f8222 = 10;
            InterfaceC7738q m16047N222 = AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b222, m6858c222, AbstractC1523g.m3266b(f8222), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f8222));
            if (z15) {
            }
            InterfaceC7738q m10176b222 = AbstractC6065a.m10176b(m16047N222, m6858c222.m6859a(j8), AbstractC10513V.f44630a);
            float f9222 = 1;
            if (z15) {
            }
            c5155q.m8536q(false);
            float f10222 = 12;
            float f11222 = 8;
            InterfaceC7738q m10200k222 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b222, f9222, j9, AbstractC1523g.m3266b(f8222)), z8, null, null, interfaceC5040a, 6), f33415a, 0.0f, 2), f10222, f11222, z16 ? 6 : f10222, f11222);
            C0265x0 m589b222 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
            i15 = c5155q.f20740P;
            InterfaceC5142j0 m8533n222 = c5155q.m8533n();
            InterfaceC7738q m13360c222 = AbstractC7739r.m13360c(c5155q, m10200k222);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j222 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b222);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n222);
            C1386i c1386i222 = C1390k.f4896g;
            if (!c5155q.f20739O) {
            }
            AbstractC10303E.m16437A(i15, c5155q, i15, c1386i222);
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c222);
            c5155q.m8506Y(-2032036228);
            if (z17) {
            }
            c5155q2.m8536q(false);
            C3617M c3617m222 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
            if (z15) {
            }
            c5155q2.m8536q(false);
            AbstractC4237E3.m7395b(str, null, m6858c222.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m222, c5155q, i14 & 14, 0, 65530);
            c5155q.m8506Y(-2032013344);
            if (z16) {
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            z19 = z15;
            z20 = z16;
            z21 = z17;
            c10257p4 = c10257p3;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        c10257p2 = c10257p;
        i11 = i9 & 8;
        if (i11 == 0) {
        }
        z12 = z9;
        i12 = i9 & 16;
        if (i12 != 0) {
        }
        z13 = z10;
        i13 = i9 & 32;
        if (i13 == 0) {
        }
        z14 = z11;
        if ((i8 & 1572864) == 0) {
        }
        i14 = i10;
        if ((i14 & 599187) == 599186) {
        }
        if (i16 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        C3693q m6858c2222 = AbstractC3692p.m6858c(c5155q);
        C7735n c7735n2222 = C7735n.f31624m;
        if (c10257p5 != null) {
        }
        c5155q.m8506Y(-1633490746);
        z18 = ((i14 & 112) == 32) | ((i14 & 3670016) == 1048576);
        m8497O = c5155q.m8497O();
        if (!z18) {
        }
        m8497O = new C8029Y6(interfaceC5040a, z8);
        c5155q.m8525i0(m8497O);
        c5155q.m8536q(false);
        InterfaceC7738q m10269b2222 = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O);
        float f82222 = 10;
        InterfaceC7738q m16047N2222 = AbstractC10102f.m16047N(AbstractC3692p.m6856a(m10269b2222, m6858c2222, AbstractC1523g.m3266b(f82222), 0.0f, c5155q, 0, 4), AbstractC1523g.m3266b(f82222));
        if (z15) {
        }
        InterfaceC7738q m10176b2222 = AbstractC6065a.m10176b(m16047N2222, m6858c2222.m6859a(j8), AbstractC10513V.f44630a);
        float f92222 = 1;
        if (z15) {
        }
        c5155q.m8536q(false);
        float f102222 = 12;
        float f112222 = 8;
        InterfaceC7738q m10200k2222 = AbstractC6075a.m10200k(AbstractC6079e.m10218i(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b2222, f92222, j9, AbstractC1523g.m3266b(f82222)), z8, null, null, interfaceC5040a, 6), f33415a, 0.0f, 2), f102222, f112222, z16 ? 6 : f102222, f112222);
        C0265x0 m589b2222 = AbstractC0261v0.m589b(AbstractC0240l.f810e, C7723b.f31609w, c5155q, 54);
        i15 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2222 = c5155q.m8533n();
        InterfaceC7738q m13360c2222 = AbstractC7739r.m13360c(c5155q, m10200k2222);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2222 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b2222);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2222);
        C1386i c1386i2222 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i15, c5155q, i15, c1386i2222);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2222);
        c5155q.m8506Y(-2032036228);
        if (z17) {
        }
        c5155q2.m8536q(false);
        C3617M c3617m2222 = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k;
        if (z15) {
        }
        c5155q2.m8536q(false);
        AbstractC4237E3.m7395b(str, null, m6858c2222.m6864f(j10), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2222, c5155q, i14 & 14, 0, 65530);
        c5155q.m8506Y(-2032013344);
        if (z16) {
        }
        c5155q.m8536q(false);
        c5155q.m8536q(true);
        z19 = z15;
        z20 = z16;
        z21 = z17;
        c10257p4 = c10257p3;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: d */
    public static final void m13650d(boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1960325980);
        int i9 = i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8522h(z9) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i10 = i9 & 14;
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(Boolean.valueOf(z8), c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(Boolean.valueOf(z9), c5155q);
            InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(interfaceC5040a, c5155q);
            InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z(interfaceC5040a2, c5155q);
            C0900B c0900b = C0900B.f3255a;
            c5155q.m8506Y(-1224400529);
            boolean m8520g = (i10 == 4) | c5155q.m8520g(m8571Z2) | c5155q.m8520g(m8571Z4) | c5155q.m8520g(m8571Z) | c5155q.m8520g(m8571Z3) | ((i9 & 112) == 32);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C8075d4(z8, z9, m8571Z2, m8571Z4, m8571Z, m8571Z3, 1);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O, c5155q);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7999V3(i8, interfaceC5040a, interfaceC5040a2, z8, z9);
        }
    }

    /* renamed from: e */
    public static final void m13651e(final StreamItem streamItem, final boolean z8, final String str, final String str2, final String str3, final EnumC2935s enumC2935s, final EnumC2932r enumC2932r, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final int i8, final InterfaceC5042c interfaceC5042c3, final int i9, final int i10, final boolean z13, final InterfaceC5042c interfaceC5042c4, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, C5155q c5155q, final int i11) {
        int i12;
        boolean z14;
        String str4;
        boolean z15;
        EnumC2935s enumC2935s2;
        int i13;
        c5155q.m8509a0(-1401117776);
        if ((i11 & 6) == 0) {
            i12 = ((i11 & 8) == 0 ? c5155q.m8520g(streamItem) : c5155q.m8524i(streamItem) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            z14 = z8;
            i12 |= c5155q.m8522h(z14) ? 32 : 16;
        } else {
            z14 = z8;
        }
        if ((i11 & 384) == 0) {
            str4 = str;
            i12 |= c5155q.m8520g(str4) ? 256 : 128;
        } else {
            str4 = str;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c5155q.m8520g(str2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c5155q.m8520g(str3) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i12 |= c5155q.m8516e(enumC2935s.ordinal()) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c5155q.m8516e(enumC2932r.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c5155q.m8522h(z9) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c5155q.m8522h(z10) ? 67108864 : 33554432;
        }
        if ((805306368 & i11) == 0) {
            z15 = z11;
            i12 |= c5155q.m8522h(z15) ? 536870912 : 268435456;
        } else {
            z15 = z11;
        }
        int i14 = 100688304 | (c5155q.m8522h(z12) ? 4 : 2) | (c5155q.m8516e(i8) ? 2048 : 1024) | (c5155q.m8516e(i9) ? 131072 : 65536) | (c5155q.m8516e(i10) ? 1048576 : 524288) | (c5155q.m8522h(z13) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5040a) ? 536870912 : 268435456);
        int i15 = (c5155q.m8524i(interfaceC5040a2) ? (char) 4 : (char) 2) | (c5155q.m8524i(interfaceC5040a3) ? ' ' : (char) 16);
        if ((i12 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(context);
            Object m8497O = c5155q.m8497O();
            int i16 = i12;
            Object obj = C5145l.f20694a;
            if (m8520g || m8497O == obj) {
                m8497O = C3306O.f11891a.m5880b(context);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC3294L interfaceC3294L = (InterfaceC3294L) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g2 = c5155q.m8520g(context);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj) {
                m8497O2 = Long.valueOf(AbstractC3349Z.m5938b(context));
                c5155q.m8525i0(m8497O2);
            }
            long longValue = ((Number) m8497O2).longValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g3 = c5155q.m8520g(interfaceC3294L);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == obj) {
                C3306O c3306o = C3306O.f11891a;
                m8497O3 = C3306O.m5867d(context, interfaceC3294L);
                c5155q.m8525i0(m8497O3);
            }
            Long l8 = (Long) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g4 = c5155q.m8520g(interfaceC3294L);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g4 || m8497O4 == obj) {
                C3306O c3306o2 = C3306O.f11891a;
                File filesDir = context.getFilesDir();
                AbstractC5444k.m9027g(filesDir, "getFilesDir(...)");
                m8497O4 = Boolean.valueOf(C3306O.m5873m(context, interfaceC3294L, filesDir));
                c5155q.m8525i0(m8497O4);
            }
            boolean booleanValue = ((Boolean) m8497O4).booleanValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g5 = c5155q.m8520g(interfaceC3294L);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g5 || m8497O5 == obj) {
                C3306O c3306o3 = C3306O.f11891a;
                m8497O5 = C3306O.m5870g(context, interfaceC3294L);
                c5155q.m8525i0(m8497O5);
            }
            String str5 = (String) m8497O5;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean m8520g6 = c5155q.m8520g(interfaceC3294L);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g6 || m8497O6 == obj) {
                C3306O c3306o4 = C3306O.f11891a;
                m8497O6 = C3306O.m5876p(context, interfaceC3294L);
                c5155q.m8525i0(m8497O6);
            }
            String str6 = (String) m8497O6;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z16 = (i16 & 458752) == 131072;
            Object m8497O7 = c5155q.m8497O();
            if (z16 || m8497O7 == obj) {
                Object obj2 = AbstractC3349Z.f12051a;
                enumC2935s2 = enumC2935s;
                m8497O7 = Long.valueOf(AbstractC3349Z.m5937a(enumC2935s2.f10607o));
                c5155q.m8525i0(m8497O7);
            } else {
                enumC2935s2 = enumC2935s;
            }
            long longValue2 = ((Number) m8497O7).longValue();
            c5155q.m8536q(false);
            boolean z17 = i8 > 1 && i9 > 0;
            if (z17) {
                i13 = i8 > i9 ? i9 : i8;
            } else {
                i13 = 1;
            }
            long j8 = (z17 ? i13 : 1L) * longValue2;
            C8290z m11690C = AbstractC6577C.m11690C(z17 ? i13 : 1, longValue2, enumC2932r.m5222b(), enumC2932r.m5223c() && z9, longValue, l8, str6, booleanValue);
            boolean m13882c = m11690C.m13882c();
            boolean m13880a = m11690C.m13880a();
            int i17 = i13;
            boolean z18 = z17;
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(-1590707074, new C4104Q0(interfaceC5040a, str4, str2, str3, 1), c5155q), AbstractC6929b.m12224b(-260788335, new C8038Z6(m13882c, m13880a, z18, i17, z14, (z17 || !z10 || (z9 && enumC2932r.m5223c())) && !m13882c, interfaceC5040a3, z12, interfaceC5040a2, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(893603091, new C8048a7(enumC2935s2, interfaceC5042c, streamItem, z9, i9, i10, z8, z13, interfaceC5042c4, z18, interfaceC5042c3, context, longValue2, i17, j8, m11690C, m11690C.f35808e, m13882c, c3679c, str6, str5, m13880a, z10, z15, enumC2932r, interfaceC5042c2), c5155q), c5155q, ((i14 >> 27) & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.M6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i11 | 1);
                    StreamItem streamItem2 = StreamItem.this;
                    InterfaceC5040a interfaceC5040a4 = interfaceC5040a2;
                    InterfaceC5040a interfaceC5040a5 = interfaceC5040a3;
                    AbstractC7985T7.m13651e(streamItem2, z8, str, str2, str3, enumC2935s, enumC2932r, z9, z10, z11, z12, interfaceC5042c, interfaceC5042c2, i8, interfaceC5042c3, i9, i10, z13, interfaceC5042c4, interfaceC5040a, interfaceC5040a4, interfaceC5040a5, (C5155q) obj3, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: f */
    public static final void m13652f(final EpisodeItem episodeItem, final String str, final boolean z8, final boolean z9, final InterfaceC5040a interfaceC5040a, final float f8, final C3419n0 c3419n0, C5155q c5155q, final int i8) {
        float f9;
        long j8;
        float f10;
        long j9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1284569214);
        int i9 = i8 | (c5155q2.m8520g(episodeItem) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8522h(z9) ? 2048 : 1024) | (c5155q2.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q2.m8514d(f8) ? 131072 : 65536) | (c5155q2.m8520g(c3419n0) ? 1048576 : 524288);
        if ((599187 & i9) == 599186 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f11 = 5;
            float f12 = 12;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), ((C3679c) c5155q2.m8530l(AbstractC3682f.f13371a)).m6840b(), f11), AbstractC1523g.m3266b(f12), 0.0f, c5155q2, 0, 6), AbstractC1523g.m3266b(f12));
            c5155q2.m8506Y(-1815383028);
            long m17061c = z9 ? C10548x.m17061c(0.14f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a) : C10548x.f44720h;
            c5155q2.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c, AbstractC10513V.f44630a);
            float f13 = 1;
            c5155q2.m8506Y(-1815376724);
            if (z9) {
                f9 = f13;
                j8 = C10548x.m17061c(0.38f, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a);
            } else {
                f9 = f13;
                j8 = C10548x.f44720h;
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b, f9, j8, AbstractC1523g.m3266b(f12)), false, null, null, interfaceC5040a, 7);
            float f14 = 6;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(m10179e, f14);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            float f15 = 9;
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10225p(c7735n, 132), 1.7777778f), AbstractC1523g.m3266b(f15));
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m16047N2);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            String image = episodeItem.getImage();
            AbstractC3780G1.m7041u(image == null ? str : image, z8, AbstractC6079e.f24408c, null, false, c5155q, ((i9 >> 3) & 112) | 384, 24);
            c5155q.m8506Y(1796420826);
            if (episodeItem.getFiller()) {
                f10 = f11;
                AbstractC3488b.m6392e(48, 0, c5155q, AbstractC6075a.m10197h(c6076b.mo590a(c7735n, c7730i), f10), true);
            } else {
                f10 = f11;
            }
            c5155q.m8536q(false);
            AbstractC3902j.m7094f(AbstractC5147m.m8427F("EP ", episodeItem.getDisplayNumber()), AbstractC6075a.m10197h(c6076b.mo590a(c7735n, f8 > 0.01f ? C7723b.f31601o : C7723b.f31607u), f10), null, null, 0L, 0L, false, c5155q, 0, 124);
            AbstractC3488b.m6402j(f8, (i9 >> 15) & 14, c5155q, AbstractC6075a.m10198i(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31606t), 1.0f), f14, f10));
            AbstractC3780G1.m7040t(c3419n0, AbstractC10102f.m16047N(c6076b.m10202b(), AbstractC1523g.m3266b(f15)), true, c5155q, ((i9 >> 18) & 14) | 384);
            c5155q.m8536q(true);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 13, 0.0f, 0.0f, 0.0f, 14);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i12 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            String distinctTitle = episodeItem.getDistinctTitle();
            String m8427F = distinctTitle == null ? AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber()) : distinctTitle;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            C3617M c3617m = ((C4272L3) c5155q.m8530l(c5115v0)).f16147h;
            C5115V0 c5115v02 = AbstractC4380k0.f16860a;
            AbstractC4237E3.m7395b(m8427F, null, ((C4370i0) c5155q.m8530l(c5115v02)).f16784q, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m, c5155q, 0, 3120, 55290);
            String m8427F2 = z9 ? "Now playing" : distinctTitle != null ? AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber()) : null;
            c5155q.m8506Y(804775397);
            if (m8427F2 == null) {
                c5155q2 = c5155q;
            } else {
                C3617M c3617m2 = ((C4272L3) c5155q.m8530l(c5115v0)).f16150k;
                if (z9) {
                    c5155q.m8506Y(-854912411);
                    j9 = ((C4370i0) c5155q.m8530l(c5115v02)).f16768a;
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(-854910514);
                    j9 = ((C4370i0) c5155q.m8530l(c5115v02)).f16786s;
                    c5155q.m8536q(false);
                }
                AbstractC4237E3.m7395b(m8427F2, AbstractC6075a.m10201l(c7735n, 0.0f, 3, 0.0f, 0.0f, 13), j9, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 48, 0, 65528);
                c5155q2 = c5155q;
            }
            AbstractC5147m.m8422A(c5155q2, false, true, true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(str, z8, z9, interfaceC5040a, f8, c3419n0, i8) { // from class: i5.O6

                /* renamed from: n */
                public final /* synthetic */ String f33145n;

                /* renamed from: o */
                public final /* synthetic */ boolean f33146o;

                /* renamed from: p */
                public final /* synthetic */ boolean f33147p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f33148q;

                /* renamed from: r */
                public final /* synthetic */ float f33149r;

                /* renamed from: s */
                public final /* synthetic */ C3419n0 f33150s;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(1);
                    EpisodeItem episodeItem2 = EpisodeItem.this;
                    float f16 = this.f33149r;
                    C3419n0 c3419n02 = this.f33150s;
                    AbstractC7985T7.m13652f(episodeItem2, this.f33145n, this.f33146o, this.f33147p, this.f33148q, f16, c3419n02, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03c0  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13653g(C7851F6 c7851f6, List list, List list2, Set set, EnumC8040a enumC8040a, InterfaceC5042c interfaceC5042c, String str, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        C1388j c1388j;
        C1386i c1386i;
        C7729h c7729h;
        C1386i c1386i2;
        C1386i c1386i3;
        C7851F6 c7851f62;
        boolean z8;
        String str2;
        int size;
        String str3;
        C7851F6 c7851f63;
        C5155q c5155q2;
        int i9;
        C7735n c7735n;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-441233028);
        int i10 = i8 | (c5155q3.m8524i(c7851f6) ? 4 : 2) | (c5155q3.m8524i(list) ? 32 : 16) | (c5155q3.m8524i(list2) ? 256 : 128) | (c5155q3.m8524i(set) ? 2048 : 1024) | (c5155q3.m8516e(enumC8040a.ordinal()) ? 16384 : 8192) | (c5155q3.m8524i(interfaceC5042c) ? 131072 : 65536) | (c5155q3.m8520g(str) ? 1048576 : 524288) | (c5155q3.m8524i(interfaceC5042c2) ? 8388608 : 4194304) | (c5155q3.m8524i(interfaceC5042c3) ? 67108864 : 33554432) | (c5155q3.m8524i(interfaceC5040a) ? 536870912 : 268435456);
        if ((306783379 & i10) == 306783378 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            c7851f63 = c7851f6;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            float f8 = 20;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC7739r.m13358a(AbstractC6079e.m10214e(c7735n2, 1.0f), new C0213V(3, 5)), f8, 0.0f, f8, 12, 2);
            float f9 = 14;
            C0230g m577h = AbstractC0240l.m577h(f9);
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(m577h, c7728g, c5155q3, 6);
            int i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j2);
            } else {
                c5155q3.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m591a);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i6);
            }
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q3, m13360c);
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(4), c7728g, c5155q3, 6);
            int i12 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, c7735n2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j2);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m591a2);
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q3, i12, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q3, m13360c2);
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b("Server for this episode", null, 0L, 0L, C4871t.f19476w, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(c5115v0)).f16146g, c5155q, 196614, 0, 65502);
            C5155q c5155q4 = c5155q;
            C7729h c7729h2 = C7723b.f31609w;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), c7729h2, c5155q4, 54);
            int i13 = c5155q4.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q4.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q4, c7735n2);
            c5155q4.m8513c0();
            if (c5155q4.f20739O) {
                c1388j = c1388j2;
                c5155q4.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q4.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q4, m589b);
            AbstractC5157r.m8579d0(c1386i5, c5155q4, m8533n3);
            if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i13))) {
                c1386i = c1386i6;
                AbstractC10303E.m16437A(i13, c5155q4, i13, c1386i);
            } else {
                c1386i = c1386i6;
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q4, m13360c3);
            c5155q4.m8506Y(1148493732);
            boolean z9 = c7851f6.f32286x;
            boolean z10 = c7851f6.f32287y;
            if (z9 || z10) {
                c7729h = c7729h2;
                c1386i2 = c1386i;
                c1386i3 = c1386i7;
                c7851f62 = c7851f6;
                z8 = z10;
                AbstractC4352e2.m7457b(2, 0, 390, 24, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, c5155q, AbstractC6079e.m10221l(c7735n2, f9));
                c5155q4 = c5155q;
            } else {
                c1386i3 = c1386i7;
                c1386i2 = c1386i;
                z8 = z10;
                c7729h = c7729h2;
                c7851f62 = c7851f6;
            }
            c5155q4.m8536q(false);
            if (z8) {
                size = list.size();
                str3 = "Reconnecting Miruro… ";
            } else {
                if (c7851f62.f32286x) {
                    str2 = AbstractC0203L.m513n("Finding sources… ", list.size(), " so far");
                } else {
                    String str4 = c7851f62.f32284v;
                    if (AbstractC5444k.m9023c(str4, "auto")) {
                        size = list.size();
                        str3 = "Applies to this episode only · ";
                    } else {
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        str2 = "This episode only · Settings pins " + C12263z1.m19477e(str4) + " · " + list.size() + " choices available";
                    }
                }
                C1388j c1388j3 = c1388j;
                AbstractC4237E3.m7395b(str2, null, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(c5115v0)).f16150k, c5155q, 0, 0, 65530);
                c5155q.m8536q(true);
                c5155q.m8536q(true);
                int i14 = ((i10 >> 12) & 126) | (i10 & 896);
                int i15 = i10 >> 9;
                AbstractC6513v.m11424s(enumC8040a, interfaceC5042c, list2, str, interfaceC5042c2, !AbstractC7920M5.m13545a(c7851f6.f32268f, c7851f6.f32288z), null, c5155q, i14 | (i15 & 7168) | (i15 & 57344));
                int i16 = 14;
                c7851f63 = c7851f6;
                AbstractC6463r.m11195o(AbstractC8164m3.f34807a, AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, 440, 1), AbstractC0240l.m577h(8), AbstractC6929b.m12224b(1198655292, new C3869c1(c7851f6, list, set, interfaceC5042c3, 15), c5155q), c5155q, 3504, 0);
                c5155q2 = c5155q;
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n2, 1.0f);
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f807b, c7729h, c5155q2, 54);
                i9 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10214e);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b2);
                AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n4);
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m13360c4);
                c5155q2.m8506Y(2127895274);
                if (c7851f63.m13463h()) {
                    C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                    c7735n = c7735n2;
                    AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(c7735n2, m6858c, AbstractC1523g.m3266b(24), 0.0f, c5155q2, 6, 4), !z8, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC6929b.m12224b(594872586, new C3933p0(i16, c7851f63), c5155q2), c5155q2, ((i10 >> 27) & 14) | 805306368, 488);
                    c5155q2 = c5155q2;
                } else {
                    c7735n = c7735n2;
                }
                c5155q2.m8536q(false);
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                AbstractC4362g2.m7470e(interfaceC5040a2, AbstractC3692p.m6856a(c7735n, m6858c2, AbstractC1523g.m3266b(24), 0.0f, c5155q2, 6, 4), false, null, m6858c2.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC8280y.f35709d, c5155q, 805306374, 492);
                c5155q3 = c5155q;
                c5155q3.m8536q(true);
                c5155q3.m8536q(true);
            }
            str2 = AbstractC0203L.m513n(str3, size, " choices available");
            C1388j c1388j32 = c1388j;
            AbstractC4237E3.m7395b(str2, null, ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q4.m8530l(c5115v0)).f16150k, c5155q, 0, 0, 65530);
            c5155q.m8536q(true);
            c5155q.m8536q(true);
            int i142 = ((i10 >> 12) & 126) | (i10 & 896);
            int i152 = i10 >> 9;
            AbstractC6513v.m11424s(enumC8040a, interfaceC5042c, list2, str, interfaceC5042c2, !AbstractC7920M5.m13545a(c7851f6.f32268f, c7851f6.f32288z), null, c5155q, i142 | (i152 & 7168) | (i152 & 57344));
            int i162 = 14;
            c7851f63 = c7851f6;
            AbstractC6463r.m11195o(AbstractC8164m3.f34807a, AbstractC6079e.m10218i(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, 440, 1), AbstractC0240l.m577h(8), AbstractC6929b.m12224b(1198655292, new C3869c1(c7851f6, list, set, interfaceC5042c3, 15), c5155q), c5155q, 3504, 0);
            c5155q2 = c5155q;
            InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n2, 1.0f);
            C0265x0 m589b22 = AbstractC0261v0.m589b(AbstractC0240l.f807b, c7729h, c5155q2, 54);
            i9 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n42 = c5155q2.m8533n();
            InterfaceC7738q m13360c42 = AbstractC7739r.m13360c(c5155q2, m10214e2);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b22);
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n42);
            if (!c5155q2.f20739O) {
            }
            AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i2);
            AbstractC5157r.m8579d0(c1386i3, c5155q2, m13360c42);
            c5155q2.m8506Y(2127895274);
            if (c7851f63.m13463h()) {
            }
            c5155q2.m8536q(false);
            C3693q m6858c22 = AbstractC3692p.m6858c(c5155q2);
            AbstractC4362g2.m7470e(interfaceC5040a2, AbstractC3692p.m6856a(c7735n, m6858c22, AbstractC1523g.m3266b(24), 0.0f, c5155q2, 6, 4), false, null, m6858c22.m6860b(AbstractC4233E.m7393h(c5155q2)), null, AbstractC8280y.f35709d, c5155q, 805306374, 492);
            c5155q3 = c5155q;
            c5155q3.m8536q(true);
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4982h1(c7851f63, list, list2, set, enumC8040a, interfaceC5042c, str, interfaceC5042c2, interfaceC5042c3, interfaceC5040a, interfaceC5040a2, i8);
        }
    }

    /* renamed from: h */
    public static final void m13654h(final C7851F6 c7851f6, final boolean z8, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final C3374e0 c3374e0, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final InterfaceC5040a interfaceC5040a3, final C10257p c10257p, final InterfaceC5044e interfaceC5044e, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5042c interfaceC5042c2, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        Object obj;
        List list;
        C5155q c5155q2;
        c5155q.m8509a0(1189336489);
        int i10 = i8 | (c5155q.m8524i(c7851f6) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q.m8524i(c3374e0) ? 16384 : 8192) | (c5155q.m8522h(z9) ? 131072 : 65536) | (c5155q.m8522h(z10) ? 1048576 : 524288) | (c5155q.m8522h(z11) ? 8388608 : 4194304) | (c5155q.m8522h(z12) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5040a3) ? 536870912 : 268435456);
        int i11 = 6 | (c5155q.m8524i(interfaceC5044e) ? ' ' : (char) 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a4) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a5) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c2) ? (char) 0 : (char) 0) | (c5155q.m8520g(interfaceC7738q) ? (char) 0 : (char) 0);
        if ((i10 & 306783379) == 306783378 && (i11 & 599187) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
            c5155q2 = c5155q;
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            boolean m6374O = AbstractC3488b.m6374O(c7851f6.f32276n);
            float m6840b = c3679c.m6840b();
            Iterator it = ((List) AbstractC5157r.m8606z(C0812O.f2922j, c5155q).getValue()).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                Iterator it2 = it;
                i9 = c7851f6.f32269g;
                if (!hasNext) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((C0799B) obj).f2861a == i9) {
                    break;
                } else {
                    it = it2;
                }
            }
            C0799B c0799b = (C0799B) obj;
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context), c5155q);
            C3355a1 c3355a1 = C3355a1.f12085a;
            c3355a1.m5984g(context);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C3355a1.f12089e, c5155q);
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c3355a1.m5982d(context), c5155q);
            Object obj2 = (List) m8606z.getValue();
            Object obj3 = (Map) m8606z2.getValue();
            Object obj4 = (List) m8606z3.getValue();
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(obj3) | c5155q.m8520g(obj2) | c5155q.m8520g(obj4);
            Object m8497O = c5155q.m8497O();
            Object obj5 = C5145l.f20694a;
            if (m8520g || m8497O == obj5) {
                m8497O = AbstractC4759u.m7864F((List) m8606z.getValue(), (Map) m8606z2.getValue(), (List) m8606z3.getValue());
                c5155q.m8525i0(m8497O);
            }
            Map map = (Map) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10137L1, c5155q);
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8516e = c5155q.m8516e(i9);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O2 == obj5) {
                m8497O2 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i9, c5155q, false);
            Object m8497O3 = c5155q.m8497O();
            if (m17939u || m8497O3 == obj5) {
                m8497O3 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            List list2 = c7851f6.f32263a;
            boolean m8520g2 = c5155q.m8520g(list2);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g2 || m8497O4 == obj5) {
                m8497O4 = AbstractC3489c.m6435O(list2);
                c5155q.m8525i0(m8497O4);
            }
            List list3 = (List) m8497O4;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list2);
            Object m8497O5 = c5155q.m8497O();
            if (m7239y || m8497O5 == obj5) {
                C1123E m2338x1 = AbstractC1147p.m2338x1(list2);
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2338x1, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                Iterator it3 = m2338x1.iterator();
                while (true) {
                    C1134c c1134c = (C1134c) it3;
                    if (!((Iterator) c1134c.f3941o).hasNext()) {
                        break;
                    }
                    C1122D c1122d = (C1122D) c1134c.next();
                    linkedHashMap.put(((EpisodeItem) c1122d.f3916b).getPipeId(), Integer.valueOf(c1122d.f3915a));
                }
                c5155q.m8525i0(linkedHashMap);
                m8497O5 = linkedHashMap;
            }
            Map map2 = (Map) m8497O5;
            c5155q.m8536q(false);
            Integer num = (Integer) interfaceC5122Z2.getValue();
            int intValue = num != null ? num.intValue() : AbstractC3489c.m6485v(Double.valueOf(c7851f6.m13462g().getNumber()), list3);
            int size = list3.size() - 1;
            if (size < 0) {
                size = 0;
            }
            int m6301E = AbstractC3487a.m6301E(intValue, 0, size);
            List list4 = C1157z.f3959m;
            if (!m6374O) {
                if (AbstractC7049p.m12354c1((String) interfaceC5122Z.getValue())) {
                    C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list3);
                    List list5 = c3934p1 != null ? c3934p1.f14394b : null;
                    if (list5 != null) {
                        list = list5;
                        c5155q2 = c5155q;
                        AbstractC5157r.m8572a(AbstractC0203L.m505f(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q, AbstractC4425t0.f17068a), AbstractC6929b.m12224b(-1294681879, new C8128i7(interfaceC7738q, c7851f6, z8, interfaceC5040a, interfaceC5040a2, c3374e0, z9, z10, z11, z12, interfaceC5040a3, m6840b, interfaceC5044e, interfaceC5042c, interfaceC5040a4, interfaceC5040a5, c10257p, m6374O, m8606z4, interfaceC5122Z, list3, m6301E, interfaceC5122Z2, list, c3679c, map2, c0799b, interfaceC5042c2, m8606z5, map), c5155q2), c5155q2, 56);
                    }
                } else {
                    list4 = AbstractC3489c.m6438R((String) interfaceC5122Z.getValue(), list2);
                }
            }
            list = list4;
            c5155q2 = c5155q;
            AbstractC5157r.m8572a(AbstractC0203L.m505f(((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16784q, AbstractC4425t0.f17068a), AbstractC6929b.m12224b(-1294681879, new C8128i7(interfaceC7738q, c7851f6, z8, interfaceC5040a, interfaceC5040a2, c3374e0, z9, z10, z11, z12, interfaceC5040a3, m6840b, interfaceC5044e, interfaceC5042c, interfaceC5040a4, interfaceC5040a5, c10257p, m6374O, m8606z4, interfaceC5122Z, list3, m6301E, interfaceC5122Z2, list, c3679c, map2, c0799b, interfaceC5042c2, m8606z5, map), c5155q2), c5155q2, 56);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e(z8, interfaceC5040a, interfaceC5040a2, c3374e0, z9, z10, z11, z12, interfaceC5040a3, c10257p, interfaceC5044e, interfaceC5042c, interfaceC5040a4, interfaceC5040a5, interfaceC5042c2, interfaceC7738q, i8) { // from class: i5.I6

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5040a f32467A;

                /* renamed from: B */
                public final /* synthetic */ InterfaceC5042c f32468B;

                /* renamed from: C */
                public final /* synthetic */ InterfaceC7738q f32469C;

                /* renamed from: n */
                public final /* synthetic */ boolean f32471n;

                /* renamed from: o */
                public final /* synthetic */ InterfaceC5040a f32472o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5040a f32473p;

                /* renamed from: q */
                public final /* synthetic */ C3374e0 f32474q;

                /* renamed from: r */
                public final /* synthetic */ boolean f32475r;

                /* renamed from: s */
                public final /* synthetic */ boolean f32476s;

                /* renamed from: t */
                public final /* synthetic */ boolean f32477t;

                /* renamed from: u */
                public final /* synthetic */ boolean f32478u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5040a f32479v;

                /* renamed from: w */
                public final /* synthetic */ C10257p f32480w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5044e f32481x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5042c f32482y;

                /* renamed from: z */
                public final /* synthetic */ InterfaceC5040a f32483z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(32769);
                    C7851F6 c7851f62 = C7851F6.this;
                    InterfaceC5042c interfaceC5042c3 = this.f32468B;
                    InterfaceC7738q interfaceC7738q2 = this.f32469C;
                    AbstractC7985T7.m13654h(c7851f62, this.f32471n, this.f32472o, this.f32473p, this.f32474q, this.f32475r, this.f32476s, this.f32477t, this.f32478u, this.f32479v, this.f32480w, this.f32481x, this.f32482y, this.f32483z, this.f32467A, interfaceC5042c3, interfaceC7738q2, (C5155q) obj6, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i */
    public static final void m13655i(InterfaceC5040a interfaceC5040a, String str, C5155q c5155q, int i8) {
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-985840514);
        int i10 = i8 | (c5155q2.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q2.m8520g(str) ? 32 : 16);
        if ((i10 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            i9 = i8;
        } else {
            C7735n c7735n = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, fillElement);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            AbstractC4237E3.m7395b(AbstractC1965l.m4113g(EnumC3170a.f11368F, new Object[0], null, 6).m5556e(null), null, C10548x.f44717e, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q2, 384, 0, 65530);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            i9 = i8;
            AbstractC4362g2.m7470e(interfaceC5040a, AbstractC3692p.m6856a(c7735n, m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q, 6, 4), false, null, m6858c.m6860b(AbstractC4233E.m7393h(c5155q)), null, AbstractC6929b.m12224b(373100343, new C3968w0(str, 21), c5155q), c5155q, (i10 & 14) | 805306368, 492);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(interfaceC5040a, (Object) str, i9, 17);
        }
    }

    /* renamed from: j */
    public static final void m13656j(C7851F6 c7851f6, List list, Set set, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-556669844);
        int i9 = (i8 & 6) == 0 ? (c5155q2.m8524i(c7851f6) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(list) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(set) ? 256 : 128;
        }
        int i10 = 2048;
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(5004770);
            boolean m8524i = c5155q2.m8524i(c7851f6);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                m8497O = new C7911L6(c7851f6, 0);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O;
            c5155q2.m8536q(false);
            for (C7994U7 c7994u7 : AbstractC1147p.m2324j1(list, new C1554K(27, interfaceC5042c2))) {
                boolean booleanValue = ((Boolean) interfaceC5042c2.mo350c(c7994u7)).booleanValue();
                String m13669w = m13669w(c7994u7, c7851f6);
                String m13668v = m13668v(c7994u7, c7851f6, set, booleanValue);
                InterfaceC7738q m11426u = AbstractC6513v.m11426u(C7735n.f31624m, (!c7994u7.f33524f || booleanValue) ? 1.0f : 0.5f);
                c5155q2.m8506Y(-1633490746);
                boolean m8520g = ((i9 & 7168) == i10) | c5155q2.m8520g(c7994u7);
                Object m8497O2 = c5155q2.m8497O();
                if (m8520g || m8497O2 == c5112u) {
                    m8497O2 = new C6971Q(interfaceC5042c, 20, c7994u7);
                    c5155q2.m8525i0(m8497O2);
                }
                c5155q2.m8536q(false);
                AbstractC4537L.m7583a(m13669w, booleanValue, (InterfaceC5040a) m8497O2, m11426u, m13668v, null, false, false, null, c5155q2, 100663296, 736);
                c5155q2 = c5155q;
                interfaceC5042c2 = interfaceC5042c2;
                i9 = i9;
                c5112u = c5112u;
                i10 = 2048;
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4198w1(c7851f6, list, set, interfaceC5042c, i8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v75, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r5v46, types: [i0.q] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v77 */
    /* renamed from: k */
    public static final void m13657k(final C7851F6 c7851f6, final InterfaceC5044e interfaceC5044e, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final C10257p c10257p, InterfaceC5040a interfaceC5040a3, C3699w c3699w, boolean z8, int i8, C5155q c5155q, final int i9, final int i10) {
        InterfaceC5040a interfaceC5040a4;
        C3699w c3699w2;
        final boolean z9;
        int i11;
        InterfaceC5122Z interfaceC5122Z;
        List list;
        List list2;
        boolean equals;
        List list3;
        C5155q c5155q2;
        Map map;
        Object obj;
        int i12;
        InterfaceC5040a interfaceC5040a5;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5122Z interfaceC5122Z3;
        C5112U c5112u;
        int i13;
        boolean z10;
        InterfaceC5122Z interfaceC5122Z4;
        LinkedHashSet linkedHashSet;
        InterfaceC5122Z interfaceC5122Z5;
        List list4;
        C5112U c5112u2;
        C10257p c10257p2;
        final C3699w c3699w3;
        final int i14;
        final InterfaceC5040a interfaceC5040a6;
        C5112U c5112u3;
        boolean m8520g;
        Object m8497O;
        boolean z11;
        Object obj2;
        Category category;
        boolean z12;
        InterfaceC5040a interfaceC5040a7;
        C5155q c5155q3;
        C5155q c5155q4 = c5155q;
        c5155q4.m8509a0(-452871102);
        int i15 = (i9 & 6) == 0 ? (c5155q4.m8524i(c7851f6) ? 4 : 2) | i9 : i9;
        if ((i9 & 48) == 0) {
            i15 |= c5155q4.m8524i(interfaceC5044e) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i15 |= c5155q4.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i15 |= c5155q4.m8524i(interfaceC5040a) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i15 |= c5155q4.m8524i(interfaceC5040a2) ? 16384 : 8192;
        }
        if ((i9 & 196608) == 0) {
            i15 |= c5155q4.m8520g(c10257p) ? 131072 : 65536;
        }
        int i16 = i10 & 64;
        if (i16 != 0) {
            i15 |= 1572864;
            interfaceC5040a4 = interfaceC5040a3;
        } else {
            interfaceC5040a4 = interfaceC5040a3;
            if ((i9 & 1572864) == 0) {
                i15 |= c5155q4.m8524i(interfaceC5040a4) ? 1048576 : 524288;
            }
        }
        int i17 = 128 & i10;
        if (i17 != 0) {
            i15 |= 12582912;
            c3699w2 = c3699w;
        } else {
            c3699w2 = c3699w;
            if ((i9 & 12582912) == 0) {
                i15 |= c5155q4.m8520g(c3699w2) ? 8388608 : 4194304;
            }
        }
        int i18 = i10 & 256;
        if (i18 != 0) {
            i15 |= 100663296;
            z9 = z8;
        } else {
            z9 = z8;
            if ((i9 & 100663296) == 0) {
                i15 |= c5155q4.m8522h(z9) ? 67108864 : 33554432;
            }
        }
        int i19 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i19 != 0) {
            i15 |= 805306368;
            i11 = i8;
        } else {
            i11 = i8;
            if ((i9 & 805306368) == 0) {
                i15 |= c5155q4.m8516e(i11) ? 536870912 : 268435456;
            }
        }
        if ((i15 & 306783379) == 306783378 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            interfaceC5040a6 = interfaceC5040a4;
            c10257p2 = c10257p;
            c3699w3 = c3699w2;
            i14 = i11;
        } else {
            if (i16 != 0) {
                interfaceC5040a4 = null;
            }
            C3699w c3699w4 = i17 != 0 ? null : c3699w2;
            boolean z13 = i18 != 0 ? true : z9;
            if (i19 != 0) {
                i11 = 0;
            }
            C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
            c5155q4.m8506Y(-1417395180);
            Object m8530l = c5155q4.m8530l(AbstractC9300h2.f39203a);
            C7729h c7729h = C7723b.f31609w;
            C7735n c7735n = C7735n.f31624m;
            C5112U c5112u4 = C5145l.f20694a;
            final int i20 = i11;
            if (m8530l != null) {
                if (z13) {
                    InterfaceC7738q m10184c = AbstractC6070f.m10184c(AbstractC6093a.m10257b(AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), c3679c.m6840b(), 6), c10257p), c3679c.m6847i(), 2);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q4, 48);
                    int i21 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10184c);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i21))) {
                        AbstractC10303E.m16437A(i21, c5155q4, i21, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    C3617M c3617m = ((C4272L3) c5155q4.m8530l(AbstractC4277M3.f16205a)).f16153n;
                    long j8 = ((C4370i0) c5155q4.m8530l(AbstractC4380k0.f16860a)).f16768a;
                    interfaceC5040a7 = interfaceC5040a4;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    int i22 = i15;
                    AbstractC4237E3.m7395b("Frog-Source", new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 6, 0, 65528);
                    C5155q c5155q5 = c5155q;
                    Category category2 = c7851f6.f32266d;
                    Category category3 = Category.DUB;
                    if (category2 == category3) {
                        category3 = Category.SUB;
                    }
                    c5155q5.m8506Y(1731702124);
                    List list5 = c7851f6.f32268f;
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        Iterator it = list5.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            C7994U7 c7994u7 = (C7994U7) it.next();
                            if (c7994u7.f33520b == category3 && c7994u7.f33521c) {
                                C12263z1 c12263z1 = C12263z1.f51811a;
                                if (AbstractC3369d0.m6023f(C12263z1.m19473a(c7994u7.f33519a))) {
                                    c5155q5.m8506Y(-1633490746);
                                    boolean m8516e = c5155q5.m8516e(category3.ordinal()) | ((i22 & 896) == 256);
                                    Object m8497O2 = c5155q5.m8497O();
                                    if (m8516e || m8497O2 == c5112u4) {
                                        m8497O2 = new C7871H6(interfaceC5042c, category3);
                                        c5155q5.m8525i0(m8497O2);
                                    }
                                    c5155q5.m8536q(false);
                                    AbstractC4362g2.m7470e((InterfaceC5040a) m8497O2, null, false, null, null, null, AbstractC6929b.m12224b(-617303856, new C3933p0(15, category3), c5155q5), c5155q5, 805306368, 510);
                                    c5155q5 = c5155q5;
                                }
                            }
                        }
                    }
                    c5155q5.m8536q(false);
                    c5155q5.m8536q(true);
                    c5155q3 = c5155q5;
                } else {
                    interfaceC5040a7 = interfaceC5040a4;
                    c5155q3 = c5155q4;
                }
                c5155q3.m8536q(false);
                C5154p0 m8541v = c5155q3.m8541v();
                if (m8541v != null) {
                    final C3699w c3699w5 = c3699w4;
                    final int i23 = 1;
                    final boolean z14 = z13;
                    final InterfaceC5040a interfaceC5040a8 = interfaceC5040a7;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: i5.R6
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj3, Object obj4) {
                            switch (i23) {
                                case 0:
                                    ((Integer) obj4).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                    int i24 = i20;
                                    AbstractC7985T7.m13657k(c7851f6, interfaceC5044e, interfaceC5042c, interfaceC5040a, interfaceC5040a2, c10257p, interfaceC5040a8, c3699w5, z14, i24, (C5155q) obj3, m8587h0, i10);
                                    break;
                                default:
                                    ((Integer) obj4).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                    int i25 = i20;
                                    AbstractC7985T7.m13657k(c7851f6, interfaceC5044e, interfaceC5042c, interfaceC5040a, interfaceC5040a2, c10257p, interfaceC5040a8, c3699w5, z14, i25, (C5155q) obj3, m8587h02, i10);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            C3699w c3699w6 = c3699w4;
            InterfaceC5040a interfaceC5040a9 = interfaceC5040a4;
            int i24 = i15;
            boolean z15 = z13;
            c5155q4.m8536q(false);
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10249g2, c5155q4);
            Set set = (Set) m8606z.getValue();
            c5155q4.m8506Y(5004770);
            boolean m8520g2 = c5155q4.m8520g(set);
            Object m8497O3 = c5155q4.m8497O();
            Object obj3 = m8497O3;
            if (m8520g2 || m8497O3 == c5112u4) {
                Set set2 = (Set) m8606z.getValue();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    linkedHashSet2.add(((EnumC2884d2) it2.next()).f10366n);
                }
                c5155q4.m8525i0(linkedHashSet2);
                obj3 = linkedHashSet2;
            }
            LinkedHashSet linkedHashSet3 = (LinkedHashSet) obj3;
            c5155q4.m8536q(false);
            List m13465j = c7851f6.m13465j();
            c5155q4.m8506Y(-1633490746);
            boolean m8520g3 = c5155q4.m8520g(m13465j) | c5155q4.m8520g(linkedHashSet3);
            Object m8497O4 = c5155q4.m8497O();
            if (m8520g3 || m8497O4 == c5112u4) {
                m8497O4 = AbstractC7920M5.m13547c(c7851f6.m13465j(), linkedHashSet3);
                c5155q4.m8525i0(m8497O4);
            }
            List list6 = (List) m8497O4;
            c5155q4.m8536q(false);
            Object[] objArr = new Object[0];
            c5155q4.m8506Y(1849434622);
            Object m8497O5 = c5155q4.m8497O();
            if (m8497O5 == c5112u4) {
                m8497O5 = new C6365P(18);
                c5155q4.m8525i0(m8497O5);
            }
            c5155q4.m8536q(false);
            List list7 = list6;
            InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr, null, (InterfaceC5040a) m8497O5, c5155q4, 3072, 6);
            Object[] objArr2 = new Object[0];
            c5155q4.m8506Y(1849434622);
            Object m8497O6 = c5155q4.m8497O();
            if (m8497O6 == c5112u4) {
                m8497O6 = new C6365P(19);
                c5155q4.m8525i0(m8497O6);
            }
            c5155q4.m8536q(false);
            InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) AbstractC3489c.m6472m0(objArr2, null, (InterfaceC5040a) m8497O6, c5155q4, 3072, 6);
            c5155q4.m8506Y(-1633490746);
            boolean m8520g4 = c5155q4.m8520g(interfaceC5122Z7) | c5155q4.m8524i(list7);
            Object m8497O7 = c5155q4.m8497O();
            if (m8520g4 || m8497O7 == c5112u4) {
                m8497O7 = new C8148k7(list7, interfaceC5122Z7, null);
                c5155q4.m8525i0(m8497O7);
            }
            c5155q4.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q4, list7);
            List list8 = c7851f6.f32268f;
            EnumC8040a enumC8040a = (EnumC8040a) interfaceC5122Z6.getValue();
            String str = (String) interfaceC5122Z7.getValue();
            c5155q4.m8506Y(-1224400529);
            boolean m8520g5 = c5155q4.m8520g(list8);
            Map map2 = c7851f6.f32288z;
            boolean m8520g6 = m8520g5 | c5155q4.m8520g(map2) | c5155q4.m8516e(enumC8040a.ordinal()) | c5155q4.m8520g(str);
            Object m8497O8 = c5155q4.m8497O();
            if (m8520g6 || m8497O8 == c5112u4) {
                EnumC8040a enumC8040a2 = (EnumC8040a) interfaceC5122Z6.getValue();
                String str2 = (String) interfaceC5122Z7.getValue();
                String str3 = AbstractC7920M5.f32873a;
                AbstractC5444k.m9028h(map2, "capabilities");
                AbstractC5444k.m9028h(enumC8040a2, "audio");
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list8.iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    InterfaceC5122Z interfaceC5122Z8 = interfaceC5122Z7;
                    C7994U7 c7994u72 = (C7994U7) next;
                    Iterator it4 = it3;
                    Category category4 = enumC8040a2.f33829n;
                    EnumC8040a enumC8040a3 = enumC8040a2;
                    if (category4 != null && c7994u72.f33520b != category4) {
                        list2 = list7;
                        equals = false;
                    } else if (str2 == null) {
                        list2 = list7;
                        equals = true;
                    } else {
                        C12263z1 c12263z12 = C12263z1.f51811a;
                        String m19473a = C12263z1.m19473a(c7994u72.f33519a);
                        if (m19473a != null) {
                            equals = str2.equals(m19473a);
                            list2 = list7;
                        } else {
                            list2 = list7;
                            C7910L5 c7910l5 = (C7910L5) map2.get(new C0911j(c7994u72.f33519a, c7994u72.f33523e));
                            if (c7910l5 == null) {
                                c7910l5 = new C7910L5();
                            }
                            Set set3 = c7994u72.f33520b == Category.DUB ? c7910l5.f32786a : c7910l5.f32787b;
                            equals = (!c7910l5.f32790e || set3.isEmpty()) ? str2.equals(AbstractC7920M5.f32873a) : set3.contains(str2);
                        }
                    }
                    if (equals) {
                        arrayList.add(next);
                    }
                    interfaceC5122Z7 = interfaceC5122Z8;
                    it3 = it4;
                    enumC8040a2 = enumC8040a3;
                    list7 = list2;
                }
                interfaceC5122Z = interfaceC5122Z7;
                list = list7;
                c5155q4.m8525i0(arrayList);
                m8497O8 = arrayList;
            } else {
                interfaceC5122Z = interfaceC5122Z7;
                list = list7;
            }
            List list9 = (List) m8497O8;
            boolean m7239y = AbstractC4069E1.m7239y(c5155q4, false, -1633490746, list8);
            String str4 = c7851f6.f32265c;
            boolean m8520g7 = m7239y | c5155q4.m8520g(str4);
            Object m8497O9 = c5155q4.m8497O();
            if (m8520g7 || m8497O9 == c5112u4) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : list8) {
                    if (AbstractC5444k.m9023c(((C7994U7) obj4).f33519a, str4)) {
                        arrayList2.add(obj4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                int size = arrayList2.size();
                int i25 = 0;
                while (i25 < size) {
                    Object obj5 = arrayList2.get(i25);
                    i25++;
                    arrayList3.add(((C7994U7) obj5).f33520b);
                }
                m8497O9 = AbstractC1147p.m2295G0(arrayList3);
                c5155q4.m8525i0(m8497O9);
            }
            List list10 = (List) m8497O9;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
            if (m507h == c5112u4) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q4.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z9 = (InterfaceC5122Z) m507h;
            c5155q4.m8536q(false);
            C4221B2 m7507f = AbstractC4416r1.m7507f(6, 2, c5155q4);
            c5155q4.m8506Y(1849434622);
            Object m8497O10 = c5155q4.m8497O();
            if (m8497O10 == c5112u4) {
                m8497O10 = AbstractC5157r.m8562Q(i20);
                c5155q4.m8525i0(m8497O10);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O10;
            c5155q4.m8536q(false);
            Integer valueOf = Integer.valueOf(i20);
            c5155q4.m8506Y(-1224400529);
            int i26 = i24 & 7168;
            boolean z16 = (i26 == 2048) | ((1879048192 & i24) == 536870912);
            Object m8497O11 = c5155q4.m8497O();
            if (z16 || m8497O11 == c5112u4) {
                list3 = list10;
                c5155q2 = c5155q4;
                map = map2;
                obj = null;
                C8158l7 c8158l7 = new C8158l7(i20, interfaceC5040a, c5130d0, interfaceC5122Z9, null);
                i12 = i20;
                interfaceC5040a5 = interfaceC5040a;
                interfaceC5122Z2 = interfaceC5122Z9;
                c5155q2.m8525i0(c8158l7);
                m8497O11 = c8158l7;
            } else {
                i12 = i20;
                map = map2;
                interfaceC5122Z2 = interfaceC5122Z9;
                list3 = list10;
                obj = null;
                c5155q2 = c5155q4;
                interfaceC5040a5 = interfaceC5040a;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q2, valueOf);
            c5155q2.m8506Y(-1417299599);
            if (z15) {
                ?? m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), c3679c.m6840b(), 4);
                Object obj6 = (c3699w6 == null || !c3699w6.m6868a()) ? obj : c3699w6;
                c5155q2.m8506Y(-1417295188);
                if (obj6 == null) {
                    obj2 = obj;
                    z11 = false;
                } else {
                    c5155q2.m8506Y(5004770);
                    boolean m8520g8 = c5155q2.m8520g(obj6);
                    Object m8497O12 = c5155q2.m8497O();
                    if (m8520g8 || m8497O12 == c5112u4) {
                        m8497O12 = new C5370l1(16, obj6);
                        c5155q2.m8525i0(m8497O12);
                    }
                    z11 = false;
                    c5155q2.m8536q(false);
                    obj2 = AbstractC6093a.m10256a(c7735n, (InterfaceC5042c) m8497O12);
                }
                c5155q2.m8536q(z11);
                ?? r52 = obj2;
                if (obj2 == null) {
                    r52 = c7735n;
                }
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(m10198i.mo483j(r52));
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), c7729h, c5155q2, 54);
                int i27 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10182a);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j2);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b2);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i27))) {
                    AbstractC10303E.m16437A(i27, c5155q2, i27, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c2);
                C12263z1 c12263z13 = C12263z1.f51811a;
                String m8442m = AbstractC5147m.m8442m(C12263z1.m19477e(str4), AbstractC5444k.m9023c(str4, c7851f6.f32284v) ? " ★" : "");
                SourceVariant sourceVariant = c7851f6.f32267e;
                boolean m13546b = AbstractC7920M5.m13546b(str4, sourceVariant, map);
                boolean z17 = !list9.isEmpty();
                c5155q2.m8506Y(-1633490746);
                boolean z18 = i26 == 2048;
                Object m8497O13 = c5155q2.m8497O();
                if (z18 || m8497O13 == c5112u4) {
                    m8497O13 = new C4771G(interfaceC5040a5, interfaceC5122Z2, 10);
                    c5155q2.m8525i0(m8497O13);
                }
                c5155q2.m8536q(false);
                interfaceC5122Z3 = interfaceC5122Z2;
                C5155q c5155q6 = c5155q2;
                m13649c(m8442m, z17, c10257p, false, false, m13546b, (InterfaceC5040a) m8497O13, c5155q6, (i24 >> 9) & 896, 24);
                Iterator it5 = list3.iterator();
                while (true) {
                    boolean hasNext = it5.hasNext();
                    category = c7851f6.f32266d;
                    if (!hasNext) {
                        break;
                    }
                    Object next2 = it5.next();
                    if (((Category) next2) != category) {
                        obj = next2;
                        break;
                    }
                }
                Category category5 = (Category) obj;
                String label = sourceVariant.getLabel();
                boolean z19 = category5 != null;
                boolean z20 = category == Category.DUB;
                c5155q6.m8506Y(-1633490746);
                boolean m8516e2 = c5155q6.m8516e(category5 == null ? -1 : category5.ordinal()) | ((i24 & 896) == 256);
                Object m8497O14 = c5155q6.m8497O();
                if (m8516e2 || m8497O14 == c5112u4) {
                    m8497O14 = new C7871H6(category5, interfaceC5042c);
                    c5155q6.m8525i0(m8497O14);
                }
                c5155q6.m8536q(false);
                m13649c(label, z19, null, z20, false, false, (InterfaceC5040a) m8497O14, c5155q6, 24576, 36);
                c5155q6.m8506Y(758625965);
                if (c3679c.m6847i() && interfaceC5040a9 != null) {
                    m13649c("Fullscreen", true, null, false, false, false, interfaceC5040a9, c5155q6, (3670016 & i24) | 24630, 44);
                }
                c5155q6.m8536q(false);
                c5155q6.m8506Y(758634959);
                boolean z21 = c7851f6.f32287y;
                if (c7851f6.f32286x || z21) {
                    C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), c7729h, c5155q6, 54);
                    int i28 = c5155q6.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q6.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q6, c7735n);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q6.m8513c0();
                    if (c5155q6.f20739O) {
                        c5155q6.m8532m(c1388j3);
                    } else {
                        c5155q6.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q6, m589b3);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q6, m8533n3);
                    C1386i c1386i3 = C1390k.f4896g;
                    if (c5155q6.f20739O || !AbstractC5444k.m9023c(c5155q6.m8497O(), Integer.valueOf(i28))) {
                        AbstractC10303E.m16437A(i28, c5155q6, i28, c1386i3);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q6, m13360c3);
                    InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, 14);
                    C5115V0 c5115v0 = AbstractC4380k0.f16860a;
                    AbstractC4352e2.m7457b(2, 0, 390, 24, ((C4370i0) c5155q6.m8530l(c5115v0)).f16768a, 0L, c5155q, m10221l);
                    i13 = i24;
                    c5112u = c5112u4;
                    AbstractC4237E3.m7395b(z21 ? "Reconnecting Miruro…" : "More servers…", null, ((C4370i0) c5155q.m8530l(c5115v0)).f16786s, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 0, 0, 65530);
                    c5155q2 = c5155q;
                    z12 = true;
                    c5155q2.m8536q(true);
                } else {
                    c5155q2 = c5155q6;
                    c5112u = c5112u4;
                    i13 = i24;
                    z12 = true;
                }
                z10 = false;
                c5155q2.m8536q(false);
                c5155q2.m8536q(z12);
            } else {
                interfaceC5122Z3 = interfaceC5122Z2;
                c5112u = c5112u4;
                i13 = i24;
                z10 = false;
            }
            InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z3;
            if (!((Boolean) AbstractC10303E.m16465s(c5155q2, z10, -1417221382, interfaceC5122Z10)).booleanValue() || c3679c.m6847i()) {
                interfaceC5122Z4 = interfaceC5122Z10;
                linkedHashSet = linkedHashSet3;
                interfaceC5122Z5 = interfaceC5122Z6;
                list4 = list9;
                c5112u2 = c5112u;
            } else {
                c5155q2.m8506Y(5004770);
                Object m8497O15 = c5155q2.m8497O();
                C5112U c5112u5 = c5112u;
                if (m8497O15 == c5112u5) {
                    m8497O15 = new C7829D4(3, interfaceC5122Z10);
                    c5155q2.m8525i0(m8497O15);
                }
                c5155q2.m8536q(z10);
                list4 = list9;
                linkedHashSet = linkedHashSet3;
                interfaceC5122Z5 = interfaceC5122Z6;
                interfaceC5122Z4 = interfaceC5122Z10;
                c5112u2 = c5112u5;
                AbstractC4416r1.m7502a((InterfaceC5040a) m8497O15, null, m7507f, 0.0f, null, AbstractC8164m3.f34807a, C10548x.f44717e, 0.0f, 0L, null, null, null, AbstractC6929b.m12224b(-240513070, new C3889g1(c7851f6, list9, list, linkedHashSet3, interfaceC5122Z6, interfaceC5122Z, interfaceC5044e, interfaceC5040a2, interfaceC5122Z10), c5155q2), c5155q, 1572870, 3994);
                c5155q2 = c5155q;
            }
            c5155q2.m8536q(false);
            if (((Boolean) interfaceC5122Z4.getValue()).booleanValue() && c3679c.m6847i()) {
                c5155q2.m8506Y(-1633490746);
                boolean z22 = (i13 & 458752) == 131072;
                Object m8497O16 = c5155q2.m8497O();
                if (z22) {
                    c5112u3 = c5112u2;
                } else {
                    c5112u3 = c5112u2;
                    if (m8497O16 != c5112u3) {
                        c10257p2 = c10257p;
                        InterfaceC5040a interfaceC5040a10 = (InterfaceC5040a) m8497O16;
                        c5155q2.m8536q(false);
                        c5155q2.m8506Y(5004770);
                        m8520g = c5155q2.m8520g(interfaceC5040a10);
                        m8497O = c5155q2.m8497O();
                        if (!m8520g || m8497O == c5112u3) {
                            m8497O = new C3954t1(10, interfaceC5040a10);
                            c5155q2.m8525i0(m8497O);
                        }
                        c5155q2.m8536q(false);
                        AbstractC6463r.m11186f((InterfaceC5040a) m8497O, new C7388o(7, false), AbstractC6929b.m12224b(392273335, new C8138j7(interfaceC5040a10, c7851f6, list4, linkedHashSet, list, interfaceC5122Z5, interfaceC5122Z, interfaceC5044e, interfaceC5040a2, 1), c5155q2), c5155q2, 432, 0);
                    }
                }
                c10257p2 = c10257p;
                m8497O16 = new C6971Q(interfaceC5122Z4, 19, c10257p2);
                c5155q2.m8525i0(m8497O16);
                InterfaceC5040a interfaceC5040a102 = (InterfaceC5040a) m8497O16;
                c5155q2.m8536q(false);
                c5155q2.m8506Y(5004770);
                m8520g = c5155q2.m8520g(interfaceC5040a102);
                m8497O = c5155q2.m8497O();
                if (!m8520g) {
                }
                m8497O = new C3954t1(10, interfaceC5040a102);
                c5155q2.m8525i0(m8497O);
                c5155q2.m8536q(false);
                AbstractC6463r.m11186f((InterfaceC5040a) m8497O, new C7388o(7, false), AbstractC6929b.m12224b(392273335, new C8138j7(interfaceC5040a102, c7851f6, list4, linkedHashSet, list, interfaceC5122Z5, interfaceC5122Z, interfaceC5044e, interfaceC5040a2, 1), c5155q2), c5155q2, 432, 0);
            } else {
                c10257p2 = c10257p;
            }
            c3699w3 = c3699w6;
            i14 = i12;
            z9 = z15;
            interfaceC5040a6 = interfaceC5040a9;
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            final int i29 = 0;
            final C10257p c10257p3 = c10257p2;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: i5.R6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj32, Object obj42) {
                    switch (i29) {
                        case 0:
                            ((Integer) obj42).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            int i242 = i14;
                            AbstractC7985T7.m13657k(c7851f6, interfaceC5044e, interfaceC5042c, interfaceC5040a, interfaceC5040a2, c10257p3, interfaceC5040a6, c3699w3, z9, i242, (C5155q) obj32, m8587h0, i10);
                            break;
                        default:
                            ((Integer) obj42).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                            int i252 = i14;
                            AbstractC7985T7.m13657k(c7851f6, interfaceC5044e, interfaceC5042c, interfaceC5040a, interfaceC5040a2, c10257p3, interfaceC5040a6, c3699w3, z9, i252, (C5155q) obj32, m8587h02, i10);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: l */
    public static final void m13658l(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0187  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13659m(C0183B c0183b, C7851F6 c7851f6, List list, Set set, List list2, EnumC8040a enumC8040a, InterfaceC5042c interfaceC5042c, String str, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        String m8427F;
        int size;
        String str2;
        String str3;
        c5155q.m8509a0(-1607376763);
        if ((i8 & 48) == 0) {
            i9 = (c5155q.m8524i(c7851f6) ? 32 : 16) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(list) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(set) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(list2) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8516e(enumC8040a.ordinal()) ? 131072 : 65536;
        }
        if ((1572864 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 1048576 : 524288;
        }
        if ((12582912 & i8) == 0) {
            i9 |= c5155q.m8520g(str) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c2) ? 67108864 : 33554432;
        }
        if ((805306368 & i8) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c3) ? 536870912 : 268435456;
        }
        int i10 = i9;
        int i11 = c5155q.m8524i(interfaceC5040a) ? 4 : 2;
        if ((306783377 & i10) == 306783376 && (i11 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Show");
            int i12 = i10 >> 12;
            AbstractC6513v.m11424s(enumC8040a, interfaceC5042c, list2, str, interfaceC5042c2, !AbstractC7920M5.m13545a(c7851f6.f32268f, c7851f6.f32288z), null, c5155q, (i12 & 57344) | ((i10 >> 15) & 126) | ((i10 >> 6) & 896) | (i12 & 7168));
            boolean z8 = c7851f6.f32287y;
            boolean z9 = c7851f6.f32286x;
            if (z8) {
                size = list.size();
                str2 = "Reconnecting Miruro… ";
                str3 = " choices available";
            } else if (z9) {
                size = list.size();
                str2 = "Finding sources… ";
                str3 = " so far";
            } else {
                String str4 = c7851f6.f32284v;
                if (AbstractC5444k.m9023c(str4, "auto")) {
                    m8427F = "Applies to this episode only";
                } else {
                    C12263z1 c12263z1 = C12263z1.f51811a;
                    m8427F = AbstractC5147m.m8427F("This episode only · Settings pins ", C12263z1.m19477e(str4));
                }
                AbstractC4537L.m7584b(0, 2, c5155q, null, m8427F);
                AbstractC4537L.m7586d(6, 2, c5155q, null, "Server");
                c5155q.m8506Y(1499195386);
                if (list.isEmpty()) {
                    AbstractC4582z.m7610i(z9 ? "Looking for servers that carry this episode…" : "No server matches these filters.", null, null, c5155q, 0, 6);
                }
                c5155q.m8536q(false);
                m13656j(c7851f6, list, set, interfaceC5042c3, c5155q, ((i10 >> 3) & 1022) | ((i10 >> 18) & 7168));
                if (!c7851f6.m13463h()) {
                    AbstractC4537L.m7586d(6, 2, c5155q, null, "More servers");
                    boolean z10 = c7851f6.f32287y;
                    AbstractC4554b0.m7596b(z10 ? "Retrying Miruro…" : "Retry Miruro servers", null, "Ask Miruro again for its servers", null, interfaceC5040a, !z10, false, z10, false, null, null, null, c5155q, ((i11 << 12) & 57344) | 384, 0, 8010);
                }
            }
            m8427F = AbstractC0203L.m513n(str2, size, str3);
            AbstractC4537L.m7584b(0, 2, c5155q, null, m8427F);
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Server");
            c5155q.m8506Y(1499195386);
            if (list.isEmpty()) {
            }
            c5155q.m8536q(false);
            m13656j(c7851f6, list, set, interfaceC5042c3, c5155q, ((i10 >> 3) & 1022) | ((i10 >> 18) & 7168));
            if (!c7851f6.m13463h()) {
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7931N6(c0183b, c7851f6, list, set, list2, enumC8040a, interfaceC5042c, str, interfaceC5042c2, interfaceC5042c3, interfaceC5040a, i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x064f, code lost:
    
        if (r5.m6065j() == true) goto L250;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x06e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0704 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0859  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x09d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0a77 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0b11 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0b41 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0b60  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0bad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0c14 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0c59 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0e4f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0e76 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0e96  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0ea3  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0ebc  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0edd  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0eef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0f32  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0f41 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0f70  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0f7b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0f83  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0f72  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0f34  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0ee1  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0e54  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0aaf  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0a33 A[LOOP:5: B:402:0x0a31->B:403:0x0a33, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0937  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x07aa  */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [W.q] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v69, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v64, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r81v0 */
    /* JADX WARN: Type inference failed for: r81v1, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r81v2 */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13660n(final C7851F6 c7851f6, final boolean z8, final boolean z9, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final InterfaceC5040a interfaceC5040a4, final InterfaceC5040a interfaceC5040a5, final InterfaceC5040a interfaceC5040a6, final InterfaceC5040a interfaceC5040a7, final InterfaceC5044e interfaceC5044e, final InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a8, final InterfaceC5040a interfaceC5040a9, final InterfaceC5042c interfaceC5042c2, final InterfaceC5040a interfaceC5040a10, final InterfaceC5040a interfaceC5040a11, final InterfaceC5042c interfaceC5042c3, final InterfaceC5045f interfaceC5045f, final InterfaceC5045f interfaceC5045f2, final InterfaceC5044e interfaceC5044e2, final InterfaceC5042c interfaceC5042c4, final boolean z10, final InterfaceC5042c interfaceC5042c5, final InterfaceC5040a interfaceC5040a12, final InterfaceC5040a interfaceC5040a13, final InterfaceC5044e interfaceC5044e3, final InterfaceC5042c interfaceC5042c6, C5155q c5155q, final int i8) {
        C8025Y2 c8025y2;
        String str;
        int i9;
        List list;
        C3679c c3679c;
        ?? m13469n;
        boolean z11;
        Iterator it;
        SourceVariant sourceVariant;
        Object obj;
        C7837E2 c7837e2;
        Object obj2;
        Object obj3;
        boolean z12;
        StreamItem streamItem;
        InterfaceC5122Z interfaceC5122Z;
        boolean z13;
        final InterfaceC5122Z m8606z;
        InterfaceC5122Z m8606z2;
        boolean m8516e;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z2;
        boolean m8520g;
        Object m8497O2;
        InterfaceC5122Z interfaceC5122Z3;
        C3395i1 c3395i1;
        Context context;
        StreamItem streamItem2;
        String str2;
        int i10;
        List list2;
        C3679c c3679c2;
        boolean z14;
        boolean z15;
        boolean z16;
        C3374e0 c3374e0;
        int i11;
        Object obj4;
        InterfaceC5122Z interfaceC5122Z4;
        String str3;
        Object obj5;
        C3395i1 c3395i12;
        String str4;
        String str5;
        boolean z17;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC2717d interfaceC2717d;
        ?? r15;
        final Context context2;
        final C3374e0 c3374e02;
        InterfaceC5122Z interfaceC5122Z7;
        Object obj6;
        final String str6;
        int i12;
        Object m413y;
        final InterfaceC5122Z interfaceC5122Z8;
        Object m413y2;
        Object m413y3;
        InterfaceC5122Z interfaceC5122Z9;
        boolean m8520g2;
        Object m8497O3;
        int size;
        int i13;
        List list3;
        boolean m8522h;
        boolean booleanValue;
        ?? r3;
        Object m413y4;
        final InterfaceC5122Z interfaceC5122Z10;
        Object m413y5;
        Object m413y6;
        InterfaceC5122Z interfaceC5122Z11;
        boolean m8520g3;
        Object m8497O4;
        boolean m8524i;
        Object m8497O5;
        C6922j m6382Y;
        final Integer valueOf;
        final StreamItem streamItem3;
        final boolean z18;
        boolean m8524i2;
        Object m8497O6;
        C6922j c6922j;
        InterfaceC5122Z interfaceC5122Z12;
        InterfaceC5122Z interfaceC5122Z13;
        Context context3;
        C7851F6 c7851f62;
        final boolean z19;
        final InterfaceC5122Z interfaceC5122Z14;
        boolean m8524i3;
        Object m8497O7;
        final boolean z20;
        final C3374e0 c3374e03;
        InterfaceC5122Z interfaceC5122Z15;
        InterfaceC5122Z interfaceC5122Z16;
        InterfaceC5122Z interfaceC5122Z17;
        StreamItem streamItem4;
        C5155q c5155q2;
        boolean z21;
        boolean m8522h2;
        Object m8497O8;
        Object m8497O9;
        C10257p c10257p;
        Object m413y7;
        C0396I m974a;
        Object m8497O10;
        int i14;
        C3679c c3679c3;
        boolean m8520g4;
        Object m8497O11;
        C3679c c3679c4;
        int i15;
        int i16;
        C10257p c10257p2;
        Boolean valueOf2;
        Boolean valueOf3;
        boolean m8520g5;
        Object m8497O12;
        Boolean bool;
        Boolean bool2;
        C0396I c0396i;
        boolean z22;
        InterfaceC5122Z interfaceC5122Z18;
        C5130d0 c5130d0;
        int i17;
        C5130d0 c5130d02;
        int i18;
        String str7;
        String m8443n;
        String str8;
        final C7851F6 c7851f63 = c7851f6;
        C5155q c5155q3 = c5155q;
        String str9 = "Movie";
        c5155q3.m8509a0(-560635482);
        int i19 = i8 | (c5155q3.m8524i(c7851f63) ? 4 : 2) | (c5155q3.m8522h(z8) ? 32 : 16) | (c5155q3.m8522h(false) ? 256 : 128) | (c5155q3.m8522h(z9) ? 2048 : 1024) | (c5155q3.m8524i(interfaceC5040a) ? 16384 : 8192) | (c5155q3.m8524i(interfaceC5040a3) ? 1048576 : 524288) | (c5155q3.m8524i(interfaceC5040a4) ? 8388608 : 4194304) | (c5155q3.m8524i(interfaceC5040a5) ? 67108864 : 33554432) | (c5155q3.m8524i(interfaceC5040a6) ? 536870912 : 268435456);
        int i20 = 1572864 | (c5155q3.m8524i(interfaceC5040a7) ? 4 : 2) | (c5155q3.m8524i(interfaceC5044e) ? 32 : 16) | (c5155q3.m8524i(interfaceC5042c) ? 256 : 128) | (c5155q3.m8524i(interfaceC5040a8) ? 2048 : 1024) | (c5155q3.m8524i(interfaceC5040a9) ? 16384 : 8192) | (c5155q3.m8524i(interfaceC5042c2) ? 131072 : 65536) | (c5155q3.m8524i(interfaceC5040a11) ? 8388608 : 4194304) | (c5155q3.m8524i(interfaceC5042c3) ? 67108864 : 33554432) | (c5155q3.m8524i(interfaceC5045f) ? 536870912 : 268435456);
        int i21 = 24960 | (c5155q3.m8524i(interfaceC5045f2) ? (char) 4 : (char) 2) | (c5155q3.m8524i(interfaceC5044e2) ? ' ' : (char) 16) | (c5155q3.m8522h(z10) ? (char) 2048 : (char) 1024) | (c5155q3.m8524i(interfaceC5040a12) ? (char) 0 : (char) 0) | (c5155q3.m8524i(interfaceC5040a13) ? (char) 0 : (char) 0) | (c5155q3.m8524i(interfaceC5044e3) ? (char) 0 : (char) 0) | (c5155q3.m8524i(interfaceC5042c6) ? (char) 0 : (char) 0);
        if ((i19 & 306783379) == 306783378 && (i20 & 306783379) == 306783378 && (i21 & 38347923) == 38347922 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            Object obj7 = C5145l.f20694a;
            Context context4 = (Context) c5155q3.m8530l(AndroidCompositionLocals_androidKt.m10279c());
            C3679c c3679c5 = (C3679c) c5155q3.m8530l(AbstractC3682f.m6851d());
            boolean m6374O = AbstractC3488b.m6374O(c7851f63.f32276n);
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10241f0, c5155q3);
            int m13458c = c7851f63.m13458c();
            c5155q3.m8506Y(-1633490746);
            boolean m8520g6 = c5155q3.m8520g(c7851f63.f32279q) | c5155q3.m8516e(m13458c);
            Object m8497O13 = c5155q3.m8497O();
            if (m8520g6 || m8497O13 == obj7) {
                String str10 = c7851f63.f32279q;
                String obj8 = str10 != null ? AbstractC7049p.m12333E1(AbstractC8939a.m14907a("\\s+").m12327g(AbstractC8939a.m14907a("<[^>]+>").m12327g(str10, " "), " ")).toString() : null;
                m8497O13 = obj8 == null ? "" : obj8;
                c5155q3.m8525i0(m8497O13);
            }
            String str11 = (String) m8497O13;
            c5155q3.m8539t();
            Integer valueOf4 = Integer.valueOf(c7851f63.m13458c());
            c5155q3.m8506Y(5004770);
            boolean m8524i4 = c5155q3.m8524i(c7851f63);
            Object m8497O14 = c5155q3.m8497O();
            if (m8524i4 || m8497O14 == obj7) {
                m8497O14 = new C7802A7(c7851f63, null);
                c5155q3.m8525i0(m8497O14);
            }
            c5155q3.m8539t();
            InterfaceC5122Z m8567V = AbstractC5157r.m8567V(null, valueOf4, (InterfaceC5044e) m8497O14, c5155q3, 6);
            InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10085B, c5155q3);
            Integer m13470o = c7851f63.m13470o(((Boolean) m8606z4.getValue()).booleanValue());
            boolean m13457a = c7851f63.m13457a(((Boolean) m8606z4.getValue()).booleanValue());
            List list4 = c7851f63.f32263a;
            if (m6374O || !c7851f63.m13459d()) {
                c8025y2 = null;
            } else {
                if (c7851f63.m13457a(true)) {
                    C8243u2 c8243u2 = c7851f63.f32282t;
                    if (c8243u2 == null || (str8 = c8243u2.f35394b) == null) {
                        str8 = "next season";
                    }
                } else {
                    Integer m13470o2 = c7851f63.m13470o(true);
                    if (m13470o2 == null || (str8 = AbstractC5147m.m8427F("Episode ", ((EpisodeItem) list4.get(m13470o2.intValue())).getDisplayNumber())) == null) {
                        str8 = "next episode";
                    }
                }
                c8025y2 = new C8025Y2(str8, interfaceC5040a7);
            }
            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10249g2, c5155q3);
            Set set = (Set) m8606z5.getValue();
            c5155q3.m8506Y(-1633490746);
            boolean m8520g7 = c5155q3.m8520g(c7851f63) | c5155q3.m8520g(set);
            Object m8497O15 = c5155q3.m8497O();
            if (m8520g7 || m8497O15 == obj7) {
                Set set2 = (Set) m8606z5.getValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(((EnumC2884d2) it2.next()).f10366n);
                }
                C7911L6 c7911l6 = new C7911L6(c7851f63, 1);
                str = "";
                i9 = i20;
                List m2324j1 = AbstractC1147p.m2324j1(c7851f63.m13469n(), new C1554K(28, c7911l6));
                list = list4;
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
                Iterator it3 = m2324j1.iterator();
                while (it3.hasNext()) {
                    C7994U7 c7994u7 = (C7994U7) it3.next();
                    boolean booleanValue2 = ((Boolean) c7911l6.mo350c(c7994u7)).booleanValue();
                    C7911L6 c7911l62 = c7911l6;
                    Iterator it4 = it3;
                    C3679c c3679c6 = c3679c5;
                    arrayList.add(new C7981T3(AbstractC5147m.m8428G(c7994u7.f33519a, ":", c7994u7.f33523e.getRoute()), m13669w(c7994u7, c7851f63), c7994u7.f33521c ? m13668v(c7994u7, c7851f63, linkedHashSet, booleanValue2) : AbstractC5147m.m8427F("No episode ", c7851f63.m13462g().getDisplayNumber()), booleanValue2, c7994u7.f33521c, new C7854G(c7994u7, c7851f63, interfaceC5044e, 8)));
                    c7911l6 = c7911l62;
                    it3 = it4;
                    c3679c5 = c3679c6;
                }
                c3679c = c3679c5;
                c5155q3.m8525i0(arrayList);
                m8497O15 = arrayList;
            } else {
                str = "";
                i9 = i20;
                list = list4;
                c3679c = c3679c5;
            }
            List list5 = (List) m8497O15;
            c5155q3.m8539t();
            boolean z23 = c5155q3.m8530l(AbstractC9300h2.f39203a) != null;
            List m13469n2 = c7851f63.m13469n();
            String m13467l = c7851f63.m13467l();
            c5155q3.m8506Y(-1224400529);
            boolean m8520g8 = c5155q3.m8520g(m13469n2) | c5155q3.m8520g(m13467l) | c5155q3.m8516e(c7851f63.f32267e.ordinal()) | c5155q3.m8522h(z23);
            Object m8497O16 = c5155q3.m8497O();
            if (m8520g8 || m8497O16 == obj7) {
                if (z23) {
                    List m13469n3 = c7851f63.m13469n();
                    m13469n = new ArrayList();
                    for (Object obj9 : m13469n3) {
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        if (AbstractC3369d0.m6023f(C12263z1.m19473a(((C7994U7) obj9).f33519a))) {
                            m13469n.add(obj9);
                        }
                    }
                } else {
                    m13469n = c7851f63.m13469n();
                }
                String m13467l2 = c7851f63.m13467l();
                SourceVariant sourceVariant2 = c7851f63.f32267e;
                AbstractC5444k.m9028h(m13469n, "options");
                AbstractC5444k.m9028h(m13467l2, "provider");
                AbstractC5444k.m9028h(sourceVariant2, "variant");
                ArrayList arrayList2 = new ArrayList();
                for (Object obj10 : (Iterable) m13469n) {
                    if (((C7994U7) obj10).f33521c) {
                        arrayList2.add(obj10);
                    }
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                int size2 = arrayList2.size();
                int i22 = 0;
                while (i22 < size2) {
                    Object obj11 = arrayList2.get(i22);
                    i22++;
                    linkedHashSet2.add(((C7994U7) obj11).f33520b);
                    z23 = z23;
                }
                z11 = z23;
                Category category = Category.SUB;
                Category category2 = Category.DUB;
                if (linkedHashSet2.containsAll(AbstractC1148q.m2345h0(category, category2))) {
                    List m2345h0 = AbstractC1148q.m2345h0(category, category2);
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
                    Iterator it5 = m2345h0.iterator();
                    while (it5.hasNext()) {
                        Category category3 = (Category) it5.next();
                        if (category3 == sourceVariant2.getCategory()) {
                            c7837e2 = new C7837E2(category3, m13467l2, sourceVariant2);
                            it = it5;
                            sourceVariant = sourceVariant2;
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            it = it5;
                            int size3 = arrayList2.size();
                            sourceVariant = sourceVariant2;
                            int i23 = 0;
                            while (i23 < size3) {
                                int i24 = size3;
                                Object obj12 = arrayList2.get(i23);
                                int i25 = i23 + 1;
                                if (((C7994U7) obj12).f33520b == category3) {
                                    arrayList4.add(obj12);
                                }
                                size3 = i24;
                                i23 = i25;
                            }
                            int size4 = arrayList4.size();
                            int i26 = 0;
                            while (true) {
                                if (i26 >= size4) {
                                    obj = null;
                                    break;
                                }
                                obj = arrayList4.get(i26);
                                i26++;
                                int i27 = size4;
                                if (AbstractC5444k.m9023c(((C7994U7) obj).f33519a, m13467l2)) {
                                    break;
                                } else {
                                    size4 = i27;
                                }
                            }
                            C7994U7 c7994u72 = (C7994U7) obj;
                            if (c7994u72 == null) {
                                c7994u72 = (C7994U7) AbstractC1147p.m2299K0(arrayList4);
                            }
                            C7994U7 c7994u73 = c7994u72;
                            c7837e2 = new C7837E2(category3, c7994u73.f33519a, c7994u73.f33523e);
                        }
                        arrayList3.add(c7837e2);
                        it5 = it;
                        sourceVariant2 = sourceVariant;
                    }
                    SourceVariant sourceVariant3 = sourceVariant2;
                    int size5 = arrayList3.size();
                    int i28 = 0;
                    while (i28 < size5) {
                        Object obj13 = arrayList3.get(i28);
                        i28++;
                        C7837E2 c7837e22 = (C7837E2) obj13;
                        if (c7837e22.f32142a == sourceVariant3.getCategory()) {
                            m8497O16 = new C7847F2(arrayList3, c7837e22);
                        } else {
                            c7851f63 = c7851f6;
                            c5155q3 = c5155q;
                        }
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                m8497O16 = null;
                c5155q3.m8525i0(m8497O16);
            } else {
                z11 = z23;
            }
            C7847F2 c7847f2 = (C7847F2) m8497O16;
            c5155q3.m8539t();
            int m13458c2 = c7851f63.m13458c();
            c5155q3.m8506Y(5004770);
            boolean m8516e2 = c5155q3.m8516e(m13458c2);
            Object m8497O17 = c5155q3.m8497O();
            if (m8516e2 || m8497O17 == obj7) {
                m8497O17 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q3.m8525i0(m8497O17);
            }
            InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m8497O17;
            c5155q3.m8539t();
            int m13458c3 = c7851f63.m13458c();
            c5155q3.m8506Y(5004770);
            boolean m8516e3 = c5155q3.m8516e(m13458c3);
            Object m8497O18 = c5155q3.m8497O();
            if (m8516e3 || m8497O18 == obj7) {
                m8497O18 = AbstractC5157r.m8562Q(0);
                c5155q3.m8525i0(m8497O18);
            }
            C5130d0 c5130d03 = (C5130d0) m8497O18;
            c5155q3.m8539t();
            InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context4), c5155q3);
            InterfaceC5122Z m8606z7 = AbstractC5157r.m8606z(C3355a1.f12085a.m5982d(context4), c5155q3);
            InterfaceC5122Z m8606z8 = AbstractC5157r.m8606z(C3467y0.f12544f, c5155q3);
            String m6264o = C3467y0.m6264o(c7851f63.m13460e().getApi(), c7851f63.m13458c(), c7851f63.m13462g().getDisplayNumber());
            Iterator it6 = ((List) m8606z6.getValue()).iterator();
            while (true) {
                if (it6.hasNext()) {
                    obj2 = it6.next();
                    if (AbstractC5444k.m9023c(((C3374e0) obj2).m6058c(), m6264o)) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            C3374e0 c3374e04 = (C3374e0) obj2;
            Iterator it7 = ((List) m8606z7.getValue()).iterator();
            while (true) {
                if (it7.hasNext()) {
                    obj3 = it7.next();
                    if (AbstractC5444k.m9023c(((C3395i1) obj3).m6088a(), m6264o)) {
                        break;
                    }
                } else {
                    obj3 = null;
                    break;
                }
            }
            C3395i1 c3395i13 = (C3395i1) obj3;
            boolean z24 = (c3374e04 == null && c3395i13 == null) ? false : true;
            if (c3374e04 == null) {
            }
            if (c3395i13 == null) {
                z12 = false;
                streamItem = c7851f63.f32271i;
                if (streamItem != null) {
                    C3467y0 c3467y0 = C3467y0.f12539a;
                    if (!C3467y0.m6258f(streamItem)) {
                        streamItem = null;
                    }
                    if (streamItem != null) {
                        interfaceC5122Z = m8606z8;
                        C3467y0 c3467y02 = C3467y0.f12539a;
                        if (C3467y0.m6258f(streamItem)) {
                            C3355a1 c3355a1 = C3355a1.f12085a;
                            if (!C3355a1.m5981r(context4)) {
                                z13 = true;
                                boolean z25 = z13;
                                boolean containsKey = ((Map) interfaceC5122Z.getValue()).containsKey(m6264o);
                                C2880c2 c2880c22 = C2880c2.f10210a;
                                m8606z = AbstractC5157r.m8606z(C2880c2.f10107F1, c5155q3);
                                m8606z2 = AbstractC5157r.m8606z(C2880c2.f10117H1, c5155q3);
                                int m13458c4 = c7851f63.m13458c();
                                Category m13460e = c7851f63.m13460e();
                                String pipeId = c7851f63.m13462g().getPipeId();
                                boolean z26 = z12;
                                String m13467l3 = c7851f63.m13467l();
                                c5155q3.m8506Y(-1224400529);
                                m8516e = c5155q3.m8516e(m13458c4) | c5155q3.m8516e(m13460e.ordinal()) | c5155q3.m8520g(pipeId) | c5155q3.m8520g(m13467l3);
                                m8497O = c5155q3.m8497O();
                                if (!m8516e || m8497O == obj7) {
                                    m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                                    c5155q3.m8525i0(m8497O);
                                }
                                interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
                                c5155q3.m8539t();
                                c5155q3.m8506Y(5004770);
                                m8520g = c5155q3.m8520g(m6264o);
                                m8497O2 = c5155q3.m8497O();
                                if (!m8520g || m8497O2 == obj7) {
                                    m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                                    c5155q3.m8525i0(m8497O2);
                                }
                                interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
                                c5155q3.m8539t();
                                c5155q3.m8506Y(-1899512976);
                                if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
                                    c3395i1 = c3395i13;
                                    context = context4;
                                    streamItem2 = streamItem;
                                    str2 = m6264o;
                                    i10 = i9;
                                    list2 = list;
                                    c3679c2 = c3679c;
                                    z14 = z26;
                                    z15 = z24;
                                    z16 = z25;
                                    c3374e0 = c3374e04;
                                    i11 = 1;
                                    obj4 = obj7;
                                } else {
                                    int m13458c5 = c7851f63.m13458c();
                                    String m13468m = c7851f63.m13468m();
                                    if (m6374O) {
                                        i18 = m13458c5;
                                        m8443n = "Movie";
                                    } else {
                                        String displayNumber = c7851f63.m13462g().getDisplayNumber();
                                        String distinctTitle = c7851f63.m13462g().getDistinctTitle();
                                        i18 = m13458c5;
                                        if (distinctTitle == null || (str7 = ": ".concat(distinctTitle)) == null) {
                                            str7 = str;
                                        }
                                        m8443n = AbstractC5147m.m8443n("Episode ", displayNumber, str7);
                                    }
                                    c5155q3.m8506Y(5004770);
                                    boolean m8520g9 = c5155q3.m8520g(interfaceC5122Z19);
                                    Object m8497O19 = c5155q3.m8497O();
                                    if (m8520g9 || m8497O19 == obj7) {
                                        m8497O19 = new C7829D4(7, interfaceC5122Z19);
                                        c5155q3.m8525i0(m8497O19);
                                    }
                                    c5155q3.m8539t();
                                    c3395i1 = c3395i13;
                                    context = context4;
                                    list2 = list;
                                    c3679c2 = c3679c;
                                    z14 = z26;
                                    streamItem2 = streamItem;
                                    z15 = z24;
                                    z16 = z25;
                                    c3374e0 = c3374e04;
                                    i11 = 1;
                                    String str12 = m8443n;
                                    int i29 = i18;
                                    str2 = m6264o;
                                    obj4 = obj7;
                                    i10 = i9;
                                    AbstractC3774F.m6984a(i29, 0, (InterfaceC5040a) m8497O19, null, c5155q, m13468m, str12, c7851f63.f32275m);
                                    c5155q3 = c5155q;
                                }
                                c5155q3.m8539t();
                                c5155q3.m8506Y(-1899488592);
                                if (c3679c2.m6847i() || !z8) {
                                    interfaceC5122Z4 = interfaceC5122Z19;
                                    str3 = "Episode ";
                                    obj5 = obj4;
                                    c3395i12 = c3395i1;
                                    str4 = " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                                    str5 = str2;
                                    z17 = z11;
                                    interfaceC5122Z5 = interfaceC5122Z3;
                                    interfaceC5122Z6 = interfaceC5122Z2;
                                    interfaceC2717d = 0;
                                } else {
                                    c5155q3.m8506Y(1849434622);
                                    Object m8497O20 = c5155q3.m8497O();
                                    if (m8497O20 == obj4) {
                                        m8497O20 = AbstractC0203L.m520u(c5155q3);
                                    }
                                    c5155q3.m8539t();
                                    interfaceC5122Z4 = interfaceC5122Z19;
                                    str3 = "Episode ";
                                    C7851F6 c7851f64 = c7851f63;
                                    obj5 = obj4;
                                    c3395i12 = c3395i1;
                                    str4 = " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                                    str5 = str2;
                                    z17 = z11;
                                    interfaceC5122Z5 = interfaceC5122Z3;
                                    interfaceC5122Z6 = interfaceC5122Z2;
                                    interfaceC2717d = 0;
                                    C5155q c5155q4 = c5155q3;
                                    m13657k(c7851f64, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, (C10257p) m8497O20, null, null, false, c5130d03.m8389f(), c5155q4, (i19 & 14) | 100859904 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (57344 & i10), 192);
                                    c7851f63 = c7851f64;
                                    c5155q3 = c5155q4;
                                }
                                c5155q3.m8539t();
                                c5155q3.m8506Y(-1899472090);
                                if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                                    r15 = c5155q3;
                                    context2 = context;
                                    c3374e02 = c3374e0;
                                    interfaceC5122Z7 = interfaceC5122Z5;
                                    obj6 = obj5;
                                    str6 = str5;
                                    i12 = -1224400529;
                                } else {
                                    String str13 = m6374O ? "Remove this movie?" : "Remove this episode?";
                                    String m8442m = m6374O ? AbstractC5147m.m8442m(c7851f63.m13468m(), str4) : c7851f63.m13468m() + " · Episode " + c7851f63.m13462g().getDisplayNumber() + str4;
                                    String str14 = m6374O ? "Remove movie" : "Remove episode";
                                    c5155q3.m8506Y(-1224400529);
                                    str6 = str5;
                                    C3395i1 c3395i14 = c3395i12;
                                    InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z5;
                                    boolean m8524i5 = c5155q3.m8524i(c3374e0) | c5155q3.m8524i(context) | c5155q3.m8520g(str6) | c5155q3.m8524i(c3395i14) | c5155q3.m8520g(interfaceC5122Z20);
                                    Object m8497O21 = c5155q3.m8497O();
                                    obj6 = obj5;
                                    if (m8524i5 || m8497O21 == obj6) {
                                        Context context5 = context;
                                        C3374e0 c3374e05 = c3374e0;
                                        c3395i12 = c3395i14;
                                        m8497O21 = new C2409e3(c3374e05, c3395i12, context5, str6, interfaceC5122Z20, 8);
                                        c3374e02 = c3374e05;
                                        context2 = context5;
                                        interfaceC5122Z7 = interfaceC5122Z20;
                                        c5155q3.m8525i0(m8497O21);
                                    } else {
                                        interfaceC5122Z7 = interfaceC5122Z20;
                                        context2 = context;
                                        c3374e02 = c3374e0;
                                        c3395i12 = c3395i14;
                                    }
                                    InterfaceC5040a interfaceC5040a14 = (InterfaceC5040a) m8497O21;
                                    boolean m7238x = AbstractC4069E1.m7238x(c5155q3, 5004770, interfaceC5122Z7);
                                    Object m8497O22 = c5155q3.m8497O();
                                    if (m7238x || m8497O22 == obj6) {
                                        m8497O22 = new C7829D4(8, interfaceC5122Z7);
                                        c5155q3.m8525i0(m8497O22);
                                    }
                                    c5155q3.m8539t();
                                    C5155q c5155q5 = c5155q3;
                                    i12 = -1224400529;
                                    AbstractC4582z.m7604c("Remove download", str13, m8442m, str14, interfaceC5040a14, (InterfaceC5040a) m8497O22, null, null, false, false, null, c5155q5, 6, 1984);
                                    r15 = c5155q5;
                                }
                                m413y = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y == obj6) {
                                    m413y = AbstractC5157r.m8564S((EnumC2935s) m8606z.getValue(), C5112U.f20651r);
                                    r15.m8525i0(m413y);
                                }
                                interfaceC5122Z8 = (InterfaceC5122Z) m413y;
                                m413y2 = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y2 == obj6) {
                                    m413y2 = AbstractC5157r.m8562Q(i11);
                                    r15.m8525i0(m413y2);
                                }
                                C5130d0 c5130d04 = (C5130d0) m413y2;
                                m413y3 = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y3 == obj6) {
                                    m413y3 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                                    r15.m8525i0(m413y3);
                                }
                                interfaceC5122Z9 = (InterfaceC5122Z) m413y3;
                                r15.m8539t();
                                double number = c7851f63.m13462g().getNumber();
                                int m13458c6 = c7851f63.m13458c();
                                Category m13460e2 = c7851f63.m13460e();
                                List list6 = (List) m8606z6.getValue();
                                List list7 = (List) m8606z7.getValue();
                                r15.m8506Y(i12);
                                List list8 = list2;
                                m8520g2 = r15.m8520g(list8) | r15.m8512c(number) | r15.m8516e(m13458c6) | r15.m8516e(m13460e2.ordinal()) | r15.m8520g(list6) | r15.m8520g(list7);
                                m8497O3 = r15.m8497O();
                                if (!m8520g2 || m8497O3 == obj6) {
                                    C3250A c3250a = C3250A.f11730a;
                                    int m13458c7 = c7851f63.m13458c();
                                    String api = c7851f63.m13460e().getApi();
                                    Double valueOf5 = Double.valueOf(c7851f63.m13462g().getNumber());
                                    List m19510E = AbstractC12295c.m19510E((List) m8606z6.getValue(), (List) m8606z7.getValue());
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj14 : m19510E) {
                                        if (((C3356a2) obj14).m5994f()) {
                                            arrayList5.add(obj14);
                                        }
                                    }
                                    ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList5, 10));
                                    size = arrayList5.size();
                                    for (i13 = 0; i13 < size; i13++) {
                                        arrayList6.add(((C3356a2) arrayList5.get(i13)).m5989a());
                                    }
                                    m8497O3 = C3250A.m5754d(list8, m13458c7, api, valueOf5, AbstractC1147p.m2337w1(arrayList6));
                                    r15.m8525i0(m8497O3);
                                }
                                list3 = (List) m8497O3;
                                r15.m8539t();
                                boolean booleanValue3 = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                                r15.m8506Y(-1633490746);
                                m8522h = r15.m8522h(booleanValue3) | r15.m8520g(list3);
                                Object m8497O23 = r15.m8497O();
                                Object obj15 = m8497O23;
                                if (!m8522h || m8497O23 == obj6) {
                                    C3250A c3250a2 = C3250A.f11730a;
                                    booleanValue = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                                    AbstractC5444k.m9028h(list3, "episodes");
                                    if (booleanValue) {
                                        r3 = list3;
                                    } else {
                                        r3 = new ArrayList();
                                        for (Object obj16 : list3) {
                                            if (!((EpisodeItem) obj16).getFiller()) {
                                                r3.add(obj16);
                                            }
                                        }
                                    }
                                    r15.m8525i0(r3);
                                    obj15 = r3;
                                }
                                List list9 = (List) obj15;
                                m413y4 = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y4 == obj6) {
                                    m413y4 = AbstractC5157r.m8564S((EnumC2932r) m8606z2.getValue(), C5112U.f20651r);
                                    r15.m8525i0(m413y4);
                                }
                                interfaceC5122Z10 = (InterfaceC5122Z) m413y4;
                                m413y5 = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y5 == obj6) {
                                    m413y5 = AbstractC5157r.m8564S(interfaceC2717d, C5112U.f20651r);
                                    r15.m8525i0(m413y5);
                                }
                                final InterfaceC5122Z interfaceC5122Z21 = (InterfaceC5122Z) m413y5;
                                m413y6 = AbstractC0165m.m413y(1849434622, r15);
                                if (m413y6 == obj6) {
                                    m413y6 = AbstractC5157r.m8564S(interfaceC2717d, C5112U.f20651r);
                                    r15.m8525i0(m413y6);
                                }
                                interfaceC5122Z11 = (InterfaceC5122Z) m413y6;
                                r15.m8539t();
                                C1670H c1670h = new C1670H(2);
                                r15.m8506Y(-1746271574);
                                m8520g3 = r15.m8520g(m8606z2) | r15.m8524i(context2);
                                m8497O4 = r15.m8497O();
                                if (!m8520g3 || m8497O4 == obj6) {
                                    m8497O4 = new C7209J(context2, interfaceC5122Z21, m8606z2, 1);
                                    r15.m8525i0(m8497O4);
                                }
                                r15.m8539t();
                                final C6922j m6382Y2 = AbstractC3488b.m6382Y(c1670h, (InterfaceC5042c) m8497O4, r15, 0);
                                C1670H c1670h2 = new C1670H(2);
                                r15.m8506Y(-1633490746);
                                m8524i = r15.m8524i(context2);
                                m8497O5 = r15.m8497O();
                                if (!m8524i || m8497O5 == obj6) {
                                    m8497O5 = new C5267G1(context2, interfaceC5122Z11, 4);
                                    r15.m8525i0(m8497O5);
                                }
                                r15.m8539t();
                                m6382Y = AbstractC3488b.m6382Y(c1670h2, (InterfaceC5042c) m8497O5, r15, 0);
                                EnumC9062H4 enumC9062H4 = (EnumC9062H4) r15.m8530l(AbstractC9300h2.f39203a);
                                valueOf = enumC9062H4 == null ? Integer.valueOf(enumC9062H4.f37946m) : interfaceC2717d;
                                r15.m8506Y(-1224400529);
                                streamItem3 = streamItem2;
                                z18 = z16;
                                m8524i2 = r15.m8524i(streamItem3) | r15.m8524i(c7851f63) | r15.m8522h(z18) | r15.m8520g(valueOf) | r15.m8524i(c3374e02) | r15.m8524i(context2) | r15.m8520g(str6) | r15.m8524i(m6382Y2);
                                m8497O6 = r15.m8497O();
                                if (!m8524i2 || m8497O6 == obj6) {
                                    c6922j = m6382Y;
                                    interfaceC5122Z12 = interfaceC5122Z11;
                                    interfaceC5122Z13 = m8606z2;
                                    m8497O6 = new InterfaceC5044e() { // from class: i5.S6
                                        @Override // p186V6.InterfaceC5044e
                                        /* renamed from: i */
                                        public final Object mo3i(Object obj17, Object obj18) {
                                            final boolean z27;
                                            final boolean z28;
                                            InterfaceC5040a interfaceC5040a15;
                                            final EnumC2935s enumC2935s = (EnumC2935s) obj17;
                                            EnumC2932r enumC2932r = (EnumC2932r) obj18;
                                            AbstractC5444k.m9028h(enumC2935s, "quality");
                                            AbstractC5444k.m9028h(enumC2932r, "destination");
                                            StreamItem streamItem5 = StreamItem.this;
                                            if (streamItem5 != null) {
                                                C7851F6 c7851f65 = c7851f63;
                                                SourcesResult sourcesResult = c7851f65.f32270h;
                                                final StreamItem m5797a0 = AbstractC3265D2.m5797a0(streamItem5, sourcesResult.getStreams(), enumC2935s);
                                                if (!z18) {
                                                    enumC2932r = EnumC2932r.f10591p;
                                                }
                                                final EnumC2932r enumC2932r2 = enumC2932r;
                                                String displayNumber2 = c7851f65.m13462g().getDisplayNumber();
                                                String title = c7851f65.m13462g().getTitle();
                                                boolean filler = c7851f65.m13462g().getFiller();
                                                String api2 = c7851f65.f32266d.getApi();
                                                String route = c7851f65.f32267e.getRoute();
                                                String referer = m5797a0.getReferer();
                                                Map<String, String> headers = m5797a0.getHeaders();
                                                List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
                                                ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(subtitles, 10));
                                                for (SubtitleItem subtitleItem : subtitles) {
                                                    arrayList7.add(new C3414m0(subtitleItem.getUrl(), subtitleItem.getLabel(), subtitleItem.getLanguage(), subtitleItem.getReferer(), subtitleItem.getHeaders(), subtitleItem.getMimeType(), 8));
                                                }
                                                SkipTimes skip = sourcesResult.getSkip();
                                                final C3389h0 c3389h0 = new C3389h0(c7851f65.f32269g, c7851f65.f32274l, displayNumber2, title, filler, c7851f65.f32275m, c7851f65.f32265c, api2, valueOf, route, false, referer, headers, arrayList7, null, 0, (skip == null || !PipeModelsKt.hasUsableWindow(skip)) ? null : skip, 1025024);
                                                final C3374e0 c3374e06 = c3374e02;
                                                if (c3374e06 != null) {
                                                    if (c3374e06.f12178d != EnumC3399j0.f12290p) {
                                                        z27 = false;
                                                        final boolean m5223c = enumC2932r2.m5223c();
                                                        z28 = !enumC2932r2.m5222b() || m5223c;
                                                        final Context context6 = context2;
                                                        final String str15 = str6;
                                                        interfaceC5040a15 = new InterfaceC5040a() { // from class: i5.G6
                                                            @Override // p186V6.InterfaceC5040a
                                                            /* renamed from: a */
                                                            public final Object mo15a() {
                                                                C3374e0 c3374e07;
                                                                Context context7 = context6;
                                                                EnumC2932r enumC2932r3 = enumC2932r2;
                                                                boolean z29 = m5223c;
                                                                boolean z30 = z27;
                                                                if (z29) {
                                                                    C3355a1.f12085a.m5987n(context7, str15, !enumC2932r3.m5222b() && z30);
                                                                }
                                                                if (z28 && z30) {
                                                                    C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s, new C4189t1(z29, enumC2932r3, context7, 4));
                                                                } else {
                                                                    Toast.makeText(context7, (z29 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z29 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                                                }
                                                                return C0900B.f3255a;
                                                            }
                                                        };
                                                        if (z28 || !z27 || Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context6, "android.permission.POST_NOTIFICATIONS") == 0) {
                                                            interfaceC5040a15.mo15a();
                                                        } else {
                                                            interfaceC5122Z21.setValue(interfaceC5040a15);
                                                            m6382Y2.m12217t0("android.permission.POST_NOTIFICATIONS");
                                                        }
                                                    }
                                                }
                                                z27 = true;
                                                final boolean m5223c2 = enumC2932r2.m5223c();
                                                if (enumC2932r2.m5222b()) {
                                                }
                                                final Context context62 = context2;
                                                final String str152 = str6;
                                                interfaceC5040a15 = new InterfaceC5040a() { // from class: i5.G6
                                                    @Override // p186V6.InterfaceC5040a
                                                    /* renamed from: a */
                                                    public final Object mo15a() {
                                                        C3374e0 c3374e07;
                                                        Context context7 = context62;
                                                        EnumC2932r enumC2932r3 = enumC2932r2;
                                                        boolean z29 = m5223c2;
                                                        boolean z30 = z27;
                                                        if (z29) {
                                                            C3355a1.f12085a.m5987n(context7, str152, !enumC2932r3.m5222b() && z30);
                                                        }
                                                        if (z28 && z30) {
                                                            C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s, new C4189t1(z29, enumC2932r3, context7, 4));
                                                        } else {
                                                            Toast.makeText(context7, (z29 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z29 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                                        }
                                                        return C0900B.f3255a;
                                                    }
                                                };
                                                if (z28) {
                                                }
                                                interfaceC5040a15.mo15a();
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    streamItem3 = streamItem3;
                                    z18 = z18;
                                    context3 = context2;
                                    c7851f62 = c7851f63;
                                    r15.m8525i0(m8497O6);
                                } else {
                                    context3 = context2;
                                    c6922j = m6382Y;
                                    interfaceC5122Z12 = interfaceC5122Z11;
                                    c7851f62 = c7851f63;
                                    interfaceC5122Z13 = m8606z2;
                                }
                                InterfaceC5044e interfaceC5044e4 = (InterfaceC5044e) m8497O6;
                                r15.m8539t();
                                r15.m8506Y(-1224400529);
                                z19 = z15;
                                interfaceC5122Z14 = interfaceC5122Z6;
                                m8524i3 = r15.m8524i(streamItem3) | r15.m8522h(z19) | r15.m8520g(interfaceC5122Z7) | r15.m8520g(m8606z) | r15.m8522h(z18) | r15.m8524i(c3374e02) | r15.m8520g(interfaceC5122Z13) | r15.m8520g(interfaceC5122Z14);
                                m8497O7 = r15.m8497O();
                                if (!m8524i3 || m8497O7 == obj6) {
                                    z20 = z18;
                                    final StreamItem streamItem5 = streamItem3;
                                    c3374e03 = c3374e02;
                                    final InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z7;
                                    final InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z13;
                                    m8497O7 = new InterfaceC5040a() { // from class: i5.T6
                                        @Override // p186V6.InterfaceC5040a
                                        /* renamed from: a */
                                        public final Object mo15a() {
                                            EnumC2932r enumC2932r;
                                            if (StreamItem.this != null) {
                                                interfaceC5122Z8.setValue((EnumC2935s) m8606z.getValue());
                                                if (z20) {
                                                    C3374e0 c3374e06 = c3374e03;
                                                    EnumC3399j0 enumC3399j0 = c3374e06 != null ? c3374e06.f12178d : null;
                                                    EnumC3399j0 enumC3399j02 = EnumC3399j0.f12289o;
                                                    InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z23;
                                                    enumC2932r = (enumC3399j0 == enumC3399j02 && ((EnumC2932r) interfaceC5122Z24.getValue()) == EnumC2932r.f10591p) ? EnumC2932r.f10592q : (EnumC2932r) interfaceC5122Z24.getValue();
                                                } else {
                                                    enumC2932r = EnumC2932r.f10591p;
                                                }
                                                interfaceC5122Z10.setValue(enumC2932r);
                                                interfaceC5122Z14.setValue(Boolean.TRUE);
                                            } else if (z19) {
                                                interfaceC5122Z22.setValue(Boolean.TRUE);
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    interfaceC5122Z15 = interfaceC5122Z22;
                                    interfaceC5122Z16 = interfaceC5122Z8;
                                    interfaceC5122Z17 = interfaceC5122Z10;
                                    r15.m8525i0(m8497O7);
                                } else {
                                    z20 = z18;
                                    c3374e03 = c3374e02;
                                    interfaceC5122Z15 = interfaceC5122Z7;
                                    interfaceC5122Z16 = interfaceC5122Z8;
                                    interfaceC5122Z17 = interfaceC5122Z10;
                                }
                                InterfaceC5040a interfaceC5040a15 = (InterfaceC5040a) m8497O7;
                                r15.m8539t();
                                r15.m8506Y(-1899143902);
                                if (((Boolean) interfaceC5122Z14.getValue()).booleanValue() || streamItem3 == null) {
                                    streamItem4 = streamItem3;
                                    c5155q2 = r15;
                                    z21 = m6374O;
                                } else {
                                    String m13468m2 = c7851f62.m13468m();
                                    if (!m6374O) {
                                        String m8427F = AbstractC5147m.m8427F(str3, c7851f62.m13462g().getDisplayNumber());
                                        String title = c7851f62.m13462g().getTitle();
                                        if (title == null || AbstractC7049p.m12354c1(title)) {
                                            title = interfaceC2717d;
                                        }
                                        str9 = AbstractC1147p.m2306R0(AbstractC1148q.m2346i0(m8427F, title), " · ", null, null, 0, null, null, 62);
                                    }
                                    EnumC2935s enumC2935s = (EnumC2935s) interfaceC5122Z16.getValue();
                                    EnumC2932r enumC2932r = (EnumC2932r) interfaceC5122Z17.getValue();
                                    boolean z27 = (c3374e03 != null ? c3374e03.m6063h() : interfaceC2717d) == EnumC3399j0.f12289o;
                                    boolean z28 = c3395i12 != null;
                                    r15.m8506Y(5004770);
                                    Object m8497O24 = r15.m8497O();
                                    if (m8497O24 == obj6) {
                                        m8497O24 = new C8083e2(29, interfaceC5122Z16);
                                        r15.m8525i0(m8497O24);
                                    }
                                    InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) m8497O24;
                                    InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z16;
                                    Object m413y8 = AbstractC0165m.m413y(5004770, r15);
                                    if (m413y8 == obj6) {
                                        m413y8 = new C7993U6(0, interfaceC5122Z17);
                                        r15.m8525i0(m413y8);
                                    }
                                    InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m413y8;
                                    r15.m8539t();
                                    int m8389f = c5130d04.m8389f();
                                    r15.m8506Y(5004770);
                                    Object m8497O25 = r15.m8497O();
                                    if (m8497O25 == obj6) {
                                        interfaceC5122Z18 = interfaceC5122Z17;
                                        c5130d0 = c5130d04;
                                        m8497O25 = new C4564h(c5130d0, 8);
                                        r15.m8525i0(m8497O25);
                                    } else {
                                        interfaceC5122Z18 = interfaceC5122Z17;
                                        c5130d0 = c5130d04;
                                    }
                                    InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) m8497O25;
                                    r15.m8539t();
                                    int size6 = list9.size();
                                    List list10 = list3;
                                    if ((list10 instanceof Collection) && list10.isEmpty()) {
                                        i17 = 0;
                                    } else {
                                        Iterator it8 = list10.iterator();
                                        int i30 = 0;
                                        while (it8.hasNext()) {
                                            if (((EpisodeItem) it8.next()).getFiller() && (i30 = i30 + 1) < 0) {
                                                AbstractC1148q.m2352o0();
                                                throw interfaceC2717d;
                                            }
                                        }
                                        i17 = i30;
                                    }
                                    boolean booleanValue4 = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                                    r15.m8506Y(5004770);
                                    Object m8497O26 = r15.m8497O();
                                    if (m8497O26 == obj6) {
                                        c5130d02 = c5130d0;
                                        m8497O26 = new C7993U6(1, interfaceC5122Z9);
                                        r15.m8525i0(m8497O26);
                                    } else {
                                        c5130d02 = c5130d0;
                                    }
                                    InterfaceC5042c interfaceC5042c10 = (InterfaceC5042c) m8497O26;
                                    boolean m7238x2 = AbstractC4069E1.m7238x(r15, 5004770, interfaceC5122Z14);
                                    Object m8497O27 = r15.m8497O();
                                    if (m7238x2 || m8497O27 == obj6) {
                                        m8497O27 = new C7829D4(6, interfaceC5122Z14);
                                        r15.m8525i0(m8497O27);
                                    }
                                    InterfaceC5040a interfaceC5040a16 = (InterfaceC5040a) m8497O27;
                                    boolean m7238x3 = AbstractC4069E1.m7238x(r15, -1633490746, interfaceC5122Z14) | r15.m8520g(interfaceC5122Z15);
                                    Object m8497O28 = r15.m8497O();
                                    if (m7238x3 || m8497O28 == obj6) {
                                        m8497O28 = new C6022z(interfaceC5122Z14, interfaceC5122Z15, 15);
                                        r15.m8525i0(m8497O28);
                                    }
                                    InterfaceC5040a interfaceC5040a17 = (InterfaceC5040a) m8497O28;
                                    r15.m8539t();
                                    r15.m8506Y(-1224400529);
                                    C6922j c6922j2 = c6922j;
                                    boolean m8524i6 = r15.m8524i(list9) | r15.m8520g(interfaceC5122Z14) | ((i21 & 29360128) == 8388608) | r15.m8520g(interfaceC5044e4) | r15.m8524i(context3) | r15.m8524i(c6922j2);
                                    Object m8497O29 = r15.m8497O();
                                    if (m8524i6 || m8497O29 == obj6) {
                                        m8497O29 = new C8002V6(list9, context3, c6922j2, interfaceC5122Z24, interfaceC5122Z18, c5130d02, interfaceC5122Z14, interfaceC5044e3, interfaceC5044e4, interfaceC5122Z12);
                                        r15.m8525i0(m8497O29);
                                    }
                                    r15.m8539t();
                                    C5155q c5155q6 = r15;
                                    StreamItem streamItem6 = streamItem3;
                                    m13651e(streamItem6, m6374O, m13468m2, str9, c7851f62.f32275m, enumC2935s, enumC2932r, z20, z27, z28, z19, interfaceC5042c7, interfaceC5042c8, m8389f, interfaceC5042c9, size6, i17, booleanValue4, interfaceC5042c10, interfaceC5040a16, interfaceC5040a17, (InterfaceC5040a) m8497O29, c5155q6, StreamItem.$stable);
                                    streamItem4 = streamItem6;
                                    z21 = m6374O;
                                    c5155q2 = c5155q6;
                                }
                                c5155q2.m8539t();
                                StreamItem streamItem7 = c7851f62.f32271i;
                                String url = streamItem7 == null ? streamItem7.getUrl() : interfaceC2717d;
                                Boolean valueOf6 = Boolean.valueOf(z14);
                                c5155q2.m8506Y(-1746271574);
                                boolean z29 = z14;
                                m8522h2 = c5155q2.m8522h(z29) | c5155q2.m8524i(c7851f62) | c5155q2.m8524i(context3);
                                m8497O8 = c5155q2.m8497O();
                                if (!m8522h2 || m8497O8 == obj6) {
                                    m8497O8 = new C8168m7(z29, c7851f62, context3, interfaceC2717d);
                                    c5155q2.m8525i0(m8497O8);
                                }
                                c5155q2.m8539t();
                                AbstractC5157r.m8586h(url, valueOf6, (InterfaceC5044e) m8497O8, c5155q2);
                                c5155q2.m8506Y(1849434622);
                                m8497O9 = c5155q2.m8497O();
                                if (m8497O9 == obj6) {
                                    m8497O9 = AbstractC0203L.m520u(c5155q2);
                                }
                                c10257p = (C10257p) m8497O9;
                                m413y7 = AbstractC0165m.m413y(1849434622, c5155q2);
                                if (m413y7 == obj6) {
                                    m413y7 = AbstractC0203L.m520u(c5155q2);
                                }
                                C10257p c10257p3 = (C10257p) m413y7;
                                c5155q2.m8539t();
                                m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                                c5155q2.m8506Y(1849434622);
                                m8497O10 = c5155q2.m8497O();
                                if (m8497O10 == obj6) {
                                    m8497O10 = AbstractC5157r.m8564S(Boolean.valueOf(z8), C5112U.f20651r);
                                    c5155q2.m8525i0(m8497O10);
                                }
                                InterfaceC5122Z interfaceC5122Z25 = (InterfaceC5122Z) m8497O10;
                                c5155q2.m8539t();
                                Boolean valueOf7 = Boolean.valueOf(z8);
                                c5155q2.m8506Y(-1224400529);
                                i14 = i19 & 112;
                                c3679c3 = c3679c2;
                                m8520g4 = (i14 != 32) | c5155q2.m8520g(c3679c3);
                                m8497O11 = c5155q2.m8497O();
                                if (!m8520g4 || m8497O11 == obj6) {
                                    c3679c4 = c3679c3;
                                    i15 = i14;
                                    i16 = 32;
                                    C8178n7 c8178n7 = new C8178n7(z8, c3679c4, interfaceC5122Z25, c10257p, null);
                                    c10257p2 = c10257p;
                                    c5155q2.m8525i0(c8178n7);
                                    m8497O11 = c8178n7;
                                } else {
                                    i15 = i14;
                                    c10257p2 = c10257p;
                                    c3679c4 = c3679c3;
                                    i16 = 32;
                                }
                                c5155q2.m8539t();
                                AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q2, valueOf7);
                                Integer valueOf8 = Integer.valueOf(c7851f62.f32264b);
                                valueOf2 = Boolean.valueOf(z8);
                                valueOf3 = Boolean.valueOf(c3679c4.m6847i());
                                c5155q2.m8506Y(-1224400529);
                                m8520g5 = c5155q2.m8520g(c3679c4) | (i15 != i16) | c5155q2.m8520g(m974a);
                                m8497O12 = c5155q2.m8497O();
                                if (!m8520g5 || m8497O12 == obj6) {
                                    bool = valueOf3;
                                    C3679c c3679c7 = c3679c4;
                                    bool2 = valueOf2;
                                    c0396i = m974a;
                                    C8188o7 c8188o7 = new C8188o7(c3679c7, z8, c0396i, interfaceC5122Z25, null);
                                    c3679c4 = c3679c7;
                                    c5155q2.m8525i0(c8188o7);
                                    m8497O12 = c8188o7;
                                } else {
                                    bool2 = valueOf2;
                                    bool = valueOf3;
                                    c0396i = m974a;
                                }
                                c5155q2.m8539t();
                                AbstractC5157r.m8588i(valueOf8, bool2, bool, (InterfaceC5044e) m8497O12, c5155q2);
                                z22 = ((Configuration) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24547a)).orientation != 2;
                                InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                                InterfaceC7738q m10213d = AbstractC6079e.m10213d(interfaceC7738q);
                                if (z8 || !z22) {
                                    interfaceC7738q = AbstractC0220b.m551m(interfaceC7738q);
                                }
                                AbstractC12295c.m19524a(m10213d.mo483j(interfaceC7738q), null, false, AbstractC6929b.m12224b(1159367312, new C8298z7(z8, c3679c4, c7851f62, z9, interfaceC5040a, interfaceC5040a3, c3374e03, z29, containsKey, streamItem4, z20, interfaceC5040a15, c10257p3, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, interfaceC5042c2, z21, c0396i, interfaceC5040a11, z17, c5130d03, m8606z3, m8567V, z10, interfaceC5040a2, interfaceC5040a12, interfaceC5040a10, list5, interfaceC5040a13, str11, interfaceC5040a6, interfaceC5040a5, interfaceC5045f2, interfaceC5044e2, interfaceC5045f, interfaceC5042c6, interfaceC5042c5, interfaceC5040a4, interfaceC5122Z4, c7847f2, m13470o, c8025y2, interfaceC5042c3, interfaceC5042c4, m13457a, c10257p2), c5155q), c5155q, 3072, 6);
                            }
                        }
                        z13 = false;
                        boolean z252 = z13;
                        boolean containsKey2 = ((Map) interfaceC5122Z.getValue()).containsKey(m6264o);
                        C2880c2 c2880c222 = C2880c2.f10210a;
                        m8606z = AbstractC5157r.m8606z(C2880c2.f10107F1, c5155q3);
                        m8606z2 = AbstractC5157r.m8606z(C2880c2.f10117H1, c5155q3);
                        int m13458c42 = c7851f63.m13458c();
                        Category m13460e3 = c7851f63.m13460e();
                        String pipeId2 = c7851f63.m13462g().getPipeId();
                        boolean z262 = z12;
                        String m13467l32 = c7851f63.m13467l();
                        c5155q3.m8506Y(-1224400529);
                        m8516e = c5155q3.m8516e(m13458c42) | c5155q3.m8516e(m13460e3.ordinal()) | c5155q3.m8520g(pipeId2) | c5155q3.m8520g(m13467l32);
                        m8497O = c5155q3.m8497O();
                        if (!m8516e) {
                        }
                        m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q3.m8525i0(m8497O);
                        interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
                        c5155q3.m8539t();
                        c5155q3.m8506Y(5004770);
                        m8520g = c5155q3.m8520g(m6264o);
                        m8497O2 = c5155q3.m8497O();
                        if (!m8520g) {
                        }
                        m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                        c5155q3.m8525i0(m8497O2);
                        interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
                        c5155q3.m8539t();
                        c5155q3.m8506Y(-1899512976);
                        if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
                        }
                        c5155q3.m8539t();
                        c5155q3.m8506Y(-1899488592);
                        if (c3679c2.m6847i()) {
                        }
                        interfaceC5122Z4 = interfaceC5122Z19;
                        str3 = "Episode ";
                        obj5 = obj4;
                        c3395i12 = c3395i1;
                        str4 = " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                        str5 = str2;
                        z17 = z11;
                        interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z6 = interfaceC5122Z2;
                        interfaceC2717d = 0;
                        c5155q3.m8539t();
                        c5155q3.m8506Y(-1899472090);
                        if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                        }
                        m413y = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y == obj6) {
                        }
                        interfaceC5122Z8 = (InterfaceC5122Z) m413y;
                        m413y2 = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y2 == obj6) {
                        }
                        C5130d0 c5130d042 = (C5130d0) m413y2;
                        m413y3 = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y3 == obj6) {
                        }
                        interfaceC5122Z9 = (InterfaceC5122Z) m413y3;
                        r15.m8539t();
                        double number2 = c7851f63.m13462g().getNumber();
                        int m13458c62 = c7851f63.m13458c();
                        Category m13460e22 = c7851f63.m13460e();
                        List list62 = (List) m8606z6.getValue();
                        List list72 = (List) m8606z7.getValue();
                        r15.m8506Y(i12);
                        List list82 = list2;
                        m8520g2 = r15.m8520g(list82) | r15.m8512c(number2) | r15.m8516e(m13458c62) | r15.m8516e(m13460e22.ordinal()) | r15.m8520g(list62) | r15.m8520g(list72);
                        m8497O3 = r15.m8497O();
                        if (!m8520g2) {
                        }
                        C3250A c3250a3 = C3250A.f11730a;
                        int m13458c72 = c7851f63.m13458c();
                        String api2 = c7851f63.m13460e().getApi();
                        Double valueOf52 = Double.valueOf(c7851f63.m13462g().getNumber());
                        List m19510E2 = AbstractC12295c.m19510E((List) m8606z6.getValue(), (List) m8606z7.getValue());
                        ArrayList arrayList52 = new ArrayList();
                        while (r9.hasNext()) {
                        }
                        ArrayList arrayList62 = new ArrayList(AbstractC1149r.m2354q0(arrayList52, 10));
                        size = arrayList52.size();
                        while (i13 < size) {
                        }
                        m8497O3 = C3250A.m5754d(list82, m13458c72, api2, valueOf52, AbstractC1147p.m2337w1(arrayList62));
                        r15.m8525i0(m8497O3);
                        list3 = (List) m8497O3;
                        r15.m8539t();
                        boolean booleanValue32 = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                        r15.m8506Y(-1633490746);
                        m8522h = r15.m8522h(booleanValue32) | r15.m8520g(list3);
                        Object m8497O232 = r15.m8497O();
                        Object obj152 = m8497O232;
                        if (!m8522h) {
                        }
                        C3250A c3250a22 = C3250A.f11730a;
                        booleanValue = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                        AbstractC5444k.m9028h(list3, "episodes");
                        if (booleanValue) {
                        }
                        r15.m8525i0(r3);
                        obj152 = r3;
                        List list92 = (List) obj152;
                        m413y4 = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y4 == obj6) {
                        }
                        interfaceC5122Z10 = (InterfaceC5122Z) m413y4;
                        m413y5 = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y5 == obj6) {
                        }
                        final InterfaceC5122Z interfaceC5122Z212 = (InterfaceC5122Z) m413y5;
                        m413y6 = AbstractC0165m.m413y(1849434622, r15);
                        if (m413y6 == obj6) {
                        }
                        interfaceC5122Z11 = (InterfaceC5122Z) m413y6;
                        r15.m8539t();
                        C1670H c1670h3 = new C1670H(2);
                        r15.m8506Y(-1746271574);
                        m8520g3 = r15.m8520g(m8606z2) | r15.m8524i(context2);
                        m8497O4 = r15.m8497O();
                        if (!m8520g3) {
                        }
                        m8497O4 = new C7209J(context2, interfaceC5122Z212, m8606z2, 1);
                        r15.m8525i0(m8497O4);
                        r15.m8539t();
                        final C6922j m6382Y22 = AbstractC3488b.m6382Y(c1670h3, (InterfaceC5042c) m8497O4, r15, 0);
                        C1670H c1670h22 = new C1670H(2);
                        r15.m8506Y(-1633490746);
                        m8524i = r15.m8524i(context2);
                        m8497O5 = r15.m8497O();
                        if (!m8524i) {
                        }
                        m8497O5 = new C5267G1(context2, interfaceC5122Z11, 4);
                        r15.m8525i0(m8497O5);
                        r15.m8539t();
                        m6382Y = AbstractC3488b.m6382Y(c1670h22, (InterfaceC5042c) m8497O5, r15, 0);
                        EnumC9062H4 enumC9062H42 = (EnumC9062H4) r15.m8530l(AbstractC9300h2.f39203a);
                        if (enumC9062H42 == null) {
                        }
                        r15.m8506Y(-1224400529);
                        streamItem3 = streamItem2;
                        z18 = z16;
                        m8524i2 = r15.m8524i(streamItem3) | r15.m8524i(c7851f63) | r15.m8522h(z18) | r15.m8520g(valueOf) | r15.m8524i(c3374e02) | r15.m8524i(context2) | r15.m8520g(str6) | r15.m8524i(m6382Y22);
                        m8497O6 = r15.m8497O();
                        if (m8524i2) {
                        }
                        c6922j = m6382Y;
                        interfaceC5122Z12 = interfaceC5122Z11;
                        interfaceC5122Z13 = m8606z2;
                        m8497O6 = new InterfaceC5044e() { // from class: i5.S6
                            @Override // p186V6.InterfaceC5044e
                            /* renamed from: i */
                            public final Object mo3i(Object obj17, Object obj18) {
                                final boolean z272;
                                final boolean z282;
                                InterfaceC5040a interfaceC5040a152;
                                final EnumC2935s enumC2935s2 = (EnumC2935s) obj17;
                                EnumC2932r enumC2932r2 = (EnumC2932r) obj18;
                                AbstractC5444k.m9028h(enumC2935s2, "quality");
                                AbstractC5444k.m9028h(enumC2932r2, "destination");
                                StreamItem streamItem52 = StreamItem.this;
                                if (streamItem52 != null) {
                                    C7851F6 c7851f65 = c7851f63;
                                    SourcesResult sourcesResult = c7851f65.f32270h;
                                    final StreamItem m5797a0 = AbstractC3265D2.m5797a0(streamItem52, sourcesResult.getStreams(), enumC2935s2);
                                    if (!z18) {
                                        enumC2932r2 = EnumC2932r.f10591p;
                                    }
                                    final EnumC2932r enumC2932r22 = enumC2932r2;
                                    String displayNumber2 = c7851f65.m13462g().getDisplayNumber();
                                    String title2 = c7851f65.m13462g().getTitle();
                                    boolean filler = c7851f65.m13462g().getFiller();
                                    String api22 = c7851f65.f32266d.getApi();
                                    String route = c7851f65.f32267e.getRoute();
                                    String referer = m5797a0.getReferer();
                                    Map<String, String> headers = m5797a0.getHeaders();
                                    List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
                                    ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(subtitles, 10));
                                    for (SubtitleItem subtitleItem : subtitles) {
                                        arrayList7.add(new C3414m0(subtitleItem.getUrl(), subtitleItem.getLabel(), subtitleItem.getLanguage(), subtitleItem.getReferer(), subtitleItem.getHeaders(), subtitleItem.getMimeType(), 8));
                                    }
                                    SkipTimes skip = sourcesResult.getSkip();
                                    final C3389h0 c3389h0 = new C3389h0(c7851f65.f32269g, c7851f65.f32274l, displayNumber2, title2, filler, c7851f65.f32275m, c7851f65.f32265c, api22, valueOf, route, false, referer, headers, arrayList7, null, 0, (skip == null || !PipeModelsKt.hasUsableWindow(skip)) ? null : skip, 1025024);
                                    final C3374e0 c3374e06 = c3374e02;
                                    if (c3374e06 != null) {
                                        if (c3374e06.f12178d != EnumC3399j0.f12290p) {
                                            z272 = false;
                                            final boolean m5223c2 = enumC2932r22.m5223c();
                                            z282 = !enumC2932r22.m5222b() || m5223c2;
                                            final Context context62 = context2;
                                            final String str152 = str6;
                                            interfaceC5040a152 = new InterfaceC5040a() { // from class: i5.G6
                                                @Override // p186V6.InterfaceC5040a
                                                /* renamed from: a */
                                                public final Object mo15a() {
                                                    C3374e0 c3374e07;
                                                    Context context7 = context62;
                                                    EnumC2932r enumC2932r3 = enumC2932r22;
                                                    boolean z292 = m5223c2;
                                                    boolean z30 = z272;
                                                    if (z292) {
                                                        C3355a1.f12085a.m5987n(context7, str152, !enumC2932r3.m5222b() && z30);
                                                    }
                                                    if (z282 && z30) {
                                                        C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z292, enumC2932r3, context7, 4));
                                                    } else {
                                                        Toast.makeText(context7, (z292 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z292 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                                    }
                                                    return C0900B.f3255a;
                                                }
                                            };
                                            if (z282 || !z272 || Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context62, "android.permission.POST_NOTIFICATIONS") == 0) {
                                                interfaceC5040a152.mo15a();
                                            } else {
                                                interfaceC5122Z212.setValue(interfaceC5040a152);
                                                m6382Y22.m12217t0("android.permission.POST_NOTIFICATIONS");
                                            }
                                        }
                                    }
                                    z272 = true;
                                    final boolean m5223c22 = enumC2932r22.m5223c();
                                    if (enumC2932r22.m5222b()) {
                                    }
                                    final Context context622 = context2;
                                    final String str1522 = str6;
                                    interfaceC5040a152 = new InterfaceC5040a() { // from class: i5.G6
                                        @Override // p186V6.InterfaceC5040a
                                        /* renamed from: a */
                                        public final Object mo15a() {
                                            C3374e0 c3374e07;
                                            Context context7 = context622;
                                            EnumC2932r enumC2932r3 = enumC2932r22;
                                            boolean z292 = m5223c22;
                                            boolean z30 = z272;
                                            if (z292) {
                                                C3355a1.f12085a.m5987n(context7, str1522, !enumC2932r3.m5222b() && z30);
                                            }
                                            if (z282 && z30) {
                                                C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z292, enumC2932r3, context7, 4));
                                            } else {
                                                Toast.makeText(context7, (z292 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z292 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    if (z282) {
                                    }
                                    interfaceC5040a152.mo15a();
                                }
                                return C0900B.f3255a;
                            }
                        };
                        streamItem3 = streamItem3;
                        z18 = z18;
                        context3 = context2;
                        c7851f62 = c7851f63;
                        r15.m8525i0(m8497O6);
                        InterfaceC5044e interfaceC5044e42 = (InterfaceC5044e) m8497O6;
                        r15.m8539t();
                        r15.m8506Y(-1224400529);
                        z19 = z15;
                        interfaceC5122Z14 = interfaceC5122Z6;
                        m8524i3 = r15.m8524i(streamItem3) | r15.m8522h(z19) | r15.m8520g(interfaceC5122Z7) | r15.m8520g(m8606z) | r15.m8522h(z18) | r15.m8524i(c3374e02) | r15.m8520g(interfaceC5122Z13) | r15.m8520g(interfaceC5122Z14);
                        m8497O7 = r15.m8497O();
                        if (m8524i3) {
                        }
                        z20 = z18;
                        final StreamItem streamItem52 = streamItem3;
                        c3374e03 = c3374e02;
                        final InterfaceC5122Z interfaceC5122Z222 = interfaceC5122Z7;
                        final InterfaceC5122Z interfaceC5122Z232 = interfaceC5122Z13;
                        m8497O7 = new InterfaceC5040a() { // from class: i5.T6
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                EnumC2932r enumC2932r2;
                                if (StreamItem.this != null) {
                                    interfaceC5122Z8.setValue((EnumC2935s) m8606z.getValue());
                                    if (z20) {
                                        C3374e0 c3374e06 = c3374e03;
                                        EnumC3399j0 enumC3399j0 = c3374e06 != null ? c3374e06.f12178d : null;
                                        EnumC3399j0 enumC3399j02 = EnumC3399j0.f12289o;
                                        InterfaceC5122Z interfaceC5122Z242 = interfaceC5122Z232;
                                        enumC2932r2 = (enumC3399j0 == enumC3399j02 && ((EnumC2932r) interfaceC5122Z242.getValue()) == EnumC2932r.f10591p) ? EnumC2932r.f10592q : (EnumC2932r) interfaceC5122Z242.getValue();
                                    } else {
                                        enumC2932r2 = EnumC2932r.f10591p;
                                    }
                                    interfaceC5122Z10.setValue(enumC2932r2);
                                    interfaceC5122Z14.setValue(Boolean.TRUE);
                                } else if (z19) {
                                    interfaceC5122Z222.setValue(Boolean.TRUE);
                                }
                                return C0900B.f3255a;
                            }
                        };
                        interfaceC5122Z15 = interfaceC5122Z222;
                        interfaceC5122Z16 = interfaceC5122Z8;
                        interfaceC5122Z17 = interfaceC5122Z10;
                        r15.m8525i0(m8497O7);
                        InterfaceC5040a interfaceC5040a152 = (InterfaceC5040a) m8497O7;
                        r15.m8539t();
                        r15.m8506Y(-1899143902);
                        if (((Boolean) interfaceC5122Z14.getValue()).booleanValue()) {
                        }
                        streamItem4 = streamItem3;
                        c5155q2 = r15;
                        z21 = m6374O;
                        c5155q2.m8539t();
                        StreamItem streamItem72 = c7851f62.f32271i;
                        if (streamItem72 == null) {
                        }
                        Boolean valueOf62 = Boolean.valueOf(z14);
                        c5155q2.m8506Y(-1746271574);
                        boolean z292 = z14;
                        m8522h2 = c5155q2.m8522h(z292) | c5155q2.m8524i(c7851f62) | c5155q2.m8524i(context3);
                        m8497O8 = c5155q2.m8497O();
                        if (!m8522h2) {
                        }
                        m8497O8 = new C8168m7(z292, c7851f62, context3, interfaceC2717d);
                        c5155q2.m8525i0(m8497O8);
                        c5155q2.m8539t();
                        AbstractC5157r.m8586h(url, valueOf62, (InterfaceC5044e) m8497O8, c5155q2);
                        c5155q2.m8506Y(1849434622);
                        m8497O9 = c5155q2.m8497O();
                        if (m8497O9 == obj6) {
                        }
                        c10257p = (C10257p) m8497O9;
                        m413y7 = AbstractC0165m.m413y(1849434622, c5155q2);
                        if (m413y7 == obj6) {
                        }
                        C10257p c10257p32 = (C10257p) m413y7;
                        c5155q2.m8539t();
                        m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                        c5155q2.m8506Y(1849434622);
                        m8497O10 = c5155q2.m8497O();
                        if (m8497O10 == obj6) {
                        }
                        InterfaceC5122Z interfaceC5122Z252 = (InterfaceC5122Z) m8497O10;
                        c5155q2.m8539t();
                        Boolean valueOf72 = Boolean.valueOf(z8);
                        c5155q2.m8506Y(-1224400529);
                        i14 = i19 & 112;
                        c3679c3 = c3679c2;
                        m8520g4 = (i14 != 32) | c5155q2.m8520g(c3679c3);
                        m8497O11 = c5155q2.m8497O();
                        if (m8520g4) {
                        }
                        c3679c4 = c3679c3;
                        i15 = i14;
                        i16 = 32;
                        C8178n7 c8178n72 = new C8178n7(z8, c3679c4, interfaceC5122Z252, c10257p, null);
                        c10257p2 = c10257p;
                        c5155q2.m8525i0(c8178n72);
                        m8497O11 = c8178n72;
                        c5155q2.m8539t();
                        AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q2, valueOf72);
                        Integer valueOf82 = Integer.valueOf(c7851f62.f32264b);
                        valueOf2 = Boolean.valueOf(z8);
                        valueOf3 = Boolean.valueOf(c3679c4.m6847i());
                        c5155q2.m8506Y(-1224400529);
                        m8520g5 = c5155q2.m8520g(c3679c4) | (i15 != i16) | c5155q2.m8520g(m974a);
                        m8497O12 = c5155q2.m8497O();
                        if (m8520g5) {
                        }
                        bool = valueOf3;
                        C3679c c3679c72 = c3679c4;
                        bool2 = valueOf2;
                        c0396i = m974a;
                        C8188o7 c8188o72 = new C8188o7(c3679c72, z8, c0396i, interfaceC5122Z252, null);
                        c3679c4 = c3679c72;
                        c5155q2.m8525i0(c8188o72);
                        m8497O12 = c8188o72;
                        c5155q2.m8539t();
                        AbstractC5157r.m8588i(valueOf82, bool2, bool, (InterfaceC5044e) m8497O12, c5155q2);
                        if (((Configuration) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24547a)).orientation != 2) {
                        }
                        InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
                        InterfaceC7738q m10213d2 = AbstractC6079e.m10213d(interfaceC7738q2);
                        if (z8 || !z22) {
                        }
                        AbstractC12295c.m19524a(m10213d2.mo483j(interfaceC7738q2), null, false, AbstractC6929b.m12224b(1159367312, new C8298z7(z8, c3679c4, c7851f62, z9, interfaceC5040a, interfaceC5040a3, c3374e03, z292, containsKey2, streamItem4, z20, interfaceC5040a152, c10257p32, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, interfaceC5042c2, z21, c0396i, interfaceC5040a11, z17, c5130d03, m8606z3, m8567V, z10, interfaceC5040a2, interfaceC5040a12, interfaceC5040a10, list5, interfaceC5040a13, str11, interfaceC5040a6, interfaceC5040a5, interfaceC5045f2, interfaceC5044e2, interfaceC5045f, interfaceC5042c6, interfaceC5042c5, interfaceC5040a4, interfaceC5122Z4, c7847f2, m13470o, c8025y2, interfaceC5042c3, interfaceC5042c4, m13457a, c10257p2), c5155q), c5155q, 3072, 6);
                    }
                }
                interfaceC5122Z = m8606z8;
                streamItem = AbstractC3265D2.m5826r(c7851f63.f32270h, c7851f63.m13467l());
                C3467y0 c3467y022 = C3467y0.f12539a;
                if (C3467y0.m6258f(streamItem)) {
                }
                z13 = false;
                boolean z2522 = z13;
                boolean containsKey22 = ((Map) interfaceC5122Z.getValue()).containsKey(m6264o);
                C2880c2 c2880c2222 = C2880c2.f10210a;
                m8606z = AbstractC5157r.m8606z(C2880c2.f10107F1, c5155q3);
                m8606z2 = AbstractC5157r.m8606z(C2880c2.f10117H1, c5155q3);
                int m13458c422 = c7851f63.m13458c();
                Category m13460e32 = c7851f63.m13460e();
                String pipeId22 = c7851f63.m13462g().getPipeId();
                boolean z2622 = z12;
                String m13467l322 = c7851f63.m13467l();
                c5155q3.m8506Y(-1224400529);
                m8516e = c5155q3.m8516e(m13458c422) | c5155q3.m8516e(m13460e32.ordinal()) | c5155q3.m8520g(pipeId22) | c5155q3.m8520g(m13467l322);
                m8497O = c5155q3.m8497O();
                if (!m8516e) {
                }
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q3.m8525i0(m8497O);
                interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
                c5155q3.m8539t();
                c5155q3.m8506Y(5004770);
                m8520g = c5155q3.m8520g(m6264o);
                m8497O2 = c5155q3.m8497O();
                if (!m8520g) {
                }
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q3.m8525i0(m8497O2);
                interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
                c5155q3.m8539t();
                c5155q3.m8506Y(-1899512976);
                if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
                }
                c5155q3.m8539t();
                c5155q3.m8506Y(-1899488592);
                if (c3679c2.m6847i()) {
                }
                interfaceC5122Z4 = interfaceC5122Z19;
                str3 = "Episode ";
                obj5 = obj4;
                c3395i12 = c3395i1;
                str4 = " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                str5 = str2;
                z17 = z11;
                interfaceC5122Z5 = interfaceC5122Z3;
                interfaceC5122Z6 = interfaceC5122Z2;
                interfaceC2717d = 0;
                c5155q3.m8539t();
                c5155q3.m8506Y(-1899472090);
                if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                }
                m413y = AbstractC0165m.m413y(1849434622, r15);
                if (m413y == obj6) {
                }
                interfaceC5122Z8 = (InterfaceC5122Z) m413y;
                m413y2 = AbstractC0165m.m413y(1849434622, r15);
                if (m413y2 == obj6) {
                }
                C5130d0 c5130d0422 = (C5130d0) m413y2;
                m413y3 = AbstractC0165m.m413y(1849434622, r15);
                if (m413y3 == obj6) {
                }
                interfaceC5122Z9 = (InterfaceC5122Z) m413y3;
                r15.m8539t();
                double number22 = c7851f63.m13462g().getNumber();
                int m13458c622 = c7851f63.m13458c();
                Category m13460e222 = c7851f63.m13460e();
                List list622 = (List) m8606z6.getValue();
                List list722 = (List) m8606z7.getValue();
                r15.m8506Y(i12);
                List list822 = list2;
                m8520g2 = r15.m8520g(list822) | r15.m8512c(number22) | r15.m8516e(m13458c622) | r15.m8516e(m13460e222.ordinal()) | r15.m8520g(list622) | r15.m8520g(list722);
                m8497O3 = r15.m8497O();
                if (!m8520g2) {
                }
                C3250A c3250a32 = C3250A.f11730a;
                int m13458c722 = c7851f63.m13458c();
                String api22 = c7851f63.m13460e().getApi();
                Double valueOf522 = Double.valueOf(c7851f63.m13462g().getNumber());
                List m19510E22 = AbstractC12295c.m19510E((List) m8606z6.getValue(), (List) m8606z7.getValue());
                ArrayList arrayList522 = new ArrayList();
                while (r9.hasNext()) {
                }
                ArrayList arrayList622 = new ArrayList(AbstractC1149r.m2354q0(arrayList522, 10));
                size = arrayList522.size();
                while (i13 < size) {
                }
                m8497O3 = C3250A.m5754d(list822, m13458c722, api22, valueOf522, AbstractC1147p.m2337w1(arrayList622));
                r15.m8525i0(m8497O3);
                list3 = (List) m8497O3;
                r15.m8539t();
                boolean booleanValue322 = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                r15.m8506Y(-1633490746);
                m8522h = r15.m8522h(booleanValue322) | r15.m8520g(list3);
                Object m8497O2322 = r15.m8497O();
                Object obj1522 = m8497O2322;
                if (!m8522h) {
                }
                C3250A c3250a222 = C3250A.f11730a;
                booleanValue = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
                AbstractC5444k.m9028h(list3, "episodes");
                if (booleanValue) {
                }
                r15.m8525i0(r3);
                obj1522 = r3;
                List list922 = (List) obj1522;
                m413y4 = AbstractC0165m.m413y(1849434622, r15);
                if (m413y4 == obj6) {
                }
                interfaceC5122Z10 = (InterfaceC5122Z) m413y4;
                m413y5 = AbstractC0165m.m413y(1849434622, r15);
                if (m413y5 == obj6) {
                }
                final InterfaceC5122Z interfaceC5122Z2122 = (InterfaceC5122Z) m413y5;
                m413y6 = AbstractC0165m.m413y(1849434622, r15);
                if (m413y6 == obj6) {
                }
                interfaceC5122Z11 = (InterfaceC5122Z) m413y6;
                r15.m8539t();
                C1670H c1670h32 = new C1670H(2);
                r15.m8506Y(-1746271574);
                m8520g3 = r15.m8520g(m8606z2) | r15.m8524i(context2);
                m8497O4 = r15.m8497O();
                if (!m8520g3) {
                }
                m8497O4 = new C7209J(context2, interfaceC5122Z2122, m8606z2, 1);
                r15.m8525i0(m8497O4);
                r15.m8539t();
                final C6922j m6382Y222 = AbstractC3488b.m6382Y(c1670h32, (InterfaceC5042c) m8497O4, r15, 0);
                C1670H c1670h222 = new C1670H(2);
                r15.m8506Y(-1633490746);
                m8524i = r15.m8524i(context2);
                m8497O5 = r15.m8497O();
                if (!m8524i) {
                }
                m8497O5 = new C5267G1(context2, interfaceC5122Z11, 4);
                r15.m8525i0(m8497O5);
                r15.m8539t();
                m6382Y = AbstractC3488b.m6382Y(c1670h222, (InterfaceC5042c) m8497O5, r15, 0);
                EnumC9062H4 enumC9062H422 = (EnumC9062H4) r15.m8530l(AbstractC9300h2.f39203a);
                if (enumC9062H422 == null) {
                }
                r15.m8506Y(-1224400529);
                streamItem3 = streamItem2;
                z18 = z16;
                m8524i2 = r15.m8524i(streamItem3) | r15.m8524i(c7851f63) | r15.m8522h(z18) | r15.m8520g(valueOf) | r15.m8524i(c3374e02) | r15.m8524i(context2) | r15.m8520g(str6) | r15.m8524i(m6382Y222);
                m8497O6 = r15.m8497O();
                if (m8524i2) {
                }
                c6922j = m6382Y;
                interfaceC5122Z12 = interfaceC5122Z11;
                interfaceC5122Z13 = m8606z2;
                m8497O6 = new InterfaceC5044e() { // from class: i5.S6
                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj17, Object obj18) {
                        final boolean z272;
                        final boolean z282;
                        InterfaceC5040a interfaceC5040a1522;
                        final EnumC2935s enumC2935s2 = (EnumC2935s) obj17;
                        EnumC2932r enumC2932r2 = (EnumC2932r) obj18;
                        AbstractC5444k.m9028h(enumC2935s2, "quality");
                        AbstractC5444k.m9028h(enumC2932r2, "destination");
                        StreamItem streamItem522 = StreamItem.this;
                        if (streamItem522 != null) {
                            C7851F6 c7851f65 = c7851f63;
                            SourcesResult sourcesResult = c7851f65.f32270h;
                            final StreamItem m5797a0 = AbstractC3265D2.m5797a0(streamItem522, sourcesResult.getStreams(), enumC2935s2);
                            if (!z18) {
                                enumC2932r2 = EnumC2932r.f10591p;
                            }
                            final EnumC2932r enumC2932r22 = enumC2932r2;
                            String displayNumber2 = c7851f65.m13462g().getDisplayNumber();
                            String title2 = c7851f65.m13462g().getTitle();
                            boolean filler = c7851f65.m13462g().getFiller();
                            String api222 = c7851f65.f32266d.getApi();
                            String route = c7851f65.f32267e.getRoute();
                            String referer = m5797a0.getReferer();
                            Map<String, String> headers = m5797a0.getHeaders();
                            List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
                            ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(subtitles, 10));
                            for (SubtitleItem subtitleItem : subtitles) {
                                arrayList7.add(new C3414m0(subtitleItem.getUrl(), subtitleItem.getLabel(), subtitleItem.getLanguage(), subtitleItem.getReferer(), subtitleItem.getHeaders(), subtitleItem.getMimeType(), 8));
                            }
                            SkipTimes skip = sourcesResult.getSkip();
                            final C3389h0 c3389h0 = new C3389h0(c7851f65.f32269g, c7851f65.f32274l, displayNumber2, title2, filler, c7851f65.f32275m, c7851f65.f32265c, api222, valueOf, route, false, referer, headers, arrayList7, null, 0, (skip == null || !PipeModelsKt.hasUsableWindow(skip)) ? null : skip, 1025024);
                            final C3374e0 c3374e06 = c3374e02;
                            if (c3374e06 != null) {
                                if (c3374e06.f12178d != EnumC3399j0.f12290p) {
                                    z272 = false;
                                    final boolean m5223c22 = enumC2932r22.m5223c();
                                    z282 = !enumC2932r22.m5222b() || m5223c22;
                                    final Context context622 = context2;
                                    final String str1522 = str6;
                                    interfaceC5040a1522 = new InterfaceC5040a() { // from class: i5.G6
                                        @Override // p186V6.InterfaceC5040a
                                        /* renamed from: a */
                                        public final Object mo15a() {
                                            C3374e0 c3374e07;
                                            Context context7 = context622;
                                            EnumC2932r enumC2932r3 = enumC2932r22;
                                            boolean z2922 = m5223c22;
                                            boolean z30 = z272;
                                            if (z2922) {
                                                C3355a1.f12085a.m5987n(context7, str1522, !enumC2932r3.m5222b() && z30);
                                            }
                                            if (z282 && z30) {
                                                C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z2922, enumC2932r3, context7, 4));
                                            } else {
                                                Toast.makeText(context7, (z2922 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z2922 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    if (z282 || !z272 || Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context622, "android.permission.POST_NOTIFICATIONS") == 0) {
                                        interfaceC5040a1522.mo15a();
                                    } else {
                                        interfaceC5122Z2122.setValue(interfaceC5040a1522);
                                        m6382Y222.m12217t0("android.permission.POST_NOTIFICATIONS");
                                    }
                                }
                            }
                            z272 = true;
                            final boolean m5223c222 = enumC2932r22.m5223c();
                            if (enumC2932r22.m5222b()) {
                            }
                            final Context context6222 = context2;
                            final String str15222 = str6;
                            interfaceC5040a1522 = new InterfaceC5040a() { // from class: i5.G6
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    C3374e0 c3374e07;
                                    Context context7 = context6222;
                                    EnumC2932r enumC2932r3 = enumC2932r22;
                                    boolean z2922 = m5223c222;
                                    boolean z30 = z272;
                                    if (z2922) {
                                        C3355a1.f12085a.m5987n(context7, str15222, !enumC2932r3.m5222b() && z30);
                                    }
                                    if (z282 && z30) {
                                        C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z2922, enumC2932r3, context7, 4));
                                    } else {
                                        Toast.makeText(context7, (z2922 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z2922 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            if (z282) {
                            }
                            interfaceC5040a1522.mo15a();
                        }
                        return C0900B.f3255a;
                    }
                };
                streamItem3 = streamItem3;
                z18 = z18;
                context3 = context2;
                c7851f62 = c7851f63;
                r15.m8525i0(m8497O6);
                InterfaceC5044e interfaceC5044e422 = (InterfaceC5044e) m8497O6;
                r15.m8539t();
                r15.m8506Y(-1224400529);
                z19 = z15;
                interfaceC5122Z14 = interfaceC5122Z6;
                m8524i3 = r15.m8524i(streamItem3) | r15.m8522h(z19) | r15.m8520g(interfaceC5122Z7) | r15.m8520g(m8606z) | r15.m8522h(z18) | r15.m8524i(c3374e02) | r15.m8520g(interfaceC5122Z13) | r15.m8520g(interfaceC5122Z14);
                m8497O7 = r15.m8497O();
                if (m8524i3) {
                }
                z20 = z18;
                final StreamItem streamItem522 = streamItem3;
                c3374e03 = c3374e02;
                final InterfaceC5122Z interfaceC5122Z2222 = interfaceC5122Z7;
                final InterfaceC5122Z interfaceC5122Z2322 = interfaceC5122Z13;
                m8497O7 = new InterfaceC5040a() { // from class: i5.T6
                    @Override // p186V6.InterfaceC5040a
                    /* renamed from: a */
                    public final Object mo15a() {
                        EnumC2932r enumC2932r2;
                        if (StreamItem.this != null) {
                            interfaceC5122Z8.setValue((EnumC2935s) m8606z.getValue());
                            if (z20) {
                                C3374e0 c3374e06 = c3374e03;
                                EnumC3399j0 enumC3399j0 = c3374e06 != null ? c3374e06.f12178d : null;
                                EnumC3399j0 enumC3399j02 = EnumC3399j0.f12289o;
                                InterfaceC5122Z interfaceC5122Z242 = interfaceC5122Z2322;
                                enumC2932r2 = (enumC3399j0 == enumC3399j02 && ((EnumC2932r) interfaceC5122Z242.getValue()) == EnumC2932r.f10591p) ? EnumC2932r.f10592q : (EnumC2932r) interfaceC5122Z242.getValue();
                            } else {
                                enumC2932r2 = EnumC2932r.f10591p;
                            }
                            interfaceC5122Z10.setValue(enumC2932r2);
                            interfaceC5122Z14.setValue(Boolean.TRUE);
                        } else if (z19) {
                            interfaceC5122Z2222.setValue(Boolean.TRUE);
                        }
                        return C0900B.f3255a;
                    }
                };
                interfaceC5122Z15 = interfaceC5122Z2222;
                interfaceC5122Z16 = interfaceC5122Z8;
                interfaceC5122Z17 = interfaceC5122Z10;
                r15.m8525i0(m8497O7);
                InterfaceC5040a interfaceC5040a1522 = (InterfaceC5040a) m8497O7;
                r15.m8539t();
                r15.m8506Y(-1899143902);
                if (((Boolean) interfaceC5122Z14.getValue()).booleanValue()) {
                }
                streamItem4 = streamItem3;
                c5155q2 = r15;
                z21 = m6374O;
                c5155q2.m8539t();
                StreamItem streamItem722 = c7851f62.f32271i;
                if (streamItem722 == null) {
                }
                Boolean valueOf622 = Boolean.valueOf(z14);
                c5155q2.m8506Y(-1746271574);
                boolean z2922 = z14;
                m8522h2 = c5155q2.m8522h(z2922) | c5155q2.m8524i(c7851f62) | c5155q2.m8524i(context3);
                m8497O8 = c5155q2.m8497O();
                if (!m8522h2) {
                }
                m8497O8 = new C8168m7(z2922, c7851f62, context3, interfaceC2717d);
                c5155q2.m8525i0(m8497O8);
                c5155q2.m8539t();
                AbstractC5157r.m8586h(url, valueOf622, (InterfaceC5044e) m8497O8, c5155q2);
                c5155q2.m8506Y(1849434622);
                m8497O9 = c5155q2.m8497O();
                if (m8497O9 == obj6) {
                }
                c10257p = (C10257p) m8497O9;
                m413y7 = AbstractC0165m.m413y(1849434622, c5155q2);
                if (m413y7 == obj6) {
                }
                C10257p c10257p322 = (C10257p) m413y7;
                c5155q2.m8539t();
                m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                c5155q2.m8506Y(1849434622);
                m8497O10 = c5155q2.m8497O();
                if (m8497O10 == obj6) {
                }
                InterfaceC5122Z interfaceC5122Z2522 = (InterfaceC5122Z) m8497O10;
                c5155q2.m8539t();
                Boolean valueOf722 = Boolean.valueOf(z8);
                c5155q2.m8506Y(-1224400529);
                i14 = i19 & 112;
                c3679c3 = c3679c2;
                m8520g4 = (i14 != 32) | c5155q2.m8520g(c3679c3);
                m8497O11 = c5155q2.m8497O();
                if (m8520g4) {
                }
                c3679c4 = c3679c3;
                i15 = i14;
                i16 = 32;
                C8178n7 c8178n722 = new C8178n7(z8, c3679c4, interfaceC5122Z2522, c10257p, null);
                c10257p2 = c10257p;
                c5155q2.m8525i0(c8178n722);
                m8497O11 = c8178n722;
                c5155q2.m8539t();
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q2, valueOf722);
                Integer valueOf822 = Integer.valueOf(c7851f62.f32264b);
                valueOf2 = Boolean.valueOf(z8);
                valueOf3 = Boolean.valueOf(c3679c4.m6847i());
                c5155q2.m8506Y(-1224400529);
                m8520g5 = c5155q2.m8520g(c3679c4) | (i15 != i16) | c5155q2.m8520g(m974a);
                m8497O12 = c5155q2.m8497O();
                if (m8520g5) {
                }
                bool = valueOf3;
                C3679c c3679c722 = c3679c4;
                bool2 = valueOf2;
                c0396i = m974a;
                C8188o7 c8188o722 = new C8188o7(c3679c722, z8, c0396i, interfaceC5122Z2522, null);
                c3679c4 = c3679c722;
                c5155q2.m8525i0(c8188o722);
                m8497O12 = c8188o722;
                c5155q2.m8539t();
                AbstractC5157r.m8588i(valueOf822, bool2, bool, (InterfaceC5044e) m8497O12, c5155q2);
                if (((Configuration) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24547a)).orientation != 2) {
                }
                InterfaceC7738q interfaceC7738q22 = C7735n.f31624m;
                InterfaceC7738q m10213d22 = AbstractC6079e.m10213d(interfaceC7738q22);
                if (z8 || !z22) {
                }
                AbstractC12295c.m19524a(m10213d22.mo483j(interfaceC7738q22), null, false, AbstractC6929b.m12224b(1159367312, new C8298z7(z8, c3679c4, c7851f62, z9, interfaceC5040a, interfaceC5040a3, c3374e03, z2922, containsKey22, streamItem4, z20, interfaceC5040a1522, c10257p322, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, interfaceC5042c2, z21, c0396i, interfaceC5040a11, z17, c5130d03, m8606z3, m8567V, z10, interfaceC5040a2, interfaceC5040a12, interfaceC5040a10, list5, interfaceC5040a13, str11, interfaceC5040a6, interfaceC5040a5, interfaceC5045f2, interfaceC5044e2, interfaceC5045f, interfaceC5042c6, interfaceC5042c5, interfaceC5040a4, interfaceC5122Z4, c7847f2, m13470o, c8025y2, interfaceC5042c3, interfaceC5042c4, m13457a, c10257p2), c5155q), c5155q, 3072, 6);
            }
            z12 = true;
            streamItem = c7851f63.f32271i;
            if (streamItem != null) {
            }
            interfaceC5122Z = m8606z8;
            streamItem = AbstractC3265D2.m5826r(c7851f63.f32270h, c7851f63.m13467l());
            C3467y0 c3467y0222 = C3467y0.f12539a;
            if (C3467y0.m6258f(streamItem)) {
            }
            z13 = false;
            boolean z25222 = z13;
            boolean containsKey222 = ((Map) interfaceC5122Z.getValue()).containsKey(m6264o);
            C2880c2 c2880c22222 = C2880c2.f10210a;
            m8606z = AbstractC5157r.m8606z(C2880c2.f10107F1, c5155q3);
            m8606z2 = AbstractC5157r.m8606z(C2880c2.f10117H1, c5155q3);
            int m13458c4222 = c7851f63.m13458c();
            Category m13460e322 = c7851f63.m13460e();
            String pipeId222 = c7851f63.m13462g().getPipeId();
            boolean z26222 = z12;
            String m13467l3222 = c7851f63.m13467l();
            c5155q3.m8506Y(-1224400529);
            m8516e = c5155q3.m8516e(m13458c4222) | c5155q3.m8516e(m13460e322.ordinal()) | c5155q3.m8520g(pipeId222) | c5155q3.m8520g(m13467l3222);
            m8497O = c5155q3.m8497O();
            if (!m8516e) {
            }
            m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            c5155q3.m8525i0(m8497O);
            interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q3.m8539t();
            c5155q3.m8506Y(5004770);
            m8520g = c5155q3.m8520g(m6264o);
            m8497O2 = c5155q3.m8497O();
            if (!m8520g) {
            }
            m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
            c5155q3.m8525i0(m8497O2);
            interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
            c5155q3.m8539t();
            c5155q3.m8506Y(-1899512976);
            if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
            }
            c5155q3.m8539t();
            c5155q3.m8506Y(-1899488592);
            if (c3679c2.m6847i()) {
            }
            interfaceC5122Z4 = interfaceC5122Z19;
            str3 = "Episode ";
            obj5 = obj4;
            c3395i12 = c3395i1;
            str4 = " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
            str5 = str2;
            z17 = z11;
            interfaceC5122Z5 = interfaceC5122Z3;
            interfaceC5122Z6 = interfaceC5122Z2;
            interfaceC2717d = 0;
            c5155q3.m8539t();
            c5155q3.m8506Y(-1899472090);
            if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
            }
            m413y = AbstractC0165m.m413y(1849434622, r15);
            if (m413y == obj6) {
            }
            interfaceC5122Z8 = (InterfaceC5122Z) m413y;
            m413y2 = AbstractC0165m.m413y(1849434622, r15);
            if (m413y2 == obj6) {
            }
            C5130d0 c5130d04222 = (C5130d0) m413y2;
            m413y3 = AbstractC0165m.m413y(1849434622, r15);
            if (m413y3 == obj6) {
            }
            interfaceC5122Z9 = (InterfaceC5122Z) m413y3;
            r15.m8539t();
            double number222 = c7851f63.m13462g().getNumber();
            int m13458c6222 = c7851f63.m13458c();
            Category m13460e2222 = c7851f63.m13460e();
            List list6222 = (List) m8606z6.getValue();
            List list7222 = (List) m8606z7.getValue();
            r15.m8506Y(i12);
            List list8222 = list2;
            m8520g2 = r15.m8520g(list8222) | r15.m8512c(number222) | r15.m8516e(m13458c6222) | r15.m8516e(m13460e2222.ordinal()) | r15.m8520g(list6222) | r15.m8520g(list7222);
            m8497O3 = r15.m8497O();
            if (!m8520g2) {
            }
            C3250A c3250a322 = C3250A.f11730a;
            int m13458c7222 = c7851f63.m13458c();
            String api222 = c7851f63.m13460e().getApi();
            Double valueOf5222 = Double.valueOf(c7851f63.m13462g().getNumber());
            List m19510E222 = AbstractC12295c.m19510E((List) m8606z6.getValue(), (List) m8606z7.getValue());
            ArrayList arrayList5222 = new ArrayList();
            while (r9.hasNext()) {
            }
            ArrayList arrayList6222 = new ArrayList(AbstractC1149r.m2354q0(arrayList5222, 10));
            size = arrayList5222.size();
            while (i13 < size) {
            }
            m8497O3 = C3250A.m5754d(list8222, m13458c7222, api222, valueOf5222, AbstractC1147p.m2337w1(arrayList6222));
            r15.m8525i0(m8497O3);
            list3 = (List) m8497O3;
            r15.m8539t();
            boolean booleanValue3222 = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
            r15.m8506Y(-1633490746);
            m8522h = r15.m8522h(booleanValue3222) | r15.m8520g(list3);
            Object m8497O23222 = r15.m8497O();
            Object obj15222 = m8497O23222;
            if (!m8522h) {
            }
            C3250A c3250a2222 = C3250A.f11730a;
            booleanValue = ((Boolean) interfaceC5122Z9.getValue()).booleanValue();
            AbstractC5444k.m9028h(list3, "episodes");
            if (booleanValue) {
            }
            r15.m8525i0(r3);
            obj15222 = r3;
            List list9222 = (List) obj15222;
            m413y4 = AbstractC0165m.m413y(1849434622, r15);
            if (m413y4 == obj6) {
            }
            interfaceC5122Z10 = (InterfaceC5122Z) m413y4;
            m413y5 = AbstractC0165m.m413y(1849434622, r15);
            if (m413y5 == obj6) {
            }
            final InterfaceC5122Z interfaceC5122Z21222 = (InterfaceC5122Z) m413y5;
            m413y6 = AbstractC0165m.m413y(1849434622, r15);
            if (m413y6 == obj6) {
            }
            interfaceC5122Z11 = (InterfaceC5122Z) m413y6;
            r15.m8539t();
            C1670H c1670h322 = new C1670H(2);
            r15.m8506Y(-1746271574);
            m8520g3 = r15.m8520g(m8606z2) | r15.m8524i(context2);
            m8497O4 = r15.m8497O();
            if (!m8520g3) {
            }
            m8497O4 = new C7209J(context2, interfaceC5122Z21222, m8606z2, 1);
            r15.m8525i0(m8497O4);
            r15.m8539t();
            final C6922j m6382Y2222 = AbstractC3488b.m6382Y(c1670h322, (InterfaceC5042c) m8497O4, r15, 0);
            C1670H c1670h2222 = new C1670H(2);
            r15.m8506Y(-1633490746);
            m8524i = r15.m8524i(context2);
            m8497O5 = r15.m8497O();
            if (!m8524i) {
            }
            m8497O5 = new C5267G1(context2, interfaceC5122Z11, 4);
            r15.m8525i0(m8497O5);
            r15.m8539t();
            m6382Y = AbstractC3488b.m6382Y(c1670h2222, (InterfaceC5042c) m8497O5, r15, 0);
            EnumC9062H4 enumC9062H4222 = (EnumC9062H4) r15.m8530l(AbstractC9300h2.f39203a);
            if (enumC9062H4222 == null) {
            }
            r15.m8506Y(-1224400529);
            streamItem3 = streamItem2;
            z18 = z16;
            m8524i2 = r15.m8524i(streamItem3) | r15.m8524i(c7851f63) | r15.m8522h(z18) | r15.m8520g(valueOf) | r15.m8524i(c3374e02) | r15.m8524i(context2) | r15.m8520g(str6) | r15.m8524i(m6382Y2222);
            m8497O6 = r15.m8497O();
            if (m8524i2) {
            }
            c6922j = m6382Y;
            interfaceC5122Z12 = interfaceC5122Z11;
            interfaceC5122Z13 = m8606z2;
            m8497O6 = new InterfaceC5044e() { // from class: i5.S6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj17, Object obj18) {
                    final boolean z272;
                    final boolean z282;
                    InterfaceC5040a interfaceC5040a15222;
                    final EnumC2935s enumC2935s2 = (EnumC2935s) obj17;
                    EnumC2932r enumC2932r2 = (EnumC2932r) obj18;
                    AbstractC5444k.m9028h(enumC2935s2, "quality");
                    AbstractC5444k.m9028h(enumC2932r2, "destination");
                    StreamItem streamItem5222 = StreamItem.this;
                    if (streamItem5222 != null) {
                        C7851F6 c7851f65 = c7851f63;
                        SourcesResult sourcesResult = c7851f65.f32270h;
                        final StreamItem m5797a0 = AbstractC3265D2.m5797a0(streamItem5222, sourcesResult.getStreams(), enumC2935s2);
                        if (!z18) {
                            enumC2932r2 = EnumC2932r.f10591p;
                        }
                        final EnumC2932r enumC2932r22 = enumC2932r2;
                        String displayNumber2 = c7851f65.m13462g().getDisplayNumber();
                        String title2 = c7851f65.m13462g().getTitle();
                        boolean filler = c7851f65.m13462g().getFiller();
                        String api2222 = c7851f65.f32266d.getApi();
                        String route = c7851f65.f32267e.getRoute();
                        String referer = m5797a0.getReferer();
                        Map<String, String> headers = m5797a0.getHeaders();
                        List<SubtitleItem> subtitles = sourcesResult.getSubtitles();
                        ArrayList arrayList7 = new ArrayList(AbstractC1149r.m2354q0(subtitles, 10));
                        for (SubtitleItem subtitleItem : subtitles) {
                            arrayList7.add(new C3414m0(subtitleItem.getUrl(), subtitleItem.getLabel(), subtitleItem.getLanguage(), subtitleItem.getReferer(), subtitleItem.getHeaders(), subtitleItem.getMimeType(), 8));
                        }
                        SkipTimes skip = sourcesResult.getSkip();
                        final C3389h0 c3389h0 = new C3389h0(c7851f65.f32269g, c7851f65.f32274l, displayNumber2, title2, filler, c7851f65.f32275m, c7851f65.f32265c, api2222, valueOf, route, false, referer, headers, arrayList7, null, 0, (skip == null || !PipeModelsKt.hasUsableWindow(skip)) ? null : skip, 1025024);
                        final C3374e0 c3374e06 = c3374e02;
                        if (c3374e06 != null) {
                            if (c3374e06.f12178d != EnumC3399j0.f12290p) {
                                z272 = false;
                                final boolean m5223c222 = enumC2932r22.m5223c();
                                z282 = !enumC2932r22.m5222b() || m5223c222;
                                final Context context6222 = context2;
                                final String str15222 = str6;
                                interfaceC5040a15222 = new InterfaceC5040a() { // from class: i5.G6
                                    @Override // p186V6.InterfaceC5040a
                                    /* renamed from: a */
                                    public final Object mo15a() {
                                        C3374e0 c3374e07;
                                        Context context7 = context6222;
                                        EnumC2932r enumC2932r3 = enumC2932r22;
                                        boolean z29222 = m5223c222;
                                        boolean z30 = z272;
                                        if (z29222) {
                                            C3355a1.f12085a.m5987n(context7, str15222, !enumC2932r3.m5222b() && z30);
                                        }
                                        if (z282 && z30) {
                                            C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z29222, enumC2932r3, context7, 4));
                                        } else {
                                            Toast.makeText(context7, (z29222 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z29222 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                        }
                                        return C0900B.f3255a;
                                    }
                                };
                                if (z282 || !z272 || Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context6222, "android.permission.POST_NOTIFICATIONS") == 0) {
                                    interfaceC5040a15222.mo15a();
                                } else {
                                    interfaceC5122Z21222.setValue(interfaceC5040a15222);
                                    m6382Y2222.m12217t0("android.permission.POST_NOTIFICATIONS");
                                }
                            }
                        }
                        z272 = true;
                        final boolean m5223c2222 = enumC2932r22.m5223c();
                        if (enumC2932r22.m5222b()) {
                        }
                        final Context context62222 = context2;
                        final String str152222 = str6;
                        interfaceC5040a15222 = new InterfaceC5040a() { // from class: i5.G6
                            @Override // p186V6.InterfaceC5040a
                            /* renamed from: a */
                            public final Object mo15a() {
                                C3374e0 c3374e07;
                                Context context7 = context62222;
                                EnumC2932r enumC2932r3 = enumC2932r22;
                                boolean z29222 = m5223c2222;
                                boolean z30 = z272;
                                if (z29222) {
                                    C3355a1.f12085a.m5987n(context7, str152222, !enumC2932r3.m5222b() && z30);
                                }
                                if (z282 && z30) {
                                    C3467y0.f12539a.m6271l(context7, c3389h0, m5797a0, enumC2935s2, new C4189t1(z29222, enumC2932r3, context7, 4));
                                } else {
                                    Toast.makeText(context7, (z29222 && (c3374e07 = c3374e06) != null && c3374e07.m6065j()) ? "Saving this episode to Downloads as MP4." : z29222 ? "Already downloading. The MP4 follows once it finishes." : enumC2932r3.m5222b() ? "This episode is already in Frog Anime downloads." : AbstractC3656a.m6791P(EnumC3170a.f11412e0, new Object[0], null, null, null, 14).m5556e(null), 1).show();
                                }
                                return C0900B.f3255a;
                            }
                        };
                        if (z282) {
                        }
                        interfaceC5040a15222.mo15a();
                    }
                    return C0900B.f3255a;
                }
            };
            streamItem3 = streamItem3;
            z18 = z18;
            context3 = context2;
            c7851f62 = c7851f63;
            r15.m8525i0(m8497O6);
            InterfaceC5044e interfaceC5044e4222 = (InterfaceC5044e) m8497O6;
            r15.m8539t();
            r15.m8506Y(-1224400529);
            z19 = z15;
            interfaceC5122Z14 = interfaceC5122Z6;
            m8524i3 = r15.m8524i(streamItem3) | r15.m8522h(z19) | r15.m8520g(interfaceC5122Z7) | r15.m8520g(m8606z) | r15.m8522h(z18) | r15.m8524i(c3374e02) | r15.m8520g(interfaceC5122Z13) | r15.m8520g(interfaceC5122Z14);
            m8497O7 = r15.m8497O();
            if (m8524i3) {
            }
            z20 = z18;
            final StreamItem streamItem5222 = streamItem3;
            c3374e03 = c3374e02;
            final InterfaceC5122Z interfaceC5122Z22222 = interfaceC5122Z7;
            final InterfaceC5122Z interfaceC5122Z23222 = interfaceC5122Z13;
            m8497O7 = new InterfaceC5040a() { // from class: i5.T6
                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    EnumC2932r enumC2932r2;
                    if (StreamItem.this != null) {
                        interfaceC5122Z8.setValue((EnumC2935s) m8606z.getValue());
                        if (z20) {
                            C3374e0 c3374e06 = c3374e03;
                            EnumC3399j0 enumC3399j0 = c3374e06 != null ? c3374e06.f12178d : null;
                            EnumC3399j0 enumC3399j02 = EnumC3399j0.f12289o;
                            InterfaceC5122Z interfaceC5122Z242 = interfaceC5122Z23222;
                            enumC2932r2 = (enumC3399j0 == enumC3399j02 && ((EnumC2932r) interfaceC5122Z242.getValue()) == EnumC2932r.f10591p) ? EnumC2932r.f10592q : (EnumC2932r) interfaceC5122Z242.getValue();
                        } else {
                            enumC2932r2 = EnumC2932r.f10591p;
                        }
                        interfaceC5122Z10.setValue(enumC2932r2);
                        interfaceC5122Z14.setValue(Boolean.TRUE);
                    } else if (z19) {
                        interfaceC5122Z22222.setValue(Boolean.TRUE);
                    }
                    return C0900B.f3255a;
                }
            };
            interfaceC5122Z15 = interfaceC5122Z22222;
            interfaceC5122Z16 = interfaceC5122Z8;
            interfaceC5122Z17 = interfaceC5122Z10;
            r15.m8525i0(m8497O7);
            InterfaceC5040a interfaceC5040a15222 = (InterfaceC5040a) m8497O7;
            r15.m8539t();
            r15.m8506Y(-1899143902);
            if (((Boolean) interfaceC5122Z14.getValue()).booleanValue()) {
            }
            streamItem4 = streamItem3;
            c5155q2 = r15;
            z21 = m6374O;
            c5155q2.m8539t();
            StreamItem streamItem7222 = c7851f62.f32271i;
            if (streamItem7222 == null) {
            }
            Boolean valueOf6222 = Boolean.valueOf(z14);
            c5155q2.m8506Y(-1746271574);
            boolean z29222 = z14;
            m8522h2 = c5155q2.m8522h(z29222) | c5155q2.m8524i(c7851f62) | c5155q2.m8524i(context3);
            m8497O8 = c5155q2.m8497O();
            if (!m8522h2) {
            }
            m8497O8 = new C8168m7(z29222, c7851f62, context3, interfaceC2717d);
            c5155q2.m8525i0(m8497O8);
            c5155q2.m8539t();
            AbstractC5157r.m8586h(url, valueOf6222, (InterfaceC5044e) m8497O8, c5155q2);
            c5155q2.m8506Y(1849434622);
            m8497O9 = c5155q2.m8497O();
            if (m8497O9 == obj6) {
            }
            c10257p = (C10257p) m8497O9;
            m413y7 = AbstractC0165m.m413y(1849434622, c5155q2);
            if (m413y7 == obj6) {
            }
            C10257p c10257p3222 = (C10257p) m413y7;
            c5155q2.m8539t();
            m974a = AbstractC0400M.m974a(0, 3, c5155q2);
            c5155q2.m8506Y(1849434622);
            m8497O10 = c5155q2.m8497O();
            if (m8497O10 == obj6) {
            }
            InterfaceC5122Z interfaceC5122Z25222 = (InterfaceC5122Z) m8497O10;
            c5155q2.m8539t();
            Boolean valueOf7222 = Boolean.valueOf(z8);
            c5155q2.m8506Y(-1224400529);
            i14 = i19 & 112;
            c3679c3 = c3679c2;
            m8520g4 = (i14 != 32) | c5155q2.m8520g(c3679c3);
            m8497O11 = c5155q2.m8497O();
            if (m8520g4) {
            }
            c3679c4 = c3679c3;
            i15 = i14;
            i16 = 32;
            C8178n7 c8178n7222 = new C8178n7(z8, c3679c4, interfaceC5122Z25222, c10257p, null);
            c10257p2 = c10257p;
            c5155q2.m8525i0(c8178n7222);
            m8497O11 = c8178n7222;
            c5155q2.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O11, c5155q2, valueOf7222);
            Integer valueOf8222 = Integer.valueOf(c7851f62.f32264b);
            valueOf2 = Boolean.valueOf(z8);
            valueOf3 = Boolean.valueOf(c3679c4.m6847i());
            c5155q2.m8506Y(-1224400529);
            m8520g5 = c5155q2.m8520g(c3679c4) | (i15 != i16) | c5155q2.m8520g(m974a);
            m8497O12 = c5155q2.m8497O();
            if (m8520g5) {
            }
            bool = valueOf3;
            C3679c c3679c7222 = c3679c4;
            bool2 = valueOf2;
            c0396i = m974a;
            C8188o7 c8188o7222 = new C8188o7(c3679c7222, z8, c0396i, interfaceC5122Z25222, null);
            c3679c4 = c3679c7222;
            c5155q2.m8525i0(c8188o7222);
            m8497O12 = c8188o7222;
            c5155q2.m8539t();
            AbstractC5157r.m8588i(valueOf8222, bool2, bool, (InterfaceC5044e) m8497O12, c5155q2);
            if (((Configuration) c5155q2.m8530l(AndroidCompositionLocals_androidKt.f24547a)).orientation != 2) {
            }
            InterfaceC7738q interfaceC7738q222 = C7735n.f31624m;
            InterfaceC7738q m10213d222 = AbstractC6079e.m10213d(interfaceC7738q222);
            if (z8 || !z22) {
            }
            AbstractC12295c.m19524a(m10213d222.mo483j(interfaceC7738q222), null, false, AbstractC6929b.m12224b(1159367312, new C8298z7(z8, c3679c4, c7851f62, z9, interfaceC5040a, interfaceC5040a3, c3374e03, z29222, containsKey222, streamItem4, z20, interfaceC5040a15222, c10257p3222, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, interfaceC5042c2, z21, c0396i, interfaceC5040a11, z17, c5130d03, m8606z3, m8567V, z10, interfaceC5040a2, interfaceC5040a12, interfaceC5040a10, list5, interfaceC5040a13, str11, interfaceC5040a6, interfaceC5040a5, interfaceC5045f2, interfaceC5044e2, interfaceC5045f, interfaceC5042c6, interfaceC5042c5, interfaceC5040a4, interfaceC5122Z4, c7847f2, m13470o, c8025y2, interfaceC5042c3, interfaceC5042c4, m13457a, c10257p2), c5155q), c5155q, 3072, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.m8481f(new InterfaceC5044e(z8, z9, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC5040a4, interfaceC5040a5, interfaceC5040a6, interfaceC5040a7, interfaceC5044e, interfaceC5042c, interfaceC5040a8, interfaceC5040a9, interfaceC5042c2, interfaceC5040a10, interfaceC5040a11, interfaceC5042c3, interfaceC5045f, interfaceC5045f2, interfaceC5044e2, interfaceC5042c4, z10, interfaceC5042c5, interfaceC5040a12, interfaceC5040a13, interfaceC5044e3, interfaceC5042c6, i8) { // from class: i5.W6

                /* renamed from: A */
                public final /* synthetic */ InterfaceC5042c f33586A;

                /* renamed from: B */
                public final /* synthetic */ InterfaceC5040a f33587B;

                /* renamed from: C */
                public final /* synthetic */ InterfaceC5040a f33588C;

                /* renamed from: D */
                public final /* synthetic */ InterfaceC5042c f33589D;

                /* renamed from: E */
                public final /* synthetic */ InterfaceC5045f f33590E;

                /* renamed from: F */
                public final /* synthetic */ InterfaceC5045f f33591F;

                /* renamed from: G */
                public final /* synthetic */ InterfaceC5044e f33592G;

                /* renamed from: H */
                public final /* synthetic */ InterfaceC5042c f33593H;

                /* renamed from: I */
                public final /* synthetic */ boolean f33594I;

                /* renamed from: J */
                public final /* synthetic */ InterfaceC5042c f33595J;

                /* renamed from: K */
                public final /* synthetic */ InterfaceC5040a f33596K;

                /* renamed from: L */
                public final /* synthetic */ InterfaceC5040a f33597L;

                /* renamed from: M */
                public final /* synthetic */ InterfaceC5044e f33598M;

                /* renamed from: N */
                public final /* synthetic */ InterfaceC5042c f33599N;

                /* renamed from: n */
                public final /* synthetic */ boolean f33601n;

                /* renamed from: o */
                public final /* synthetic */ boolean f33602o;

                /* renamed from: p */
                public final /* synthetic */ InterfaceC5040a f33603p;

                /* renamed from: q */
                public final /* synthetic */ InterfaceC5040a f33604q;

                /* renamed from: r */
                public final /* synthetic */ InterfaceC5040a f33605r;

                /* renamed from: s */
                public final /* synthetic */ InterfaceC5040a f33606s;

                /* renamed from: t */
                public final /* synthetic */ InterfaceC5040a f33607t;

                /* renamed from: u */
                public final /* synthetic */ InterfaceC5040a f33608u;

                /* renamed from: v */
                public final /* synthetic */ InterfaceC5040a f33609v;

                /* renamed from: w */
                public final /* synthetic */ InterfaceC5044e f33610w;

                /* renamed from: x */
                public final /* synthetic */ InterfaceC5042c f33611x;

                /* renamed from: y */
                public final /* synthetic */ InterfaceC5040a f33612y;

                /* renamed from: z */
                public final /* synthetic */ InterfaceC5040a f33613z;

                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj17, Object obj18) {
                    ((Integer) obj18).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(196609);
                    C7851F6 c7851f65 = C7851F6.this;
                    InterfaceC5044e interfaceC5044e5 = this.f33598M;
                    InterfaceC5042c interfaceC5042c11 = this.f33599N;
                    AbstractC7985T7.m13660n(c7851f65, this.f33601n, this.f33602o, this.f33603p, this.f33604q, this.f33605r, this.f33606s, this.f33607t, this.f33608u, this.f33609v, this.f33610w, this.f33611x, this.f33612y, this.f33613z, this.f33586A, this.f33587B, this.f33588C, this.f33589D, this.f33590E, this.f33591F, this.f33592G, this.f33593H, this.f33594I, this.f33595J, this.f33596K, this.f33597L, interfaceC5044e5, interfaceC5042c11, (C5155q) obj17, m8587h0);
                    return C0900B.f3255a;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:339:0x0372, code lost:
    
        if (r8 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x01ef, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r0) != false) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0680  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b2  */
    /* JADX WARN: Type inference failed for: r39v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13661o(final C7851F6 c7851f6, final boolean z8, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final C3374e0 c3374e0, final boolean z9, final boolean z10, final boolean z11, final boolean z12, final InterfaceC5040a interfaceC5040a3, C10257p c10257p, C10257p c10257p2, final InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8, final int i9, final int i10) {
        C10257p c10257p3;
        int i11;
        int i12;
        C10257p c10257p4;
        C10257p c10257p5;
        boolean m6374O;
        String str;
        boolean m8520g;
        Object m8497O;
        C5112U c5112u;
        int i13;
        String str2;
        boolean m8520g2;
        String download;
        String str3;
        String str4;
        String obj;
        Object m7903z;
        Object obj2;
        boolean m8516e;
        Object m8497O2;
        C5112U c5112u2;
        boolean z13;
        Object m8497O3;
        Object m507h;
        C10257p c10257p6;
        Object m8497O4;
        Object m8497O5;
        boolean z14;
        Object m8497O6;
        boolean m8520g3;
        Object m8497O7;
        int i14;
        String title;
        Integer num;
        boolean m12354c1;
        C5155q c5155q2;
        C5112U c5112u3;
        C7735n c7735n;
        boolean z15;
        C10257p c10257p7;
        String str5;
        ?? r39;
        InterfaceC7738q m10214e;
        C7735n c7735n2;
        C5112U c5112u4;
        C7735n c7735n3;
        int i15;
        C10257p c10257p8;
        C10257p c10257p9;
        C10207e c10207e;
        int i16;
        InterfaceC7738q m5612a;
        long m7487b;
        final C10257p c10257p10;
        final C10257p c10257p11;
        String str6;
        C5112U c5112u5;
        C5112U c5112u6;
        boolean m8520g4;
        Object m8497O8;
        InterfaceC7738q m5612a2;
        boolean m8520g5;
        Object m8497O9;
        c5155q.m8509a0(2013439866);
        int i17 = i8 | (c5155q.m8524i(c7851f6) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a2) ? 2048 : 1024) | (c5155q.m8524i(c3374e0) ? 16384 : 8192) | (c5155q.m8522h(z9) ? 131072 : 65536) | (c5155q.m8522h(z10) ? 1048576 : 524288) | (c5155q.m8522h(z11) ? 8388608 : 4194304) | (c5155q.m8522h(z12) ? 67108864 : 33554432) | (c5155q.m8524i(interfaceC5040a3) ? 536870912 : 268435456);
        int i18 = 1024 & i10;
        if (i18 != 0) {
            i11 = i9 | 6;
            c10257p3 = c10257p;
        } else {
            c10257p3 = c10257p;
            if ((i9 & 6) == 0) {
                i11 = i9 | (c5155q.m8520g(c10257p3) ? 4 : 2);
            } else {
                i11 = i9;
            }
        }
        int i19 = 2048 & i10;
        if (i19 != 0) {
            i11 |= 48;
        } else if ((i9 & 48) == 0) {
            i12 = i19;
            i11 |= c5155q.m8520g(c10257p2) ? 32 : 16;
            int i20 = i11 | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
            if ((i17 & 306783379) != 306783378 && (i20 & 147) == 146 && c5155q.m8487E()) {
                c5155q.m8500S();
                c10257p10 = c10257p2;
                c10257p11 = c10257p3;
            } else {
                c10257p4 = i18 == 0 ? null : c10257p3;
                c10257p5 = i12 == 0 ? null : c10257p2;
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                m6374O = AbstractC3488b.m6374O(c7851f6.f32276n);
                c5155q.m8506Y(-1633490746);
                int i21 = c7851f6.f32269g;
                boolean m8516e2 = c5155q.m8516e(i21);
                str = c7851f6.f32279q;
                m8520g = m8516e2 | c5155q.m8520g(str);
                m8497O = c5155q.m8497O();
                c5112u = C5145l.f20694a;
                if (!m8520g || m8497O == c5112u) {
                    if (str == null) {
                        i13 = i20;
                        m8497O = AbstractC7049p.m12333E1(AbstractC8939a.m14907a("\\s+").m12327g(AbstractC8939a.m14907a("<[^>]+>").m12327g(str, " "), " ")).toString();
                    } else {
                        i13 = i20;
                        m8497O = null;
                    }
                    if (m8497O == null) {
                        m8497O = "";
                    }
                    c5155q.m8525i0(m8497O);
                } else {
                    i13 = i20;
                }
                str2 = (String) m8497O;
                c5155q.m8536q(false);
                SourcesResult sourcesResult = c7851f6.f32270h;
                String download2 = sourcesResult.getDownload();
                c5155q.m8506Y(5004770);
                m8520g2 = c5155q.m8520g(download2);
                Object m8497O10 = c5155q.m8497O();
                if (!m8520g2 || m8497O10 == c5112u) {
                    download = sourcesResult.getDownload();
                    if (download != null || (obj = AbstractC7049p.m12333E1(download).toString()) == null) {
                        str3 = str2;
                    } else {
                        try {
                            m7903z = Uri.parse(obj);
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        if (m7903z instanceof C0913l) {
                            m7903z = null;
                        }
                        Uri uri = (Uri) m7903z;
                        str3 = str2;
                        if (AbstractC7056w.m12384B0(uri != null ? uri.getScheme() : null, "https", true)) {
                            String host = uri != null ? uri.getHost() : null;
                            str4 = host != null ? obj : null;
                        }
                    }
                    c5155q.m8525i0(str4);
                    obj2 = str4;
                } else {
                    str3 = str2;
                    obj2 = m8497O10;
                }
                String str7 = (String) obj2;
                c5155q.m8536q(false);
                double number = c7851f6.m13462g().getNumber();
                c5155q.m8506Y(-1633490746);
                m8516e = c5155q.m8516e(i21) | c5155q.m8512c(number);
                m8497O2 = c5155q.m8497O();
                c5112u2 = C5112U.f20651r;
                if (!m8516e || m8497O2 == c5112u) {
                    m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                c5155q.m8536q(false);
                z13 = str3.length() <= 180;
                c5155q.m8506Y(1849434622);
                m8497O3 = c5155q.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = AbstractC0203L.m520u(c5155q);
                }
                C10257p c10257p12 = (C10257p) m8497O3;
                m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                if (m507h == c5112u) {
                    m507h = AbstractC0203L.m520u(c5155q);
                }
                c10257p6 = (C10257p) m507h;
                c5155q.m8536q(false);
                C10257p c10257p13 = (z13 || c10257p4 == null) ? c10257p12 : c10257p4;
                if (!z13 && c10257p4 != null) {
                    c10257p6 = c10257p4;
                }
                m8497O4 = c5155q.m8497O();
                if (m8497O4 == c5112u) {
                    m8497O4 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                C10207e c10207e2 = ((C5171y) m8497O4).f20858m;
                c5155q.m8506Y(1849434622);
                m8497O5 = c5155q.m8497O();
                if (m8497O5 == c5112u) {
                    m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q.m8525i0(m8497O5);
                }
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O5;
                c5155q.m8536q(false);
                c5155q.m8506Y(-1746271574);
                int i22 = i13 & 112;
                z14 = (i22 != 32) | ((i17 & 896) != 256);
                m8497O6 = c5155q.m8497O();
                if (!z14 || m8497O6 == c5112u) {
                    m8497O6 = new C7854G(c10257p5, interfaceC5040a, interfaceC5122Z2, 5);
                    c5155q.m8525i0(m8497O6);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O6;
                c5155q.m8536q(false);
                Boolean valueOf = Boolean.valueOf(z8);
                c5155q.m8506Y(-1633490746);
                m8520g3 = c5155q.m8520g(c10257p6);
                m8497O7 = c5155q.m8497O();
                if (!m8520g3 || m8497O7 == c5112u) {
                    m8497O7 = new C7812B7(null, interfaceC5122Z2, c10257p6);
                    c5155q.m8525i0(m8497O7);
                }
                c5155q.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q, valueOf);
                InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6079e.m10214e(interfaceC7738q, 1.0f));
                C0222c c0222c = AbstractC0240l.f808c;
                C7728g c7728g = C7723b.f31611y;
                C10257p c10257p14 = c10257p5;
                C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
                i14 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10182a);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8531l0();
                } else {
                    c5155q.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i14))) {
                    AbstractC10303E.m16437A(i14, c5155q, i14, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                if (m6374O) {
                    title = c7851f6.m13462g().getTitle();
                    if (title != null) {
                        if (AbstractC7049p.m12354c1(title)) {
                            title = null;
                        }
                    }
                    title = AbstractC5147m.m8427F("Episode ", c7851f6.m13462g().getDisplayNumber());
                } else {
                    title = c7851f6.f32274l;
                }
                AbstractC4237E3.m7395b(title, null, AbstractC4362g2.m7472g(c5155q).f16784q, 0L, C4871t.f19476w, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC4362g2.m7473h(c5155q).f16146g, c5155q, 196608, 3120, 55258);
                C1326d m7859A = AbstractC4759u.m7859A();
                num = c7851f6.f32277o;
                if (num != null) {
                    m7859A.add(num.intValue() + "% score");
                }
                if (!m6374O) {
                    m7859A.add("Episode " + c7851f6.m13462g().getDisplayNumber());
                }
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), " · ", null, null, 0, null, null, 62);
                C3617M c3617m = AbstractC4362g2.m7473h(c5155q).f16150k;
                C10207e c10207e3 = c10207e2;
                long j8 = AbstractC4362g2.m7472g(c5155q).f16786s;
                C7735n c7735n4 = C7735n.f31624m;
                AbstractC4237E3.m7395b(m2306R0, AbstractC6075a.m10201l(c7735n4, 0.0f, 3, 0.0f, 0.0f, 13), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 48, 0, 65528);
                c5155q.m8506Y(2050169862);
                m12354c1 = AbstractC7049p.m12354c1(str3);
                C7730i c7730i = C7723b.f31603q;
                if (m12354c1) {
                    c7735n = c7735n4;
                    AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n4, 0.0f, 7, 0.0f, 0.0f, 13), AbstractC4362g2.m7472g(c5155q).m7487b(), 0L, null, null, 0L, null, 0L, 2, false, m13662p(interfaceC5122Z) ? Integer.MAX_VALUE : 2, 0, null, AbstractC4362g2.m7473h(c5155q).f16151l, c5155q, 48, 48, 55288);
                    if (z13) {
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q);
                        InterfaceC7738q m10257b = AbstractC6093a.m10257b(new HorizontalAlignElement(C7723b.f31597A), c10257p13);
                        c5155q.m8506Y(-1746271574);
                        boolean m8520g6 = c5155q.m8520g(interfaceC5122Z) | c5155q.m8524i(c10207e3) | c5155q.m8520g(c10257p6);
                        c10257p7 = c10257p13;
                        Object m8497O11 = c5155q.m8497O();
                        if (m8520g6) {
                            c5112u5 = c5112u;
                        } else {
                            c5112u5 = c5112u;
                            if (m8497O11 != c5112u5) {
                                c5112u6 = c5112u5;
                                c5155q.m8539t();
                                InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O11);
                                float f8 = 16;
                                c5112u3 = c5112u6;
                                InterfaceC7738q m6856a = AbstractC3692p.m6856a(m10269b, m6858c, AbstractC1523g.m3266b(f8), 0.0f, c5155q, 0, 4);
                                int i23 = C10548x.f44722j;
                                c10207e3 = c10207e3;
                                str5 = str7;
                                InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6065a.m10176b(m6856a, m6858c.m6859a(AbstractC10513V.m16910t()), AbstractC1523g.m3266b(f8)), AbstractC1523g.m3266b(f8));
                                c5155q.m8506Y(5004770);
                                m8520g4 = c5155q.m8520g(interfaceC5122Z);
                                m8497O8 = c5155q.m8497O();
                                if (!m8520g4 || m8497O8 == c5112u3) {
                                    m8497O8 = new C8083e2(25, interfaceC5122Z);
                                    c5155q.m8525i0(m8497O8);
                                }
                                c5155q.m8539t();
                                m5612a2 = AbstractC3225m.m5612a(m16047N, false, (InterfaceC5042c) m8497O8);
                                Boolean valueOf2 = Boolean.valueOf(m13662p(interfaceC5122Z));
                                c5155q.m8506Y(5004770);
                                m8520g5 = c5155q.m8520g(interfaceC5122Z);
                                m8497O9 = c5155q.m8497O();
                                if (!m8520g5 || m8497O9 == c5112u3) {
                                    m8497O9 = new C7832D7(interfaceC5122Z, null);
                                    c5155q.m8525i0(m8497O9);
                                }
                                c5155q.m8539t();
                                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6070f.m10184c(AbstractC0276G.m595a(m5612a2, valueOf2, (InterfaceC5044e) m8497O9), false, 3), 10, 6);
                                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                                int m8555J = AbstractC5157r.m8555J(c5155q);
                                InterfaceC5142j0 m8483A = c5155q.m8483A();
                                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10198i);
                                C1388j m3068a = C1390k.m3068a();
                                if (AbstractC0165m.m385H(c5155q.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw null;
                                }
                                c5155q.m8513c0();
                                if (c5155q.m8486D()) {
                                    c5155q.m8532m(m3068a);
                                } else {
                                    c5155q.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m587e);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A);
                                C1386i m3069b = C1390k.m3069b();
                                if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J))) {
                                    AbstractC10303E.m16437A(m8555J, c5155q, m8555J, m3069b);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c2);
                                AbstractC4237E3.m7395b(m13662p(interfaceC5122Z) ? "Less" : "More", null, m6858c.m6864f(AbstractC4362g2.m7472g(c5155q).m7488c()), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q).f16152m, c5155q, 0, 0, 65530);
                                c5155q2 = c5155q;
                                c5155q2.m8538s();
                                r39 = 0;
                                c5155q2.m8539t();
                                m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                                InterfaceC7738q m10201l = AbstractC6075a.m10201l(m10214e, 0.0f, AbstractC7049p.m12354c1(str3) ? 10 : 4, 0.0f, 0.0f, 13);
                                C7729h c7729h = C7723b.f31609w;
                                C0222c c0222c2 = AbstractC0240l.f806a;
                                C0265x0 m589b = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q2, 48);
                                int m8555J2 = AbstractC5157r.m8555J(c5155q2);
                                InterfaceC5142j0 m8483A2 = c5155q2.m8483A();
                                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10201l);
                                C1388j m3068a2 = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw r39;
                                }
                                c5155q2.m8513c0();
                                if (c5155q2.m8486D()) {
                                    c5155q2.m8532m(m3068a2);
                                } else {
                                    c5155q2.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q2, m589b);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q2, m8483A2);
                                C1386i m3069b2 = C1390k.m3069b();
                                if (c5155q2.m8486D() || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(m8555J2))) {
                                    AbstractC10303E.m16437A(m8555J2, c5155q2, m8555J2, m3069b2);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q2, m13360c3);
                                if (1.0f <= 0.0d) {
                                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                                }
                                float f9 = 8;
                                C5155q c5155q3 = c5155q2;
                                InterfaceC7738q m6850c = AbstractC3682f.m6850c(AbstractC6065a.m10179e(AbstractC10102f.m16047N(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), AbstractC1523g.m3266b(f9)), false, AbstractC5147m.m8427F("Open ", c7851f6.m13468m()), null, interfaceC5040a2, 5), AbstractC1523g.m3266b(f9), 0.0f, c5155q3, 0, 6);
                                C0265x0 m589b2 = AbstractC0261v0.m589b(c0222c2, c7729h, c5155q3, 48);
                                int m8555J3 = AbstractC5157r.m8555J(c5155q3);
                                InterfaceC5142j0 m8483A3 = c5155q3.m8483A();
                                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m6850c);
                                C1388j m3068a3 = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q3.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw r39;
                                }
                                c5155q3.m8513c0();
                                if (c5155q3.m8486D()) {
                                    c5155q3.m8532m(m3068a3);
                                } else {
                                    c5155q3.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q3, m589b2);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q3, m8483A3);
                                C1386i m3069b3 = C1390k.m3069b();
                                if (c5155q3.m8486D() || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(m8555J3))) {
                                    AbstractC10303E.m16437A(m8555J3, c5155q3, m8555J3, m3069b3);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q3, m13360c4);
                                AbstractC7585p.m13184c(c7851f6.f32275m, null, AbstractC6079e.m10221l(c7735n, 44), null, C1029i.f3680b, c5155q, 1573296, 4024);
                                C7735n c7735n5 = c7735n;
                                InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n5, 10, 0.0f, 0.0f, 0.0f, 14);
                                C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
                                int m8555J4 = AbstractC5157r.m8555J(c5155q);
                                InterfaceC5142j0 m8483A4 = c5155q.m8483A();
                                InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q, m10201l2);
                                C1388j m3068a4 = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw r39;
                                }
                                c5155q.m8513c0();
                                if (c5155q.m8486D()) {
                                    c5155q.m8532m(m3068a4);
                                } else {
                                    c5155q.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m591a2);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A4);
                                C1386i m3069b4 = C1390k.m3069b();
                                if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J4))) {
                                    AbstractC10303E.m16437A(m8555J4, c5155q, m8555J4, m3069b4);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c5);
                                AbstractC4237E3.m7395b(c7851f6.m13468m(), null, AbstractC4362g2.m7472g(c5155q).f16784q, 0L, C4871t.f19474u, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC4362g2.m7473h(c5155q).f16148i, c5155q, 196608, 3120, 55258);
                                C5155q c5155q4 = c5155q;
                                Integer num2 = c7851f6.f32278p;
                                c5155q4.m8506Y(-1730670344);
                                if (num2 != null) {
                                    AbstractC4237E3.m7395b(AbstractC3488b.m6409t(num2.intValue()).concat(" members"), null, AbstractC4362g2.m7472g(c5155q4).m7487b(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC4362g2.m7473h(c5155q4).m7415c(), c5155q4, 0, 0, 65530);
                                    c5155q4 = c5155q4;
                                }
                                c5155q4.m8539t();
                                c5155q4.m8538s();
                                c5155q4.m8538s();
                                boolean z16 = z11 || z9 || z10;
                                c5155q4.m8506Y(243008010);
                                if (str5 != null) {
                                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q4);
                                    C4224C0 m6866h = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q4));
                                    C5155q c5155q5 = c5155q4;
                                    InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n5, m6858c2, AbstractC1523g.m3268d(), 0.0f, c5155q5, 6, 4);
                                    c7735n2 = c7735n5;
                                    c5155q5.m8506Y(-1746271574);
                                    String str8 = str5;
                                    boolean m8524i = c5155q5.m8524i(context) | c5155q5.m8520g(str8);
                                    Object m8497O12 = c5155q5.m8497O();
                                    if (m8524i || m8497O12 == c5112u3) {
                                        m8497O12 = new C3466y(2, context, str8);
                                        c5155q5.m8525i0(m8497O12);
                                    }
                                    c5155q5.m8539t();
                                    AbstractC4362g2.m7468c((InterfaceC5040a) m8497O12, m6856a2, false, m6866h, AbstractC6929b.m12224b(620382568, new C3846X0(m6858c2, 11), c5155q5), c5155q5, 196608, 20);
                                    c5155q4 = c5155q5;
                                } else {
                                    c7735n2 = c7735n5;
                                }
                                c5155q4.m8539t();
                                c5155q4.m8506Y(243061173);
                                if (z16) {
                                    boolean z17 = c3374e0 != null || z9 || (z11 && !z10 && (z12 || (c3374e0 == null || c3374e0.m6063h() == EnumC3399j0.f12290p)));
                                    if (z10) {
                                        str6 = "Preparing episode download";
                                    } else {
                                        if (z9) {
                                            if ((c3374e0 != null ? c3374e0.m6063h() : r39) != EnumC3399j0.f12288n) {
                                                str6 = "Episode downloaded";
                                            }
                                        }
                                        if ((c3374e0 != null ? c3374e0.m6063h() : r39) == EnumC3399j0.f12288n) {
                                            Float m6061f = c3374e0.m6061f();
                                            Integer valueOf3 = m6061f != null ? Integer.valueOf((int) m6061f.floatValue()) : r39;
                                            if (valueOf3 != null) {
                                                str6 = "Downloading episode, " + valueOf3 + " percent";
                                            } else {
                                                str6 = "Downloading episode";
                                            }
                                        } else {
                                            if ((c3374e0 != null ? c3374e0.m6063h() : r39) == EnumC3399j0.f12287m) {
                                                str6 = "Episode download queued";
                                            } else {
                                                if ((c3374e0 != null ? c3374e0.m6063h() : r39) == EnumC3399j0.f12290p) {
                                                    str6 = "Retry episode download";
                                                } else {
                                                    str6 = (c3374e0 != null ? c3374e0.m6063h() : r39) == EnumC3399j0.f12291q ? "Removing episode download" : "Download episode";
                                                }
                                            }
                                        }
                                    }
                                    String str9 = str6;
                                    C3693q m6858c3 = AbstractC3692p.m6858c(c5155q4);
                                    C4224C0 m6866h2 = m6858c3.m6866h(AbstractC4362g2.m7474i(c5155q4));
                                    C5155q c5155q6 = c5155q4;
                                    C7735n c7735n6 = c7735n2;
                                    boolean z18 = z17;
                                    i15 = i22;
                                    c10257p8 = c10257p14;
                                    c5112u4 = c5112u3;
                                    c10257p9 = c10257p7;
                                    c10207e = c10207e3;
                                    i16 = 5;
                                    c7735n3 = c7735n6;
                                    AbstractC4362g2.m7468c(interfaceC5040a3, AbstractC3692p.m6856a(c7735n6, m6858c3, AbstractC1523g.m3268d(), 0.0f, c5155q6, 6, 4), z18, m6866h2, AbstractC6929b.m12224b(1197681297, new C3015K(z10, c3374e0, str9, z9, m6858c3), c5155q6), c5155q6, ((i17 >> 27) & 14) | 196608, 16);
                                    c5155q4 = c5155q6;
                                } else {
                                    c5112u4 = c5112u3;
                                    c7735n3 = c7735n2;
                                    i15 = i22;
                                    c10257p8 = c10257p14;
                                    c10257p9 = c10257p7;
                                    c10207e = c10207e3;
                                    i16 = 5;
                                }
                                c5155q4.m8539t();
                                C3693q m6858c4 = AbstractC3692p.m6858c(c5155q4);
                                InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n3, 48);
                                c5155q4.m8506Y(-1633490746);
                                boolean m8520g7 = ((i17 & 112) == 32) | c5155q4.m8520g(interfaceC5040a4);
                                Object m8497O13 = c5155q4.m8497O();
                                if (m8520g7 || m8497O13 == c5112u4) {
                                    m8497O13 = new C2673x1(z8, interfaceC5040a4, i16);
                                    c5155q4.m8525i0(m8497O13);
                                }
                                c5155q4.m8539t();
                                m5612a = AbstractC3225m.m5612a(m10221l, false, (InterfaceC5042c) m8497O13);
                                InterfaceC7738q m10257b2 = AbstractC6093a.m10257b(m5612a, c10257p6);
                                c5155q4.m8506Y(-1224400529);
                                boolean m8520g8 = c5155q4.m8520g(interfaceC5040a4) | c5155q4.m8522h(z13) | c5155q4.m8524i(c10207e) | c5155q4.m8520g(c10257p9) | (i15 == 32);
                                Object m8497O14 = c5155q4.m8497O();
                                if (m8520g8 || m8497O14 == c5112u4) {
                                    m8497O14 = new C7862G7(interfaceC5040a4, z13, c10207e, c10257p8, c10257p9);
                                    c5155q4.m8525i0(m8497O14);
                                }
                                c5155q4.m8539t();
                                C5155q c5155q7 = c5155q4;
                                InterfaceC7738q m6856a3 = AbstractC3692p.m6856a(AbstractC6097a.m10269b(m10257b2, (InterfaceC5042c) m8497O14), m6858c4, AbstractC1523g.m3268d(), 0.0f, c5155q7, 0, 4);
                                int i24 = C10548x.f44722j;
                                InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6065a.m10176b(m6856a3, m6858c4.m6859a(AbstractC10513V.m16910t()), AbstractC1523g.m3268d()), AbstractC1523g.m3268d());
                                Boolean valueOf4 = Boolean.valueOf(z8);
                                c5155q7.m8506Y(5004770);
                                boolean m8520g9 = c5155q7.m8520g(interfaceC5040a4);
                                Object m8497O15 = c5155q7.m8497O();
                                if (m8520g9 || m8497O15 == c5112u4) {
                                    m8497O15 = new C7872H7(interfaceC5040a4, null);
                                    c5155q7.m8525i0(m8497O15);
                                }
                                c5155q7.m8539t();
                                InterfaceC7738q m10184c = AbstractC6070f.m10184c(AbstractC0276G.m595a(m16047N2, valueOf4, (InterfaceC5044e) m8497O15), false, 3);
                                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                                int m8555J5 = AbstractC5157r.m8555J(c5155q7);
                                InterfaceC5142j0 m8483A5 = c5155q7.m8483A();
                                InterfaceC7738q m13360c6 = AbstractC7739r.m13360c(c5155q7, m10184c);
                                C1388j m3068a5 = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q7.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw null;
                                }
                                c5155q7.m8513c0();
                                if (c5155q7.m8486D()) {
                                    c5155q7.m8532m(m3068a5);
                                } else {
                                    c5155q7.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q7, m587e2);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q7, m8483A5);
                                C1386i m3069b5 = C1390k.m3069b();
                                if (c5155q7.m8486D() || !AbstractC5444k.m9023c(c5155q7.m8497O(), Integer.valueOf(m8555J5))) {
                                    AbstractC10303E.m16437A(m8555J5, c5155q7, m8555J5, m3069b5);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q7, m13360c6);
                                C11428g m8936t = z8 ? AbstractC5427e.m8936t() : AbstractC3489c.m6442V();
                                if (z8) {
                                    c5155q7.m8506Y(-560436799);
                                    m7487b = AbstractC4362g2.m7472g(c5155q7).m7488c();
                                    c5155q7.m8539t();
                                } else {
                                    c5155q7.m8506Y(-560434902);
                                    m7487b = AbstractC4362g2.m7472g(c5155q7).m7487b();
                                    c5155q7.m8539t();
                                }
                                AbstractC4239F0.m7398b(m8936t, null, null, m6858c4.m6864f(m7487b), c5155q7, 48, 4);
                                c5155q.m8538s();
                                c5155q.m8538s();
                                c5155q.m8538s();
                                c10257p10 = c10257p8;
                                c10257p11 = c10257p4;
                            }
                        }
                        c5112u6 = c5112u5;
                        m8497O11 = new C3781G2(c10207e3, interfaceC5122Z, c10257p6, 2);
                        c5155q.m8525i0(m8497O11);
                        c5155q.m8539t();
                        InterfaceC7738q m10269b2 = AbstractC6097a.m10269b(m10257b, (InterfaceC5042c) m8497O11);
                        float f82 = 16;
                        c5112u3 = c5112u6;
                        InterfaceC7738q m6856a4 = AbstractC3692p.m6856a(m10269b2, m6858c, AbstractC1523g.m3266b(f82), 0.0f, c5155q, 0, 4);
                        int i232 = C10548x.f44722j;
                        c10207e3 = c10207e3;
                        str5 = str7;
                        InterfaceC7738q m16047N3 = AbstractC10102f.m16047N(AbstractC6065a.m10176b(m6856a4, m6858c.m6859a(AbstractC10513V.m16910t()), AbstractC1523g.m3266b(f82)), AbstractC1523g.m3266b(f82));
                        c5155q.m8506Y(5004770);
                        m8520g4 = c5155q.m8520g(interfaceC5122Z);
                        m8497O8 = c5155q.m8497O();
                        if (!m8520g4) {
                        }
                        m8497O8 = new C8083e2(25, interfaceC5122Z);
                        c5155q.m8525i0(m8497O8);
                        c5155q.m8539t();
                        m5612a2 = AbstractC3225m.m5612a(m16047N3, false, (InterfaceC5042c) m8497O8);
                        Boolean valueOf22 = Boolean.valueOf(m13662p(interfaceC5122Z));
                        c5155q.m8506Y(5004770);
                        m8520g5 = c5155q.m8520g(interfaceC5122Z);
                        m8497O9 = c5155q.m8497O();
                        if (!m8520g5) {
                        }
                        m8497O9 = new C7832D7(interfaceC5122Z, null);
                        c5155q.m8525i0(m8497O9);
                        c5155q.m8539t();
                        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6070f.m10184c(AbstractC0276G.m595a(m5612a2, valueOf22, (InterfaceC5044e) m8497O9), false, 3), 10, 6);
                        InterfaceC0997J m587e3 = AbstractC0254s.m587e(c7730i, false);
                        int m8555J6 = AbstractC5157r.m8555J(c5155q);
                        InterfaceC5142j0 m8483A6 = c5155q.m8483A();
                        InterfaceC7738q m13360c22 = AbstractC7739r.m13360c(c5155q, m10198i2);
                        C1388j m3068a6 = C1390k.m3068a();
                        if (AbstractC0165m.m385H(c5155q.m8545z())) {
                        }
                    } else {
                        c5155q2 = c5155q;
                        c10257p7 = c10257p13;
                        c5112u3 = c5112u;
                        z15 = false;
                    }
                } else {
                    c5155q2 = c5155q;
                    c5112u3 = c5112u;
                    c7735n = c7735n4;
                    z15 = false;
                    c10257p7 = c10257p13;
                }
                str5 = str7;
                r39 = z15;
                c5155q2.m8539t();
                m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(m10214e, 0.0f, AbstractC7049p.m12354c1(str3) ? 10 : 4, 0.0f, 0.0f, 13);
                C7729h c7729h2 = C7723b.f31609w;
                C0222c c0222c22 = AbstractC0240l.f806a;
                C0265x0 m589b3 = AbstractC0261v0.m589b(c0222c22, c7729h2, c5155q2, 48);
                int m8555J22 = AbstractC5157r.m8555J(c5155q2);
                InterfaceC5142j0 m8483A22 = c5155q2.m8483A();
                InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q2, m10201l3);
                C1388j m3068a22 = C1390k.m3068a();
                if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
                }
            }
            C5154p0 m8541v = c5155q.m8541v();
            if (m8541v != null) {
                m8541v.m8481f(new InterfaceC5044e(z8, interfaceC5040a, interfaceC5040a2, c3374e0, z9, z10, z11, z12, interfaceC5040a3, c10257p11, c10257p10, interfaceC7738q, i8, i9, i10) { // from class: i5.K6

                    /* renamed from: A */
                    public final /* synthetic */ int f32692A;

                    /* renamed from: n */
                    public final /* synthetic */ boolean f32694n;

                    /* renamed from: o */
                    public final /* synthetic */ InterfaceC5040a f32695o;

                    /* renamed from: p */
                    public final /* synthetic */ InterfaceC5040a f32696p;

                    /* renamed from: q */
                    public final /* synthetic */ C3374e0 f32697q;

                    /* renamed from: r */
                    public final /* synthetic */ boolean f32698r;

                    /* renamed from: s */
                    public final /* synthetic */ boolean f32699s;

                    /* renamed from: t */
                    public final /* synthetic */ boolean f32700t;

                    /* renamed from: u */
                    public final /* synthetic */ boolean f32701u;

                    /* renamed from: v */
                    public final /* synthetic */ InterfaceC5040a f32702v;

                    /* renamed from: w */
                    public final /* synthetic */ C10257p f32703w;

                    /* renamed from: x */
                    public final /* synthetic */ C10257p f32704x;

                    /* renamed from: y */
                    public final /* synthetic */ InterfaceC7738q f32705y;

                    /* renamed from: z */
                    public final /* synthetic */ int f32706z;

                    {
                        this.f32706z = i9;
                        this.f32692A = i10;
                    }

                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(32769);
                        int m8587h02 = AbstractC5157r.m8587h0(this.f32706z);
                        C7851F6 c7851f62 = C7851F6.this;
                        InterfaceC7738q interfaceC7738q2 = this.f32705y;
                        int i25 = this.f32692A;
                        AbstractC7985T7.m13661o(c7851f62, this.f32694n, this.f32695o, this.f32696p, this.f32697q, this.f32698r, this.f32699s, this.f32700t, this.f32701u, this.f32702v, this.f32703w, this.f32704x, interfaceC7738q2, (C5155q) obj3, m8587h0, m8587h02, i25);
                        return C0900B.f3255a;
                    }
                });
                return;
            }
            return;
        }
        i12 = i19;
        int i202 = i11 | (c5155q.m8520g(interfaceC7738q) ? 256 : 128);
        if ((i17 & 306783379) != 306783378) {
        }
        if (i18 == 0) {
        }
        if (i12 == 0) {
        }
        Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        m6374O = AbstractC3488b.m6374O(c7851f6.f32276n);
        c5155q.m8506Y(-1633490746);
        int i212 = c7851f6.f32269g;
        boolean m8516e22 = c5155q.m8516e(i212);
        str = c7851f6.f32279q;
        m8520g = m8516e22 | c5155q.m8520g(str);
        m8497O = c5155q.m8497O();
        c5112u = C5145l.f20694a;
        if (m8520g) {
        }
        if (str == null) {
        }
        if (m8497O == null) {
        }
        c5155q.m8525i0(m8497O);
        str2 = (String) m8497O;
        c5155q.m8536q(false);
        SourcesResult sourcesResult2 = c7851f6.f32270h;
        String download22 = sourcesResult2.getDownload();
        c5155q.m8506Y(5004770);
        m8520g2 = c5155q.m8520g(download22);
        Object m8497O102 = c5155q.m8497O();
        if (m8520g2) {
        }
        download = sourcesResult2.getDownload();
        if (download != null) {
        }
        str3 = str2;
        c5155q.m8525i0(str4);
        obj2 = str4;
        String str72 = (String) obj2;
        c5155q.m8536q(false);
        double number2 = c7851f6.m13462g().getNumber();
        c5155q.m8506Y(-1633490746);
        m8516e = c5155q.m8516e(i212) | c5155q.m8512c(number2);
        m8497O2 = c5155q.m8497O();
        c5112u2 = C5112U.f20651r;
        if (!m8516e) {
        }
        m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
        c5155q.m8525i0(m8497O2);
        InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O2;
        c5155q.m8536q(false);
        if (str3.length() <= 180) {
        }
        c5155q.m8506Y(1849434622);
        m8497O3 = c5155q.m8497O();
        if (m8497O3 == c5112u) {
        }
        C10257p c10257p122 = (C10257p) m8497O3;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == c5112u) {
        }
        c10257p6 = (C10257p) m507h;
        c5155q.m8536q(false);
        if (z13) {
        }
        if (!z13) {
            c10257p6 = c10257p4;
        }
        m8497O4 = c5155q.m8497O();
        if (m8497O4 == c5112u) {
        }
        C10207e c10207e22 = ((C5171y) m8497O4).f20858m;
        c5155q.m8506Y(1849434622);
        m8497O5 = c5155q.m8497O();
        if (m8497O5 == c5112u) {
        }
        InterfaceC5122Z interfaceC5122Z22 = (InterfaceC5122Z) m8497O5;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1746271574);
        int i222 = i13 & 112;
        z14 = (i222 != 32) | ((i17 & 896) != 256);
        m8497O6 = c5155q.m8497O();
        if (!z14) {
        }
        m8497O6 = new C7854G(c10257p5, interfaceC5040a, interfaceC5122Z22, 5);
        c5155q.m8525i0(m8497O6);
        InterfaceC5040a interfaceC5040a42 = (InterfaceC5040a) m8497O6;
        c5155q.m8536q(false);
        Boolean valueOf5 = Boolean.valueOf(z8);
        c5155q.m8506Y(-1633490746);
        m8520g3 = c5155q.m8520g(c10257p6);
        m8497O7 = c5155q.m8497O();
        if (!m8520g3) {
        }
        m8497O7 = new C7812B7(null, interfaceC5122Z22, c10257p6);
        c5155q.m8525i0(m8497O7);
        c5155q.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O7, c5155q, valueOf5);
        InterfaceC7738q m10182a2 = AbstractC6070f.m10182a(AbstractC6079e.m10214e(interfaceC7738q, 1.0f));
        C0222c c0222c3 = AbstractC0240l.f808c;
        C7728g c7728g2 = C7723b.f31611y;
        C10257p c10257p142 = c10257p5;
        C0181A m591a3 = AbstractC0266y.m591a(c0222c3, c7728g2, c5155q, 0);
        i14 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c7 = AbstractC7739r.m13360c(c5155q, m10182a2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a3);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q.f20739O) {
        }
        AbstractC10303E.m16437A(i14, c5155q, i14, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c7);
        if (m6374O) {
        }
        AbstractC4237E3.m7395b(title, null, AbstractC4362g2.m7472g(c5155q).f16784q, 0L, C4871t.f19476w, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC4362g2.m7473h(c5155q).f16146g, c5155q, 196608, 3120, 55258);
        C1326d m7859A2 = AbstractC4759u.m7859A();
        num = c7851f6.f32277o;
        if (num != null) {
        }
        if (!m6374O) {
        }
        String m2306R02 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A2), " · ", null, null, 0, null, null, 62);
        C3617M c3617m2 = AbstractC4362g2.m7473h(c5155q).f16150k;
        C10207e c10207e32 = c10207e22;
        long j82 = AbstractC4362g2.m7472g(c5155q).f16786s;
        C7735n c7735n42 = C7735n.f31624m;
        AbstractC4237E3.m7395b(m2306R02, AbstractC6075a.m10201l(c7735n42, 0.0f, 3, 0.0f, 0.0f, 13), j82, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m2, c5155q, 48, 0, 65528);
        c5155q.m8506Y(2050169862);
        m12354c1 = AbstractC7049p.m12354c1(str3);
        C7730i c7730i2 = C7723b.f31603q;
        if (m12354c1) {
        }
        str5 = str72;
        r39 = z15;
        c5155q2.m8539t();
        m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
        InterfaceC7738q m10201l32 = AbstractC6075a.m10201l(m10214e, 0.0f, AbstractC7049p.m12354c1(str3) ? 10 : 4, 0.0f, 0.0f, 13);
        C7729h c7729h22 = C7723b.f31609w;
        C0222c c0222c222 = AbstractC0240l.f806a;
        C0265x0 m589b32 = AbstractC0261v0.m589b(c0222c222, c7729h22, c5155q2, 48);
        int m8555J222 = AbstractC5157r.m8555J(c5155q2);
        InterfaceC5142j0 m8483A222 = c5155q2.m8483A();
        InterfaceC7738q m13360c322 = AbstractC7739r.m13360c(c5155q2, m10201l32);
        C1388j m3068a222 = C1390k.m3068a();
        if (!AbstractC0165m.m385H(c5155q2.m8545z())) {
        }
    }

    /* renamed from: p */
    public static final boolean m13662p(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x076f  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0d6e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07f8  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x072e  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m13663q(final int i8, final String str, final String str2, final String str3, boolean z8, boolean z9, InterfaceC5042c interfaceC5042c, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, boolean z10, final boolean z11, InterfaceC5044e interfaceC5044e, Long l8, C7893J8 c7893j8, C5155q c5155q, final int i9, final int i10, final int i11) {
        int i12;
        boolean z12;
        int i13;
        InterfaceC5042c interfaceC5042c2;
        int i14;
        boolean z13;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z14;
        InterfaceC5042c interfaceC5042c3;
        InterfaceC5044e interfaceC5044e2;
        int i19;
        char c6;
        C7893J8 c7893j82;
        int i20;
        Long l9;
        boolean z15;
        boolean z16;
        Long l10;
        int i21;
        int i22;
        Context context;
        int i23;
        boolean z17;
        String str4;
        Object[] objArr;
        InterfaceC5042c interfaceC5042c4;
        InterfaceC5044e interfaceC5044e3;
        int i24;
        Object obj;
        C5155q c5155q2;
        C7893J8 c7893j83;
        InterfaceC5122Z interfaceC5122Z;
        boolean z18;
        boolean z19;
        EnumC9062H4 enumC9062H4;
        InterfaceC5044e interfaceC5044e4;
        InterfaceC5122Z interfaceC5122Z2;
        InterfaceC5042c interfaceC5042c5;
        int i25;
        Object c7950p7;
        InterfaceC5122Z interfaceC5122Z3;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5042c interfaceC5042c6;
        C7893J8 c7893j84;
        C3679c c3679c;
        InterfaceC5122Z interfaceC5122Z5;
        int i26;
        Activity activity;
        Boolean bool;
        int i27;
        InterfaceC5122Z interfaceC5122Z6;
        InterfaceC5122Z interfaceC5122Z7;
        boolean z20;
        boolean m8524i;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z8;
        boolean z21;
        InterfaceC5122Z interfaceC5122Z9;
        C5155q c5155q3;
        Object m8497O2;
        InterfaceC5122Z interfaceC5122Z10;
        boolean z22;
        Object m8497O3;
        Object m8497O4;
        InterfaceC5122Z interfaceC5122Z11;
        boolean m8522h;
        Object m8497O5;
        boolean m8520g;
        Object m8497O6;
        boolean m8520g2;
        Object m8497O7;
        C7893J8 c7893j85;
        boolean m8520g3;
        Object m8497O8;
        boolean z23;
        InterfaceC7738q m10176b;
        boolean m8520g4;
        Object m8497O9;
        C7735n c7735n;
        StreamItem streamItem;
        boolean z24;
        C7893J8 c7893j86;
        String str5;
        final C7893J8 c7893j87;
        final boolean z25;
        final InterfaceC5044e interfaceC5044e5;
        final InterfaceC5042c interfaceC5042c7;
        final Long l11;
        final boolean z26;
        C7851F6 c7851f6;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(str, "provider");
        AbstractC5444k.m9028h(str3, "episode");
        AbstractC5444k.m9028h(interfaceC5040a, "onBack");
        AbstractC5444k.m9028h(interfaceC5040a2, "onOpenAnime");
        c5155q4.m8509a0(-32063684);
        int i28 = (c5155q4.m8516e(i8) ? 4 : 2) | i9;
        if ((i9 & 48) == 0) {
            i28 |= c5155q4.m8520g(str) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i28 |= c5155q4.m8520g(str2) ? 256 : 128;
        }
        int i29 = i28 | (c5155q4.m8520g(str3) ? 2048 : 1024);
        int i30 = i11 & 16;
        if (i30 != 0) {
            i12 = i29 | 24576;
        } else {
            i12 = i29 | (c5155q4.m8522h(z8) ? 16384 : 8192);
        }
        int i31 = i11 & 32;
        if (i31 != 0) {
            i13 = i12 | 196608;
            z12 = z9;
        } else {
            z12 = z9;
            i13 = i12 | (c5155q4.m8522h(z12) ? 131072 : 65536);
        }
        int i32 = i11 & 64;
        if (i32 != 0) {
            i14 = i13 | 1572864;
            interfaceC5042c2 = interfaceC5042c;
        } else {
            interfaceC5042c2 = interfaceC5042c;
            i14 = i13 | (c5155q4.m8524i(interfaceC5042c2) ? 1048576 : 524288);
        }
        int i33 = i14 | (c5155q4.m8524i(interfaceC5040a) ? 8388608 : 4194304) | (c5155q4.m8524i(interfaceC5040a2) ? 67108864 : 33554432);
        int i34 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i34 != 0) {
            i15 = i33 | 805306368;
            z13 = z10;
        } else {
            z13 = z10;
            i15 = i33 | (c5155q4.m8522h(z13) ? 536870912 : 268435456);
        }
        if ((i10 & 6) == 0) {
            i16 = i10 | (c5155q4.m8522h(z11) ? 4 : 2);
        } else {
            i16 = i10;
        }
        if ((i11 & 2048) != 0) {
            i16 |= 48;
        } else if ((i10 & 48) == 0) {
            i16 |= c5155q4.m8522h(false) ? 32 : 16;
        }
        int i35 = i16;
        int i36 = i11 & 4096;
        if (i36 != 0) {
            i17 = i35 | 384;
        } else {
            i17 = i35 | (c5155q4.m8524i(interfaceC5044e) ? 256 : 128);
        }
        int i37 = 8192;
        int i38 = i11 & 8192;
        if (i38 != 0) {
            i18 = i17 | 3072;
        } else {
            i18 = i17 | (c5155q4.m8520g(l8) ? 2048 : 1024);
            i37 = 8192;
        }
        int i39 = i18 | i37;
        if ((306783379 & i15) == 306783378 && (i39 & 9363) == 9362 && c5155q4.m8487E()) {
            c5155q4.m8500S();
            z26 = z8;
            l11 = l8;
            c7893j87 = c7893j8;
            c5155q3 = c5155q4;
            z25 = z13;
            interfaceC5042c7 = interfaceC5042c2;
            interfaceC5044e5 = interfaceC5044e;
        } else {
            c5155q4.m8502U();
            int i40 = i9 & 1;
            Object obj2 = C5145l.f20694a;
            if (i40 == 0 || c5155q4.m8485C()) {
                z14 = i30 != 0 ? false : z8;
                boolean z27 = i31 != 0 ? false : z12;
                if (i32 != 0) {
                    c5155q4.m8506Y(1849434622);
                    Object m8497O10 = c5155q4.m8497O();
                    if (m8497O10 == obj2) {
                        m8497O10 = new C8077d6(3);
                        c5155q4.m8525i0(m8497O10);
                    }
                    c5155q4.m8539t();
                    interfaceC5042c3 = (InterfaceC5042c) m8497O10;
                } else {
                    interfaceC5042c3 = interfaceC5042c;
                }
                boolean z28 = i34 != 0 ? false : z13;
                if (i36 != 0) {
                    c5155q4.m8506Y(1849434622);
                    Object m8497O11 = c5155q4.m8497O();
                    if (m8497O11 == obj2) {
                        m8497O11 = new C6976W(10);
                        c5155q4.m8525i0(m8497O11);
                    }
                    c5155q4.m8539t();
                    interfaceC5044e2 = (InterfaceC5044e) m8497O11;
                } else {
                    interfaceC5044e2 = interfaceC5044e;
                }
                Long l12 = i38 != 0 ? null : l8;
                c5155q4.m8507Z(1729797275);
                InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
                if (m5542a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                i19 = i15;
                c6 = 0;
                AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C7893J8.class), m5542a, null, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
                c5155q4 = c5155q;
                c5155q4.m8540u();
                c7893j82 = (C7893J8) m7883a0;
                i20 = i39 & (-57345);
                l9 = l12;
                z15 = z27;
                z16 = z28;
            } else {
                c5155q4.m8500S();
                z14 = z8;
                interfaceC5042c3 = interfaceC5042c;
                interfaceC5044e2 = interfaceC5044e;
                l9 = l8;
                i19 = i15;
                z16 = z13;
                z15 = z12;
                c6 = 0;
                c7893j82 = c7893j8;
                i20 = i39 & (-57345);
            }
            c5155q4.m8537r();
            c5155q4.m8506Y(-1224400529);
            int i41 = i19 & 14;
            int i42 = i19 & 112;
            int i43 = i19 & 896;
            boolean z29 = z14;
            int i44 = i19 & 7168;
            int i45 = i19 & 57344;
            boolean z30 = (i41 == 4) | (i42 == 32) | (i43 == 256) | (i44 == 2048) | (i45 == 16384);
            Object m8497O12 = c5155q4.m8497O();
            if (z30 || m8497O12 == obj2) {
                m8497O12 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q4.m8525i0(m8497O12);
            }
            InterfaceC5122Z interfaceC5122Z12 = (InterfaceC5122Z) m8497O12;
            c5155q4.m8539t();
            boolean z31 = z16;
            EnumC9062H4 enumC9062H42 = (EnumC9062H4) c5155q4.m8530l(AbstractC9300h2.f39203a);
            Context context2 = (Context) c5155q4.m8530l(AndroidCompositionLocals_androidKt.m10279c());
            Long l13 = l9;
            int i46 = i19;
            Object[] objArr2 = new Object[6];
            objArr2[c6] = Integer.valueOf(i8);
            objArr2[1] = str;
            objArr2[2] = str2;
            objArr2[3] = str3;
            objArr2[4] = l13;
            objArr2[5] = enumC9062H42;
            c5155q4.m8506Y(-1224400529);
            boolean m8516e = (i43 == 256) | (i45 == 16384) | c5155q4.m8516e(enumC9062H42 == null ? -1 : enumC9062H42.ordinal()) | c5155q4.m8520g(interfaceC5122Z12) | (i41 == 4) | (i42 == 32) | (i44 == 2048) | c5155q4.m8524i(c7893j82) | c5155q4.m8524i(context2) | ((i46 & 1879048192) == 536870912) | ((i20 & 7168) == 2048);
            Object m8497O13 = c5155q4.m8497O();
            if (m8516e || m8497O13 == obj2) {
                l10 = l13;
                i21 = i20;
                i22 = i41;
                context = context2;
                i23 = i42;
                z17 = z15;
                str4 = "/";
                objArr = objArr2;
                interfaceC5042c4 = interfaceC5042c3;
                interfaceC5044e3 = interfaceC5044e2;
                i24 = i46;
                obj = obj2;
                c5155q2 = c5155q4;
                C7922M7 c7922m7 = new C7922M7(enumC9062H42, z29, i8, str, str2, str3, c7893j82, context, z31, l10, interfaceC5122Z12, null);
                c7893j83 = c7893j82;
                interfaceC5122Z = interfaceC5122Z12;
                z18 = z29;
                z19 = z31;
                enumC9062H4 = enumC9062H42;
                c5155q2.m8525i0(c7922m7);
                m8497O13 = c7922m7;
            } else {
                z19 = z31;
                z18 = z29;
                l10 = l13;
                i21 = i20;
                c7893j83 = c7893j82;
                i22 = i41;
                context = context2;
                i23 = i42;
                z17 = z15;
                str4 = "/";
                objArr = objArr2;
                interfaceC5042c4 = interfaceC5042c3;
                interfaceC5044e3 = interfaceC5044e2;
                enumC9062H4 = enumC9062H42;
                i24 = i46;
                obj = obj2;
                interfaceC5122Z = interfaceC5122Z12;
                c5155q2 = c5155q4;
            }
            c5155q2.m8539t();
            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O13, c5155q2);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c7893j83.f32589d, c5155q2);
            C0812O c0812o = C0812O.f2913a;
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C0812O.f2924l, c5155q2);
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C2880c2.f10264j, c5155q2);
            C3679c c3679c2 = (C3679c) c5155q2.m8530l(AbstractC3682f.m6851d());
            c5155q2.m8506Y(1849434622);
            Object m8497O14 = c5155q2.m8497O();
            if (m8497O14 == obj) {
                m8497O14 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O14);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O14;
            c5155q2.m8539t();
            boolean m6847i = c3679c2.m6847i();
            c5155q2.m8506Y(-1224400529);
            int i47 = i22;
            int i48 = i21 & 112;
            boolean m8522h2 = c5155q2.m8522h(m6847i) | (i47 == 4) | ((i21 & 14) == 4) | (i48 == 32);
            Object m8497O15 = c5155q2.m8497O();
            if (m8522h2 || m8497O15 == obj) {
                m8497O15 = AbstractC5157r.m8564S(Boolean.valueOf(c3679c2.m6847i() || z11), C5112U.f20651r);
                c5155q2.m8525i0(m8497O15);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O15;
            c5155q2.m8539t();
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(Boolean.valueOf(m13665s(interfaceC5122Z14)), c5155q2);
            EnumC9062H4 enumC9062H43 = enumC9062H4;
            InterfaceC5044e interfaceC5044e6 = interfaceC5044e3;
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5044e6, c5155q2);
            c5155q2.m8506Y(-1746271574);
            boolean m8524i2 = c5155q2.m8524i(c7893j83) | c5155q2.m8520g(m8571Z2) | c5155q2.m8520g(m8571Z);
            Object m8497O16 = c5155q2.m8497O();
            if (m8524i2 || m8497O16 == obj) {
                interfaceC5044e4 = interfaceC5044e6;
                m8497O16 = new C7932N7(c7893j83, m8571Z2, m8571Z, null);
                c5155q2.m8525i0(m8497O16);
            } else {
                interfaceC5044e4 = interfaceC5044e6;
            }
            c5155q2.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O16, c5155q2, c7893j83);
            c5155q2.m8506Y(5004770);
            boolean m8520g5 = c5155q2.m8520g(context);
            Object m8497O17 = c5155q2.m8497O();
            if (m8520g5 || m8497O17 == obj) {
                m8497O17 = AbstractC3487a.m6308M(context);
                c5155q2.m8525i0(m8497O17);
            }
            Activity activity2 = (Activity) m8497O17;
            Object m413y = AbstractC0165m.m413y(1849434622, c5155q2);
            if (m413y == obj) {
                m413y = AbstractC5157r.m8564S(Boolean.TRUE, C5112U.f20651r);
                c5155q2.m8525i0(m413y);
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m413y;
            c5155q2.m8539t();
            InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(interfaceC5040a, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O18 = c5155q2.m8497O();
            if (m8497O18 == obj) {
                m8497O18 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q2.m8525i0(m8497O18);
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m8497O18;
            c5155q2.m8539t();
            InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z((InterfaceC5040a) interfaceC5122Z16.getValue(), c5155q2);
            boolean z32 = ((InterfaceC3532w) m8606z.getValue()) instanceof C3531v;
            Boolean valueOf = Boolean.valueOf(z32);
            Long l14 = l10;
            c5155q2.m8506Y(-1633490746);
            boolean z33 = z18;
            boolean m8522h3 = ((i24 & 3670016) == 1048576) | c5155q2.m8522h(z32);
            Object m8497O19 = c5155q2.m8497O();
            if (m8522h3 || m8497O19 == obj) {
                interfaceC5122Z2 = m8606z2;
                interfaceC5042c5 = interfaceC5042c4;
                i25 = 6;
                m8497O19 = new C2673x1(interfaceC5042c5, z32, i25);
                c5155q2.m8525i0(m8497O19);
            } else {
                interfaceC5122Z2 = m8606z2;
                interfaceC5042c5 = interfaceC5042c4;
                i25 = 6;
            }
            c5155q2.m8539t();
            AbstractC5157r.m8576c(valueOf, (InterfaceC5042c) m8497O19, c5155q2);
            c5155q2.m8506Y(1849434622);
            Object m8497O20 = c5155q2.m8497O();
            if (m8497O20 == obj) {
                m8497O20 = new C7854G((Object) c7893j83, m8571Z4, m8571Z3, i25);
                c5155q2.m8525i0(m8497O20);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O20;
            c5155q2.m8539t();
            Boolean valueOf2 = Boolean.valueOf(m13664r(interfaceC5122Z13));
            c5155q2.m8506Y(5004770);
            Object m8497O21 = c5155q2.m8497O();
            if (m8497O21 == obj) {
                m8497O21 = new C7941O7(interfaceC5122Z13, null);
                c5155q2.m8525i0(m8497O21);
            }
            c5155q2.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O21, c5155q2, valueOf2);
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
            Boolean valueOf3 = Boolean.valueOf(m13664r(interfaceC5122Z13));
            c5155q2.m8506Y(-1224400529);
            boolean m8520g6 = c5155q2.m8520g(m8606z) | (i47 == 4) | (i23 == 32) | c5155q2.m8520g(interfaceC5122Z14);
            Object m8497O22 = c5155q2.m8497O();
            if (m8520g6 || m8497O22 == obj) {
                interfaceC5122Z3 = m8571Z4;
                interfaceC5122Z4 = interfaceC5122Z;
                interfaceC5042c6 = interfaceC5042c5;
                c7893j84 = c7893j83;
                c3679c = c3679c2;
                interfaceC5122Z5 = interfaceC5122Z16;
                i26 = i48;
                activity = activity2;
                bool = valueOf3;
                c7950p7 = new C7950P7(i8, str, m8606z, interfaceC5122Z13, interfaceC5122Z14, null);
                i27 = i8;
                interfaceC5122Z6 = m8606z;
                interfaceC5122Z7 = interfaceC5122Z14;
                c5155q2.m8525i0(c7950p7);
            } else {
                interfaceC5122Z3 = m8571Z4;
                interfaceC5122Z6 = m8606z;
                interfaceC5122Z7 = interfaceC5122Z14;
                interfaceC5122Z4 = interfaceC5122Z;
                interfaceC5042c6 = interfaceC5042c5;
                c7893j84 = c7893j83;
                c3679c = c3679c2;
                interfaceC5122Z5 = interfaceC5122Z16;
                i26 = i48;
                activity = activity2;
                bool = valueOf3;
                c7950p7 = m8497O22;
                i27 = i8;
            }
            c5155q2.m8539t();
            AbstractC5157r.m8586h(interfaceC3532w, bool, (InterfaceC5044e) c7950p7, c5155q2);
            C0900B c0900b = C0900B.f3255a;
            c5155q2.m8506Y(-1633490746);
            boolean m8520g7 = c5155q2.m8520g(c3679c) | c5155q2.m8524i(context);
            Object m8497O23 = c5155q2.m8497O();
            if (m8520g7 || m8497O23 == obj) {
                m8497O23 = new C7959Q7(null, c3679c, context);
                c5155q2.m8525i0(m8497O23);
            }
            c5155q2.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O23, c5155q2, c0900b);
            if (activity != null && AbstractC6577C.m11695H(activity)) {
                z20 = true;
                Boolean valueOf4 = Boolean.valueOf(m13665s(interfaceC5122Z7));
                Boolean valueOf5 = Boolean.valueOf(c3679c.m6847i());
                Boolean valueOf6 = Boolean.valueOf(z20);
                c5155q2.m8506Y(-1224400529);
                m8524i = c5155q2.m8524i(activity) | c5155q2.m8520g(c3679c) | c5155q2.m8522h(z20) | c5155q2.m8520g(interfaceC5122Z7);
                m8497O = c5155q2.m8497O();
                if (!m8524i || m8497O == obj) {
                    m8497O = new C4134b0(activity, c3679c, z20, interfaceC5122Z7);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8539t();
                AbstractC5157r.m8580e(valueOf4, valueOf5, valueOf6, (InterfaceC5042c) m8497O, c5155q2);
                if (m13665s(interfaceC5122Z7) || z20) {
                    interfaceC5122Z8 = interfaceC5122Z7;
                    z21 = false;
                } else {
                    interfaceC5122Z8 = interfaceC5122Z7;
                    z21 = true;
                }
                interfaceC5122Z9 = interfaceC5122Z8;
                c5155q3 = c5155q2;
                AbstractC6456k.m11124f(activity, z21, ((Boolean) interfaceC5122Z15.getValue()).booleanValue(), c3679c.m6847i(), c5155q3, 0);
                InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10205Z, c5155q3);
                c5155q3.m8506Y(1849434622);
                m8497O2 = c5155q3.m8497O();
                if (m8497O2 == obj) {
                    m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q3.m8525i0(m8497O2);
                }
                interfaceC5122Z10 = (InterfaceC5122Z) m8497O2;
                c5155q3.m8539t();
                z22 = enumC9062H43 != null && c3679c.m6847i() && ((Boolean) m8606z4.getValue()).booleanValue() && (((InterfaceC3532w) interfaceC5122Z6.getValue()) instanceof C3531v) && !m13664r(interfaceC5122Z13) && !z17;
                Boolean bool2 = (Boolean) interfaceC5122Z10.getValue();
                bool2.getClass();
                c5155q3.m8506Y(5004770);
                m8497O3 = c5155q3.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = new C7882I7(interfaceC5122Z10, null);
                    c5155q3.m8525i0(m8497O3);
                }
                c5155q3.m8539t();
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q3, bool2);
                Boolean bool3 = (Boolean) interfaceC5122Z15.getValue();
                bool3.getClass();
                c5155q3.m8506Y(-1633490746);
                m8497O4 = c5155q3.m8497O();
                if (m8497O4 != obj) {
                    interfaceC5122Z11 = interfaceC5122Z15;
                    m8497O4 = new C7892J7(interfaceC5122Z11, interfaceC5122Z10, null);
                    c5155q3.m8525i0(m8497O4);
                } else {
                    interfaceC5122Z11 = interfaceC5122Z15;
                }
                c5155q3.m8539t();
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q3, bool3);
                c5155q3.m8506Y(-1746271574);
                m8522h = c5155q3.m8522h(z22);
                m8497O5 = c5155q3.m8497O();
                if (!m8522h || m8497O5 == obj) {
                    m8497O5 = new C3882f(z22, interfaceC5040a3, interfaceC5122Z10, 2);
                    c5155q3.m8525i0(m8497O5);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O5;
                c5155q3.m8539t();
                boolean m13665s = m13665s(interfaceC5122Z9);
                c5155q3.m8506Y(-1224400529);
                m8520g = c5155q3.m8520g(c3679c) | c5155q3.m8520g(interfaceC5040a4) | (i26 != 32) | c5155q3.m8520g(interfaceC5122Z9);
                m8497O6 = c5155q3.m8497O();
                if (!m8520g || m8497O6 == obj) {
                    m8497O6 = new C7854G(c3679c, interfaceC5040a4, interfaceC5040a3, interfaceC5122Z9);
                    c5155q3.m8525i0(m8497O6);
                }
                c5155q3.m8539t();
                AbstractC3489c.m6447a(m13665s, (InterfaceC5040a) m8497O6, c5155q3, 0, 0);
                boolean z34 = !m13665s(interfaceC5122Z9);
                c5155q3.m8506Y(-1746271574);
                m8520g2 = c5155q3.m8520g(c3679c) | c5155q3.m8520g(interfaceC5040a4);
                m8497O7 = c5155q3.m8497O();
                if (!m8520g2 || m8497O7 == obj) {
                    m8497O7 = new C6978Y(c3679c, interfaceC5040a4, interfaceC5040a3);
                    c5155q3.m8525i0(m8497O7);
                }
                c5155q3.m8539t();
                AbstractC3489c.m6447a(z34, (InterfaceC5040a) m8497O7, c5155q3, 0, 0);
                c5155q3.m8506Y(-1633490746);
                InterfaceC5122Z interfaceC5122Z17 = interfaceC5122Z3;
                c7893j85 = c7893j84;
                m8520g3 = c5155q3.m8520g(interfaceC5122Z17) | c5155q3.m8524i(c7893j85);
                m8497O8 = c5155q3.m8497O();
                if (!m8520g3 || m8497O8 == obj) {
                    m8497O8 = new C6554s(c7893j85, 15, interfaceC5122Z17);
                    c5155q3.m8525i0(m8497O8);
                }
                c5155q3.m8539t();
                AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O8, c5155q3);
                InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z6.getValue();
                C3531v c3531v = !(interfaceC3532w2 instanceof C3531v) ? (C3531v) interfaceC3532w2 : null;
                z23 = c3531v == null && (c7851f6 = (C7851F6) c3531v.m6510a()) != null && c7851f6.f32287y;
                C7735n c7735n2 = C7735n.f31624m;
                InterfaceC7738q m10213d = AbstractC6079e.m10213d(c7735n2);
                int i49 = C10548x.f44722j;
                m10176b = AbstractC6065a.m10176b(m10213d, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
                c5155q3.m8506Y(-1224400529);
                m8520g4 = c5155q3.m8520g(c3679c) | c5155q3.m8522h(z23) | c5155q3.m8524i(context) | c5155q3.m8524i(c7893j85);
                m8497O9 = c5155q3.m8497O();
                if (!m8520g4 || m8497O9 == obj) {
                    m8497O9 = new C7902K7(c3679c, z23, context, c7893j85);
                    c5155q3.m8525i0(m8497O9);
                }
                c5155q3.m8539t();
                InterfaceC7738q m10269b = AbstractC6097a.m10269b(m10176b, (InterfaceC5042c) m8497O9);
                C7730i c7730i = C7723b.f31599m;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
                int m8555J = AbstractC5157r.m8555J(c5155q3);
                InterfaceC5142j0 m8483A = c5155q3.m8483A();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10269b);
                InterfaceC1392l.f4899d.getClass();
                Context context3 = context;
                C1388j m3068a = C1390k.m3068a();
                if (AbstractC0165m.m385H(c5155q3.m8545z())) {
                    AbstractC5157r.m8558M();
                    throw null;
                }
                c5155q3.m8513c0();
                if (c5155q3.m8486D()) {
                    c5155q3.m8532m(m3068a);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q3, m587e);
                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q3, m8483A);
                C1386i m3069b = C1390k.m3069b();
                if (c5155q3.m8486D() || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(m8555J))) {
                    AbstractC10303E.m16437A(m8555J, c5155q3, m8555J, m3069b);
                }
                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q3, m13360c);
                C6076b c6076b = C6076b.f24403a;
                c5155q3.m8506Y(-1790989613);
                c5155q3.m8506Y(-1581802476);
                if (enumC9062H43 == null && m13664r(interfaceC5122Z13)) {
                    String m16467u = AbstractC10303E.m16467u(i27, "https://www.miruro.to/info/");
                    InterfaceC7738q m10213d2 = AbstractC6079e.m10213d(c7735n2);
                    c5155q3.m8506Y(5004770);
                    boolean m8520g8 = c5155q3.m8520g(interfaceC5122Z9);
                    Object m8497O24 = c5155q3.m8497O();
                    if (m8520g8 || m8497O24 == obj) {
                        m8497O24 = new C8083e2(28, interfaceC5122Z9);
                        c5155q3.m8525i0(m8497O24);
                    }
                    InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O24;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(5004770);
                    boolean m8524i3 = c5155q3.m8524i(c7893j85);
                    Object m8497O25 = c5155q3.m8497O();
                    if (m8524i3 || m8497O25 == obj) {
                        m8497O25 = new C2689y3(c7893j85);
                        c5155q3.m8525i0(m8497O25);
                    }
                    c5155q3.m8539t();
                    InterfaceC5045f interfaceC5045f = (InterfaceC5045f) ((AbstractC5442i) m8497O25);
                    c5155q3.m8506Y(5004770);
                    Object m8497O26 = c5155q3.m8497O();
                    if (m8497O26 == obj) {
                        m8497O26 = new C8083e2(26, interfaceC5122Z5);
                        c5155q3.m8525i0(m8497O26);
                    }
                    InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) m8497O26;
                    Object m413y2 = AbstractC0165m.m413y(5004770, c5155q3);
                    if (m413y2 == obj) {
                        m413y2 = new C8083e2(27, interfaceC5122Z11);
                        c5155q3.m8525i0(m413y2);
                    }
                    c5155q3.m8539t();
                    AbstractC7979T1.m13622b(m16467u, "https://www.miruro.to/", m10213d2, null, 0L, null, null, null, null, false, null, null, null, false, false, false, false, null, interfaceC5042c8, interfaceC5045f, null, interfaceC5042c9, (InterfaceC5042c) m413y2, null, null, 0, null, null, null, null, null, null, null, null, null, c5155q3, 432, 432, 0, 2140405752, 15);
                    m13648b(interfaceC5040a3, c6076b.mo590a(c7735n2, c7730i), c5155q3, 6);
                    c5155q3.m8539t();
                    c5155q3.m8539t();
                } else {
                    InterfaceC5122Z interfaceC5122Z18 = interfaceC5122Z5;
                    c5155q3.m8539t();
                    c5155q3.m8506Y(-1581777056);
                    if (((Boolean) interfaceC5122Z4.getValue()) == null) {
                        AbstractC3488b.m6396g(0, 3, c5155q3, null, null);
                        m13648b(interfaceC5040a3, c6076b.mo590a(c7735n2, c7730i), c5155q3, 6);
                        c5155q3.m8539t();
                        c5155q3.m8539t();
                    } else {
                        c5155q3.m8539t();
                        InterfaceC3532w interfaceC3532w3 = (InterfaceC3532w) interfaceC5122Z6.getValue();
                        if (interfaceC3532w3 instanceof C3530u) {
                            Object m506g = AbstractC0203L.m506g(-1790185319, 1849434622, c5155q3);
                            if (m506g == obj) {
                                m506g = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                                c5155q3.m8525i0(m506g);
                            }
                            InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m506g;
                            Object m413y3 = AbstractC0165m.m413y(5004770, c5155q3);
                            if (m413y3 == obj) {
                                m413y3 = new C7912L7(interfaceC5122Z19, null);
                                c5155q3.m8525i0(m413y3);
                            }
                            c5155q3.m8539t();
                            AbstractC5157r.m8584g((InterfaceC5044e) m413y3, c5155q3, c0900b);
                            InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(c7893j85.f32593f, c5155q3);
                            if (enumC9062H43 != null) {
                                if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
                                    str5 = "Connecting to Frog-Source…";
                                    AbstractC3488b.m6396g(0, 1, c5155q3, null, str5);
                                    m13648b(interfaceC5040a3, c6076b.mo590a(c7735n2, c7730i), c5155q3, 6);
                                    c5155q3.m8539t();
                                }
                                str5 = null;
                                AbstractC3488b.m6396g(0, 1, c5155q3, null, str5);
                                m13648b(interfaceC5040a3, c6076b.mo590a(c7735n2, c7730i), c5155q3, 6);
                                c5155q3.m8539t();
                            } else {
                                String str6 = (String) m8606z5.getValue();
                                if (str6 == null) {
                                    if (((Boolean) interfaceC5122Z19.getValue()).booleanValue()) {
                                        str5 = "Finding a source for this episode.\nThe first playable server starts now; more options are checked after playback begins.";
                                    }
                                    str5 = null;
                                } else {
                                    str5 = str6;
                                }
                                AbstractC3488b.m6396g(0, 1, c5155q3, null, str5);
                                m13648b(interfaceC5040a3, c6076b.mo590a(c7735n2, c7730i), c5155q3, 6);
                                c5155q3.m8539t();
                            }
                            c5155q3.m8539t();
                            c5155q3.m8538s();
                            c7893j87 = c7893j86;
                            z25 = z19;
                            interfaceC5044e5 = interfaceC5044e4;
                            interfaceC5042c7 = interfaceC5042c6;
                            l11 = l14;
                            z26 = z33;
                        } else if (interfaceC3532w3 instanceof C3529t) {
                            c5155q3.m8506Y(-1581733413);
                            InterfaceC7738q m10213d3 = AbstractC6079e.m10213d(c7735n2);
                            C0222c c0222c = AbstractC0240l.f808c;
                            C7728g c7728g = C7723b.f31611y;
                            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q3, 0);
                            int m8555J2 = AbstractC5157r.m8555J(c5155q3);
                            InterfaceC5142j0 m8483A2 = c5155q3.m8483A();
                            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10213d3);
                            C1388j m3068a2 = C1390k.m3068a();
                            if (!AbstractC0165m.m385H(c5155q3.m8545z())) {
                                AbstractC5157r.m8558M();
                                throw null;
                            }
                            c5155q3.m8513c0();
                            if (c5155q3.m8486D()) {
                                c5155q3.m8532m(m3068a2);
                            } else {
                                c5155q3.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q3, m591a);
                            AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q3, m8483A2);
                            C1386i m3069b2 = C1390k.m3069b();
                            if (c5155q3.m8486D() || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(m8555J2))) {
                                AbstractC10303E.m16437A(m8555J2, c5155q3, m8555J2, m3069b2);
                            }
                            AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q3, m13360c2);
                            C3172c c3172c = ((C3529t) interfaceC3532w3).f12818a;
                            c5155q3.m8506Y(5004770);
                            boolean m8524i4 = c5155q3.m8524i(c7893j85);
                            Object m8497O27 = c5155q3.m8497O();
                            if (m8524i4 || m8497O27 == obj) {
                                m8497O27 = new C7290q(c7893j85);
                                c5155q3.m8525i0(m8497O27);
                            }
                            c5155q3.m8539t();
                            AbstractC3488b.m6394f(c3172c, (InterfaceC5040a) ((AbstractC5442i) m8497O27), AbstractC0165m.m388K(c7735n2), c5155q, 0, 0);
                            c5155q3 = c5155q;
                            c5155q3.m8506Y(336294787);
                            if (enumC9062H43 == null) {
                                C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                                C4228D m6860b = m6858c.m6860b(AbstractC4233E.m7393h(c5155q3));
                                InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6075a.m10201l(new HorizontalAlignElement(C7723b.f31612z), 0.0f, 0.0f, 0.0f, 24, 7), m6858c, AbstractC1523g.m3266b(20), 0.0f, c5155q3, 0, 4);
                                c5155q3.m8506Y(5004770);
                                Object m8497O28 = c5155q3.m8497O();
                                if (m8497O28 == obj) {
                                    m8497O28 = new C7829D4(5, interfaceC5122Z13);
                                    c5155q3.m8525i0(m8497O28);
                                }
                                c5155q3.m8539t();
                                AbstractC4362g2.m7470e((InterfaceC5040a) m8497O28, m6856a, false, null, m6860b, null, AbstractC8280y.f35706a, c5155q, 805306374, 492);
                                c5155q3 = c5155q;
                            }
                            c5155q3.m8539t();
                            m13648b(interfaceC5040a3, new HorizontalAlignElement(c7728g), c5155q3, 6);
                            c5155q3.m8538s();
                            c5155q3.m8539t();
                        } else {
                            if (!(interfaceC3532w3 instanceof C3531v)) {
                                c5155q3.m8506Y(-1581763884);
                                c5155q3.m8539t();
                                throw new C0907f();
                            }
                            c5155q3.m8506Y(-1788144403);
                            C7851F6 c7851f62 = (C7851F6) ((C3531v) interfaceC3532w3).m6510a();
                            StreamItem streamItem2 = c7851f62.f32271i;
                            if (streamItem2 == null || streamItem2.isEmbed()) {
                                c7735n = c7735n2;
                                streamItem = null;
                            } else {
                                c7735n = c7735n2;
                                streamItem = streamItem2;
                            }
                            c5155q3.m8506Y(-1581702806);
                            if (((Boolean) m8606z3.getValue()).booleanValue() && AbstractC5444k.m9023c((Boolean) interfaceC5122Z4.getValue(), Boolean.TRUE) && streamItem != null) {
                                int m13458c = c7851f62.m13458c();
                                double number = c7851f62.m13462g().getNumber();
                                String url = streamItem.getUrl();
                                StringBuilder sb = new StringBuilder();
                                sb.append(m13458c);
                                String str7 = str4;
                                sb.append(str7);
                                sb.append(number);
                                sb.append(str7);
                                sb.append(url);
                                String sb2 = sb.toString();
                                C3440r1 m13512M = c7893j85.m13512M(c7851f62, 0L);
                                c5155q3.m8506Y(-1633490746);
                                InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z4;
                                boolean m8520g9 = c5155q3.m8520g(interfaceC5122Z20) | c5155q3.m8524i(c7893j85);
                                Object m8497O29 = c5155q3.m8497O();
                                if (m8520g9 || m8497O29 == obj) {
                                    m8497O29 = new C6971Q(c7893j85, 21, interfaceC5122Z20);
                                    c5155q3.m8525i0(m8497O29);
                                }
                                c5155q3.m8539t();
                                m13647a(c7851f62, streamItem, sb2, m13512M, interfaceC5040a3, (InterfaceC5040a) m8497O29, c5155q3, (StreamItem.$stable << 3) | 24576);
                                c5155q3 = c5155q3;
                                c5155q3.m8539t();
                                c5155q3.m8539t();
                                c5155q3.m8539t();
                            } else {
                                InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z4;
                                c5155q3.m8539t();
                                List list = (List) interfaceC5122Z2.getValue();
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        if (((C0854p0) it.next()).f3045a == c7851f62.m13458c()) {
                                            z24 = true;
                                            break;
                                        }
                                    }
                                }
                                z24 = false;
                                C5150n0 mo8381a = AbstractC8174n3.f34871a.mo8381a(Boolean.valueOf(z17));
                                InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z11;
                                boolean z35 = z17;
                                C8196p5 c8196p5 = new C8196p5(z35, c7893j85, c7851f62, z24, (C3531v) interfaceC3532w3, interfaceC5040a3, interfaceC5040a2, interfaceC5122Z21, c3679c, interfaceC5122Z9, context3, interfaceC5122Z22, interfaceC5122Z13, interfaceC5122Z18);
                                z12 = z35;
                                c7893j86 = c7893j85;
                                AbstractC5157r.m8572a(mo8381a, AbstractC6929b.m12224b(-718396554, c8196p5, c5155q3), c5155q3, 56);
                                if (((Boolean) interfaceC5122Z10.getValue()).booleanValue()) {
                                    int i50 = C10548x.f44722j;
                                    AbstractC4237E3.m7395b("Press Back again to exit", AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6075a.m10201l(c6076b.mo590a(c7735n, C7723b.f31606t), 0.0f, 0.0f, 0.0f, 48, 7), C10548x.m17061c(0.75f, AbstractC10513V.m16909s()), AbstractC1523g.m3265a()), 24, 12), AbstractC10513V.m16911u(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q3.m8530l(AbstractC4277M3.f16205a)).f16149j, c5155q3, 390, 0, 65528);
                                }
                                c5155q3.m8539t();
                                c5155q3.m8539t();
                                c5155q3.m8538s();
                                c7893j87 = c7893j86;
                                z25 = z19;
                                interfaceC5044e5 = interfaceC5044e4;
                                interfaceC5042c7 = interfaceC5042c6;
                                l11 = l14;
                                z26 = z33;
                            }
                        }
                        z12 = z17;
                        c7893j86 = c7893j85;
                        c5155q3.m8539t();
                        c5155q3.m8538s();
                        c7893j87 = c7893j86;
                        z25 = z19;
                        interfaceC5044e5 = interfaceC5044e4;
                        interfaceC5042c7 = interfaceC5042c6;
                        l11 = l14;
                        z26 = z33;
                    }
                }
                z12 = z17;
                c7893j86 = c7893j85;
                c5155q3.m8538s();
                c7893j87 = c7893j86;
                z25 = z19;
                interfaceC5044e5 = interfaceC5044e4;
                interfaceC5042c7 = interfaceC5042c6;
                l11 = l14;
                z26 = z33;
            }
            z20 = false;
            Boolean valueOf42 = Boolean.valueOf(m13665s(interfaceC5122Z7));
            Boolean valueOf52 = Boolean.valueOf(c3679c.m6847i());
            Boolean valueOf62 = Boolean.valueOf(z20);
            c5155q2.m8506Y(-1224400529);
            m8524i = c5155q2.m8524i(activity) | c5155q2.m8520g(c3679c) | c5155q2.m8522h(z20) | c5155q2.m8520g(interfaceC5122Z7);
            m8497O = c5155q2.m8497O();
            if (!m8524i) {
            }
            m8497O = new C4134b0(activity, c3679c, z20, interfaceC5122Z7);
            c5155q2.m8525i0(m8497O);
            c5155q2.m8539t();
            AbstractC5157r.m8580e(valueOf42, valueOf52, valueOf62, (InterfaceC5042c) m8497O, c5155q2);
            if (m13665s(interfaceC5122Z7)) {
            }
            interfaceC5122Z8 = interfaceC5122Z7;
            z21 = false;
            interfaceC5122Z9 = interfaceC5122Z8;
            c5155q3 = c5155q2;
            AbstractC6456k.m11124f(activity, z21, ((Boolean) interfaceC5122Z15.getValue()).booleanValue(), c3679c.m6847i(), c5155q3, 0);
            InterfaceC5122Z m8606z42 = AbstractC5157r.m8606z(C2880c2.f10205Z, c5155q3);
            c5155q3.m8506Y(1849434622);
            m8497O2 = c5155q3.m8497O();
            if (m8497O2 == obj) {
            }
            interfaceC5122Z10 = (InterfaceC5122Z) m8497O2;
            c5155q3.m8539t();
            if (enumC9062H43 != null) {
            }
            Boolean bool22 = (Boolean) interfaceC5122Z10.getValue();
            bool22.getClass();
            c5155q3.m8506Y(5004770);
            m8497O3 = c5155q3.m8497O();
            if (m8497O3 == obj) {
            }
            c5155q3.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q3, bool22);
            Boolean bool32 = (Boolean) interfaceC5122Z15.getValue();
            bool32.getClass();
            c5155q3.m8506Y(-1633490746);
            m8497O4 = c5155q3.m8497O();
            if (m8497O4 != obj) {
            }
            c5155q3.m8539t();
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O4, c5155q3, bool32);
            c5155q3.m8506Y(-1746271574);
            m8522h = c5155q3.m8522h(z22);
            m8497O5 = c5155q3.m8497O();
            if (!m8522h) {
            }
            m8497O5 = new C3882f(z22, interfaceC5040a3, interfaceC5122Z10, 2);
            c5155q3.m8525i0(m8497O5);
            InterfaceC5040a interfaceC5040a42 = (InterfaceC5040a) m8497O5;
            c5155q3.m8539t();
            boolean m13665s2 = m13665s(interfaceC5122Z9);
            c5155q3.m8506Y(-1224400529);
            m8520g = c5155q3.m8520g(c3679c) | c5155q3.m8520g(interfaceC5040a42) | (i26 != 32) | c5155q3.m8520g(interfaceC5122Z9);
            m8497O6 = c5155q3.m8497O();
            if (!m8520g) {
            }
            m8497O6 = new C7854G(c3679c, interfaceC5040a42, interfaceC5040a3, interfaceC5122Z9);
            c5155q3.m8525i0(m8497O6);
            c5155q3.m8539t();
            AbstractC3489c.m6447a(m13665s2, (InterfaceC5040a) m8497O6, c5155q3, 0, 0);
            boolean z342 = !m13665s(interfaceC5122Z9);
            c5155q3.m8506Y(-1746271574);
            m8520g2 = c5155q3.m8520g(c3679c) | c5155q3.m8520g(interfaceC5040a42);
            m8497O7 = c5155q3.m8497O();
            if (!m8520g2) {
            }
            m8497O7 = new C6978Y(c3679c, interfaceC5040a42, interfaceC5040a3);
            c5155q3.m8525i0(m8497O7);
            c5155q3.m8539t();
            AbstractC3489c.m6447a(z342, (InterfaceC5040a) m8497O7, c5155q3, 0, 0);
            c5155q3.m8506Y(-1633490746);
            InterfaceC5122Z interfaceC5122Z172 = interfaceC5122Z3;
            c7893j85 = c7893j84;
            m8520g3 = c5155q3.m8520g(interfaceC5122Z172) | c5155q3.m8524i(c7893j85);
            m8497O8 = c5155q3.m8497O();
            if (!m8520g3) {
            }
            m8497O8 = new C6554s(c7893j85, 15, interfaceC5122Z172);
            c5155q3.m8525i0(m8497O8);
            c5155q3.m8539t();
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O8, c5155q3);
            InterfaceC3532w interfaceC3532w22 = (InterfaceC3532w) interfaceC5122Z6.getValue();
            if (!(interfaceC3532w22 instanceof C3531v)) {
            }
            if (c3531v == null) {
            }
            C7735n c7735n22 = C7735n.f31624m;
            InterfaceC7738q m10213d4 = AbstractC6079e.m10213d(c7735n22);
            int i492 = C10548x.f44722j;
            m10176b = AbstractC6065a.m10176b(m10213d4, AbstractC10513V.m16909s(), AbstractC10513V.f44630a);
            c5155q3.m8506Y(-1224400529);
            m8520g4 = c5155q3.m8520g(c3679c) | c5155q3.m8522h(z23) | c5155q3.m8524i(context) | c5155q3.m8524i(c7893j85);
            m8497O9 = c5155q3.m8497O();
            if (!m8520g4) {
            }
            m8497O9 = new C7902K7(c3679c, z23, context, c7893j85);
            c5155q3.m8525i0(m8497O9);
            c5155q3.m8539t();
            InterfaceC7738q m10269b2 = AbstractC6097a.m10269b(m10176b, (InterfaceC5042c) m8497O9);
            C7730i c7730i2 = C7723b.f31599m;
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i2, false);
            int m8555J3 = AbstractC5157r.m8555J(c5155q3);
            InterfaceC5142j0 m8483A3 = c5155q3.m8483A();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10269b2);
            InterfaceC1392l.f4899d.getClass();
            Context context32 = context;
            C1388j m3068a3 = C1390k.m3068a();
            if (AbstractC0165m.m385H(c5155q3.m8545z())) {
            }
        }
        final boolean z36 = z12;
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.m8481f(new InterfaceC5044e() { // from class: i5.P6
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i10);
                    String str8 = str2;
                    C7893J8 c7893j88 = c7893j87;
                    int i51 = i11;
                    AbstractC7985T7.m13663q(i8, str, str8, str3, z26, z36, interfaceC5042c7, interfaceC5040a, interfaceC5040a2, z25, z11, interfaceC5044e5, l11, c7893j88, (C5155q) obj3, m8587h0, m8587h02, i51);
                    return C0900B.f3255a;
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m13664r(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: s */
    public static final boolean m13665s(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: t */
    public static final void m13666t(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        interfaceC5122Z.setValue(Boolean.valueOf(z8));
    }

    /* renamed from: u */
    public static final EnumC7794A m13667u(long j8, long j9) {
        return j8 <= 0 ? EnumC7794A.f31925m : j8 < j9 ? EnumC7794A.f31927o : j8 <= j9 + 1048576000 ? EnumC7794A.f31926n : EnumC7794A.f31925m;
    }

    /* renamed from: v */
    public static final String m13668v(C7994U7 c7994u7, C7851F6 c7851f6, Set set, boolean z8) {
        String str;
        c7851f6.getClass();
        String str2 = c7994u7.f33519a;
        SourceVariant sourceVariant = c7994u7.f33523e;
        C0911j c0911j = new C0911j(str2, sourceVariant);
        Map map = c7851f6.f32288z;
        C7910L5 c7910l5 = (C7910L5) map.get(c0911j);
        if (c7910l5 == null) {
            c7910l5 = new C7910L5();
        }
        String str3 = AbstractC7920M5.f32873a;
        C12263z1 c12263z1 = C12263z1.f51811a;
        String m19473a = C12263z1.m19473a(str2);
        ArrayList m13547c = AbstractC7920M5.m13547c(AbstractC1147p.m2323i1(m19473a != null ? AbstractC12295c.m19518M(m19473a) : c7994u7.f33520b == Category.DUB ? c7910l5.f32786a : c7910l5.f32787b), set);
        String str4 = null;
        String str5 = z8 ? "Playing now" : null;
        int i8 = AbstractC7976S7.f33342a[sourceVariant.ordinal()];
        if (i8 == 1) {
            str = "Subtitled";
        } else if (i8 == 2) {
            str = "Subtitles in the picture";
        } else if (i8 == 3) {
            str = "Subtitles you can switch";
        } else {
            if (i8 != 4) {
                throw new C0907f();
            }
            str = "Dubbed";
        }
        String str6 = str;
        String m2306R0 = AbstractC1147p.m2306R0(m13547c, ", ", null, null, 0, null, null, 62);
        String str7 = m2306R0.length() == 0 ? null : m2306R0;
        AbstractC5444k.m9028h(str2, "provider");
        C7910L5 c7910l52 = (C7910L5) map.get(new C0911j(str2, sourceVariant));
        String str8 = (c7910l52 != null && c7910l52.f32790e && c7910l52.f32789d) ? "Has signs" : null;
        String str9 = C12263z1.f51824n.contains(str2) ? "Fast" : null;
        String str10 = AbstractC7920M5.m13546b(str2, sourceVariant, map) ? "Can download" : null;
        if (c7994u7.f33524f && !z8) {
            str4 = "Failed a moment ago";
        }
        return AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str5, str6, str7, str8, str9, str10, str4}), " · ", null, null, 0, null, null, 62);
    }

    /* renamed from: w */
    public static final String m13669w(C7994U7 c7994u7, C7851F6 c7851f6) {
        C12263z1 c12263z1 = C12263z1.f51811a;
        return AbstractC5147m.m8442m(C12263z1.m19477e(c7994u7.f33519a), AbstractC5444k.m9023c(c7994u7.f33519a, c7851f6.f32284v) ? " ★" : "");
    }
}
