package p269f1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: f1.c */
/* loaded from: classes3.dex */
public final class C7076c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28443q;

    /* renamed from: r */
    public final /* synthetic */ boolean f28444r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC7080g f28445s;

    /* renamed from: t */
    public final /* synthetic */ long f28446t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7076c(boolean z8, AbstractC7080g abstractC7080g, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28444r = z8;
        this.f28445s = abstractC7080g;
        this.f28446t = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7076c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7076c(this.f28444r, this.f28445s, this.f28446t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r11.f28464m.m16a(0, r10.f28446t, r10) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if (r11.f28464m.m16a(r10.f28446t, 0, r10) == r0) goto L17;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28443q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            AbstractC7080g abstractC7080g = this.f28445s;
            if (this.f28444r) {
                this.f28443q = 2;
            } else {
                this.f28443q = 1;
            }
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
