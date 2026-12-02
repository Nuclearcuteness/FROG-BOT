package p070I0;

import android.view.View;
import com.frogmode.skeleton.R;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5158r0;
import p188W.C5168w0;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;

/* renamed from: I0.t1 */
/* loaded from: classes.dex */
public final class C1644t1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5709q;

    /* renamed from: r */
    public final /* synthetic */ C5168w0 f5710r;

    /* renamed from: s */
    public final /* synthetic */ View f5711s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1644t1(C5168w0 c5168w0, View view, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5710r = c5168w0;
        this.f5711s = view;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1644t1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1644t1(this.f5710r, this.f5711s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5709q;
        C0900B c0900b = C0900B.f3255a;
        C5168w0 c5168w0 = this.f5710r;
        View view = this.f5711s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                this.f5709q = 1;
                Object m15757k = AbstractC9502Z.m15757k(c5168w0.f20853r, new C5158r0(2, null), this);
                if (m15757k != enumC2975a) {
                    m15757k = c0900b;
                }
                if (m15757k == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            if (AbstractC1535D1.m3275b(view) == c5168w0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return c0900b;
        } finally {
            if (AbstractC1535D1.m3275b(view) == c5168w0) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
        }
    }
}
