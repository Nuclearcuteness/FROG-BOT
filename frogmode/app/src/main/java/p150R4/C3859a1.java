package p150R4;

import android.content.SharedPreferences;
import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import p009B0.C0283N;
import p009B0.C0305v;
import p039E4.C0827c;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p057G4.C1285n;
import p100L4.EnumC2807F;
import p117N4.C3172c;
import p129P.AbstractC3487a;
import p159S4.AbstractC4107R1;
import p159S4.AbstractC4167m0;
import p159S4.C4113T1;
import p172U1.C4662M;
import p175U4.AbstractC4775K;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5277K;
import p193W4.AbstractC5343e2;
import p193W4.C5274J;
import p193W4.C5359i2;
import p193W4.C5379n2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p219Z4.C5828l;
import p219Z4.C5841y;
import p222a.AbstractC5852a;
import p228a5.AbstractC5944M;
import p228a5.AbstractC5988i;
import p228a5.C5971a;
import p228a5.EnumC6018x;
import p239b5.AbstractC6426z0;
import p244c1.AbstractC6453h;
import p247c4.AbstractC6513v;
import p248c5.AbstractC6526I;
import p248c5.AbstractC6537b;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7985T7;
import p300i5.AbstractC8134j3;
import p300i5.C7860G5;
import p300i5.C8015X1;
import p320k5.C9038E7;
import p320k5.C9047F7;
import p320k5.C9056G7;
import p320k5.C9181U7;
import p322k7.C9528m0;
import p329l5.C9690L2;
import p350o0.C10333c;
import p396t3.C11122w;
import p407v.C11363c;
import p442z0.AbstractC12295c;

/* renamed from: R4.a1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3859a1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14034m;

    /* renamed from: n */
    public final /* synthetic */ Object f14035n;

    /* renamed from: o */
    public final /* synthetic */ Object f14036o;

    public /* synthetic */ C3859a1(InterfaceC5040a interfaceC5040a, Object obj, int i8, int i9) {
        this.f14034m = i9;
        this.f14036o = interfaceC5040a;
        this.f14035n = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f14035n;
        Object obj4 = this.f14036o;
        switch (this.f14034m) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC3780G1.m7036p((C0827c) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(57));
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC3780G1.m7044x((C3172c) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC4167m0.m7360q((EnumC2807F) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                AbstractC4107R1.m7280i((C4113T1) obj3, (String) obj4, (C5155q) obj, AbstractC5157r.m8587h0(7));
                break;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC4775K.m7906c(AbstractC5157r.m8587h0(1), (InterfaceC5042c) obj3, (C5155q) obj, (InterfaceC7738q) obj4);
                break;
            case 5:
                String str = (String) obj;
                int intValue = ((Integer) obj2).intValue();
                AbstractC5444k.m9028h(str, "label");
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj4;
                int indexOf = ((List) interfaceC5122Z.getValue()).indexOf(str);
                int i8 = intValue + indexOf;
                if (indexOf >= 0 && i8 >= 0 && i8 < ((List) interfaceC5122Z.getValue()).size()) {
                    ArrayList m2334t1 = AbstractC1147p.m2334t1((List) interfaceC5122Z.getValue());
                    m2334t1.add(i8, m2334t1.remove(indexOf));
                    interfaceC5122Z.setValue(m2334t1);
                    List list = (List) interfaceC5122Z.getValue();
                    C5274J c5274j = (C5274J) obj3;
                    c5274j.getClass();
                    AbstractC5444k.m9028h(list, "order");
                    SharedPreferences.Editor edit = c5274j.f21300a.edit();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : list) {
                        if (AbstractC5277K.f21311a.contains((String) obj5)) {
                            arrayList.add(obj5);
                        }
                    }
                    edit.putString("home_order", new JSONArray((Collection) arrayList).toString()).apply();
                    break;
                }
                break;
            case 6:
                C5399s2 c5399s2 = (C5399s2) obj;
                C5411w c5411w = (C5411w) obj2;
                AbstractC5444k.m9028h(c5399s2, "entry");
                AbstractC5444k.m9028h(c5411w, "newest");
                C5379n2 c5379n2 = c5399s2.f21973a;
                AbstractC5444k.m9028h(c5379n2, "title");
                C5359i2 c5359i2 = c5399s2.f21974b;
                AbstractC5444k.m9028h(c5359i2, "source");
                C5399s2 c5399s22 = new C5399s2(c5379n2, c5359i2, c5411w);
                int i9 = AbstractC5343e2.f21676c;
                ((InterfaceC5122Z) obj3).setValue(c5399s22);
                ((InterfaceC5122Z) obj4).setValue(c5379n2);
                break;
            case 7:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                C9528m0 c9528m0 = ((C5841y) obj3).f23035b;
                if (AbstractC7049p.m12354c1(str3)) {
                    str3 = ((C1285n) obj4).f4404a;
                }
                C5828l c5828l = new C5828l(str2, str3);
                c9528m0.getClass();
                c9528m0.m15773k(null, c5828l);
                break;
            case 8:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9878v((Map) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                AbstractC5944M.m9841b((EnumC6018x) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9678q((Map) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            case 11:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9673l((C5971a) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((Integer) obj2).getClass();
                AbstractC6426z0.m10989o((Map) obj3, (String) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Integer) obj2).getClass();
                AbstractC6526I.m11461f((List) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((Integer) obj2).getClass();
                AbstractC6453h.m11082b((InterfaceC5040a) obj4, (C7735n) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case AbstractC12295c.f51960e /* 15 */:
                ((Integer) obj2).getClass();
                AbstractC8134j3.m13766f((C7860G5) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                AbstractC8134j3.m13761a((C8015X1) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                AbstractC7985T7.m13655i((InterfaceC5040a) obj4, (String) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                AbstractC6689e.m11966j((String) obj3, (String) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            case 19:
                float floatValue = ((Float) obj2).floatValue();
                ((C0305v) obj).m695a();
                AbstractC7635F.m13243x((InterfaceC7631D) obj3, null, null, new C9690L2((C11363c) obj4, floatValue, null), 3);
                break;
            case 20:
                ((Integer) obj2).getClass();
                AbstractC6537b.m11504i((C9181U7) obj3, (C9056G7) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                AbstractC6453h.m11086f((C4662M) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                AbstractC6453h.m11088h((C11122w) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                AbstractC6513v.m11422q((C9181U7) obj3, (C9038E7) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                AbstractC6537b.m11507l((C9181U7) obj3, (C9047F7) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                AbstractC6569A.m11655f((C9181U7) obj3, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                AbstractC6569A.m11660k((C9181U7) obj3, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                break;
            default:
                C0305v c0305v = (C0305v) obj;
                ((Float) obj2).getClass();
                c0305v.m695a();
                ((InterfaceC5042c) ((InterfaceC5122Z) obj4).getValue()).mo350c(Float.valueOf(AbstractC3487a.m6300D(C10333c.m16533f(c0305v.f975c) / ((int) (((C0283N) obj3).f927I >> 32)), 0.0f, 1.0f)));
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C3859a1(Object obj, int i8, Object obj2) {
        this.f14034m = i8;
        this.f14035n = obj;
        this.f14036o = obj2;
    }

    public /* synthetic */ C3859a1(Object obj, Object obj2, int i8, int i9) {
        this.f14034m = i9;
        this.f14035n = obj;
        this.f14036o = obj2;
    }
}
