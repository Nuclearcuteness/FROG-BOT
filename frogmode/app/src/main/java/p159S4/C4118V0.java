package p159S4;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.StreamItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1120B;
import p100L4.C2880c2;
import p100L4.EnumC2935s;
import p117N4.AbstractC3177h;
import p117N4.C3172c;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p169T7.AbstractC4587d;
import p172U1.C4672X;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p241b7.C6434f;
import p266e7.AbstractC7056w;
import p300i5.AbstractC8276x5;
import p322k7.C9528m0;
import p396t3.C11122w;

/* renamed from: S4.V0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4118V0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15193m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f15194n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f15195o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f15196p;

    /* renamed from: q */
    public final /* synthetic */ Object f15197q;

    /* renamed from: r */
    public final /* synthetic */ Object f15198r;

    /* renamed from: s */
    public final /* synthetic */ Object f15199s;

    /* renamed from: t */
    public final /* synthetic */ Object f15200t;

    /* renamed from: u */
    public final /* synthetic */ Object f15201u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f15202v;

    public /* synthetic */ C4118V0(C4672X c4672x, boolean z8, String str, C11122w c11122w, Integer num, String str2, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z2) {
        this.f15197q = c4672x;
        this.f15194n = z8;
        this.f15198r = str;
        this.f15199s = c11122w;
        this.f15200t = num;
        this.f15201u = str2;
        this.f15195o = interfaceC5122Z;
        this.f15202v = c5136g0;
        this.f15196p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        Collection collection;
        EnumC3170a enumC3170a;
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f15201u;
        Object obj2 = this.f15200t;
        Object obj3 = this.f15199s;
        Object obj4 = this.f15198r;
        InterfaceC5122Z interfaceC5122Z = this.f15196p;
        InterfaceC5122Z interfaceC5122Z2 = this.f15202v;
        boolean z8 = this.f15194n;
        Object obj5 = this.f15197q;
        InterfaceC5122Z interfaceC5122Z3 = this.f15195o;
        switch (this.f15193m) {
            case 0:
                interfaceC5122Z3.setValue(((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? Category.DUB : Category.SUB);
                ((InterfaceC5122Z) obj4).setValue((String) interfaceC5122Z.getValue());
                ((InterfaceC5122Z) obj2).setValue((EnumC2935s) ((InterfaceC5122Z) obj3).getValue());
                if (z8) {
                    collection = new LinkedHashSet();
                    Iterator it = ((List) obj5).iterator();
                    while (it.hasNext()) {
                        collection.add(((EpisodeItem) it.next()).getPipeId());
                    }
                } else {
                    collection = C1120B.f3914m;
                }
                ((InterfaceC5122Z) obj).setValue(collection);
                interfaceC5122Z2.setValue(Boolean.TRUE);
                break;
            default:
                List list = AbstractC8276x5.f35673a;
                InterfaceC5045f interfaceC5045f = (InterfaceC5045f) interfaceC5122Z3.getValue();
                C4672X c4672x = (C4672X) obj5;
                int i8 = c4672x.f18252m;
                boolean z9 = i8 == 4003 && !z8;
                C5136g0 c5136g0 = (C5136g0) interfaceC5122Z2;
                StreamItem streamItem = (StreamItem) c5136g0.getValue();
                boolean z10 = AbstractC7056w.m12391I0(streamItem.getUrl(), "file:", true) || AbstractC7056w.m12391I0(streamItem.getUrl(), "content:", true);
                boolean m7623A = AbstractC4587d.m7623A(c4672x);
                C6434f c6434f = AbstractC3177h.f11483a;
                if (i8 == 1000001) {
                    enumC3170a = EnumC3170a.f11398U;
                } else if (z10) {
                    enumC3170a = EnumC3170a.f11386O;
                } else {
                    C6434f c6434f2 = AbstractC3177h.f11484b;
                    int i9 = c6434f2.f25935m;
                    if (i8 > c6434f2.f25936n || i9 > i8) {
                        C6434f c6434f3 = AbstractC3177h.f11483a;
                        enumC3170a = (i8 > c6434f3.f25936n || c6434f3.f25935m > i8) ? EnumC3170a.f11378K : m7623A ? EnumC3170a.f11396T : EnumC3170a.f11380L;
                    } else {
                        enumC3170a = z9 ? EnumC3170a.f11384N : EnumC3170a.f11382M;
                    }
                }
                EnumC3170a enumC3170a2 = enumC3170a;
                Object[] objArr = new Object[0];
                C0911j c0911j = new C0911j("provider", (String) interfaceC5122Z.getValue());
                C0911j c0911j2 = new C0911j("episode", (String) obj4);
                C0911j c0911j3 = new C0911j("streamHost", AbstractC8276x5.m13824c0((StreamItem) c5136g0.getValue()));
                C11122w c11122w = (C11122w) obj3;
                long mo5670L0 = c11122w.mo5670L0();
                if (mo5670L0 < 0) {
                    mo5670L0 = 0;
                }
                C3172c m6791P = AbstractC3656a.m6791P(enumC3170a2, objArr, null, c4672x, AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, new C0911j("positionMs", Long.valueOf(mo5670L0)), new C0911j("refusedStatus", (Integer) obj2)), 2);
                long mo5670L02 = c11122w.mo5670L0();
                interfaceC5045f.mo360e(m6791P, (String) obj, Long.valueOf(mo5670L02 >= 0 ? mo5670L02 : 0L));
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4118V0(boolean z8, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7) {
        this.f15194n = z8;
        this.f15197q = list;
        this.f15195o = interfaceC5122Z;
        this.f15196p = interfaceC5122Z2;
        this.f15198r = interfaceC5122Z3;
        this.f15199s = interfaceC5122Z4;
        this.f15200t = interfaceC5122Z5;
        this.f15201u = interfaceC5122Z6;
        this.f15202v = interfaceC5122Z7;
    }
}
