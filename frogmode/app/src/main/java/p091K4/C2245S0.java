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

/* renamed from: K4.S0 */
/* loaded from: classes3.dex */
public final class C2245S0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8143q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8144r;

    /* renamed from: s */
    public final /* synthetic */ int f8145s;

    /* renamed from: t */
    public final /* synthetic */ int f8146t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2245S0(C2379c1 c2379c1, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8144r = c2379c1;
        this.f8145s = i8;
        this.f8146t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2245S0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2245S0(this.f8144r, this.f8145s, this.f8146t, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8143q;
        C2379c1 c2379c1 = this.f8144r;
        int i9 = this.f8145s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(this.f8146t));
            AbstractC10108l.m16138q0(c11837a, "progress", new Integer(i9));
            C11869z m19033a = c11837a.m19033a();
            this.f8143q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("mutation ($mediaId: Int, $progress: Int) {\n  SaveMediaListEntry(mediaId: $mediaId, progress: $progress) {\n    id progress\n  }\n}", m19033a, true, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC11857n abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) obj)).get("data");
        Object m19051h = (abstractC11857n3 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("SaveMediaListEntry")) == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n).get("progress")) == null) ? 0 : AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n2));
        if (m19051h != 0 && m19051h.intValue() == i9) {
            return C0900B.f3255a;
        }
        if (m19051h == 0) {
            m19051h = "missing";
        }
        throw new IllegalStateException(("AniList confirmed " + m19051h + " watched episodes after requesting " + i9).toString());
    }
}
