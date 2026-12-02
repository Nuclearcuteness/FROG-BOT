package p083J5;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.internal.AbstractC6568a;
import p040E5.AbstractC0898z;
import p101L5.C2961c;
import p118N5.C3196p;
import p134P5.C3540c;

/* renamed from: J5.w */
/* loaded from: classes3.dex */
public final class C1951w extends AbstractC6568a {

    /* renamed from: P */
    public static final C1930b f7050P = new C1930b("CastClientImplCxless", null);

    /* renamed from: L */
    public final CastDevice f7051L;

    /* renamed from: M */
    public final long f7052M;

    /* renamed from: N */
    public final Bundle f7053N;

    /* renamed from: O */
    public final String f7054O;

    public C1951w(Context context, Looper looper, C3540c c3540c, CastDevice castDevice, long j8, Bundle bundle, String str, C3196p c3196p, C3196p c3196p2) {
        super(context, looper, 10, c3540c, c3196p, c3196p2);
        this.f7051L = castDevice;
        this.f7052M = j8;
        this.f7053N = bundle;
        this.f7054O = str;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a, p110M5.InterfaceC3084c
    /* renamed from: F */
    public final void mo4023F() {
        try {
            try {
                ((C1934f) m11621e()).m3981R1();
            } finally {
                super.mo4023F();
            }
        } catch (RemoteException | IllegalStateException e3) {
            f7050P.m3976a(e3, "Error while disconnecting the controller interface", new Object[0]);
        }
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: a */
    public final /* synthetic */ IInterface mo4017a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastDeviceController");
        return queryLocalInterface instanceof C1934f ? (C1934f) queryLocalInterface : new C1934f(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: b */
    public final C2961c[] mo4018b() {
        return AbstractC0898z.f3254e;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: d */
    public final Bundle mo4025d() {
        Bundle bundle = new Bundle();
        f7050P.m3977b("getRemoteService()", new Object[0]);
        CastDevice castDevice = this.f7051L;
        castDevice.getClass();
        bundle.putParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE", castDevice);
        bundle.putLong("com.google.android.gms.cast.EXTRA_CAST_FLAGS", this.f7052M);
        bundle.putString("connectionless_client_record_id", this.f7054O);
        Bundle bundle2 = this.f7053N;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: f */
    public final String mo4019f() {
        return "com.google.android.gms.cast.internal.ICastDeviceController";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: g */
    public final String mo4020g() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: k */
    public final boolean mo4030k() {
        return true;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: z */
    public final int mo4021z() {
        return 19390000;
    }
}
