package com.google.android.gms.internal.cast;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;
import android.view.LayoutInflater;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.io.File;
import java.lang.reflect.Field;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import p005A4.AbstractC0165m;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p009B0.C0281L;
import p009B0.C0283N;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p017C.InterfaceC0425y;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0861w;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1119A;
import p050F6.C1120B;
import p050F6.C1155x;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p071I1.C1670H;
import p085J7.AbstractC1965l;
import p091K4.C2673x1;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2904i2;
import p100L4.EnumC2941u;
import p102L6.EnumC2975a;
import p109M4.C3036d;
import p111M6.AbstractC3095a;
import p117N4.C3172c;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p125O4.AbstractC3452u1;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3374e0;
import p125O4.C3389h0;
import p125O4.C3395i1;
import p125O4.C3410l1;
import p125O4.C3414m0;
import p125O4.C3467y0;
import p125O4.EnumC3399j0;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p150R4.C3820Q1;
import p150R4.C3846X0;
import p150R4.C3861a3;
import p150R4.C3869c1;
import p150R4.C3870c2;
import p150R4.C3916l3;
import p150R4.C3933p0;
import p150R4.C3954t1;
import p150R4.C3979y1;
import p159S4.AbstractC4069E1;
import p159S4.C4189t1;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4358f3;
import p162T.AbstractC4362g2;
import p162T.C4224C0;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.C4564h;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p184V4.C4970d1;
import p184V4.C4980h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p228a5.C5974b;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6456k;
import p247c4.AbstractC6513v;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p273f5.C7192C1;
import p273f5.C7198E1;
import p273f5.C7206H0;
import p273f5.C7245b;
import p273f5.C7251d;
import p273f5.C7264h0;
import p273f5.C7267i0;
import p273f5.C7313x1;
import p273f5.C7316y1;
import p273f5.C7319z1;
import p282g5.AbstractC7502h;
import p282g5.AbstractC7504j;
import p282g5.C7503i;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7808B3;
import p300i5.AbstractC7951Q;
import p300i5.AbstractC8276x5;
import p300i5.C7814C;
import p300i5.C7824D;
import p300i5.C7827D2;
import p300i5.C7834E;
import p300i5.C7854G;
import p300i5.C7858G3;
import p300i5.C7914M;
import p300i5.C7924N;
import p300i5.C7942P;
import p302i7.C8382d;
import p304j$.time.LocalDate;
import p320k5.AbstractC9053G4;
import p320k5.C9071I4;
import p320k5.C9117N5;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9223Z4;
import p320k5.C9243b5;
import p320k5.C9295g7;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;
import p321k6.AbstractC9477e;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.AbstractC9891h2;
import p329l5.C10051z0;
import p329l5.C9630E5;
import p329l5.C9639F5;
import p329l5.C9648G5;
import p329l5.C9661I0;
import p329l5.C9894h5;
import p329l5.C9915k;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p399u.AbstractC11155I;
import p417w1.InterfaceC11716g;
import p422w6.AbstractC11834a;
import p422w6.C11835b;
import p432y.C11993b0;
import p432y.C11996c0;
import p442z0.AbstractC12295c;

/* renamed from: com.google.android.gms.internal.cast.D */
/* loaded from: classes3.dex */
public abstract class AbstractC6581D implements InterfaceC11716g {

    /* renamed from: a */
    public static Field f26756a;

    /* renamed from: b */
    public static boolean f26757b;

    /* renamed from: A */
    public static long m11773A(long j8, long j9, long j10, int i8) {
        String str = AbstractC5617G.f22445a;
        return j8 + AbstractC5617G.m9293f0(j9 - j10, 1000000L, i8, RoundingMode.DOWN);
    }

    /* renamed from: B */
    public static String m11774B(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            char charAt = str.charAt(i8);
            if (charAt >= 'a' && charAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i8 < length) {
                    char c6 = charArray[i8];
                    if (c6 >= 'a' && c6 <= 'z') {
                        charArray[i8] = (char) (c6 ^ ' ');
                    }
                    i8++;
                }
                return String.valueOf(charArray);
            }
            i8++;
        }
        return str;
    }

    /* renamed from: C */
    public static String m11775C(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String m8445p;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            length = objArr.length;
            if (i9 >= length) {
                break;
            }
            Object obj = objArr[i9];
            if (obj == null) {
                m8445p = "null";
            } else {
                try {
                    m8445p = obj.toString();
                } catch (Exception e3) {
                    String m8428G = AbstractC5147m.m8428G(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(m8428G), (Throwable) e3);
                    m8445p = AbstractC5147m.m8445p("<", m8428G, " threw ", e3.getClass().getName(), ">");
                }
            }
            objArr[i9] = m8445p;
            i9++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i10 = 0;
        while (true) {
            length2 = objArr.length;
            if (i8 >= length2 || (indexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i10, indexOf);
            sb.append(objArr[i8]);
            i8++;
            i10 = indexOf + 2;
        }
        sb.append((CharSequence) str, i10, str.length());
        if (i8 < length2) {
            sb.append(" [");
            sb.append(objArr[i8]);
            for (int i11 = i8 + 1; i11 < objArr.length; i11++) {
                sb.append(", ");
                sb.append(objArr[i11]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static final void m11776a(C9181U7 c9181u7, int i8, C5155q c5155q, int i9) {
        C9181U7 c9181u72;
        int i10;
        C5155q c5155q2;
        c5155q.m8509a0(-1649331574);
        int i11 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16);
        if ((i11 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i10 = i8;
            c5155q2 = c5155q;
        } else {
            switch (c9181u7.f38639a.ordinal()) {
                case 0:
                case 1:
                    c9181u72 = c9181u7;
                    i10 = i8;
                    c5155q2 = c5155q;
                    c5155q2.m8506Y(-164706713);
                    AbstractC6513v.m11415j(c9181u72, i10, c5155q2, i11 & 126);
                    c5155q2.m8536q(false);
                    break;
                case 2:
                case 3:
                    c9181u72 = c9181u7;
                    i10 = i8;
                    c5155q2 = c5155q;
                    c5155q2.m8506Y(-164704694);
                    m11780e(c9181u72, i10, c5155q2, i11 & 126);
                    c5155q2.m8536q(false);
                    break;
                case 4:
                    c9181u72 = c9181u7;
                    i10 = i8;
                    c5155q2 = c5155q;
                    c5155q2.m8506Y(-164702967);
                    AbstractC6773z.m12082c(c9181u72, i10, c5155q2, i11 & 126);
                    c5155q2.m8536q(false);
                    break;
                case 5:
                    c9181u72 = c9181u7;
                    i10 = i8;
                    c5155q2 = c5155q;
                    c5155q2.m8506Y(-164701304);
                    AbstractC6689e.m11967k(c9181u72, i10, c5155q2, i11 & 126);
                    c5155q2.m8536q(false);
                    break;
                case 6:
                case 7:
                    c5155q.m8506Y(-164699064);
                    c9181u72 = c9181u7;
                    i10 = i8;
                    c5155q2 = c5155q;
                    AbstractC6577C.m11714b(c9181u72, i10, null, c5155q2, i11 & 126, 4);
                    c5155q2.m8536q(false);
                    break;
                default:
                    throw AbstractC0165m.m411w(-164708079, c5155q, false);
            }
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C9915k(c9181u72, i10, i9, 3);
        }
    }

    /* renamed from: b */
    public static final void m11777b(String str, String str2, C5155q c5155q, int i8) {
        int i9;
        String str3 = str2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1343414795);
        if ((i8 & 48) == 0) {
            i9 = i8 | (c5155q2.m8520g(str3) ? 32 : 16);
        } else {
            i9 = i8;
        }
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            FillElement fillElement = AbstractC6079e.f24408c;
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q2.f20740P;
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
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(c7735n, 32);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            long j8 = C10548x.f44717e;
            C5115V0 c5115v0 = AbstractC4277M3.f16205a;
            AbstractC4237E3.m7395b(str, null, j8, 0L, C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16146g, c5155q2, 196998, 0, 65498);
            str3 = str2;
            AbstractC4237E3.m7395b(str3, AbstractC6075a.m10201l(c7735n, 0.0f, 8, 0.0f, 0.0f, 13), C10548x.m17061c(0.72f, j8), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(c5115v0)).f16150k, c5155q, ((i9 >> 3) & 14) | 432, 0, 65528);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C5974b(i8, 1, str, str3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0630, code lost:
    
        if (r6 >= r4) goto L243;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0b10  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x089d  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0a13 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0a7d  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0a89 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0aa9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0ac9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x08a1  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x05a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x043a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0308 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x048b  */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v76 */
    /* JADX WARN: Type inference failed for: r7v77, types: [java.lang.Object] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11778c(String str, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        boolean z9;
        int i10;
        Context context;
        boolean m8520g;
        Object m8497O;
        C5112U c5112u;
        Activity activity;
        C3679c c3679c;
        boolean z10;
        Object m8497O2;
        C5112U c5112u2;
        InterfaceC5122Z interfaceC5122Z;
        Iterator it;
        Object obj;
        C3374e0 c3374e0;
        Iterator it2;
        Object obj2;
        C3395i1 c3395i1;
        boolean m8520g2;
        Object m8497O3;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z11;
        Object m8497O4;
        Object m8497O5;
        boolean m8520g3;
        Object m8497O6;
        boolean z12;
        boolean z13;
        boolean m8524i;
        Object m8497O7;
        boolean m8520g4;
        Object m8497O8;
        C3679c c3679c2;
        C7827D2 c7827d2;
        Context context2;
        Iterator it3;
        Object m7903z;
        C3679c c3679c3;
        SubtitleItem subtitleItem;
        C7827D2 c7827d22;
        boolean m8520g5;
        Object m8497O9;
        List list;
        Iterator it4;
        Object obj3;
        C3356a2 c3356a2;
        boolean m8520g6;
        Object m8497O10;
        List m19511F;
        Object m8497O11;
        InterfaceC5122Z interfaceC5122Z3;
        boolean m8520g7;
        Object m8497O12;
        boolean m16445I;
        Object m8497O13;
        boolean m7239y;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        C0911j c0911j;
        Object obj4;
        Iterator it5;
        int i11;
        InterfaceC5122Z interfaceC5122Z7;
        int i12;
        Double m12381w0;
        Double d8;
        C0799B c0799b;
        C0799B c0799b2;
        long j8;
        long j9;
        boolean m8524i2;
        Object m8497O14;
        InterfaceC5040a interfaceC5040a2;
        boolean m8520g8;
        Object m8497O15;
        InterfaceC5122Z interfaceC5122Z8;
        boolean m8520g9;
        Object m8497O16;
        InterfaceC5122Z interfaceC5122Z9;
        InterfaceC5040a interfaceC5040a3;
        Object m8497O17;
        Object m507h;
        InterfaceC5122Z interfaceC5122Z10;
        Object m507h2;
        Object m507h3;
        boolean m8524i3;
        Object m8497O18;
        InterfaceC5122Z interfaceC5122Z11;
        boolean z14;
        Object m8497O19;
        InterfaceC5122Z interfaceC5122Z12;
        Object m8497O20;
        boolean m8520g10;
        Object m8497O21;
        boolean m8520g11;
        Object m8497O22;
        C3679c c3679c4;
        int i13;
        String str2;
        InterfaceC5122Z interfaceC5122Z13;
        int i14;
        boolean z15;
        String str3;
        Float f8;
        C7827D2 c7827d23;
        C7735n c7735n;
        C7730i c7730i;
        boolean z16;
        C5155q c5155q2;
        InterfaceC7738q interfaceC7738q;
        boolean z17;
        C3389h0 c3389h0;
        long j10;
        C0861w m1844j;
        C3389h0 c3389h02;
        C0799B c0799b3;
        C3389h0 c3389h03;
        String str4;
        String obj5;
        C5155q c5155q3;
        C5154p0 m8541v;
        C5155q c5155q4 = c5155q;
        AbstractC5444k.m9028h(str, "downloadId");
        AbstractC5444k.m9028h(interfaceC5040a, "onBack");
        c5155q4.m8509a0(-511238203);
        int i15 = i8 | (c5155q4.m8520g(str) ? 4 : 2);
        int i16 = i9 & 2;
        if (i16 != 0) {
            i15 |= 48;
        } else if ((i8 & 48) == 0) {
            z9 = z8;
            i15 |= c5155q4.m8522h(z9) ? 32 : 16;
            i10 = (!c5155q4.m8524i(interfaceC5040a) ? 256 : 128) | i15;
            if ((i10 & 147) == 146 || !c5155q4.m8487E()) {
                boolean z18 = i16 == 0 ? false : z9;
                context = (Context) c5155q4.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q4.m8506Y(5004770);
                m8520g = c5155q4.m8520g(context);
                m8497O = c5155q4.m8497O();
                c5112u = C5145l.f20694a;
                if (!m8520g || m8497O == c5112u) {
                    m8497O = AbstractC3487a.m6308M(context);
                    c5155q4.m8525i0(m8497O);
                }
                activity = (Activity) m8497O;
                c5155q4.m8536q(false);
                c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
                InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context), c5155q4);
                InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C3355a1.f12085a.m5982d(context), c5155q4);
                C0812O c0812o = C0812O.f2913a;
                InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q4);
                c5155q4.m8506Y(5004770);
                z10 = (i10 & 14) != 4;
                m8497O2 = c5155q4.m8497O();
                c5112u2 = C5112U.f20651r;
                if (!z10 || m8497O2 == c5112u) {
                    m8497O2 = AbstractC5157r.m8564S(str, c5112u2);
                    c5155q4.m8525i0(m8497O2);
                }
                interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                c5155q4.m8536q(false);
                it = ((List) m8606z.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = it.next();
                        if (AbstractC5444k.m9023c(((C3374e0) obj).f12175a, (String) interfaceC5122Z.getValue())) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                c3374e0 = (C3374e0) obj;
                it2 = ((List) m8606z2.getValue()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = it2.next();
                        if (AbstractC5444k.m9023c(((C3395i1) obj2).f12270a, (String) interfaceC5122Z.getValue())) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                c3395i1 = (C3395i1) obj2;
                String str5 = (String) interfaceC5122Z.getValue();
                c5155q4.m8506Y(5004770);
                m8520g2 = c5155q4.m8520g(str5);
                m8497O3 = c5155q4.m8497O();
                if (!m8520g2 || m8497O3 == c5112u) {
                    C5136g0 m8564S = AbstractC5157r.m8564S(null, c5112u2);
                    c5155q4.m8525i0(m8564S);
                    m8497O3 = m8564S;
                }
                interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                c5155q4.m8536q(false);
                c5155q4.m8506Y(5004770);
                z11 = (i10 & 896) != 256;
                m8497O4 = c5155q4.m8497O();
                if (!z11 || m8497O4 == c5112u) {
                    m8497O4 = new C3954t1(7, interfaceC5040a);
                    c5155q4.m8525i0(m8497O4);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O4;
                c5155q4.m8536q(false);
                C2880c2 c2880c2 = C2880c2.f10210a;
                InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10240f, c5155q4);
                InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10252h, c5155q4);
                AbstractC3489c.m6447a(false, interfaceC5040a4, c5155q4, 0, 1);
                C0900B c0900b = C0900B.f3255a;
                c5155q4.m8506Y(1849434622);
                m8497O5 = c5155q4.m8497O();
                if (m8497O5 == c5112u) {
                    m8497O5 = new C7264h0(24);
                    c5155q4.m8525i0(m8497O5);
                }
                c5155q4.m8536q(false);
                AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O5, c5155q4);
                c5155q4.m8506Y(-1633490746);
                m8520g3 = c5155q4.m8520g(c3679c) | c5155q4.m8524i(context);
                m8497O6 = c5155q4.m8497O();
                if (!m8520g3 || m8497O6 == c5112u) {
                    m8497O6 = new C7824D(null, c3679c, context);
                    c5155q4.m8525i0(m8497O6);
                }
                c5155q4.m8536q(false);
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q4, c0900b);
                z12 = activity == null && AbstractC6577C.m11695H(activity);
                Boolean valueOf = Boolean.valueOf(c3679c.m6847i());
                InterfaceC5040a interfaceC5040a5 = interfaceC5040a4;
                Boolean valueOf2 = Boolean.valueOf(z12);
                z13 = z18;
                c5155q4.m8506Y(-1746271574);
                m8524i = c5155q4.m8524i(activity) | c5155q4.m8520g(c3679c) | c5155q4.m8522h(z12);
                m8497O7 = c5155q4.m8497O();
                if (!m8524i || m8497O7 == c5112u) {
                    m8497O7 = new C4189t1(activity, c3679c, z12);
                    c5155q4.m8525i0(m8497O7);
                }
                boolean z19 = z12;
                c5155q4.m8536q(false);
                AbstractC5157r.m8580e(c0900b, valueOf, valueOf2, (InterfaceC5042c) m8497O7, c5155q4);
                c5155q4.m8506Y(-1633490746);
                m8520g4 = c5155q4.m8520g(c3374e0) | c5155q4.m8520g(c3395i1);
                m8497O8 = c5155q4.m8497O();
                if (!m8520g4 || m8497O8 == c5112u) {
                    if (c3374e0 == null && c3374e0.m6065j()) {
                        String str6 = c3374e0.f12176b;
                        String str7 = c3374e0.m6064i() ? "hls" : "mp4";
                        C3389h0 c3389h04 = c3374e0.f12177c;
                        StreamItem streamItem = new StreamItem(str6, str7, "Downloaded", c3389h04.f12239h, c3389h04.f12243l, true, null, null, c3389h04.f12245n, c3389h04.f12244m, false, 0L, null, null, 15360, null);
                        C3467y0.f12539a.m6273p(context);
                        File m6252A = C3467y0.m6252A();
                        List m6087o = c3389h04.m6087o();
                        ArrayList arrayList = new ArrayList();
                        Iterator it6 = m6087o.iterator();
                        while (it6.hasNext()) {
                            C3414m0 c3414m0 = (C3414m0) it6.next();
                            Iterator it7 = it6;
                            String m6094b = c3414m0.m6094b();
                            if (m6094b == null) {
                                c3679c3 = c3679c;
                            } else {
                                c3679c3 = c3679c;
                                File file = new File(m6252A, m6094b);
                                if (!file.isFile()) {
                                    file = null;
                                }
                                if (file != null) {
                                    String uri = Uri.fromFile(file).toString();
                                    AbstractC5444k.m9027g(uri, "toString(...)");
                                    subtitleItem = new SubtitleItem(uri, c3414m0.m6095c(), c3414m0.m6096d(), c3414m0.m6097e(), c3414m0.f12326e, c3414m0.f12327f);
                                    if (subtitleItem == null) {
                                        arrayList.add(subtitleItem);
                                    }
                                    it6 = it7;
                                    c3679c = c3679c3;
                                }
                            }
                            subtitleItem = null;
                            if (subtitleItem == null) {
                            }
                            it6 = it7;
                            c3679c = c3679c3;
                        }
                        c3679c2 = c3679c;
                        c7827d2 = new C7827D2(streamItem, arrayList, c3389h04);
                    } else {
                        c3679c2 = c3679c;
                        if (c3395i1 == null) {
                            C3389h0 c3389h05 = c3395i1.f12273d;
                            StreamItem streamItem2 = new StreamItem(c3395i1.f12271b, "mp4", "Downloaded", c3389h05.f12239h, null, true, null, null, null, null, false, 0L, null, null, 16128, null);
                            List list2 = c3395i1.f12276g;
                            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                            Iterator it8 = list2.iterator();
                            while (it8.hasNext()) {
                                C3410l1 c3410l1 = (C3410l1) it8.next();
                                String str8 = c3410l1.f12302a;
                                Set set = AbstractC3452u1.f12464a;
                                String str9 = c3410l1.f12305d;
                                if (str9 == null) {
                                    try {
                                        Uri parse = Uri.parse(str8);
                                        AbstractC5444k.m9025e(parse);
                                        it3 = it8;
                                        try {
                                            context2 = context;
                                            try {
                                                m7903z = AbstractC3452u1.m6248g(AbstractC3452u1.m6243b(context, parse), context2.getContentResolver().getType(parse));
                                            } catch (Throwable th) {
                                                th = th;
                                                m7903z = AbstractC4759u.m7903z(th);
                                                if (m7903z instanceof C0913l) {
                                                }
                                                str9 = (String) m7903z;
                                                arrayList2.add(new SubtitleItem(str8, c3410l1.f12303b, c3410l1.f12304c, str9, (String) null, (Map) null, 48, (AbstractC5439f) null));
                                                it8 = it3;
                                                context = context2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            context2 = context;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        context2 = context;
                                        it3 = it8;
                                    }
                                    if (m7903z instanceof C0913l) {
                                        m7903z = null;
                                    }
                                    str9 = (String) m7903z;
                                } else {
                                    context2 = context;
                                    it3 = it8;
                                }
                                arrayList2.add(new SubtitleItem(str8, c3410l1.f12303b, c3410l1.f12304c, str9, (String) null, (Map) null, 48, (AbstractC5439f) null));
                                it8 = it3;
                                context = context2;
                            }
                            c7827d2 = new C7827D2(streamItem2, arrayList2, c3389h05);
                        } else {
                            c7827d2 = null;
                        }
                    }
                    c5155q4.m8525i0(c7827d2);
                    m8497O8 = c7827d2;
                } else {
                    c3679c2 = c3679c;
                }
                c7827d22 = (C7827D2) m8497O8;
                c5155q4.m8536q(false);
                List list3 = (List) m8606z.getValue();
                List list4 = (List) m8606z2.getValue();
                c5155q4.m8506Y(-1633490746);
                m8520g5 = c5155q4.m8520g(list3) | c5155q4.m8520g(list4);
                m8497O9 = c5155q4.m8497O();
                if (!m8520g5 || m8497O9 == c5112u) {
                    m8497O9 = AbstractC12295c.m19510E((List) m8606z.getValue(), (List) m8606z2.getValue());
                    c5155q4.m8525i0(m8497O9);
                }
                list = (List) m8497O9;
                c5155q4.m8536q(false);
                it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        obj3 = it4.next();
                        if (AbstractC5444k.m9023c(((C3356a2) obj3).f12094a, (String) interfaceC5122Z.getValue())) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                c3356a2 = (C3356a2) obj3;
                c5155q4.m8506Y(-1633490746);
                m8520g6 = c5155q4.m8520g(c3356a2) | c5155q4.m8520g(list);
                m8497O10 = c5155q4.m8497O();
                if (!m8520g6 || m8497O10 == c5112u) {
                    m19511F = c3356a2 == null ? AbstractC12295c.m19511F(c3356a2, list) : null;
                    if (m19511F == null) {
                        m19511F = C1157z.f3959m;
                    }
                    m8497O10 = m19511F;
                    c5155q4.m8525i0(m8497O10);
                }
                List<C3356a2> list5 = (List) m8497O10;
                c5155q4.m8536q(false);
                C3356a2 m19513H = c3356a2 == null ? AbstractC12295c.m19513H(c3356a2, list, true) : null;
                C3356a2 m19513H2 = c3356a2 == null ? AbstractC12295c.m19513H(c3356a2, list, false) : null;
                c5155q4.m8506Y(1849434622);
                m8497O11 = c5155q4.m8497O();
                if (m8497O11 == c5112u) {
                    m8497O11 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q4.m8525i0(m8497O11);
                }
                interfaceC5122Z3 = (InterfaceC5122Z) m8497O11;
                int i17 = 0;
                m8520g7 = c5155q4.m8520g(interfaceC5122Z2) | AbstractC10303E.m16445I(c5155q4, false, -1746271574, interfaceC5122Z);
                m8497O12 = c5155q4.m8497O();
                if (!m8520g7 || m8497O12 == c5112u) {
                    m8497O12 = new C7814C(interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, i17);
                    c5155q4.m8525i0(m8497O12);
                }
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O12;
                m16445I = AbstractC10303E.m16445I(c5155q4, false, -1746271574, interfaceC5122Z) | c5155q4.m8520g(interfaceC5122Z2);
                m8497O13 = c5155q4.m8497O();
                if (!m16445I || m8497O13 == c5112u) {
                    m8497O13 = new C7814C(interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, 1);
                    c5155q4.m8525i0(m8497O13);
                }
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O13;
                m7239y = AbstractC4069E1.m7239y(c5155q4, false, 5004770, list5);
                Object m8497O23 = c5155q4.m8497O();
                if (!m7239y || m8497O23 == c5112u) {
                    ArrayList arrayList3 = new ArrayList();
                    for (C3356a2 c3356a22 : list5) {
                        InterfaceC5122Z interfaceC5122Z14 = interfaceC5122Z;
                        Double m12381w02 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(c3356a22.m5990b().f12234c).toString());
                        if (m12381w02 != null) {
                            interfaceC5122Z6 = interfaceC5122Z3;
                            c0911j = new C0911j(c3356a22, new EpisodeItem(c3356a22.f12094a, m12381w02.doubleValue(), c3356a22.m5990b().f12235d, c3356a22.m5990b().f12237f, c3356a22.m5990b().f12236e, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null));
                        } else {
                            interfaceC5122Z6 = interfaceC5122Z3;
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            arrayList3.add(c0911j);
                        }
                        interfaceC5122Z = interfaceC5122Z14;
                        interfaceC5122Z3 = interfaceC5122Z6;
                    }
                    interfaceC5122Z4 = interfaceC5122Z;
                    interfaceC5122Z5 = interfaceC5122Z3;
                    c5155q4.m8525i0(arrayList3);
                    obj4 = arrayList3;
                } else {
                    interfaceC5122Z4 = interfaceC5122Z;
                    interfaceC5122Z5 = interfaceC5122Z3;
                    obj4 = m8497O23;
                }
                List list6 = (List) obj4;
                c5155q4.m8536q(false);
                it5 = list6.iterator();
                i11 = 0;
                while (true) {
                    if (it5.hasNext()) {
                        interfaceC5122Z7 = m8606z4;
                        i12 = -1;
                        break;
                    } else {
                        if (AbstractC5444k.m9023c(((C3356a2) ((C0911j) it5.next()).f3268m).f12094a, (String) interfaceC5122Z4.getValue())) {
                            interfaceC5122Z7 = m8606z4;
                            i12 = i11;
                            break;
                        }
                        i11++;
                    }
                }
                m12381w0 = (c7827d22 != null || (c3389h03 = c7827d22.f32078c) == null || (str4 = c3389h03.f12234c) == null || (obj5 = AbstractC7049p.m12333E1(str4).toString()) == null) ? null : AbstractC7055v.m12381w0(obj5);
                if (c7827d22 != null || (c3389h02 = c7827d22.f32078c) == null) {
                    d8 = m12381w0;
                    c0799b = null;
                } else {
                    Iterator it9 = ((List) m8606z3.getValue()).iterator();
                    while (true) {
                        if (!it9.hasNext()) {
                            d8 = m12381w0;
                            c0799b3 = 0;
                            break;
                        } else {
                            c0799b3 = it9.next();
                            d8 = m12381w0;
                            if (((C0799B) c0799b3).f2861a == c3389h02.f12232a) {
                                break;
                            } else {
                                m12381w0 = d8;
                            }
                        }
                    }
                    c0799b = c0799b3;
                }
                if (c7827d22 != null || d8 == null) {
                    c0799b2 = c0799b;
                    j8 = 0;
                    j9 = 0;
                } else {
                    int i18 = c7827d22.f32078c.f12232a;
                    j8 = 0;
                    double doubleValue = d8.doubleValue();
                    if (c0799b == null || c0799b.f2861a != i18 || (m1844j = AbstractC0802E.m1844j(c0799b, doubleValue)) == null) {
                        c0799b2 = c0799b;
                    } else {
                        j10 = m1844j.f3054a;
                        if (j10 < 0) {
                            j10 = 0;
                        }
                        c0799b2 = c0799b;
                        long j11 = m1844j.f3055b;
                        if (j11 > 0) {
                            long j12 = j11 - 10000;
                            if (j12 < 0) {
                                j12 = 0;
                            }
                        }
                        j9 = j10;
                    }
                    j10 = 0;
                    j9 = j10;
                }
                c5155q4.m8506Y(-1633490746);
                m8524i2 = c5155q4.m8524i(c7827d22) | c5155q4.m8518f(j9);
                m8497O14 = c5155q4.m8497O();
                if (!m8524i2 || m8497O14 == c5112u) {
                    m8497O14 = new C7858G3(c7827d22, j9, 2);
                    c5155q4.m8525i0(m8497O14);
                }
                interfaceC5040a2 = (InterfaceC5040a) m8497O14;
                c5155q4.m8536q(false);
                String str10 = (String) interfaceC5122Z4.getValue();
                long j13 = j9;
                c5155q4.m8506Y(5004770);
                m8520g8 = c5155q4.m8520g(str10);
                m8497O15 = c5155q4.m8497O();
                if (!m8520g8 || m8497O15 == c5112u) {
                    m8497O15 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q4.m8525i0(m8497O15);
                }
                interfaceC5122Z8 = (InterfaceC5122Z) m8497O15;
                c5155q4.m8536q(false);
                String str11 = (String) interfaceC5122Z4.getValue();
                Boolean bool = (Boolean) m8606z5.getValue();
                bool.getClass();
                Boolean bool2 = (Boolean) interfaceC5122Z5.getValue();
                bool2.getClass();
                Object[] objArr = {str11, c7827d22, bool, bool2};
                c5155q4.m8506Y(-1224400529);
                m8520g9 = c5155q4.m8520g(m8606z5) | c5155q4.m8520g(interfaceC5122Z8) | c5155q4.m8520g(interfaceC5040a2);
                m8497O16 = c5155q4.m8497O();
                if (!m8520g9 || m8497O16 == c5112u) {
                    interfaceC5122Z9 = interfaceC5122Z8;
                    interfaceC5040a3 = interfaceC5040a2;
                    m8497O16 = new C7834E(interfaceC5040a3, m8606z5, interfaceC5122Z5, interfaceC5122Z9, null);
                    c5155q4.m8525i0(m8497O16);
                } else {
                    interfaceC5122Z9 = interfaceC5122Z8;
                    interfaceC5040a3 = interfaceC5040a2;
                }
                c5155q4.m8536q(false);
                AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O16, c5155q4);
                c5155q4.m8506Y(1849434622);
                m8497O17 = c5155q4.m8497O();
                if (m8497O17 == c5112u) {
                    m8497O17 = AbstractC5157r.m8563R(j8);
                    c5155q4.m8525i0(m8497O17);
                }
                C5132e0 c5132e0 = (C5132e0) m8497O17;
                m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
                if (m507h == c5112u) {
                    m507h = AbstractC5157r.m8564S(null, c5112u2);
                    c5155q4.m8525i0(m507h);
                }
                interfaceC5122Z10 = (InterfaceC5122Z) m507h;
                m507h2 = AbstractC0203L.m507h(1849434622, c5155q4, false);
                if (m507h2 == c5112u) {
                    m507h2 = AbstractC5157r.m8562Q(0);
                    c5155q4.m8525i0(m507h2);
                }
                C5130d0 c5130d0 = (C5130d0) m507h2;
                m507h3 = AbstractC0203L.m507h(1849434622, c5155q4, false);
                if (m507h3 == c5112u) {
                    m507h3 = new LinkedHashSet();
                    c5155q4.m8525i0(m507h3);
                }
                Set set2 = (Set) m507h3;
                c5155q4.m8536q(false);
                Integer valueOf3 = (c7827d22 != null || (c3389h0 = c7827d22.f32078c) == null) ? null : Integer.valueOf(c3389h0.f12232a);
                c5155q4.m8506Y(-1633490746);
                int i19 = i10 & 112;
                m8524i3 = (i19 != 32) | c5155q4.m8524i(c7827d22);
                m8497O18 = c5155q4.m8497O();
                if (!m8524i3 || m8497O18 == c5112u) {
                    interfaceC5122Z11 = interfaceC5122Z10;
                    z14 = z13;
                    m8497O18 = new C7942P(z14, c7827d22, null);
                    c5155q4.m8525i0(m8497O18);
                } else {
                    interfaceC5122Z11 = interfaceC5122Z10;
                    z14 = z13;
                }
                c5155q4.m8536q(false);
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z((Integer) AbstractC5157r.m8567V(null, valueOf3, (InterfaceC5044e) m8497O18, c5155q4, 6).getValue(), c5155q4);
                InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(c7827d22 == null ? c7827d22.f32078c : null, c5155q4);
                InterfaceC5122Z interfaceC5122Z15 = interfaceC5122Z7;
                InterfaceC5122Z m8571Z3 = AbstractC5157r.m8571Z(m19513H, c5155q4);
                InterfaceC5122Z m8571Z4 = AbstractC5157r.m8571Z(c7827d22 == null ? c7827d22.f32076a.getUrl() : null, c5155q4);
                c5155q4.m8506Y(1849434622);
                m8497O19 = c5155q4.m8497O();
                if (m8497O19 == c5112u) {
                    m8497O19 = AbstractC5157r.m8564S(Boolean.valueOf(!c3679c2.m6847i()), c5112u2);
                    c5155q4.m8525i0(m8497O19);
                }
                interfaceC5122Z12 = (InterfaceC5122Z) m8497O19;
                c5155q4.m8536q(false);
                m8497O20 = c5155q4.m8497O();
                if (m8497O20 == c5112u) {
                    m8497O20 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q4), c5155q4);
                }
                C10207e c10207e = ((C5171y) m8497O20).f20858m;
                String str12 = (String) interfaceC5122Z4.getValue();
                c5155q4.m8506Y(5004770);
                m8520g10 = c5155q4.m8520g(str12);
                m8497O21 = c5155q4.m8497O();
                if (!m8520g10 || m8497O21 == c5112u) {
                    C5136g0 m8564S2 = AbstractC5157r.m8564S(null, c5112u2);
                    c5155q4.m8525i0(m8564S2);
                    m8497O21 = m8564S2;
                }
                InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m8497O21;
                c5155q4.m8536q(false);
                String str13 = (String) interfaceC5122Z4.getValue();
                c5155q4.m8506Y(5004770);
                m8520g11 = c5155q4.m8520g(str13);
                m8497O22 = c5155q4.m8497O();
                if (!m8520g11 || m8497O22 == c5112u) {
                    m8497O22 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                    c5155q4.m8525i0(m8497O22);
                }
                InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8497O22;
                c5155q4.m8536q(false);
                boolean z20 = z14;
                C0799B c0799b4 = c0799b2;
                c3679c4 = c3679c2;
                AbstractC6456k.m11124f(activity, !z19, ((Boolean) interfaceC5122Z12.getValue()).booleanValue(), c3679c2.m6847i(), c5155q4, 0);
                C7735n c7735n2 = C7735n.f31624m;
                FillElement fillElement = AbstractC6079e.f24408c;
                long j14 = C10548x.f44714b;
                InterfaceC7738q m10176b = AbstractC6065a.m10176b(fillElement, j14, AbstractC10513V.f44630a);
                C7730i c7730i2 = C7723b.f31599m;
                C3356a2 c3356a23 = m19513H;
                InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i2, false);
                i13 = c5155q4.f20740P;
                InterfaceC5142j0 m8533n = c5155q4.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, m10176b);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q4.m8513c0();
                if (c5155q4.f20739O) {
                    c5155q4.m8531l0();
                } else {
                    c5155q4.m8532m(c1388j);
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m587e);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (!c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q4, i13, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                C6076b c6076b = C6076b.f24403a;
                if (((C3172c) interfaceC5122Z2.getValue()) == null) {
                    c5155q4.m8506Y(-190850449);
                    C3172c c3172c = (C3172c) interfaceC5122Z2.getValue();
                    String m5556e = c3172c != null ? c3172c.m5556e(null) : null;
                    if (m5556e == null) {
                        m5556e = "";
                    }
                    m11777b("Could not play download", m5556e, c5155q4, 6);
                    c5155q4.m8536q(false);
                } else if (c7827d22 == null && c3374e0 == null) {
                    c5155q4.m8506Y(-190833229);
                    m11777b("Download not found", "It may have been removed from this device.", c5155q4, 54);
                    c5155q4.m8536q(false);
                } else if (c7827d22 == null) {
                    c5155q4.m8506Y(-190827084);
                    EnumC3399j0 enumC3399j0 = c3374e0 != null ? c3374e0.f12178d : null;
                    int i20 = enumC3399j0 == null ? -1 : AbstractC7951Q.f33211a[enumC3399j0.ordinal()];
                    if (i20 == 1) {
                        str3 = "The download failed. Remove it and try again from the watch page.";
                    } else if (i20 == 2) {
                        str3 = "This episode is being removed.";
                    } else if (c3374e0 == null || (f8 = c3374e0.f12179e) == null || (str3 = AbstractC0203L.m513n("Downloaded ", (int) f8.floatValue(), "%.")) == null) {
                        str3 = "The download is still in progress.";
                    }
                    m11777b("Episode is not ready", str3, c5155q4, 6);
                    c5155q4.m8536q(false);
                } else {
                    c5155q4.m8506Y(-1619860664);
                    C3389h0 c3389h06 = c7827d22.f32078c;
                    Integer valueOf4 = Integer.valueOf(c3389h06.f12232a);
                    c5155q4.m8506Y(-1633490746);
                    boolean m8524i4 = (i19 == 32) | c5155q4.m8524i(c3389h06);
                    Object m8497O24 = c5155q4.m8497O();
                    if (m8524i4 || m8497O24 == c5112u) {
                        str2 = null;
                        m8497O24 = new C7924N(z20, c3389h06, null);
                        c5155q4.m8525i0(m8497O24);
                    } else {
                        str2 = null;
                    }
                    c5155q4.m8536q(false);
                    C5150n0 mo8381a = AbstractC7808B3.f31995a.mo8381a((String) AbstractC5157r.m8567V(str2, valueOf4, (InterfaceC5044e) m8497O24, c5155q4, 6).getValue());
                    InterfaceC5040a interfaceC5040a6 = interfaceC5040a3;
                    interfaceC5122Z13 = interfaceC5122Z2;
                    i14 = 10;
                    z15 = z20;
                    C7914M c7914m = new C7914M(c7827d22, c3389h06, c3356a23, m19513H2, c3679c4, interfaceC5040a5, list6, i12, interfaceC5042c, interfaceC5122Z15, interfaceC5042c2, interfaceC5122Z13, j13, m8571Z4, interfaceC5122Z9, interfaceC5040a6, m8571Z2, z15, interfaceC5122Z17, interfaceC5122Z4, c10207e, interfaceC5122Z16, set2, m8571Z3, m8571Z, c0799b4, interfaceC5122Z5, interfaceC5122Z11, c5130d0, c5132e0, interfaceC5122Z12, 1);
                    interfaceC5040a5 = interfaceC5040a5;
                    AbstractC5157r.m8572a(mo8381a, AbstractC6929b.m12224b(1595124894, c7914m, c5155q4), c5155q4, 56);
                    c5155q4.m8536q(false);
                    if (c3374e0 != null) {
                        str2 = c3374e0.m6060e();
                    }
                    c5155q4.m8506Y(-190487918);
                    if (((Boolean) interfaceC5122Z12.getValue()).booleanValue() || c7827d22 == null || str2 == null) {
                        c7827d23 = c7827d22;
                        c7735n = c7735n2;
                        c7730i = c7730i2;
                        z16 = false;
                        c5155q2 = c5155q4;
                    } else {
                        float f9 = 72;
                        c7735n = c7735n2;
                        c7827d23 = c7827d22;
                        c7730i = c7730i2;
                        z16 = false;
                        AbstractC4358f3.m7462a(AbstractC6075a.m10201l(AbstractC0220b.m551m(c6076b.mo590a(c7735n2, C7723b.f31600n)), f9, 12, f9, 0.0f, 8), AbstractC1523g.m3266b(i14), C10548x.m17061c(0.82f, j14), 0L, 0.0f, 0.0f, null, AbstractC6929b.m12224b(1339134601, new C3979y1(c3374e0, 14, str2), c5155q4), c5155q, 12583296, 120);
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(z16);
                    c5155q2.m8506Y(-190459095);
                    boolean z21 = c7827d23 != null;
                    C5155q c5155q5 = c5155q2;
                    if (((C3172c) interfaceC5122Z13.getValue()) == null || !z21) {
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                        C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q2));
                        InterfaceC7738q mo590a = c6076b.mo590a(c7735n, c7730i);
                        c5155q2.m8506Y(-190438773);
                        if (c3679c4.m6847i()) {
                            c5155q2.m8506Y(1849434622);
                            Object m8497O25 = c5155q2.m8497O();
                            if (m8497O25 == c5112u) {
                                m8497O25 = new C7264h0(25);
                                c5155q2.m8525i0(m8497O25);
                            }
                            c5155q2.m8536q(z16);
                            interfaceC7738q = AbstractC6093a.m10256a(c7735n, (InterfaceC5042c) m8497O25);
                        } else {
                            interfaceC7738q = c7735n;
                        }
                        c5155q2.m8536q(z16);
                        C5155q c5155q6 = c5155q2;
                        AbstractC4362g2.m7468c(interfaceC5040a5, AbstractC3692p.m6856a(AbstractC6075a.m10197h(AbstractC0220b.m551m(mo590a.mo483j(interfaceC7738q)), 8), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q2, 0, 4), false, m6866h, AbstractC6929b.m12224b(-412645392, new C3846X0(m6858c, 5), c5155q2), c5155q6, 196608, 20);
                        c5155q5 = c5155q6;
                    }
                    c5155q5.m8536q(z16);
                    c5155q5.m8536q(true);
                    z17 = z15;
                    c5155q3 = c5155q5;
                }
                z15 = z20;
                interfaceC5122Z13 = interfaceC5122Z2;
                str2 = null;
                i14 = 10;
                if (c3374e0 != null) {
                }
                c5155q4.m8506Y(-190487918);
                if (((Boolean) interfaceC5122Z12.getValue()).booleanValue()) {
                }
                c7827d23 = c7827d22;
                c7735n = c7735n2;
                c7730i = c7730i2;
                z16 = false;
                c5155q2 = c5155q4;
                c5155q2.m8536q(z16);
                c5155q2.m8506Y(-190459095);
                if (c7827d23 != null) {
                }
                C5155q c5155q52 = c5155q2;
                if (((C3172c) interfaceC5122Z13.getValue()) == null) {
                }
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q2);
                C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q2));
                InterfaceC7738q mo590a2 = c6076b.mo590a(c7735n, c7730i);
                c5155q2.m8506Y(-190438773);
                if (c3679c4.m6847i()) {
                }
                c5155q2.m8536q(z16);
                C5155q c5155q62 = c5155q2;
                AbstractC4362g2.m7468c(interfaceC5040a5, AbstractC3692p.m6856a(AbstractC6075a.m10197h(AbstractC0220b.m551m(mo590a2.mo483j(interfaceC7738q)), 8), m6858c2, AbstractC1523g.f5359a, 0.0f, c5155q2, 0, 4), false, m6866h2, AbstractC6929b.m12224b(-412645392, new C3846X0(m6858c2, 5), c5155q2), c5155q62, 196608, 20);
                c5155q52 = c5155q62;
                c5155q52.m8536q(z16);
                c5155q52.m8536q(true);
                z17 = z15;
                c5155q3 = c5155q52;
            } else {
                c5155q4.m8500S();
                z17 = z9;
                c5155q3 = c5155q4;
            }
            m8541v = c5155q3.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C3820Q1(str, z17, interfaceC5040a, i8, i9, 2);
                return;
            }
            return;
        }
        z9 = z8;
        i10 = (!c5155q4.m8524i(interfaceC5040a) ? 256 : 128) | i15;
        if ((i10 & 147) == 146) {
        }
        if (i16 == 0) {
        }
        context = (Context) c5155q4.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q4.m8506Y(5004770);
        m8520g = c5155q4.m8520g(context);
        m8497O = c5155q4.m8497O();
        c5112u = C5145l.f20694a;
        if (!m8520g) {
        }
        m8497O = AbstractC3487a.m6308M(context);
        c5155q4.m8525i0(m8497O);
        activity = (Activity) m8497O;
        c5155q4.m8536q(false);
        c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
        InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context), c5155q4);
        InterfaceC5122Z m8606z22 = AbstractC5157r.m8606z(C3355a1.f12085a.m5982d(context), c5155q4);
        C0812O c0812o2 = C0812O.f2913a;
        InterfaceC5122Z m8606z32 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q4);
        c5155q4.m8506Y(5004770);
        if ((i10 & 14) != 4) {
        }
        m8497O2 = c5155q4.m8497O();
        c5112u2 = C5112U.f20651r;
        if (!z10) {
        }
        m8497O2 = AbstractC5157r.m8564S(str, c5112u2);
        c5155q4.m8525i0(m8497O2);
        interfaceC5122Z = (InterfaceC5122Z) m8497O2;
        c5155q4.m8536q(false);
        it = ((List) m8606z6.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        c3374e0 = (C3374e0) obj;
        it2 = ((List) m8606z22.getValue()).iterator();
        while (true) {
            if (!it2.hasNext()) {
            }
        }
        c3395i1 = (C3395i1) obj2;
        String str52 = (String) interfaceC5122Z.getValue();
        c5155q4.m8506Y(5004770);
        m8520g2 = c5155q4.m8520g(str52);
        m8497O3 = c5155q4.m8497O();
        if (!m8520g2) {
        }
        C5136g0 m8564S3 = AbstractC5157r.m8564S(null, c5112u2);
        c5155q4.m8525i0(m8564S3);
        m8497O3 = m8564S3;
        interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
        c5155q4.m8536q(false);
        c5155q4.m8506Y(5004770);
        if ((i10 & 896) != 256) {
        }
        m8497O4 = c5155q4.m8497O();
        if (!z11) {
        }
        m8497O4 = new C3954t1(7, interfaceC5040a);
        c5155q4.m8525i0(m8497O4);
        InterfaceC5040a interfaceC5040a42 = (InterfaceC5040a) m8497O4;
        c5155q4.m8536q(false);
        C2880c2 c2880c22 = C2880c2.f10210a;
        InterfaceC5122Z m8606z42 = AbstractC5157r.m8606z(C2880c2.f10240f, c5155q4);
        InterfaceC5122Z m8606z52 = AbstractC5157r.m8606z(C2880c2.f10252h, c5155q4);
        AbstractC3489c.m6447a(false, interfaceC5040a42, c5155q4, 0, 1);
        C0900B c0900b2 = C0900B.f3255a;
        c5155q4.m8506Y(1849434622);
        m8497O5 = c5155q4.m8497O();
        if (m8497O5 == c5112u) {
        }
        c5155q4.m8536q(false);
        AbstractC5157r.m8576c(c0900b2, (InterfaceC5042c) m8497O5, c5155q4);
        c5155q4.m8506Y(-1633490746);
        m8520g3 = c5155q4.m8520g(c3679c) | c5155q4.m8524i(context);
        m8497O6 = c5155q4.m8497O();
        if (!m8520g3) {
        }
        m8497O6 = new C7824D(null, c3679c, context);
        c5155q4.m8525i0(m8497O6);
        c5155q4.m8536q(false);
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O6, c5155q4, c0900b2);
        if (activity == null) {
        }
        Boolean valueOf5 = Boolean.valueOf(c3679c.m6847i());
        InterfaceC5040a interfaceC5040a52 = interfaceC5040a42;
        Boolean valueOf22 = Boolean.valueOf(z12);
        z13 = z18;
        c5155q4.m8506Y(-1746271574);
        m8524i = c5155q4.m8524i(activity) | c5155q4.m8520g(c3679c) | c5155q4.m8522h(z12);
        m8497O7 = c5155q4.m8497O();
        if (!m8524i) {
        }
        m8497O7 = new C4189t1(activity, c3679c, z12);
        c5155q4.m8525i0(m8497O7);
        boolean z192 = z12;
        c5155q4.m8536q(false);
        AbstractC5157r.m8580e(c0900b2, valueOf5, valueOf22, (InterfaceC5042c) m8497O7, c5155q4);
        c5155q4.m8506Y(-1633490746);
        m8520g4 = c5155q4.m8520g(c3374e0) | c5155q4.m8520g(c3395i1);
        m8497O8 = c5155q4.m8497O();
        if (m8520g4) {
        }
        if (c3374e0 == null) {
        }
        c3679c2 = c3679c;
        if (c3395i1 == null) {
        }
        c5155q4.m8525i0(c7827d2);
        m8497O8 = c7827d2;
        c7827d22 = (C7827D2) m8497O8;
        c5155q4.m8536q(false);
        List list32 = (List) m8606z6.getValue();
        List list42 = (List) m8606z22.getValue();
        c5155q4.m8506Y(-1633490746);
        m8520g5 = c5155q4.m8520g(list32) | c5155q4.m8520g(list42);
        m8497O9 = c5155q4.m8497O();
        if (!m8520g5) {
        }
        m8497O9 = AbstractC12295c.m19510E((List) m8606z6.getValue(), (List) m8606z22.getValue());
        c5155q4.m8525i0(m8497O9);
        list = (List) m8497O9;
        c5155q4.m8536q(false);
        it4 = list.iterator();
        while (true) {
            if (!it4.hasNext()) {
            }
        }
        c3356a2 = (C3356a2) obj3;
        c5155q4.m8506Y(-1633490746);
        m8520g6 = c5155q4.m8520g(c3356a2) | c5155q4.m8520g(list);
        m8497O10 = c5155q4.m8497O();
        if (!m8520g6) {
        }
        if (c3356a2 == null) {
        }
        if (m19511F == null) {
        }
        m8497O10 = m19511F;
        c5155q4.m8525i0(m8497O10);
        List<C3356a2> list52 = (List) m8497O10;
        c5155q4.m8536q(false);
        if (c3356a2 == null) {
        }
        if (c3356a2 == null) {
        }
        c5155q4.m8506Y(1849434622);
        m8497O11 = c5155q4.m8497O();
        if (m8497O11 == c5112u) {
        }
        interfaceC5122Z3 = (InterfaceC5122Z) m8497O11;
        int i172 = 0;
        m8520g7 = c5155q4.m8520g(interfaceC5122Z2) | AbstractC10303E.m16445I(c5155q4, false, -1746271574, interfaceC5122Z);
        m8497O12 = c5155q4.m8497O();
        if (!m8520g7) {
        }
        m8497O12 = new C7814C(interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, i172);
        c5155q4.m8525i0(m8497O12);
        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) m8497O12;
        m16445I = AbstractC10303E.m16445I(c5155q4, false, -1746271574, interfaceC5122Z) | c5155q4.m8520g(interfaceC5122Z2);
        m8497O13 = c5155q4.m8497O();
        if (!m16445I) {
        }
        m8497O13 = new C7814C(interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2, 1);
        c5155q4.m8525i0(m8497O13);
        InterfaceC5042c interfaceC5042c22 = (InterfaceC5042c) m8497O13;
        m7239y = AbstractC4069E1.m7239y(c5155q4, false, 5004770, list52);
        Object m8497O232 = c5155q4.m8497O();
        if (m7239y) {
        }
        ArrayList arrayList32 = new ArrayList();
        while (r7.hasNext()) {
        }
        interfaceC5122Z4 = interfaceC5122Z;
        interfaceC5122Z5 = interfaceC5122Z3;
        c5155q4.m8525i0(arrayList32);
        obj4 = arrayList32;
        List list62 = (List) obj4;
        c5155q4.m8536q(false);
        it5 = list62.iterator();
        i11 = 0;
        while (true) {
            if (it5.hasNext()) {
            }
            i11++;
        }
        if (c7827d22 != null) {
        }
        if (c7827d22 != null) {
        }
        d8 = m12381w0;
        c0799b = null;
        if (c7827d22 != null) {
        }
        c0799b2 = c0799b;
        j8 = 0;
        j9 = 0;
        c5155q4.m8506Y(-1633490746);
        m8524i2 = c5155q4.m8524i(c7827d22) | c5155q4.m8518f(j9);
        m8497O14 = c5155q4.m8497O();
        if (!m8524i2) {
        }
        m8497O14 = new C7858G3(c7827d22, j9, 2);
        c5155q4.m8525i0(m8497O14);
        interfaceC5040a2 = (InterfaceC5040a) m8497O14;
        c5155q4.m8536q(false);
        String str102 = (String) interfaceC5122Z4.getValue();
        long j132 = j9;
        c5155q4.m8506Y(5004770);
        m8520g8 = c5155q4.m8520g(str102);
        m8497O15 = c5155q4.m8497O();
        if (!m8520g8) {
        }
        m8497O15 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
        c5155q4.m8525i0(m8497O15);
        interfaceC5122Z8 = (InterfaceC5122Z) m8497O15;
        c5155q4.m8536q(false);
        String str112 = (String) interfaceC5122Z4.getValue();
        Boolean bool3 = (Boolean) m8606z52.getValue();
        bool3.getClass();
        Boolean bool22 = (Boolean) interfaceC5122Z5.getValue();
        bool22.getClass();
        Object[] objArr2 = {str112, c7827d22, bool3, bool22};
        c5155q4.m8506Y(-1224400529);
        m8520g9 = c5155q4.m8520g(m8606z52) | c5155q4.m8520g(interfaceC5122Z8) | c5155q4.m8520g(interfaceC5040a2);
        m8497O16 = c5155q4.m8497O();
        if (m8520g9) {
        }
        interfaceC5122Z9 = interfaceC5122Z8;
        interfaceC5040a3 = interfaceC5040a2;
        m8497O16 = new C7834E(interfaceC5040a3, m8606z52, interfaceC5122Z5, interfaceC5122Z9, null);
        c5155q4.m8525i0(m8497O16);
        c5155q4.m8536q(false);
        AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O16, c5155q4);
        c5155q4.m8506Y(1849434622);
        m8497O17 = c5155q4.m8497O();
        if (m8497O17 == c5112u) {
        }
        C5132e0 c5132e02 = (C5132e0) m8497O17;
        m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
        if (m507h == c5112u) {
        }
        interfaceC5122Z10 = (InterfaceC5122Z) m507h;
        m507h2 = AbstractC0203L.m507h(1849434622, c5155q4, false);
        if (m507h2 == c5112u) {
        }
        C5130d0 c5130d02 = (C5130d0) m507h2;
        m507h3 = AbstractC0203L.m507h(1849434622, c5155q4, false);
        if (m507h3 == c5112u) {
        }
        Set set22 = (Set) m507h3;
        c5155q4.m8536q(false);
        if (c7827d22 != null) {
        }
        c5155q4.m8506Y(-1633490746);
        int i192 = i10 & 112;
        m8524i3 = (i192 != 32) | c5155q4.m8524i(c7827d22);
        m8497O18 = c5155q4.m8497O();
        if (m8524i3) {
        }
        interfaceC5122Z11 = interfaceC5122Z10;
        z14 = z13;
        m8497O18 = new C7942P(z14, c7827d22, null);
        c5155q4.m8525i0(m8497O18);
        c5155q4.m8536q(false);
        InterfaceC5122Z m8571Z5 = AbstractC5157r.m8571Z((Integer) AbstractC5157r.m8567V(null, valueOf3, (InterfaceC5044e) m8497O18, c5155q4, 6).getValue(), c5155q4);
        InterfaceC5122Z m8571Z22 = AbstractC5157r.m8571Z(c7827d22 == null ? c7827d22.f32078c : null, c5155q4);
        InterfaceC5122Z interfaceC5122Z152 = interfaceC5122Z7;
        InterfaceC5122Z m8571Z32 = AbstractC5157r.m8571Z(m19513H, c5155q4);
        InterfaceC5122Z m8571Z42 = AbstractC5157r.m8571Z(c7827d22 == null ? c7827d22.f32076a.getUrl() : null, c5155q4);
        c5155q4.m8506Y(1849434622);
        m8497O19 = c5155q4.m8497O();
        if (m8497O19 == c5112u) {
        }
        interfaceC5122Z12 = (InterfaceC5122Z) m8497O19;
        c5155q4.m8536q(false);
        m8497O20 = c5155q4.m8497O();
        if (m8497O20 == c5112u) {
        }
        C10207e c10207e2 = ((C5171y) m8497O20).f20858m;
        String str122 = (String) interfaceC5122Z4.getValue();
        c5155q4.m8506Y(5004770);
        m8520g10 = c5155q4.m8520g(str122);
        m8497O21 = c5155q4.m8497O();
        if (!m8520g10) {
        }
        C5136g0 m8564S22 = AbstractC5157r.m8564S(null, c5112u2);
        c5155q4.m8525i0(m8564S22);
        m8497O21 = m8564S22;
        InterfaceC5122Z interfaceC5122Z162 = (InterfaceC5122Z) m8497O21;
        c5155q4.m8536q(false);
        String str132 = (String) interfaceC5122Z4.getValue();
        c5155q4.m8506Y(5004770);
        m8520g11 = c5155q4.m8520g(str132);
        m8497O22 = c5155q4.m8497O();
        if (!m8520g11) {
        }
        m8497O22 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
        c5155q4.m8525i0(m8497O22);
        InterfaceC5122Z interfaceC5122Z172 = (InterfaceC5122Z) m8497O22;
        c5155q4.m8536q(false);
        boolean z202 = z14;
        C0799B c0799b42 = c0799b2;
        c3679c4 = c3679c2;
        AbstractC6456k.m11124f(activity, !z192, ((Boolean) interfaceC5122Z12.getValue()).booleanValue(), c3679c2.m6847i(), c5155q4, 0);
        C7735n c7735n22 = C7735n.f31624m;
        FillElement fillElement2 = AbstractC6079e.f24408c;
        long j142 = C10548x.f44714b;
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(fillElement2, j142, AbstractC10513V.f44630a);
        C7730i c7730i22 = C7723b.f31599m;
        C3356a2 c3356a232 = m19513H;
        InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i22, false);
        i13 = c5155q4.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q4.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q4, m10176b2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q4.m8513c0();
        if (c5155q4.f20739O) {
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m587e2);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n2);
        C1386i c1386i2 = C1390k.f4896g;
        if (!c5155q4.f20739O) {
        }
        AbstractC10303E.m16437A(i13, c5155q4, i13, c1386i2);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c2);
        C6076b c6076b2 = C6076b.f24403a;
        if (((C3172c) interfaceC5122Z2.getValue()) == null) {
        }
        z15 = z202;
        interfaceC5122Z13 = interfaceC5122Z2;
        str2 = null;
        i14 = 10;
        if (c3374e0 != null) {
        }
        c5155q4.m8506Y(-190487918);
        if (((Boolean) interfaceC5122Z12.getValue()).booleanValue()) {
        }
        c7827d23 = c7827d22;
        c7735n = c7735n22;
        c7730i = c7730i22;
        z16 = false;
        c5155q2 = c5155q4;
        c5155q2.m8536q(z16);
        c5155q2.m8506Y(-190459095);
        if (c7827d23 != null) {
        }
        C5155q c5155q522 = c5155q2;
        if (((C3172c) interfaceC5122Z13.getValue()) == null) {
        }
        C3693q m6858c22 = AbstractC3692p.m6858c(c5155q2);
        C4224C0 m6866h22 = m6858c22.m6866h(AbstractC4362g2.m7474i(c5155q2));
        InterfaceC7738q mo590a22 = c6076b2.mo590a(c7735n, c7730i);
        c5155q2.m8506Y(-190438773);
        if (c3679c4.m6847i()) {
        }
        c5155q2.m8536q(z16);
        C5155q c5155q622 = c5155q2;
        AbstractC4362g2.m7468c(interfaceC5040a52, AbstractC3692p.m6856a(AbstractC6075a.m10197h(AbstractC0220b.m551m(mo590a22.mo483j(interfaceC7738q)), 8), m6858c22, AbstractC1523g.f5359a, 0.0f, c5155q2, 0, 4), false, m6866h22, AbstractC6929b.m12224b(-412645392, new C3846X0(m6858c22, 5), c5155q2), c5155q622, 196608, 20);
        c5155q522 = c5155q622;
        c5155q522.m8536q(z16);
        c5155q522.m8536q(true);
        z17 = z15;
        c5155q3 = c5155q522;
        m8541v = c5155q3.m8541v();
        if (m8541v == null) {
        }
    }

    /* renamed from: d */
    public static final void m11779d(String str, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(str, "text");
        c5155q.m8509a0(-1935152576);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC9778V1.m15964z(C7735n.f31624m, c9180u6, 6, c9180u6.f38628i, c9180u6.f38629j, false, false, 192), 9, 5), c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, AbstractC9820Z7.f41708g, c5155q, i9 & 14, 1575936, 57336);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 9, str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x052c, code lost:
    
        if (r0 != false) goto L216;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0801  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0364  */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r46v0, types: [W.q] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11780e(final C9181U7 c9181u7, final int i8, C5155q c5155q, int i9) {
        boolean z8;
        int i10;
        int i11;
        C5130d0 c5130d0;
        Object obj;
        Set set;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5122Z interfaceC5122Z2;
        C9180U6 c9180u6;
        int i12;
        C9071I4 c9071i4;
        InterfaceC5122Z interfaceC5122Z3;
        ?? r18;
        EnumC9062H4 enumC9062H4;
        int i13;
        int i14;
        int i15;
        Integer num;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        boolean z9;
        C5130d0 c5130d02;
        InterfaceC5122Z interfaceC5122Z6;
        C9132P2 c9132p2;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        Object obj3;
        boolean z10;
        InterfaceC5122Z interfaceC5122Z9;
        C9132P2 c9132p22;
        boolean m8520g;
        Object m8497O;
        List list;
        boolean m8520g2;
        Object m8497O2;
        List list2;
        Integer valueOf;
        C9295g7 c9295g7;
        Integer num2;
        Integer num3;
        Integer num4;
        InterfaceC5122Z interfaceC5122Z10;
        Integer num5;
        final C5130d0 c5130d03;
        Object[] objArr;
        int i16;
        boolean m8520g3;
        Object m8497O3;
        InterfaceC5122Z interfaceC5122Z11;
        List list3;
        Object[] objArr2;
        InterfaceC5122Z interfaceC5122Z12;
        C9295g7 c9295g72;
        boolean z11;
        int i17;
        C9132P2 c9132p23;
        boolean m8520g4;
        Object m8497O4;
        final List<List> list4;
        boolean m8516e;
        Object m8497O5;
        Integer num6;
        int i18;
        boolean z12;
        final int m6301E;
        boolean m8520g5;
        Object m8497O6;
        String obj4;
        C5130d0 c5130d04;
        Object obj5;
        boolean z13;
        List m2317c1;
        boolean m8520g6;
        Object m8497O7;
        C5155q c5155q2;
        C9181U7 c9181u72;
        int i19;
        Object obj6;
        boolean z14;
        Integer valueOf2;
        c5155q.m8509a0(-801381274);
        int i20 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8516e(i8) ? 32 : 16);
        if ((i20 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            i19 = i8;
        } else {
            C9132P2 m15345m = c9181u7.f38640b.m15345m(i8);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9915k(c9181u7, i8, i9, 11);
                    return;
                }
                return;
            }
            C9180U6 c9180u62 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            EnumC9062H4 enumC9062H42 = EnumC9062H4.f37940u;
            EnumC9062H4 enumC9062H43 = c9181u7.f38639a;
            boolean z15 = enumC9062H43 == enumC9062H42;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q);
            c5155q.m8506Y(5004770);
            int i21 = i20 & 112;
            boolean z16 = i21 == 32;
            Object m8497O8 = c5155q.m8497O();
            Object obj7 = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (z16 || m8497O8 == obj7) {
                m8497O8 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O8);
            }
            InterfaceC5122Z interfaceC5122Z13 = (InterfaceC5122Z) m8497O8;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z17 = i21 == 32;
            Object m8497O9 = c5155q.m8497O();
            if (z17 || m8497O9 == obj7) {
                m8497O9 = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
                c5155q.m8525i0(m8497O9);
            }
            InterfaceC5122Z interfaceC5122Z14 = (InterfaceC5122Z) m8497O9;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z18 = i21 == 32;
            Object m8497O10 = c5155q.m8497O();
            if (z18 || m8497O10 == obj7) {
                m8497O10 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O10);
            }
            InterfaceC5122Z interfaceC5122Z15 = (InterfaceC5122Z) m8497O10;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            boolean z19 = i21 == 32;
            Object m8497O11 = c5155q.m8497O();
            if (z19 || m8497O11 == obj7) {
                z8 = false;
                m8497O11 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O11);
            } else {
                z8 = false;
            }
            C5130d0 c5130d05 = (C5130d0) m8497O11;
            c5155q.m8536q(z8);
            c5155q.m8506Y(5004770);
            boolean z20 = i21 == 32;
            Object m8497O12 = c5155q.m8497O();
            if (z20 || m8497O12 == obj7) {
                m8497O12 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O12);
            }
            InterfaceC5122Z interfaceC5122Z16 = (InterfaceC5122Z) m8497O12;
            c5155q.m8536q(false);
            C9071I4 c9071i42 = c9181u7.f38641c;
            C9295g7 c9295g73 = (C9295g7) c9071i42.f37998f.get(Integer.valueOf(i8));
            int i22 = c9295g73 != null ? c9295g73.f39192a : 1;
            if (z15) {
                C9443w5 c9443w5 = C9443w5.f39873a;
                i10 = ((Number) C9443w5.m15665g(i22).f3268m).intValue();
            } else {
                i10 = 1;
            }
            Set m15216o = z15 ? c9071i42.m15216o(i8) : C1120B.f3914m;
            int i23 = i10;
            c5155q.m8506Y(5004770);
            boolean z21 = i21 == 32;
            Object m8497O13 = c5155q.m8497O();
            if (z21 || m8497O13 == obj7) {
                m8497O13 = AbstractC5157r.m8562Q(i23);
                c5155q.m8525i0(m8497O13);
            }
            C5130d0 c5130d06 = (C5130d0) m8497O13;
            c5155q.m8536q(false);
            int m8389f = c5130d06.m8389f();
            c5155q.m8506Y(-1633490746);
            boolean m8516e2 = c5155q.m8516e(m8389f) | (i21 == 32);
            Object m8497O14 = c5155q.m8497O();
            C1157z c1157z = C1157z.f3959m;
            if (m8516e2 || m8497O14 == obj7) {
                m8497O14 = AbstractC5157r.m8564S(c1157z, c5112u);
                c5155q.m8525i0(m8497O14);
            }
            InterfaceC5122Z interfaceC5122Z17 = (InterfaceC5122Z) m8497O14;
            c5155q.m8536q(false);
            int m8389f2 = c5130d06.m8389f();
            c5155q.m8506Y(-1633490746);
            boolean m8516e3 = c5155q.m8516e(m8389f2) | (i21 == 32);
            Object m8497O15 = c5155q.m8497O();
            if (m8516e3 || m8497O15 == obj7) {
                m8497O15 = AbstractC5157r.m8564S(Boolean.valueOf(z15), c5112u);
                c5155q.m8525i0(m8497O15);
            }
            InterfaceC5122Z interfaceC5122Z18 = (InterfaceC5122Z) m8497O15;
            c5155q.m8536q(false);
            int m8389f3 = c5130d06.m8389f();
            c5155q.m8506Y(-1633490746);
            boolean m8516e4 = c5155q.m8516e(m8389f3) | (i21 == 32);
            Object m8497O16 = c5155q.m8497O();
            if (m8516e4 || m8497O16 == obj7) {
                m8497O16 = AbstractC5157r.m8564S("", c5112u);
                c5155q.m8525i0(m8497O16);
            }
            final InterfaceC5122Z interfaceC5122Z19 = (InterfaceC5122Z) m8497O16;
            c5155q.m8536q(false);
            Integer valueOf3 = Integer.valueOf(i8);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d05, c5155q, -1224400529);
            boolean m8520g7 = c5155q.m8520g(interfaceC5122Z14) | c5155q.m8520g(interfaceC5122Z15) | c5155q.m8520g(interfaceC5122Z13);
            int i24 = i20 & 14;
            boolean m8520g8 = m8520g7 | (i24 == 4) | c5155q.m8520g(m15345m) | c5155q.m8522h(z15) | (i21 == 32) | c5155q.m8520g(c5130d06);
            Object m8497O17 = c5155q.m8497O();
            if (m8520g8 || m8497O17 == obj7) {
                i11 = 1;
                c5130d0 = c5130d05;
                obj = obj7;
                set = m15216o;
                boolean z22 = z15;
                interfaceC5122Z = m8606z;
                interfaceC5122Z2 = interfaceC5122Z16;
                c9180u6 = c9180u62;
                i12 = i23;
                c9071i4 = c9071i42;
                interfaceC5122Z3 = interfaceC5122Z14;
                r18 = null;
                enumC9062H4 = enumC9062H43;
                i13 = i24;
                i14 = i21;
                i15 = -1224400529;
                num = valueOf3;
                interfaceC5122Z4 = interfaceC5122Z15;
                interfaceC5122Z5 = interfaceC5122Z18;
                m8497O17 = new C9630E5(c9181u7, m15345m, interfaceC5122Z3, interfaceC5122Z4, z22, i8, c5130d06, interfaceC5122Z13, null);
                z9 = z22;
                c5130d02 = c5130d06;
                interfaceC5122Z6 = interfaceC5122Z13;
                c9132p2 = m15345m;
                c5155q.m8525i0(m8497O17);
            } else {
                c5130d0 = c5130d05;
                set = m15216o;
                obj = obj7;
                interfaceC5122Z = m8606z;
                interfaceC5122Z2 = interfaceC5122Z16;
                c9180u6 = c9180u62;
                i12 = i23;
                c9071i4 = c9071i42;
                interfaceC5122Z6 = interfaceC5122Z13;
                interfaceC5122Z3 = interfaceC5122Z14;
                r18 = null;
                i11 = 1;
                c5130d02 = c5130d06;
                z9 = z15;
                enumC9062H4 = enumC9062H43;
                i13 = i24;
                i14 = i21;
                i15 = -1224400529;
                num = valueOf3;
                c9132p2 = m15345m;
                interfaceC5122Z4 = interfaceC5122Z15;
                interfaceC5122Z5 = interfaceC5122Z18;
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(num, m7229o, (InterfaceC5044e) m8497O17, c5155q);
            Boolean valueOf4 = Boolean.valueOf(z9);
            Integer valueOf5 = Integer.valueOf(i8);
            Integer valueOf6 = Integer.valueOf(c5130d02.m8389f());
            Integer valueOf7 = Integer.valueOf(c5130d0.m8389f());
            Object[] objArr3 = new Object[4];
            objArr3[0] = valueOf4;
            objArr3[i11] = valueOf5;
            objArr3[2] = valueOf6;
            objArr3[3] = valueOf7;
            c5155q.m8506Y(i15);
            int i25 = i14;
            boolean m8522h = c5155q.m8522h(z9) | c5155q.m8520g(interfaceC5122Z5) | c5155q.m8520g(interfaceC5122Z17) | c5155q.m8520g(interfaceC5122Z4) | (i25 == 32) | c5155q.m8520g(c5130d02);
            Object m8497O18 = c5155q.m8497O();
            if (m8522h) {
                obj2 = obj;
            } else {
                Object obj8 = obj;
                if (m8497O18 == obj8) {
                    obj2 = obj8;
                } else {
                    z10 = z9;
                    interfaceC5122Z9 = interfaceC5122Z17;
                    interfaceC5122Z7 = interfaceC5122Z5;
                    obj3 = obj8;
                    interfaceC5122Z8 = interfaceC5122Z3;
                    c5155q.m8536q(false);
                    AbstractC5157r.m8590j(objArr3, (InterfaceC5044e) m8497O18, c5155q);
                    C9223Z4 c9223z4 = (C9223Z4) interfaceC5122Z6.getValue();
                    c9132p22 = c9223z4 == null ? c9223z4.f38871a : c9132p2;
                    C9223Z4 c9223z42 = (C9223Z4) interfaceC5122Z6.getValue();
                    Object obj9 = c9223z42 == null ? c9223z42.f38874d : r18;
                    EnumC2941u enumC2941u = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(obj9) | c5155q.m8516e(enumC2941u.ordinal());
                    m8497O = c5155q.m8497O();
                    if (!m8520g || m8497O == obj3) {
                        C9223Z4 c9223z43 = (C9223Z4) interfaceC5122Z6.getValue();
                        C1157z c1157z2 = c9223z43 == null ? c9223z43.f38874d : r18;
                        List m2324j1 = AbstractC1147p.m2324j1(c1157z2 != null ? c1157z : c1157z2, new C9661I0(8));
                        if (((EnumC2941u) interfaceC5122Z.getValue()) == EnumC2941u.f10624p) {
                            m2324j1 = AbstractC1147p.m2291C0(m2324j1);
                        }
                        m8497O = m2324j1;
                        c5155q.m8525i0(m8497O);
                    }
                    list = (List) m8497O;
                    c5155q.m8536q(false);
                    List list5 = (List) interfaceC5122Z9.getValue();
                    EnumC2941u enumC2941u2 = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q.m8506Y(-1633490746);
                    m8520g2 = c5155q.m8520g(list5) | c5155q.m8516e(enumC2941u2.ordinal());
                    m8497O2 = c5155q.m8497O();
                    if (!m8520g2 || m8497O2 == obj3) {
                        List m2324j12 = AbstractC1147p.m2324j1((List) interfaceC5122Z9.getValue(), new C9661I0(9));
                        if (((EnumC2941u) interfaceC5122Z.getValue()) == EnumC2941u.f10624p) {
                            m2324j12 = AbstractC1147p.m2291C0(m2324j12);
                        }
                        m8497O2 = m2324j12;
                        c5155q.m8525i0(m8497O2);
                    }
                    list2 = (List) m8497O2;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1328160086);
                    if (z10) {
                        valueOf = Integer.valueOf(i11);
                    } else {
                        C1155x m2292D0 = AbstractC1147p.m2292D0((List) interfaceC5122Z9.getValue());
                        c5155q.m8506Y(1849434622);
                        Object m8497O19 = c5155q.m8497O();
                        if (m8497O19 == obj3) {
                            m8497O19 = new C9894h5(1);
                            c5155q.m8525i0(m8497O19);
                        }
                        c5155q.m8536q(false);
                        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(m2292D0, (InterfaceC5042c) m8497O19));
                        if (c6897h.hasNext()) {
                            valueOf2 = Integer.valueOf(((C9243b5) c6897h.next()).f38964a);
                            while (c6897h.hasNext()) {
                                Integer valueOf8 = Integer.valueOf(((C9243b5) c6897h.next()).f38964a);
                                if (valueOf2.compareTo(valueOf8) > 0) {
                                    valueOf2 = valueOf8;
                                }
                            }
                        } else {
                            valueOf2 = r18;
                        }
                        if (valueOf2 != null) {
                            int intValue = valueOf2.intValue();
                            C9443w5 c9443w52 = C9443w5.f39873a;
                            valueOf = Integer.valueOf(C9443w5.m15666i(c5130d02.m8389f(), intValue));
                        } else {
                            valueOf = r18;
                        }
                    }
                    c5155q.m8536q(false);
                    c9295g7 = (C9295g7) c9071i4.f37998f.get(Integer.valueOf(i8));
                    if (c9295g7 == null) {
                        int i26 = c9295g7.f39192a;
                        num3 = Integer.valueOf(i26);
                        if (z10) {
                            C9443w5 c9443w53 = C9443w5.f39873a;
                            C0911j m15665g = C9443w5.m15665g(i26);
                            int intValue2 = ((Number) m15665g.f3268m).intValue();
                            int intValue3 = ((Number) m15665g.f3269n).intValue();
                            num2 = valueOf;
                            if (intValue2 == c5130d02.m8389f()) {
                                Iterator it = ((List) interfaceC5122Z9.getValue()).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj6 = r18;
                                        break;
                                    }
                                    obj6 = it.next();
                                    Iterator it2 = it;
                                    if (((C9243b5) obj6).f38964a == intValue3) {
                                        break;
                                    } else {
                                        it = it2;
                                    }
                                }
                                C9243b5 c9243b5 = (C9243b5) obj6;
                                if (c9243b5 != null) {
                                    LocalDate m15191v = AbstractC9053G4.m15191v(c9243b5.f38967d);
                                    z14 = AbstractC5444k.m9023c(m15191v != null ? Boolean.valueOf(m15191v.isAfter(LocalDate.now())) : r18, Boolean.TRUE);
                                } else {
                                    z14 = false;
                                }
                                boolean z23 = z14;
                            }
                        } else {
                            num2 = valueOf;
                        }
                    } else {
                        num2 = valueOf;
                    }
                    num3 = r18;
                    if (num3 == null) {
                        num3 = num2;
                    }
                    boolean z24 = c9132p22.f38368s;
                    num4 = z24 ? num3 : r18;
                    C9117N5 c9117n5 = C9117N5.f38291a;
                    int m8389f4 = C9117N5.f38300j.m8389f();
                    if (num4 != null) {
                        C9443w5 c9443w54 = C9443w5.f39873a;
                        interfaceC5122Z10 = interfaceC5122Z9;
                        num5 = z10 && !z24 && c9132p22.f38355f > 0 && ((Boolean) interfaceC5122Z7.getValue()).booleanValue() ? Integer.valueOf(C9443w5.m15666i(c5130d02.m8389f(), 1)) : r18;
                    } else {
                        interfaceC5122Z10 = interfaceC5122Z9;
                        num5 = num4;
                    }
                    c5155q.m8506Y(-1328127847);
                    if (num5 != null) {
                        AbstractC8276x5.m13834h0(c5155q);
                    }
                    c5155q.m8536q(false);
                    c5130d03 = c5130d02;
                    objArr = new Object[]{enumC9062H4, Integer.valueOf(i8), num5, Integer.valueOf(m8389f4)};
                    c5155q.m8506Y(-1224400529);
                    i16 = i13;
                    m8520g3 = (i16 != 4) | c5155q.m8520g(num5) | (i25 != 32) | c5155q.m8520g(c9295g7) | c5155q.m8520g(c9132p22);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g3 || m8497O3 == obj3) {
                        interfaceC5122Z11 = interfaceC5122Z4;
                        list3 = list;
                        objArr2 = objArr;
                        interfaceC5122Z12 = interfaceC5122Z7;
                        c9295g72 = c9295g7;
                        z11 = z10;
                        i17 = i16;
                        C9648G5 c9648g5 = new C9648G5(num5, c9181u7, i8, c9295g72, c9132p22, null);
                        c9132p23 = c9132p22;
                        c5155q.m8525i0(c9648g5);
                        m8497O3 = c9648g5;
                    } else {
                        interfaceC5122Z11 = interfaceC5122Z4;
                        c9132p23 = c9132p22;
                        list3 = list;
                        objArr2 = objArr;
                        interfaceC5122Z12 = interfaceC5122Z7;
                        c9295g72 = c9295g7;
                        z11 = z10;
                        i17 = i16;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O3, c5155q);
                    c5155q.m8506Y(5004770);
                    m8520g4 = c5155q.m8520g(list2);
                    m8497O4 = c5155q.m8497O();
                    if (!m8520g4 || m8497O4 == obj3) {
                        m8497O4 = AbstractC1147p.m2293E0(list2, 100);
                        c5155q.m8525i0(m8497O4);
                    }
                    list4 = (List) m8497O4;
                    c5155q.m8536q(false);
                    int m8389f5 = c5130d03.m8389f();
                    int size = ((List) interfaceC5122Z10.getValue()).size();
                    EnumC2941u enumC2941u3 = (EnumC2941u) interfaceC5122Z.getValue();
                    c5155q.m8506Y(-1224400529);
                    m8516e = c5155q.m8516e(m8389f5) | (i25 != 32) | c5155q.m8516e(size) | c5155q.m8516e(enumC2941u3.ordinal());
                    m8497O5 = c5155q.m8497O();
                    if (!m8516e || m8497O5 == obj3) {
                        if (c5130d03.m8389f() != i12) {
                            C9443w5 c9443w55 = C9443w5.f39873a;
                            num6 = (Integer) C9443w5.m15665g(i22).f3269n;
                        } else {
                            num6 = r18;
                        }
                        if (num6 != null) {
                            int intValue4 = num6.intValue();
                            int i27 = 0;
                            for (List list6 : list4) {
                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                    Iterator it3 = list6.iterator();
                                    while (it3.hasNext()) {
                                        if (((C9243b5) it3.next()).f38964a == intValue4) {
                                            z12 = true;
                                            break;
                                        }
                                    }
                                }
                                z12 = false;
                                if (z12) {
                                    i18 = i27;
                                    break;
                                }
                                i27++;
                            }
                        }
                        i18 = -1;
                        if (i18 < 0) {
                            i18 = 0;
                        }
                        m8497O5 = AbstractC5157r.m8562Q(i18);
                        c5155q.m8525i0(m8497O5);
                    }
                    C5130d0 c5130d07 = (C5130d0) m8497O5;
                    c5155q.m8536q(false);
                    int m8389f6 = c5130d07.m8389f();
                    int size2 = list4.size() - 1;
                    m6301E = AbstractC3487a.m6301E(m8389f6, 0, size2 >= 0 ? 0 : size2);
                    String str = (String) interfaceC5122Z19.getValue();
                    c5155q.m8506Y(-1746271574);
                    m8520g5 = c5155q.m8520g(str) | c5155q.m8520g(list2) | c5155q.m8516e(m6301E);
                    m8497O6 = c5155q.m8497O();
                    if (!m8520g5 || m8497O6 == obj3) {
                        obj4 = AbstractC7049p.m12333E1((String) interfaceC5122Z19.getValue()).toString();
                        if (AbstractC7049p.m12354c1(obj4)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it4 = list2.iterator();
                            while (it4.hasNext()) {
                                Object next = it4.next();
                                Iterator it5 = it4;
                                C9243b5 c9243b52 = (C9243b5) next;
                                Object obj10 = obj3;
                                C5130d0 c5130d08 = c5130d07;
                                if (AbstractC7056w.m12391I0(String.valueOf(c9243b52.f38964a), obj4, true) || AbstractC7049p.m12340O0(c9243b52.f38965b, obj4, true)) {
                                    arrayList.add(next);
                                }
                                it4 = it5;
                                c5130d07 = c5130d08;
                                obj3 = obj10;
                            }
                            c5130d04 = c5130d07;
                            obj5 = obj3;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            int size3 = arrayList.size();
                            int i28 = 0;
                            while (i28 < size3) {
                                int i29 = size3;
                                Object obj11 = arrayList.get(i28);
                                ArrayList arrayList4 = arrayList;
                                int i30 = i28 + 1;
                                if (AbstractC7056w.m12391I0(String.valueOf(((C9243b5) obj11).f38964a), obj4, true)) {
                                    arrayList2.add(obj11);
                                } else {
                                    arrayList3.add(obj11);
                                }
                                size3 = i29;
                                arrayList = arrayList4;
                                i28 = i30;
                            }
                            z13 = true;
                            m2317c1 = AbstractC1147p.m2317c1(arrayList2, arrayList3);
                        } else {
                            List list7 = (List) AbstractC1147p.m2302N0(m6301E, list4);
                            c5130d04 = c5130d07;
                            if (list7 == null) {
                                obj5 = obj3;
                                m2317c1 = c1157z;
                            } else {
                                m2317c1 = list7;
                                obj5 = obj3;
                            }
                            z13 = true;
                        }
                        c5155q.m8525i0(m2317c1);
                        m8497O6 = m2317c1;
                    } else {
                        c5130d04 = c5130d07;
                        obj5 = obj3;
                        z13 = true;
                    }
                    final List list8 = (List) m8497O6;
                    c5155q.m8536q(false);
                    FillElement fillElement = AbstractC6079e.f24408c;
                    WeakHashMap weakHashMap = C0194G0.f664w;
                    InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
                    C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 30, 7);
                    C0230g m577h = AbstractC0240l.m577h(10);
                    c5155q.m8506Y(-1224400529);
                    boolean z25 = i17 != 4;
                    final C9180U6 c9180u63 = c9180u6;
                    boolean m8520g9 = z25 | c5155q.m8520g(c9132p23) | c5155q.m8520g(c9180u63) | c5155q.m8520g(c9295g72) | c5155q.m8520g(num4);
                    if (i25 != 32) {
                        z13 = false;
                    }
                    final InterfaceC5122Z interfaceC5122Z20 = interfaceC5122Z2;
                    final InterfaceC5122Z interfaceC5122Z21 = interfaceC5122Z11;
                    final C5130d0 c5130d09 = c5130d0;
                    boolean m8520g10 = m8520g9 | z13 | c5155q.m8520g(interfaceC5122Z20) | c5155q.m8520g(interfaceC5122Z6) | c5155q.m8520g(interfaceC5122Z8) | c5155q.m8520g(interfaceC5122Z21) | c5155q.m8520g(c5130d09);
                    final boolean z26 = z11;
                    final InterfaceC5122Z interfaceC5122Z22 = interfaceC5122Z;
                    final C9132P2 c9132p24 = c9132p23;
                    final List list9 = list3;
                    boolean m8522h2 = m8520g10 | c5155q.m8522h(z26) | c5155q.m8520g(interfaceC5122Z22) | c5155q.m8524i(list9) | c5155q.m8520g(c5130d03);
                    final InterfaceC5122Z interfaceC5122Z23 = interfaceC5122Z12;
                    m8520g6 = m8522h2 | c5155q.m8520g(interfaceC5122Z23) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z19) | c5155q.m8524i(list8) | c5155q.m8524i(list4) | c5155q.m8516e(m6301E) | c5155q.m8520g(c5130d04) | c5155q.m8524i(set);
                    m8497O7 = c5155q.m8497O();
                    if (!m8520g6 || m8497O7 == obj5) {
                        final InterfaceC5122Z interfaceC5122Z24 = interfaceC5122Z6;
                        final Integer num7 = num4;
                        final InterfaceC5122Z interfaceC5122Z25 = interfaceC5122Z8;
                        final C5130d0 c5130d010 = c5130d04;
                        final InterfaceC5122Z interfaceC5122Z26 = interfaceC5122Z10;
                        final Set set2 = set;
                        final C9295g7 c9295g74 = c9295g72;
                        m8497O7 = new InterfaceC5042c() { // from class: l5.D5
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            public final Object mo350c(Object obj12) {
                                C9223Z4 c9223z44;
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj12;
                                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                C9181U7 c9181u73 = c9181u7;
                                C9132P2 c9132p25 = C9132P2.this;
                                AbstractC0203L.m501b(interfaceC0425y, "hero", new C6928a(new C9749S(c9181u73, c9132p25, 5), true, -203581446), 2);
                                C9295g7 c9295g75 = c9295g74;
                                Integer num8 = num7;
                                C9180U6 c9180u64 = c9180u63;
                                int i31 = i8;
                                AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C7245b(c9132p25, c9180u64, c9181u73, i31, c9295g75, num8), true, -2101776399), 2);
                                if (!AbstractC7049p.m12354c1(c9132p25.f38363n)) {
                                    AbstractC0203L.m501b(interfaceC0425y, "about", new C6928a(new C9701M4(c9132p25, interfaceC5122Z20, 1), true, 1874487061), 2);
                                }
                                InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z24;
                                C9223Z4 c9223z45 = (C9223Z4) interfaceC5122Z27.getValue();
                                if (c9223z45 != null) {
                                    List list10 = c9223z45.f38875e;
                                    if (list10.isEmpty()) {
                                        list10 = null;
                                    }
                                    if (list10 != null) {
                                        AbstractC0203L.m501b(interfaceC0425y, "cast", new C6928a(new C9710N4(list10, 1, c9181u73), true, -75670169), 2);
                                    }
                                }
                                if (((Boolean) interfaceC5122Z25.getValue()).booleanValue()) {
                                    AbstractC0203L.m501b(interfaceC0425y, "loading", new C6928a(new C9669J(14, c9180u64), true, 2057233484), 2);
                                }
                                InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z21;
                                if (((String) interfaceC5122Z28.getValue()) != null) {
                                    AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9678K(c9180u64, c5130d09, interfaceC5122Z28, 1), true, -1514443379), 2);
                                }
                                if (z26 && (c9223z44 = (C9223Z4) interfaceC5122Z27.getValue()) != null && (!((Collection) c9223z44.f38874d).isEmpty())) {
                                    AbstractC0203L.m501b(interfaceC0425y, "seasons-title", new C6928a(new C7206H0(11, interfaceC5122Z27), true, -791152946), 2);
                                    AbstractC0203L.m501b(interfaceC0425y, "content-order", new C6928a(new C7206H0(12, interfaceC5122Z22), true, 437556293), 2);
                                    List list11 = list9;
                                    C5130d0 c5130d011 = c5130d03;
                                    AbstractC0203L.m501b(interfaceC0425y, "seasons", new C6928a(new C9956o4(1, c5130d011, list11), true, 686834694), 2);
                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episodes-title-"), new C6928a(new C3933p0(18, c5130d011), true, 936113095), 2);
                                    if (((Boolean) interfaceC5122Z23.getValue()).booleanValue()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "episodes-loading", new C6928a(new C9669J(13, c9180u64), true, 2093479273), 2);
                                    }
                                    int size4 = ((List) interfaceC5122Z26.getValue()).size();
                                    InterfaceC5122Z interfaceC5122Z29 = interfaceC5122Z19;
                                    List list12 = list8;
                                    if (size4 > 12) {
                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-search-"), new C6928a(new C10007u1(2, interfaceC5122Z29, list12), true, -1979754464), 2);
                                    }
                                    List list13 = list4;
                                    if (list13.size() > 1 && AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue())) {
                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-ranges-"), new C6928a(new C9619D3(list13, c9180u64, m6301E, c5130d010, 1), true, -1730476063), 2);
                                    }
                                    if (!AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue()) && list12.isEmpty()) {
                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-empty-search-"), new C6928a(new C9696M(4, interfaceC5122Z29, c9180u64), true, -1481197662), 2);
                                    }
                                    interfaceC0425y.mo988c(list12.size(), new C8382d(new C4564h(c5130d011, 9), 26, list12), new C9647G4(6, list12), new C6928a(new C9666I5(list12, c9132p25, c9181u73, i31, c9180u64, c5130d011, set2), true, -632812321));
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q2 = c5155q;
                        c9181u72 = c9181u7;
                        i19 = i8;
                        c5155q2.m8525i0(m8497O7);
                    } else {
                        c9181u72 = c9181u7;
                        i19 = i8;
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(false);
                    AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O7, c5155q2, 24960, 234);
                }
            }
            InterfaceC5122Z interfaceC5122Z27 = interfaceC5122Z5;
            interfaceC5122Z8 = interfaceC5122Z3;
            Object obj12 = obj2;
            InterfaceC5122Z interfaceC5122Z28 = interfaceC5122Z4;
            obj3 = obj12;
            C9639F5 c9639f5 = new C9639F5(z9, i8, interfaceC5122Z27, interfaceC5122Z17, interfaceC5122Z28, c5130d02, null);
            z10 = z9;
            interfaceC5122Z7 = interfaceC5122Z27;
            interfaceC5122Z9 = interfaceC5122Z17;
            interfaceC5122Z4 = interfaceC5122Z28;
            c5155q.m8525i0(c9639f5);
            m8497O18 = c9639f5;
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr3, (InterfaceC5044e) m8497O18, c5155q);
            C9223Z4 c9223z44 = (C9223Z4) interfaceC5122Z6.getValue();
            if (c9223z44 == null) {
            }
            C9223Z4 c9223z422 = (C9223Z4) interfaceC5122Z6.getValue();
            if (c9223z422 == null) {
            }
            EnumC2941u enumC2941u4 = (EnumC2941u) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            m8520g = c5155q.m8520g(obj9) | c5155q.m8516e(enumC2941u4.ordinal());
            m8497O = c5155q.m8497O();
            if (!m8520g) {
            }
            C9223Z4 c9223z432 = (C9223Z4) interfaceC5122Z6.getValue();
            if (c9223z432 == null) {
            }
            List m2324j13 = AbstractC1147p.m2324j1(c1157z2 != null ? c1157z : c1157z2, new C9661I0(8));
            if (((EnumC2941u) interfaceC5122Z.getValue()) == EnumC2941u.f10624p) {
            }
            m8497O = m2324j13;
            c5155q.m8525i0(m8497O);
            list = (List) m8497O;
            c5155q.m8536q(false);
            List list52 = (List) interfaceC5122Z9.getValue();
            EnumC2941u enumC2941u22 = (EnumC2941u) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1633490746);
            m8520g2 = c5155q.m8520g(list52) | c5155q.m8516e(enumC2941u22.ordinal());
            m8497O2 = c5155q.m8497O();
            if (!m8520g2) {
            }
            List m2324j122 = AbstractC1147p.m2324j1((List) interfaceC5122Z9.getValue(), new C9661I0(9));
            if (((EnumC2941u) interfaceC5122Z.getValue()) == EnumC2941u.f10624p) {
            }
            m8497O2 = m2324j122;
            c5155q.m8525i0(m8497O2);
            list2 = (List) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1328160086);
            if (z10) {
            }
            c5155q.m8536q(false);
            c9295g7 = (C9295g7) c9071i4.f37998f.get(Integer.valueOf(i8));
            if (c9295g7 == null) {
            }
            num3 = r18;
            if (num3 == null) {
            }
            boolean z242 = c9132p22.f38368s;
            if (z242) {
            }
            C9117N5 c9117n52 = C9117N5.f38291a;
            int m8389f42 = C9117N5.f38300j.m8389f();
            if (num4 != null) {
            }
            c5155q.m8506Y(-1328127847);
            if (num5 != null) {
            }
            c5155q.m8536q(false);
            c5130d03 = c5130d02;
            objArr = new Object[]{enumC9062H4, Integer.valueOf(i8), num5, Integer.valueOf(m8389f42)};
            c5155q.m8506Y(-1224400529);
            i16 = i13;
            m8520g3 = (i16 != 4) | c5155q.m8520g(num5) | (i25 != 32) | c5155q.m8520g(c9295g7) | c5155q.m8520g(c9132p22);
            m8497O3 = c5155q.m8497O();
            if (m8520g3) {
            }
            interfaceC5122Z11 = interfaceC5122Z4;
            list3 = list;
            objArr2 = objArr;
            interfaceC5122Z12 = interfaceC5122Z7;
            c9295g72 = c9295g7;
            z11 = z10;
            i17 = i16;
            C9648G5 c9648g52 = new C9648G5(num5, c9181u7, i8, c9295g72, c9132p22, null);
            c9132p23 = c9132p22;
            c5155q.m8525i0(c9648g52);
            m8497O3 = c9648g52;
            c5155q.m8536q(false);
            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O3, c5155q);
            c5155q.m8506Y(5004770);
            m8520g4 = c5155q.m8520g(list2);
            m8497O4 = c5155q.m8497O();
            if (!m8520g4) {
            }
            m8497O4 = AbstractC1147p.m2293E0(list2, 100);
            c5155q.m8525i0(m8497O4);
            list4 = (List) m8497O4;
            c5155q.m8536q(false);
            int m8389f52 = c5130d03.m8389f();
            int size4 = ((List) interfaceC5122Z10.getValue()).size();
            EnumC2941u enumC2941u32 = (EnumC2941u) interfaceC5122Z.getValue();
            c5155q.m8506Y(-1224400529);
            m8516e = c5155q.m8516e(m8389f52) | (i25 != 32) | c5155q.m8516e(size4) | c5155q.m8516e(enumC2941u32.ordinal());
            m8497O5 = c5155q.m8497O();
            if (!m8516e) {
            }
            if (c5130d03.m8389f() != i12) {
            }
            if (num6 != null) {
            }
            i18 = -1;
            if (i18 < 0) {
            }
            m8497O5 = AbstractC5157r.m8562Q(i18);
            c5155q.m8525i0(m8497O5);
            C5130d0 c5130d072 = (C5130d0) m8497O5;
            c5155q.m8536q(false);
            int m8389f62 = c5130d072.m8389f();
            int size22 = list4.size() - 1;
            m6301E = AbstractC3487a.m6301E(m8389f62, 0, size22 >= 0 ? 0 : size22);
            String str2 = (String) interfaceC5122Z19.getValue();
            c5155q.m8506Y(-1746271574);
            m8520g5 = c5155q.m8520g(str2) | c5155q.m8520g(list2) | c5155q.m8516e(m6301E);
            m8497O6 = c5155q.m8497O();
            if (m8520g5) {
            }
            obj4 = AbstractC7049p.m12333E1((String) interfaceC5122Z19.getValue()).toString();
            if (AbstractC7049p.m12354c1(obj4)) {
            }
            c5155q.m8525i0(m2317c1);
            m8497O6 = m2317c1;
            final List list82 = (List) m8497O6;
            c5155q.m8536q(false);
            FillElement fillElement2 = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap2 = C0194G0.f664w;
            InterfaceC7738q m493a2 = AbstractC0200J0.m493a(fillElement2, C0222c.m557f(c5155q).f675k);
            C0253r0 m10192c2 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 30, 7);
            C0230g m577h2 = AbstractC0240l.m577h(10);
            c5155q.m8506Y(-1224400529);
            if (i17 != 4) {
            }
            final C9180U6 c9180u632 = c9180u6;
            boolean m8520g92 = z25 | c5155q.m8520g(c9132p23) | c5155q.m8520g(c9180u632) | c5155q.m8520g(c9295g72) | c5155q.m8520g(num4);
            if (i25 != 32) {
            }
            final InterfaceC5122Z interfaceC5122Z202 = interfaceC5122Z2;
            final InterfaceC5122Z interfaceC5122Z212 = interfaceC5122Z11;
            final C5130d0 c5130d092 = c5130d0;
            boolean m8520g102 = m8520g92 | z13 | c5155q.m8520g(interfaceC5122Z202) | c5155q.m8520g(interfaceC5122Z6) | c5155q.m8520g(interfaceC5122Z8) | c5155q.m8520g(interfaceC5122Z212) | c5155q.m8520g(c5130d092);
            final boolean z262 = z11;
            final InterfaceC5122Z interfaceC5122Z222 = interfaceC5122Z;
            final C9132P2 c9132p242 = c9132p23;
            final List list92 = list3;
            boolean m8522h22 = m8520g102 | c5155q.m8522h(z262) | c5155q.m8520g(interfaceC5122Z222) | c5155q.m8524i(list92) | c5155q.m8520g(c5130d03);
            final InterfaceC5122Z interfaceC5122Z232 = interfaceC5122Z12;
            m8520g6 = m8522h22 | c5155q.m8520g(interfaceC5122Z232) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z19) | c5155q.m8524i(list82) | c5155q.m8524i(list4) | c5155q.m8516e(m6301E) | c5155q.m8520g(c5130d04) | c5155q.m8524i(set);
            m8497O7 = c5155q.m8497O();
            if (m8520g6) {
            }
            final InterfaceC5122Z interfaceC5122Z242 = interfaceC5122Z6;
            final Integer num72 = num4;
            final InterfaceC5122Z interfaceC5122Z252 = interfaceC5122Z8;
            final C5130d0 c5130d0102 = c5130d04;
            final InterfaceC5122Z interfaceC5122Z262 = interfaceC5122Z10;
            final Set set22 = set;
            final C9295g7 c9295g742 = c9295g72;
            m8497O7 = new InterfaceC5042c() { // from class: l5.D5
                @Override // p186V6.InterfaceC5042c
                /* renamed from: c */
                public final Object mo350c(Object obj122) {
                    C9223Z4 c9223z442;
                    InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj122;
                    AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                    C9181U7 c9181u73 = c9181u7;
                    C9132P2 c9132p25 = C9132P2.this;
                    AbstractC0203L.m501b(interfaceC0425y, "hero", new C6928a(new C9749S(c9181u73, c9132p25, 5), true, -203581446), 2);
                    C9295g7 c9295g75 = c9295g742;
                    Integer num8 = num72;
                    C9180U6 c9180u64 = c9180u632;
                    int i31 = i8;
                    AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C7245b(c9132p25, c9180u64, c9181u73, i31, c9295g75, num8), true, -2101776399), 2);
                    if (!AbstractC7049p.m12354c1(c9132p25.f38363n)) {
                        AbstractC0203L.m501b(interfaceC0425y, "about", new C6928a(new C9701M4(c9132p25, interfaceC5122Z202, 1), true, 1874487061), 2);
                    }
                    InterfaceC5122Z interfaceC5122Z272 = interfaceC5122Z242;
                    C9223Z4 c9223z45 = (C9223Z4) interfaceC5122Z272.getValue();
                    if (c9223z45 != null) {
                        List list10 = c9223z45.f38875e;
                        if (list10.isEmpty()) {
                            list10 = null;
                        }
                        if (list10 != null) {
                            AbstractC0203L.m501b(interfaceC0425y, "cast", new C6928a(new C9710N4(list10, 1, c9181u73), true, -75670169), 2);
                        }
                    }
                    if (((Boolean) interfaceC5122Z252.getValue()).booleanValue()) {
                        AbstractC0203L.m501b(interfaceC0425y, "loading", new C6928a(new C9669J(14, c9180u64), true, 2057233484), 2);
                    }
                    InterfaceC5122Z interfaceC5122Z282 = interfaceC5122Z212;
                    if (((String) interfaceC5122Z282.getValue()) != null) {
                        AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9678K(c9180u64, c5130d092, interfaceC5122Z282, 1), true, -1514443379), 2);
                    }
                    if (z262 && (c9223z442 = (C9223Z4) interfaceC5122Z272.getValue()) != null && (!((Collection) c9223z442.f38874d).isEmpty())) {
                        AbstractC0203L.m501b(interfaceC0425y, "seasons-title", new C6928a(new C7206H0(11, interfaceC5122Z272), true, -791152946), 2);
                        AbstractC0203L.m501b(interfaceC0425y, "content-order", new C6928a(new C7206H0(12, interfaceC5122Z222), true, 437556293), 2);
                        List list11 = list92;
                        C5130d0 c5130d011 = c5130d03;
                        AbstractC0203L.m501b(interfaceC0425y, "seasons", new C6928a(new C9956o4(1, c5130d011, list11), true, 686834694), 2);
                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episodes-title-"), new C6928a(new C3933p0(18, c5130d011), true, 936113095), 2);
                        if (((Boolean) interfaceC5122Z232.getValue()).booleanValue()) {
                            AbstractC0203L.m501b(interfaceC0425y, "episodes-loading", new C6928a(new C9669J(13, c9180u64), true, 2093479273), 2);
                        }
                        int size42 = ((List) interfaceC5122Z262.getValue()).size();
                        InterfaceC5122Z interfaceC5122Z29 = interfaceC5122Z19;
                        List list12 = list82;
                        if (size42 > 12) {
                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-search-"), new C6928a(new C10007u1(2, interfaceC5122Z29, list12), true, -1979754464), 2);
                        }
                        List list13 = list4;
                        if (list13.size() > 1 && AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue())) {
                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-ranges-"), new C6928a(new C9619D3(list13, c9180u64, m6301E, c5130d0102, 1), true, -1730476063), 2);
                        }
                        if (!AbstractC7049p.m12354c1((String) interfaceC5122Z29.getValue()) && list12.isEmpty()) {
                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(c5130d011.m8389f(), "episode-empty-search-"), new C6928a(new C9696M(4, interfaceC5122Z29, c9180u64), true, -1481197662), 2);
                        }
                        interfaceC0425y.mo988c(list12.size(), new C8382d(new C4564h(c5130d011, 9), 26, list12), new C9647G4(6, list12), new C6928a(new C9666I5(list12, c9132p25, c9181u73, i31, c9180u64, c5130d011, set22), true, -632812321));
                    }
                    return C0900B.f3255a;
                }
            };
            c5155q2 = c5155q;
            c9181u72 = c9181u7;
            i19 = i8;
            c5155q2.m8525i0(m8497O7);
            c5155q2.m8536q(false);
            AbstractC12295c.m19526c(m493a2, null, m10192c2, m577h2, null, null, false, (InterfaceC5042c) m8497O7, c5155q2, 24960, 234);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9915k(c9181u72, i19, i9, 12);
        }
    }

    /* renamed from: f */
    public static final void m11781f(boolean z8, String str, String str2, String str3, String str4, C7735n c7735n, C5155q c5155q, int i8) {
        C7735n c7735n2;
        AbstractC5444k.m9028h(str, "seriesTitle");
        AbstractC5444k.m9028h(str2, "episodeTitle");
        AbstractC5444k.m9028h(str3, "providerName");
        AbstractC5444k.m9028h(str4, "description");
        c5155q.m8509a0(-728022237);
        int i9 = i8 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8520g(str2) ? 256 : 128) | (c5155q.m8520g(str3) ? 2048 : 1024) | (c5155q.m8520g(str4) ? 16384 : 8192) | 196608;
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            AbstractC6063a.m10171d(z8, c7735n3, AbstractC11155I.m18401b(null, 3), AbstractC11155I.m18402c(null, 3), null, AbstractC6929b.m12224b(260077387, new C3869c1(str, str2, str3, str4, 13), c5155q), c5155q, (i9 & 14) | 200112, 16);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3916l3(z8, str, str2, str3, str4, c7735n2, i8);
        }
    }

    /* renamed from: g */
    public static final void m11782g(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i9) {
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(461450684);
        if ((((c5155q.m8516e(i8) ? 4 : 2) | i9) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C11835b(i8);
                c5155q.m8525i0(m8497O);
            }
            C11835b c11835b = (C11835b) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u) {
                m507h = AbstractC5157r.m8562Q((int) c11835b.f50116b);
                c5155q.m8525i0(m507h);
            }
            C5130d0 c5130d0 = (C5130d0) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u) {
                m507h2 = AbstractC5157r.m8562Q(AbstractC3487a.m6301E((int) c11835b.f50117c, 10, 120));
                c5155q.m8525i0(m507h2);
            }
            C5130d0 c5130d02 = (C5130d0) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == c5112u) {
                m507h3 = AbstractC5157r.m8562Q(AbstractC3487a.m6301E((int) c11835b.f50118d, 25, 90));
                c5155q.m8525i0(m507h3);
            }
            C5130d0 c5130d03 = (C5130d0) m507h3;
            Object m507h4 = AbstractC0203L.m507h(1849434622, c5155q, false);
            C5112U c5112u2 = C5112U.f20651r;
            if (m507h4 == c5112u) {
                m507h4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q.m8525i0(m507h4);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h4;
            c5155q.m8536q(false);
            int m8389f = c5130d0.m8389f();
            int m8389f2 = c5130d02.m8389f();
            int m8389f3 = c5130d03.m8389f();
            c5155q.m8506Y(-1746271574);
            boolean m8516e = c5155q.m8516e(m8389f) | c5155q.m8516e(m8389f2) | c5155q.m8516e(m8389f3);
            Object m8497O2 = c5155q.m8497O();
            if (m8516e || m8497O2 == c5112u) {
                int m19031f = AbstractC11834a.m19031f(c5130d0.m8389f(), c5130d02.m8389f(), c5130d03.m8389f());
                new C11835b(m19031f);
                m8497O2 = Integer.valueOf(m19031f);
                c5155q.m8525i0(m8497O2);
            }
            int intValue = ((Number) m8497O2).intValue();
            c5155q.m8536q(false);
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == c5112u) {
                m8497O3 = AbstractC5157r.m8564S(m11800y(intValue), c5112u2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
            Object m507h5 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h5 == c5112u) {
                m507h5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q.m8525i0(m507h5);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h5;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(intValue);
            Boolean bool = (Boolean) interfaceC5122Z.getValue();
            bool.getClass();
            c5155q.m8506Y(-1633490746);
            boolean m8516e2 = c5155q.m8516e(intValue);
            Object m8497O4 = c5155q.m8497O();
            if (m8516e2 || m8497O4 == c5112u) {
                m8497O4 = new C7316y1(intValue, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, bool, (InterfaceC5044e) m8497O4, c5155q);
            c5155q.m8506Y(-1746271574);
            boolean m8516e3 = c5155q.m8516e(intValue);
            Object m8497O5 = c5155q.m8497O();
            if (m8516e3 || m8497O5 == c5112u) {
                m8497O5 = new C7313x1(intValue, interfaceC5040a, interfaceC5122Z, 0);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC4582z.m7608g((InterfaceC5040a) m8497O5, null, false, AbstractC6929b.m12224b(-1947644114, new C7251d(5, interfaceC5040a), c5155q), AbstractC6929b.m12224b(-183227461, new C7319z1(intValue, interfaceC5040a, interfaceC5122Z, 0), c5155q), null, AbstractC6929b.m12224b(2061330937, new C7192C1(intValue, interfaceC5122Z, interfaceC5122Z2, interfaceC5122Z3, c5130d0, c5130d02, c5130d03), c5155q), c5155q, 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4980h(i8, i9, interfaceC5040a);
        }
    }

    /* renamed from: h */
    public static void m11783h(C5130d0 c5130d0, C5130d0 c5130d02, C5130d0 c5130d03, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, int i8, int i9, int i10, int i11) {
        if ((i11 & 64) != 0) {
            i8 = c5130d0.m8389f();
        }
        if ((i11 & 128) != 0) {
            i9 = c5130d02.m8389f();
        }
        if ((i11 & 256) != 0) {
            i10 = c5130d03.m8389f();
        }
        int i12 = i8 % 360;
        if (i12 == 0) {
            i12 = 0;
        } else if ((((i8 ^ 360) >> 31) | 1) <= 0) {
            i12 += 360;
        }
        c5130d0.m8390g(i12);
        c5130d02.m8390g(AbstractC3487a.m6301E(i9, 10, 120));
        c5130d03.m8390g(AbstractC3487a.m6301E(i10, 25, 90));
        interfaceC5122Z.setValue(Boolean.TRUE);
        int m19031f = AbstractC11834a.m19031f(c5130d0.m8389f(), c5130d02.m8389f(), c5130d03.m8389f());
        new C11835b(m19031f);
        interfaceC5122Z2.setValue(m11800y(m19031f));
        interfaceC5122Z3.setValue(Boolean.FALSE);
    }

    /* renamed from: i */
    public static final void m11784i(EnumC2904i2 enumC2904i2, C7503i c7503i, boolean z8, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        long m16895e;
        C1388j c1388j;
        boolean z9;
        boolean z10;
        long m13029g;
        EnumC2904i2 enumC2904i22 = enumC2904i2;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-489589032);
        int i9 = i8 | (c5155q2.m8516e(enumC2904i22.ordinal()) ? 4 : 2) | (c5155q2.m8520g(c7503i) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i9 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C1522f m3266b = AbstractC1523g.m3266b(14);
            long j8 = c7503i != null ? c7503i.f30948a.f16781n : C10548x.f44714b;
            if (c7503i != null) {
                m16895e = c7503i.f30948a.f16768a;
            } else {
                Long l8 = enumC2904i22.f10460o.f10407o;
                m16895e = l8 != null ? AbstractC10513V.m16895e(l8.longValue()) : C10548x.f44717e;
            }
            long j9 = m16895e;
            long m16895e2 = c7503i != null ? c7503i.f30948a.f16751G : AbstractC10513V.m16895e(4279900698L);
            C5115V0 c5115v0 = AbstractC7502h.f30947a;
            C4370i0 c4370i0 = ((C7503i) c5155q2.m8530l(c5115v0)).f30948a;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10225p = AbstractC6079e.m10225p(c7735n, 112);
            c5155q2.m8506Y(-1633490746);
            long j10 = m16895e2;
            boolean z11 = ((i9 & 896) == 256) | ((i9 & 14) == 4);
            Object m8497O = c5155q2.m8497O();
            if (z11 || m8497O == C5145l.f20694a) {
                m8497O = new C2673x1(enumC2904i22, z8, 4);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10225p, false, (InterfaceC5042c) m8497O);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q2, 48);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m5612a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), 72), m3266b, 0.0f, c5155q2, 6, 6), m3266b), j8, m3266b);
            float f8 = z8 ? 2 : 1;
            c5155q2.m8506Y(512589878);
            long j11 = z8 ? c4370i0.f16768a : ((C7503i) c5155q2.m8530l(c5115v0)).f30951d;
            c5155q2.m8536q(false);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(AbstractC10102f.m16044K(m10176b, f8, j11, m3266b), false, null, new C3220h(0), interfaceC5040a, 3), 10);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10197h);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c1388j = c1388j2;
                c5155q2.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.m577h(5), C7723b.f31611y, c5155q2, 6);
            int i12 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n3);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c3);
            float f9 = 12;
            InterfaceC7738q m10216g = AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 44), f9);
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(m10216g, c1522f);
            C2792A c2792a = AbstractC10513V.f44630a;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(m16047N, j9, c2792a), c5155q2, 0);
            float f10 = 7;
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10214e(c7735n, 1.0f), f10), c1522f), j10, c2792a), c5155q2, 0);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n, 56), f10), c1522f), j10, c2792a), c5155q2, 0);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-2132683264);
            if (z8) {
                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10221l(c6076b.mo590a(c7735n, C7723b.f31607u), 18), c1522f), j9, c2792a);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31603q, false);
                int i13 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q2.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q2, m10176b2);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q2, m587e2);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n4);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c4);
                z9 = true;
                AbstractC4239F0.m7398b(AbstractC1965l.m4121q(), null, AbstractC6079e.m10221l(c7735n, f9), AbstractC10513V.m16914x(j9) > 0.4f ? C10548x.f44714b : C10548x.f44717e, c5155q2, 432, 0);
                c5155q2 = c5155q2;
                c5155q2.m8536q(true);
            } else {
                z9 = true;
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(z9);
            enumC2904i22 = enumC2904i2;
            String str = enumC2904i22.f10458m;
            C3617M c3617m = ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16153n;
            C4871t c4871t = z8 ? C4871t.f19470q : C4871t.f19468o;
            if (z8) {
                c5155q2.m8506Y(512635622);
                m13029g = AbstractC7504j.m13028f(c5155q2);
                z10 = false;
            } else {
                z10 = false;
                c5155q2.m8506Y(512636231);
                m13029g = AbstractC7504j.m13029g(c5155q2);
            }
            c5155q2.m8536q(z10);
            C5155q c5155q3 = c5155q2;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 0.0f, 6, 0.0f, 0.0f, 13), m13029g, 0L, c4871t, null, 0L, null, 0L, 2, false, 1, 0, null, c3617m, c5155q3, 48, 3120, 55256);
            c5155q2 = c5155q3;
            c5155q2.m8536q(z9);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3861a3(enumC2904i22, c7503i, z8, interfaceC5040a, i8);
        }
    }

    /* renamed from: j */
    public static final void m11785j(EnumC2904i2 enumC2904i2, InterfaceC5042c interfaceC5042c, C7735n c7735n, C5155q c5155q, int i8) {
        C7735n c7735n2;
        AbstractC5444k.m9028h(interfaceC5042c, "onSelect");
        c5155q.m8509a0(299947790);
        int i9 = i8 | (c5155q.m8516e(enumC2904i2 == null ? -1 : enumC2904i2.ordinal()) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c) ? 256 : 128) | 3072;
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c7735n2 = c7735n;
        } else {
            C7735n c7735n3 = C7735n.f31624m;
            C1119A c1119a = C1119A.f3913m;
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C7198E1(2, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z m8566U = AbstractC5157r.m8566U((InterfaceC5044e) m8497O, c5155q, c1119a);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            float f8 = 8;
            AbstractC4537L.m7586d(54, 0, c5155q, AbstractC6075a.m10201l(c7735n3, 0.0f, f8, 0.0f, 0.0f, 13), "Theme presets");
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n3, 1.0f), 0.0f, 0.0f, 0.0f, 6, 7);
            float f9 = 2;
            C0253r0 c0253r0 = new C0253r0(f9, f8, f9, f8);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = ((i9 & 896) == 256) | ((i9 & 112) == 32) | c5155q.m8520g(m8566U);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                C7267i0 c7267i0 = new C7267i0(enumC2904i2, interfaceC5042c, m8566U, false, 1);
                c5155q.m8525i0(c7267i0);
                m8497O2 = c7267i0;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10201l, null, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q, 24966, 234);
            c5155q.m8536q(true);
            c7735n2 = c7735n3;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3036d(enumC2904i2, interfaceC5042c, c7735n2, i8, 22);
        }
    }

    /* renamed from: k */
    public static final void m11786k(String str, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        AbstractC5444k.m9028h(str, "prompt");
        AbstractC5444k.m9028h(interfaceC5042c, "onResult");
        c5155q.m8509a0(142805189);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(5004770);
            boolean z8 = (i9 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (z8 || m8497O == obj) {
                m8497O = new Intent("android.speech.action.RECOGNIZE_SPEECH").putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form").putExtra("android.speech.extra.MAX_RESULTS", 1).putExtra("android.speech.extra.PROMPT", str);
                c5155q.m8525i0(m8497O);
            }
            Intent intent = (Intent) m8497O;
            c5155q.m8536q(false);
            AbstractC5444k.m9025e(intent);
            c5155q.m8506Y(-1633490746);
            boolean m8520g = c5155q.m8520g(intent) | c5155q.m8520g(context);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.valueOf(intent.resolveActivity(context.getPackageManager()) != null), C5112U.f20651r);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C10051z0(str, interfaceC5042c, i8, 1);
                    return;
                }
                return;
            }
            C1670H c1670h = new C1670H(3);
            c5155q.m8506Y(5004770);
            boolean z9 = (i9 & 112) == 32;
            Object m8497O3 = c5155q.m8497O();
            if (z9 || m8497O3 == obj) {
                m8497O3 = new C4970d1(interfaceC5042c, 4);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            Object m6382Y = AbstractC3488b.m6382Y(c1670h, (InterfaceC5042c) m8497O3, c5155q, 0);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = c5155q.m8524i(m6382Y) | c5155q.m8524i(intent) | c5155q.m8520g(interfaceC5122Z);
            Object m8497O4 = c5155q.m8497O();
            if (m8524i || m8497O4 == obj) {
                m8497O4 = new C7854G(m6382Y, intent, interfaceC5122Z, 18);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC4362g2.m7468c((InterfaceC5040a) m8497O4, null, false, null, AbstractC9891h2.f42174a, c5155q, 196608, 30);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C10051z0(str, interfaceC5042c, i8, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0056 -> B:10:0x0059). Please report as a decompilation issue!!! */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m11787l(C0281L c0281l, AbstractC3095a abstractC3095a) {
        C11993b0 c11993b0;
        int i8;
        int size;
        int i9;
        if (abstractC3095a instanceof C11993b0) {
            c11993b0 = (C11993b0) abstractC3095a;
            int i10 = c11993b0.f50641r;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11993b0.f50641r = i10 - Integer.MIN_VALUE;
                Object obj = c11993b0.f50640q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c11993b0.f50641r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ?? r8 = c0281l.f916q.f923E.f953a;
                    int size2 = r8.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        if (((C0305v) r8.get(i11)).f976d) {
                            EnumC0294k enumC0294k = EnumC0294k.f959o;
                            c11993b0.f50639p = c0281l;
                            c11993b0.f50641r = 1;
                            obj = c0281l.m614a(enumC0294k, c11993b0);
                            if (obj == enumC2975a) {
                            }
                            ?? r82 = ((C0293j) obj).f953a;
                            size = r82.size();
                            i9 = 0;
                            while (i9 < size) {
                            }
                            return C0900B.f3255a;
                        }
                    }
                    return C0900B.f3255a;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0281l = c11993b0.f50639p;
                AbstractC4759u.m7881Y(obj);
                ?? r822 = ((C0293j) obj).f953a;
                size = r822.size();
                i9 = 0;
                while (i9 < size) {
                    if (((C0305v) r822.get(i9)).f976d) {
                        EnumC0294k enumC0294k2 = EnumC0294k.f959o;
                        c11993b0.f50639p = c0281l;
                        c11993b0.f50641r = 1;
                        obj = c0281l.m614a(enumC0294k2, c11993b0);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        ?? r8222 = ((C0293j) obj).f953a;
                        size = r8222.size();
                        i9 = 0;
                        while (i9 < size) {
                        }
                    } else {
                        i9++;
                    }
                }
                return C0900B.f3255a;
            }
        }
        c11993b0 = new C11993b0(abstractC3095a);
        Object obj2 = c11993b0.f50640q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c11993b0.f50641r;
        if (i8 != 0) {
        }
    }

    /* renamed from: m */
    public static final Object m11788m(C0283N c0283n, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        Object m635y0 = c0283n.m635y0(new C11996c0(interfaceC2717d.mo620h(), interfaceC5044e, null), interfaceC2717d);
        return m635y0 == EnumC2975a.f10724m ? m635y0 : C0900B.f3255a;
    }

    /* renamed from: n */
    public static long m11789n(long j8, long j9) {
        long j10 = j8 + j9;
        if (((j8 ^ j9) < 0) || ((j8 ^ j10) >= 0)) {
            return j10;
        }
        throw new ArithmeticException(AbstractC4069E1.m7230p(j9, ")", AbstractC5147m.m8449t(j8, "overflow: checkedAdd(", ", ")));
    }

    /* renamed from: o */
    public static float m11790o(float f8, float f9, float f10, float f11, float f12) {
        return m11795t(f8, f9, Math.max(0.0f, Math.min(1.0f, f10 == f11 ? 0.0f : (f12 - f10) / (f11 - f10))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (r8 > 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r8 < 0) goto L23;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long m11791p(long j8, long j9, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j10 = j8 / j9;
        long j11 = j8 - (j9 * j10);
        if (j11 != 0) {
            int i8 = ((int) ((j8 ^ j9) >> 63)) | 1;
            switch (AbstractC9477e.f40002a[roundingMode.ordinal()]) {
                case 1:
                    if (j11 != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                case 2:
                case 3:
                    break;
                case 4:
                    return j10 + i8;
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    long abs = Math.abs(j11);
                    long abs2 = abs - (Math.abs(j9) - abs);
                    return abs2 != 0 ? j10 : j10;
                default:
                    throw new AssertionError();
            }
        }
    }

    /* renamed from: q */
    public static boolean m11792q(String str, String str2) {
        int i8;
        char c6;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            while (i8 < length) {
                char charAt = str.charAt(i8);
                char charAt2 = str2.charAt(i8);
                i8 = (charAt == charAt2 || ((c6 = (char) ((charAt | ' ') + (-97))) < 26 && c6 == ((char) ((charAt2 | ' ') + (-97))))) ? i8 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public static long m11793r(long j8, long j9) {
        AbstractC6437i.m11049y(j8, "a");
        AbstractC6437i.m11049y(j9, "b");
        if (j8 == 0) {
            return j9;
        }
        if (j9 == 0) {
            return j8;
        }
        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j8);
        long j10 = j8 >> numberOfTrailingZeros;
        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(j9);
        long j11 = j9 >> numberOfTrailingZeros2;
        while (j10 != j11) {
            long j12 = j10 - j11;
            long j13 = (j12 >> 63) & j12;
            long j14 = (j12 - j13) - j13;
            j11 += j13;
            j10 = j14 >> Long.numberOfTrailingZeros(j14);
        }
        return j10 << Math.min(numberOfTrailingZeros, numberOfTrailingZeros2);
    }

    /* renamed from: s */
    public static Object m11794s(Future future) {
        Object obj;
        boolean z8 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z8 = true;
            } catch (Throwable th) {
                if (z8) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z8) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: t */
    public static float m11795t(float f8, float f9, float f10) {
        return ((f9 - f8) * f10) + f8;
    }

    /* renamed from: u */
    public static final void m11796u(Bundle bundle, String str, Size size) {
        bundle.putSize(str, size);
    }

    /* renamed from: v */
    public static final void m11797v(Bundle bundle, String str, SizeF sizeF) {
        bundle.putSizeF(str, sizeF);
    }

    /* renamed from: w */
    public static long m11798w(long j8, long j9) {
        int numberOfLeadingZeros = Long.numberOfLeadingZeros(~j9) + Long.numberOfLeadingZeros(j9) + Long.numberOfLeadingZeros(~j8) + Long.numberOfLeadingZeros(j8);
        if (numberOfLeadingZeros > 65) {
            return j8 * j9;
        }
        long j10 = ((j8 ^ j9) >>> 63) + Long.MAX_VALUE;
        if (!((numberOfLeadingZeros < 64) | ((j9 == Long.MIN_VALUE) & (j8 < 0)))) {
            long j11 = j8 * j9;
            if (j8 == 0 || j11 / j8 == j9) {
                return j11;
            }
        }
        return j10;
    }

    /* renamed from: x */
    public static void m11799x(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
    }

    /* renamed from: y */
    public static final String m11800y(int i8) {
        return String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i8 & 16777215)}, 1));
    }

    /* renamed from: z */
    public static String m11801z(String str) {
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            char charAt = str.charAt(i8);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i8 < length) {
                    char c6 = charArray[i8];
                    if (c6 >= 'A' && c6 <= 'Z') {
                        charArray[i8] = (char) (c6 ^ ' ');
                    }
                    i8++;
                }
                return String.valueOf(charArray);
            }
            i8++;
        }
        return str;
    }
}
