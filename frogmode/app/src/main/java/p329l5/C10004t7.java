package p329l5;

import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p277g0.C7368u;
import p293h7.C7643J;
import p304j$.time.LocalDate;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p437y4.C12221l1;

/* renamed from: l5.t7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10004t7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42885m;

    /* renamed from: n */
    public final /* synthetic */ Object f42886n;

    /* renamed from: o */
    public final /* synthetic */ Object f42887o;

    /* renamed from: p */
    public final /* synthetic */ Object f42888p;

    public /* synthetic */ C10004t7(Object obj, Object obj2, Object obj3, int i8) {
        this.f42885m = i8;
        this.f42886n = obj;
        this.f42887o = obj2;
        this.f42888p = obj3;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        float f8;
        int i8;
        int i9;
        int i10;
        long j8;
        float f9;
        C10004t7 c10004t7 = this;
        switch (c10004t7.f42885m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                int i11 = 3;
                float mo627y = interfaceC10742d.mo627y(3);
                int i12 = 15;
                int i13 = 7;
                float min = Math.min((C10336f.m16555e(interfaceC10742d.mo2902c()) - (14 * mo627y)) / 15, (C10336f.m16552b(interfaceC10742d.mo2902c()) - (6 * mo627y)) / 7);
                LocalDate localDate = (LocalDate) c10004t7.f42886n;
                long epochDay = localDate.toEpochDay();
                int value = localDate.getDayOfWeek().getValue() % 7;
                int i14 = 0;
                while (i14 < i12) {
                    int i15 = 0;
                    while (i15 < i13) {
                        long j9 = ((epochDay - value) - ((14 - i14) * 7)) + i15;
                        if (j9 <= epochDay) {
                            Integer num = (Integer) ((C7368u) c10004t7.f42887o).get(Long.valueOf(j9));
                            int intValue = num != null ? num.intValue() : 0;
                            C9180U6 c9180u6 = (C9180U6) c10004t7.f42888p;
                            if (intValue == 0) {
                                j8 = C10548x.m17061c(0.55f, c9180u6.f38629j);
                            } else {
                                long j10 = c9180u6.f38620a;
                                if (intValue == 1) {
                                    f9 = 0.45f;
                                } else if (intValue <= i11) {
                                    f9 = 0.75f;
                                } else {
                                    j8 = j10;
                                }
                                j8 = C10548x.m17061c(f9, j10);
                            }
                            float f10 = min + mo627y;
                            float f11 = i14 * f10;
                            float f12 = f10 * i15;
                            i10 = i15;
                            i8 = value;
                            i9 = i14;
                            f8 = min;
                            AbstractC10303E.m16458l(interfaceC10742d, j8, AbstractC10102f.m16042I(f11, f12), AbstractC10102f.m16043J(min, min), 0.0f, null, 0, 120);
                            if (j9 == epochDay) {
                                AbstractC10303E.m16458l(interfaceC10742d, c9180u6.f38621b, AbstractC10102f.m16042I(f11, f12), AbstractC10102f.m16043J(f8, f8), 0.0f, new C10746h(interfaceC10742d.mo627y((float) 1.5d), 0.0f, 0, 0, 30), 0, 104);
                            }
                        } else {
                            f8 = min;
                            i8 = value;
                            i9 = i14;
                            i10 = i15;
                        }
                        i15 = i10 + 1;
                        c10004t7 = this;
                        min = f8;
                        value = i8;
                        i14 = i9;
                        i11 = 3;
                        i13 = 7;
                    }
                    i14++;
                    c10004t7 = this;
                    i11 = 3;
                    i12 = 15;
                    i13 = 7;
                }
                break;
            case 1:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C9894h5 c9894h5 = new C9894h5(29);
                List list = (List) c10004t7.f42886n;
                interfaceC0425y.mo988c(list.size(), new C9631E6(c9894h5, 14, list), new C9647G4(23, list), new C6928a(new C9629E4(list, (InterfaceC5122Z) c10004t7.f42887o, (C9181U7) c10004t7.f42888p), true, -632812321));
                break;
            case 2:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                C9181U7 c9181u7 = (C9181U7) c10004t7.f42888p;
                String str = (String) c10004t7.f42887o;
                AbstractC0203L.m501b(interfaceC0425y2, "all", new C6928a(new C9733Q0(3, str, c9181u7), true, 1548967420), 2);
                C9894h5 c9894h52 = new C9894h5(28);
                List list2 = (List) c10004t7.f42886n;
                interfaceC0425y2.mo988c(list2.size(), new C9631E6(c9894h52, 15, list2), new C9647G4(24, list2), new C6928a(new C9741R0(list2, str, c9181u7, 1), true, -632812321));
                break;
            default:
                ((C12221l1) c10004t7.f42886n).f51602o.remove((Integer) c10004t7.f42887o, (C7643J) c10004t7.f42888p);
                break;
        }
        return C0900B.f3255a;
    }
}
