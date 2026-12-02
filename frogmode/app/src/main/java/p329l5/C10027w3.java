package p329l5;

import com.anilili.data.model.Media;
import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4148g;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;
import p320k5.C9256c8;

/* renamed from: l5.w3 */
/* loaded from: classes3.dex */
public final class C10027w3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C4148g f42995q;

    /* renamed from: r */
    public final /* synthetic */ boolean f42996r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f42997s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10027w3(C4148g c4148g, boolean z8, C9181U7 c9181u7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42995q = c4148g;
        this.f42996r = z8;
        this.f42997s = c9181u7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10027w3 c10027w3 = (C10027w3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c10027w3.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10027w3(this.f42995q, this.f42996r, this.f42997s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        C4148g c4148g = this.f42995q;
        if (c4148g != null && !this.f42996r) {
            ArrayList m7334c = c4148g.m7334c();
            int size = m7334c.size();
            int i8 = 0;
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    i8 = -1;
                    break;
                }
                Object obj2 = m7334c.get(i9);
                i9++;
                if (((Media) obj2).getId() == c4148g.f15387h) {
                    break;
                }
                i8++;
            }
            int i10 = i8 >= 0 ? i8 : 0;
            C9181U7 c9181u7 = this.f42997s;
            C9256c8 c9256c8 = C9256c8.f39014a;
            c9181u7.f38640b.m15341f(C9256c8.m15396c(i10 + 1, c4148g.m7335d()));
        }
        return c0900b;
    }
}
