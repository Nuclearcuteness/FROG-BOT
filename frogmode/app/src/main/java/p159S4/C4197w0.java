package p159S4;

import com.anilili.data.model.EpisodeItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p322k7.C9528m0;
import p437y4.C12201f;

/* renamed from: S4.w0 */
/* loaded from: classes.dex */
public final class C4197w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15724q;

    /* renamed from: r */
    public /* synthetic */ Object f15725r;

    /* renamed from: s */
    public final /* synthetic */ int f15726s;

    /* renamed from: t */
    public final /* synthetic */ C4077H0 f15727t;

    /* renamed from: u */
    public final /* synthetic */ Integer f15728u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4197w0(int i8, InterfaceC2717d interfaceC2717d, C4077H0 c4077h0, Integer num) {
        super(2, interfaceC2717d);
        this.f15726s = i8;
        this.f15727t = c4077h0;
        this.f15728u = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4197w0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4197w0 c4197w0 = new C4197w0(this.f15726s, interfaceC2717d, this.f15727t, this.f15728u);
        c4197w0.f15725r = obj;
        return c4197w0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0053, code lost:
    
        if (r5 == r1) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0099  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        Object m13329C;
        Object mo13253A;
        List list;
        Set set;
        Integer num;
        boolean isEmpty;
        C3531v c3531v;
        C4148g c4148g;
        List m7267f;
        double d8;
        List list2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15724q;
        C4077H0 c4077h0 = this.f15727t;
        int i9 = this.f15726s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f15725r;
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C4194v0(c4077h0, i9, null), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C4191u0(i9, null, c4077h0, this.f15728u), 3);
            this.f15725r = m13224e;
            this.f15724q = 1;
            m13329C = m13224e2.m13329C(this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.f15725r;
                AbstractC4759u.m7881Y(obj);
                mo13253A = obj;
                set = (Set) mo13253A;
                C12201f c12201f = C12201f.f51503a;
                num = (Integer) ((Map) C12201f.f51505c.getValue()).get(Integer.valueOf(i9));
                isEmpty = list.isEmpty();
                C0900B c0900b = C0900B.f3255a;
                if (isEmpty || !set.isEmpty() || num != null) {
                    Object value = c4077h0.f14939e.getValue();
                    c3531v = !(value instanceof C3531v) ? (C3531v) value : null;
                    if (c3531v != null && (c4148g = (C4148g) c3531v.f12820a) != null && c4148g.f15387h == i9 && !AbstractC4092M0.m7266e(c4148g.m7335d())) {
                        m7267f = AbstractC4092M0.m7267f(i9, c4148g.f15381b, list);
                        AbstractC5444k.m9028h(set, "fillerEpisodes");
                        double d9 = 1.0d;
                        if (!m7267f.isEmpty() || set.isEmpty()) {
                            d8 = 1.0d;
                        } else {
                            List<EpisodeItem> list3 = m7267f;
                            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                            for (EpisodeItem episodeItem : list3) {
                                double d10 = d9;
                                if (episodeItem.getNumber() % d9 == 0.0d && set.contains(Integer.valueOf((int) episodeItem.getNumber())) && !episodeItem.getFiller()) {
                                    episodeItem = EpisodeItem.copy$default(episodeItem, null, 0.0d, null, null, true, null, null, null, null, false, null, 2031, null);
                                }
                                arrayList.add(episodeItem);
                                d9 = d10;
                            }
                            d8 = d9;
                            m7267f = arrayList;
                        }
                        if (num != null || m7267f.isEmpty()) {
                            list2 = m7267f;
                        } else {
                            List<EpisodeItem> list4 = m7267f;
                            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                            for (EpisodeItem episodeItem2 : list4) {
                                if (episodeItem2.getNumber() >= d8 && episodeItem2.getNumber() <= num.intValue() && !episodeItem2.getDubbed()) {
                                    episodeItem2 = EpisodeItem.copy$default(episodeItem2, null, 0.0d, null, null, false, null, null, null, null, true, null, 1535, null);
                                }
                                arrayList2.add(episodeItem2);
                            }
                            list2 = arrayList2;
                        }
                        C3531v c3531v2 = new C3531v(C4148g.m7332a(c4148g, null, list2, null, null, 0, false, null, null, 2045));
                        C9528m0 c9528m0 = c4077h0.f14939e;
                        c9528m0.getClass();
                        c9528m0.m15773k(null, c3531v2);
                    }
                }
                return c0900b;
            }
            m13224e = (InterfaceC7641I) this.f15725r;
            AbstractC4759u.m7881Y(obj);
            m13329C = obj;
        }
        List list5 = (List) m13329C;
        this.f15725r = list5;
        this.f15724q = 2;
        mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            list = list5;
            set = (Set) mo13253A;
            C12201f c12201f2 = C12201f.f51503a;
            num = (Integer) ((Map) C12201f.f51505c.getValue()).get(Integer.valueOf(i9));
            isEmpty = list.isEmpty();
            C0900B c0900b2 = C0900B.f3255a;
            if (isEmpty) {
            }
            Object value2 = c4077h0.f14939e.getValue();
            if (!(value2 instanceof C3531v)) {
            }
            if (c3531v != null) {
                m7267f = AbstractC4092M0.m7267f(i9, c4148g.f15381b, list);
                AbstractC5444k.m9028h(set, "fillerEpisodes");
                double d92 = 1.0d;
                if (m7267f.isEmpty()) {
                }
                d8 = 1.0d;
                if (num != null) {
                }
                list2 = m7267f;
                C3531v c3531v22 = new C3531v(C4148g.m7332a(c4148g, null, list2, null, null, 0, false, null, null, 2045));
                C9528m0 c9528m02 = c4077h0.f14939e;
                c9528m02.getClass();
                c9528m02.m15773k(null, c3531v22);
            }
            return c0900b2;
        }
        return enumC2975a;
    }
}
