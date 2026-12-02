package p264e5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p437y4.C12221l1;

/* renamed from: e5.C0 */
/* loaded from: classes3.dex */
public final class C6949C0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27836q;

    /* renamed from: r */
    public /* synthetic */ Object f27837r;

    /* renamed from: s */
    public final /* synthetic */ int f27838s;

    /* renamed from: t */
    public final /* synthetic */ C6961I0 f27839t;

    /* renamed from: u */
    public final /* synthetic */ DiscoverFilters f27840u;

    /* renamed from: v */
    public final /* synthetic */ int f27841v;

    /* renamed from: w */
    public final /* synthetic */ DiscoverFilters f27842w;

    /* renamed from: x */
    public final /* synthetic */ List f27843x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6949C0(int i8, C6961I0 c6961i0, DiscoverFilters discoverFilters, int i9, DiscoverFilters discoverFilters2, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27838s = i8;
        this.f27839t = c6961i0;
        this.f27840u = discoverFilters;
        this.f27841v = i9;
        this.f27842w = discoverFilters2;
        this.f27843x = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6949C0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6949C0 c6949c0 = new C6949C0(this.f27838s, this.f27839t, this.f27840u, this.f27841v, this.f27842w, this.f27843x, interfaceC2717d);
        c6949c0.f27837r = obj;
        return c6949c0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0046, code lost:
    
        if (r12 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c8  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        boolean z8;
        int i8;
        Throwable m1988a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f27836q;
        int i10 = 0;
        C6961I0 c6961i0 = this.f27839t;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            boolean z9 = c6961i0.f27922b;
            DiscoverFilters discoverFilters = this.f27840u;
            int i11 = this.f27841v;
            if (z9) {
                this.f27836q = 1;
                obj = c6961i0.m12261l(discoverFilters, i11, this);
                if (obj == enumC2975a) {
                }
                m7903z = (MediaPage) obj;
                z8 = m7903z instanceof C0913l;
                i8 = this.f27838s;
                if (!z8) {
                }
                m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                }
                if (i8 == c6961i0.f27921M) {
                }
                return C0900B.f3255a;
            }
            C12221l1 c12221l1 = c6961i0.f27923c;
            this.f27836q = 2;
            Set set = C12221l1.f51585q;
            obj = c12221l1.m19440n(discoverFilters, i11, false, this);
            return enumC2975a;
        }
        if (i9 == 1) {
            AbstractC4759u.m7881Y(obj);
            m7903z = (MediaPage) obj;
            z8 = m7903z instanceof C0913l;
            i8 = this.f27838s;
            if (!z8) {
            }
            m1988a = C0914m.m1988a(m7903z);
            if (m1988a == null) {
            }
            if (i8 == c6961i0.f27921M) {
            }
            return C0900B.f3255a;
        }
        if (i9 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        m7903z = (MediaPage) obj;
        z8 = m7903z instanceof C0913l;
        i8 = this.f27838s;
        if (!z8) {
            MediaPage mediaPage = (MediaPage) m7903z;
            if (i8 == c6961i0.f27921M) {
                if (AbstractC5444k.m9023c(this.f27842w, c6961i0.m12260k())) {
                    c6961i0.f27919K = mediaPage.getPage();
                    c6961i0.f27920L = mediaPage.getHasNextPage();
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(this.f27843x, mediaPage.getItems());
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    int size = m2317c1.size();
                    while (i10 < size) {
                        Object obj2 = m2317c1.get(i10);
                        i10++;
                        if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                            arrayList.add(obj2);
                        }
                    }
                    C3531v c3531v = new C3531v(arrayList);
                    C9528m0 c9528m0 = c6961i0.f27934n;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3531v);
                }
            }
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (i8 == c6961i0.f27921M) {
            Boolean bool = Boolean.FALSE;
            C9528m0 c9528m02 = c6961i0.f27940t;
            c9528m02.getClass();
            c9528m02.m15773k(null, bool);
        }
        return C0900B.f3255a;
    }
}
