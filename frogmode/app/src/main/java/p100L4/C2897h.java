package p100L4;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p109M4.C3057n0;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p322k7.C9528m0;

/* renamed from: L4.h */
/* loaded from: classes3.dex */
public final class C2897h {

    /* renamed from: a */
    public static final Object f10429a;

    /* renamed from: b */
    public static final ArrayList f10430b;

    static {
        Map m2226e0 = AbstractC1125G.m2226e0(new C0911j(EnumC2892f2.f10395q, "com.anilili.IconFrogMode"), new C0911j(EnumC2892f2.f10396r, "com.anilili.IconMonochrome"), new C0911j(EnumC2892f2.f10399u, "com.anilili.IconPurple"), new C0911j(EnumC2892f2.f10400v, "com.anilili.IconNeonGreen"), new C0911j(EnumC2892f2.f10401w, "com.anilili.IconBloodRed"), new C0911j(EnumC2892f2.f10402x, "com.anilili.IconOceanBlue"), new C0911j(EnumC2892f2.f10403y, "com.anilili.IconCyan"), new C0911j(EnumC2892f2.f10404z, "com.anilili.IconSakuraPink"), new C0911j(EnumC2892f2.f10389A, "com.anilili.IconSunsetOrange"), new C0911j(EnumC2892f2.f10390B, "com.anilili.IconGold"), new C0911j(EnumC2892f2.f10391C, "com.anilili.IconEmerald"));
        f10429a = m2226e0;
        f10430b = AbstractC1147p.m2317c1(AbstractC4759u.m7871M("com.anilili.IconDefault"), m2226e0.values());
    }

    /* renamed from: a */
    public static boolean m5208a(PackageManager packageManager, String str, String str2) {
        int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(str, str2));
        if (componentEnabledSetting == 1) {
            return true;
        }
        if (componentEnabledSetting != 2) {
            return AbstractC5444k.m9023c(str2, "com.anilili.IconDefault");
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object, java.util.Map] */
    /* renamed from: b */
    public static void m5209b(Context context) {
        Object m7903z;
        Object m7903z2;
        String str;
        EnumC2892f2 enumC2892f2 = (EnumC2892f2) ((C9528m0) C2880c2.f10230d1.f40064m).getValue();
        boolean booleanValue = ((Boolean) ((C9528m0) C2880c2.f10320t0.f40064m).getValue()).booleanValue();
        String str2 = "com.anilili.IconDefault";
        AbstractC5444k.m9028h(enumC2892f2, "accent");
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            m7903z = packageManager.getActivityInfo(new ComponentName(packageName, "com.anilili.IconDefault"), Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            return;
        }
        if (booleanValue && (str = (String) f10429a.get(enumC2892f2)) != null) {
            str2 = str;
        }
        AbstractC5444k.m9025e(packageManager);
        AbstractC5444k.m9025e(packageName);
        boolean m5208a = m5208a(packageManager, packageName, str2);
        ArrayList arrayList = f10430b;
        int i8 = 0;
        if (m5208a) {
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList.get(i9);
                    i9++;
                    String str3 = (String) obj;
                    if (AbstractC5444k.m9023c(str3, str2) || !m5208a(packageManager, packageName, str3)) {
                    }
                }
                return;
            }
            return;
        }
        try {
            if (!m5208a(packageManager, packageName, str2)) {
                packageManager.setComponentEnabledSetting(new ComponentName(packageName, str2), 1, 1);
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList.get(i10);
                i10++;
                if (!AbstractC5444k.m9023c((String) obj2, str2)) {
                    arrayList2.add(obj2);
                }
            }
            int size3 = arrayList2.size();
            while (i8 < size3) {
                Object obj3 = arrayList2.get(i8);
                i8++;
                String str4 = (String) obj3;
                if (m5208a(packageManager, packageName, str4)) {
                    packageManager.setComponentEnabledSetting(new ComponentName(packageName, str4), 2, 1);
                }
            }
            C3057n0.f11008a.m5415e("App icon switched to " + AbstractC7049p.m12375x1('.', str2, str2));
            m7903z2 = C0900B.f3255a;
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        Throwable m1988a = C0914m.m1988a(m7903z2);
        if (m1988a != null) {
            C3057n0.f11008a.m5415e("App icon switch failed: ".concat(m1988a.getClass().getSimpleName()));
        }
    }
}
