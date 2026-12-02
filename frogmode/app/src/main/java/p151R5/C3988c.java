package p151R5;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC6568a;
import p101L5.C2961c;
import p118N5.C3196p;
import p134P5.C3540c;
import p134P5.C3548k;
import p220Z5.AbstractC5845c;

/* renamed from: R5.c */
/* loaded from: classes3.dex */
public final class C3988c extends AbstractC6568a {

    /* renamed from: L */
    public final C3548k f14671L;

    public C3988c(Context context, Looper looper, C3540c c3540c, C3548k c3548k, C3196p c3196p, C3196p c3196p2) {
        super(context, looper, 270, c3540c, c3196p, c3196p2);
        this.f14671L = c3548k;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: a */
    public final IInterface mo4017a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof C3986a ? (C3986a) queryLocalInterface : new C3986a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: b */
    public final C2961c[] mo4018b() {
        return AbstractC5845c.f23058b;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: d */
    public final Bundle mo4025d() {
        this.f14671L.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: f */
    public final String mo4019f() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: g */
    public final String mo4020g() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: h */
    public final boolean mo7135h() {
        return true;
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: z */
    public final int mo4021z() {
        return 203400000;
    }
}
