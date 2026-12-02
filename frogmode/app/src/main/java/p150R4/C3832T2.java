package p150R4;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.text.format.DateFormat;
import p188W.InterfaceC5122Z;

/* renamed from: R4.T2 */
/* loaded from: classes.dex */
public final class C3832T2 extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ Context f13920a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC5122Z f13921b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3832T2(Context context, InterfaceC5122Z interfaceC5122Z, Handler handler) {
        super(handler);
        this.f13920a = context;
        this.f13921b = interfaceC5122Z;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        this.f13921b.setValue(Boolean.valueOf(DateFormat.is24HourFormat(this.f13920a)));
    }
}
