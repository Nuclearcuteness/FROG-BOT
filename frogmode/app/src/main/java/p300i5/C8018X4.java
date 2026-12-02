package p300i5;

import com.anilili.data.model.StreamItem;
import java.util.List;
import p041E6.C0900B;
import p058G5.C1300c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3252A1;
import p125O4.EnumC3464x1;
import p159S4.C4118V0;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.X4 */
/* loaded from: classes3.dex */
public final class C8018X4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33635q;

    /* renamed from: r */
    public final /* synthetic */ C11122w f33636r;

    /* renamed from: s */
    public final /* synthetic */ C4662M f33637s;

    /* renamed from: t */
    public final /* synthetic */ String f33638t;

    /* renamed from: u */
    public final /* synthetic */ long f33639u;

    /* renamed from: v */
    public final /* synthetic */ boolean f33640v;

    /* renamed from: w */
    public final /* synthetic */ C4118V0 f33641w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f33642x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f33643y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8018X4(C11122w c11122w, C4662M c4662m, String str, long j8, boolean z8, C4118V0 c4118v0, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33636r = c11122w;
        this.f33637s = c4662m;
        this.f33638t = str;
        this.f33639u = j8;
        this.f33640v = z8;
        this.f33641w = c4118v0;
        this.f33642x = c5136g0;
        this.f33643y = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8018X4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f33642x;
        C5136g0 c5136g02 = this.f33643y;
        return new C8018X4(this.f33636r, this.f33637s, this.f33638t, this.f33639u, this.f33640v, this.f33641w, c5136g0, c5136g02, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33635q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC8276x5.f35673a;
            StreamItem streamItem = (StreamItem) this.f33642x.getValue();
            this.f33635q = 1;
            obj = AbstractC3252A1.m5763c(streamItem, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        EnumC3464x1 enumC3464x1 = (EnumC3464x1) obj;
        List list2 = AbstractC8276x5.f35673a;
        C11122w c11122w = (C11122w) this.f33643y.getValue();
        C0900B c0900b = C0900B.f3255a;
        C11122w c11122w2 = this.f33636r;
        if (c11122w == c11122w2) {
            C4662M mo5676O0 = c11122w2.mo5676O0();
            String str = mo5676O0 != null ? mo5676O0.f18120a : null;
            C4662M c4662m = this.f33637s;
            if (AbstractC5444k.m9023c(str, c4662m.f18120a) && c11122w2.mo5724n() != null) {
                if (enumC3464x1 != null) {
                    String str2 = enumC3464x1.f12528m;
                    if (!str2.equals(this.f33638t)) {
                        C3057n0.f11008a.m5415e("Frog-Source corrected unreadable media input to " + enumC3464x1.name());
                        C1300c m7714a = c4662m.m7714a();
                        m7714a.f4447d = str2;
                        c11122w2.mo5675O(m7714a.m2680a(), this.f33639u);
                        c11122w2.mo5702c();
                        c11122w2.mo5728p(this.f33640v);
                        return c0900b;
                    }
                }
                this.f33641w.mo15a();
            }
        }
        return c0900b;
    }
}
