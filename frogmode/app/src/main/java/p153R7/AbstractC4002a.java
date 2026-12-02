package p153R7;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.Annotation;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.util.Base64;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C6189L;
import androidx.lifecycle.EnumC6223p;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourceVariant;
import dev.chrisbanes.haze.HazeSourceElement;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p015B6.C0377o;
import p020C2.C0445e;
import p041E6.C0900B;
import p044F0.C1020d0;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1614j1;
import p078J.C1799C0;
import p085J7.C1964k;
import p091K4.AbstractC2209P5;
import p091K4.C2172Ma;
import p091K4.C2377c;
import p100L4.C2880c2;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p104M.C2982b;
import p106M1.AbstractC2997b;
import p109M4.C3010F;
import p109M4.C3036d;
import p111M6.AbstractC3103i;
import p112N.AbstractC3104A;
import p112N.C3129c;
import p112N.C3130d;
import p112N.C3131e;
import p112N.C3132f;
import p112N.C3135i;
import p112N.C3137k;
import p112N.InterfaceC3138l;
import p117N4.C3173d;
import p117N4.C3174e;
import p121O0.AbstractC3225m;
import p125O4.C3250A;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3467y0;
import p125O4.InterfaceC3408l;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p133P4.C3510a;
import p137Q0.C3608D;
import p137Q0.C3617M;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p150R4.C3879e1;
import p150R4.C3880e2;
import p159S4.AbstractC4112T0;
import p159S4.C4095N0;
import p159S4.C4115U0;
import p159S4.C4118V0;
import p159S4.C4121W0;
import p159S4.C4124X0;
import p159S4.C4127Y0;
import p159S4.C4141d1;
import p159S4.C4148g;
import p167T4.AbstractC4582z;
import p169T7.AbstractC4587d;
import p172U1.C4672X;
import p174U3.AbstractC4759u;
import p180V0.C4867p;
import p180V0.C4868q;
import p180V0.C4871t;
import p180V0.InterfaceC4859h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p187V7.AbstractC5065q;
import p187V7.C5055g;
import p187V7.C5056h;
import p187V7.C5060l;
import p187V7.C5066r;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p196W7.C5514b;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p225a2.C5901y;
import p235b1.C6299a;
import p235b1.C6308j;
import p235b1.C6312n;
import p235b1.EnumC6306h;
import p241b7.C6434f;
import p244c1.C6448c;
import p244c1.C6460o;
import p244c1.C6461p;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p259d7.AbstractC6904o;
import p259d7.InterfaceC6902m;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p278g1.AbstractC7382i;
import p278g1.C7396w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p295i0.AbstractC7722a;
import p295i0.AbstractC7739r;
import p295i0.C7727f;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p304j$.util.Spliterators;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;
import p333m0.AbstractC10102f;
import p333m0.C10101e;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.AbstractC10513V;
import p359p0.C10519a0;
import p359p0.C10524d;
import p359p0.C10525d0;
import p359p0.C10532h;
import p359p0.C10548x;
import p359p0.InterfaceC10545u;
import p377r0.C10739a;
import p377r0.C10740b;
import p395t2.AbstractC10980c;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;
import p408v0.C11444w;
import p411v3.C11478N;
import p423w7.C11869z;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: R7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC4002a {

    /* renamed from: a */
    public static C11428g f14693a;

    /* renamed from: b */
    public static C11428g f14694b;

    /* renamed from: c */
    public static C11428g f14695c;

    /* renamed from: d */
    public static C11428g f14696d;

    /* renamed from: e */
    public static C11428g f14697e;

    /* renamed from: f */
    public static C11428g f14698f;

    /* renamed from: g */
    public static C11428g f14699g;

    /* renamed from: h */
    public static C11428g f14700h;

    /* renamed from: i */
    public static C11428g f14701i;

    /* renamed from: j */
    public static C11428g f14702j;

    /* renamed from: k */
    public static C11428g f14703k;

    /* renamed from: A */
    public static final String m7150A(Throwable th) {
        String str;
        int errorCode;
        AbstractC5444k.m9028h(th, "<this>");
        C5901y c5901y = (C5901y) AbstractC6904o.m12206s0(AbstractC6904o.m12205r0(m7164f(th), C3174e.f11455o));
        if (c5901y != null) {
            return "h" + c5901y.f23223q;
        }
        Iterator it = m7164f(th).iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Throwable th2 = (Throwable) it.next();
            if ((th2 instanceof MediaCodec.CodecException) && Build.VERSION.SDK_INT >= 23) {
                errorCode = ((MediaCodec.CodecException) th2).getErrorCode();
                str = AbstractC10303E.m16467u(errorCode, "c");
            } else if (th2 instanceof C11478N) {
                str = AbstractC10303E.m16467u(((C11478N) th2).f48753m, "x");
            } else if (th2 instanceof C4672X) {
                str = AbstractC10303E.m16467u(((C4672X) th2).f18252m, "m");
            }
        } while (str == null);
        return str;
    }

    /* renamed from: B */
    public static final void m7151B(HashMap hashMap, InterfaceC5042c interfaceC5042c) {
        int i8;
        AbstractC5444k.m9028h(hashMap, "map");
        HashMap hashMap2 = new HashMap(999);
        loop0: while (true) {
            i8 = 0;
            for (Object obj : hashMap.keySet()) {
                AbstractC5444k.m9027g(obj, "key");
                hashMap2.put(obj, hashMap.get(obj));
                i8++;
                if (i8 == 999) {
                    break;
                }
            }
            interfaceC5042c.mo350c(hashMap2);
            hashMap2.clear();
        }
        if (i8 > 0) {
            interfaceC5042c.mo350c(hashMap2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x08b7, code lost:
    
        if (r3.m8524i(r84) != false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0b4f, code lost:
    
        if (r11.m8522h(r2) == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x09f4, code lost:
    
        if (r7 == r6) goto L225;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x099b  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0b07 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0b49  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0b70 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0b5a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0a5e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0969  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02d7 A[LOOP:1: B:239:0x02d5->B:240:0x02d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0302 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0318 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x035d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0389 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0405 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x043d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0458 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0475 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0492 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x059c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0620 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x063f  */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [boolean, int] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4115U0 m7152C(C4148g c4148g, final Media media, List list, String str, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8, int i9) {
        Object m8564S;
        int i10;
        Context context;
        boolean z8;
        boolean m8516e;
        Object c4121w0;
        InterfaceC5122Z interfaceC5122Z;
        C10207e c10207e;
        int i11;
        Object obj;
        int i12;
        Context context2;
        Category category;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z9;
        InterfaceC5122Z interfaceC5122Z3;
        char c6;
        InterfaceC5122Z interfaceC5122Z4;
        InterfaceC5122Z interfaceC5122Z5;
        final InterfaceC5122Z interfaceC5122Z6;
        boolean z10;
        InterfaceC5042c interfaceC5042c;
        boolean m8520g;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z7;
        int size;
        InterfaceC5122Z interfaceC5122Z8;
        int i13;
        boolean m17939u;
        Object m8497O;
        InterfaceC5122Z interfaceC5122Z9;
        boolean m17939u2;
        Object m8497O2;
        InterfaceC5122Z interfaceC5122Z10;
        boolean m8520g2;
        Object m8497O3;
        InterfaceC5122Z interfaceC5122Z11;
        List list2;
        boolean m17939u3;
        Object m8497O4;
        boolean m8520g3;
        Object m8497O5;
        final SourceVariant m7290b;
        boolean m8516e2;
        Object m8497O6;
        InterfaceC5122Z interfaceC5122Z12;
        Object m507h;
        InterfaceC5122Z interfaceC5122Z13;
        boolean m17939u4;
        Object m8497O7;
        InterfaceC5122Z interfaceC5122Z14;
        boolean m17939u5;
        Object m8497O8;
        final InterfaceC5122Z interfaceC5122Z15;
        boolean m17939u6;
        Object m8497O9;
        boolean m17939u7;
        Object m8497O10;
        Object m507h2;
        String str2;
        InterfaceC5122Z interfaceC5122Z16;
        boolean m8520g4;
        Object m8497O11;
        EpisodeItem episodeItem;
        boolean m8520g5;
        Object c4141d1;
        InterfaceC5122Z interfaceC5122Z17;
        Context context3;
        ?? r42;
        final int i14;
        InterfaceC5122Z interfaceC5122Z18;
        InterfaceC5044e interfaceC5044e2;
        InterfaceC5122Z interfaceC5122Z19;
        C5155q c5155q2;
        boolean m8524i;
        Object m8497O12;
        InterfaceC5122Z interfaceC5122Z20;
        InterfaceC5122Z interfaceC5122Z21;
        boolean m8520g6;
        Object m8497O13;
        Object obj3;
        C5155q c5155q3;
        InterfaceC5122Z interfaceC5122Z22;
        InterfaceC5122Z interfaceC5122Z23;
        List list3;
        InterfaceC5122Z interfaceC5122Z24;
        InterfaceC5122Z interfaceC5122Z25;
        InterfaceC5042c interfaceC5042c2;
        InterfaceC5122Z interfaceC5122Z26;
        InterfaceC5122Z interfaceC5122Z27;
        InterfaceC5122Z interfaceC5122Z28;
        InterfaceC5042c interfaceC5042c3;
        InterfaceC5122Z interfaceC5122Z29;
        InterfaceC5122Z interfaceC5122Z30;
        InterfaceC5122Z interfaceC5122Z31;
        InterfaceC5122Z interfaceC5122Z32;
        final C4095N0 c4095n0;
        Object obj4;
        String str3;
        Object obj5;
        InterfaceC5042c interfaceC5042c4;
        final C4095N0 c4095n02;
        Object obj6;
        boolean m16445I;
        Object m8497O14;
        Object obj7;
        boolean m8520g7;
        Object m8497O15;
        boolean z11;
        boolean z12;
        boolean m8524i2;
        Object m8497O16;
        InterfaceC5122Z interfaceC5122Z33;
        boolean z13;
        boolean z14;
        Object m8497O17;
        final InterfaceC5122Z interfaceC5122Z34;
        final List list4;
        final InterfaceC5122Z interfaceC5122Z35;
        final InterfaceC5122Z interfaceC5122Z36;
        C5155q c5155q4;
        AbstractC5444k.m9028h(c4148g, "data");
        AbstractC5444k.m9028h(str, "scopeLabel");
        AbstractC5444k.m9028h(interfaceC5044e, "loadProviderCatalog");
        c5155q.m8506Y(1287659562);
        boolean z15 = (i9 & 32) != 0;
        Context context4 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C3467y0.f12539a.m6270k(context4), c5155q);
        C3355a1 c3355a1 = C3355a1.f12085a;
        c3355a1.m5984g(context4);
        InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C3355a1.f12089e, c5155q);
        InterfaceC5122Z m8606z3 = AbstractC5157r.m8606z(c3355a1.m5982d(context4), c5155q);
        Object obj8 = (List) m8606z.getValue();
        Object obj9 = (Map) m8606z2.getValue();
        Object obj10 = (List) m8606z3.getValue();
        c5155q.m8506Y(-1746271574);
        boolean m8520g8 = c5155q.m8520g(obj8) | c5155q.m8520g(obj9) | c5155q.m8520g(obj10);
        Object m8497O18 = c5155q.m8497O();
        Object obj11 = C5145l.f20694a;
        if (m8520g8 || m8497O18 == obj11) {
            m8497O18 = AbstractC4759u.m7864F((List) m8606z.getValue(), (Map) m8606z2.getValue(), (List) m8606z3.getValue());
            c5155q.m8525i0(m8497O18);
        }
        Object obj12 = (Map) m8497O18;
        c5155q.m8536q(false);
        C2880c2 c2880c2 = C2880c2.f10210a;
        InterfaceC5122Z m8606z4 = AbstractC5157r.m8606z(C2880c2.f10297o2, c5155q);
        InterfaceC5122Z m8606z5 = AbstractC5157r.m8606z(C2880c2.f10107F1, c5155q);
        InterfaceC5122Z m8606z6 = AbstractC5157r.m8606z(C2880c2.f10127J1, c5155q);
        C3250A c3250a = C3250A.f11730a;
        InterfaceC5122Z m8606z7 = AbstractC5157r.m8606z(C3250A.f11739j, c5155q);
        c5155q.m8506Y(5004770);
        int i15 = c4148g.f15387h;
        boolean m8516e3 = c5155q.m8516e(i15);
        Object m8497O19 = c5155q.m8497O();
        C1120B c1120b = C1120B.f3914m;
        C5112U c5112u = C5112U.f20651r;
        if (m8516e3 || m8497O19 == obj11) {
            m8497O19 = AbstractC5157r.m8564S(c1120b, c5112u);
            c5155q.m8525i0(m8497O19);
        }
        InterfaceC5122Z interfaceC5122Z37 = (InterfaceC5122Z) m8497O19;
        boolean z16 = z15;
        boolean m17939u8 = AbstractC10980c.m17939u(5004770, i15, c5155q, false);
        Object m8497O20 = c5155q.m8497O();
        if (m17939u8 || m8497O20 == obj11) {
            m8497O20 = AbstractC5157r.m8564S(null, c5112u);
            c5155q.m8525i0(m8497O20);
        }
        InterfaceC5122Z interfaceC5122Z38 = (InterfaceC5122Z) m8497O20;
        boolean m17939u9 = AbstractC10980c.m17939u(5004770, i15, c5155q, false);
        Object m8497O21 = c5155q.m8497O();
        if (m17939u9 || m8497O21 == obj11) {
            m8564S = AbstractC5157r.m8564S(null, c5112u);
            c5155q.m8525i0(m8564S);
        } else {
            m8564S = m8497O21;
        }
        InterfaceC5122Z interfaceC5122Z39 = (InterfaceC5122Z) m8564S;
        c5155q.m8536q(false);
        Object m8497O22 = c5155q.m8497O();
        if (m8497O22 == obj11) {
            m8497O22 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
        }
        C10207e c10207e2 = ((C5171y) m8497O22).f20858m;
        c5155q.m8506Y(-1633490746);
        boolean m8516e4 = c5155q.m8516e(i15);
        Category category2 = c4148g.f15382c;
        boolean m8516e5 = m8516e4 | c5155q.m8516e(category2.ordinal());
        Object m8497O23 = c5155q.m8497O();
        if (m8516e5 || m8497O23 == obj11) {
            m8497O23 = new C2172Ma(i15, category2, 4);
            c5155q.m8525i0(m8497O23);
        }
        InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O23;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1224400529);
        boolean m8520g9 = c5155q.m8520g(interfaceC5042c5) | c5155q.m8524i(obj12) | c5155q.m8516e(i15) | c5155q.m8516e(category2.ordinal());
        Object m8497O24 = c5155q.m8497O();
        if (m8520g9 || m8497O24 == obj11) {
            m8497O24 = new C2377c(interfaceC5042c5, obj12, i15, category2, 3);
            i10 = i15;
            c5155q.m8525i0(m8497O24);
        } else {
            i10 = i15;
        }
        InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O24;
        c5155q.m8536q(false);
        c5155q.m8506Y(-1224400529);
        boolean m8520g10 = c5155q.m8520g(interfaceC5042c5) | c5155q.m8520g(interfaceC5122Z37) | c5155q.m8524i(c10207e2) | c5155q.m8524i(interfaceC5044e) | c5155q.m8516e(i10) | c5155q.m8524i(context4);
        int i16 = (i8 & 112) ^ 48;
        if (i16 <= 32 || !c5155q.m8524i(media)) {
            context = context4;
            if ((i8 & 48) != 32) {
                z8 = false;
                m8516e = z8 | m8520g10 | c5155q.m8516e(category2.ordinal()) | c5155q.m8520g(m8606z4) | c5155q.m8520g(m8606z6) | c5155q.m8520g(m8606z5);
                Object m8497O25 = c5155q.m8497O();
                if (!m8516e || m8497O25 == obj11) {
                    interfaceC5122Z = m8606z4;
                    c10207e = c10207e2;
                    i11 = i16;
                    obj = obj11;
                    i12 = i10;
                    context2 = context;
                    category = category2;
                    interfaceC5122Z2 = interfaceC5122Z38;
                    z9 = z16;
                    interfaceC5122Z3 = interfaceC5122Z39;
                    c6 = 4;
                    interfaceC5122Z4 = m8606z5;
                    interfaceC5122Z5 = interfaceC5122Z37;
                    interfaceC5122Z6 = m8606z6;
                    z10 = false;
                    c4121w0 = new C4121W0(interfaceC5042c5, c10207e, interfaceC5122Z5, context2, i12, media, category, interfaceC5044e, interfaceC5122Z, interfaceC5122Z6, interfaceC5122Z4);
                    interfaceC5042c = interfaceC5042c5;
                    c5155q.m8525i0(c4121w0);
                } else {
                    interfaceC5122Z = m8606z4;
                    c10207e = c10207e2;
                    c4121w0 = m8497O25;
                    i11 = i16;
                    interfaceC5042c = interfaceC5042c5;
                    obj = obj11;
                    i12 = i10;
                    context2 = context;
                    category = category2;
                    interfaceC5122Z2 = interfaceC5122Z38;
                    z9 = z16;
                    interfaceC5122Z3 = interfaceC5122Z39;
                    z10 = false;
                    c6 = 4;
                    interfaceC5122Z4 = m8606z5;
                    interfaceC5122Z5 = interfaceC5122Z37;
                    interfaceC5122Z6 = m8606z6;
                }
                InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) c4121w0;
                c5155q.m8536q(z10);
                Object obj13 = (List) m8606z.getValue();
                Object obj14 = (List) m8606z3.getValue();
                c5155q.m8506Y(-1633490746);
                m8520g = c5155q.m8520g(obj13) | c5155q.m8520g(obj14);
                Object m8497O26 = c5155q.m8497O();
                if (m8520g) {
                    obj2 = obj;
                    if (m8497O26 != obj2) {
                        interfaceC5122Z7 = interfaceC5122Z5;
                        interfaceC5122Z8 = interfaceC5122Z;
                        Set set = (Set) m8497O26;
                        m17939u = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O = c5155q.m8497O();
                        if (!m17939u || m8497O == obj2) {
                            m8497O = AbstractC5157r.m8564S(category, c5112u);
                            c5155q.m8525i0(m8497O);
                        }
                        interfaceC5122Z9 = (InterfaceC5122Z) m8497O;
                        m17939u2 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O2 = c5155q.m8497O();
                        if (!m17939u2 || m8497O2 == obj2) {
                            m8497O2 = AbstractC5157r.m8564S((String) interfaceC5122Z8.getValue(), c5112u);
                            c5155q.m8525i0(m8497O2);
                        }
                        interfaceC5122Z10 = (InterfaceC5122Z) m8497O2;
                        c5155q.m8536q(false);
                        Category category3 = (Category) interfaceC5122Z9.getValue();
                        c5155q.m8506Y(-1224400529);
                        m8520g2 = c5155q.m8520g(list) | c5155q.m8516e(i12) | c5155q.m8516e(category3.ordinal()) | c5155q.m8520g(set);
                        m8497O3 = c5155q.m8497O();
                        if (!m8520g2 || m8497O3 == obj2) {
                            C3250A c3250a2 = C3250A.f11730a;
                            interfaceC5122Z11 = interfaceC5122Z4;
                            m8497O3 = C3250A.m5754d(list, i12, ((Category) interfaceC5122Z9.getValue()).getApi(), null, set);
                            c5155q.m8525i0(m8497O3);
                        } else {
                            interfaceC5122Z11 = interfaceC5122Z4;
                        }
                        list2 = (List) m8497O3;
                        m17939u3 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O4 = c5155q.m8497O();
                        if (!m17939u3 || m8497O4 == obj2) {
                            Object m8564S2 = AbstractC5157r.m8564S(null, c5112u);
                            c5155q.m8525i0(m8564S2);
                            m8497O4 = m8564S2;
                        }
                        InterfaceC5122Z interfaceC5122Z40 = (InterfaceC5122Z) m8497O4;
                        c5155q.m8536q(false);
                        Object obj15 = (String) interfaceC5122Z10.getValue();
                        Category category4 = (Category) interfaceC5122Z9.getValue();
                        c5155q.m8506Y(-1633490746);
                        m8520g3 = c5155q.m8520g(obj15) | c5155q.m8516e(category4.ordinal());
                        m8497O5 = c5155q.m8497O();
                        if (!m8520g3 || m8497O5 == obj2) {
                            C12263z1 c12263z1 = C12263z1.f51811a;
                            m8497O5 = C12263z1.m19483k((String) interfaceC5122Z10.getValue(), (Category) interfaceC5122Z9.getValue());
                            c5155q.m8525i0(m8497O5);
                        }
                        List list5 = (List) m8497O5;
                        c5155q.m8536q(false);
                        final C10207e c10207e3 = c10207e;
                        m7290b = AbstractC4112T0.m7290b((SourceVariant) interfaceC5122Z40.getValue(), list5, (Category) interfaceC5122Z9.getValue(), m7153D(interfaceC5122Z6));
                        c5155q.m8506Y(5004770);
                        m8516e2 = c5155q.m8516e(i12);
                        m8497O6 = c5155q.m8497O();
                        if (!m8516e2 || m8497O6 == obj2) {
                            m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                            c5155q.m8525i0(m8497O6);
                        }
                        interfaceC5122Z12 = (InterfaceC5122Z) m8497O6;
                        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                        if (m507h == obj2) {
                            m507h = AbstractC5157r.m8564S((EnumC2935s) interfaceC5122Z11.getValue(), c5112u);
                            c5155q.m8525i0(m507h);
                        }
                        interfaceC5122Z13 = (InterfaceC5122Z) m507h;
                        m17939u4 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O7 = c5155q.m8497O();
                        if (!m17939u4 || m8497O7 == obj2) {
                            m8497O7 = AbstractC5157r.m8564S(c1120b, c5112u);
                            c5155q.m8525i0(m8497O7);
                        }
                        interfaceC5122Z14 = (InterfaceC5122Z) m8497O7;
                        m17939u5 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O8 = c5155q.m8497O();
                        if (!m17939u5 || m8497O8 == obj2) {
                            m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                            c5155q.m8525i0(m8497O8);
                        }
                        interfaceC5122Z15 = (InterfaceC5122Z) m8497O8;
                        m17939u6 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O9 = c5155q.m8497O();
                        if (!m17939u6 || m8497O9 == obj2) {
                            m8497O9 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                            c5155q.m8525i0(m8497O9);
                        }
                        final InterfaceC5122Z interfaceC5122Z41 = (InterfaceC5122Z) m8497O9;
                        m17939u7 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                        m8497O10 = c5155q.m8497O();
                        if (!m17939u7 || m8497O10 == obj2) {
                            m8497O10 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                            c5155q.m8525i0(m8497O10);
                        }
                        final InterfaceC5122Z interfaceC5122Z42 = (InterfaceC5122Z) m8497O10;
                        m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
                        if (m507h2 == obj2) {
                            str2 = null;
                            m507h2 = AbstractC5157r.m8564S(null, c5112u);
                            c5155q.m8525i0(m507h2);
                        } else {
                            str2 = null;
                        }
                        interfaceC5122Z16 = (InterfaceC5122Z) m507h2;
                        c5155q.m8536q(false);
                        Object obj16 = (Set) interfaceC5122Z14.getValue();
                        boolean booleanValue = ((Boolean) interfaceC5122Z15.getValue()).booleanValue();
                        c5155q.m8506Y(-1746271574);
                        m8520g4 = c5155q.m8520g(list2) | c5155q.m8520g(obj16) | c5155q.m8522h(booleanValue);
                        m8497O11 = c5155q.m8497O();
                        if (!m8520g4 || m8497O11 == obj2) {
                            m8497O11 = (EpisodeItem) AbstractC1147p.m2301M0(AbstractC4112T0.m7292d(list2, (Set) interfaceC5122Z14.getValue(), ((Boolean) interfaceC5122Z15.getValue()).booleanValue()));
                            c5155q.m8525i0(m8497O11);
                        }
                        episodeItem = (EpisodeItem) m8497O11;
                        c5155q.m8536q(false);
                        Boolean bool = (Boolean) interfaceC5122Z12.getValue();
                        bool.getClass();
                        Integer valueOf = Integer.valueOf(i12);
                        String str4 = (String) interfaceC5122Z10.getValue();
                        Category category5 = (Category) interfaceC5122Z9.getValue();
                        EnumC2935s enumC2935s = (EnumC2935s) interfaceC5122Z13.getValue();
                        Boolean valueOf2 = Boolean.valueOf(m7153D(interfaceC5122Z6));
                        if (episodeItem != null) {
                            str2 = episodeItem.getPipeId();
                        }
                        Object[] objArr = new Object[8];
                        objArr[0] = bool;
                        objArr[1] = valueOf;
                        objArr[2] = str4;
                        objArr[3] = category5;
                        objArr[c6] = m7290b;
                        objArr[5] = enumC2935s;
                        objArr[6] = valueOf2;
                        objArr[7] = str2;
                        c5155q.m8506Y(-1224400529);
                        m8520g5 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8524i(interfaceC5044e) | c5155q.m8516e(i12) | c5155q.m8524i(context2) | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8516e(m7290b.ordinal()) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z6);
                        Object m8497O27 = c5155q.m8497O();
                        if (!m8520g5 || m8497O27 == obj2) {
                            C5155q c5155q5 = c5155q;
                            int i17 = i12;
                            interfaceC5122Z17 = interfaceC5122Z10;
                            context3 = context2;
                            r42 = 0;
                            c4141d1 = new C4141d1(episodeItem, context3, i17, m7290b, interfaceC5122Z16, interfaceC5122Z12, interfaceC5122Z13, interfaceC5044e, interfaceC5122Z9, interfaceC5122Z17, interfaceC5122Z6, null);
                            i14 = i17;
                            interfaceC5122Z18 = interfaceC5122Z12;
                            interfaceC5044e2 = interfaceC5044e;
                            interfaceC5122Z19 = interfaceC5122Z9;
                            c5155q5.m8525i0(c4141d1);
                            c5155q2 = c5155q5;
                        } else {
                            c4141d1 = m8497O27;
                            c5155q2 = c5155q;
                            i14 = i12;
                            interfaceC5122Z18 = interfaceC5122Z12;
                            interfaceC5122Z19 = interfaceC5122Z9;
                            interfaceC5122Z17 = interfaceC5122Z10;
                            context3 = context2;
                            interfaceC5044e2 = interfaceC5044e;
                            r42 = 0;
                        }
                        c5155q2.m8536q(r42);
                        AbstractC5157r.m8590j(objArr, (InterfaceC5044e) c4141d1, c5155q2);
                        c5155q2.m8506Y(5004770);
                        m8524i = c5155q2.m8524i(context3);
                        m8497O12 = c5155q2.m8497O();
                        if (!m8524i || m8497O12 == obj2) {
                            m8497O12 = new C4124X0(context3, r42);
                            c5155q2.m8525i0(m8497O12);
                        }
                        InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O12;
                        c5155q2.m8536q(r42);
                        c5155q2.m8506Y(-1746271574);
                        interfaceC5122Z20 = interfaceC5122Z3;
                        interfaceC5122Z21 = interfaceC5122Z2;
                        m8520g6 = c5155q2.m8520g(interfaceC5042c7) | c5155q2.m8520g(interfaceC5122Z20) | c5155q2.m8520g(interfaceC5122Z21);
                        m8497O13 = c5155q2.m8497O();
                        if (!m8520g6 || m8497O13 == obj2) {
                            m8497O13 = new C3036d(interfaceC5042c7, interfaceC5122Z20, interfaceC5122Z21, 7);
                            c5155q2.m8525i0(m8497O13);
                        }
                        InterfaceC5044e interfaceC5044e3 = (InterfaceC5044e) m8497O13;
                        if (((Boolean) AbstractC10303E.m16465s(c5155q2, false, 490600422, interfaceC5122Z18)).booleanValue()) {
                            String preferred = media.getTitle().getPreferred();
                            String best = media.getCoverImage().getBest();
                            Set set2 = (Set) interfaceC5122Z14.getValue();
                            boolean booleanValue2 = ((Boolean) interfaceC5122Z15.getValue()).booleanValue();
                            int size2 = list.size() - list2.size();
                            Category category6 = (Category) interfaceC5122Z19.getValue();
                            c5155q2.m8506Y(5004770);
                            boolean m8520g11 = c5155q2.m8520g(interfaceC5122Z19);
                            Object m8497O28 = c5155q2.m8497O();
                            if (m8520g11 || m8497O28 == obj2) {
                                m8497O28 = new C3010F(11, interfaceC5122Z19);
                                c5155q2.m8525i0(m8497O28);
                            }
                            InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) m8497O28;
                            c5155q2.m8536q(false);
                            String str5 = (String) interfaceC5122Z17.getValue();
                            c5155q2.m8506Y(5004770);
                            InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z17;
                            boolean m8520g12 = c5155q2.m8520g(interfaceC5122Z43);
                            Object m8497O29 = c5155q2.m8497O();
                            if (m8520g12 || m8497O29 == obj2) {
                                m8497O29 = new C3010F(12, interfaceC5122Z43);
                                c5155q2.m8525i0(m8497O29);
                            }
                            InterfaceC5042c interfaceC5042c10 = (InterfaceC5042c) m8497O29;
                            boolean m16445I2 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z40);
                            Object m8497O30 = c5155q2.m8497O();
                            if (m16445I2 || m8497O30 == obj2) {
                                m8497O30 = new C3010F(13, interfaceC5122Z40);
                                c5155q2.m8525i0(m8497O30);
                            }
                            InterfaceC5042c interfaceC5042c11 = (InterfaceC5042c) m8497O30;
                            c5155q2.m8536q(false);
                            boolean m7153D = m7153D(interfaceC5122Z6);
                            C2880c2 c2880c22 = C2880c2.f10210a;
                            c5155q2.m8506Y(5004770);
                            boolean m8524i3 = c5155q2.m8524i(c2880c22);
                            Object m8497O31 = c5155q2.m8497O();
                            if (m8524i3 || m8497O31 == obj2) {
                                m8497O31 = new C1799C0(1, c2880c22, C2880c2.class, "setDownloadHardSubsOnly", "setDownloadHardSubsOnly(Z)V", 0, 23);
                                c5155q2.m8525i0(m8497O31);
                            }
                            c5155q2.m8536q(false);
                            InterfaceC5042c interfaceC5042c12 = (InterfaceC5042c) ((AbstractC5442i) m8497O31);
                            EnumC2935s enumC2935s2 = (EnumC2935s) interfaceC5122Z13.getValue();
                            c5155q2.m8506Y(5004770);
                            Object m8497O32 = c5155q2.m8497O();
                            if (m8497O32 == obj2) {
                                interfaceC5122Z33 = interfaceC5122Z13;
                                m8497O32 = new C3010F(15, interfaceC5122Z33);
                                c5155q2.m8525i0(m8497O32);
                            } else {
                                interfaceC5122Z33 = interfaceC5122Z13;
                            }
                            InterfaceC5042c interfaceC5042c13 = (InterfaceC5042c) m8497O32;
                            c5155q2.m8536q(false);
                            InterfaceC3408l interfaceC3408l = (InterfaceC3408l) interfaceC5122Z16.getValue();
                            c5155q2.m8506Y(5004770);
                            boolean m8520g13 = c5155q2.m8520g(interfaceC5122Z43);
                            Object m8497O33 = c5155q2.m8497O();
                            if (m8520g13 || m8497O33 == obj2) {
                                m8497O33 = new C3010F(16, interfaceC5122Z43);
                                c5155q2.m8525i0(m8497O33);
                            }
                            InterfaceC5042c interfaceC5042c14 = (InterfaceC5042c) m8497O33;
                            c5155q2.m8536q(false);
                            boolean booleanValue3 = ((Boolean) interfaceC5122Z42.getValue()).booleanValue();
                            c5155q2.m8506Y(5004770);
                            boolean m8520g14 = c5155q2.m8520g(interfaceC5122Z42);
                            Object m8497O34 = c5155q2.m8497O();
                            if (m8520g14 || m8497O34 == obj2) {
                                interfaceC5122Z23 = interfaceC5122Z20;
                                m8497O34 = new C3010F(14, interfaceC5122Z42);
                                c5155q2.m8525i0(m8497O34);
                            } else {
                                interfaceC5122Z23 = interfaceC5122Z20;
                            }
                            InterfaceC5042c interfaceC5042c15 = (InterfaceC5042c) m8497O34;
                            int i18 = 0;
                            boolean m16445I3 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z14);
                            Object m8497O35 = c5155q2.m8497O();
                            if (m16445I3 || m8497O35 == obj2) {
                                m8497O35 = new C4127Y0(i18, interfaceC5122Z14);
                                c5155q2.m8525i0(m8497O35);
                            }
                            InterfaceC5044e interfaceC5044e4 = (InterfaceC5044e) m8497O35;
                            boolean m16445I4 = AbstractC10303E.m16445I(c5155q2, false, -1746271574, interfaceC5122Z14) | c5155q2.m8524i(list2) | c5155q2.m8520g(interfaceC5122Z15);
                            Object m8497O36 = c5155q2.m8497O();
                            if (m16445I4 || m8497O36 == obj2) {
                                interfaceC5122Z26 = interfaceC5122Z33;
                                m8497O36 = new C3510a(list2, interfaceC5122Z15, interfaceC5122Z14, 3);
                                c5155q2.m8525i0(m8497O36);
                            } else {
                                interfaceC5122Z26 = interfaceC5122Z33;
                            }
                            InterfaceC5042c interfaceC5042c16 = (InterfaceC5042c) m8497O36;
                            boolean m16445I5 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z15);
                            Object m8497O37 = c5155q2.m8497O();
                            if (m16445I5 || m8497O37 == obj2) {
                                m8497O37 = new C3010F(17, interfaceC5122Z15);
                                c5155q2.m8525i0(m8497O37);
                            }
                            InterfaceC5042c interfaceC5042c17 = (InterfaceC5042c) m8497O37;
                            boolean m16445I6 = AbstractC10303E.m16445I(c5155q2, false, 5004770, interfaceC5122Z18);
                            Object m8497O38 = c5155q2.m8497O();
                            if (m16445I6 || m8497O38 == obj2) {
                                m8497O38 = new C3880e2(13, interfaceC5122Z18);
                                c5155q2.m8525i0(m8497O38);
                            }
                            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O38;
                            c5155q2.m8536q(false);
                            c5155q2.m8506Y(-1224400529);
                            boolean m8524i4 = c5155q2.m8524i(list2) | c5155q2.m8520g(interfaceC5122Z14) | c5155q2.m8520g(interfaceC5122Z15) | c5155q2.m8520g(interfaceC5122Z42) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8520g(interfaceC5122Z43) | c5155q2.m8516e(m7290b.ordinal()) | c5155q2.m8520g(interfaceC5122Z6) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z41) | c5155q2.m8524i(c10207e3) | c5155q2.m8524i(interfaceC5044e2) | c5155q2.m8516e(i14) | c5155q2.m8524i(context3);
                            if (i11 <= 32) {
                            }
                            if ((i8 & 48) != 32) {
                                z13 = false;
                                z14 = z13 | m8524i4;
                                m8497O17 = c5155q2.m8497O();
                                if (!z14 || m8497O17 == obj2) {
                                    final InterfaceC5044e interfaceC5044e5 = interfaceC5044e2;
                                    interfaceC5122Z34 = interfaceC5122Z43;
                                    obj3 = obj2;
                                    list4 = list2;
                                    interfaceC5122Z35 = interfaceC5122Z14;
                                    interfaceC5122Z36 = interfaceC5122Z19;
                                    interfaceC5042c2 = interfaceC5042c8;
                                    final Context context5 = context3;
                                    interfaceC5122Z28 = interfaceC5122Z7;
                                    interfaceC5042c3 = interfaceC5042c;
                                    interfaceC5122Z29 = interfaceC5122Z8;
                                    interfaceC5122Z30 = interfaceC5122Z11;
                                    interfaceC5122Z31 = m8606z7;
                                    interfaceC5122Z24 = interfaceC5122Z21;
                                    final InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z18;
                                    final InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z26;
                                    Object obj17 = new InterfaceC5040a() { // from class: S4.Z0
                                        @Override // p186V6.InterfaceC5040a
                                        /* renamed from: a */
                                        public final Object mo15a() {
                                            ArrayList m7292d = AbstractC4112T0.m7292d(list4, (Set) interfaceC5122Z35.getValue(), ((Boolean) interfaceC5122Z15.getValue()).booleanValue());
                                            EnumC2935s enumC2935s3 = (EnumC2935s) interfaceC5122Z45.getValue();
                                            boolean booleanValue4 = ((Boolean) interfaceC5122Z42.getValue()).booleanValue();
                                            Category category7 = (Category) interfaceC5122Z36.getValue();
                                            String str6 = (String) interfaceC5122Z34.getValue();
                                            boolean booleanValue5 = ((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                                            interfaceC5122Z44.setValue(Boolean.FALSE);
                                            Boolean bool2 = Boolean.TRUE;
                                            InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z41;
                                            interfaceC5122Z46.setValue(bool2);
                                            AbstractC7635F.m13243x(c10207e3, null, null, new C4144e1(context5, i14, media, category7, str6, m7290b, m7292d, enumC2935s3, booleanValue4, booleanValue5, interfaceC5044e5, interfaceC5122Z46, null), 3);
                                            return C0900B.f3255a;
                                        }
                                    };
                                    interfaceC5122Z18 = interfaceC5122Z44;
                                    interfaceC5122Z41 = interfaceC5122Z41;
                                    c5155q4 = c5155q;
                                    c5155q4.m8525i0(obj17);
                                    m8497O17 = obj17;
                                } else {
                                    obj3 = obj2;
                                    list4 = list2;
                                    interfaceC5122Z35 = interfaceC5122Z14;
                                    interfaceC5122Z41 = interfaceC5122Z41;
                                    interfaceC5122Z36 = interfaceC5122Z19;
                                    interfaceC5042c2 = interfaceC5042c8;
                                    interfaceC5122Z34 = interfaceC5122Z43;
                                    interfaceC5122Z28 = interfaceC5122Z7;
                                    interfaceC5042c3 = interfaceC5042c;
                                    interfaceC5122Z29 = interfaceC5122Z8;
                                    interfaceC5122Z30 = interfaceC5122Z11;
                                    interfaceC5122Z31 = m8606z7;
                                    interfaceC5122Z24 = interfaceC5122Z21;
                                    c5155q4 = c5155q2;
                                }
                                c5155q4.m8536q(false);
                                List list6 = list4;
                                interfaceC5122Z32 = interfaceC5122Z35;
                                interfaceC5122Z22 = interfaceC5122Z18;
                                interfaceC5122Z25 = interfaceC5122Z36;
                                interfaceC5122Z27 = interfaceC5122Z34;
                                C5155q c5155q6 = c5155q4;
                                AbstractC4112T0.m7289a(preferred, str, best, list6, set2, booleanValue2, size2, category6, interfaceC5042c9, str5, interfaceC5042c10, m7290b, list5, interfaceC5042c11, m7153D, interfaceC5042c12, enumC2935s2, interfaceC5042c13, interfaceC3408l, interfaceC5042c14, booleanValue3, interfaceC5042c15, interfaceC5044e4, interfaceC5042c16, interfaceC5042c17, interfaceC5040a, (InterfaceC5040a) m8497O17, c5155q6, (i8 >> 6) & 112);
                                list3 = list6;
                                c5155q3 = c5155q6;
                            }
                            z13 = true;
                            z14 = z13 | m8524i4;
                            m8497O17 = c5155q2.m8497O();
                            if (z14) {
                            }
                            final InterfaceC5044e interfaceC5044e52 = interfaceC5044e2;
                            interfaceC5122Z34 = interfaceC5122Z43;
                            obj3 = obj2;
                            list4 = list2;
                            interfaceC5122Z35 = interfaceC5122Z14;
                            interfaceC5122Z36 = interfaceC5122Z19;
                            interfaceC5042c2 = interfaceC5042c8;
                            final Context context52 = context3;
                            interfaceC5122Z28 = interfaceC5122Z7;
                            interfaceC5042c3 = interfaceC5042c;
                            interfaceC5122Z29 = interfaceC5122Z8;
                            interfaceC5122Z30 = interfaceC5122Z11;
                            interfaceC5122Z31 = m8606z7;
                            interfaceC5122Z24 = interfaceC5122Z21;
                            final InterfaceC5122Z interfaceC5122Z442 = interfaceC5122Z18;
                            final InterfaceC5122Z interfaceC5122Z452 = interfaceC5122Z26;
                            Object obj172 = new InterfaceC5040a() { // from class: S4.Z0
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    ArrayList m7292d = AbstractC4112T0.m7292d(list4, (Set) interfaceC5122Z35.getValue(), ((Boolean) interfaceC5122Z15.getValue()).booleanValue());
                                    EnumC2935s enumC2935s3 = (EnumC2935s) interfaceC5122Z452.getValue();
                                    boolean booleanValue4 = ((Boolean) interfaceC5122Z42.getValue()).booleanValue();
                                    Category category7 = (Category) interfaceC5122Z36.getValue();
                                    String str6 = (String) interfaceC5122Z34.getValue();
                                    boolean booleanValue5 = ((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                                    interfaceC5122Z442.setValue(Boolean.FALSE);
                                    Boolean bool2 = Boolean.TRUE;
                                    InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z41;
                                    interfaceC5122Z46.setValue(bool2);
                                    AbstractC7635F.m13243x(c10207e3, null, null, new C4144e1(context52, i14, media, category7, str6, m7290b, m7292d, enumC2935s3, booleanValue4, booleanValue5, interfaceC5044e52, interfaceC5122Z46, null), 3);
                                    return C0900B.f3255a;
                                }
                            };
                            interfaceC5122Z18 = interfaceC5122Z442;
                            interfaceC5122Z41 = interfaceC5122Z41;
                            c5155q4 = c5155q;
                            c5155q4.m8525i0(obj172);
                            m8497O17 = obj172;
                            c5155q4.m8536q(false);
                            List list62 = list4;
                            interfaceC5122Z32 = interfaceC5122Z35;
                            interfaceC5122Z22 = interfaceC5122Z18;
                            interfaceC5122Z25 = interfaceC5122Z36;
                            interfaceC5122Z27 = interfaceC5122Z34;
                            C5155q c5155q62 = c5155q4;
                            AbstractC4112T0.m7289a(preferred, str, best, list62, set2, booleanValue2, size2, category6, interfaceC5042c9, str5, interfaceC5042c10, m7290b, list5, interfaceC5042c11, m7153D, interfaceC5042c12, enumC2935s2, interfaceC5042c13, interfaceC3408l, interfaceC5042c14, booleanValue3, interfaceC5042c15, interfaceC5044e4, interfaceC5042c16, interfaceC5042c17, interfaceC5040a, (InterfaceC5040a) m8497O17, c5155q62, (i8 >> 6) & 112);
                            list3 = list62;
                            c5155q3 = c5155q62;
                        } else {
                            obj3 = obj2;
                            c5155q3 = c5155q2;
                            interfaceC5122Z22 = interfaceC5122Z18;
                            interfaceC5122Z23 = interfaceC5122Z20;
                            list3 = list2;
                            interfaceC5122Z24 = interfaceC5122Z21;
                            interfaceC5122Z25 = interfaceC5122Z19;
                            interfaceC5042c2 = interfaceC5042c8;
                            interfaceC5122Z26 = interfaceC5122Z13;
                            interfaceC5122Z27 = interfaceC5122Z17;
                            interfaceC5122Z28 = interfaceC5122Z7;
                            interfaceC5042c3 = interfaceC5042c;
                            interfaceC5122Z29 = interfaceC5122Z8;
                            interfaceC5122Z30 = interfaceC5122Z11;
                            interfaceC5122Z31 = m8606z7;
                            interfaceC5122Z32 = interfaceC5122Z14;
                        }
                        final int i19 = 0;
                        c5155q3.m8536q(false);
                        c4095n0 = (C4095N0) interfaceC5122Z24.getValue();
                        c5155q3.m8506Y(490723727);
                        if (c4095n0 == null) {
                            str3 = "?";
                            obj5 = obj3;
                            interfaceC5042c4 = interfaceC5042c2;
                        } else {
                            EpisodeItem episodeItem2 = c4095n0.f15014a;
                            String m8443n = AbstractC5147m.m8443n("Remove episode ", episodeItem2.getDisplayNumber(), "?");
                            String str6 = media.getTitle().getPreferred() + " · Episode " + episodeItem2.getDisplayNumber() + " goes from this device, along with its MP4 copy in Downloads when one exists. Your watch progress is untouched.";
                            c5155q3.m8506Y(-1746271574);
                            final InterfaceC5042c interfaceC5042c18 = interfaceC5042c2;
                            final InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z24;
                            boolean m8520g15 = c5155q3.m8520g(interfaceC5042c18) | c5155q3.m8520g(c4095n0) | c5155q3.m8520g(interfaceC5122Z46);
                            Object m8497O39 = c5155q3.m8497O();
                            if (m8520g15) {
                                obj4 = obj3;
                            } else {
                                obj4 = obj3;
                            }
                            m8497O39 = new InterfaceC5040a() { // from class: S4.a1
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i19) {
                                        case 0:
                                            interfaceC5042c18.mo350c(c4095n0);
                                            interfaceC5122Z46.setValue(null);
                                            break;
                                        default:
                                            interfaceC5042c18.mo350c(c4095n0);
                                            interfaceC5122Z46.setValue(null);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q3.m8525i0(m8497O39);
                            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O39;
                            boolean m16445I7 = AbstractC10303E.m16445I(c5155q3, false, 5004770, interfaceC5122Z46);
                            Object m8497O40 = c5155q3.m8497O();
                            if (m16445I7 || m8497O40 == obj4) {
                                m8497O40 = new C3880e2(14, interfaceC5122Z46);
                                c5155q3.m8525i0(m8497O40);
                            }
                            c5155q3.m8536q(false);
                            str3 = "?";
                            obj5 = obj4;
                            interfaceC5042c4 = interfaceC5042c18;
                            AbstractC4582z.m7604c("Remove download", m8443n, str6, "Remove episode", interfaceC5040a2, (InterfaceC5040a) m8497O40, null, null, false, false, null, c5155q3, 3078, 1984);
                        }
                        c5155q3.m8536q(false);
                        c4095n02 = (C4095N0) interfaceC5122Z23.getValue();
                        c5155q3.m8506Y(490744963);
                        if (c4095n02 == null) {
                            obj7 = obj5;
                        } else {
                            String str7 = "Stop downloading episode " + c4095n02.f15014a.getDisplayNumber() + str3;
                            c5155q3.m8506Y(-1746271574);
                            final InterfaceC5042c interfaceC5042c19 = interfaceC5042c4;
                            final InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z23;
                            boolean m8520g16 = c5155q3.m8520g(interfaceC5042c19) | c5155q3.m8520g(c4095n02) | c5155q3.m8520g(interfaceC5122Z47);
                            Object m8497O41 = c5155q3.m8497O();
                            if (m8520g16) {
                                obj6 = obj5;
                            } else {
                                obj6 = obj5;
                                if (m8497O41 != obj6) {
                                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O41;
                                    m16445I = AbstractC10303E.m16445I(c5155q3, false, 5004770, interfaceC5122Z47);
                                    m8497O14 = c5155q3.m8497O();
                                    if (!m16445I || m8497O14 == obj6) {
                                        m8497O14 = new C3880e2(12, interfaceC5122Z47);
                                        c5155q3.m8525i0(m8497O14);
                                    }
                                    c5155q3.m8536q(false);
                                    obj7 = obj6;
                                    AbstractC4582z.m7604c("Stop download", str7, "The part already fetched is discarded. Nothing else about the episode changes.", "Stop download", interfaceC5040a3, (InterfaceC5040a) m8497O14, null, null, false, false, null, c5155q3, 3462, 1984);
                                }
                            }
                            final int i20 = 1;
                            m8497O41 = new InterfaceC5040a() { // from class: S4.a1
                                @Override // p186V6.InterfaceC5040a
                                /* renamed from: a */
                                public final Object mo15a() {
                                    switch (i20) {
                                        case 0:
                                            interfaceC5042c19.mo350c(c4095n02);
                                            interfaceC5122Z47.setValue(null);
                                            break;
                                        default:
                                            interfaceC5042c19.mo350c(c4095n02);
                                            interfaceC5122Z47.setValue(null);
                                            break;
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q3.m8525i0(m8497O41);
                            InterfaceC5040a interfaceC5040a32 = (InterfaceC5040a) m8497O41;
                            m16445I = AbstractC10303E.m16445I(c5155q3, false, 5004770, interfaceC5122Z47);
                            m8497O14 = c5155q3.m8497O();
                            if (!m16445I) {
                            }
                            m8497O14 = new C3880e2(12, interfaceC5122Z47);
                            c5155q3.m8525i0(m8497O14);
                            c5155q3.m8536q(false);
                            obj7 = obj6;
                            AbstractC4582z.m7604c("Stop download", str7, "The part already fetched is discarded. Nothing else about the episode changes.", "Stop download", interfaceC5040a32, (InterfaceC5040a) m8497O14, null, null, false, false, null, c5155q3, 3462, 1984);
                        }
                        c5155q3.m8536q(false);
                        c5155q3.m8506Y(-1746271574);
                        InterfaceC5042c interfaceC5042c20 = interfaceC5042c3;
                        InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z28;
                        InterfaceC5122Z interfaceC5122Z49 = interfaceC5122Z31;
                        m8520g7 = c5155q3.m8520g(interfaceC5042c20) | c5155q3.m8520g(interfaceC5122Z48) | c5155q3.m8520g(interfaceC5122Z49);
                        m8497O15 = c5155q3.m8497O();
                        Object obj18 = obj7;
                        if (!m8520g7 || m8497O15 == obj18) {
                            m8497O15 = new C3879e1(interfaceC5042c20, interfaceC5122Z48, interfaceC5122Z49, 1);
                            c5155q3.m8525i0(m8497O15);
                        }
                        InterfaceC5042c interfaceC5042c21 = (InterfaceC5042c) m8497O15;
                        InterfaceC5122Z interfaceC5122Z50 = interfaceC5122Z25;
                        InterfaceC5122Z interfaceC5122Z51 = interfaceC5122Z27;
                        InterfaceC5122Z interfaceC5122Z52 = interfaceC5122Z29;
                        InterfaceC5122Z interfaceC5122Z53 = interfaceC5122Z30;
                        InterfaceC5122Z interfaceC5122Z54 = interfaceC5122Z32;
                        boolean m16445I8 = AbstractC10303E.m16445I(c5155q3, false, -1224400529, interfaceC5122Z50) | c5155q3.m8520g(interfaceC5122Z51) | c5155q3.m8520g(interfaceC5122Z52) | c5155q3.m8520g(interfaceC5122Z53) | c5155q3.m8520g(interfaceC5122Z54);
                        if (((i8 & 458752) ^ 196608) > 131072) {
                            z11 = z9;
                        } else {
                            z11 = z9;
                        }
                        if ((i8 & 196608) != 131072) {
                            z12 = false;
                            InterfaceC5122Z interfaceC5122Z55 = interfaceC5122Z22;
                            m8524i2 = m16445I8 | z12 | c5155q3.m8524i(list) | c5155q3.m8520g(interfaceC5122Z55);
                            m8497O16 = c5155q3.m8497O();
                            if (!m8524i2 || m8497O16 == obj18) {
                                Object c4118v0 = new C4118V0(z11, list, interfaceC5122Z50, interfaceC5122Z52, interfaceC5122Z51, interfaceC5122Z53, interfaceC5122Z26, interfaceC5122Z54, interfaceC5122Z55);
                                c5155q3.m8525i0(c4118v0);
                                m8497O16 = c4118v0;
                            }
                            c5155q3.m8536q(false);
                            C4115U0 c4115u0 = new C4115U0(interfaceC5042c6, interfaceC5042c21, interfaceC5044e3, (InterfaceC5040a) m8497O16, list3.size(), ((Boolean) interfaceC5122Z41.getValue()).booleanValue());
                            c5155q3.m8536q(false);
                            return c4115u0;
                        }
                        z12 = true;
                        InterfaceC5122Z interfaceC5122Z552 = interfaceC5122Z22;
                        m8524i2 = m16445I8 | z12 | c5155q3.m8524i(list) | c5155q3.m8520g(interfaceC5122Z552);
                        m8497O16 = c5155q3.m8497O();
                        if (!m8524i2) {
                        }
                        Object c4118v02 = new C4118V0(z11, list, interfaceC5122Z50, interfaceC5122Z52, interfaceC5122Z51, interfaceC5122Z53, interfaceC5122Z26, interfaceC5122Z54, interfaceC5122Z552);
                        c5155q3.m8525i0(c4118v02);
                        m8497O16 = c4118v02;
                        c5155q3.m8536q(false);
                        C4115U0 c4115u02 = new C4115U0(interfaceC5042c6, interfaceC5042c21, interfaceC5044e3, (InterfaceC5040a) m8497O16, list3.size(), ((Boolean) interfaceC5122Z41.getValue()).booleanValue());
                        c5155q3.m8536q(false);
                        return c4115u02;
                    }
                } else {
                    obj2 = obj;
                }
                List m19510E = AbstractC12295c.m19510E((List) m8606z.getValue(), (List) m8606z3.getValue());
                ArrayList arrayList = new ArrayList();
                for (Object obj19 : m19510E) {
                    InterfaceC5122Z interfaceC5122Z56 = interfaceC5122Z5;
                    if (((C3356a2) obj19).m5994f()) {
                        arrayList.add(obj19);
                    }
                    interfaceC5122Z5 = interfaceC5122Z56;
                }
                interfaceC5122Z7 = interfaceC5122Z5;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
                size = arrayList.size();
                interfaceC5122Z8 = interfaceC5122Z;
                for (i13 = 0; i13 < size; i13++) {
                    arrayList2.add(((C3356a2) arrayList.get(i13)).f12094a);
                }
                m8497O26 = AbstractC1147p.m2337w1(arrayList2);
                c5155q.m8525i0(m8497O26);
                Set set3 = (Set) m8497O26;
                m17939u = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O = c5155q.m8497O();
                if (!m17939u) {
                }
                m8497O = AbstractC5157r.m8564S(category, c5112u);
                c5155q.m8525i0(m8497O);
                interfaceC5122Z9 = (InterfaceC5122Z) m8497O;
                m17939u2 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O2 = c5155q.m8497O();
                if (!m17939u2) {
                }
                m8497O2 = AbstractC5157r.m8564S((String) interfaceC5122Z8.getValue(), c5112u);
                c5155q.m8525i0(m8497O2);
                interfaceC5122Z10 = (InterfaceC5122Z) m8497O2;
                c5155q.m8536q(false);
                Category category32 = (Category) interfaceC5122Z9.getValue();
                c5155q.m8506Y(-1224400529);
                m8520g2 = c5155q.m8520g(list) | c5155q.m8516e(i12) | c5155q.m8516e(category32.ordinal()) | c5155q.m8520g(set3);
                m8497O3 = c5155q.m8497O();
                if (m8520g2) {
                }
                C3250A c3250a22 = C3250A.f11730a;
                interfaceC5122Z11 = interfaceC5122Z4;
                m8497O3 = C3250A.m5754d(list, i12, ((Category) interfaceC5122Z9.getValue()).getApi(), null, set3);
                c5155q.m8525i0(m8497O3);
                list2 = (List) m8497O3;
                m17939u3 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O4 = c5155q.m8497O();
                if (!m17939u3) {
                }
                Object m8564S22 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8564S22);
                m8497O4 = m8564S22;
                InterfaceC5122Z interfaceC5122Z402 = (InterfaceC5122Z) m8497O4;
                c5155q.m8536q(false);
                Object obj152 = (String) interfaceC5122Z10.getValue();
                Category category42 = (Category) interfaceC5122Z9.getValue();
                c5155q.m8506Y(-1633490746);
                m8520g3 = c5155q.m8520g(obj152) | c5155q.m8516e(category42.ordinal());
                m8497O5 = c5155q.m8497O();
                if (!m8520g3) {
                }
                C12263z1 c12263z12 = C12263z1.f51811a;
                m8497O5 = C12263z1.m19483k((String) interfaceC5122Z10.getValue(), (Category) interfaceC5122Z9.getValue());
                c5155q.m8525i0(m8497O5);
                List list52 = (List) m8497O5;
                c5155q.m8536q(false);
                final InterfaceC7631D c10207e32 = c10207e;
                m7290b = AbstractC4112T0.m7290b((SourceVariant) interfaceC5122Z402.getValue(), list52, (Category) interfaceC5122Z9.getValue(), m7153D(interfaceC5122Z6));
                c5155q.m8506Y(5004770);
                m8516e2 = c5155q.m8516e(i12);
                m8497O6 = c5155q.m8497O();
                if (!m8516e2) {
                }
                m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O6);
                interfaceC5122Z12 = (InterfaceC5122Z) m8497O6;
                m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
                if (m507h == obj2) {
                }
                interfaceC5122Z13 = (InterfaceC5122Z) m507h;
                m17939u4 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O7 = c5155q.m8497O();
                if (!m17939u4) {
                }
                m8497O7 = AbstractC5157r.m8564S(c1120b, c5112u);
                c5155q.m8525i0(m8497O7);
                interfaceC5122Z14 = (InterfaceC5122Z) m8497O7;
                m17939u5 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O8 = c5155q.m8497O();
                if (!m17939u5) {
                }
                m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O8);
                interfaceC5122Z15 = (InterfaceC5122Z) m8497O8;
                m17939u6 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O9 = c5155q.m8497O();
                if (!m17939u6) {
                }
                m8497O9 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O9);
                final InterfaceC5122Z interfaceC5122Z412 = (InterfaceC5122Z) m8497O9;
                m17939u7 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
                m8497O10 = c5155q.m8497O();
                if (!m17939u7) {
                }
                m8497O10 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O10);
                final InterfaceC5122Z interfaceC5122Z422 = (InterfaceC5122Z) m8497O10;
                m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
                if (m507h2 == obj2) {
                }
                interfaceC5122Z16 = (InterfaceC5122Z) m507h2;
                c5155q.m8536q(false);
                Object obj162 = (Set) interfaceC5122Z14.getValue();
                boolean booleanValue4 = ((Boolean) interfaceC5122Z15.getValue()).booleanValue();
                c5155q.m8506Y(-1746271574);
                m8520g4 = c5155q.m8520g(list2) | c5155q.m8520g(obj162) | c5155q.m8522h(booleanValue4);
                m8497O11 = c5155q.m8497O();
                if (!m8520g4) {
                }
                m8497O11 = (EpisodeItem) AbstractC1147p.m2301M0(AbstractC4112T0.m7292d(list2, (Set) interfaceC5122Z14.getValue(), ((Boolean) interfaceC5122Z15.getValue()).booleanValue()));
                c5155q.m8525i0(m8497O11);
                episodeItem = (EpisodeItem) m8497O11;
                c5155q.m8536q(false);
                Boolean bool2 = (Boolean) interfaceC5122Z12.getValue();
                bool2.getClass();
                Integer valueOf3 = Integer.valueOf(i12);
                String str42 = (String) interfaceC5122Z10.getValue();
                Category category52 = (Category) interfaceC5122Z9.getValue();
                EnumC2935s enumC2935s3 = (EnumC2935s) interfaceC5122Z13.getValue();
                Boolean valueOf22 = Boolean.valueOf(m7153D(interfaceC5122Z6));
                if (episodeItem != null) {
                }
                Object[] objArr2 = new Object[8];
                objArr2[0] = bool2;
                objArr2[1] = valueOf3;
                objArr2[2] = str42;
                objArr2[3] = category52;
                objArr2[c6] = m7290b;
                objArr2[5] = enumC2935s3;
                objArr2[6] = valueOf22;
                objArr2[7] = str2;
                c5155q.m8506Y(-1224400529);
                m8520g5 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8524i(interfaceC5044e) | c5155q.m8516e(i12) | c5155q.m8524i(context2) | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8516e(m7290b.ordinal()) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z6);
                Object m8497O272 = c5155q.m8497O();
                if (m8520g5) {
                }
                C5155q c5155q52 = c5155q;
                int i172 = i12;
                interfaceC5122Z17 = interfaceC5122Z10;
                context3 = context2;
                r42 = 0;
                c4141d1 = new C4141d1(episodeItem, context3, i172, m7290b, interfaceC5122Z16, interfaceC5122Z12, interfaceC5122Z13, interfaceC5044e, interfaceC5122Z9, interfaceC5122Z17, interfaceC5122Z6, null);
                i14 = i172;
                interfaceC5122Z18 = interfaceC5122Z12;
                interfaceC5044e2 = interfaceC5044e;
                interfaceC5122Z19 = interfaceC5122Z9;
                c5155q52.m8525i0(c4141d1);
                c5155q2 = c5155q52;
                c5155q2.m8536q(r42);
                AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) c4141d1, c5155q2);
                c5155q2.m8506Y(5004770);
                m8524i = c5155q2.m8524i(context3);
                m8497O12 = c5155q2.m8497O();
                if (!m8524i) {
                }
                m8497O12 = new C4124X0(context3, r42);
                c5155q2.m8525i0(m8497O12);
                InterfaceC5042c interfaceC5042c82 = (InterfaceC5042c) m8497O12;
                c5155q2.m8536q(r42);
                c5155q2.m8506Y(-1746271574);
                interfaceC5122Z20 = interfaceC5122Z3;
                interfaceC5122Z21 = interfaceC5122Z2;
                m8520g6 = c5155q2.m8520g(interfaceC5042c7) | c5155q2.m8520g(interfaceC5122Z20) | c5155q2.m8520g(interfaceC5122Z21);
                m8497O13 = c5155q2.m8497O();
                if (!m8520g6) {
                }
                m8497O13 = new C3036d(interfaceC5042c7, interfaceC5122Z20, interfaceC5122Z21, 7);
                c5155q2.m8525i0(m8497O13);
                InterfaceC5044e interfaceC5044e32 = (InterfaceC5044e) m8497O13;
                if (((Boolean) AbstractC10303E.m16465s(c5155q2, false, 490600422, interfaceC5122Z18)).booleanValue()) {
                }
                final int i192 = 0;
                c5155q3.m8536q(false);
                c4095n0 = (C4095N0) interfaceC5122Z24.getValue();
                c5155q3.m8506Y(490723727);
                if (c4095n0 == null) {
                }
                c5155q3.m8536q(false);
                c4095n02 = (C4095N0) interfaceC5122Z23.getValue();
                c5155q3.m8506Y(490744963);
                if (c4095n02 == null) {
                }
                c5155q3.m8536q(false);
                c5155q3.m8506Y(-1746271574);
                InterfaceC5042c interfaceC5042c202 = interfaceC5042c3;
                InterfaceC5122Z interfaceC5122Z482 = interfaceC5122Z28;
                InterfaceC5122Z interfaceC5122Z492 = interfaceC5122Z31;
                m8520g7 = c5155q3.m8520g(interfaceC5042c202) | c5155q3.m8520g(interfaceC5122Z482) | c5155q3.m8520g(interfaceC5122Z492);
                m8497O15 = c5155q3.m8497O();
                Object obj182 = obj7;
                if (!m8520g7) {
                }
                m8497O15 = new C3879e1(interfaceC5042c202, interfaceC5122Z482, interfaceC5122Z492, 1);
                c5155q3.m8525i0(m8497O15);
                InterfaceC5042c interfaceC5042c212 = (InterfaceC5042c) m8497O15;
                InterfaceC5122Z interfaceC5122Z502 = interfaceC5122Z25;
                InterfaceC5122Z interfaceC5122Z512 = interfaceC5122Z27;
                InterfaceC5122Z interfaceC5122Z522 = interfaceC5122Z29;
                InterfaceC5122Z interfaceC5122Z532 = interfaceC5122Z30;
                InterfaceC5122Z interfaceC5122Z542 = interfaceC5122Z32;
                boolean m16445I82 = AbstractC10303E.m16445I(c5155q3, false, -1224400529, interfaceC5122Z502) | c5155q3.m8520g(interfaceC5122Z512) | c5155q3.m8520g(interfaceC5122Z522) | c5155q3.m8520g(interfaceC5122Z532) | c5155q3.m8520g(interfaceC5122Z542);
                if (((i8 & 458752) ^ 196608) > 131072) {
                }
                if ((i8 & 196608) != 131072) {
                }
                z12 = true;
                InterfaceC5122Z interfaceC5122Z5522 = interfaceC5122Z22;
                m8524i2 = m16445I82 | z12 | c5155q3.m8524i(list) | c5155q3.m8520g(interfaceC5122Z5522);
                m8497O16 = c5155q3.m8497O();
                if (!m8524i2) {
                }
                Object c4118v022 = new C4118V0(z11, list, interfaceC5122Z502, interfaceC5122Z522, interfaceC5122Z512, interfaceC5122Z532, interfaceC5122Z26, interfaceC5122Z542, interfaceC5122Z5522);
                c5155q3.m8525i0(c4118v022);
                m8497O16 = c4118v022;
                c5155q3.m8536q(false);
                C4115U0 c4115u022 = new C4115U0(interfaceC5042c6, interfaceC5042c212, interfaceC5044e32, (InterfaceC5040a) m8497O16, list3.size(), ((Boolean) interfaceC5122Z412.getValue()).booleanValue());
                c5155q3.m8536q(false);
                return c4115u022;
            }
        } else {
            context = context4;
        }
        z8 = true;
        m8516e = z8 | m8520g10 | c5155q.m8516e(category2.ordinal()) | c5155q.m8520g(m8606z4) | c5155q.m8520g(m8606z6) | c5155q.m8520g(m8606z5);
        Object m8497O252 = c5155q.m8497O();
        if (m8516e) {
        }
        interfaceC5122Z = m8606z4;
        c10207e = c10207e2;
        i11 = i16;
        obj = obj11;
        i12 = i10;
        context2 = context;
        category = category2;
        interfaceC5122Z2 = interfaceC5122Z38;
        z9 = z16;
        interfaceC5122Z3 = interfaceC5122Z39;
        c6 = 4;
        interfaceC5122Z4 = m8606z5;
        interfaceC5122Z5 = interfaceC5122Z37;
        interfaceC5122Z6 = m8606z6;
        z10 = false;
        c4121w0 = new C4121W0(interfaceC5042c5, c10207e, interfaceC5122Z5, context2, i12, media, category, interfaceC5044e, interfaceC5122Z, interfaceC5122Z6, interfaceC5122Z4);
        interfaceC5042c = interfaceC5042c5;
        c5155q.m8525i0(c4121w0);
        InterfaceC5042c interfaceC5042c72 = (InterfaceC5042c) c4121w0;
        c5155q.m8536q(z10);
        Object obj132 = (List) m8606z.getValue();
        Object obj142 = (List) m8606z3.getValue();
        c5155q.m8506Y(-1633490746);
        m8520g = c5155q.m8520g(obj132) | c5155q.m8520g(obj142);
        Object m8497O262 = c5155q.m8497O();
        if (m8520g) {
        }
        List m19510E2 = AbstractC12295c.m19510E((List) m8606z.getValue(), (List) m8606z3.getValue());
        ArrayList arrayList3 = new ArrayList();
        while (r14.hasNext()) {
        }
        interfaceC5122Z7 = interfaceC5122Z5;
        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
        size = arrayList3.size();
        interfaceC5122Z8 = interfaceC5122Z;
        while (i13 < size) {
        }
        m8497O262 = AbstractC1147p.m2337w1(arrayList22);
        c5155q.m8525i0(m8497O262);
        Set set32 = (Set) m8497O262;
        m17939u = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O = c5155q.m8497O();
        if (!m17939u) {
        }
        m8497O = AbstractC5157r.m8564S(category, c5112u);
        c5155q.m8525i0(m8497O);
        interfaceC5122Z9 = (InterfaceC5122Z) m8497O;
        m17939u2 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O2 = c5155q.m8497O();
        if (!m17939u2) {
        }
        m8497O2 = AbstractC5157r.m8564S((String) interfaceC5122Z8.getValue(), c5112u);
        c5155q.m8525i0(m8497O2);
        interfaceC5122Z10 = (InterfaceC5122Z) m8497O2;
        c5155q.m8536q(false);
        Category category322 = (Category) interfaceC5122Z9.getValue();
        c5155q.m8506Y(-1224400529);
        m8520g2 = c5155q.m8520g(list) | c5155q.m8516e(i12) | c5155q.m8516e(category322.ordinal()) | c5155q.m8520g(set32);
        m8497O3 = c5155q.m8497O();
        if (m8520g2) {
        }
        C3250A c3250a222 = C3250A.f11730a;
        interfaceC5122Z11 = interfaceC5122Z4;
        m8497O3 = C3250A.m5754d(list, i12, ((Category) interfaceC5122Z9.getValue()).getApi(), null, set32);
        c5155q.m8525i0(m8497O3);
        list2 = (List) m8497O3;
        m17939u3 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O4 = c5155q.m8497O();
        if (!m17939u3) {
        }
        Object m8564S222 = AbstractC5157r.m8564S(null, c5112u);
        c5155q.m8525i0(m8564S222);
        m8497O4 = m8564S222;
        InterfaceC5122Z interfaceC5122Z4022 = (InterfaceC5122Z) m8497O4;
        c5155q.m8536q(false);
        Object obj1522 = (String) interfaceC5122Z10.getValue();
        Category category422 = (Category) interfaceC5122Z9.getValue();
        c5155q.m8506Y(-1633490746);
        m8520g3 = c5155q.m8520g(obj1522) | c5155q.m8516e(category422.ordinal());
        m8497O5 = c5155q.m8497O();
        if (!m8520g3) {
        }
        C12263z1 c12263z122 = C12263z1.f51811a;
        m8497O5 = C12263z1.m19483k((String) interfaceC5122Z10.getValue(), (Category) interfaceC5122Z9.getValue());
        c5155q.m8525i0(m8497O5);
        List list522 = (List) m8497O5;
        c5155q.m8536q(false);
        final InterfaceC7631D c10207e322 = c10207e;
        m7290b = AbstractC4112T0.m7290b((SourceVariant) interfaceC5122Z4022.getValue(), list522, (Category) interfaceC5122Z9.getValue(), m7153D(interfaceC5122Z6));
        c5155q.m8506Y(5004770);
        m8516e2 = c5155q.m8516e(i12);
        m8497O6 = c5155q.m8497O();
        if (!m8516e2) {
        }
        m8497O6 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        c5155q.m8525i0(m8497O6);
        interfaceC5122Z12 = (InterfaceC5122Z) m8497O6;
        m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h == obj2) {
        }
        interfaceC5122Z13 = (InterfaceC5122Z) m507h;
        m17939u4 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O7 = c5155q.m8497O();
        if (!m17939u4) {
        }
        m8497O7 = AbstractC5157r.m8564S(c1120b, c5112u);
        c5155q.m8525i0(m8497O7);
        interfaceC5122Z14 = (InterfaceC5122Z) m8497O7;
        m17939u5 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O8 = c5155q.m8497O();
        if (!m17939u5) {
        }
        m8497O8 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        c5155q.m8525i0(m8497O8);
        interfaceC5122Z15 = (InterfaceC5122Z) m8497O8;
        m17939u6 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O9 = c5155q.m8497O();
        if (!m17939u6) {
        }
        m8497O9 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        c5155q.m8525i0(m8497O9);
        final InterfaceC5122Z interfaceC5122Z4122 = (InterfaceC5122Z) m8497O9;
        m17939u7 = AbstractC10980c.m17939u(5004770, i12, c5155q, false);
        m8497O10 = c5155q.m8497O();
        if (!m17939u7) {
        }
        m8497O10 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
        c5155q.m8525i0(m8497O10);
        final InterfaceC5122Z interfaceC5122Z4222 = (InterfaceC5122Z) m8497O10;
        m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
        if (m507h2 == obj2) {
        }
        interfaceC5122Z16 = (InterfaceC5122Z) m507h2;
        c5155q.m8536q(false);
        Object obj1622 = (Set) interfaceC5122Z14.getValue();
        boolean booleanValue42 = ((Boolean) interfaceC5122Z15.getValue()).booleanValue();
        c5155q.m8506Y(-1746271574);
        m8520g4 = c5155q.m8520g(list2) | c5155q.m8520g(obj1622) | c5155q.m8522h(booleanValue42);
        m8497O11 = c5155q.m8497O();
        if (!m8520g4) {
        }
        m8497O11 = (EpisodeItem) AbstractC1147p.m2301M0(AbstractC4112T0.m7292d(list2, (Set) interfaceC5122Z14.getValue(), ((Boolean) interfaceC5122Z15.getValue()).booleanValue()));
        c5155q.m8525i0(m8497O11);
        episodeItem = (EpisodeItem) m8497O11;
        c5155q.m8536q(false);
        Boolean bool22 = (Boolean) interfaceC5122Z12.getValue();
        bool22.getClass();
        Integer valueOf32 = Integer.valueOf(i12);
        String str422 = (String) interfaceC5122Z10.getValue();
        Category category522 = (Category) interfaceC5122Z9.getValue();
        EnumC2935s enumC2935s32 = (EnumC2935s) interfaceC5122Z13.getValue();
        Boolean valueOf222 = Boolean.valueOf(m7153D(interfaceC5122Z6));
        if (episodeItem != null) {
        }
        Object[] objArr22 = new Object[8];
        objArr22[0] = bool22;
        objArr22[1] = valueOf32;
        objArr22[2] = str422;
        objArr22[3] = category522;
        objArr22[c6] = m7290b;
        objArr22[5] = enumC2935s32;
        objArr22[6] = valueOf222;
        objArr22[7] = str2;
        c5155q.m8506Y(-1224400529);
        m8520g5 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z12) | c5155q.m8524i(interfaceC5044e) | c5155q.m8516e(i12) | c5155q.m8524i(context2) | c5155q.m8520g(interfaceC5122Z9) | c5155q.m8516e(m7290b.ordinal()) | c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(interfaceC5122Z6);
        Object m8497O2722 = c5155q.m8497O();
        if (m8520g5) {
        }
        C5155q c5155q522 = c5155q;
        int i1722 = i12;
        interfaceC5122Z17 = interfaceC5122Z10;
        context3 = context2;
        r42 = 0;
        c4141d1 = new C4141d1(episodeItem, context3, i1722, m7290b, interfaceC5122Z16, interfaceC5122Z12, interfaceC5122Z13, interfaceC5044e, interfaceC5122Z9, interfaceC5122Z17, interfaceC5122Z6, null);
        i14 = i1722;
        interfaceC5122Z18 = interfaceC5122Z12;
        interfaceC5044e2 = interfaceC5044e;
        interfaceC5122Z19 = interfaceC5122Z9;
        c5155q522.m8525i0(c4141d1);
        c5155q2 = c5155q522;
        c5155q2.m8536q(r42);
        AbstractC5157r.m8590j(objArr22, (InterfaceC5044e) c4141d1, c5155q2);
        c5155q2.m8506Y(5004770);
        m8524i = c5155q2.m8524i(context3);
        m8497O12 = c5155q2.m8497O();
        if (!m8524i) {
        }
        m8497O12 = new C4124X0(context3, r42);
        c5155q2.m8525i0(m8497O12);
        InterfaceC5042c interfaceC5042c822 = (InterfaceC5042c) m8497O12;
        c5155q2.m8536q(r42);
        c5155q2.m8506Y(-1746271574);
        interfaceC5122Z20 = interfaceC5122Z3;
        interfaceC5122Z21 = interfaceC5122Z2;
        m8520g6 = c5155q2.m8520g(interfaceC5042c72) | c5155q2.m8520g(interfaceC5122Z20) | c5155q2.m8520g(interfaceC5122Z21);
        m8497O13 = c5155q2.m8497O();
        if (!m8520g6) {
        }
        m8497O13 = new C3036d(interfaceC5042c72, interfaceC5122Z20, interfaceC5122Z21, 7);
        c5155q2.m8525i0(m8497O13);
        InterfaceC5044e interfaceC5044e322 = (InterfaceC5044e) m8497O13;
        if (((Boolean) AbstractC10303E.m16465s(c5155q2, false, 490600422, interfaceC5122Z18)).booleanValue()) {
        }
        final int i1922 = 0;
        c5155q3.m8536q(false);
        c4095n0 = (C4095N0) interfaceC5122Z24.getValue();
        c5155q3.m8506Y(490723727);
        if (c4095n0 == null) {
        }
        c5155q3.m8536q(false);
        c4095n02 = (C4095N0) interfaceC5122Z23.getValue();
        c5155q3.m8506Y(490744963);
        if (c4095n02 == null) {
        }
        c5155q3.m8536q(false);
        c5155q3.m8506Y(-1746271574);
        InterfaceC5042c interfaceC5042c2022 = interfaceC5042c3;
        InterfaceC5122Z interfaceC5122Z4822 = interfaceC5122Z28;
        InterfaceC5122Z interfaceC5122Z4922 = interfaceC5122Z31;
        m8520g7 = c5155q3.m8520g(interfaceC5042c2022) | c5155q3.m8520g(interfaceC5122Z4822) | c5155q3.m8520g(interfaceC5122Z4922);
        m8497O15 = c5155q3.m8497O();
        Object obj1822 = obj7;
        if (!m8520g7) {
        }
        m8497O15 = new C3879e1(interfaceC5042c2022, interfaceC5122Z4822, interfaceC5122Z4922, 1);
        c5155q3.m8525i0(m8497O15);
        InterfaceC5042c interfaceC5042c2122 = (InterfaceC5042c) m8497O15;
        InterfaceC5122Z interfaceC5122Z5022 = interfaceC5122Z25;
        InterfaceC5122Z interfaceC5122Z5122 = interfaceC5122Z27;
        InterfaceC5122Z interfaceC5122Z5222 = interfaceC5122Z29;
        InterfaceC5122Z interfaceC5122Z5322 = interfaceC5122Z30;
        InterfaceC5122Z interfaceC5122Z5422 = interfaceC5122Z32;
        boolean m16445I822 = AbstractC10303E.m16445I(c5155q3, false, -1224400529, interfaceC5122Z5022) | c5155q3.m8520g(interfaceC5122Z5122) | c5155q3.m8520g(interfaceC5122Z5222) | c5155q3.m8520g(interfaceC5122Z5322) | c5155q3.m8520g(interfaceC5122Z5422);
        if (((i8 & 458752) ^ 196608) > 131072) {
        }
        if ((i8 & 196608) != 131072) {
        }
        z12 = true;
        InterfaceC5122Z interfaceC5122Z55222 = interfaceC5122Z22;
        m8524i2 = m16445I822 | z12 | c5155q3.m8524i(list) | c5155q3.m8520g(interfaceC5122Z55222);
        m8497O16 = c5155q3.m8497O();
        if (!m8524i2) {
        }
        Object c4118v0222 = new C4118V0(z11, list, interfaceC5122Z5022, interfaceC5122Z5222, interfaceC5122Z5122, interfaceC5122Z5322, interfaceC5122Z26, interfaceC5122Z5422, interfaceC5122Z55222);
        c5155q3.m8525i0(c4118v0222);
        m8497O16 = c4118v0222;
        c5155q3.m8536q(false);
        C4115U0 c4115u0222 = new C4115U0(interfaceC5042c6, interfaceC5042c2122, interfaceC5044e322, (InterfaceC5040a) m8497O16, list3.size(), ((Boolean) interfaceC5122Z4122.getValue()).booleanValue());
        c5155q3.m8536q(false);
        return c4115u0222;
    }

    /* renamed from: D */
    public static final boolean m7153D(InterfaceC5122Z interfaceC5122Z) {
        return ((Boolean) interfaceC5122Z.getValue()).booleanValue();
    }

    /* renamed from: E */
    public static Uri m7154E(Uri uri) {
        if (uri.getQueryParameter("CMCD") == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("CMCD")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    buildUpon.appendQueryParameter(str, it.next());
                }
            }
        }
        return buildUpon.build();
    }

    /* renamed from: F */
    public static final Object m7155F(AbstractC2997b abstractC2997b, EnumC6223p enumC6223p, InterfaceC5044e interfaceC5044e, AbstractC3103i abstractC3103i) {
        Object m13230k;
        if (enumC6223p != EnumC6223p.f24877n) {
            return (abstractC2997b.mo5283b() != EnumC6223p.f24876m && (m13230k = AbstractC7635F.m13230k(new C6189L(abstractC2997b, enumC6223p, interfaceC5044e, null), abstractC3103i)) == EnumC2975a.f10724m) ? m13230k : C0900B.f3255a;
        }
        throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
    }

    /* renamed from: G */
    public static List m7156G(String str) {
        List m12369r1 = AbstractC7049p.m12369r1(AbstractC2209P5.m4368j(str), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12369r1) {
            String str2 = (String) obj;
            int i8 = 0;
            while (true) {
                if (i8 >= str2.length()) {
                    arrayList.add(obj);
                    break;
                }
                if (!Character.isDigit(str2.charAt(i8))) {
                    break;
                }
                i8++;
            }
        }
        return AbstractC1147p.m2323i1(arrayList);
    }

    /* renamed from: H */
    public static Stream m7157H(AbstractC5065q abstractC5065q, Class cls) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new C5066r(abstractC5065q, cls), 273), false);
    }

    /* renamed from: I */
    public static final int m7158I(int i8, int i9) {
        return (i8 >>> (32 - i9)) & ((-i9) >> 31);
    }

    /* renamed from: a */
    public static final void m7159a(InterfaceC3138l interfaceC3138l, InterfaceC7725d interfaceC7725d, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(476043083);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q.m8520g(interfaceC3138l) : c5155q.m8524i(interfaceC3138l) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(interfaceC7725d) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = ((i9 & 14) == 4 || ((i9 & 8) != 0 && c5155q.m8520g(interfaceC3138l))) | ((i9 & 112) == 32);
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C3137k(interfaceC7725d, interfaceC3138l);
                c5155q.m8525i0(m8497O);
            }
            AbstractC7382i.m12761a((C3137k) m8497O, null, new C7396w(1, false, false), c6928a, c5155q, ((i9 << 3) & 7168) | 384, 2);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(interfaceC3138l, interfaceC7725d, c6928a, i8, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ba, code lost:
    
        if (r20 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d0, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00be, code lost:
    
        if (r20 != false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00ce, code lost:
    
        if (((r19 == r6 && !r20) || (r19 == r4 && r20)) == false) goto L73;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7160b(InterfaceC3138l interfaceC3138l, boolean z8, EnumC6306h enumC6306h, boolean z9, long j8, SuspendPointerInputElement suspendPointerInputElement, C5155q c5155q, int i8) {
        int i9;
        int i10;
        long j9;
        boolean z10;
        long j10;
        InterfaceC3138l interfaceC3138l2 = interfaceC3138l;
        c5155q.m8509a0(-843755800);
        if ((i8 & 6) == 0) {
            i9 = ((i8 & 8) == 0 ? c5155q.m8520g(interfaceC3138l2) : c5155q.m8524i(interfaceC3138l2) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8520g(enumC6306h) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8522h(z9) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q.m8520g(suspendPointerInputElement) ? 131072 : 65536;
        }
        if ((74899 & i9) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            j10 = j8;
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                i10 = i9 & (-57345);
                j9 = 9205357640488583168L;
            } else {
                c5155q.m8500S();
                i10 = i9 & (-57345);
                j9 = j8;
            }
            c5155q.m8537r();
            EnumC6306h enumC6306h2 = EnumC6306h.f25488n;
            EnumC6306h enumC6306h3 = EnumC6306h.f25487m;
            if (z8) {
                float f8 = AbstractC3104A.f11118a;
                if (enumC6306h == enumC6306h3) {
                }
                if (enumC6306h == enumC6306h2) {
                }
                z10 = false;
            } else {
                float f9 = AbstractC3104A.f11118a;
            }
            C7727f c7727f = z10 ? AbstractC7722a.f31594b : AbstractC7722a.f31593a;
            int i11 = i10 & 14;
            boolean m8522h = ((i10 & 112) == 32) | (i11 == 4 || ((i10 & 8) != 0 && c5155q.m8524i(interfaceC3138l2))) | c5155q.m8522h(z10);
            Object m8497O = c5155q.m8497O();
            if (m8522h || m8497O == C5145l.f20694a) {
                m8497O = new C3131e(interfaceC3138l2, z8, z10);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(suspendPointerInputElement, false, (InterfaceC5042c) m8497O);
            long j11 = j9;
            interfaceC3138l2 = interfaceC3138l;
            m7159a(interfaceC3138l2, c7727f, AbstractC6929b.m12224b(280174801, new C3129c((InterfaceC1614j1) c5155q.m8530l(AbstractC1652w0.f5737q), j11, z10, m5612a, interfaceC3138l), c5155q), c5155q, i11 | 384);
            j10 = j11;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3130d(interfaceC3138l2, z8, enumC6306h, z9, j10, suspendPointerInputElement, i8);
        }
    }

    /* renamed from: c */
    public static final void m7161c(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, boolean z8) {
        int i9;
        c5155q.m8509a0(2111672474);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if (((i9 | (c5155q.m8524i(interfaceC5040a) ? 32 : 16) | (c5155q.m8522h(z8) ? 256 : 128)) & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4759u.m7893n(c5155q, AbstractC7739r.m13358a(AbstractC6079e.m10222m(interfaceC7738q, AbstractC3104A.f11118a, AbstractC3104A.f11119b), new C3135i(interfaceC5040a, z8)));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3132f(interfaceC5040a, interfaceC7738q, z8, i8);
        }
    }

    /* renamed from: d */
    public static C1964k m7162d() {
        if (C1964k.f7090c) {
            return new C1964k();
        }
        return null;
    }

    /* renamed from: e */
    public static Object m7163e(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC4002a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* renamed from: f */
    public static final InterfaceC6902m m7164f(Throwable th) {
        AbstractC5444k.m9028h(th, "<this>");
        return AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C3173d(4)), 8);
    }

    /* renamed from: g */
    public static final void m7165g(int i8, int i9) {
        if (i9 > i8) {
            return;
        }
        throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i8) + ", " + Integer.valueOf(i9) + ").").toString());
    }

    /* renamed from: h */
    public static final C3625f m7166h(CharSequence charSequence) {
        Annotation[] annotationArr;
        int i8;
        int i9;
        long j8;
        int i10 = 0;
        byte b8 = 1;
        if (charSequence == null) {
            return null;
        }
        if (!(charSequence instanceof Spanned)) {
            return new C3625f(charSequence.toString(), null, 6);
        }
        Spanned spanned = (Spanned) charSequence;
        Annotation[] annotationArr2 = (Annotation[]) spanned.getSpans(0, charSequence.length(), Annotation.class);
        ArrayList arrayList = new ArrayList();
        int m2278l0 = AbstractC1145n.m2278l0(annotationArr2);
        if (m2278l0 >= 0) {
            int i11 = 0;
            while (true) {
                Annotation annotation = annotationArr2[i11];
                if (AbstractC5444k.m9023c(annotation.getKey(), "androidx.compose.text.SpanStyle")) {
                    int spanStart = spanned.getSpanStart(annotation);
                    int spanEnd = spanned.getSpanEnd(annotation);
                    String value = annotation.getValue();
                    Parcel obtain = Parcel.obtain();
                    byte[] decode = Base64.decode(value, i10);
                    obtain.unmarshall(decode, i10, decode.length);
                    obtain.setDataPosition(i10);
                    long j9 = C10548x.f44721i;
                    long j10 = j9;
                    long j11 = C6460o.f26004c;
                    long j12 = j11;
                    C4871t c4871t = null;
                    C4867p c4867p = null;
                    C4868q c4868q = null;
                    String str = null;
                    C6299a c6299a = null;
                    C6312n c6312n = null;
                    C6308j c6308j = null;
                    C10519a0 c10519a0 = null;
                    while (obtain.dataAvail() > b8) {
                        byte readByte = obtain.readByte();
                        if (readByte != b8) {
                            i8 = spanStart;
                            if (readByte != 2) {
                                annotationArr = annotationArr2;
                                int i12 = 3;
                                if (readByte == 3) {
                                    if (obtain.dataAvail() < 4) {
                                        i9 = 1;
                                        break;
                                    }
                                    c4871t = new C4871t(obtain.readInt());
                                    spanStart = i8;
                                    annotationArr2 = annotationArr;
                                } else if (readByte == 4) {
                                    if (obtain.dataAvail() < b8) {
                                        i9 = 1;
                                        break;
                                    }
                                    byte readByte2 = obtain.readByte();
                                    c4867p = new C4867p((readByte2 != 0 && readByte2 == b8) ? 1 : 0);
                                    spanStart = i8;
                                    annotationArr2 = annotationArr;
                                } else if (readByte == 5) {
                                    if (obtain.dataAvail() < b8) {
                                        i9 = 1;
                                        break;
                                    }
                                    byte readByte3 = obtain.readByte();
                                    if (readByte3 != 0) {
                                        if (readByte3 == b8) {
                                            i12 = 1;
                                        } else if (readByte3 != 3) {
                                            if (readByte3 == 2) {
                                                i12 = 2;
                                            }
                                        }
                                        c4868q = new C4868q(i12);
                                        spanStart = i8;
                                        annotationArr2 = annotationArr;
                                    }
                                    i12 = 0;
                                    c4868q = new C4868q(i12);
                                    spanStart = i8;
                                    annotationArr2 = annotationArr;
                                } else if (readByte == 6) {
                                    str = obtain.readString();
                                    spanStart = i8;
                                    annotationArr2 = annotationArr;
                                } else {
                                    if (readByte != 7) {
                                        i9 = 1;
                                        if (readByte == 8) {
                                            if (obtain.dataAvail() < 4) {
                                                break;
                                            }
                                            c6299a = new C6299a(obtain.readFloat());
                                        } else if (readByte == 9) {
                                            if (obtain.dataAvail() < 8) {
                                                break;
                                            }
                                            c6312n = new C6312n(obtain.readFloat(), obtain.readFloat());
                                        } else if (readByte == 10) {
                                            if (obtain.dataAvail() < 8) {
                                                break;
                                            }
                                            j10 = obtain.readLong();
                                            int i13 = C10548x.f44722j;
                                        } else if (readByte == 11) {
                                            if (obtain.dataAvail() < 4) {
                                                break;
                                            }
                                            int readInt = obtain.readInt();
                                            boolean z8 = (readInt & 2) != 0;
                                            boolean z9 = (readInt & 1) != 0;
                                            C6308j c6308j2 = C6308j.f25493d;
                                            C6308j c6308j3 = C6308j.f25492c;
                                            if (z8 && z9) {
                                                List m2345h0 = AbstractC1148q.m2345h0(c6308j2, c6308j3);
                                                Integer num = 0;
                                                int size = m2345h0.size();
                                                for (int i14 = 0; i14 < size; i14++) {
                                                    num = Integer.valueOf(num.intValue() | ((C6308j) m2345h0.get(i14)).f25494a);
                                                }
                                                c6308j = new C6308j(num.intValue());
                                            } else {
                                                c6308j = z8 ? c6308j2 : z9 ? c6308j3 : C6308j.f25491b;
                                            }
                                        } else if (readByte == 12) {
                                            if (obtain.dataAvail() < 20) {
                                                break;
                                            }
                                            long readLong = obtain.readLong();
                                            int i15 = C10548x.f44722j;
                                            spanStart = i8;
                                            annotationArr2 = annotationArr;
                                            c10519a0 = new C10519a0(readLong, AbstractC10102f.m16042I(obtain.readFloat(), obtain.readFloat()), obtain.readFloat());
                                            b8 = 1;
                                        }
                                    } else {
                                        if (obtain.dataAvail() < 5) {
                                            i9 = 1;
                                            break;
                                        }
                                        byte readByte4 = obtain.readByte();
                                        long j13 = readByte4 == b8 ? 4294967296L : readByte4 == 2 ? 8589934592L : 0L;
                                        j12 = C6461p.m11155a(j13, 0L) ? C6460o.f26004c : AbstractC3488b.m6380U(obtain.readFloat(), j13);
                                    }
                                    spanStart = i8;
                                    annotationArr2 = annotationArr;
                                    b8 = 1;
                                }
                            } else {
                                if (obtain.dataAvail() < 5) {
                                    annotationArr = annotationArr2;
                                    i9 = 1;
                                    break;
                                }
                                byte readByte5 = obtain.readByte();
                                if (readByte5 == b8) {
                                    annotationArr = annotationArr2;
                                    j8 = 4294967296L;
                                } else if (readByte5 == 2) {
                                    annotationArr = annotationArr2;
                                    j8 = 8589934592L;
                                } else {
                                    annotationArr = annotationArr2;
                                    j8 = 0;
                                }
                                j11 = C6461p.m11155a(j8, 0L) ? C6460o.f26004c : AbstractC3488b.m6380U(obtain.readFloat(), j8);
                                spanStart = i8;
                                annotationArr2 = annotationArr;
                            }
                        } else {
                            if (obtain.dataAvail() < 8) {
                                break;
                            }
                            j9 = obtain.readLong();
                            int i16 = C10548x.f44722j;
                        }
                    }
                    annotationArr = annotationArr2;
                    i8 = spanStart;
                    i9 = 1;
                    arrayList.add(new C3623d(new C3608D(j9, j11, c4871t, c4867p, c4868q, null, str, j12, c6299a, c6312n, null, j10, c6308j, c10519a0, 49152), i8, spanEnd));
                } else {
                    annotationArr = annotationArr2;
                    i9 = 1;
                }
                if (i11 == m2278l0) {
                    break;
                }
                i11 += i9;
                annotationArr2 = annotationArr;
                i10 = 0;
                b8 = 1;
            }
        }
        return new C3625f(charSequence.toString(), arrayList, 4);
    }

    /* renamed from: i */
    public static final CharSequence m7167i(C3625f c3625f) {
        boolean isEmpty = c3625f.m6745b().isEmpty();
        String str = c3625f.f13147m;
        if (isEmpty) {
            return str;
        }
        SpannableString spannableString = new SpannableString(str);
        C0445e c0445e = new C0445e(12);
        c0445e.f1553n = Parcel.obtain();
        List m6745b = c3625f.m6745b();
        int size = m6745b.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3623d c3623d = (C3623d) m6745b.get(i8);
            C3608D c3608d = (C3608D) c3623d.f13143a;
            ((Parcel) c0445e.f1553n).recycle();
            c0445e.f1553n = Parcel.obtain();
            long mo10872b = c3608d.f13072a.mo10872b();
            long j8 = C10548x.f44721i;
            byte b8 = 1;
            if (!C10548x.m17062d(mo10872b, j8)) {
                c0445e.m1058B((byte) 1);
                ((Parcel) c0445e.f1553n).writeLong(c3608d.f13072a.mo10872b());
            }
            long j9 = C6460o.f26004c;
            long j10 = c3608d.f13073b;
            if (!C6460o.m11151a(j10, j9)) {
                c0445e.m1058B((byte) 2);
                c0445e.m1060D(j10);
            }
            C4871t c4871t = c3608d.f13074c;
            if (c4871t != null) {
                c0445e.m1058B((byte) 3);
                ((Parcel) c0445e.f1553n).writeInt(c4871t.f19477m);
            }
            C4867p c4867p = c3608d.f13075d;
            if (c4867p != null) {
                c0445e.m1058B((byte) 4);
                int i9 = c4867p.f19464a;
                c0445e.m1058B((i9 != 0 && i9 == 1) ? (byte) 1 : (byte) 0);
            }
            C4868q c4868q = c3608d.f13076e;
            if (c4868q != null) {
                c0445e.m1058B((byte) 5);
                int i10 = c4868q.f19465a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            b8 = 2;
                        } else if (i10 == 3) {
                            b8 = 3;
                        }
                    }
                    c0445e.m1058B(b8);
                }
                b8 = 0;
                c0445e.m1058B(b8);
            }
            String str2 = c3608d.f13078g;
            if (str2 != null) {
                c0445e.m1058B((byte) 6);
                ((Parcel) c0445e.f1553n).writeString(str2);
            }
            long j11 = c3608d.f13079h;
            if (!C6460o.m11151a(j11, j9)) {
                c0445e.m1058B((byte) 7);
                c0445e.m1060D(j11);
            }
            C6299a c6299a = c3608d.f13080i;
            if (c6299a != null) {
                c0445e.m1058B((byte) 8);
                c0445e.m1059C(c6299a.f25474a);
            }
            C6312n c6312n = c3608d.f13081j;
            if (c6312n != null) {
                c0445e.m1058B((byte) 9);
                c0445e.m1059C(c6312n.f25498a);
                c0445e.m1059C(c6312n.f25499b);
            }
            long j12 = c3608d.f13083l;
            if (!C10548x.m17062d(j12, j8)) {
                c0445e.m1058B((byte) 10);
                ((Parcel) c0445e.f1553n).writeLong(j12);
            }
            C6308j c6308j = c3608d.f13084m;
            if (c6308j != null) {
                c0445e.m1058B((byte) 11);
                ((Parcel) c0445e.f1553n).writeInt(c6308j.f25494a);
            }
            C10519a0 c10519a0 = c3608d.f13085n;
            if (c10519a0 != null) {
                c0445e.m1058B((byte) 12);
                ((Parcel) c0445e.f1553n).writeLong(c10519a0.f44661a);
                long j13 = c10519a0.f44662b;
                c0445e.m1059C(C10333c.m16533f(j13));
                c0445e.m1059C(C10333c.m16534g(j13));
                c0445e.m1059C(c10519a0.f44663c);
            }
            spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) c0445e.f1553n).marshall(), 0)), c3623d.f13144b, c3623d.f13145c, 33);
        }
        return spannableString;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C10532h m7168j(C10101e c10101e, float f8) {
        int ceil = ((int) Math.ceil(f8)) * 2;
        C10532h c10532h = AbstractC4587d.f17794a;
        C10524d c10524d = AbstractC4587d.f17795b;
        C10740b c10740b = AbstractC4587d.f17796c;
        if (c10532h != null && c10524d != null) {
            Bitmap bitmap = c10532h.f44691a;
            if (ceil <= bitmap.getWidth()) {
            }
        }
        c10532h = AbstractC10513V.m16897g(ceil, ceil, 1, 24);
        AbstractC4587d.f17794a = c10532h;
        c10524d = AbstractC10513V.m16891a(c10532h);
        AbstractC4587d.f17795b = c10524d;
        C10532h c10532h2 = c10532h;
        C10524d c10524d2 = c10524d;
        if (c10740b == null) {
            c10740b = new C10740b();
            AbstractC4587d.f17796c = c10740b;
        }
        C10740b c10740b2 = c10740b;
        EnumC6458m layoutDirection = c10101e.f43267m.getLayoutDirection();
        Bitmap bitmap2 = c10532h2.f44691a;
        long m16043J = AbstractC10102f.m16043J(bitmap2.getWidth(), bitmap2.getHeight());
        C10739a c10739a = c10740b2.f45700m;
        InterfaceC6447b interfaceC6447b = c10739a.f45696a;
        EnumC6458m enumC6458m = c10739a.f45697b;
        InterfaceC10545u interfaceC10545u = c10739a.f45698c;
        long j8 = c10739a.f45699d;
        c10739a.f45696a = c10101e;
        c10739a.f45697b = layoutDirection;
        c10739a.f45698c = c10524d2;
        c10739a.f45699d = m16043J;
        c10524d2.mo17011m();
        AbstractC10303E.m16458l(c10740b2, C10548x.f44714b, 0L, c10740b2.f45701n.m11270B(), 0.0f, null, 0, 58);
        AbstractC10303E.m16458l(c10740b2, AbstractC10513V.m16895e(4278190080L), 0L, AbstractC10102f.m16043J(f8, f8), 0.0f, null, 0, 120);
        AbstractC10303E.m16451e(c10740b2, AbstractC10513V.m16895e(4278190080L), f8, AbstractC10102f.m16042I(f8, f8), null, 120);
        c10524d2.mo17009k();
        c10739a.f45696a = interfaceC6447b;
        c10739a.f45697b = enumC6458m;
        c10739a.f45698c = interfaceC10545u;
        c10739a.f45699d = j8;
        return c10532h2;
    }

    /* renamed from: k */
    public static C11869z m7169k(C11869z c11869z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new C11869z(linkedHashMap);
    }

    /* renamed from: l */
    public static final int m7170l(int i8) {
        return 31 - Integer.numberOfLeadingZeros(i8);
    }

    /* renamed from: m */
    public static C2982b m7171m(C2982b c2982b, EnumC6458m enumC6458m, C3617M c3617m, InterfaceC6447b interfaceC6447b, InterfaceC4859h interfaceC4859h) {
        if (c2982b != null && enumC6458m == c2982b.f10738a && AbstractC5444k.m9023c(c3617m, c2982b.f10739b) && interfaceC6447b.mo615b() == c2982b.f10740c.f25980m && interfaceC4859h == c2982b.f10741d) {
            return c2982b;
        }
        C2982b c2982b2 = C2982b.f10737h;
        if (c2982b2 != null && enumC6458m == c2982b2.f10738a && AbstractC5444k.m9023c(c3617m, c2982b2.f10739b) && interfaceC6447b.mo615b() == c2982b2.f10740c.f25980m && interfaceC4859h == c2982b2.f10741d) {
            return c2982b2;
        }
        C2982b c2982b3 = new C2982b(enumC6458m, AbstractC3487a.m6323b0(c3617m, enumC6458m), new C6448c(interfaceC6447b.mo615b(), interfaceC6447b.mo625p()), interfaceC4859h);
        C2982b.f10737h = c2982b3;
        return c2982b3;
    }

    /* renamed from: n */
    public static final int m7172n(int i8, C4871t c4871t) {
        boolean z8 = c4871t.compareTo(C4871t.f19469p) >= 0;
        boolean z9 = i8 == 1;
        if (z9 && z8) {
            return 3;
        }
        if (z8) {
            return 1;
        }
        return z9 ? 2 : 0;
    }

    /* renamed from: o */
    public static final C11428g m7173o() {
        C11428g c11428g = f14694b;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.BookmarkBorder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(17.0f, 3.0f);
        c5144k0.m8411o(7.0f, 3.0f);
        c5144k0.m8407k(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        c5144k0.m8411o(5.0f, 21.0f);
        c5144k0.m8412p(7.0f, -3.0f);
        c5144k0.m8412p(7.0f, 3.0f);
        c5144k0.m8411o(19.0f, 5.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(17.0f, 18.0f);
        c5144k0.m8412p(-5.0f, -2.18f);
        c5144k0.m8411o(7.0f, 18.0f);
        c5144k0.m8411o(7.0f, 5.0f);
        c5144k0.m8410n(10.0f);
        c5144k0.m8421y(13.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14694b = m18651b;
        return m18651b;
    }

    /* renamed from: p */
    public static final C11428g m7174p() {
        C11428g c11428g = f14695c;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ChevronRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(10.0f, 6.0f));
        arrayList.add(new C11435n(8.59f, 7.41f));
        arrayList.add(new C11435n(13.17f, 12.0f));
        arrayList.add(new C11443v(-4.58f, 4.59f));
        arrayList.add(new C11435n(10.0f, 18.0f));
        arrayList.add(new C11443v(6.0f, -6.0f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14695c = m18651b;
        return m18651b;
    }

    /* renamed from: q */
    public static final C11428g m7175q() {
        C11428g c11428g = f14696d;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ErrorOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(11.0f, 15.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 11.0f, 7.0f, 2.0f, 6.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.99f, 2.0f);
        c5144k0.m8406j(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        c5144k0.m8415s(4.47f, 10.0f, 9.99f, 10.0f);
        c5144k0.m8406j(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        c5144k0.m8414r(17.52f, 2.0f, 11.99f, 2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(12.0f, 20.0f);
        c5144k0.m8407k(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        c5144k0.m8415s(3.58f, -8.0f, 8.0f, -8.0f);
        c5144k0.m8415s(8.0f, 3.58f, 8.0f, 8.0f);
        c5144k0.m8415s(-3.58f, 8.0f, -8.0f, 8.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14696d = m18651b;
        return m18651b;
    }

    /* renamed from: r */
    public static final C11428g m7176r() {
        C11428g c11428g = f14702j;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.FileDownload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(18.0f, 15.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8409m(6.0f);
        c5144k0.m8421y(-3.0f);
        c5144k0.m8409m(4.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(12.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8421y(-3.0f);
        c5144k0.m8409m(18.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(17.0f, 11.0f);
        c5144k0.m8412p(-1.41f, -1.41f);
        c5144k0.m8411o(13.0f, 12.17f);
        c5144k0.m8420x(4.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(8.17f);
        c5144k0.m8411o(8.41f, 9.59f);
        c5144k0.m8411o(7.0f, 11.0f);
        c5144k0.m8412p(5.0f, 5.0f);
        c5144k0.m8411o(17.0f, 11.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14702j = m18651b;
        return m18651b;
    }

    /* renamed from: s */
    public static final C11428g m7177s() {
        C11428g c11428g = f14697e;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 3.0f);
        m504e.m8407k(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        m504e.m8421y(7.0f);
        m504e.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        m504e.m8410n(4.0f);
        m504e.m8421y(-8.0f);
        m504e.m8409m(5.0f);
        m504e.m8421y(-1.0f);
        m504e.m8407k(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        m504e.m8415s(7.0f, 3.13f, 7.0f, 7.0f);
        m504e.m8421y(1.0f);
        m504e.m8410n(-4.0f);
        m504e.m8421y(8.0f);
        m504e.m8410n(4.0f);
        m504e.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        m504e.m8421y(-7.0f);
        m504e.m8406j(21.0f, 7.03f, 16.97f, 3.0f, 12.0f, 3.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14697e = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static final int m7178t(Layout layout, int i8, boolean z8) {
        if (i8 <= 0) {
            return 0;
        }
        if (i8 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i8);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i8 || lineEnd == i8) {
            if (lineStart == i8) {
                if (z8) {
                    return lineForOffset - 1;
                }
            } else if (!z8) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    /* renamed from: u */
    public static final C11428g m7179u() {
        C11428g c11428g = f14703k;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Outlined.Visibility", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(12.0f, 6.0f);
        m504e.m8407k(3.79f, 0.0f, 7.17f, 2.13f, 8.82f, 5.5f);
        m504e.m8406j(19.17f, 14.87f, 15.79f, 17.0f, 12.0f, 17.0f);
        m504e.m8415s(-7.17f, -2.13f, -8.82f, -5.5f);
        m504e.m8406j(4.83f, 8.13f, 8.21f, 6.0f, 12.0f, 6.0f);
        ArrayList arrayList = m504e.f20693a;
        arrayList.add(new C11444w(0.0f, -2.0f));
        m504e.m8406j(7.0f, 4.0f, 2.73f, 7.11f, 1.0f, 11.5f);
        m504e.m8406j(2.73f, 15.89f, 7.0f, 19.0f, 12.0f, 19.0f);
        m504e.m8415s(9.27f, -3.11f, 11.0f, -7.5f);
        m504e.m8406j(21.27f, 7.11f, 17.0f, 4.0f, 12.0f, 4.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 9.0f);
        m504e.m8407k(1.38f, 0.0f, 2.5f, 1.12f, 2.5f, 2.5f);
        m504e.m8414r(13.38f, 14.0f, 12.0f, 14.0f);
        m504e.m8415s(-2.5f, -1.12f, -2.5f, -2.5f);
        m504e.m8414r(10.62f, 9.0f, 12.0f, 9.0f);
        arrayList.add(new C11444w(0.0f, -2.0f));
        m504e.m8407k(-2.48f, 0.0f, -4.5f, 2.02f, -4.5f, 4.5f);
        m504e.m8414r(9.52f, 16.0f, 12.0f, 16.0f);
        m504e.m8415s(4.5f, -2.02f, 4.5f, -4.5f);
        m504e.m8414r(14.48f, 7.0f, 12.0f, 7.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14703k = m18651b;
        return m18651b;
    }

    /* renamed from: v */
    public static final C11428g m7180v() {
        C11428g c11428g = f14693a;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 m504e = AbstractC0203L.m504e(16.5f, 12.0f);
        m504e.m8407k(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        m504e.m8421y(2.21f);
        m504e.m8412p(2.45f, 2.45f);
        m504e.m8407k(0.03f, -0.2f, 0.05f, -0.41f, 0.05f, -0.63f);
        m504e.m8405i();
        m504e.m8413q(19.0f, 12.0f);
        m504e.m8407k(0.0f, 0.94f, -0.2f, 1.82f, -0.54f, 2.64f);
        m504e.m8412p(1.51f, 1.51f);
        m504e.m8406j(20.63f, 14.91f, 21.0f, 13.5f, 21.0f, 12.0f);
        m504e.m8407k(0.0f, -4.28f, -2.99f, -7.86f, -7.0f, -8.77f);
        m504e.m8421y(2.06f);
        m504e.m8407k(2.89f, 0.86f, 5.0f, 3.54f, 5.0f, 6.71f);
        m504e.m8405i();
        m504e.m8413q(4.27f, 3.0f);
        m504e.m8411o(3.0f, 4.27f);
        m504e.m8411o(7.73f, 9.0f);
        m504e.m8411o(3.0f, 9.0f);
        m504e.m8421y(6.0f);
        m504e.m8410n(4.0f);
        m504e.m8412p(5.0f, 5.0f);
        m504e.m8421y(-6.73f);
        m504e.m8412p(4.25f, 4.25f);
        m504e.m8407k(-0.67f, 0.52f, -1.42f, 0.93f, -2.25f, 1.18f);
        m504e.m8421y(2.06f);
        m504e.m8407k(1.38f, -0.31f, 2.63f, -0.95f, 3.69f, -1.81f);
        m504e.m8411o(19.73f, 21.0f);
        m504e.m8411o(21.0f, 19.73f);
        m504e.m8412p(-9.0f, -9.0f);
        m504e.m8411o(4.27f, 3.0f);
        m504e.m8405i();
        m504e.m8413q(12.0f, 4.0f);
        m504e.m8411o(9.91f, 6.09f);
        m504e.m8411o(12.0f, 8.18f);
        m504e.m8411o(12.0f, 4.0f);
        m504e.m8405i();
        C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f14693a = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static InterfaceC7738q m7181w(InterfaceC7738q interfaceC7738q, C0377o c0377o) {
        AbstractC5444k.m9028h(interfaceC7738q, "<this>");
        AbstractC5444k.m9028h(c0377o, "state");
        return interfaceC7738q.mo483j(new HazeSourceElement(c0377o));
    }

    /* renamed from: x */
    public static final int m7182x(C6434f c6434f) {
        C5850c c5850c = AbstractC5851d.f23061m;
        AbstractC5444k.m9028h(c6434f, "range");
        if (c6434f.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + c6434f);
        }
        int i8 = c6434f.f25935m;
        int i9 = c6434f.f25936n;
        if (i9 < Integer.MAX_VALUE) {
            return AbstractC5851d.f23062n.mo9637d(i8, i9 + 1);
        }
        if (i8 <= Integer.MIN_VALUE) {
            return AbstractC5851d.f23062n.mo9634b();
        }
        return AbstractC5851d.f23062n.mo9637d(i8 - 1, i9) + 1;
    }

    /* renamed from: y */
    public static C5055g m7183y(AbstractC5065q abstractC5065q) {
        C5056h m8284E = abstractC5065q.m8284E();
        return m8284E != null ? m8284E.f20470v : new C5056h().f20470v;
    }

    /* renamed from: z */
    public static C5470F m7184z(C5060l c5060l) {
        C5056h m8284E = c5060l.m8284E();
        return m8284E != null ? m8284E.f20471w : new C5470F(new C5514b());
    }

    /* renamed from: J */
    public abstract void m7185J(ArrayList arrayList);
}
