package p091K4;

import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p247c4.C6507p;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: K4.L8 */
/* loaded from: classes3.dex */
public final class C2156L8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11862s f7829q;

    /* renamed from: r */
    public KSerializer f7830r;

    /* renamed from: s */
    public int f7831s;

    /* renamed from: t */
    public final /* synthetic */ C6507p f7832t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2156L8(C6507p c6507p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7832t = c6507p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2156L8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2156L8(this.f7832t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        KSerializer kSerializer;
        C11862s c11862s;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7831s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6507p c6507p = this.f7832t;
            KSerializer serializer = C2429f9.Companion.serializer();
            String m8448s = AbstractC5147m.m8448s(new StringBuilder(), (String) c6507p.f26252d, "/users/@me?fields=anime_statistics");
            C11862s c11862s2 = (C11862s) c6507p.f26250b;
            this.f7829q = c11862s2;
            this.f7830r = serializer;
            this.f7831s = 1;
            obj = C6507p.m11368a(c6507p, m8448s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            kSerializer = serializer;
            c11862s = c11862s2;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kSerializer = this.f7830r;
            c11862s = this.f7829q;
            AbstractC4759u.m7881Y(obj);
        }
        return c11862s.m19038b((String) obj, kSerializer);
    }
}
