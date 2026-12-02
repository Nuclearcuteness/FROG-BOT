package p307j1;

import android.app.Notification;
import java.util.ArrayList;
import p070I0.AbstractC1588b;
import p246c3.C6483m;

/* renamed from: j1.j */
/* loaded from: classes3.dex */
public final class C8898j extends AbstractC1588b {

    /* renamed from: c */
    public final /* synthetic */ int f37206c;

    /* renamed from: d */
    public Object f37207d;

    public /* synthetic */ C8898j(boolean z8) {
        this.f37206c = 0;
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: c */
    public final void mo3511c(C6483m c6483m) {
        switch (this.f37206c) {
            case 0:
                new Notification.BigTextStyle((Notification.Builder) c6483m.f26160o).setBigContentTitle((CharSequence) this.f5601b).bigText((CharSequence) this.f37207d);
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle((Notification.Builder) c6483m.f26160o).setBigContentTitle((CharSequence) this.f5601b);
                ArrayList arrayList = (ArrayList) this.f37207d;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    bigContentTitle.addLine((CharSequence) obj);
                }
                break;
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: h */
    public final String mo3516h() {
        switch (this.f37206c) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    /* renamed from: p */
    public void m14786p(String str) {
        if (str != null) {
            ((ArrayList) this.f37207d).add(C8899k.m14789c(str));
        }
    }

    /* renamed from: q */
    public void m14787q(String str) {
        this.f37207d = C8899k.m14789c(str);
    }

    /* renamed from: r */
    public void m14788r(String str) {
        this.f5601b = C8899k.m14789c(str);
    }

    public C8898j(int i8) {
        this.f37206c = i8;
        switch (i8) {
            case 1:
                this.f37207d = new ArrayList();
                break;
        }
    }
}
