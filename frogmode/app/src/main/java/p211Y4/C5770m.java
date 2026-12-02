package p211Y4;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p082J4.C1912f;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: Y4.m */
/* loaded from: classes3.dex */
public final class C5770m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f22857q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5770m(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22857q = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5770m c5770m = (C5770m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5770m.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5770m(this.f22857q, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        StatusBarNotification[] activeNotifications;
        ?? m2288v0;
        String channelId;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C1912f c1912f = C1912f.f6914a;
        Context context = this.f22857q;
        AbstractC5444k.m9028h(context, "context");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 23) {
            NotificationManager m3946d = C1912f.m3946d(context);
            try {
                activeNotifications = m3946d.getActiveNotifications();
                if (i8 >= 26) {
                    AbstractC5444k.m9025e(activeNotifications);
                    m2288v0 = new ArrayList();
                    for (StatusBarNotification statusBarNotification : activeNotifications) {
                        channelId = statusBarNotification.getNotification().getChannelId();
                        if (AbstractC5444k.m9023c(channelId, "anilist_account_notifications")) {
                            m2288v0.add(statusBarNotification);
                        }
                    }
                } else {
                    AbstractC5444k.m9025e(activeNotifications);
                    m2288v0 = AbstractC1145n.m2288v0(activeNotifications);
                }
                for (StatusBarNotification statusBarNotification2 : (Iterable) m2288v0) {
                    m3946d.cancel(statusBarNotification2.getTag(), statusBarNotification2.getId());
                }
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
        return C0900B.f3255a;
    }
}
