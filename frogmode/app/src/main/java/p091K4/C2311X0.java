package p091K4;

import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7055v;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.X0 */
/* loaded from: classes3.dex */
public final class C2311X0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8363q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8364r;

    /* renamed from: s */
    public final /* synthetic */ int f8365s;

    /* renamed from: t */
    public final /* synthetic */ int f8366t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311X0(C2379c1 c2379c1, int i8, int i9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8364r = c2379c1;
        this.f8365s = i8;
        this.f8366t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2311X0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2311X0(this.f8364r, this.f8365s, this.f8366t, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r7v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v31 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8363q;
        C2379c1 c2379c1 = this.f8364r;
        int i9 = this.f8365s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "mediaId", new Integer(this.f8366t));
            if (i9 < 0 || i9 >= 11) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i9, "A list score is 0 to 10, not ").toString());
            }
            AbstractC10108l.m16138q0(c11837a, "scoreRaw", new Integer(i9 * 10));
            C11869z m19033a = c11837a.m19033a();
            this.f8363q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("mutation ($mediaId: Int, $scoreRaw: Int) {\n  SaveMediaListEntry(mediaId: $mediaId, scoreRaw: $scoreRaw) {\n    id score(format: POINT_10_DECIMAL)\n  }\n}", m19033a, true, this);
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
        Object m12381w0 = (abstractC11857n3 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("SaveMediaListEntry")) == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n).get("score")) == null) ? 0 : AbstractC7055v.m12381w0(AbstractC11858o.m19054k(abstractC11857n2).mo19035a());
        if (m12381w0 != 0 && Math.abs(m12381w0.doubleValue() - i9) < 0.05d) {
            return C0900B.f3255a;
        }
        if (m12381w0 == 0) {
            m12381w0 = "missing";
        }
        throw new IllegalStateException(("AniList confirmed score " + m12381w0 + " after requesting " + i9).toString());
    }
}
