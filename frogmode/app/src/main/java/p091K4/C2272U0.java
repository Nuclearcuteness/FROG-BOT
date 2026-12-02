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

/* renamed from: K4.U0 */
/* loaded from: classes3.dex */
public final class C2272U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2457h9 f8231q;

    /* renamed from: r */
    public int f8232r;

    /* renamed from: s */
    public final /* synthetic */ C2379c1 f8233s;

    /* renamed from: t */
    public final /* synthetic */ int f8234t;

    /* renamed from: u */
    public final /* synthetic */ int f8235u;

    /* renamed from: v */
    public final /* synthetic */ Integer f8236v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2272U0(C2379c1 c2379c1, int i8, int i9, Integer num, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8233s = c2379c1;
        this.f8234t = i8;
        this.f8235u = i9;
        this.f8236v = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2272U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2272U0(this.f8233s, this.f8234t, this.f8235u, this.f8236v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x002c, code lost:
    
        if (r14 == r0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00d8  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2457h9 c2457h9;
        Integer num;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8232r;
        C2379c1 c2379c1 = this.f8233s;
        int i9 = this.f8234t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f8232r = 1;
            obj = C2379c1.m4509d(c2379c1, i9, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2457h9 = this.f8231q;
                AbstractC4759u.m7881Y(obj);
                String str = (String) obj;
                num = c2457h9.f8901c;
                if (num != null) {
                    C2379c1.m4507b(c2379c1, str, num.intValue());
                }
                return c2457h9;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2443g9 c2443g9 = (C2443g9) obj;
        C2457h9 m4385c = AbstractC2217Q.m4385c(c2443g9, this.f8235u, this.f8236v);
        if (m4385c == null) {
            return null;
        }
        Integer num2 = m4385c.f8901c;
        if (num2 == null) {
            c2443g9 = null;
        }
        C0917p m4387e = AbstractC2217Q.m4387e(c2443g9, num2);
        String str2 = (String) m4387e.f3278m;
        String str3 = (String) m4387e.f3279n;
        Map map = (Map) m4387e.f3280o;
        String str4 = m4385c.f8900b;
        StringBuilder m519t = AbstractC0203L.m519t("\n            mutation ($mediaId: Int, $progress: Int", str4 != null ? ", $status: MediaListStatus" : "", str2, ") {\n              SaveMediaListEntry(mediaId: $mediaId, progress: $progress", str4 != null ? ", status: $status, hiddenFromStatusLists: false" : "");
        m519t.append(str3);
        m519t.append(") {\n                id progress status repeat\n              }\n            }\n        ");
        String m12378t0 = AbstractC7050q.m12378t0(m519t.toString());
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i9));
        AbstractC10108l.m16138q0(c11837a, "progress", new Integer(m4385c.f8899a));
        if (str4 != null) {
            AbstractC10108l.m16139r0(c11837a, "status", str4);
        }
        for (Map.Entry entry : map.entrySet()) {
            c11837a.m19034b((String) entry.getKey(), (AbstractC11857n) entry.getValue());
        }
        C11869z m19033a = c11837a.m19033a();
        this.f8231q = m4385c;
        this.f8232r = 2;
        Set set = C2379c1.f8572o;
        obj = c2379c1.m4516k(m12378t0, m19033a, true, this);
        if (obj != enumC2975a) {
            c2457h9 = m4385c;
            String str5 = (String) obj;
            num = c2457h9.f8901c;
            if (num != null) {
            }
            return c2457h9;
        }
        return enumC2975a;
    }
}
