package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5274J;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.C9056G7;

/* renamed from: l5.S3 */
/* loaded from: classes3.dex */
public final class C9753S3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f41251q;

    /* renamed from: r */
    public final /* synthetic */ C9056G7 f41252r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9753S3(Context context, C9056G7 c9056g7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41251q = context;
        this.f41252r = c9056g7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9753S3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9753S3(this.f41251q, this.f41252r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        for (Object obj2 : new C5274J(this.f41251q).m8791c()) {
            C5399s2 c5399s2 = (C5399s2) obj2;
            int i8 = c5399s2.f21973a.f21844a;
            C9056G7 c9056g7 = this.f41252r;
            if (i8 == c9056g7.f37908a && AbstractC5444k.m9023c(c5399s2.f21975c.f22018b, c9056g7.f37909b) && ((str = c9056g7.f37910c) == null || AbstractC5444k.m9023c(c5399s2.f21974b.f21756b, str))) {
                return obj2;
            }
        }
        return null;
    }
}
