package p109M4;

import android.os.PowerManager;
import p041E6.C0911j;
import p050F6.AbstractC1125G;

/* renamed from: M4.u0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C3071u0 implements PowerManager.OnThermalStatusChangedListener {
    @Override // android.os.PowerManager.OnThermalStatusChangedListener
    public final void onThermalStatusChanged(int i8) {
        C3057n0.m5402f(C3057n0.f11008a, "system", "thermal.changed", AbstractC1125G.m2225d0(new C0911j("status", Integer.valueOf(i8))), 8);
    }
}
