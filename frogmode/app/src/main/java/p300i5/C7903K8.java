package p300i5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p012B3.C0331a;
import p041E6.C0911j;
import p091K4.C2574q0;
import p193W4.C5399s2;
import p320k5.AbstractC9460y4;
import p320k5.C9050G1;
import p320k5.C9132P2;
import p320k5.C9142Q3;
import p320k5.C9193W1;
import p320k5.C9392r;
import p320k5.C9406s4;
import p320k5.C9442w4;
import p320k5.C9462y6;
import p329l5.C9661I0;
import p329l5.C9765T6;
import p329l5.C9887g7;
import p437y4.C12243t;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: i5.K8 */
/* loaded from: classes3.dex */
public final class C7903K8 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f32711m;

    /* renamed from: n */
    public final /* synthetic */ Object f32712n;

    public /* synthetic */ C7903K8(int i8, Object obj) {
        this.f32711m = i8;
        this.f32712n = obj;
    }

    /* JADX WARN: Type inference failed for: r6v23, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v25, types: [java.lang.Object, java.util.List] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object obj3 = this.f32712n;
        switch (this.f32711m) {
            case 0:
                int compare = ((C2574q0) obj3).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                C12263z1 c12263z1 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i(((C7994U7) obj).f33519a)), Integer.valueOf(C12263z1.m19481i(((C7994U7) obj2).f33519a)));
            case 1:
                int compare2 = ((C7903K8) obj3).compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC12295c.m19535l(Integer.valueOf(((C7994U7) obj).f33520b.ordinal()), Integer.valueOf(((C7994U7) obj2).f33520b.ordinal()));
            case 2:
                int compare3 = ((C7903K8) obj3).compare(obj, obj2);
                if (compare3 != 0) {
                    return compare3;
                }
                C7994U7 c7994u7 = (C7994U7) obj;
                C12263z1 c12263z12 = C12263z1.f51811a;
                C7994U7 c7994u72 = (C7994U7) obj2;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19483k(c7994u7.f33519a, c7994u7.f33520b).indexOf(c7994u7.f33523e)), Integer.valueOf(C12263z1.m19483k(c7994u72.f33519a, c7994u72.f33520b).indexOf(c7994u72.f33523e)));
            case 3:
                int compare4 = ((C9392r) obj3).compare(obj, obj2);
                return compare4 != 0 ? compare4 : AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 4:
                ArrayList arrayList = (ArrayList) obj3;
                return AbstractC12295c.m19535l(Boolean.valueOf(arrayList.contains(((C0911j) obj2).f3268m)), Boolean.valueOf(arrayList.contains(((C0911j) obj).f3268m)));
            case 5:
                ?? r62 = ((C9050G1) obj).f37883a;
                ((C9193W1) obj3).getClass();
                return AbstractC12295c.m19535l(Integer.valueOf(C9193W1.m15336j(r62)), Integer.valueOf(C9193W1.m15336j(((C9050G1) obj2).f37883a)));
            case 6:
                int compare5 = ((C7903K8) obj3).compare(obj, obj2);
                return compare5 != 0 ? compare5 : AbstractC12295c.m19535l(Integer.valueOf(((C9050G1) obj).f37883a.size()), Integer.valueOf(((C9050G1) obj2).f37883a.size()));
            case 7:
                int compare6 = ((C9392r) obj3).compare(obj, obj2);
                return compare6 != 0 ? compare6 : AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 8:
                int compare7 = ((C9392r) obj3).compare(obj, obj2);
                return compare7 != 0 ? compare7 : AbstractC12295c.m19535l(((C9132P2) obj).f38352c, ((C9132P2) obj2).f38352c);
            case 9:
                int compare8 = ((C9392r) obj3).compare(obj, obj2);
                return compare8 != 0 ? compare8 : AbstractC12295c.m19535l(((C9142Q3) obj).f38409c, ((C9142Q3) obj2).f38409c);
            case 10:
                int compare9 = ((C9392r) obj3).compare(obj, obj2);
                return compare9 != 0 ? compare9 : AbstractC12295c.m19535l(((C9442w4) obj).f39870c, ((C9442w4) obj2).f39870c);
            case 11:
                int compare10 = ((C9392r) obj3).compare(obj, obj2);
                return compare10 != 0 ? compare10 : AbstractC12295c.m19535l((Comparable) ((C9406s4) obj).m15647a().f3278m, (Comparable) ((C9406s4) obj2).m15647a().f3278m);
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int compare11 = ((C7903K8) obj3).compare(obj, obj2);
                return compare11 != 0 ? compare11 : AbstractC12295c.m19535l((Comparable) ((C9406s4) obj).m15647a().f3279n, (Comparable) ((C9406s4) obj2).m15647a().f3279n);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int compare12 = ((C7903K8) obj3).compare(obj, obj2);
                return compare12 != 0 ? compare12 : AbstractC12295c.m19535l((Comparable) ((C9406s4) obj).m15647a().f3280o, (Comparable) ((C9406s4) obj2).m15647a().f3280o);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int compare13 = ((C7903K8) obj3).compare(obj, obj2);
                return compare13 != 0 ? compare13 : AbstractC12295c.m19535l(Integer.valueOf(-((C9406s4) obj).f39731c), Integer.valueOf(-((C9406s4) obj2).f39731c));
            case AbstractC12295c.f51960e /* 15 */:
                int compare14 = ((C7903K8) obj3).compare(obj, obj2);
                return compare14 != 0 ? compare14 : AbstractC12295c.m19535l(Long.valueOf(-((C9406s4) obj).f39732d), Long.valueOf(-((C9406s4) obj2).f39732d));
            case 16:
                int compare15 = ((C9392r) obj3).compare(obj, obj2);
                return compare15 != 0 ? compare15 : AbstractC12295c.m19535l(Integer.valueOf(((C9462y6) obj).f39949c), Integer.valueOf(((C9462y6) obj2).f39949c));
            case 17:
                int compare16 = ((C7903K8) obj3).compare(obj, obj2);
                return compare16 != 0 ? compare16 : AbstractC12295c.m19535l(Long.valueOf(((C9462y6) obj2).f39953g), Long.valueOf(((C9462y6) obj).f39953g));
            case 18:
                int compare17 = ((C9392r) obj3).compare(obj, obj2);
                if (compare17 != 0) {
                    return compare17;
                }
                return AbstractC12295c.m19535l(Boolean.valueOf(AbstractC9460y4.m15694a(((C5399s2) obj).f21975c) == null), Boolean.valueOf(AbstractC9460y4.m15694a(((C5399s2) obj2).f21975c) == null));
            case 19:
                int compare18 = ((C7903K8) obj3).compare(obj, obj2);
                return compare18 != 0 ? compare18 : AbstractC12295c.m19535l(AbstractC9460y4.m15694a(((C5399s2) obj).f21975c), AbstractC9460y4.m15694a(((C5399s2) obj2).f21975c));
            case 20:
                int compare19 = ((C7903K8) obj3).compare(obj, obj2);
                return compare19 != 0 ? compare19 : AbstractC12295c.m19535l(((C5399s2) obj).f21975c.f22017a, ((C5399s2) obj2).f21975c.f22017a);
            case 21:
                int compare20 = ((C9661I0) obj3).compare(obj, obj2);
                if (compare20 != 0) {
                    return compare20;
                }
                long j8 = ((C9765T6) obj).f41344d;
                if (j8 == null) {
                    j8 = Long.MAX_VALUE;
                }
                long j9 = ((C9765T6) obj2).f41344d;
                if (j9 == null) {
                    j9 = Long.MAX_VALUE;
                }
                return AbstractC12295c.m19535l(j8, j9);
            case 22:
                int compare21 = ((C9661I0) obj3).compare(obj, obj2);
                if (compare21 != 0) {
                    return compare21;
                }
                long j10 = ((C9765T6) obj).f41344d;
                if (j10 == null) {
                    j10 = Long.MAX_VALUE;
                }
                long j11 = ((C9765T6) obj2).f41344d;
                if (j11 == null) {
                    j11 = Long.MAX_VALUE;
                }
                return AbstractC12295c.m19535l(j10, j11);
            case 23:
                int compare22 = ((C9661I0) obj3).compare(obj, obj2);
                return compare22 != 0 ? compare22 : AbstractC12295c.m19535l(((C9887g7) obj).f42159a, ((C9887g7) obj2).f42159a);
            case 24:
                int compare23 = ((C9661I0) obj3).compare(obj, obj2);
                return compare23 != 0 ? compare23 : AbstractC12295c.m19535l(((C9132P2) obj).f38352c, ((C9132P2) obj2).f38352c);
            case 25:
                int compare24 = ((C9661I0) obj3).compare(obj, obj2);
                return compare24 != 0 ? compare24 : AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 26:
                int compare25 = ((C0331a) obj3).compare(obj, obj2);
                if (compare25 != 0) {
                    return compare25;
                }
                int i8 = ((C12243t) obj2).f51738j;
                if (i8 == null) {
                    i8 = 0;
                }
                int i9 = ((C12243t) obj).f51738j;
                if (i9 == null) {
                    i9 = 0;
                }
                return AbstractC12295c.m19535l(i8, i9);
            case 27:
                int compare26 = ((C0331a) obj3).compare(obj, obj2);
                if (compare26 != 0) {
                    return compare26;
                }
                int i10 = ((C12243t) obj2).f51738j;
                if (i10 == null) {
                    i10 = 0;
                }
                int i11 = ((C12243t) obj).f51738j;
                if (i11 == null) {
                    i11 = 0;
                }
                return AbstractC12295c.m19535l(i10, i11);
            case 28:
                int compare27 = ((C0331a) obj3).compare(obj, obj2);
                if (compare27 != 0) {
                    return compare27;
                }
                int i12 = ((C12243t) obj2).f51738j;
                if (i12 == null) {
                    i12 = 0;
                }
                int i13 = ((C12243t) obj).f51738j;
                if (i13 == null) {
                    i13 = 0;
                }
                return AbstractC12295c.m19535l(i12, i13);
            default:
                int compare28 = ((C0331a) obj3).compare(obj, obj2);
                if (compare28 != 0) {
                    return compare28;
                }
                int i14 = ((C12243t) obj2).f51738j;
                if (i14 == null) {
                    i14 = 0;
                }
                int i15 = ((C12243t) obj).f51738j;
                if (i15 == null) {
                    i15 = 0;
                }
                return AbstractC12295c.m19535l(i14, i15);
        }
    }
}
