package p437y4;

import com.anilili.data.model.Category;
import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p320k5.AbstractC9300h2;
import p320k5.EnumC9266d8;

/* renamed from: y4.G0 */
/* loaded from: classes3.dex */
public final class C12134G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51189q;

    /* renamed from: r */
    public /* synthetic */ Object f51190r;

    /* renamed from: s */
    public final /* synthetic */ C12221l1 f51191s;

    /* renamed from: t */
    public final /* synthetic */ int f51192t;

    /* renamed from: u */
    public final /* synthetic */ double f51193u;

    /* renamed from: v */
    public final /* synthetic */ String f51194v;

    /* renamed from: w */
    public final /* synthetic */ boolean f51195w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12134G0(C12221l1 c12221l1, int i8, double d8, String str, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51191s = c12221l1;
        this.f51192t = i8;
        this.f51193u = d8;
        this.f51194v = str;
        this.f51195w = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12134G0) mo4m((InterfaceC2717d) obj2, (C12117A1) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12134G0 c12134g0 = new C12134G0(this.f51191s, this.f51192t, this.f51193u, this.f51194v, this.f51195w, interfaceC2717d);
        c12134g0.f51190r = obj;
        return c12134g0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00bc  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12117A1 c12117a1;
        SourcesResult sourcesResult;
        Object m19422a0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51189q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c12117a1 = (C12117A1) this.f51190r;
            String str = c12117a1.f51131a;
            Set set = C12221l1.f51585q;
            C12221l1 c12221l1 = this.f51191s;
            c12221l1.getClass();
            SourceVariant sourceVariant = c12117a1.f51133c;
            int i9 = this.f51192t;
            double d8 = this.f51193u;
            C12124D c12124d = (C12124D) c12221l1.f51603p.remove(new C12127E(d8, i9, sourceVariant, str));
            if (c12124d != null) {
                long currentTimeMillis = System.currentTimeMillis() - c12124d.f51156b;
                if (currentTimeMillis <= 300000) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    StringBuilder m8450u = AbstractC5147m.m8450u("Source preheat hit provider=", i9, str, " id=", " episode=");
                    m8450u.append(d8);
                    m8450u.append(" ageMs=");
                    m8450u.append(currentTimeMillis);
                    c3057n0.m5415e(m8450u.toString());
                    sourcesResult = c12124d.f51155a;
                    if (sourcesResult == null) {
                        String str2 = c12117a1.f51131a;
                        boolean equals = str2.equals(this.f51194v);
                        this.f51190r = c12117a1;
                        this.f51189q = 1;
                        m19422a0 = this.f51191s.m19422a0(c12117a1.f51132b, str2, c12117a1.f51133c, this.f51192t, equals, this);
                        if (m19422a0 == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    SourcesResult sourcesResult2 = sourcesResult;
                    if (!this.f51195w) {
                        return sourcesResult2;
                    }
                    List<StreamItem> streams = sourcesResult2.getStreams();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : streams) {
                        if (!PipeModelsKt.playsInWebView((StreamItem) obj2, c12117a1.f51131a)) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.isEmpty() && !sourcesResult2.getStreams().isEmpty()) {
                        AbstractC9300h2.m15450a("anime", c12117a1.f51131a, EnumC9266d8.f39062w);
                    }
                    ArrayList m6018a = c12117a1.f51133c.getCategory() == Category.DUB ? AbstractC3369d0.m6018a(arrayList) : arrayList;
                    if (!arrayList.isEmpty() && m6018a.isEmpty()) {
                        AbstractC9300h2.m15450a("anime", c12117a1.f51131a, EnumC9266d8.f39052m);
                    }
                    return SourcesResult.copy$default(sourcesResult2, m6018a, null, null, null, 0L, 30, null);
                }
                C3057n0.f11008a.m5415e("Source preheat expired provider=" + str + " episode=" + d8 + " ageMs=" + currentTimeMillis);
            }
            sourcesResult = null;
            if (sourcesResult == null) {
            }
            SourcesResult sourcesResult22 = sourcesResult;
            if (!this.f51195w) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C12117A1 c12117a12 = (C12117A1) this.f51190r;
            AbstractC4759u.m7881Y(obj);
            c12117a1 = c12117a12;
            m19422a0 = obj;
        }
        sourcesResult = (SourcesResult) m19422a0;
        SourcesResult sourcesResult222 = sourcesResult;
        if (!this.f51195w) {
        }
    }
}
