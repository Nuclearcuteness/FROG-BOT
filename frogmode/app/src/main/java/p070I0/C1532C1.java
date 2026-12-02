package p070I0;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p041E6.C0900B;
import p313j7.C8947e;

/* renamed from: I0.C1 */
/* loaded from: classes.dex */
public final class C1532C1 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ C8947e f5385a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1532C1(C8947e c8947e, Handler handler) {
        super(handler);
        this.f5385a = c8947e;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8, Uri uri) {
        this.f5385a.mo14943s(C0900B.f3255a);
    }
}
