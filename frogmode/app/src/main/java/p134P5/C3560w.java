package p134P5;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC6568a;
import p101L5.C2959a;
import p110M5.InterfaceC3088g;
import p110M5.InterfaceC3089h;

/* renamed from: P5.w */
/* loaded from: classes3.dex */
public final class C3560w extends AbstractC3553p {

    /* renamed from: g */
    public final IBinder f12920g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC6568a f12921h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3560w(AbstractC6568a abstractC6568a, int i8, IBinder iBinder, Bundle bundle) {
        super(abstractC6568a, i8, bundle);
        this.f12921h = abstractC6568a;
        this.f12920g = iBinder;
    }

    @Override // p134P5.AbstractC3553p
    /* renamed from: a */
    public final void mo6535a(C2959a c2959a) {
        AbstractC6568a abstractC6568a = this.f12921h;
        C3545h c3545h = abstractC6568a.f26715B;
        if (c3545h != null) {
            ((InterfaceC3089h) c3545h.f12882a).mo5475D0(c2959a);
        }
        abstractC6568a.mo4026i(c2959a);
    }

    @Override // p134P5.AbstractC3553p
    /* renamed from: b */
    public final boolean mo6536b() {
        IBinder iBinder = this.f12920g;
        try {
            AbstractC3556s.m6544e(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC6568a abstractC6568a = this.f12921h;
            if (!abstractC6568a.mo4019f().equals(interfaceDescriptor)) {
                Log.w("GmsClient", "service descriptor mismatch: " + abstractC6568a.mo4019f() + " vs. " + interfaceDescriptor);
                return false;
            }
            IInterface mo4017a = abstractC6568a.mo4017a(iBinder);
            if (mo4017a == null || !(AbstractC6568a.m11620m(abstractC6568a, 2, 4, mo4017a) || AbstractC6568a.m11620m(abstractC6568a, 3, 4, mo4017a))) {
                return false;
            }
            abstractC6568a.f26719F = null;
            abstractC6568a.mo4024c();
            C3545h c3545h = abstractC6568a.f26714A;
            if (c3545h == null) {
                return true;
            }
            ((InterfaceC3088g) c3545h.f12882a).mo5474k0();
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }
}
