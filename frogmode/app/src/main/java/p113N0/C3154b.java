package p113N0;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.function.Consumer;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6455j;
import p293h7.InterfaceC7631D;

/* renamed from: N0.b */
/* loaded from: classes3.dex */
public final class C3154b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f11299q;

    /* renamed from: r */
    public final /* synthetic */ ScrollCaptureCallbackC3158f f11300r;

    /* renamed from: s */
    public final /* synthetic */ ScrollCaptureSession f11301s;

    /* renamed from: t */
    public final /* synthetic */ Rect f11302t;

    /* renamed from: u */
    public final /* synthetic */ Consumer f11303u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3154b(ScrollCaptureCallbackC3158f scrollCaptureCallbackC3158f, ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer consumer, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11300r = scrollCaptureCallbackC3158f;
        this.f11301s = scrollCaptureSession;
        this.f11302t = rect;
        this.f11303u = consumer;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3154b) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3154b(this.f11300r, this.f11301s, this.f11302t, this.f11303u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f11299q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ScrollCaptureSession scrollCaptureSession = this.f11301s;
            Rect rect = this.f11302t;
            C6455j c6455j = new C6455j(rect.left, rect.top, rect.right, rect.bottom);
            this.f11299q = 1;
            obj = ScrollCaptureCallbackC3158f.m5535a(this.f11300r, scrollCaptureSession, c6455j, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f11303u.m14499q(AbstractC6577C.m11703P((C6455j) obj));
        return C0900B.f3255a;
    }
}
