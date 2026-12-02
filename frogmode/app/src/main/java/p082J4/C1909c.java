package p082J4;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Bitmap;
import com.frogmode.skeleton.R;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p307j1.C8899k;

/* renamed from: J4.c */
/* loaded from: classes3.dex */
public final class C1909c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6888q;

    /* renamed from: r */
    public /* synthetic */ Object f6889r;

    /* renamed from: s */
    public final /* synthetic */ Context f6890s;

    /* renamed from: t */
    public final /* synthetic */ String f6891t;

    /* renamed from: u */
    public final /* synthetic */ int f6892u;

    /* renamed from: v */
    public final /* synthetic */ PendingIntent f6893v;

    /* renamed from: w */
    public final /* synthetic */ int f6894w;

    /* renamed from: x */
    public final /* synthetic */ BroadcastReceiver.PendingResult f6895x;

    /* renamed from: y */
    public final /* synthetic */ String f6896y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1909c(int i8, int i9, InterfaceC2717d interfaceC2717d, PendingIntent pendingIntent, BroadcastReceiver.PendingResult pendingResult, Context context, String str, String str2) {
        super(2, interfaceC2717d);
        this.f6890s = context;
        this.f6891t = str;
        this.f6892u = i8;
        this.f6893v = pendingIntent;
        this.f6894w = i9;
        this.f6895x = pendingResult;
        this.f6896y = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1909c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        BroadcastReceiver.PendingResult pendingResult = this.f6895x;
        String str = this.f6896y;
        Context context = this.f6890s;
        String str2 = this.f6891t;
        C1909c c1909c = new C1909c(this.f6892u, this.f6894w, interfaceC2717d, this.f6893v, pendingResult, context, str2, str);
        c1909c.f6889r = obj;
        return c1909c;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6888q;
        Context context = this.f6890s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                String str = this.f6896y;
                AbstractC5444k.m9025e(context);
                this.f6888q = 1;
                obj = AbstractC1915i.m3959d(context, str, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (Bitmap) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C8899k c8899k = new C8899k(context, "airing_reminders");
        c8899k.f37235z.icon = R.drawable.ic_notification;
        c8899k.m14800l((Bitmap) m7903z);
        c8899k.f37214e = C8899k.m14789c(this.f6891t);
        StringBuilder sb = new StringBuilder("Episode ");
        int i9 = this.f6892u;
        sb.append(i9);
        sb.append(" airs soon");
        c8899k.f37215f = C8899k.m14789c(sb.toString());
        PendingIntent pendingIntent = this.f6893v;
        c8899k.f37216g = pendingIntent;
        c8899k.m14790a(R.drawable.ic_notification, "Open details", pendingIntent);
        c8899k.m14797i(16, true);
        c8899k.f37226q = "airing_reminders";
        c8899k.f37229t = "reminder";
        c8899k.f37219j = 0;
        Notification m14791b = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b, "build(...)");
        Object systemService = context.getSystemService("notification");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify("episode", (this.f6894w * 31) + i9, m14791b);
        this.f6895x.finish();
        return C0900B.f3255a;
    }
}
