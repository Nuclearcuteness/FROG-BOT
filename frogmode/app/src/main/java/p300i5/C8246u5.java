package p300i5;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3363c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;

/* renamed from: i5.u5 */
/* loaded from: classes3.dex */
public final class C8246u5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35413q;

    /* renamed from: r */
    public /* synthetic */ Object f35414r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f35415s;

    /* renamed from: t */
    public final /* synthetic */ Context f35416t;

    /* renamed from: u */
    public final /* synthetic */ Uri f35417u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8246u5(InterfaceC2717d interfaceC2717d, InterfaceC5042c interfaceC5042c, Context context, Uri uri) {
        super(2, interfaceC2717d);
        this.f35415s = interfaceC5042c;
        this.f35416t = context;
        this.f35417u = uri;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8246u5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8246u5 c8246u5 = new C8246u5(interfaceC2717d, this.f35415s, this.f35416t, this.f35417u);
        c8246u5.f35414r = obj;
        return c8246u5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35413q;
        Context context = this.f35416t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Uri uri = this.f35417u;
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C8236t5 c8236t5 = new C8236t5(context, uri, null);
                this.f35413q = 1;
                obj = AbstractC7635F.m13216H(executorC10362d, c8236t5, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (C3363c) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            this.f35415s.mo350c(m7903z);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            String message = m1988a.getMessage();
            if (message == null) {
                message = "Could not import subtitle file.";
            }
            Toast.makeText(context, message, 1).show();
        }
        return C0900B.f3255a;
    }
}
