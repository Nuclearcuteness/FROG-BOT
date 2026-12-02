package p071I1;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;
import p276g.C7330a;
import p276g.InterfaceC7331b;

/* renamed from: I1.C */
/* loaded from: classes.dex */
public final class C1665C implements InterfaceC7331b {

    /* renamed from: m */
    public final /* synthetic */ int f5841m;

    /* renamed from: n */
    public final /* synthetic */ C1676N f5842n;

    public /* synthetic */ C1665C(C1676N c1676n, int i8) {
        this.f5841m = i8;
        this.f5842n = c1676n;
    }

    @Override // p276g.InterfaceC7331b
    /* renamed from: f */
    public final void mo186f(Object obj) {
        switch (this.f5841m) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    iArr[i8] = ((Boolean) arrayList.get(i8)).booleanValue() ? 0 : -1;
                }
                C1676N c1676n = this.f5842n;
                C1671I c1671i = (C1671I) c1676n.f5860F.pollFirst();
                if (c1671i == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                    break;
                } else {
                    String str = c1671i.f5850m;
                    if (c1676n.f5873c.m11378j(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                        break;
                    }
                }
                break;
            case 1:
                C7330a c7330a = (C7330a) obj;
                C1676N c1676n2 = this.f5842n;
                C1671I c1671i2 = (C1671I) c1676n2.f5860F.pollLast();
                if (c1671i2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                    break;
                } else {
                    String str2 = c1671i2.f5850m;
                    AbstractComponentCallbacksC1710u m11378j = c1676n2.f5873c.m11378j(str2);
                    if (m11378j == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                        break;
                    } else {
                        m11378j.m3757r(c1671i2.f5851n, c7330a.f30102m, c7330a.f30103n);
                        break;
                    }
                }
            default:
                C7330a c7330a2 = (C7330a) obj;
                C1676N c1676n3 = this.f5842n;
                C1671I c1671i3 = (C1671I) c1676n3.f5860F.pollFirst();
                if (c1671i3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                    break;
                } else {
                    String str3 = c1671i3.f5850m;
                    AbstractComponentCallbacksC1710u m11378j2 = c1676n3.f5873c.m11378j(str3);
                    if (m11378j2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                        break;
                    } else {
                        m11378j2.m3757r(c1671i3.f5851n, c7330a2.f30102m, c7330a2.f30103n);
                        break;
                    }
                }
        }
    }
}
