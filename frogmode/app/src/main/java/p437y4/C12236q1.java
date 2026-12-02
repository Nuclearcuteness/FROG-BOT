package p437y4;

import android.os.SystemClock;
import com.anilili.data.model.SourcesResult;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.InterfaceC8951i;

/* renamed from: y4.q1 */
/* loaded from: classes3.dex */
public final class C12236q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public long f51687q;

    /* renamed from: r */
    public C12117A1 f51688r;

    /* renamed from: s */
    public int f51689s;

    /* renamed from: t */
    public final /* synthetic */ C12117A1 f51690t;

    /* renamed from: u */
    public final /* synthetic */ long f51691u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC8951i f51692v;

    /* renamed from: w */
    public final /* synthetic */ C12134G0 f51693w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12236q1(C12117A1 c12117a1, long j8, InterfaceC8951i interfaceC8951i, C12134G0 c12134g0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51690t = c12117a1;
        this.f51691u = j8;
        this.f51692v = interfaceC8951i;
        this.f51693w = c12134g0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12236q1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12236q1(this.f51690t, this.f51691u, this.f51692v, this.f51693w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x008e, code lost:
    
        if (r19.f51692v.mo14928a(r19, r13) == r2) goto L26;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        C12242s1 c12242s1;
        Object m13218J;
        C12117A1 c12117a1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51689s;
        C12117A1 c12117a12 = this.f51690t;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            long j9 = j8;
            AbstractC5444k.m9025e(interfaceC2723j);
            AbstractC7635F.m13232m(interfaceC2723j);
            j8 = j9;
            c12242s1 = new C12242s1(c12117a12, null, e8, 0L);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            j8 = SystemClock.elapsedRealtime();
            long j10 = this.f51691u;
            C12233p1 c12233p1 = new C12233p1(this.f51693w, c12117a12, null);
            this.f51688r = c12117a12;
            this.f51687q = j8;
            this.f51689s = 1;
            m13218J = AbstractC7635F.m13218J(j10, c12233p1, this);
            if (m13218J == enumC2975a) {
                return enumC2975a;
            }
            c12117a1 = c12117a12;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            j8 = this.f51687q;
            C12117A1 c12117a13 = this.f51688r;
            AbstractC4759u.m7881Y(obj);
            c12117a1 = c12117a13;
            m13218J = obj;
        }
        c12242s1 = new C12242s1(c12117a1, (SourcesResult) m13218J, null, 0L);
        AbstractC5444k.m9025e(interfaceC2723j);
        AbstractC7635F.m13232m(interfaceC2723j);
        long elapsedRealtime = SystemClock.elapsedRealtime() - j8;
        C12242s1 c12242s12 = new C12242s1(c12242s1.f51724a, c12242s1.f51725b, c12242s1.f51726c, elapsedRealtime);
        this.f51688r = null;
        this.f51689s = 2;
    }
}
