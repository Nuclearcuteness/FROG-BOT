package p256d4;

import android.content.ComponentName;
import android.content.Context;
import p166T3.C4521v;

/* renamed from: d4.j */
/* loaded from: classes.dex */
public abstract class AbstractC6843j {

    /* renamed from: a */
    public static final String f27384a = C4521v.m7576g("PackageManagerHelper");

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        p166T3.C4521v.m7575e().m7577a(r2, "Skipping component enablement for ".concat(r8.getName()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0032, code lost:
    
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m12164a(Context context, Class cls, boolean z8) {
        String str = f27384a;
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z9 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z9 = true;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z8 ? 1 : 2, 1);
            C4521v m7575e = C4521v.m7575e();
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z8 ? "enabled" : "disabled");
            m7575e.m7577a(str, sb.toString());
        } catch (Exception e3) {
            C4521v m7575e2 = C4521v.m7575e();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z8 ? "enabled" : "disabled");
            m7575e2.m7578b(str, sb2.toString(), e3);
        }
    }
}
