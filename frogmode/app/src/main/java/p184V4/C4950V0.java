package p184V4;

import android.os.SystemClock;
import com.anilili.data.model.Media;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1120B;
import p050F6.C1157z;
import p074I4.C1767e;
import p074I4.C1777o;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p349o.AbstractC10303E;

/* renamed from: V4.V0 */
/* loaded from: classes3.dex */
public final class C4950V0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f19891q;

    /* renamed from: r */
    public int f19892r;

    /* renamed from: s */
    public /* synthetic */ Object f19893s;

    /* renamed from: t */
    public final /* synthetic */ C4954X0 f19894t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4950V0(C4954X0 c4954x0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19894t = c4954x0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4950V0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4950V0 c4950v0 = new C4950V0(this.f19894t, interfaceC2717d);
        c4950v0.f19893s = obj;
        return c4950v0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0088 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:8:0x0084, B:10:0x0088, B:12:0x008e, B:13:0x0090, B:14:0x009b, B:16:0x00a1, B:19:0x00b7, B:24:0x00bb, B:54:0x0025, B:55:0x003d, B:57:0x0042, B:59:0x0046, B:60:0x0051, B:62:0x0057, B:65:0x006d, B:66:0x0071, B:73:0x0030), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008e A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:8:0x0084, B:10:0x0088, B:12:0x008e, B:13:0x0090, B:14:0x009b, B:16:0x00a1, B:19:0x00b7, B:24:0x00bb, B:54:0x0025, B:55:0x003d, B:57:0x0042, B:59:0x0046, B:60:0x0051, B:62:0x0057, B:65:0x006d, B:66:0x0071, B:73:0x0030), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:8:0x0084, B:10:0x0088, B:12:0x008e, B:13:0x0090, B:14:0x009b, B:16:0x00a1, B:19:0x00b7, B:24:0x00bb, B:54:0x0025, B:55:0x003d, B:57:0x0042, B:59:0x0046, B:60:0x0051, B:62:0x0057, B:65:0x006d, B:66:0x0071, B:73:0x0030), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008b  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Throwable m1988a;
        C4956Y0 c4956y0;
        List list;
        Media media;
        C1767e c1767e;
        HashSet hashSet;
        Set set;
        List list2;
        List list3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19892r;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C1777o c1777o = C1777o.f6339a;
            this.f19892r = 1;
            obj = c1777o.m3851d(24, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                set = (Set) this.f19891q;
                c1767e = (C1767e) this.f19893s;
                AbstractC4759u.m7881Y(obj);
                C1767e c1767e2 = (C1767e) obj;
                list3 = c1767e2 == null ? c1767e2.f6308a : null;
                if (list3 == null) {
                    list3 = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (!set.contains(new Integer(((Media) obj2).getId()))) {
                        arrayList.add(obj2);
                    }
                }
                m7903z = new C4956Y0(arrayList, c1767e);
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    if (m1988a instanceof CancellationException) {
                        throw m1988a;
                    }
                    C3057n0.f11008a.m5419t("Home personal rows failed", m1988a);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                c4956y0 = (C4956Y0) m7903z;
                C0900B c0900b = C0900B.f3255a;
                if (c4956y0 != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C4954X0 c4954x0 = this.f19894t;
                    c4954x0.f19914h = elapsedRealtime;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    int size = c4956y0.f19934a.size();
                    C1767e c1767e3 = c4956y0.f19935b;
                    Integer num = (c1767e3 == null || (media = c1767e3.f6309b) == null) ? null : new Integer(media.getId());
                    int size2 = (c1767e3 == null || (list = c1767e3.f6308a) == null) ? 0 : list.size();
                    StringBuilder sb = new StringBuilder("Home personal rows forYou=");
                    sb.append(size);
                    sb.append(" because=");
                    sb.append(num);
                    sb.append(":");
                    AbstractC10303E.m16441E(sb, size2, c3057n0);
                    C9528m0 c9528m0 = c4954x0.f19911e;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c4956y0);
                }
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        c1767e = (C1767e) obj;
        if (c1767e == null || (list2 = c1767e.f6308a) == null) {
            hashSet = null;
        } else {
            hashSet = new HashSet();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                hashSet.add(new Integer(((Media) it.next()).getId()));
            }
        }
        Set set2 = hashSet == null ? C1120B.f3914m : hashSet;
        C1777o c1777o2 = C1777o.f6339a;
        this.f19893s = c1767e;
        this.f19891q = set2;
        this.f19892r = 2;
        Object m3854g = c1777o2.m3854g(30, this);
        if (m3854g != enumC2975a) {
            set = set2;
            obj = m3854g;
            C1767e c1767e22 = (C1767e) obj;
            if (c1767e22 == null) {
            }
            if (list3 == null) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (r10.hasNext()) {
            }
            m7903z = new C4956Y0(arrayList2, c1767e);
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
            }
            if (m7903z instanceof C0913l) {
            }
            c4956y0 = (C4956Y0) m7903z;
            C0900B c0900b2 = C0900B.f3255a;
            if (c4956y0 != null) {
            }
            return c0900b2;
        }
        return enumC2975a;
    }
}
