package p436y3;

import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: y3.h */
/* loaded from: classes3.dex */
public final class C12096h {

    /* renamed from: a */
    public final Bundle f51029a;

    /* renamed from: b */
    public final ArrayList f51030b;

    /* renamed from: c */
    public final ArrayList f51031c;

    /* renamed from: d */
    public final HashSet f51032d;

    public C12096h(String str, String str2) {
        this.f51030b = new ArrayList();
        this.f51031c = new ArrayList();
        this.f51032d = new HashSet();
        Bundle bundle = new Bundle();
        this.f51029a = bundle;
        if (str == null) {
            throw new NullPointerException("id must not be null");
        }
        bundle.putString("id", str);
        if (str2 == null) {
            throw new NullPointerException("name must not be null");
        }
        bundle.putString("name", str2);
    }

    /* renamed from: a */
    public final void m19317a(ArrayList arrayList) {
        if (arrayList == null) {
            throw new IllegalArgumentException("filters must not be null");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            IntentFilter intentFilter = (IntentFilter) obj;
            if (intentFilter != null) {
                ArrayList arrayList2 = this.f51031c;
                if (!arrayList2.contains(intentFilter)) {
                    arrayList2.add(intentFilter);
                }
            }
        }
    }

    /* renamed from: b */
    public final C12097i m19318b() {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f51031c);
        Bundle bundle = this.f51029a;
        bundle.putParcelableArrayList("controlFilters", arrayList);
        bundle.putStringArrayList("groupMemberIds", new ArrayList<>(this.f51030b));
        bundle.putStringArrayList("allowedPackages", new ArrayList<>(this.f51032d));
        return new C12097i(bundle);
    }

    public C12096h(C12097i c12097i) {
        this.f51030b = new ArrayList();
        this.f51031c = new ArrayList();
        this.f51032d = new HashSet();
        this.f51029a = new Bundle(c12097i.f51033a);
        this.f51030b = c12097i.m19321c();
        this.f51031c = c12097i.m19320b();
        this.f51032d = c12097i.m19319a();
    }
}
