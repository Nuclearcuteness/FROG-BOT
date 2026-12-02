package p150R4;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p039E4.AbstractC0855q;
import p039E4.C0812O;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p100L4.C2880c2;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p329l5.AbstractC9761T2;

/* renamed from: R4.d3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3876d3 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14119m;

    /* renamed from: n */
    public final /* synthetic */ String f14120n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14121o;

    public /* synthetic */ C3876d3(String str, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f14119m = i8;
        this.f14120n = str;
        this.f14121o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        LinkedHashSet m2243V;
        String str = null;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f14121o;
        String str2 = this.f14120n;
        int i8 = this.f14119m;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        switch (i8) {
            case 0:
                if (booleanValue) {
                    str = str2;
                } else {
                    String str3 = (String) interfaceC5122Z.getValue();
                    if (!AbstractC5444k.m9023c(str3, str2)) {
                        str = str3;
                    }
                }
                interfaceC5122Z.setValue(str);
                break;
            case 1:
                if (booleanValue) {
                    str = str2;
                } else {
                    String str4 = (String) interfaceC5122Z.getValue();
                    if (!AbstractC5444k.m9023c(str4, str2)) {
                        str = str4;
                    }
                }
                interfaceC5122Z.setValue(str);
                break;
            case 2:
                if (booleanValue) {
                    str = str2;
                } else {
                    String str5 = (String) interfaceC5122Z.getValue();
                    if (!AbstractC5444k.m9023c(str5, str2)) {
                        str = str5;
                    }
                }
                interfaceC5122Z.setValue(str);
                break;
            case 3:
                Set set = (Set) interfaceC5122Z.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : set) {
                    if (!AbstractC0855q.m1921b((String) obj2).equals(AbstractC0855q.m1921b(str2))) {
                        arrayList.add(obj2);
                    }
                }
                Set m2337w1 = AbstractC1147p.m2337w1(arrayList);
                C2880c2 c2880c2 = C2880c2.f10210a;
                if (!booleanValue) {
                    m2337w1 = AbstractC1130L.m2243V(m2337w1, str2);
                }
                C2880c2.m5182p0(m2337w1);
                C0812O.f2913a.m1868q(true);
                break;
            default:
                C2880c2 c2880c22 = C2880c2.f10210a;
                if (booleanValue) {
                    List list = AbstractC9761T2.f41287a;
                    m2243V = AbstractC1130L.m2240S((Set) interfaceC5122Z.getValue(), str2);
                } else {
                    List list2 = AbstractC9761T2.f41287a;
                    m2243V = AbstractC1130L.m2243V((Set) interfaceC5122Z.getValue(), str2);
                }
                C2880c2.m5174l0(m2243V);
                break;
        }
        return c0900b;
    }
}
