package p273f5;

import android.content.Context;
import com.anilili.data.model.SubtitleItem;
import java.util.Iterator;
import java.util.List;
import p005A4.C0171s;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p100L4.C2880c2;
import p109M4.C3016L;
import p125O4.C3281H2;
import p159S4.C4158j0;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p260e.C6922j;
import p261e0.C6928a;
import p264e5.C6960I;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC8276x5;
import p300i5.C7919M4;
import p300i5.C7929N4;
import p320k5.C9047F7;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p329l5.C9647G4;
import p329l5.C9694L6;
import p396t3.C11122w;

/* renamed from: f5.B */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7187B implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28912m = 1;

    /* renamed from: n */
    public final /* synthetic */ Object f28913n;

    /* renamed from: o */
    public final /* synthetic */ Object f28914o;

    /* renamed from: p */
    public final /* synthetic */ Object f28915p;

    /* renamed from: q */
    public final /* synthetic */ Object f28916q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f28917r;

    /* renamed from: s */
    public final /* synthetic */ Object f28918s;

    /* renamed from: t */
    public final /* synthetic */ Object f28919t;

    /* renamed from: u */
    public final /* synthetic */ Object f28920u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f28921v;

    /* renamed from: w */
    public final /* synthetic */ Object f28922w;

    public /* synthetic */ C7187B(C3281H2 c3281h2, InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z, List list, Context context, C11122w c11122w, String str, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z3) {
        this.f28916q = c3281h2;
        this.f28913n = interfaceC7631D;
        this.f28917r = interfaceC5122Z;
        this.f28918s = list;
        this.f28914o = context;
        this.f28919t = c11122w;
        this.f28920u = str;
        this.f28921v = interfaceC5122Z2;
        this.f28915p = c5136g0;
        this.f28922w = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3281H2 c3281h2;
        boolean z8;
        Object obj2;
        InterfaceC5122Z interfaceC5122Z = this.f28917r;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f28913n;
        Object obj4 = this.f28920u;
        Object obj5 = this.f28919t;
        Object obj6 = this.f28914o;
        Object obj7 = this.f28922w;
        Object obj8 = this.f28918s;
        Object obj9 = this.f28915p;
        Object obj10 = this.f28916q;
        switch (this.f28912m) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "code");
                ((C5136g0) obj9).setValue(null);
                C7305v c7305v = (C7305v) obj10;
                String str2 = c7305v.f30002c;
                String str3 = str2.length() > 0 ? str2 : null;
                AbstractC7277l1.m12586l((InterfaceC7631D) obj3, (C5136g0) interfaceC5122Z, (C5136g0) obj8, (C5136g0) obj5, (C5136g0) obj4, (C5136g0) this.f28921v, (C6922j) obj7, (Context) obj6, str3, new C0171s(str, c7305v.f30001b));
                break;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5159d0(C2880c2.f10153O2, booleanValue, C2880c2.f10259i0);
                List list = AbstractC8276x5.f35673a;
                InterfaceC5122Z interfaceC5122Z2 = this.f28917r;
                Iterator it = ((List) interfaceC5122Z2.getValue()).iterator();
                while (true) {
                    c3281h2 = (C3281H2) obj10;
                    if (it.hasNext()) {
                        Object next = it.next();
                        z8 = booleanValue;
                        if (AbstractC5444k.m9023c(((SubtitleItem) next).getLabel(), c3281h2.m5855b())) {
                            obj2 = next;
                        } else {
                            booleanValue = z8;
                        }
                    } else {
                        z8 = booleanValue;
                        obj2 = null;
                    }
                }
                SubtitleItem subtitleItem = (SubtitleItem) obj2;
                C11122w c11122w = (C11122w) obj5;
                List list2 = (List) obj8;
                Context context = (Context) obj6;
                String str4 = (String) obj4;
                if (!z8) {
                    C7929N4.m13549h(list2, context, c11122w, str4, c3281h2.f11823b.getLabel());
                    break;
                } else if (subtitleItem == null || !C7929N4.m13549h(list2, context, c11122w, str4, subtitleItem.getLabel())) {
                    Boolean bool = Boolean.TRUE;
                    InterfaceC5122Z interfaceC5122Z3 = this.f28921v;
                    interfaceC5122Z3.setValue(bool);
                    AbstractC7635F.m13243x((InterfaceC7631D) obj3, null, null, new C7919M4(context, c3281h2, (C5136g0) obj9, str4, interfaceC5122Z2, (InterfaceC5122Z) obj7, interfaceC5122Z3, null), 3);
                    break;
                }
                break;
            default:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                C9181U7 c9181u7 = (C9181U7) obj10;
                C9047F7 c9047f7 = (C9047F7) obj9;
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C3016L(c9181u7, 27, c9047f7), true, 1678187506), 3);
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C7206H0(14, interfaceC5122Z), true, -1717599191), 3);
                InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj8;
                List list3 = (List) interfaceC5122Z4.getValue();
                C9694L6 c9694l6 = C9694L6.f40947t;
                interfaceC0425y.mo988c(list3.size(), new C9647G4(list3), new C9647G4(14, list3), new C6928a(new C4158j0(list3, c9047f7, c9181u7, 12), true, -632812321));
                AbstractC0203L.m501b(interfaceC0425y, null, new C6928a(new C6960I((C9180U6) obj5, (C5130d0) obj4, this.f28921v, (InterfaceC5122Z) obj3, (C5130d0) obj7, (InterfaceC5122Z) obj6, interfaceC5122Z4, 3), true, 474914602), 3);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C7187B(C7305v c7305v, C5136g0 c5136g0, InterfaceC7631D interfaceC7631D, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, C6922j c6922j, Context context) {
        this.f28916q = c7305v;
        this.f28915p = c5136g0;
        this.f28913n = interfaceC7631D;
        this.f28917r = c5136g02;
        this.f28918s = c5136g03;
        this.f28919t = c5136g04;
        this.f28920u = c5136g05;
        this.f28921v = c5136g06;
        this.f28922w = c6922j;
        this.f28914o = context;
    }

    public /* synthetic */ C7187B(C9181U7 c9181u7, C9047F7 c9047f7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C9180U6 c9180u6, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, C5130d0 c5130d02, InterfaceC5122Z interfaceC5122Z5) {
        this.f28916q = c9181u7;
        this.f28915p = c9047f7;
        this.f28917r = interfaceC5122Z;
        this.f28918s = interfaceC5122Z2;
        this.f28919t = c9180u6;
        this.f28920u = c5130d0;
        this.f28921v = interfaceC5122Z3;
        this.f28913n = interfaceC5122Z4;
        this.f28922w = c5130d02;
        this.f28914o = interfaceC5122Z5;
    }
}
