package p008B;

import android.graphics.RectF;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.LinkedHashMap;
import java.util.List;
import org.chromium.net.UrlRequest;
import p003A2.C0061c;
import p009B0.C0305v;
import p026D.C0481D;
import p026D.C0498f;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p078J.AbstractC1852d0;
import p078J.C1832T0;
import p078J.InterfaceC1886u0;
import p112N.C3117N;
import p145R.C3719g;
import p162T.C4221B2;
import p162T.C4314W0;
import p162T.EnumC4226C2;
import p170U.C4590B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.C5454u;
import p244c1.C6446a;
import p244c1.C6457l;
import p244c1.EnumC6458m;
import p278g1.C7387n;
import p278g1.C7392s;
import p295i0.C7728g;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;

/* renamed from: B.j */
/* loaded from: classes3.dex */
public final class C0236j extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f800n;

    /* renamed from: o */
    public final /* synthetic */ Object f801o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0236j(int i8, Object obj) {
        super(2);
        this.f800n = i8;
        this.f801o = obj;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        boolean m16546g;
        switch (this.f800n) {
            case 0:
                return Integer.valueOf(((C7728g) this.f801o).mo13354a(0, ((Number) obj).intValue(), (EnumC6458m) obj2));
            case 1:
                ((Number) obj2).intValue();
                return new C0498f(((C0498f) ((InterfaceC5042c) this.f801o).mo350c((C0481D) obj)).f1761a);
            case 2:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List list = (List) this.f801o;
                    int size = list.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        InterfaceC5044e interfaceC5044e = (InterfaceC5044e) list.get(i8);
                        int i9 = c5155q.f20740P;
                        InterfaceC1392l.f4899d.getClass();
                        C1388j c1388j = C1390k.f4892c;
                        c5155q.m8513c0();
                        if (c5155q.f20739O) {
                            c5155q.m8532m(c1388j);
                        } else {
                            c5155q.m8531l0();
                        }
                        C1386i c1386i = C1390k.f4896g;
                        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                            AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                        }
                        interfaceC5044e.mo3i(c5155q, 0);
                        c5155q.m8536q(true);
                    }
                }
                return C0900B.f3255a;
            case 3:
                ((Number) obj2).intValue();
                AbstractC1852d0.m3901d((C3117N) this.f801o, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return C0900B.f3255a;
            case 4:
                ((InterfaceC1886u0) this.f801o).mo3931e(((C10333c) obj2).f44133a);
                return C0900B.f3255a;
            case 5:
                ((Number) obj2).intValue();
                ((C1832T0) this.f801o).m3880a(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            case 6:
                C10334d m11707T = AbstractC6577C.m11707T((RectF) obj);
                C10334d m11707T2 = AbstractC6577C.m11707T((RectF) obj2);
                switch (((C0061c) this.f801o).f156m) {
                    case 18:
                        m16546g = m11707T.m16546g(m11707T2);
                        break;
                    default:
                        m16546g = m11707T2.m16540a(m11707T.m16541b());
                        break;
                }
                return Boolean.valueOf(m16546g);
            case 7:
                float floatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                ((C3719g) this.f801o).f13493e.m8387g(floatValue);
                return C0900B.f3255a;
            case 8:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    ((InterfaceC5045f) this.f801o).mo360e(C0269z0.f889a, c5155q2, 0);
                }
                return C0900B.f3255a;
            case 9:
                ((Number) obj2).intValue();
                ((C4314W0) this.f801o).mo3499b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            case 10:
                long j8 = ((C6457l) obj).f25998a;
                float m11060g = C6446a.m11060g(((C6446a) obj2).f25979a);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                EnumC4226C2 enumC4226C2 = EnumC4226C2.f15830m;
                linkedHashMap.put(enumC4226C2, Float.valueOf(m11060g));
                int i10 = (int) (j8 & 4294967295L);
                float f8 = i10;
                float f9 = m11060g / 2;
                EnumC4226C2 enumC4226C22 = EnumC4226C2.f15832o;
                C4221B2 c4221b2 = (C4221B2) this.f801o;
                if (f8 > f9 && !c4221b2.f15814a) {
                    linkedHashMap.put(enumC4226C22, Float.valueOf(m11060g / 2.0f));
                }
                EnumC4226C2 enumC4226C23 = EnumC4226C2.f15831n;
                if (i10 != 0) {
                    linkedHashMap.put(enumC4226C23, Float.valueOf(Math.max(0.0f, m11060g - f8)));
                }
                C4590B c4590b = new C4590B(linkedHashMap);
                int ordinal = ((EnumC4226C2) c4221b2.f15815b.f17956h.getValue()).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1 && ordinal != 2) {
                        throw new C0907f();
                    }
                    if (linkedHashMap.containsKey(enumC4226C22)) {
                        enumC4226C2 = enumC4226C22;
                    } else if (linkedHashMap.containsKey(enumC4226C23)) {
                        enumC4226C2 = enumC4226C23;
                    }
                }
                return new C0911j(c4590b, enumC4226C2);
            case 11:
                ((Number) obj2).intValue();
                ((C7387n) this.f801o).mo3499b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((Number) obj2).intValue();
                ((C7392s) this.f801o).mo3499b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            default:
                float floatValue2 = ((Number) obj2).floatValue();
                ((C0305v) obj).m695a();
                ((C5454u) this.f801o).f22110m = floatValue2;
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0236j(Object obj, int i8, int i9) {
        super(2);
        this.f800n = i9;
        this.f801o = obj;
    }
}
