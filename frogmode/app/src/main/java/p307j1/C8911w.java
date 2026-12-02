package p307j1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import p244c1.AbstractC6456k;

/* renamed from: j1.w */
/* loaded from: classes3.dex */
public final class C8911w implements Iterable {

    /* renamed from: m */
    public final ArrayList f37258m = new ArrayList();

    /* renamed from: n */
    public final Context f37259n;

    public C8911w(Context context) {
        this.f37259n = context;
    }

    /* renamed from: b */
    public static C8911w m14857b(Context context) {
        return new C8911w(context);
    }

    /* renamed from: a */
    public final void m14858a(Intent intent) {
        ComponentName component = intent.getComponent();
        Context context = this.f37259n;
        if (component == null) {
            component = intent.resolveActivity(context.getPackageManager());
        }
        ArrayList arrayList = this.f37258m;
        if (component != null) {
            int size = arrayList.size();
            try {
                for (Intent m11130m = AbstractC6456k.m11130m(context, component); m11130m != null; m11130m = AbstractC6456k.m11130m(context, m11130m.getComponent())) {
                    arrayList.add(size, m11130m);
                }
            } catch (PackageManager.NameNotFoundException e3) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e3);
            }
        }
        arrayList.add(intent);
    }

    /* renamed from: h */
    public final void m14859h() {
        ArrayList arrayList = this.f37258m;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.f37259n.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f37258m.iterator();
    }
}
