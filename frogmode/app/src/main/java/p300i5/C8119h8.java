package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1130L;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p437y4.C12130F;
import p437y4.C12133G;
import p437y4.C12221l1;

/* renamed from: i5.h8 */
/* loaded from: classes3.dex */
public final class C8119h8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34469q;

    /* renamed from: r */
    public /* synthetic */ Object f34470r;

    /* renamed from: s */
    public final /* synthetic */ C7994U7 f34471s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f34472t;

    /* renamed from: u */
    public final /* synthetic */ double f34473u;

    /* renamed from: v */
    public final /* synthetic */ Set f34474v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8119h8(C7994U7 c7994u7, C7893J8 c7893j8, double d8, Set set, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34471s = c7994u7;
        this.f34472t = c7893j8;
        this.f34473u = d8;
        this.f34474v = set;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8119h8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8119h8 c8119h8 = new C8119h8(this.f34471s, this.f34472t, this.f34473u, this.f34474v, interfaceC2717d);
        c8119h8.f34470r = obj;
        return c8119h8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7893J8 c7893j8;
        C7994U7 c7994u7;
        Object m7903z;
        Throwable m1988a;
        C7994U7 c7994u72;
        C12130F c12130f;
        C12133G c12133g;
        C12130F c12130f2;
        Object m19390P;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34469q;
        C7893J8 c7893j82 = this.f34472t;
        C7994U7 c7994u73 = this.f34471s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                double d8 = this.f34473u;
                Set set = this.f34474v;
                C12221l1 c12221l1 = c7893j82.f32585b;
                int i9 = c7893j82.f32595g;
                String str = c7994u73.f33519a;
                Category category = c7994u73.f33520b;
                SourceVariant sourceVariant = c7994u73.f33523e;
                EpisodesResult episodesResult = c7893j82.f32610n0;
                LinkedHashSet m2240S = AbstractC1130L.m2240S(set, str);
                this.f34469q = 1;
                c7893j8 = c7893j82;
                ?? r12 = i9;
                c7994u7 = c7994u73;
                try {
                    m19390P = C12221l1.m19390P(c12221l1, r12, d8, str, category, sourceVariant, episodesResult, m2240S, null, 1, false, null, this, 7296);
                    c7893j82 = r12;
                    if (m19390P == enumC2975a) {
                        return enumC2975a;
                    }
                } catch (Throwable th) {
                    th = th;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    c12130f = null;
                    if (m7903z instanceof C0913l) {
                    }
                    c12133g = (C12133G) m7903z;
                    if (c12133g != null) {
                        if (AbstractC5444k.m9023c(c12130f2.f51170b, c7994u72.f33519a)) {
                        }
                    }
                    if (c12130f != null) {
                    }
                    return new C0911j(c7994u72, Boolean.valueOf(c12130f == null));
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m19390P = obj;
                c7893j8 = c7893j82;
                c7994u7 = c7994u73;
                c7893j82 = c7893j82;
            }
            m7903z = (C12133G) m19390P;
        } catch (Throwable th2) {
            th = th2;
            c7893j8 = c7893j82;
            c7994u7 = c7994u73;
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            c7994u72 = c7994u7;
        } else {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            AbstractC7635F.m13232m(interfaceC2723j);
            C3057n0 c3057n0 = C3057n0.f11008a;
            c7994u72 = c7994u7;
            String str2 = c7994u72.f33519a;
            String api = c7994u72.f33520b.getApi();
            String route = c7994u72.f33523e.getRoute();
            c7893j8.getClass();
            c3057n0.m5419t(AbstractC0203L.m515p(AbstractC0203L.m519t("Watch source validation failed provider=", str2, " category=", api, " variant="), route, " episode=", C7893J8.m13486N(this.f34473u)), m1988a);
        }
        c12130f = null;
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        c12133g = (C12133G) m7903z;
        if (c12133g != null && (c12130f2 = c12133g.f51187a) != null) {
            if (AbstractC5444k.m9023c(c12130f2.f51170b, c7994u72.f33519a)) {
                c12130f = c12130f2;
            }
        }
        if (c12130f != null) {
            c7893j8.m13519V(c7994u72.f33523e, c12130f.f51169a, c7994u72.f33519a);
        }
        return new C0911j(c7994u72, Boolean.valueOf(c12130f == null));
    }
}
