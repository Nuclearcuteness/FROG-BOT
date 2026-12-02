package p227a4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import p166T3.C4521v;
import p247c4.C6507p;

/* renamed from: a4.a */
/* loaded from: classes.dex */
public final class C5908a extends AbstractC5912e {

    /* renamed from: g */
    public final /* synthetic */ int f23355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5908a(Context context, C6507p c6507p, int i8) {
        super(context, c6507p);
        this.f23355g = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r0.equals("android.intent.action.DEVICE_STORAGE_OK") == false) goto L20;
     */
    @Override // p227a4.AbstractC5914g
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo9783c() {
        int intExtra;
        String str;
        String str2;
        switch (this.f23355g) {
            case 0:
                Intent registerReceiver = ((Context) this.f23363b).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver == null) {
                    C4521v m7575e = C4521v.m7575e();
                    str = AbstractC5909b.f23356a;
                    m7575e.m7579c(str, "getInitialState - null intent received");
                    return Boolean.FALSE;
                }
                boolean z8 = true;
                if (Build.VERSION.SDK_INT < 23 ? registerReceiver.getIntExtra("plugged", 0) == 0 : (intExtra = registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 1:
                Intent registerReceiver2 = ((Context) this.f23363b).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                if (registerReceiver2 == null) {
                    C4521v m7575e2 = C4521v.m7575e();
                    str2 = AbstractC5910c.f23357a;
                    m7575e2.m7579c(str2, "getInitialState - null intent received");
                    return Boolean.FALSE;
                }
                int intExtra2 = registerReceiver2.getIntExtra("status", -1);
                float intExtra3 = registerReceiver2.getIntExtra("level", -1) / registerReceiver2.getIntExtra("scale", -1);
                boolean z9 = true;
                if (intExtra2 != 1 && intExtra3 <= 0.15f) {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            default:
                Intent registerReceiver3 = ((Context) this.f23363b).registerReceiver(null, mo9784g());
                boolean z10 = true;
                if (registerReceiver3 != null && registerReceiver3.getAction() != null) {
                    String action = registerReceiver3.getAction();
                    if (action != null) {
                        int hashCode = action.hashCode();
                        if (hashCode == -1181163412) {
                            action.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        } else if (hashCode == -730838620) {
                            break;
                        }
                    }
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }

    @Override // p227a4.AbstractC5912e
    /* renamed from: g */
    public final IntentFilter mo9784g() {
        switch (this.f23355g) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                if (Build.VERSION.SDK_INT >= 23) {
                    intentFilter.addAction("android.os.action.CHARGING");
                    intentFilter.addAction("android.os.action.DISCHARGING");
                } else {
                    intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
                    intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
                }
                return intentFilter;
            case 1:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
                intentFilter2.addAction("android.intent.action.BATTERY_LOW");
                return intentFilter2;
            default:
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_OK");
                intentFilter3.addAction("android.intent.action.DEVICE_STORAGE_LOW");
                return intentFilter3;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // p227a4.AbstractC5912e
    /* renamed from: h */
    public final void mo9785h(Intent intent) {
        String str;
        String str2;
        String str3;
        switch (this.f23355g) {
            case 0:
                String action = intent.getAction();
                if (action != null) {
                    C4521v m7575e = C4521v.m7575e();
                    str = AbstractC5909b.f23356a;
                    m7575e.m7577a(str, "Received ".concat(action));
                    switch (action.hashCode()) {
                        case -1886648615:
                            if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                                m9791d(Boolean.FALSE);
                                break;
                            }
                            break;
                        case -54942926:
                            if (action.equals("android.os.action.DISCHARGING")) {
                                m9791d(Boolean.FALSE);
                                break;
                            }
                            break;
                        case 948344062:
                            if (action.equals("android.os.action.CHARGING")) {
                                m9791d(Boolean.TRUE);
                                break;
                            }
                            break;
                        case 1019184907:
                            if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                                m9791d(Boolean.TRUE);
                                break;
                            }
                            break;
                    }
                }
                break;
            case 1:
                if (intent.getAction() != null) {
                    C4521v m7575e2 = C4521v.m7575e();
                    str2 = AbstractC5910c.f23357a;
                    m7575e2.m7577a(str2, "Received " + intent.getAction());
                    String action2 = intent.getAction();
                    if (action2 != null) {
                        int hashCode = action2.hashCode();
                        if (hashCode == -1980154005) {
                            if (action2.equals("android.intent.action.BATTERY_OKAY")) {
                                m9791d(Boolean.TRUE);
                                break;
                            }
                        } else if (hashCode == 490310653 && action2.equals("android.intent.action.BATTERY_LOW")) {
                            m9791d(Boolean.FALSE);
                            break;
                        }
                    }
                }
                break;
            default:
                if (intent.getAction() != null) {
                    C4521v m7575e3 = C4521v.m7575e();
                    str3 = AbstractC5919l.f23372a;
                    m7575e3.m7577a(str3, "Received " + intent.getAction());
                    String action3 = intent.getAction();
                    if (action3 != null) {
                        int hashCode2 = action3.hashCode();
                        if (hashCode2 == -1181163412) {
                            if (action3.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                                m9791d(Boolean.FALSE);
                                break;
                            }
                        } else if (hashCode2 == -730838620 && action3.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                            m9791d(Boolean.TRUE);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
