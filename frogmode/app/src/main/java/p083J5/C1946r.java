package p083J5;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.AbstractC6568a;
import p040E5.AbstractC0898z;
import p101L5.C2961c;

/* renamed from: J5.r */
/* loaded from: classes3.dex */
public final class C1946r extends AbstractC6568a {
    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: a */
    public final IInterface mo4017a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        return queryLocalInterface instanceof C1937i ? (C1937i) queryLocalInterface : new C1937i(iBinder, "com.google.android.gms.cast.internal.ICastService", 2);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: b */
    public final C2961c[] mo4018b() {
        return AbstractC0898z.f3254e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: f */
    public final String mo4019f() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: g */
    public final String mo4020g() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: z */
    public final int mo4021z() {
        return 12451000;
    }
}
