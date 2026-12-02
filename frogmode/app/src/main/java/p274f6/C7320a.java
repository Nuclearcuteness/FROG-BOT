package p274f6;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.AbstractC6568a;
import p110M5.InterfaceC3084c;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;
import p134P5.C3540c;

/* renamed from: f6.a */
/* loaded from: classes3.dex */
public final class C7320a extends AbstractC6568a implements InterfaceC3084c {

    /* renamed from: L */
    public final boolean f30077L;

    /* renamed from: M */
    public final C3540c f30078M;

    /* renamed from: N */
    public final Bundle f30079N;

    /* renamed from: O */
    public final Integer f30080O;

    public C7320a(Context context, Looper looper, C3540c c3540c, Bundle bundle, InterfaceC3088g interfaceC3088g, InterfaceC3089h interfaceC3089h) {
        super(context, looper, 44, c3540c, interfaceC3088g, interfaceC3089h);
        this.f30077L = true;
        this.f30078M = c3540c;
        this.f30079N = bundle;
        this.f30080O = (Integer) c3540c.f12848r;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a, p110M5.InterfaceC3084c
    /* renamed from: H */
    public final boolean mo5465H() {
        return this.f30077L;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: a */
    public final IInterface mo4017a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof C7322c ? (C7322c) queryLocalInterface : new C7322c(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: d */
    public final Bundle mo4025d() {
        C3540c c3540c = this.f30078M;
        boolean equals = this.f26726o.getPackageName().equals((String) c3540c.f12845o);
        Bundle bundle = this.f30079N;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) c3540c.f12845o);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: f */
    public final String mo4019f() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC6568a
    /* renamed from: g */
    public final String mo4020g() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // p110M5.InterfaceC3084c
    /* renamed from: z */
    public final int mo4021z() {
        return 12451000;
    }
}
