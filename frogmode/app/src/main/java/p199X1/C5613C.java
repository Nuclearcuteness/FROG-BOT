package p199X1;

import android.os.Message;
import java.util.ArrayList;

/* renamed from: X1.C */
/* loaded from: classes3.dex */
public final class C5613C {

    /* renamed from: a */
    public Message f22436a;

    /* renamed from: a */
    public final void m9238a() {
        this.f22436a = null;
        ArrayList arrayList = C5614D.f22437b;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(this);
            }
        }
    }

    /* renamed from: b */
    public final void m9239b() {
        Message message = this.f22436a;
        message.getClass();
        message.sendToTarget();
        m9238a();
    }
}
