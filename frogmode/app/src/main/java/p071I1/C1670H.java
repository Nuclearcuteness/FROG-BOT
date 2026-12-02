package p071I1;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p078J.C1836V0;
import p129P.AbstractC3487a;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p276g.C7330a;
import p276g.C7339j;
import p316k1.AbstractC8970b;

/* renamed from: I1.H */
/* loaded from: classes.dex */
public final class C1670H extends AbstractC3487a {

    /* renamed from: e */
    public final /* synthetic */ int f5849e;

    public /* synthetic */ C1670H(int i8) {
        this.f5849e = i8;
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: K */
    public final Intent mo3605K(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f5849e) {
            case 0:
                C7339j c7339j = (C7339j) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent m12668a = c7339j.m12668a();
                if (m12668a != null && (bundleExtra = m12668a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    m12668a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (m12668a.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        C1836V0 c1836v0 = new C1836V0(c7339j.m12671d());
                        c1836v0.m3891j(c7339j.m12670c(), c7339j.m12669b());
                        c7339j = c1836v0.m3887f();
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c7339j);
                if (AbstractC1675M.m3610J(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC5444k.m9028h(strArr, "input");
                Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
                AbstractC5444k.m9027g(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra;
            case 2:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "input");
                Intent putExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{str});
                AbstractC5444k.m9027g(putExtra2, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return putExtra2;
            default:
                Intent intent2 = (Intent) obj;
                AbstractC5444k.m9028h(intent2, "input");
                return intent2;
        }
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: S */
    public C5179E mo3606S(Context context, Object obj) {
        switch (this.f5849e) {
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC5444k.m9028h(strArr, "input");
                if (strArr.length == 0) {
                    return new C5179E(10, C1119A.f3913m);
                }
                for (String str : strArr) {
                    if (AbstractC8970b.m15025j(context, str) != 0) {
                        return null;
                    }
                }
                int m2224c0 = AbstractC1125G.m2224c0(strArr.length);
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                for (String str2 : strArr) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new C5179E(10, linkedHashMap);
            case 2:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "input");
                if (AbstractC8970b.m15025j(context, str3) != 0) {
                    return null;
                }
                return new C5179E(10, Boolean.TRUE);
            default:
                return super.mo3606S(context, obj);
        }
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: W */
    public final Object mo3607W(Intent intent, int i8) {
        switch (this.f5849e) {
            case 0:
                return new C7330a(intent, i8);
            case 1:
                C1119A c1119a = C1119A.f3913m;
                if (i8 != -1 || intent == null) {
                    return c1119a;
                }
                String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return c1119a;
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i9 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i9 == 0));
                }
                return AbstractC1125G.m2232k0(AbstractC1147p.m2339y1(AbstractC1145n.m2276j0(stringArrayExtra), arrayList));
            case 2:
                if (intent == null || i8 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z8 = false;
                if (intArrayExtra2 != null) {
                    int length = intArrayExtra2.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            if (intArrayExtra2[i10] == 0) {
                                z8 = true;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z8);
            default:
                return new C7330a(intent, i8);
        }
    }

    public /* synthetic */ C1670H(boolean z8) {
        this.f5849e = 2;
    }
}
