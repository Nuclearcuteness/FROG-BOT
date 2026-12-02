package p125O4;

import android.content.Context;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p236b2.C6319e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p361p2.C10571l;

/* renamed from: O4.o3 */
/* loaded from: classes3.dex */
public final class C3427o3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12389q;

    /* renamed from: r */
    public /* synthetic */ Object f12390r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f12391s;

    /* renamed from: t */
    public final /* synthetic */ C3392h3 f12392t;

    /* renamed from: u */
    public final /* synthetic */ C10571l f12393u;

    /* renamed from: v */
    public final /* synthetic */ long f12394v;

    /* renamed from: w */
    public final /* synthetic */ C6319e f12395w;

    /* renamed from: x */
    public final /* synthetic */ Map f12396x;

    /* renamed from: y */
    public final /* synthetic */ Context f12397y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3427o3(C5457x c5457x, C3392h3 c3392h3, C10571l c10571l, long j8, C6319e c6319e, Map map, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12391s = c5457x;
        this.f12392t = c3392h3;
        this.f12393u = c10571l;
        this.f12394v = j8;
        this.f12395w = c6319e;
        this.f12396x = map;
        this.f12397y = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3427o3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3427o3 c3427o3 = new C3427o3(this.f12391s, this.f12392t, this.f12393u, this.f12394v, this.f12395w, this.f12396x, this.f12397y, interfaceC2717d);
        c3427o3.f12390r = obj;
        return c3427o3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12389q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f12390r;
            String str = (String) this.f12391s.f22113m;
            if (str != null) {
                String str2 = !str.equals(this.f12392t.f12256a) ? str : null;
                if (str2 != null) {
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C3422n3(str2, this.f12396x, this.f12397y, this.f12394v, this.f12395w, null), 3);
                }
            }
            C3437q3 c3437q3 = C3437q3.f12417a;
            this.f12389q = 1;
            if (C3437q3.m6228b(this.f12392t, this.f12393u, this.f12394v, this.f12395w, 1572864L, this) == enumC2975a) {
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
