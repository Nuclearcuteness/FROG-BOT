package p082J4;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Bitmap;
import com.frogmode.skeleton.R;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p307j1.C8898j;
import p307j1.C8899k;

/* renamed from: J4.h */
/* loaded from: classes3.dex */
public final class C1914h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f6921q;

    /* renamed from: r */
    public /* synthetic */ Object f6922r;

    /* renamed from: s */
    public final /* synthetic */ int f6923s;

    /* renamed from: t */
    public final /* synthetic */ Context f6924t;

    /* renamed from: u */
    public final /* synthetic */ String f6925u;

    /* renamed from: v */
    public final /* synthetic */ PendingIntent f6926v;

    /* renamed from: w */
    public final /* synthetic */ int f6927w;

    /* renamed from: x */
    public final /* synthetic */ BroadcastReceiver.PendingResult f6928x;

    /* renamed from: y */
    public final /* synthetic */ String f6929y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914h(int i8, int i9, InterfaceC2717d interfaceC2717d, PendingIntent pendingIntent, BroadcastReceiver.PendingResult pendingResult, Context context, String str, String str2) {
        super(2, interfaceC2717d);
        this.f6923s = i8;
        this.f6924t = context;
        this.f6925u = str;
        this.f6926v = pendingIntent;
        this.f6927w = i9;
        this.f6928x = pendingResult;
        this.f6929y = str2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1914h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        BroadcastReceiver.PendingResult pendingResult = this.f6928x;
        String str = this.f6929y;
        int i8 = this.f6923s;
        Context context = this.f6924t;
        String str2 = this.f6925u;
        C1914h c1914h = new C1914h(i8, this.f6927w, interfaceC2717d, this.f6926v, pendingResult, context, str2, str);
        c1914h.f6922r = obj;
        return c1914h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6921q;
        Context context = this.f6924t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                String str = this.f6929y;
                this.f6921q = 1;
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
        StringBuilder sb = new StringBuilder("Episode ");
        int i9 = this.f6923s;
        String m514o = AbstractC0203L.m514o(sb, i9, " is out");
        C8899k c8899k = new C8899k(context, "automatic_episode_releases");
        c8899k.f37235z.icon = R.drawable.ic_notification;
        c8899k.m14800l((Bitmap) m7903z);
        c8899k.f37214e = C8899k.m14789c(this.f6925u);
        c8899k.f37215f = C8899k.m14789c(m514o);
        C8898j c8898j = new C8898j(false);
        c8898j.f37207d = C8899k.m14789c(m514o);
        c8899k.m14807s(c8898j);
        PendingIntent pendingIntent = this.f6926v;
        c8899k.f37216g = pendingIntent;
        c8899k.m14790a(R.drawable.ic_notification, "View anime", pendingIntent);
        c8899k.m14797i(16, true);
        c8899k.f37226q = "automatic_episode_releases";
        c8899k.f37229t = "event";
        c8899k.f37219j = 0;
        Notification m14791b = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b, "build(...)");
        Object systemService = context.getSystemService("notification");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.notify("episode", (this.f6927w * 31) + i9, m14791b);
        C8899k c8899k2 = new C8899k(context, "automatic_episode_releases");
        c8899k2.f37235z.icon = R.drawable.ic_notification;
        c8899k2.f37214e = C8899k.m14789c(context.getString(R.string.app_name));
        c8899k2.f37216g = pendingIntent;
        c8899k2.f37226q = "automatic_episode_releases";
        c8899k2.f37227r = true;
        c8899k2.m14797i(16, true);
        c8899k2.f37229t = "event";
        notificationManager.notify(-1002, c8899k2.m14791b());
        this.f6928x.finish();
        return C0900B.f3255a;
    }
}
