package p184V4;

import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: V4.O0 */
/* loaded from: classes3.dex */
public final class C4937O0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f19825q;

    /* renamed from: r */
    public int f19826r;

    /* renamed from: s */
    public /* synthetic */ Object f19827s;

    /* renamed from: t */
    public final /* synthetic */ C4954X0 f19828t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4937O0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19828t = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4937O0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4937O0 c4937o0 = new C4937O0(this.f19828t, interfaceC2717d);
        c4937o0.f19827s = obj;
        return c4937o0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        Throwable th;
        Object m7903z;
        Throwable m1988a;
        HomeCollections homeCollections;
        C4974f c4974f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f19826r;
        C4954X0 c4954x0 = this.f19828t;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            int i10 = c4954x0.f19918l;
            try {
                C4935N0 c4935n0 = new C4935N0(c4954x0, null);
                this.f19825q = i10;
                this.f19826r = 1;
                Object m13218J = AbstractC7635F.m13218J(15000L, c4935n0, this);
                if (m13218J == enumC2975a) {
                    return enumC2975a;
                }
                i8 = i10;
                obj = m13218J;
            } catch (Throwable th2) {
                i8 = i10;
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                }
                if (m7903z instanceof C0913l) {
                }
                homeCollections = (HomeCollections) m7903z;
                C0900B c0900b = C0900B.f3255a;
                if (homeCollections != null) {
                }
                return c0900b;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f19825q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                }
                if (m7903z instanceof C0913l) {
                }
                homeCollections = (HomeCollections) m7903z;
                C0900B c0900b2 = C0900B.f3255a;
                if (homeCollections != null) {
                }
                return c0900b2;
            }
        }
        m7903z = (HomeCollections) obj;
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        homeCollections = (HomeCollections) m7903z;
        C0900B c0900b22 = C0900B.f3255a;
        if (homeCollections != null) {
            Object value = c4954x0.f19909c.getValue();
            C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
            if (c3531v != null && (c4974f = (C4974f) c3531v.f12820a) != null && i8 == c4954x0.f19918l) {
                LinkedHashMap linkedHashMap = c4954x0.f19919m;
                Collection<C4931L0> values = linkedHashMap.values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    for (C4931L0 c4931l0 : values) {
                        if (c4931l0.f19794a > 1 || c4931l0.f19795b) {
                            break;
                        }
                    }
                }
                C4974f m6808o = AbstractC3656a.m6808o(homeCollections);
                if (!m6808o.equals(c4974f)) {
                    c4954x0.f19929w++;
                    for (C4931L0 c4931l02 : linkedHashMap.values()) {
                        c4931l02.f19794a = 1;
                        c4931l02.f19796c = true;
                    }
                    C1120B c1120b = C1120B.f3914m;
                    C9528m0 c9528m0 = c4954x0.f19922p;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c1120b);
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    List list = m6808o.f20031b;
                    int size = list.size();
                    List list2 = list;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Integer(((Media) it.next()).getId()));
                    }
                    List list3 = c4974f.f20031b;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(new Integer(((Media) it2.next()).getId()));
                    }
                    c3057n0.m5415e("Home revalidated newest=" + size + " newestChanged=" + (true ^ arrayList.equals(arrayList2)));
                    C3531v c3531v2 = new C3531v(m6808o);
                    C9528m0 c9528m02 = c4954x0.f19909c;
                    c9528m02.getClass();
                    c9528m02.m15773k(null, c3531v2);
                }
            }
        }
        return c0900b22;
    }
}
