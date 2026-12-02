package p329l5;

import android.content.Context;
import com.frogmode.skeleton.ListeningService;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9301h3;
import p320k5.C9314i6;
import p320k5.C9466z1;
import p320k5.EnumC9062H4;

/* renamed from: l5.f1 */
/* loaded from: classes3.dex */
public final class C9872f1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f42036A;

    /* renamed from: q */
    public InterfaceC5122Z f42037q;

    /* renamed from: r */
    public int f42038r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f42039s;

    /* renamed from: t */
    public final /* synthetic */ C9203X2 f42040t;

    /* renamed from: u */
    public final /* synthetic */ Context f42041u;

    /* renamed from: v */
    public final /* synthetic */ C9181U7 f42042v;

    /* renamed from: w */
    public final /* synthetic */ int f42043w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f42044x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f42045y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42046z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9872f1(C9132P2 c9132p2, C9203X2 c9203x2, Context context, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42039s = c9132p2;
        this.f42040t = c9203x2;
        this.f42041u = context;
        this.f42042v = c9181u7;
        this.f42043w = i8;
        this.f42044x = interfaceC5122Z;
        this.f42045y = interfaceC5122Z2;
        this.f42046z = interfaceC5122Z3;
        this.f42036A = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9872f1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9872f1(this.f42039s, this.f42040t, this.f42041u, this.f42042v, this.f42043w, this.f42044x, this.f42045y, this.f42046z, this.f42036A, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        List list;
        List list2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42038r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f42046z;
        InterfaceC5122Z interfaceC5122Z3 = this.f42036A;
        InterfaceC5122Z interfaceC5122Z4 = this.f42044x;
        C9203X2 c9203x2 = this.f42040t;
        InterfaceC5122Z interfaceC5122Z5 = this.f42045y;
        C9132P2 c9132p2 = this.f42039s;
        try {
            try {
                try {
                    if (i8 == 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (c9132p2 == null) {
                            interfaceC5122Z4.setValue("This item is unavailable.");
                            interfaceC5122Z5.setValue(Boolean.FALSE);
                            return c0900b;
                        }
                        interfaceC5122Z5.setValue(Boolean.TRUE);
                        interfaceC5122Z4.setValue(null);
                        interfaceC5122Z2.setValue(Boolean.FALSE);
                        Context context = this.f42041u;
                        if (c9203x2 == null) {
                            C9466z1 c9466z1 = C9466z1.f39967a;
                            this.f42037q = interfaceC5122Z3;
                            this.f42038r = 1;
                            obj = c9466z1.m15722t(context, c9132p2, this);
                            if (obj != enumC2975a) {
                                interfaceC5122Z = interfaceC5122Z3;
                                list = (List) obj;
                            }
                        } else {
                            C9261d3 m15101a = C9261d3.f39033e.m15101a(context);
                            String str = c9203x2.f38788a;
                            this.f42037q = interfaceC5122Z3;
                            this.f42038r = 2;
                            obj = m15101a.m15405b(context, str, this);
                            if (obj != enumC2975a) {
                                interfaceC5122Z = interfaceC5122Z3;
                                list = (List) obj;
                            }
                        }
                        return enumC2975a;
                    }
                    if (i8 == 1) {
                        interfaceC5122Z = this.f42037q;
                        AbstractC4759u.m7881Y(obj);
                        list = (List) obj;
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC5122Z = this.f42037q;
                        AbstractC4759u.m7881Y(obj);
                        list = (List) obj;
                    }
                    interfaceC5122Z.setValue(list);
                    C9181U7 c9181u7 = this.f42042v;
                    if (c9203x2 != null && ((List) interfaceC5122Z3.getValue()).isEmpty()) {
                        C9301h3 c9301h3 = ListeningService.f26594y;
                        C9301h3.m15457f(c9181u7.f38639a, this.f42043w);
                    }
                    boolean z8 = false;
                    if (((List) interfaceC5122Z3.getValue()).isEmpty() && c9203x2 == null && AbstractC5444k.m9023c(c9132p2.f38354e, "TRACK")) {
                        C9314i6 c9314i6 = C9314i6.f39245a;
                        C0911j m15527e = C9314i6.m15527e(c9132p2);
                        if (AbstractC5444k.m9023c(m15527e != null ? (String) m15527e.f3268m : null, "track") || AbstractC7056w.m12391I0(c9132p2.f38365p, "ytmusic:track:", false)) {
                            z8 = true;
                        }
                    }
                    interfaceC5122Z2.setValue(Boolean.valueOf(z8));
                    if (((List) interfaceC5122Z3.getValue()).isEmpty()) {
                        interfaceC5122Z4.setValue((c9203x2 == null || (list2 = c9203x2.f38790c) == null || !list2.isEmpty()) ? ((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? "Your music sources have no full recording for this track." : c9181u7.f38639a == EnumC9062H4.f37943x ? "A full recording is unavailable for this selection." : "This source has no playable chapters." : "Add tracks from their player to start this playlist.");
                    }
                    interfaceC5122Z5.setValue(Boolean.FALSE);
                    return c0900b;
                } catch (Exception unused) {
                    interfaceC5122Z4.setValue("Could not load this recording. Check the connection and try again.");
                    interfaceC5122Z5.setValue(Boolean.FALSE);
                    return c0900b;
                }
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            interfaceC5122Z5.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
