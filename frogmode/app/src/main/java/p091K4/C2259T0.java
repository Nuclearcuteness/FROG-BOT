package p091K4;

import java.util.Map;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0917p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.T0 */
/* loaded from: classes3.dex */
public final class C2259T0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2375bb f8198q;

    /* renamed from: r */
    public int f8199r;

    /* renamed from: s */
    public final /* synthetic */ C2379c1 f8200s;

    /* renamed from: t */
    public final /* synthetic */ int f8201t;

    /* renamed from: u */
    public final /* synthetic */ Integer f8202u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259T0(C2379c1 c2379c1, int i8, Integer num, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8200s = c2379c1;
        this.f8201t = i8;
        this.f8202u = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2259T0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2259T0(this.f8200s, this.f8201t, this.f8202u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0034, code lost:
    
        if (r2 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ee  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m4509d;
        Object obj2;
        Object m4516k;
        C2375bb c2375bb;
        Integer num;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8199r;
        C2379c1 c2379c1 = this.f8200s;
        int i9 = this.f8201t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f8199r = 1;
            m4509d = C2379c1.m4509d(c2379c1, i9, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2375bb = this.f8198q;
                AbstractC4759u.m7881Y(obj);
                m4516k = obj;
                obj2 = null;
                String str = (String) m4516k;
                num = c2375bb.f8559b;
                if (num != null) {
                    return obj2;
                }
                C2379c1.m4507b(c2379c1, str, num.intValue());
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
            m4509d = obj;
        }
        C2443g9 c2443g9 = (C2443g9) m4509d;
        C2375bb m4386d = AbstractC2217Q.m4386d(c2443g9 != null ? c2443g9.f8851b : null, c2443g9 != null ? c2443g9.f8853d : 0, "COMPLETED");
        boolean z8 = m4386d.f8558a;
        Integer num2 = m4386d.f8559b;
        if (!z8 && num2 == null) {
            c2443g9 = null;
        }
        C0917p m4387e = AbstractC2217Q.m4387e(c2443g9, num2);
        String str2 = (String) m4387e.f3278m;
        String str3 = (String) m4387e.f3279n;
        Map map = (Map) m4387e.f3280o;
        Integer num3 = this.f8202u;
        obj2 = null;
        StringBuilder m519t = AbstractC0203L.m519t("\n            mutation ($mediaId: Int, $status: MediaListStatus", num3 != null ? ", $progress: Int" : "", str2, ") {\n              SaveMediaListEntry(mediaId: $mediaId, status: $status, hiddenFromStatusLists: false", num3 != null ? ", progress: $progress" : "");
        m519t.append(str3);
        m519t.append(") {\n                id status progress repeat\n              }\n            }\n        ");
        String m12378t0 = AbstractC7050q.m12378t0(m519t.toString());
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i9));
        AbstractC10108l.m16139r0(c11837a, "status", "COMPLETED");
        if (num3 != null) {
            AbstractC10108l.m16138q0(c11837a, "progress", new Integer(num3.intValue()));
        }
        for (Map.Entry entry : map.entrySet()) {
            c11837a.m19034b((String) entry.getKey(), (AbstractC11857n) entry.getValue());
        }
        C11869z m19033a = c11837a.m19033a();
        this.f8198q = m4386d;
        this.f8199r = 2;
        Set set = C2379c1.f8572o;
        m4516k = c2379c1.m4516k(m12378t0, m19033a, true, this);
        if (m4516k != enumC2975a) {
            c2375bb = m4386d;
            String str4 = (String) m4516k;
            num = c2375bb.f8559b;
            if (num != null) {
            }
        }
        return enumC2975a;
    }
}
