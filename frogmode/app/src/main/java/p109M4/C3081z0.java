package p109M4;

import android.widget.Toast;
import com.anilili.diagnostics.ShareDiagnosticsActivity;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: M4.z0 */
/* loaded from: classes3.dex */
public final class C3081z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11093q;

    /* renamed from: r */
    public final /* synthetic */ ShareDiagnosticsActivity f11094r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3081z0(ShareDiagnosticsActivity shareDiagnosticsActivity, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11094r = shareDiagnosticsActivity;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3081z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3081z0(this.f11094r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11093q;
        ShareDiagnosticsActivity shareDiagnosticsActivity = this.f11094r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3069t0 c3069t0 = C3069t0.f11055a;
            EnumC3025V enumC3025V = EnumC3025V.f10906q;
            this.f11093q = 1;
            obj = C3069t0.f11055a.m5427c(shareDiagnosticsActivity, enumC3025V, new C3024U(), this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        Toast.makeText(shareDiagnosticsActivity, ((InterfaceC3009E) obj).mo5297a(), 1).show();
        shareDiagnosticsActivity.finish();
        return C0900B.f3255a;
    }
}
