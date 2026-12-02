package p091K4;

import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p247c4.C6507p;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: K4.F8 */
/* loaded from: classes3.dex */
public final class C2072F8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11862s f7524q;

    /* renamed from: r */
    public KSerializer f7525r;

    /* renamed from: s */
    public int f7526s;

    /* renamed from: t */
    public final /* synthetic */ C6507p f7527t;

    /* renamed from: u */
    public final /* synthetic */ int f7528u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2072F8(C6507p c6507p, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7527t = c6507p;
        this.f7528u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2072F8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2072F8(this.f7527t, this.f7528u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11862s c11862s;
        KSerializer kSerializer;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7526s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6507p c6507p = this.f7527t;
            c11862s = (C11862s) c6507p.f26250b;
            KSerializer serializer = C2044D8.Companion.serializer();
            StringBuilder sb = new StringBuilder();
            sb.append((String) c6507p.f26252d);
            sb.append("/anime/");
            String m514o = AbstractC0203L.m514o(sb, this.f7528u, "?fields=my_list_status{status,score,num_episodes_watched,is_rewatching,num_times_rewatched,updated_at,tags},num_episodes");
            this.f7524q = c11862s;
            this.f7525r = serializer;
            this.f7526s = 1;
            obj = C6507p.m11368a(c6507p, m514o, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            kSerializer = serializer;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kSerializer = this.f7525r;
            c11862s = this.f7524q;
            AbstractC4759u.m7881Y(obj);
        }
        C2044D8 c2044d8 = (C2044D8) c11862s.m19038b((String) obj, kSerializer);
        C2293V8 c2293v8 = c2044d8.f7411b;
        Integer num = null;
        if (c2293v8 == null || c2293v8.f8299a == null) {
            c2293v8 = null;
        }
        Integer num2 = c2044d8.f7410a;
        if (num2 != null && num2.intValue() > 0) {
            num = num2;
        }
        return new C2002A8(c2293v8, num);
    }
}
