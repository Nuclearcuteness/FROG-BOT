package p320k5;

import android.content.Context;
import java.io.File;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: k5.z0 */
/* loaded from: classes3.dex */
public final class C9465z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9013C0 f39963q;

    /* renamed from: r */
    public final /* synthetic */ Context f39964r;

    /* renamed from: s */
    public final /* synthetic */ C9384q0 f39965s;

    /* renamed from: t */
    public final /* synthetic */ File f39966t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9465z0(InterfaceC2717d interfaceC2717d, Context context, File file, C9384q0 c9384q0, C9013C0 c9013c0) {
        super(2, interfaceC2717d);
        this.f39963q = c9013c0;
        this.f39964r = context;
        this.f39965s = c9384q0;
        this.f39966t = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9465z0 c9465z0 = (C9465z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9465z0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9384q0 c9384q0 = this.f39965s;
        return new C9465z0(interfaceC2717d, this.f39964r, this.f39966t, c9384q0, this.f39963q);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Context context = this.f39964r;
        AbstractC5444k.m9025e(context);
        this.f39963q.m15116l(context, this.f39965s, this.f39966t);
        return C0900B.f3255a;
    }
}
