package p004A3;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.UrlRequest;
import p001A0.C0020b;
import p017C.C0417q;
import p041E6.C0900B;
import p043F.AbstractC0954J;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p062H0.AbstractC1354J;
import p062H0.AbstractC1383g0;
import p062H0.C1380f;
import p062H0.C1399o0;
import p070I0.AbstractC1585a;
import p070I0.C1649v0;
import p070I0.C1660z;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p129P.AbstractC3489c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.C5168w0;
import p188W.EnumC5156q0;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5445l;
import p206Y.C5709f;
import p244c1.C6454i;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p268f0.C7060b;
import p268f0.InterfaceC7069k;
import p277g0.AbstractC7342B;
import p277g0.C7371x;
import p293h7.AbstractC7635F;
import p293h7.C7625A;
import p293h7.C7691l;
import p293h7.InterfaceC7689k;
import p293h7.InterfaceC7692l0;
import p295i0.AbstractC7739r;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7733l;
import p295i0.C7735n;
import p295i0.InterfaceC7724c;
import p295i0.InterfaceC7736o;
import p295i0.InterfaceC7738q;
import p313j7.C8947e;
import p331l7.C10062A;
import p340m7.C10222t;
import p359p0.C10516Y;
import p359p0.InterfaceC10545u;
import p384s.C10812C;
import p385s0.C10849c;
import p399u.C11161O;
import p399u.EnumC11149C;
import p407v.C11341J;
import p432y.C11939A0;
import p432y.C11943C0;
import p442z0.AbstractC12295c;

/* renamed from: A3.q */
/* loaded from: classes.dex */
public final class C0143q extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f535n;

    /* renamed from: o */
    public final /* synthetic */ Object f536o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0143q(int i8, Object obj) {
        super(2);
        this.f535n = i8;
        this.f536o = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v57, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r0v68, types: [h7.l0] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r3v22, types: [V6.e, W6.l] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[], java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.Collection] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7069k interfaceC7069k;
        ArrayList arrayList;
        char c6 = 7;
        int i8 = 4;
        InterfaceC7689k interfaceC7689k = null;
        r14 = false;
        r14 = false;
        boolean z8 = false;
        switch (this.f535n) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC4759u.m7888i((C0148v) this.f536o, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return C0900B.f3255a;
            case 1:
                return new C6454i(AbstractC3489c.m6465j(0, ((C7729h) this.f536o).m13356a(0, (int) (((C6457l) obj).f25998a & 4294967295L))));
            case 2:
                return new C6454i(((C7730i) this.f536o).mo13355a(0L, ((C6457l) obj).f25998a, (EnumC6458m) obj2));
            case 3:
                return new C6454i(AbstractC3489c.m6465j(((InterfaceC7724c) this.f536o).mo13354a(0, (int) (((C6457l) obj).f25998a >> 32), (EnumC6458m) obj2), 0));
            case 4:
                int intValue = ((Number) obj2).intValue();
                AbstractC0954J abstractC0954J = (AbstractC0954J) this.f536o;
                abstractC0954J.f3459r.m8390g(abstractC0954J.m2049i(intValue));
                return C0900B.f3255a;
            case 5:
                InterfaceC10545u interfaceC10545u = (InterfaceC10545u) obj;
                C10849c c10849c = (C10849c) obj2;
                AbstractC1383g0 abstractC1383g0 = (AbstractC1383g0) this.f536o;
                if (abstractC1383g0.f4874x.m2846F()) {
                    C1399o0 snapshotObserver = ((C1660z) AbstractC1354J.m2908a(abstractC1383g0.f4874x)).getSnapshotObserver();
                    C10516Y c10516y = AbstractC1383g0.f4852R;
                    snapshotObserver.m3095a(abstractC1383g0, C1380f.f4831q, new C0417q(abstractC1383g0, interfaceC10545u, c10849c, i8));
                    abstractC1383g0.f4871O = false;
                } else {
                    abstractC1383g0.f4871O = true;
                }
                return C0900B.f3255a;
            case 6:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    ((AbstractC1585a) this.f536o).mo3499b(0, c5155q);
                }
                return C0900B.f3255a;
            case 7:
                ((Number) obj2).intValue();
                ((C1649v0) this.f536o).mo3499b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            case 8:
                Set set = (Set) obj;
                C5168w0 c5168w0 = (C5168w0) this.f536o;
                synchronized (c5168w0.f20837b) {
                    try {
                        if (((EnumC5156q0) c5168w0.f20853r.getValue()).compareTo(EnumC5156q0.f20771q) >= 0) {
                            C10812C c10812c = c5168w0.f20842g;
                            if (set instanceof C5709f) {
                                C10812C c10812c2 = ((C5709f) set).f22643m;
                                Object[] objArr = c10812c2.f46015b;
                                long[] jArr = c10812c2.f46014a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i9 = 0;
                                    while (true) {
                                        long j8 = jArr[i9];
                                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i10 = 8 - ((~(i9 - length)) >>> 31);
                                            for (int i11 = 0; i11 < i10; i11++) {
                                                if ((j8 & 255) < 128) {
                                                    Object obj3 = objArr[(i9 << 3) + i11];
                                                    if (!(obj3 instanceof AbstractC7342B) || ((AbstractC7342B) obj3).m12672d(1)) {
                                                        c10812c.m17351a(obj3);
                                                    }
                                                }
                                                j8 >>= 8;
                                            }
                                            if (i10 != 8) {
                                            }
                                        }
                                        if (i9 != length) {
                                            i9++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof AbstractC7342B) || ((AbstractC7342B) obj4).m12672d(1)) {
                                        c10812c.m17351a(obj4);
                                    }
                                }
                            }
                            interfaceC7689k = c5168w0.m8649x();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (interfaceC7689k != null) {
                    ((C7691l) interfaceC7689k).mo623k(C0900B.f3255a);
                }
                return C0900B.f3255a;
            case 9:
                Set set2 = (Set) obj;
                if (!(set2 instanceof C5709f)) {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj5 : set3) {
                            if ((obj5 instanceof AbstractC7342B) && !((AbstractC7342B) obj5).m12672d(4)) {
                            }
                            ((C8947e) this.f536o).mo14943s(set2);
                        }
                    }
                    return C0900B.f3255a;
                }
                C10812C c10812c3 = ((C5709f) set2).f22643m;
                Object[] objArr2 = c10812c3.f46015b;
                long[] jArr2 = c10812c3.f46014a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j9 = jArr2[i12];
                        if ((((~j9) << c6) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j9 & 255) < 128) {
                                    Object obj6 = objArr2[(i12 << 3) + i14];
                                    if ((obj6 instanceof AbstractC7342B) && !((AbstractC7342B) obj6).m12672d(4)) {
                                    }
                                }
                                j9 >>= 8;
                            }
                            if (i13 != 8) {
                            }
                        }
                        if (i12 != length2) {
                            i12++;
                            c6 = 7;
                        }
                    }
                }
                return C0900B.f3255a;
            case 10:
                C7060b c7060b = (C7060b) obj;
                List list = (List) ((AbstractC5445l) this.f536o).mo3i(c7060b, obj2);
                int size = list.size();
                for (int i15 = 0; i15 < size; i15++) {
                    Object obj7 = list.get(i15);
                    if (obj7 != null && (interfaceC7069k = c7060b.f28404n) != null && !interfaceC7069k.mo1553a(obj7)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                List list2 = list;
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            case 11:
                Set set4 = (Set) obj;
                while (true) {
                    C7371x c7371x = (C7371x) this.f536o;
                    AtomicReference atomicReference = c7371x.f30222b;
                    Object obj8 = atomicReference.get();
                    if (obj8 == null) {
                        arrayList = set4;
                    } else if (obj8 instanceof Set) {
                        arrayList = AbstractC1148q.m2345h0(new Set[]{obj8, set4});
                    } else {
                        if (!(obj8 instanceof List)) {
                            AbstractC5157r.m8547B("Unexpected notification");
                            throw null;
                        }
                        arrayList = AbstractC1147p.m2317c1((Collection) obj8, AbstractC4759u.m7871M(set4));
                    }
                    while (!atomicReference.compareAndSet(obj8, arrayList)) {
                        if (atomicReference.get() != obj8) {
                            break;
                        }
                    }
                    if (C7371x.m12755a(c7371x)) {
                        c7371x.f30221a.mo350c(new C0020b(29, c7371x));
                    }
                    return C0900B.f3255a;
                    break;
                }
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7736o) obj2;
                if (interfaceC7738q2 instanceof C7733l) {
                    InterfaceC5045f interfaceC5045f = ((C7733l) interfaceC7738q2).f31622o;
                    AbstractC5433A.m9010d(3, interfaceC5045f);
                    C7735n c7735n = C7735n.f31624m;
                    C5155q c5155q2 = (C5155q) this.f536o;
                    interfaceC7738q2 = AbstractC7739r.m13359b(c5155q2, (InterfaceC7738q) interfaceC5045f.mo360e(c7735n, c5155q2, 0));
                }
                return interfaceC7738q.mo483j(interfaceC7738q2);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int intValue2 = ((Number) obj).intValue();
                InterfaceC2721h interfaceC2721h = (InterfaceC2721h) obj2;
                InterfaceC2722i key = interfaceC2721h.getKey();
                InterfaceC2721h mo3363z = ((C10062A) this.f536o).f43178q.mo3363z(key);
                if (key != C7625A.f31439n) {
                    return Integer.valueOf(interfaceC2721h != mo3363z ? Integer.MIN_VALUE : intValue2 + 1);
                }
                InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) mo3363z;
                for (?? r02 = (InterfaceC7692l0) interfaceC2721h; r02 != 0; r02 = r02.getParent()) {
                    if (r02 == interfaceC7692l0 || !(r02 instanceof C10222t)) {
                        interfaceC7689k = r02;
                        if (interfaceC7689k != interfaceC7692l0) {
                            if (interfaceC7692l0 != null) {
                                intValue2++;
                            }
                            return Integer.valueOf(intValue2);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC7689k + ", expected child of " + interfaceC7692l0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (interfaceC7689k != interfaceC7692l0) {
                }
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC11149C enumC11149C = (EnumC11149C) obj;
                EnumC11149C enumC11149C2 = (EnumC11149C) obj2;
                EnumC11149C enumC11149C3 = EnumC11149C.f47458o;
                if (enumC11149C == enumC11149C3 && enumC11149C2 == enumC11149C3 && !((C11161O) this.f536o).f47504a.f47572e) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case AbstractC12295c.f51960e /* 15 */:
                ((Number) obj2).intValue();
                ((C11341J) this.f536o).m18548a(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            default:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                C11943C0 c11943c0 = (C11943C0) this.f536o;
                AbstractC7635F.m13243x(c11943c0.m13357m0(), null, null, new C11939A0(c11943c0, floatValue, floatValue2, null), 3);
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0143q(InterfaceC5044e interfaceC5044e) {
        super(2);
        this.f535n = 10;
        this.f536o = (AbstractC5445l) interfaceC5044e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0143q(Object obj, int i8, int i9) {
        super(2);
        this.f535n = i9;
        this.f536o = obj;
    }
}
