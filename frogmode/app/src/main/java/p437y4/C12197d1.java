package p437y4;

import java.io.IOException;
import java.util.regex.Pattern;
import p041E6.C0900B;
import p091K4.C2435g1;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p449z7.AbstractC12474H;
import p449z7.C12468B;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: y4.d1 */
/* loaded from: classes3.dex */
public final class C12197d1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12221l1 f51482q;

    /* renamed from: r */
    public final /* synthetic */ String f51483r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12197d1(C12221l1 c12221l1, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51482q = c12221l1;
        this.f51483r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12197d1 c12197d1 = (C12197d1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c12197d1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12197d1(this.f51482q, this.f51483r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C2435g1 c2435g1 = this.f51482q.f51592e;
        String str = this.f51483r;
        AbstractC5444k.m9028h(str, "skipId");
        Pattern pattern = C12468B.f52508d;
        C12473G m19748d = C12481b.m19748d("{\"voteType\":\"downvote\"}", AbstractC12474H.m19727g("application/json"));
        C12472F c12472f = new C12472F();
        c12472f.m19719i("https://api.aniskip.com/v2/skip-times/vote/".concat(str));
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19717g("POST", m19748d);
        C12476J m2010f = c2435g1.f8819a.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (m2010f.m19739e()) {
                m2010f.close();
                return C0900B.f3255a;
            }
            throw new IOException("AniSkip HTTP " + m2010f.f52603p);
        } finally {
        }
    }
}
