package p273f5;

import java.io.File;
import p005A4.C0154b;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: f5.e1 */
/* loaded from: classes3.dex */
public final class C7256e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ File f29501q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7256e1(File file, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29501q = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7256e1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7256e1(this.f29501q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C11862s c11862s = C0154b.f562a;
        return C0154b.m370a(AbstractC4000l.m7148y0(this.f29501q));
    }
}
