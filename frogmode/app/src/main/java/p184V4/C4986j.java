package p184V4;

import android.content.Context;
import android.support.v4.media.session.C6062z;
import android.view.View;
import com.anilili.data.model.StreamItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p009B0.C0283N;
import p009B0.C0307x;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p044F0.C1012Z;
import p052G.C1168c;
import p058G5.AbstractC1302e;
import p125O4.AbstractC3252A1;
import p125O4.AbstractC3369d0;
import p125O4.EnumC3464x1;
import p129P.AbstractC3487a;
import p150R4.C3933p0;
import p159S4.C4108S;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5128c0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5290O0;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p228a5.C5963W;
import p239b5.C6374Z;
import p247c4.C6491A;
import p257d5.AbstractC6858D;
import p257d5.C6871i;
import p261e0.C6928a;
import p266e7.AbstractC7056w;
import p273f5.C7206H0;
import p273f5.C7244a1;
import p282g5.AbstractC7501g;
import p282g5.C7495a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.ZoneId;
import p320k5.AbstractC9391q7;
import p320k5.C9137P7;
import p320k5.C9203X2;
import p320k5.C9230a2;
import p320k5.C9261d3;
import p329l5.C9955o3;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.C10533i;
import p359p0.InterfaceC10545u;
import p377r0.InterfaceC10742d;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: V4.j */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4986j implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f20100m;

    /* renamed from: n */
    public final /* synthetic */ Object f20101n;

    /* renamed from: o */
    public final /* synthetic */ Object f20102o;

    /* renamed from: p */
    public final /* synthetic */ Object f20103p;

    /* renamed from: q */
    public final /* synthetic */ Object f20104q;

    /* renamed from: r */
    public final /* synthetic */ Object f20105r;

    public /* synthetic */ C4986j(EnumC5007q enumC5007q, InterfaceC5122Z interfaceC5122Z, C5128c0 c5128c0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f20100m = 1;
        this.f20101n = enumC5007q;
        this.f20102o = interfaceC5122Z;
        this.f20103p = c5128c0;
        this.f20104q = interfaceC5122Z2;
        this.f20105r = interfaceC5122Z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e8, code lost:
    
        if (r2 == null) goto L34;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C12505z m19796k;
        StreamItem copy;
        int i8 = 1;
        int i9 = 3;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f20105r;
        Object obj3 = this.f20104q;
        Object obj4 = this.f20101n;
        Object obj5 = this.f20103p;
        Object obj6 = this.f20102o;
        switch (this.f20100m) {
            case 0:
                ((InterfaceC5042c) obj6).mo350c(((C4977g) obj5).m8215d((EnumC5007q) obj4, ((Integer) obj).intValue()));
                AbstractC7635F.m13243x((C10207e) obj3, null, null, new C4995m((C1168c) obj2, null), 3);
                return c0900b;
            case 1:
                ((InterfaceC5122Z) obj6).setValue((EnumC5007q) obj4);
                AbstractC1302e.m2728h((C5128c0) obj5, 0.0f);
                ((InterfaceC5122Z) obj2).setValue((C4977g) ((InterfaceC5122Z) obj3).getValue());
                return c0900b;
            case 2:
                C6871i c6871i = (C6871i) obj;
                AbstractC5444k.m9028h(c6871i, "entry");
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj5;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    interfaceC5122Z.setValue(Boolean.TRUE);
                    AbstractC7635F.m13243x((C10207e) obj3, null, null, new C5290O0(c6871i, (List) obj4, (InterfaceC5042c) obj6, (Context) obj2, interfaceC5122Z, null), 3);
                }
                return c0900b;
            case 3:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                List list = (List) obj5;
                interfaceC0425y.mo988c(list.size(), new C5000n1(new C5963W(i8), 11, list), new C4108S(20, list, false), new C6928a(new C4949V(list, (List) obj3, (InterfaceC5042c) obj6, (Map) obj2, 1), true, -632812321));
                C6062z c6062z = (C6062z) obj4;
                ArrayList arrayList = (ArrayList) c6062z.f24123p;
                interfaceC0425y.mo988c(arrayList.size(), new C5000n1(new C5963W(2), 12, arrayList), new C1012Z(10, arrayList, false), new C6928a(new C5398s1(arrayList, c6062z, 2), true, -632812321));
                AbstractC0203L.m501b(interfaceC0425y, "custom_new", new C6928a(new C3933p0(6, c6062z), true, 1996274371), 2);
                return c0900b;
            case 4:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "code");
                ((InterfaceC5122Z) obj6).setValue(null);
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj5;
                interfaceC5122Z2.setValue(Boolean.TRUE);
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj4;
                interfaceC5122Z3.setValue(null);
                AbstractC7635F.m13243x((C10207e) obj3, null, null, new C6374Z(null, interfaceC5122Z3, interfaceC5122Z2, (Context) obj2, str), 3);
                return c0900b;
            case 5:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyColumn");
                ZoneId zoneId = (ZoneId) obj4;
                AbstractC5444k.m9025e(zoneId);
                AbstractC6858D.m12180m(interfaceC0425y2, (Map) obj5, zoneId, (Set) obj3, (InterfaceC5042c) obj6, (InterfaceC5042c) obj2);
                return c0900b;
            case 6:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "url");
                ((C5136g0) obj6).setValue(null);
                C5136g0 c5136g0 = (C5136g0) obj4;
                c5136g0.setValue(Boolean.TRUE);
                C5136g0 c5136g02 = (C5136g0) obj3;
                c5136g02.setValue(null);
                AbstractC7635F.m13243x((InterfaceC7631D) obj5, null, null, new C7244a1(str2, (C5136g0) obj2, c5136g02, c5136g0, null), 3);
                return c0900b;
            case 7:
                C7495a c7495a = (C7495a) obj5;
                View view = (View) obj4;
                AbstractC10543s abstractC10543s = (AbstractC10543s) obj3;
                InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj2;
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float m6300D = AbstractC3487a.m6300D(((Number) ((InterfaceC5040a) obj6).mo15a()).floatValue(), 0.0f, 1.0f);
                if (m6300D > 0.0f) {
                    float m16555e = C10336f.m16555e(interfaceC10742d.mo2902c());
                    float m16552b = C10336f.m16552b(interfaceC10742d.mo2902c());
                    C6491A mo2890C = interfaceC10742d.mo2890C();
                    long m11270B = mo2890C.m11270B();
                    mo2890C.m11306w().mo17011m();
                    try {
                        ((C0307x) mo2890C.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                        InterfaceC10545u m11306w = interfaceC10742d.mo2890C().m11306w();
                        C10334d m16111N = AbstractC10108l.m16111N(0L, interfaceC10742d.mo2902c());
                        C10533i m16898h = AbstractC10513V.m16898h();
                        m16898h.m17033c(m6300D);
                        m11306w.mo17017s(m16111N, m16898h);
                        AbstractC7501g.m13017f(interfaceC10742d, c7495a, ((C10333c) interfaceC5122Z4.getValue()).f44133a, AbstractC3487a.m6332g(view.getRootView().getWidth(), view.getRootView().getHeight()));
                        AbstractC10303E.m16457k(interfaceC10742d, abstractC10543s, 0L, 0L, 0.0f, null, null, 62);
                        m11306w.mo17009k();
                    } finally {
                        AbstractC10303E.m16438B(mo2890C, m11270B);
                    }
                }
                return c0900b;
            case 8:
                float m6300D2 = AbstractC3487a.m6300D(C10333c.m16533f(((C10333c) obj).f44133a) / ((int) (((C0283N) obj6).f927I >> 32)), 0.0f, 1.0f);
                ((InterfaceC5122Z) obj5).setValue(Float.valueOf(m6300D2));
                ((InterfaceC5042c) ((InterfaceC5122Z) obj4).getValue()).mo350c(Long.valueOf((long) (m6300D2 * ((Number) ((InterfaceC5122Z) obj3).getValue()).longValue())));
                ((InterfaceC5040a) ((InterfaceC5122Z) obj2).getValue()).mo15a();
                return c0900b;
            case 9:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                C12505z c12505z = (C12505z) obj5;
                int i10 = c12476j.f52603p;
                if (i10 != 307 && i10 != 308) {
                    switch (i10) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            break;
                        default:
                            if (i10 == 429 || (i10 == 503 && C12476J.m19737c("Retry-After", c12476j) != null)) {
                                Set set = (Set) obj4;
                                set.add(c12505z.f52735d);
                                set.add(((C12505z) obj3).f52735d);
                            }
                            if (c12476j.m19739e()) {
                                String m19737c = C12476J.m19737c("Content-Type", c12476j);
                                if (m19737c != null) {
                                    if (AbstractC7056w.m12391I0(m19737c, "application/octet-stream", true)) {
                                        m19737c = null;
                                        break;
                                    }
                                }
                                EnumC3464x1 m5761a = AbstractC3252A1.m5761a("", c12505z.m19787b());
                                m19737c = m5761a != null ? m5761a.f12528m : null;
                                EnumC3464x1 m5762b = AbstractC3252A1.m5762b(m19737c, c12476j.m19741l(4096L).m19743c());
                                if (m5762b != null) {
                                    C9230a2 c9230a2 = (C9230a2) obj2;
                                    StreamItem streamItem = c9230a2.f38902a;
                                    String str3 = c12505z.f52740i;
                                    String m19737c2 = C12476J.m19737c("Content-Language", c12476j);
                                    if (m19737c2 == null) {
                                        m19737c2 = streamItem.getAudio();
                                    }
                                    copy = streamItem.copy((r32 & 1) != 0 ? streamItem.url : str3, (r32 & 2) != 0 ? streamItem.type : m5762b.f12528m, (r32 & 4) != 0 ? streamItem.quality : null, (r32 & 8) != 0 ? streamItem.audio : m19737c2, (r32 & 16) != 0 ? streamItem.referer : null, (r32 & 32) != 0 ? streamItem.isActive : false, (r32 & 64) != 0 ? streamItem.width : null, (r32 & 128) != 0 ? streamItem.height : null, (r32 & 256) != 0 ? streamItem.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? streamItem.headers : null, (r32 & 1024) != 0 ? streamItem.avoidCronet : false, (r32 & 2048) != 0 ? streamItem.clipStartMs : 0L, (r32 & 4096) != 0 ? streamItem.clipEndMs : null, (r32 & 8192) != 0 ? streamItem.verifiedFile : null);
                                    AbstractC5444k.m9028h(copy, "stream");
                                    List list2 = c9230a2.f38903b;
                                    AbstractC5444k.m9028h(list2, "subtitles");
                                    C9230a2 c9230a22 = new C9230a2(copy, list2);
                                    if (!AbstractC3369d0.m6018a(AbstractC4759u.m7871M(copy)).isEmpty()) {
                                        return c9230a22;
                                    }
                                }
                            }
                            return null;
                    }
                }
                String m19737c3 = C12476J.m19737c("Location", c12476j);
                ((C5457x) obj6).f22113m = (m19737c3 == null || (m19796k = c12505z.m19796k(m19737c3)) == null) ? null : AbstractC9391q7.m15620d(m19796k.f52740i);
                return null;
            default:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "$this$LazyColumn");
                List list3 = (List) ((InterfaceC5122Z) obj6).getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj7 : list3) {
                    if (!AbstractC5444k.m9023c(((C9203X2) obj7).f38788a, "liked-songs")) {
                        arrayList2.add(obj7);
                    }
                }
                C9955o3 c9955o3 = C9955o3.f42581t;
                interfaceC0425y3.mo988c(arrayList2.size(), new C1012Z(21, arrayList2), new C1012Z(22, arrayList2, false), new C6928a(new C4949V(arrayList2, (C9261d3) obj5, (C9137P7) obj4, (InterfaceC5122Z) obj3, 3), true, -632812321));
                AbstractC0203L.m501b(interfaceC0425y3, null, new C6928a(new C7206H0(i9, (InterfaceC5122Z) obj2), true, -1793575239), 3);
                return c0900b;
        }
    }

    public /* synthetic */ C4986j(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i8) {
        this.f20100m = i8;
        this.f20102o = obj;
        this.f20103p = obj2;
        this.f20101n = obj3;
        this.f20104q = obj4;
        this.f20105r = obj5;
    }

    public /* synthetic */ C4986j(Object obj, Object obj2, Collection collection, InterfaceC5042c interfaceC5042c, Object obj3, int i8) {
        this.f20100m = i8;
        this.f20103p = obj;
        this.f20101n = obj2;
        this.f20104q = collection;
        this.f20102o = interfaceC5042c;
        this.f20105r = obj3;
    }

    public /* synthetic */ C4986j(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, Context context) {
        this.f20100m = 4;
        this.f20104q = c10207e;
        this.f20102o = interfaceC5122Z;
        this.f20103p = interfaceC5122Z2;
        this.f20101n = interfaceC5122Z3;
        this.f20105r = context;
    }

    public /* synthetic */ C4986j(C10207e c10207e, InterfaceC5122Z interfaceC5122Z, List list, InterfaceC5042c interfaceC5042c, Context context) {
        this.f20100m = 2;
        this.f20104q = c10207e;
        this.f20103p = interfaceC5122Z;
        this.f20101n = list;
        this.f20102o = interfaceC5042c;
        this.f20105r = context;
    }
}
