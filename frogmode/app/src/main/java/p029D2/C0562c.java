package p029D2;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.chromium.net.UrlRequest;
import p037E2.C0738t;
import p041E6.C0911j;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p172U1.C4711s;
import p200X2.C5645b;
import p225a2.C5891o;
import p280g3.C7479d;
import p301i6.AbstractC8304C;
import p301i6.AbstractC8350l0;
import p301i6.C8300A;
import p317k2.C8973b;
import p353o3.C10342c;
import p353o3.C10343d;
import p361p2.C10563d;
import p395t2.C10979b;
import p402u2.C11237i;
import p419w3.C11731F;
import p442z0.AbstractC12295c;

/* renamed from: D2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0562c implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f1967m;

    public /* synthetic */ C0562c(int i8) {
        this.f1967m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1967m) {
            case 0:
                return ((C4711s) obj2).f18560j - ((C4711s) obj).f18560j;
            case 1:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 2:
                return Integer.compare(((C0569j) ((List) obj).get(0)).f2006r, ((C0569j) ((List) obj2).get(0)).f2006r);
            case 3:
                List list = (List) obj;
                List list2 = (List) obj2;
                return C8300A.m13888g(C0579t.m1421c((C0579t) Collections.max(list, new C0562c(6)), (C0579t) Collections.max(list2, new C0562c(6)))).mo13889a(list.size(), list2.size()).mo13891c((C0579t) Collections.max(list, new C0562c(7)), (C0579t) Collections.max(list2, new C0562c(7)), new C0562c(7)).mo13894f();
            case 4:
                return ((C0568i) Collections.max((List) obj)).compareTo((C0568i) Collections.max((List) obj2));
            case 5:
                return ((C0576q) ((List) obj).get(0)).compareTo((C0576q) ((List) obj2).get(0));
            case 6:
                return C0579t.m1421c((C0579t) obj, (C0579t) obj2);
            case 7:
                C0579t c0579t = (C0579t) obj;
                C0579t c0579t2 = (C0579t) obj2;
                AbstractC8350l0 mo13960a = (c0579t.f2073q && c0579t.f2076t) ? C0580u.f2083k : C0580u.f2083k.mo13960a();
                AbstractC8304C abstractC8304C = AbstractC8304C.f35887a;
                boolean z8 = c0579t.f2074r.f18658B;
                int i8 = c0579t.f2078v;
                if (z8) {
                    abstractC8304C = abstractC8304C.mo13891c(Integer.valueOf(i8), Integer.valueOf(c0579t2.f2078v), C0580u.f2083k.mo13960a());
                }
                return abstractC8304C.mo13891c(Integer.valueOf(c0579t.f2079w), Integer.valueOf(c0579t2.f2079w), mo13960a).mo13891c(Integer.valueOf(i8), Integer.valueOf(c0579t2.f2078v), mo13960a).mo13894f();
            case 8:
                return ((C0738t) obj).f2578a - ((C0738t) obj2).f2578a;
            case 9:
                return Float.compare(((C0738t) obj).f2580c, ((C0738t) obj2).f2580c);
            case 10:
                C3228p c3228p = (C3228p) obj2;
                C3223k c3223k = ((C3228p) obj).f11631d;
                C3235w c3235w = C3231s.f11669n;
                Object obj3 = c3223k.f11622m.get(c3235w);
                if (obj3 == null) {
                    obj3 = Float.valueOf(0.0f);
                }
                float floatValue = ((Number) obj3).floatValue();
                Object obj4 = c3228p.f11631d.f11622m.get(c3235w);
                if (obj4 == null) {
                    obj4 = Float.valueOf(0.0f);
                }
                return Float.compare(floatValue, ((Number) obj4).floatValue());
            case 11:
                if (obj == obj2) {
                    return 0;
                }
                if (obj == null) {
                    return -1;
                }
                if (obj2 == null) {
                    return 1;
                }
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C0911j c0911j = (C0911j) obj;
                C0911j c0911j2 = (C0911j) obj2;
                return (((Number) c0911j.f3269n).intValue() - ((Number) c0911j.f3268m).intValue()) - (((Number) c0911j2.f3269n).intValue() - ((Number) c0911j2.f3268m).intValue());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return ((String) obj2).length() - ((String) obj).length();
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5645b c5645b = (C5645b) obj;
                C5645b c5645b2 = (C5645b) obj2;
                return AbstractC8304C.f35887a.mo13890b(c5645b.f22550a, c5645b2.f22550a).mo13890b(c5645b.f22551b, c5645b2.f22551b).mo13889a(c5645b.f22552c, c5645b2.f22552c).mo13894f();
            case AbstractC12295c.f51960e /* 15 */:
                return Integer.compare(((C7479d) obj2).f30827b, ((C7479d) obj).f30827b);
            case 16:
                C8973b c8973b = (C8973b) obj;
                C8973b c8973b2 = (C8973b) obj2;
                int compare = Integer.compare(c8973b.f37565c, c8973b2.f37565c);
                return compare != 0 ? compare : c8973b.f37564b.compareTo(c8973b2.f37564b);
            case 17:
                return Integer.compare(((C10343d) obj).f44174a.f44177b, ((C10343d) obj2).f44174a.f44177b);
            case 18:
                return Long.compare(((C10342c) obj).f44171b, ((C10342c) obj2).f44171b);
            case 19:
                return ((C10563d) obj).f44764a.compareTo(((C10563d) obj2).f44764a);
            case 20:
                return Long.compare(((C10979b) obj).f46639c, ((C10979b) obj2).f46639c);
            case 21:
                return C5891o.m9756b(((C11237i) obj).f47772a.f47768c, ((C11237i) obj2).f47772a.f47768c);
            case 22:
                C11731F c11731f = (C11731F) obj;
                C11731F c11731f2 = (C11731F) obj2;
                int compare2 = Integer.compare(c11731f2.f49636b, c11731f.f49636b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compareTo = c11731f.f49637c.compareTo(c11731f2.f49637c);
                return compareTo != 0 ? compareTo : c11731f.f49638d.compareTo(c11731f2.f49638d);
            default:
                C11731F c11731f3 = (C11731F) obj;
                C11731F c11731f4 = (C11731F) obj2;
                int compare3 = Integer.compare(c11731f4.f49635a, c11731f3.f49635a);
                if (compare3 != 0) {
                    return compare3;
                }
                int compareTo2 = c11731f4.f49637c.compareTo(c11731f3.f49637c);
                return compareTo2 != 0 ? compareTo2 : c11731f4.f49638d.compareTo(c11731f3.f49638d);
        }
    }
}
