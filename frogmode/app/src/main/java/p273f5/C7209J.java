package p273f5;

import android.content.ComponentName;
import android.content.Context;
import android.widget.Toast;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p041E6.C0900B;
import p041E6.C0913l;
import p100L4.C2880c2;
import p100L4.EnumC2932r;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: f5.J */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7209J implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29027m;

    /* renamed from: n */
    public final /* synthetic */ Context f29028n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f29029o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f29030p;

    public /* synthetic */ C7209J(Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f29027m = i8;
        this.f29028n = context;
        this.f29029o = interfaceC5122Z;
        this.f29030p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        Object m7903z2;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = true;
        Context context = this.f29028n;
        InterfaceC5122Z interfaceC5122Z = this.f29030p;
        InterfaceC5122Z interfaceC5122Z2 = this.f29029o;
        switch (this.f29027m) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                AbstractC5444k.m9028h(context, "context");
                try {
                    context.getPackageManager().setComponentEnabledSetting(new ComponentName(context.getPackageName(), "com.anilili.CarModeLauncher"), booleanValue ? 1 : 2, 1);
                    m7903z = Boolean.valueOf(AbstractC6577C.m11694G(context) == booleanValue);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Object obj2 = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                    m7903z = obj2;
                }
                interfaceC5122Z2.setValue(Boolean.valueOf(!((Boolean) m7903z).booleanValue()));
                try {
                    if (context.getPackageManager().getComponentEnabledSetting(new ComponentName(context.getPackageName(), "com.anilili.CarModeLauncher")) != 1) {
                        z8 = false;
                    }
                    m7903z2 = Boolean.valueOf(z8);
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                Boolean bool = Boolean.FALSE;
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = bool;
                }
                interfaceC5122Z.setValue((Boolean) m7903z2);
                break;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) interfaceC5122Z2.getValue();
                interfaceC5122Z2.setValue(null);
                if (!booleanValue2) {
                    if (((EnumC2932r) interfaceC5122Z.getValue()).m5223c()) {
                        C2880c2 c2880c2 = C2880c2.f10210a;
                        C2880c2.m5176m0(EnumC2932r.f10591p);
                    }
                    Toast.makeText(context, "Notification permission is needed for background downloads.", 1).show();
                    break;
                } else if (interfaceC5040a != null) {
                    interfaceC5040a.mo15a();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
