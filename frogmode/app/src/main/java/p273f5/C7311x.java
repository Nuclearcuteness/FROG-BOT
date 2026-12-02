package p273f5;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.anilili.data.profiles.ProfileRestartActivity;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p239b5.C6371W;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p437y4.AbstractC12261z;
import p437y4.C12258y;

/* renamed from: f5.x */
/* loaded from: classes3.dex */
public final class C7311x extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30014q;

    /* renamed from: r */
    public final /* synthetic */ Context f30015r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f30016s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f30017t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7311x(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30015r = context;
        this.f30016s = interfaceC5122Z;
        this.f30017t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7311x) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7311x(this.f30015r, this.f30016s, this.f30017t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(700, r8) == r0) goto L25;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30014q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f30016s;
        Context context = this.f30015r;
        try {
        } catch (CancellationException e3) {
            interfaceC5122Z.setValue(null);
            throw e3;
        } catch (Exception e8) {
            C3057n0.f11008a.m5419t("Re-download metadata failed", e8);
            interfaceC5122Z.setValue(null);
            String message = e8.getMessage();
            if (message == null) {
                message = e8.getClass().getSimpleName();
            }
            this.f30017t.setValue(AbstractC5147m.m8443n("Couldn't re-download the metadata (", message, "). Nothing was changed — try again when the connection is better."));
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            List list = AbstractC12261z.f51802a;
            C6371W c6371w = new C6371W(10, interfaceC5122Z);
            this.f30014q = 1;
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12258y(context, c6371w, null), this);
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                Activity m6308M = AbstractC3487a.m6308M(context);
                if (m6308M == null) {
                    return c0900b;
                }
                m6308M.startActivity(new Intent(m6308M, (Class<?>) ProfileRestartActivity.class).putExtra("com.anilili.extra.PROFILE_RESTART_PID", Process.myPid()));
                m6308M.finishAffinity();
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f30014q = 2;
    }
}
