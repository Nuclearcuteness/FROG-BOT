package p320k5;

import android.content.Context;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p247c4.C6491A;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p302i7.C8383e;
import p340m7.AbstractC10217o;
import p357o7.C10363e;

/* renamed from: k5.N6 */
/* loaded from: classes3.dex */
public final class C9118N6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38301q;

    /* renamed from: r */
    public final /* synthetic */ Context f38302r;

    /* renamed from: s */
    public final /* synthetic */ C6491A f38303s;

    /* renamed from: t */
    public final /* synthetic */ C4662M f38304t;

    /* renamed from: u */
    public final /* synthetic */ File f38305u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f38306v;

    /* renamed from: w */
    public final /* synthetic */ C9162S6 f38307w;

    /* renamed from: x */
    public final /* synthetic */ C9162S6 f38308x;

    /* renamed from: y */
    public final /* synthetic */ AtomicReference f38309y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9118N6(Context context, C6491A c6491a, C4662M c4662m, File file, InterfaceC5042c interfaceC5042c, C9162S6 c9162s6, C9162S6 c9162s62, AtomicReference atomicReference, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38302r = context;
        this.f38303s = c6491a;
        this.f38304t = c4662m;
        this.f38305u = file;
        this.f38306v = interfaceC5042c;
        this.f38307w = c9162s6;
        this.f38308x = c9162s62;
        this.f38309y = atomicReference;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9118N6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9118N6(this.f38302r, this.f38303s, this.f38304t, this.f38305u, this.f38306v, this.f38307w, this.f38308x, this.f38309y, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38301q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10363e c10363e = AbstractC7655P.f31475a;
            C8383e c8383e = AbstractC10217o.f43607a;
            C9109M6 c9109m6 = new C9109M6(this.f38302r, this.f38303s, this.f38304t, this.f38305u, this.f38306v, this.f38307w, this.f38308x, this.f38309y, null);
            this.f38301q = 1;
            if (AbstractC7635F.m13216H(c8383e, c9109m6, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
