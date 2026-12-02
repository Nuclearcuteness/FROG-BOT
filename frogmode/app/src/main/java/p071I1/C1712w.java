package p071I1;

import android.os.Bundle;
import com.anilili.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p073I3.C1760f;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p251d.AbstractActivityC6803m;
import p251d.C6801k;

/* renamed from: I1.w */
/* loaded from: classes.dex */
public final /* synthetic */ class C1712w {

    /* renamed from: a */
    public final /* synthetic */ int f6090a;

    /* renamed from: b */
    public final /* synthetic */ AbstractActivityC6803m f6091b;

    public /* synthetic */ C1712w(AbstractActivityC6803m abstractActivityC6803m, int i8) {
        this.f6090a = i8;
        this.f6091b = abstractActivityC6803m;
    }

    /* renamed from: a */
    public final void m3758a(AbstractActivityC6803m abstractActivityC6803m) {
        switch (this.f6090a) {
            case 0:
                C1713x c1713x = (C1713x) ((MainActivity) this.f6091b).f26528G.f990n;
                c1713x.f6095q.m3638b(c1713x, c1713x, null);
                break;
            default:
                AbstractActivityC6803m abstractActivityC6803m2 = this.f6091b;
                AbstractC5444k.m9028h(abstractActivityC6803m, "it");
                Bundle m3839a = ((C1760f) abstractActivityC6803m2.f27271p.f936c).m3839a("android:support:activity-result");
                if (m3839a != null) {
                    C6801k c6801k = abstractActivityC6803m2.f27276u;
                    c6801k.getClass();
                    ArrayList<Integer> integerArrayList = m3839a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = m3839a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = m3839a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            c6801k.f27256d.addAll(stringArrayList2);
                        }
                        Bundle bundle = m3839a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = c6801k.f27259g;
                        if (bundle != null) {
                            bundle2.putAll(bundle);
                        }
                        int size = stringArrayList.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            String str = stringArrayList.get(i8);
                            LinkedHashMap linkedHashMap = c6801k.f27254b;
                            boolean containsKey = linkedHashMap.containsKey(str);
                            LinkedHashMap linkedHashMap2 = c6801k.f27253a;
                            if (containsKey) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    AbstractC5433A.m9009c(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i8);
                            AbstractC5444k.m9027g(num2, "rcs[i]");
                            int intValue = num2.intValue();
                            String str2 = stringArrayList.get(i8);
                            AbstractC5444k.m9027g(str2, "keys[i]");
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(intValue), str3);
                            linkedHashMap.put(str3, Integer.valueOf(intValue));
                        }
                        break;
                    }
                }
                break;
        }
    }
}
