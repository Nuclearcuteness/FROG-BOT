package p070I0;

import android.os.Bundle;
import androidx.lifecycle.C6193P;
import androidx.lifecycle.EnumC6222o;
import com.anilili.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p071I1.C1676N;
import p071I1.C1713x;
import p073I3.InterfaceC1759e;
import p251d.AbstractActivityC6803m;
import p251d.C6801k;
import p268f0.C7070l;

/* renamed from: I0.A0 */
/* loaded from: classes.dex */
public final /* synthetic */ class C1525A0 implements InterfaceC1759e {

    /* renamed from: a */
    public final /* synthetic */ int f5361a;

    /* renamed from: b */
    public final /* synthetic */ Object f5362b;

    public /* synthetic */ C1525A0(int i8, Object obj) {
        this.f5361a = i8;
        this.f5362b = obj;
    }

    @Override // p073I3.InterfaceC1759e
    /* renamed from: a */
    public final Bundle mo3269a() {
        switch (this.f5361a) {
            case 0:
                Map m12399b = ((C7070l) this.f5362b).m12399b();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : ((LinkedHashMap) m12399b).entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            case 1:
                MainActivity mainActivity = (MainActivity) this.f5362b;
                while (MainActivity.m11526p(((C1713x) mainActivity.f26528G.f990n).f6095q)) {
                }
                mainActivity.f26529H.m10603k(EnumC6222o.ON_STOP);
                return new Bundle();
            case 2:
                return ((C1676N) this.f5362b).m3631V();
            case 3:
                return C6193P.m10569a((C6193P) this.f5362b);
            default:
                AbstractActivityC6803m abstractActivityC6803m = (AbstractActivityC6803m) this.f5362b;
                Bundle bundle2 = new Bundle();
                C6801k c6801k = abstractActivityC6803m.f27276u;
                c6801k.getClass();
                LinkedHashMap linkedHashMap = c6801k.f27254b;
                bundle2.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle2.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle2.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c6801k.f27256d));
                bundle2.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(c6801k.f27259g));
                return bundle2;
        }
    }
}
