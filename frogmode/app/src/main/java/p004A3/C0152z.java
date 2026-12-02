package p004A3;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.C1144m;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5445l;
import p445z3.AbstractC12377S;
import p445z3.C12363D;
import p445z3.C12391m;
import p445z3.C12392n;

/* renamed from: A3.z */
/* loaded from: classes.dex */
public final class C0152z extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public static final C0152z f560n = new C0152z(2);

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Bundle bundle;
        C12363D c12363d = (C12363D) obj2;
        c12363d.getClass();
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : AbstractC1125G.m2233l0(c12363d.f52219v.f52266a).entrySet()) {
            ((AbstractC12377S) entry.getValue()).getClass();
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        C1144m c1144m = c12363d.f52204g;
        if (!c1144m.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[c1144m.f3951o];
            Iterator<E> it = c1144m.iterator();
            int i8 = 0;
            while (it.hasNext()) {
                parcelableArr[i8] = new C12392n((C12391m) it.next());
                i8++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        LinkedHashMap linkedHashMap = c12363d.f52210m;
        if (!linkedHashMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[linkedHashMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i9 = 0;
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                int intValue = ((Number) entry2.getKey()).intValue();
                String str = (String) entry2.getValue();
                iArr[i9] = intValue;
                arrayList2.add(str);
                i9++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        LinkedHashMap linkedHashMap2 = c12363d.f52211n;
        if (!linkedHashMap2.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                String str2 = (String) entry3.getKey();
                C1144m c1144m2 = (C1144m) entry3.getValue();
                arrayList3.add(str2);
                Parcelable[] parcelableArr2 = new Parcelable[c1144m2.f3951o];
                Iterator it2 = c1144m2.iterator();
                int i10 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    parcelableArr2[i10] = (C12392n) next;
                    i10 = i11;
                }
                bundle.putParcelableArray(AbstractC5147m.m8427F("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (c12363d.f52203f) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", c12363d.f52203f);
        }
        return bundle;
    }
}
