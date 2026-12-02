package p273f5;

import android.content.Context;
import android.os.Build;
import java.util.List;
import p041E6.C0900B;
import p082J4.AbstractC1913g;
import p082J4.AbstractC1922p;
import p082J4.C1907a;
import p100L4.C2880c2;
import p166T3.C4503d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p260e.C6922j;
import p316k1.AbstractC8970b;

/* renamed from: f5.I0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7208I0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ Context f29025u;

    /* renamed from: v */
    public final /* synthetic */ C6922j f29026v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7208I0(Context context, C6922j c6922j) {
        super(1, AbstractC5443j.class, "setReleaseNotifications", "SettingsScreen$setReleaseNotifications(Landroid/content/Context;Landroidx/activity/compose/ManagedActivityResultLauncher;Z)V", 0);
        this.f29025u = context;
        this.f29026v = c6922j;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        List list = AbstractC7277l1.f29576a;
        Context context = this.f29025u;
        if (!booleanValue) {
            C2880c2 c2880c2 = C2880c2.f10210a;
            C2880c2.m5159d0(C2880c2.f10347y2, false, C2880c2.f10324u);
            AbstractC1913g.m3949a();
            C4503d c4503d = C1907a.f6882a;
            C1907a.m3941b(context, false);
        } else if (Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context, "android.permission.POST_NOTIFICATIONS") == 0) {
            C2880c2 c2880c22 = C2880c2.f10210a;
            C2880c2.m5159d0(C2880c2.f10347y2, true, C2880c2.f10324u);
            AbstractC1922p.m3962b(context);
            C4503d c4503d2 = C1907a.f6882a;
            C1907a.m3941b(context, true);
            C1907a.m3940a(context);
        } else {
            this.f29026v.m12217t0("android.permission.POST_NOTIFICATIONS");
        }
        return C0900B.f3255a;
    }
}
