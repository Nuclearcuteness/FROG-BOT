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
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.Y0 */
/* loaded from: classes3.dex */
public final class C2324Y0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C2375bb f8393q;

    /* renamed from: r */
    public int f8394r;

    /* renamed from: s */
    public final /* synthetic */ String f8395s;

    /* renamed from: t */
    public final /* synthetic */ C2379c1 f8396t;

    /* renamed from: u */
    public final /* synthetic */ int f8397u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324Y0(String str, C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8395s = str;
        this.f8396t = c2379c1;
        this.f8397u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2324Y0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2324Y0(this.f8395s, this.f8396t, this.f8397u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0051, code lost:
    
        if (r2 == r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x010f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6 A[LOOP:0: B:34:0x00d0->B:36:0x00d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0105  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m4509d;
        C2443g9 c2443g9;
        boolean z8;
        Object obj2;
        Object m4516k;
        C2375bb c2375bb;
        Integer num;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8394r;
        C2379c1 c2379c1 = this.f8396t;
        int i9 = this.f8397u;
        String str = this.f8395s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!C2379c1.f8572o.contains(str)) {
                throw new IllegalArgumentException(AbstractC5147m.m8427F("Unsupported AniList status: ", str).toString());
            }
            if (!AbstractC5444k.m9023c(str, "REPEATING") && !AbstractC5444k.m9023c(str, "COMPLETED")) {
                c2443g9 = null;
                C2375bb m4386d = AbstractC2217Q.m4386d(c2443g9 == null ? c2443g9.f8851b : null, c2443g9 == null ? c2443g9.f8853d : 0, str);
                Integer num2 = m4386d.f8559b;
                z8 = m4386d.f8558a;
                if (!z8 && num2 == null) {
                    c2443g9 = null;
                }
                C0917p m4387e = AbstractC2217Q.m4387e(c2443g9, num2);
                String str2 = (String) m4387e.f3278m;
                String str3 = (String) m4387e.f3279n;
                Map map = (Map) m4387e.f3280o;
                obj2 = null;
                StringBuilder m519t = AbstractC0203L.m519t("\n            mutation ($mediaId: Int, $status: MediaListStatus", !z8 ? ", $progress: Int" : "", str2, ") {\n              SaveMediaListEntry(mediaId: $mediaId, status: $status, hiddenFromStatusLists: false", z8 ? ", progress: $progress" : "");
                m519t.append(str3);
                m519t.append(") {\n                id status progress repeat\n              }\n            }\n        ");
                String m12378t0 = AbstractC7050q.m12378t0(m519t.toString());
                C11837A c11837a = new C11837A();
                AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(i9));
                AbstractC10108l.m16139r0(c11837a, "status", str);
                if (z8) {
                    AbstractC10108l.m16138q0(c11837a, "progress", new Integer(0));
                }
                for (Map.Entry entry : map.entrySet()) {
                    c11837a.m19034b((String) entry.getKey(), (AbstractC11857n) entry.getValue());
                }
                C11869z m19033a = c11837a.m19033a();
                this.f8393q = m4386d;
                this.f8394r = 2;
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
            this.f8394r = 1;
            m4509d = C2379c1.m4509d(c2379c1, i9, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2375bb = this.f8393q;
                AbstractC4759u.m7881Y(obj);
                m4516k = obj;
                obj2 = null;
                String str42 = (String) m4516k;
                num = c2375bb.f8559b;
                if (num != null) {
                    return obj2;
                }
                C2379c1.m4507b(c2379c1, str42, num.intValue());
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
            m4509d = obj;
        }
        c2443g9 = (C2443g9) m4509d;
        C2375bb m4386d2 = AbstractC2217Q.m4386d(c2443g9 == null ? c2443g9.f8851b : null, c2443g9 == null ? c2443g9.f8853d : 0, str);
        Integer num22 = m4386d2.f8559b;
        z8 = m4386d2.f8558a;
        if (!z8) {
            c2443g9 = null;
        }
        C0917p m4387e2 = AbstractC2217Q.m4387e(c2443g9, num22);
        String str22 = (String) m4387e2.f3278m;
        String str32 = (String) m4387e2.f3279n;
        Map map2 = (Map) m4387e2.f3280o;
        obj2 = null;
        StringBuilder m519t2 = AbstractC0203L.m519t("\n            mutation ($mediaId: Int, $status: MediaListStatus", !z8 ? ", $progress: Int" : "", str22, ") {\n              SaveMediaListEntry(mediaId: $mediaId, status: $status, hiddenFromStatusLists: false", z8 ? ", progress: $progress" : "");
        m519t2.append(str32);
        m519t2.append(") {\n                id status progress repeat\n              }\n            }\n        ");
        String m12378t02 = AbstractC7050q.m12378t0(m519t2.toString());
        C11837A c11837a2 = new C11837A();
        AbstractC10108l.m16138q0(c11837a2, "mediaId", new Integer(i9));
        AbstractC10108l.m16139r0(c11837a2, "status", str);
        if (z8) {
        }
        while (r2.hasNext()) {
        }
        C11869z m19033a2 = c11837a2.m19033a();
        this.f8393q = m4386d2;
        this.f8394r = 2;
        Set set2 = C2379c1.f8572o;
        m4516k = c2379c1.m4516k(m12378t02, m19033a2, true, this);
        if (m4516k != enumC2975a) {
        }
        return enumC2975a;
    }
}
