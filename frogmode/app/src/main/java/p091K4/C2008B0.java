package p091K4;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.B0 */
/* loaded from: classes3.dex */
public final class C2008B0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7251q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7252r;

    /* renamed from: s */
    public final /* synthetic */ int f7253s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2008B0(C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7252r = c2379c1;
        this.f7253s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2008B0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2008B0(this.f7252r, this.f7253s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        if (r7 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0029, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        Boolean m19047d;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7251q;
        C2379c1 c2379c1 = this.f7252r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f7251q = 1;
            obj = C2379c1.m4509d(c2379c1, this.f7253s, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                AbstractC11857n abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) obj)).get("data");
                return Boolean.valueOf((abstractC11857n3 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("DeleteMediaListEntry")) == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n).get("deleted")) == null || (m19047d = AbstractC11858o.m19047d(AbstractC11858o.m19054k(abstractC11857n2))) == null) ? false : m19047d.booleanValue());
            }
            AbstractC4759u.m7881Y(obj);
        }
        C2443g9 c2443g9 = (C2443g9) obj;
        if (c2443g9 == null) {
            return Boolean.FALSE;
        }
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16138q0(c11837a, "id", new Integer(c2443g9.f8850a));
        C11869z m19033a = c11837a.m19033a();
        this.f7251q = 2;
        Set set = C2379c1.f8572o;
        obj = c2379c1.m4516k("mutation ($id: Int) {\n  DeleteMediaListEntry(id: $id) { deleted }\n}", m19033a, true, this);
    }
}
