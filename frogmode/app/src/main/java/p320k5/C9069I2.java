package p320k5;

import android.net.Uri;
import java.io.File;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p361p2.AbstractC10575p;

/* renamed from: k5.I2 */
/* loaded from: classes3.dex */
public final class C9069I2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f37976q;

    /* renamed from: r */
    public final /* synthetic */ Uri f37977r;

    /* renamed from: s */
    public final /* synthetic */ File f37978s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC10575p f37979t;

    /* renamed from: u */
    public final /* synthetic */ long f37980u;

    /* renamed from: v */
    public final /* synthetic */ C9127O6 f37981v;

    /* renamed from: w */
    public final /* synthetic */ C9162S6 f37982w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9069I2(Uri uri, File file, AbstractC10575p abstractC10575p, long j8, C9127O6 c9127o6, C9162S6 c9162s6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37977r = uri;
        this.f37978s = file;
        this.f37979t = abstractC10575p;
        this.f37980u = j8;
        this.f37981v = c9127o6;
        this.f37982w = c9162s6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9069I2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9069I2(this.f37977r, this.f37978s, this.f37979t, this.f37980u, this.f37981v, this.f37982w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f37976q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        String uri = this.f37977r.toString();
        AbstractC5444k.m9027g(uri, "toString(...)");
        this.f37976q = 1;
        Object m15228s = C9105M2.m15228s(this.f37978s, this.f37979t, this.f37980u, this.f37981v, this.f37982w, uri, "sound", false, this);
        return m15228s == enumC2975a ? enumC2975a : m15228s;
    }
}
